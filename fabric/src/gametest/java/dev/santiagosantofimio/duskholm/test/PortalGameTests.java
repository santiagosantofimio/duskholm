package dev.santiagosantofimio.duskholm.test;

import dev.santiagosantofimio.duskholm.registry.ModBlocks;
import dev.santiagosantofimio.duskholm.registry.ModItems;
import dev.santiagosantofimio.duskholm.world.DuskPortalTravel;
import dev.santiagosantofimio.duskholm.world.PortalShape;
import net.fabricmc.fabric.api.gametest.v1.FabricGameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class PortalGameTests implements FabricGameTest {

	private static void buildFrame(GameTestHelper helper, int x, int y, int z, int innerWidth, int innerHeight) {
		for (int i = 0; i < innerWidth + 2; i++) {
			for (int j = 0; j < innerHeight + 2; j++) {
				boolean border = i == 0 || j == 0 || i == innerWidth + 1 || j == innerHeight + 1;
				helper.setBlock(x + i, y + j, z, border ? ModBlocks.PORTAL_FRAME.get() : Blocks.AIR);
			}
		}
	}

	@GameTest(template = FabricGameTest.EMPTY_STRUCTURE)
	public void shapeFindsAndLightsClosedFrame(GameTestHelper helper) {
		buildFrame(helper, 1, 1, 3, 2, 3);
		BlockPos start = helper.absolutePos(new BlockPos(2, 2, 3));
		PortalShape shape = PortalShape.find(helper.getLevel(), start, Direction.Axis.X).orElse(null);
		if (shape == null || shape.width() != 2 || shape.height() != 3) {
			helper.fail("closed 2x3 frame not detected");
			return;
		}
		shape.light(helper.getLevel());
		helper.assertBlockPresent(ModBlocks.DUSK_PORTAL.get(), 2, 2, 3);
		helper.assertBlockPresent(ModBlocks.DUSK_PORTAL.get(), 3, 4, 3);
		helper.succeed();
	}

	@GameTest(template = FabricGameTest.EMPTY_STRUCTURE)
	public void shapeRejectsOpenFrame(GameTestHelper helper) {
		buildFrame(helper, 1, 1, 3, 2, 3);
		helper.setBlock(2, 5, 3, Blocks.AIR);
		BlockPos start = helper.absolutePos(new BlockPos(2, 2, 3));
		if (PortalShape.find(helper.getLevel(), start, Direction.Axis.X).isPresent()) {
			helper.fail("frame with a hole accepted");
			return;
		}
		helper.succeed();
	}

	@GameTest(template = FabricGameTest.EMPTY_STRUCTURE)
	public void shapeRejectsTooSmallFrame(GameTestHelper helper) {
		buildFrame(helper, 1, 1, 3, 1, 3);
		BlockPos start = helper.absolutePos(new BlockPos(2, 2, 3));
		if (PortalShape.find(helper.getLevel(), start, Direction.Axis.X).isPresent()) {
			helper.fail("1-wide frame accepted");
			return;
		}
		helper.succeed();
	}

	@GameTest(template = FabricGameTest.EMPTY_STRUCTURE)
	public void breakingFrameRemovesPortal(GameTestHelper helper) {
		buildFrame(helper, 1, 1, 3, 2, 3);
		BlockPos start = helper.absolutePos(new BlockPos(2, 2, 3));
		PortalShape.find(helper.getLevel(), start, Direction.Axis.X).orElseThrow().light(helper.getLevel());
		helper.setBlock(1, 3, 3, Blocks.AIR);
		helper.assertBlockNotPresent(ModBlocks.DUSK_PORTAL.get(), 2, 3, 3);
		helper.assertBlockNotPresent(ModBlocks.DUSK_PORTAL.get(), 3, 4, 3);
		helper.succeed();
	}

	@GameTest(template = FabricGameTest.EMPTY_STRUCTURE)
	public void shardLightsFrameAndIsConsumed(GameTestHelper helper) {
		buildFrame(helper, 1, 1, 3, 2, 3);
		ServerPlayer player = helper.makeMockServerPlayerInLevel();
		player.setGameMode(GameType.SURVIVAL);
		ItemStack stack = new ItemStack(ModItems.DUSK_SHARD.get(), 2);
		BlockPos frame = helper.absolutePos(new BlockPos(1, 2, 3));
		BlockHitResult hit = new BlockHitResult(Vec3.atCenterOf(frame), Direction.EAST, frame, false);
		InteractionResult result = stack.getItem()
				.useOn(new UseOnContext(helper.getLevel(), player, InteractionHand.MAIN_HAND, stack, hit));
		if (!result.consumesAction()) {
			helper.fail("shard use failed: " + result);
			return;
		}
		helper.assertBlockPresent(ModBlocks.DUSK_PORTAL.get(), 2, 2, 3);
		if (stack.getCount() != 1) {
			helper.fail("shard not consumed, count " + stack.getCount());
			return;
		}
		helper.succeed();
	}

	@GameTest(template = FabricGameTest.EMPTY_STRUCTURE, timeoutTicks = 600)
	public void roundTripArrivesSafelyAndReusesPortals(GameTestHelper helper) {
		buildFrame(helper, 1, 1, 3, 2, 3);
		BlockPos start = helper.absolutePos(new BlockPos(2, 2, 3));
		ServerLevel overworld = helper.getLevel();
		PortalShape.find(overworld, start, Direction.Axis.X).orElseThrow().light(overworld);
		ServerPlayer player = helper.makeMockServerPlayerInLevel();
		player.setPos(Vec3.atBottomCenterOf(start));

		ServerLevel end = overworld.getServer().getLevel(Level.END);
		DimensionTransition toDusk = DuskPortalTravel.travelTo(end, true, player);
		String problem = checkSafe(toDusk.newLevel(), toDusk.pos());
		if (problem != null) {
			helper.fail("Column-scan arrival unsafe: " + problem);
			return;
		}
		DimensionTransition again = DuskPortalTravel.travelTo(end, true, player);
		if (again == null || again.pos().distanceTo(toDusk.pos()) > 3.0) {
			helper.fail("second trip built a new portal instead of reusing");
			return;
		}
		Entity arrived = player;
		arrived.setPos(toDusk.pos());
		DimensionTransition back = DuskPortalTravel.travelTo(overworld, false, arrived);
		if (back == null || !back.newLevel().dimension().equals(Level.OVERWORLD)) {
			helper.fail("return trip did not reach the Overworld");
			return;
		}
		problem = checkSafe(back.newLevel(), back.pos());
		if (problem != null) {
			helper.fail("Overworld arrival unsafe: " + problem);
			return;
		}
		helper.succeed();
	}

	private static String checkSafe(ServerLevel level, Vec3 pos) {
		BlockPos feet = BlockPos.containing(pos);
		BlockState feetState = level.getBlockState(feet);
		BlockState headState = level.getBlockState(feet.above());
		BlockState floor = level.getBlockState(feet.below());
		if (!feetState.getCollisionShape(level, feet).isEmpty() || !feetState.getFluidState().isEmpty()) {
			return "feet blocked at " + feet + " " + feetState;
		}
		if (!headState.getCollisionShape(level, feet.above()).isEmpty() || !headState.getFluidState().isEmpty()) {
			return "head blocked at " + feet.above() + " " + headState;
		}
		if (!floor.isFaceSturdy(level, feet.below(), Direction.UP)) {
			return "no floor at " + feet.below() + " " + floor;
		}
		if (!level.getBlockState(feet.below()).getFluidState().isEmpty()) {
			return "fluid floor at " + feet.below();
		}
		return null;
	}
}
