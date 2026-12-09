package dev.santiagosantofimio.duskholm.registry;

import dev.santiagosantofimio.duskholm.block.DuskPortalBlock;
import dev.santiagosantofimio.duskholm.platform.Platforms;
import java.util.function.Supplier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public final class ModBlocks {

	public static Supplier<Block> PORTAL_FRAME;
	public static Supplier<Block> DUSK_PORTAL;

	private ModBlocks() {
	}

	public static void register() {
		PORTAL_FRAME = Platforms.get().registerBlock("portal_frame", () -> new Block(
				BlockBehaviour.Properties.of()
						.mapColor(MapColor.COLOR_PURPLE)
						.strength(4.0F, 30.0F)
						.sound(SoundType.DEEPSLATE_BRICKS)
						.requiresCorrectToolForDrops()));
		DUSK_PORTAL = Platforms.get().registerBlock("dusk_portal", () -> new DuskPortalBlock(
				BlockBehaviour.Properties.of()
						.mapColor(MapColor.COLOR_PURPLE)
						.noCollission()
						.noOcclusion()
						.strength(-1.0F)
						.sound(SoundType.GLASS)
						.lightLevel(state -> 11)
						.pushReaction(PushReaction.BLOCK)
						.noLootTable()));
	}
}
