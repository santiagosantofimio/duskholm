package dev.santiagosantofimio.duskholm.world;

import com.mojang.serialization.Codec;
import dev.santiagosantofimio.duskholm.DuskholmMod;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.datafix.DataFixTypes;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

public class DuskholmSavedData extends SavedData {

	private static final Codec<DuskholmSavedData> CODEC = RecordCodecBuilder.create(instance -> instance
			.group(Codec.INT.optionalFieldOf("bossDefeatedCount", 0).forGetter(DuskholmSavedData::bossDefeatedCount))
			.apply(instance, DuskholmSavedData::new));

	private static final SavedDataType<DuskholmSavedData> TYPE = new SavedDataType<>(DuskholmMod.id("duskholm"), DuskholmSavedData::new,
			CODEC, DataFixTypes.LEVEL);

	private int bossDefeatedCount;

	public DuskholmSavedData() {
	}

	private DuskholmSavedData(int bossDefeatedCount) {
		this.bossDefeatedCount = bossDefeatedCount;
	}

	public static DuskholmSavedData get(MinecraftServer server) {
		return server.overworld().getDataStorage().computeIfAbsent(TYPE);
	}

	public int bossDefeatedCount() {
		return bossDefeatedCount;
	}

	public void markBossDefeated() {
		bossDefeatedCount++;
		setDirty();
	}
}
