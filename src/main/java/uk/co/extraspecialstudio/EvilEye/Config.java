package uk.co.extraspecialstudio.EvilEye;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

@EventBusSubscriber(modid = EvilCraftAddon.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    private static final ModConfigSpec.DoubleValue VENGEANCE_CHECK_RADIUS = BUILDER
            .comment("How far from a vengeance spirit spawn point we search for players wearing the Evil Eye Curio.")
            .defineInRange("vengeanceCheckRadius", 48.0D, 0.0D, 256.0D);

    static final ModConfigSpec SPEC = BUILDER.build();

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
