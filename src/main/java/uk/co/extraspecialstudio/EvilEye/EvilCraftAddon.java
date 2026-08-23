package uk.co.extraspecialstudio.EvilEye;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import uk.co.extraspecialstudio.EvilEye.registry.ModCreativeTabs;
import uk.co.extraspecialstudio.EvilEye.registry.ModItems;

@Mod(EvilCraftAddon.MOD_ID)
public class EvilCraftAddon {

    public static final String MOD_ID = "evil_eye_evilcraft_addon";

    public EvilCraftAddon(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        modContainer.registerConfig(ModConfig.Type.CLIENT, ClientConfig.SPEC);

        ModItems.register(modEventBus);
        ModCreativeTabs.register(modEventBus);

        modEventBus.addListener(this::onClientSetup);
    }

    private void onClientSetup(final FMLClientSetupEvent event) {
        event.enqueueWork(CuriosClient::registerRenderers);
    }
}
