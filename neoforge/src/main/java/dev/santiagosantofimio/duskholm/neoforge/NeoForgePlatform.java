package dev.santiagosantofimio.duskholm.neoforge;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.sounds.SoundEvent;
import dev.santiagosantofimio.duskholm.DuskholmMod;
import dev.santiagosantofimio.duskholm.platform.Platform;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacementType;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.resources.ResourceKey;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class NeoForgePlatform implements Platform {

	private final DeferredRegister<Block> blocks = DeferredRegister.create(Registries.BLOCK, DuskholmMod.MOD_ID);
	private final DeferredRegister<Item> items = DeferredRegister.create(Registries.ITEM, DuskholmMod.MOD_ID);
	private final DeferredRegister<CreativeModeTab> tabs = DeferredRegister.create(Registries.CREATIVE_MODE_TAB,
			DuskholmMod.MOD_ID);

	private final DeferredRegister<EntityType<?>> entityTypes = DeferredRegister.create(Registries.ENTITY_TYPE,
			DuskholmMod.MOD_ID);
	private final List<Consumer<BuildCreativeModeTabContentsEvent>> tabContents = new ArrayList<>();
	private final DeferredRegister<SoundEvent> sounds = DeferredRegister.create(Registries.SOUND_EVENT, DuskholmMod.MOD_ID);
	private final DeferredRegister<MapCodec<? extends Feature>> features = DeferredRegister.create(Registries.FEATURE_TYPE, DuskholmMod.MOD_ID);
	private final List<Consumer<EntityAttributeCreationEvent>> attributeHandlers = new ArrayList<>();
	private final List<Consumer<RegisterSpawnPlacementsEvent>> placementHandlers = new ArrayList<>();

	public NeoForgePlatform(IEventBus bus) {
		blocks.register(bus);
		items.register(bus);
		tabs.register(bus);
		entityTypes.register(bus);
		sounds.register(bus);
		features.register(bus);
		bus.addListener(this::onAttributes);
		bus.addListener((BuildCreativeModeTabContentsEvent event) -> tabContents.forEach(handler -> handler.accept(event)));
		bus.addListener(this::onPlacements);
	}

	@Override
	public Supplier<Block> registerBlock(String name, Supplier<Block> factory) {
		return blocks.register(name, factory);
	}

	@Override
	public Supplier<Item> registerItem(String name, Supplier<Item> factory) {
		return items.register(name, factory);
	}

	@Override
	public Supplier<CreativeModeTab> registerCreativeTab(String name, Supplier<CreativeModeTab> factory,
			Supplier<List<Item>> contents) {
		ResourceKey<CreativeModeTab> key = ResourceKey.create(Registries.CREATIVE_MODE_TAB, DuskholmMod.id(name));
		tabContents.add(event -> {
			if (event.getTabKey().equals(key)) {
				contents.get().forEach(event::accept);
			}
		});
		return tabs.register(name, factory);
	}

	@Override
	public <T extends Entity> Supplier<EntityType<T>> registerEntityType(String name, Supplier<EntityType<T>> factory) {
		return entityTypes.register(name, factory);
	}

	@Override
	public <T extends LivingEntity> void registerAttributes(Supplier<EntityType<T>> type,
			Supplier<AttributeSupplier.Builder> attributes) {
		attributeHandlers.add(event -> event.put(type.get(), attributes.get().build()));
	}

	@Override
	public <T extends Mob> void registerSpawnPlacement(Supplier<EntityType<T>> type, SpawnPlacementType placement,
			Heightmap.Types heightmap, SpawnPlacements.SpawnPredicate<T> predicate) {
		placementHandlers.add(event -> event.register(type.get(), placement, heightmap, predicate,
				RegisterSpawnPlacementsEvent.Operation.REPLACE));
	}

	@Override
	public void registerFeature(String name, Supplier<MapCodec<? extends Feature>> factory) {
		features.register(name, factory);
	}

	@Override
	public Supplier<SoundEvent> registerSound(String name) {
		return sounds.register(name, () -> SoundEvent.createVariableRangeEvent(DuskholmMod.id(name)));
	}

	@Override
	public Path configDirectory() {
		return FMLPaths.CONFIGDIR.get();
	}

	private void onAttributes(EntityAttributeCreationEvent event) {
		attributeHandlers.forEach(handler -> handler.accept(event));
	}

	private void onPlacements(RegisterSpawnPlacementsEvent event) {
		placementHandlers.forEach(handler -> handler.accept(event));
	}
}
