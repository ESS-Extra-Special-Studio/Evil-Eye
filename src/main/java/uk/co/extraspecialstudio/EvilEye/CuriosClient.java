package uk.co.extraspecialstudio.EvilEye;

import top.theillusivec4.curios.api.client.CuriosRendererRegistry;
import uk.co.extraspecialstudio.EvilEye.registry.ModItems;

/**
 * Client-only Curios hooks (renderers, etc).
 */
public final class CuriosClient {

    private CuriosClient() {
        // utility class
    }

    public static void registerRenderers() {
        CuriosRendererRegistry.register(ModItems.EVIL_EYE.get(), EvilEyeCurioRenderer::new);
    }
}


