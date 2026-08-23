package uk.co.extraspecialstudio.EvilEye;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;

@Mod.EventBusSubscriber(modid = EvilCraftAddon.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class Config {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    private static final ForgeConfigSpec.DoubleValue VENGEANCE_CHECK_RADIUS = BUILDER
            .comment("How far from a vengeance spirit spawn point we search for players wearing the Evil Eye Curio.")
            .defineInRange("vengeanceCheckRadius", 48.0D, 0.0D, 256.0D);

    static final ForgeConfigSpec SPEC = BUILDER.build();

    // Safe defaults (used if config hasn't been loaded yet)
    public static double vengeanceCheckRadius = 48.0D;

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {
        if (event.getConfig().getSpec() != SPEC) {
            return;
        }
        vengeanceCheckRadius = VENGEANCE_CHECK_RADIUS.get();
    }
}
