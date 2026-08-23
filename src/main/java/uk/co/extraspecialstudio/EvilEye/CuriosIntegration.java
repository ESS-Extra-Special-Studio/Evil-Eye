package uk.co.extraspecialstudio.EvilEye;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fml.InterModComms;
import top.theillusivec4.curios.api.SlotTypeMessage;

/**
 * Curios slot registration (IMC).
 *
 * <p>On Curios 5.x (MC 1.20.1), the slot type must be registered via IMC for it to exist in the UI.
 * We still ship the datapack JSON under {@code data/curios/...} to set validators/icon/order.</p>
 */
@SuppressWarnings("removal")
public final class CuriosIntegration {

    public static final String CURIOS_MODID = "curios";
    public static final String SLOT_MONOCLE = "monocle";

    private CuriosIntegration() {
        // utility class
    }

    public static void registerSlotType() {
        InterModComms.sendTo(
                CURIOS_MODID,
                SlotTypeMessage.REGISTER_TYPE,
                () -> new SlotTypeMessage.Builder(SLOT_MONOCLE)
                        .size(1)
                        .icon(ResourceLocation.fromNamespaceAndPath(EvilCraftAddon.MOD_ID, "slot/curio_slot_monacle"))
                        .build()
        );
    }
}


