package uk.co.extraspecialstudio.EvilEye.registry;

import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import uk.co.extraspecialstudio.EvilEye.EvilCraftAddon;
import uk.co.extraspecialstudio.EvilEye.EvilEyeItem;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, EvilCraftAddon.MOD_ID);

    public static final RegistryObject<Item> EVIL_EYE =
            ITEMS.register("evil_eye", () -> new EvilEyeItem(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
