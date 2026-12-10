package dev.santiagosantofimio.duskholm.platform;

import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.sounds.SoundEvent;
import java.nio.file.Path;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import java.util.function.Supplier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.Heightmap;

public interface Platform {

	Supplier<Item> registerSpawnEgg(String name, Supplier<? extends EntityType<? extends Mob>> type, int primary,
			int secondary);

	Supplier<Block> registerBlock(String name, Supplier<Block> factory);

	Supplier<Item> registerItem(String name, Supplier<Item> factory);

	Supplier<CreativeModeTab> registerCreativeTab(String name, Component title, Supplier<ItemStack> icon,
			Supplier<List<Item>> contents);


	<T extends Entity> Supplier<EntityType<T>> registerEntityType(String name, Supplier<EntityType<T>> factory);

	<T extends LivingEntity> void registerAttributes(Supplier<EntityType<T>> type, Supplier<AttributeSupplier.Builder> attributes);

	<T extends Mob> void registerSpawnPlacement(Supplier<EntityType<T>> type, SpawnPlacements.Type placement,
			Heightmap.Types heightmap, SpawnPlacements.SpawnPredicate<T> predicate);

	Supplier<SoundEvent> registerSound(String name);

	void registerFeature(String name, Supplier<Feature<?>> factory);

	Path configDirectory();
}
