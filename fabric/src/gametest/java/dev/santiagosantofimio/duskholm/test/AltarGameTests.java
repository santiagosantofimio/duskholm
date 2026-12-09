package dev.santiagosantofimio.duskholm.test;

import dev.santiagosantofimio.duskholm.block.ConstellationPillarBlock;
import dev.santiagosantofimio.duskholm.block.StarAltarBlock;
import dev.santiagosantofimio.duskholm.registry.ModBlocks;
import dev.santiagosantofimio.duskholm.registry.ModItems;
import dev.santiagosantofimio.duskholm.world.AltarTravel;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.clock.WorldClock;
import net.minecraft.world.clock.WorldClocks;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class AltarGameTests {

	private static BlockPos buildRing(GameTestHelper helper, boolean charged) {
		BlockPos center = helper.absolutePos(new BlockPos(4, 1, 4));
		ServerLevel level = helper.getLevel();
		level.setBlock(center, ModBlocks.STAR_ALTAR.get().defaultBlockState(), 3);
		for (BlockPos pos : StarAltarBlock.pillarPositions(center)) {
			level.setBlock(pos, ModBlocks.CONSTELLATION_PILLAR.get().defaultBlockState(), 3);
		}
		StarAltarBlock.setRingCharge(level, center, charged);
		return center;
	}

	@GameTest
	public void ringNeedsAllFourPillarsCharged(GameTestHelper helper) {
		BlockPos center = buildRing(helper, true);
		ServerLevel level = helper.getLevel();
		if (!StarAltarBlock.isRingComplete(level, center)) {
			helper.fail("four charged pillars should complete the ring");
			return;
		}
		BlockPos first = StarAltarBlock.pillarPositions(center).get(0);
		level.setBlock(first, level.getBlockState(first).setValue(ConstellationPillarBlock.CHARGED, false), 3);
		if (StarAltarBlock.isRingComplete(level, center)) {
			helper.fail("one uncharged pillar should break the ring");
			return;
		}
		helper.succeed();
	}

	@GameTest
	public void shardChargesPillarAndIsConsumed(GameTestHelper helper) {
		BlockPos center = buildRing(helper, false);
		BlockPos pillar = StarAltarBlock.pillarPositions(center).get(0);
		ServerLevel level = helper.getLevel();
		ServerPlayer player = helper.makeMockServerPlayerInLevel();
		player.setGameMode(GameType.SURVIVAL);
		ItemStack shards = new ItemStack(ModItems.DUSK_SHARD.get(), 2);
		BlockHitResult hit = new BlockHitResult(Vec3.atCenterOf(pillar), Direction.UP, pillar, false);
		InteractionResult result = level.getBlockState(pillar).useItemOn(shards, level, player, InteractionHand.MAIN_HAND, hit);
		if (!result.consumesAction()) {
			helper.fail("pillar did not accept the shard");
			return;
		}
		if (!level.getBlockState(pillar).getValue(ConstellationPillarBlock.CHARGED)) {
			helper.fail("pillar is not charged after using a shard");
			return;
		}
		if (shards.getCount() != 1) {
			helper.fail("shard was not consumed, count " + shards.getCount());
			return;
		}
		helper.succeed();
	}

	@GameTest
	public void overworldAltarExplainsWhatIsMissing(GameTestHelper helper) {
		BlockPos center = buildRing(helper, false);
		ServerLevel level = helper.getLevel();
		String missing = AltarTravel.blocker(level, center);
		if (!"message.duskholm.altar_needs_pillars".equals(missing)) {
			helper.fail("uncharged ring should ask for pillars, got " + missing);
			return;
		}
		StarAltarBlock.setRingCharge(level, center, true);
		setTime(level, 6000L);
		missing = AltarTravel.blocker(level, center);
		if (!"message.duskholm.altar_needs_night".equals(missing)) {
			helper.fail("daytime should ask for night, got " + missing);
			return;
		}
		setTime(level, 18000L);
		missing = AltarTravel.blocker(level, center);
		if ("message.duskholm.altar_needs_pillars".equals(missing) || "message.duskholm.altar_needs_night".equals(missing)) {
			helper.fail("charged ring at night should only be limited by sky, got " + missing);
			return;
		}
		helper.succeed();
	}

	@GameTest(maxTicks = 600)
	public void roundTripArrivesSafelyAndReusesAltars(GameTestHelper helper) {
		BlockPos start = buildRing(helper, true);
		ServerLevel overworld = helper.getLevel();
		ServerPlayer player = helper.makeMockServerPlayerInLevel();
		player.setPos(Vec3.atBottomCenterOf(start.above()));

		ServerLevel end = overworld.getServer().getLevel(Level.END);
		TeleportTransition toDusk = AltarTravel.travelTo(end, true, player);
		String problem = checkSafe(toDusk.newLevel(), toDusk.position());
		if (problem != null) {
			helper.fail("Column-scan arrival unsafe: " + problem);
			return;
		}
		TeleportTransition again = AltarTravel.travelTo(end, true, player);
		if (again == null || again.position().distanceTo(toDusk.position()) > 3.0) {
			helper.fail("second trip built a new altar instead of reusing " + toDusk.position() + " " + again.position());
			return;
		}
		Entity arrived = player;
		arrived.setPos(toDusk.position());
		TeleportTransition back = AltarTravel.travelTo(overworld, false, arrived);
		if (back == null || !back.newLevel().dimension().equals(Level.OVERWORLD)) {
			helper.fail("return trip did not reach the Overworld");
			return;
		}
		problem = checkSafe(back.newLevel(), back.position());
		if (problem != null) {
			helper.fail("Overworld arrival unsafe: " + problem);
			return;
		}
		helper.succeed();
	}

	private static void setTime(ServerLevel level, long time) {
		Holder<WorldClock> clock = level.registryAccess().lookupOrThrow(Registries.WORLD_CLOCK).getOrThrow(WorldClocks.OVERWORLD);
		level.clockManager().setTotalTicks(clock, time);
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
