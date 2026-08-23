package uk.co.extraspecialstudio.EvilEye;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import top.theillusivec4.curios.api.event.CurioChangeEvent;
import uk.co.extraspecialstudio.EvilEye.registry.ModItems;

/**
 * Keeps {@link EvilEyeData}'s boolean in sync with the Curios equipped state.
 */
@EventBusSubscriber(modid = EvilCraftAddon.MOD_ID)
public final class CuriosEventHandler {

    private CuriosEventHandler() {
        // utility class
    }

    @SubscribeEvent
    public static void onCurioChange(CurioChangeEvent event) {
        ItemStack from = event.getFrom();
        ItemStack to = event.getTo();
        boolean fromEye = from.is(ModItems.EVIL_EYE.get());
        boolean toEye = to.is(ModItems.EVIL_EYE.get());

        if (!fromEye && !toEye) {
            return;
        }

        LivingEntity wearer = event.getEntity();
        if (!(wearer instanceof Player player)) {
            return;
        }

        if (toEye) {
            EvilEyeData.setEquipped(player, true);
        } else if (fromEye) {
            EvilEyeData.setEquipped(player, false);
        }
    }
}
