package dev.santiagosantofimio.duskholm.forge;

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
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.loading.FMLPaths;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public final class ForgePlatform implements Platform {

	private final IEventBus modBus;
	private final DeferredRegister<Block> blocks = DeferredRegister.create(ForgeRegistries.BLOCKS, DuskholmMod.MOD_ID);
	private final DeferredRegister<Item> items = DeferredRegister.create(ForgeRegistries.ITEMS, DuskholmMod.MOD_ID);
	private final DeferredRegister<EntityType<?>> entities = DeferredRegister.create(ForgeRegistries.ENTITIES, DuskholmMod.MOD_ID);
	private final DeferredRegister<Feature<?>> features = DeferredRegister.create(ForgeRegistries.FEATURES, DuskholmMod.MOD_ID);
	private final DeferredRegister<SoundEvent> sounds = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, DuskholmMod.MOD_ID);
	private final List<Consumer<EntityAttributeCreationEvent>> attributeConsumers = new ArrayList<>();

	public ForgePlatform(IEventBus modBus) {
		this.modBus = modBus;
	}

	public void finish() {
		blocks.register(modBus);
		items.register(modBus);
		entities.register(modBus);
		features.register(modBus);
		sounds.register(modBus);
		modBus.addListener((EntityAttributeCreationEvent event) -> attributeConsumers.forEach(consumer -> consumer.accept(event)));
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
	public <T extends Entity> Supplier<EntityType<T>> registerEntityType(String name, Supplier<EntityType<T>> factory) {
		return entities.register(name, factory);
	}

	@Override
	public <T extends LivingEntity> void registerAttributes(Supplier<EntityType<T>> type,
			Supplier<AttributeSupplier.Builder> attributes) {
		attributeConsumers.add(event -> event.put(type.get(), attributes.get().build()));
	}

	@Override
	public <T extends Mob> void registerSpawnPlacement(Supplier<EntityType<T>> type, Heightmap.Types heightmap,
			SpawnPlacements.SpawnPredicate<T> predicate) {
		SpawnPlacements.register(type.get(), SpawnPlacements.Type.ON_GROUND, heightmap, predicate);
	}

	@Override
	public void registerFeature(String name, Supplier<Feature<?>> factory) {
		features.register(name, factory);
	}

	@Override
	public CreativeModeTab createTab(String name, Supplier<ItemStack> icon) {
		return new CreativeModeTab(name) {
			@Override
			public ItemStack makeIcon() {
				return icon.get();
			}
		};
	}

	@Override
	public Item createSpawnEgg(Supplier<EntityType<? extends Mob>> type, int primaryColor, int secondaryColor,
			Item.Properties properties) {
		return new ForgeSpawnEggItem(type, primaryColor, secondaryColor, properties);
	}

	@Override
	public Supplier<SoundEvent> registerSound(String name) {
		return sounds.register(name, () -> new SoundEvent(DuskholmMod.id(name)));
	}

	@Override
	public Path configDirectory() {
		return FMLPaths.CONFIGDIR.get();
	}
}
