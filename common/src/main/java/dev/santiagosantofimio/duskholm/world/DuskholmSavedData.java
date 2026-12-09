package dev.santiagosantofimio.duskholm.world;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;

public class DuskholmSavedData extends SavedData {

	private static final String NAME = "duskholm";
	private static final String KEY_BOSS_DEFEATED = "bossDefeatedCount";

	private int bossDefeatedCount;

	public static DuskholmSavedData get(MinecraftServer server) {
		return server.overworld().getDataStorage()
				.computeIfAbsent(new Factory<>(DuskholmSavedData::new, DuskholmSavedData::load, null), NAME);
	}

	private static DuskholmSavedData load(CompoundTag tag, HolderLookup.Provider provider) {
		DuskholmSavedData data = new DuskholmSavedData();
		data.bossDefeatedCount = tag.getInt(KEY_BOSS_DEFEATED);
		return data;
	}

	public int bossDefeatedCount() {
		return bossDefeatedCount;
	}

	public void markBossDefeated() {
		bossDefeatedCount++;
		setDirty();
	}

	@Override
	public CompoundTag save(CompoundTag tag, HolderLookup.Provider provider) {
		tag.putInt(KEY_BOSS_DEFEATED, bossDefeatedCount);
		return tag;
	}
}
