package uk.co.extraspecialstudio.EvilEye;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import top.theillusivec4.curios.api.event.CurioEquipEvent;
import top.theillusivec4.curios.api.event.CurioUnequipEvent;
import uk.co.extraspecialstudio.EvilEye.registry.ModItems;

import java.util.Objects;

/**
 * Keeps {@link EvilEyeData}'s boolean in sync with the Curios equipped state.
 */
@Mod.EventBusSubscriber(modid = EvilCraftAddon.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class CuriosEventHandler {

    private CuriosEventHandler() {
        // utility class
    }

    @SubscribeEvent
    public static void onCurioEquip(CurioEquipEvent event) {
        ItemStack stack = event.getStack();
        if (!stack.is(Objects.requireNonNull(ModItems.EVIL_EYE.get(), "evilEyeItem"))) {
            return;
        }

        LivingEntity wearer = event.getSlotContext().entity();
        if (wearer instanceof Player player) {
            EvilEyeData.setEquipped(player, true);
        }
    }

    @SubscribeEvent
    public static void onCurioUnequip(CurioUnequipEvent event) {
        ItemStack stack = event.getStack();
        if (!stack.is(Objects.requireNonNull(ModItems.EVIL_EYE.get(), "evilEyeItem"))) {
            return;
        }

        LivingEntity wearer = event.getSlotContext().entity();
        if (wearer instanceof Player player) {
            EvilEyeData.setEquipped(player, false);
        }
    }
}


