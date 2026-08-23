package uk.co.extraspecialstudio.EvilEye;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;

/**
 * Client-only config (rendering tweaks, etc).
 */
@Mod.EventBusSubscriber(modid = EvilCraftAddon.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class ClientConfig {

    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    /**
     * Internal config versioning.
     *
     * <p>We use this to migrate away from known-bad generated defaults without stomping on user tweaks.</p>
     */
    private static final int CURRENT_CONFIG_VERSION = 1;

    private static final ForgeConfigSpec.IntValue CONFIG_VERSION = BUILDER
            .comment("Internal config version used for automatic migrations. Do not edit.")
            .defineInRange("configVersion", 0, 0, 999);

    private static final ForgeConfigSpec.DoubleValue MONOCLE_OFFSET_X = BUILDER
            .comment("Monocle render X offset (left/right). Negative = left, positive = right.")
            .defineInRange("monocleOffsetX", -0.10D, -2.0D, 2.0D);

    private static final ForgeConfigSpec.DoubleValue MONOCLE_OFFSET_Y = BUILDER
            .comment("Monocle render Y offset (up/down).")
            .defineInRange("monocleOffsetY", -0.45D, -2.0D, 2.0D);

    private static final ForgeConfigSpec.DoubleValue MONOCLE_OFFSET_Z = BUILDER
            .comment("Monocle render Z offset (forward/back). More negative usually pushes outward from the face.")
            .defineInRange("monocleOffsetZ", -0.40D, -2.0D, 2.0D);

    private static final ForgeConfigSpec.DoubleValue MONOCLE_SCALE = BUILDER
            .comment("Monocle render scale.")
            .defineInRange("monocleScale", 0.30D, 0.05D, 4.0D);

    private static final ForgeConfigSpec.DoubleValue MONOCLE_ROT_X = BUILDER
            .comment("Monocle rotation around X in degrees.")
            .defineInRange("monocleRotXDeg", 5.0D, -180.0D, 180.0D);

    private static final ForgeConfigSpec.DoubleValue MONOCLE_ROT_Y = BUILDER
            .comment("Monocle rotation around Y in degrees.")
            .defineInRange("monocleRotYDeg", 0.0D, -180.0D, 180.0D);

    static final ForgeConfigSpec SPEC = BUILDER.build();

    // Safe defaults (used if config hasn't been loaded yet)
    public static double monocleOffsetX = -0.10D;
    public static double monocleOffsetY = -0.45D;
    public static double monocleOffsetZ = -0.40D;
    public static double monocleScale = 0.30D;
    public static double monocleRotXDeg = 5.0D;
    public static double monocleRotYDeg = 0.0D;

    private ClientConfig() {
        // utility class
    }

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {
        if (event.getConfig().getSpec() != SPEC) {
            return;
        }

        boolean changed = false;

        // One-time migration for a known-bad generated config where monocleOffsetZ got saved with the wrong sign.
        // We only do this if the rest of the values match our tuned defaults, to avoid overriding user customization.
        if (CONFIG_VERSION.get() < CURRENT_CONFIG_VERSION) {
            double x = MONOCLE_OFFSET_X.get();
            double y = MONOCLE_OFFSET_Y.get();
            double z = MONOCLE_OFFSET_Z.get();
            double scale = MONOCLE_SCALE.get();
            double rotX = MONOCLE_ROT_X.get();
            double rotY = MONOCLE_ROT_Y.get();

            if (approx(x, -0.10D)
                    && approx(y, -0.45D)
                    && approx(z, 0.40D) // wrong sign
                    && approx(scale, 0.30D)
                    && approx(rotX, 5.0D)
                    && approx(rotY, 0.0D)) {
                MONOCLE_OFFSET_Z.set(-0.40D);
                changed = true;
            }

            CONFIG_VERSION.set(CURRENT_CONFIG_VERSION);
            changed = true;
        }

        monocleOffsetX = MONOCLE_OFFSET_X.get();
        monocleOffsetY = MONOCLE_OFFSET_Y.get();
        monocleOffsetZ = MONOCLE_OFFSET_Z.get();
        monocleScale = MONOCLE_SCALE.get();
        monocleRotXDeg = MONOCLE_ROT_X.get();
        monocleRotYDeg = MONOCLE_ROT_Y.get();

        if (changed) {
            event.getConfig().save();
        }
    }

    private static boolean approx(double a, double b) {
        return Math.abs(a - b) <= 1.0E-6D;
    }
}


