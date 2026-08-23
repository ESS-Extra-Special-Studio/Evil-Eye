package uk.co.extraspecialstudio.EvilEye;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.entity.player.Player;

public final class EvilEyeData {
    private static final String ROOT_TAG = EvilCraftAddon.MOD_ID;
    private static final String KEY_EQUIPPED = "evil_eye_equipped";

    private EvilEyeData() {
        // utility class
    }

    public static boolean isEquipped(Player player) {
        CompoundTag persistent = player.getPersistentData();
        if (!persistent.contains(ROOT_TAG, Tag.TAG_COMPOUND)) {
            return false;
        }
        CompoundTag modTag = persistent.getCompound(ROOT_TAG);
        return modTag.getBoolean(KEY_EQUIPPED);
    }

    public static void setEquipped(Player player, boolean value) {
        CompoundTag persistent = player.getPersistentData();
        CompoundTag modTag = persistent.getCompound(ROOT_TAG);
        modTag.putBoolean(KEY_EQUIPPED, value);
        persistent.put(ROOT_TAG, modTag);
    }

    /** Toggles equipped state and returns the new value (true = now equipped). */
    public static boolean toggleEquipped(Player player) {
        boolean current = isEquipped(player);
        boolean next = !current;
        setEquipped(player, next);
        return next;
    }
}


