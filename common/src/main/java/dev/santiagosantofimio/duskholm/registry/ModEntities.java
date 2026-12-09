package dev.santiagosantofimio.duskholm.registry;

import dev.santiagosantofimio.duskholm.DuskholmMod;
import dev.santiagosantofimio.duskholm.entity.DuskSovereignEntity;
import dev.santiagosantofimio.duskholm.entity.GlimmerhenEntity;
import dev.santiagosantofimio.duskholm.entity.GloomhornEntity;
import dev.santiagosantofimio.duskholm.entity.ShadeEntity;
import dev.santiagosantofimio.duskholm.platform.Platform;
import dev.santiagosantofimio.duskholm.platform.Platforms;
import java.util.function.Supplier;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.level.levelgen.Heightmap;

public final class ModEntities {

	public static Supplier<EntityType<GlimmerhenEntity>> GLIMMERHEN;
	public static Supplier<EntityType<GloomhornEntity>> GLOOMHORN;
	public static Supplier<EntityType<ShadeEntity>> SHADE;
	public static Supplier<EntityType<DuskSovereignEntity>> DUSK_SOVEREIGN;

	private ModEntities() {
	}

	public static void register() {
		Platform platform = Platforms.get();
		GLIMMERHEN = platform.registerEntityType("glimmerhen", () -> EntityType.Builder
				.of(GlimmerhenEntity::new, MobCategory.CREATURE).sized(0.4F, 0.7F).clientTrackingRange(8)
				.build(ResourceKey.create(Registries.ENTITY_TYPE, DuskholmMod.id("glimmerhen"))));
		GLOOMHORN = platform.registerEntityType("gloomhorn", () -> EntityType.Builder
				.of(GloomhornEntity::new, MobCategory.CREATURE).sized(0.9F, 1.4F).clientTrackingRange(10)
				.build(ResourceKey.create(Registries.ENTITY_TYPE, DuskholmMod.id("gloomhorn"))));
		SHADE = platform.registerEntityType("shade", () -> EntityType.Builder
				.of(ShadeEntity::new, MobCategory.MONSTER).sized(0.6F, 1.95F).clientTrackingRange(8)
				.build(ResourceKey.create(Registries.ENTITY_TYPE, DuskholmMod.id("shade"))));
		DUSK_SOVEREIGN = platform.registerEntityType("dusk_sovereign", () -> EntityType.Builder
				.of(DuskSovereignEntity::new, MobCategory.MONSTER).sized(1.2F, 3.6F).clientTrackingRange(12)
				.fireImmune().build(ResourceKey.create(Registries.ENTITY_TYPE, DuskholmMod.id("dusk_sovereign"))));

		platform.registerAttributes(GLIMMERHEN, GlimmerhenEntity::createAttributes);
		platform.registerAttributes(GLOOMHORN, GloomhornEntity::createAttributes);
		platform.registerAttributes(SHADE, ShadeEntity::createAttributes);
		platform.registerAttributes(DUSK_SOVEREIGN, DuskSovereignEntity::createAttributes);

		platform.registerSpawnPlacement(GLIMMERHEN, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
				(type, level, reason, pos, random) -> level.getBlockState(pos.below()).isFaceSturdy(level, pos.below(), Direction.UP));
		platform.registerSpawnPlacement(GLOOMHORN, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
				(type, level, reason, pos, random) -> level.getBlockState(pos.below()).isFaceSturdy(level, pos.below(), Direction.UP));
		platform.registerSpawnPlacement(SHADE, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
				ShadeEntity::checkSpawn);
	}
}
