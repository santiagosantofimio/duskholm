package dev.santiagosantofimio.duskholm.world;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;

public class DuskholmSavedData extends SavedData {

	private static final String NAME = "duskholm";
	private static final String KEY_BOSS_DEFEATED = "bossDefeatedCount";

	private int bossDefeatedCount;

	public DuskholmSavedData() {
		super(NAME);
	}

	public static DuskholmSavedData get(MinecraftServer server) {
		return server.overworld().getDataStorage().computeIfAbsent(DuskholmSavedData::new, NAME);
	}

	@Override
	public void load(CompoundTag tag) {
		bossDefeatedCount = tag.getInt(KEY_BOSS_DEFEATED);
	}

	public int bossDefeatedCount() {
		return bossDefeatedCount;
	}

	public void markBossDefeated() {
		bossDefeatedCount++;
		setDirty();
	}

	@Override
	public CompoundTag save(CompoundTag tag) {
		tag.putInt(KEY_BOSS_DEFEATED, bossDefeatedCount);
		return tag;
	}
}
