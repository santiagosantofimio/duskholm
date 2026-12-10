package dev.santiagosantofimio.duskholm.fabric;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.sounds.SoundEvent;
import dev.santiagosantofimio.duskholm.DuskholmMod;
import dev.santiagosantofimio.duskholm.platform.Platform;
import java.nio.file.Path;
import java.util.List;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacementType;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public final class FabricPlatform implements Platform {

	@Override
	public Supplier<Block> registerBlock(String name, Supplier<Block> factory) {
		Block block = Registry.register(BuiltInRegistries.BLOCK, DuskholmMod.id(name), factory.get());
		return () -> block;
	}

	@Override
	public Supplier<Item> registerItem(String name, Supplier<Item> factory) {
		Item item = Registry.register(BuiltInRegistries.ITEM, DuskholmMod.id(name), factory.get());
		return () -> item;
	}

	@Override
	public Supplier<CreativeModeTab> registerCreativeTab(String name, Supplier<CreativeModeTab> factory,
			Supplier<List<Item>> contents) {
		CreativeModeTab tab = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, DuskholmMod.id(name), factory.get());
		CreativeModeTabEvents.modifyOutputEvent(ResourceKey.create(Registries.CREATIVE_MODE_TAB, DuskholmMod.id(name)))
				.register(entries -> contents.get().forEach(entries::accept));
		return () -> tab;
	}

	@Override
	public <T extends Entity> Supplier<EntityType<T>> registerEntityType(String name, Supplier<EntityType<T>> factory) {
		EntityType<T> type = Registry.register(BuiltInRegistries.ENTITY_TYPE, DuskholmMod.id(name), factory.get());
		return () -> type;
	}

	@Override
	public <T extends LivingEntity> void registerAttributes(Supplier<EntityType<T>> type,
			Supplier<AttributeSupplier.Builder> attributes) {
		FabricDefaultAttributeRegistry.register(type.get(), attributes.get());
	}

	@Override
	public <T extends Mob> void registerSpawnPlacement(Supplier<EntityType<T>> type, SpawnPlacementType placement,
			Heightmap.Types heightmap, SpawnPlacements.SpawnPredicate<T> predicate) {
		SpawnPlacements.register(type.get(), placement, heightmap, predicate);
	}

	@Override
	public void registerFeature(String name, Supplier<MapCodec<? extends Feature>> factory) {
		Registry.register(BuiltInRegistries.FEATURE_TYPE, DuskholmMod.id(name), factory.get());
	}

	@Override
	public Supplier<SoundEvent> registerSound(String name) {
		SoundEvent sound = Registry.register(BuiltInRegistries.SOUND_EVENT, DuskholmMod.id(name),
				SoundEvent.createVariableRangeEvent(DuskholmMod.id(name)));
		return () -> sound;
	}

	@Override
	public Path configDirectory() {
		return FabricLoader.getInstance().getConfigDir();
	}
}
