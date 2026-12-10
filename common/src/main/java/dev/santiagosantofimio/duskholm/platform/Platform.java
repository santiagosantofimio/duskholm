package dev.santiagosantofimio.duskholm.platform;

import net.minecraft.sounds.SoundEvent;
import java.nio.file.Path;
import java.util.function.Supplier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;

public interface Platform {

	Supplier<Block> registerBlock(String name, Supplier<Block> factory);

	Supplier<Item> registerItem(String name, Supplier<Item> factory);

	<T extends Entity> Supplier<EntityType<T>> registerEntityType(String name, Supplier<EntityType<T>> factory);

	<T extends LivingEntity> void registerAttributes(Supplier<EntityType<T>> type, Supplier<AttributeSupplier.Builder> attributes);

	<T extends Mob> void registerSpawnPlacement(Supplier<EntityType<T>> type, Heightmap.Types heightmap,
			SpawnPlacements.SpawnPredicate<T> predicate);

	void registerFeature(String name, Supplier<Feature<?>> factory);

	CreativeModeTab createTab(String name, Supplier<ItemStack> icon);

	Item createSpawnEgg(Supplier<EntityType<? extends Mob>> type, int primaryColor, int secondaryColor, Item.Properties properties);

	Supplier<SoundEvent> registerSound(String name);

	Path configDirectory();
}
