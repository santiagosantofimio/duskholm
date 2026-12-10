package dev.santiagosantofimio.duskholm.world.feature;

import dev.santiagosantofimio.duskholm.registry.ModBlocks;
import com.mojang.serialization.Codec;
import dev.santiagosantofimio.duskholm.world.GeyserLaunch;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public final class HangingVinesFeature extends Feature<NoneFeatureConfiguration> {

	private static final int ATTEMPTS = 40;
	private static final int TOP = 200;

	public HangingVinesFeature(Codec<NoneFeatureConfiguration> codec) {
		super(codec);
	}

	@Override
	public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
		WorldGenLevel level = context.level();
		RandomSource random = context.random();
		BlockPos corner = context.origin();
		boolean placed = false;
		for (int attempt = 0; attempt < ATTEMPTS; attempt++) {
			BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos(corner.getX() + random.nextInt(16), TOP,
					corner.getZ() + random.nextInt(16));
			boolean ceiling = false;
			for (int y = TOP; y > GeyserLaunch.ISLANDS_BOTTOM; y--) {
				pos.setY(y);
				boolean empty = level.isEmptyBlock(pos);
				if (empty && ceiling) {
					Vines.hang(level, ModBlocks.LANTERN_VINE.get(), pos.immutable(), 2 + random.nextInt(6));
					placed = true;
					break;
				}
				ceiling = !empty && level.getBlockState(pos).isSolid();
			}
		}
		return placed;
	}
}
