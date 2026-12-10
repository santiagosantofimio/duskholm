package dev.santiagosantofimio.duskholm.test;

import dev.santiagosantofimio.duskholm.DuskholmMod;
import dev.santiagosantofimio.duskholm.entity.GloomhornEntity;
import dev.santiagosantofimio.duskholm.entity.MireLurkerEntity;
import dev.santiagosantofimio.duskholm.entity.MireMatriarchEntity;
import dev.santiagosantofimio.duskholm.registry.ModEntities;
import dev.santiagosantofimio.duskholm.registry.ModItems;
import dev.santiagosantofimio.duskholm.world.GeyserLaunch;
import java.util.List;
import net.fabricmc.fabric.api.gametest.v1.FabricGameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SmithingRecipeInput;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class UpdateGameTests implements FabricGameTest {

	private static ServerPlayer survivalPlayer(GameTestHelper helper) {
		ServerPlayer player = helper.makeMockServerPlayerInLevel();
		player.setGameMode(GameType.SURVIVAL);
		return player;
	}

	@GameTest(template = FabricGameTest.EMPTY_STRUCTURE)
	public void gloomhornIsTamedSaddledAndJumps(GameTestHelper helper) {
		GloomhornEntity beast = helper.spawnWithNoFreeWill(ModEntities.GLOOMHORN.get(), new BlockPos(4, 2, 4));
		ServerPlayer player = survivalPlayer(helper);
		ItemStack saddle = new ItemStack(Items.SADDLE);
		player.setItemInHand(InteractionHand.MAIN_HAND, saddle);
		player.interactOn(beast, InteractionHand.MAIN_HAND);
		helper.assertTrue(!beast.isSaddled(), "a wild gloomhorn must refuse the saddle");
		player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(ModItems.GLOW_BLOOM.get(), 64));
		for (int i = 0; i < 64 && !beast.isTamed(); i++) {
			player.interactOn(beast, InteractionHand.MAIN_HAND);
		}
		helper.assertTrue(beast.isTamed(), "glow blooms should tame it");
		player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.SADDLE));
		player.interactOn(beast, InteractionHand.MAIN_HAND);
		helper.assertTrue(beast.isSaddled(), "tamed gloomhorn should take the saddle");
		player.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
		player.interactOn(beast, InteractionHand.MAIN_HAND);
		helper.assertTrue(player.getVehicle() == beast, "player should be riding");
		helper.assertTrue(beast.getControllingPassenger() == player, "rider should steer");
		beast.launch(1.0F);
		helper.assertTrue(beast.getDeltaMovement().y > 1.4, "launch should push upwards");
		helper.assertTrue(!beast.causeFallDamage(40.0F, 1.0F, helper.getLevel().damageSources().fall()), "no fall damage");
		player.stopRiding();
		helper.succeed();
	}

	@GameTest(template = FabricGameTest.EMPTY_STRUCTURE, timeoutTicks = 100)
	public void sovereignSetCushionsFallsOnlyWhenComplete(GameTestHelper helper) {
		ServerPlayer player = survivalPlayer(helper);
		player.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ModItems.SOVEREIGN_HELMET.get()));
		player.setItemSlot(EquipmentSlot.CHEST, new ItemStack(ModItems.SOVEREIGN_CHESTPLATE.get()));
		player.setItemSlot(EquipmentSlot.LEGS, new ItemStack(ModItems.SOVEREIGN_LEGGINGS.get()));
		player.setItemSlot(EquipmentSlot.FEET, new ItemStack(ModItems.SOVEREIGN_BOOTS.get()));
		player.getInventory().tick();
		helper.assertTrue(player.getAttributeValue(Attributes.FALL_DAMAGE_MULTIPLIER) == 0.0, "full set should stop fall damage");
		helper.assertTrue(player.hasEffect(MobEffects.NIGHT_VISION), "full set should grant night vision");
		player.setItemSlot(EquipmentSlot.HEAD, ItemStack.EMPTY);
		player.getInventory().tick();
		helper.assertTrue(player.getAttributeValue(Attributes.FALL_DAMAGE_MULTIPLIER) == 1.0, "incomplete set should take fall damage");
		helper.succeed();
	}

	@GameTest(template = FabricGameTest.EMPTY_STRUCTURE)
	public void sovereignUpgradeKeepsEnchantments(GameTestHelper helper) {
		ServerLevel level = helper.getLevel();
		ItemStack base = new ItemStack(ModItems.DUSKITE_CHESTPLATE.get());
		base.enchant(level.registryAccess().registryOrThrow(Registries.ENCHANTMENT).getHolderOrThrow(Enchantments.PROTECTION), 4);
		SmithingRecipeInput input = new SmithingRecipeInput(new ItemStack(ModItems.SOVEREIGN_CORE.get()), base,
				new ItemStack(ModItems.DUSKITE_INGOT.get()));
		ItemStack result = level.getRecipeManager().getRecipeFor(RecipeType.SMITHING, input, level)
				.map(recipe -> recipe.value().assemble(input, level.registryAccess())).orElse(ItemStack.EMPTY);
		helper.assertTrue(result.is(ModItems.SOVEREIGN_CHESTPLATE.get()), "smithing should give the sovereign chestplate");
		helper.assertTrue(result.isEnchanted(), "enchantments should survive the upgrade");
		helper.succeed();
	}

	@GameTest(template = FabricGameTest.EMPTY_STRUCTURE)
	public void lurkerHidesInMudUntilSomeoneIsClose(GameTestHelper helper) {
		BlockPos floor = new BlockPos(4, 1, 4);
		for (int x = 3; x <= 5; x++) {
			for (int z = 3; z <= 5; z++) {
				helper.setBlock(new BlockPos(x, 1, z), Blocks.MUD);
			}
		}
		MireLurkerEntity lurker = helper.spawn(ModEntities.MIRE_LURKER.get(), floor.above());
		helper.succeedWhen(() -> helper.assertTrue(lurker.isBuried(), "lurker should bury itself on mud"));
	}

	@GameTest(template = FabricGameTest.EMPTY_STRUCTURE)
	public void newAdvancementsRecipesAndBiomeLoad(GameTestHelper helper) {
		ServerLevel level = helper.getLevel();
		for (String name : List.of("rider", "matriarch", "sovereign_set")) {
			helper.assertTrue(level.getServer().getAdvancements().get(DuskholmMod.id(name)) != null, "missing advancement " + name);
		}
		for (String name : List.of("mist_geyser", "sovereign_helmet", "sovereign_boots", "sovereign_leggings")) {
			helper.assertTrue(level.getRecipeManager().byKey(DuskholmMod.id(name)).isPresent(), "missing recipe " + name);
		}
		helper.succeed();
	}

	@GameTest(template = FabricGameTest.EMPTY_STRUCTURE)
	public void geyserLiftsOntoSafeGroundAbove(GameTestHelper helper) {
		ServerLevel level = helper.getLevel();
		BlockPos origin = helper.absolutePos(new BlockPos(4, 1, 4));
		BlockPos island = new BlockPos(origin.getX() + 8, 90, origin.getZ());
		for (BlockPos pos : BlockPos.betweenClosed(island.offset(-2, 0, -2), island.offset(2, 0, 2))) {
			level.setBlock(pos, Blocks.STONE.defaultBlockState(), 2);
		}
		BlockPos feet = BlockPos.containing(GeyserLaunch.destination(level, origin));
		helper.assertTrue(feet.getY() == 91, "should land on the island, got " + feet);
		helper.assertTrue(level.getBlockState(feet.below()).isFaceSturdy(level, feet.below(), Direction.UP), "no floor at arrival");
		for (BlockPos pos : BlockPos.betweenClosed(island.offset(-2, 0, -2), island.offset(2, 0, 2))) {
			level.setBlock(pos, Blocks.AIR.defaultBlockState(), 2);
		}
		helper.succeed();
	}

	@GameTest(template = FabricGameTest.EMPTY_STRUCTURE)
	public void matriarchNestPlacesItsBoss(GameTestHelper helper) {
		ServerLevel level = helper.getLevel();
		StructureTemplate template = level.getStructureManager().get(DuskholmMod.id("matriarch_nest/mire_nest")).orElse(null);
		helper.assertTrue(template != null, "nest template missing");
		BlockPos origin = helper.absolutePos(new BlockPos(0, 1, 0)).above(20);
		template.placeInWorld(level, origin, origin, new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE),
				level.random, 2);
		List<MireMatriarchEntity> bosses = level.getEntitiesOfClass(MireMatriarchEntity.class,
				new AABB(origin).expandTowards(11, 6, 11));
		helper.assertTrue(bosses.size() == 1, "expected one matriarch, got " + bosses.size());
		helper.assertTrue(bosses.get(0).getMaxHealth() == 120.0F, "health " + bosses.get(0).getMaxHealth());
		bosses.forEach(MireMatriarchEntity::discard);
		for (BlockPos pos : BlockPos.betweenClosed(origin, origin.offset(10, 5, 10))) {
			level.setBlock(pos, Blocks.AIR.defaultBlockState(), 2);
		}
		helper.succeed();
	}
}
