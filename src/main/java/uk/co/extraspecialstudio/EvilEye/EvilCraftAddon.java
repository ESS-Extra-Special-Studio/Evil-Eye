package uk.co.extraspecialstudio.EvilEye;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.InterModEnqueueEvent;
import uk.co.extraspecialstudio.EvilEye.registry.ModCreativeTabs;
import uk.co.extraspecialstudio.EvilEye.registry.ModItems;

@Mod(EvilCraftAddon.MOD_ID)
@SuppressWarnings("removal")
public class EvilCraftAddon {

    public static final String MOD_ID = "evil_eye_evilcraft_addon";

    public EvilCraftAddon() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, ClientConfig.SPEC);

        ModItems.register(modEventBus);
        ModCreativeTabs.register(modEventBus);

        // Curios slot registration (required for Curios 5.x UI slot creation)
        modEventBus.addListener(this::enqueueImc);

        modEventBus.addListener(this::onClientSetup);

        MinecraftForge.EVENT_BUS.register(this);
    }

    private void enqueueImc(final InterModEnqueueEvent event) {
        CuriosIntegration.registerSlotType();
    }

    private void onClientSetup(final FMLClientSetupEvent event) {
        event.enqueueWork(CuriosClient::registerRenderers);
    }
}
