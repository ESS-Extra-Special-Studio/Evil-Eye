package uk.co.extraspecialstudio.EvilEye.registry;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import uk.co.extraspecialstudio.EvilEye.EvilCraftAddon;
import uk.co.extraspecialstudio.EvilEye.EvilEyeItem;

public class ModItems {

    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(EvilCraftAddon.MOD_ID);

    public static final DeferredHolder<Item, Item> EVIL_EYE =
            ITEMS.register("evil_eye", () -> new EvilEyeItem(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
