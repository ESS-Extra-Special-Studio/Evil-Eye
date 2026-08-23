package uk.co.extraspecialstudio.EvilEye.registry;

import uk.co.extraspecialstudio.EvilEye.EvilCraftAddon;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, EvilCraftAddon.MOD_ID);

    public static final RegistryObject<CreativeModeTab> EVIL_EYES =
            TABS.register("evil_eyes", () -> CreativeModeTab.builder()
                    .title(Component.translatable("creativeTab.evil_eye_evilcraft_addon.evil_eyes"))
                    .icon(() -> new ItemStack(ModItems.EVIL_EYE.get()))
                    .displayItems((params, output) -> output.accept(ModItems.EVIL_EYE.get()))
                    .build());

    public static void register(IEventBus eventBus) {
        TABS.register(eventBus);
    }
}
