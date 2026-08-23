package uk.co.extraspecialstudio.EvilEye.curio;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import top.theillusivec4.curios.api.CuriosApi;
import uk.co.extraspecialstudio.EvilEye.EvilEyeData;
import uk.co.extraspecialstudio.EvilEye.registry.ModItems;

/**
 * Utility to check if a LivingEntity has the Evil Eye equipped as a Curio.
 */
public final class EvilEyeCurioHelper {

    private EvilEyeCurioHelper() {}

    public static boolean hasEvilEyeEquipped(LivingEntity entity) {
        // Primary: Curios API (works even if another mod provides equivalent slots)
        boolean curiosSaysEquipped = CuriosApi.getCuriosInventory(entity)
                .flatMap(handler -> handler.findFirstCurio(ModItems.EVIL_EYE.get()))
                .map(result -> !result.stack().isEmpty())
                .orElse(false);

        if (curiosSaysEquipped) {
            return true;
        }

        // Fallback: our own synced flag set by Curios equip/unequip events
        // (keeps server behavior reliable if Curios helper APIs change).
        if (entity instanceof Player player) {
            return EvilEyeData.isEquipped(player);
        }

        return false;
    }
}
