package dev.santiagosantofimio.duskholm.fabric;

import net.minecraft.sounds.SoundEvent;
import dev.santiagosantofimio.duskholm.DuskholmMod;
import dev.santiagosantofimio.duskholm.platform.Platform;
import java.nio.file.Path;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.itemgroup.FabricItemGroupBuilder;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.Registry;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;

public final class FabricPlatform implements Platform {

	@Override
	public Supplier<Block> registerBlock(String name, Supplier<Block> factory) {
		Block block = Registry.register(Registry.BLOCK, DuskholmMod.id(name), factory.get());
		return () -> block;
	}

	@Override
	public Supplier<Item> registerItem(String name, Supplier<Item> factory) {
		Item item = Registry.register(Registry.ITEM, DuskholmMod.id(name), factory.get());
		return () -> item;
	}

	@Override
	public <T extends Entity> Supplier<EntityType<T>> registerEntityType(String name, Supplier<EntityType<T>> factory) {
		EntityType<T> type = Registry.register(Registry.ENTITY_TYPE, DuskholmMod.id(name), factory.get());
		return () -> type;
	}

	@Override
	public <T extends LivingEntity> void registerAttributes(Supplier<EntityType<T>> type,
			Supplier<AttributeSupplier.Builder> attributes) {
		FabricDefaultAttributeRegistry.register(type.get(), attributes.get());
	}

	@Override
	public <T extends Mob> void registerSpawnPlacement(Supplier<EntityType<T>> type, Heightmap.Types heightmap,
			SpawnPlacements.SpawnPredicate<T> predicate) {
		SpawnPlacements.register(type.get(), SpawnPlacements.Type.ON_GROUND, heightmap, predicate);
	}

	@Override
	public void registerFeature(String name, Supplier<Feature<?>> factory) {
		Registry.register(Registry.FEATURE, DuskholmMod.id(name), factory.get());
	}

	@Override
	public CreativeModeTab createTab(String name, Supplier<ItemStack> icon) {
		return FabricItemGroupBuilder.create(DuskholmMod.id(name)).icon(icon).build();
	}

	@Override
	public Item createSpawnEgg(Supplier<EntityType<? extends Mob>> type, int primaryColor, int secondaryColor,
			Item.Properties properties) {
		return new SpawnEggItem(type.get(), primaryColor, secondaryColor, properties);
	}

	@Override
	public Supplier<SoundEvent> registerSound(String name) {
		SoundEvent sound = Registry.register(Registry.SOUND_EVENT, DuskholmMod.id(name),
				new SoundEvent(DuskholmMod.id(name)));
		return () -> sound;
	}

	@Override
	public Path configDirectory() {
		return FabricLoader.getInstance().getConfigDir();
	}
}
