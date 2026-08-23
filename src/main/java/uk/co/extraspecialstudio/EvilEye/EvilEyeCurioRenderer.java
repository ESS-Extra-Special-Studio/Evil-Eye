package uk.co.extraspecialstudio.EvilEye;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.client.ICurioRenderer;

/**
 * Renders the Evil Eye as a monocle over the player's eye.
 *
 * <p>These values are tuned for a "monocle" look (flush to the face, sitting over the LEFT eye as in the reference screenshots).
 * If you want it on the other eye, flip the sign of {@code OFFSET_X}.</p>
 */
public class EvilEyeCurioRenderer implements ICurioRenderer {

    private static final String SLOT_MONOCLE = "monocle";

    @Override
    public <T extends LivingEntity, M extends EntityModel<T>> void render(
            ItemStack stack,
            SlotContext slotContext,
            PoseStack poseStack,
            RenderLayerParent<T, M> renderLayerParent,
            MultiBufferSource buffer,
            int light,
            float limbSwing,
            float limbSwingAmount,
            float partialTicks,
            float ageInTicks,
            float netHeadYaw,
            float headPitch
    ) {
        LivingEntity entity = slotContext.entity();
        if (!(entity instanceof Player)) {
            return;
        }

        // Only render in our intended slot
        if (!SLOT_MONOCLE.equals(slotContext.identifier())) {
            return;
        }

        // We need a humanoid model to anchor to the head.
        M model = renderLayerParent.getModel();
        if (!(model instanceof HumanoidModel<?> humanoidModelRaw)) {
            return;
        }

        @SuppressWarnings("unchecked")
        HumanoidModel<LivingEntity> humanoidModel = (HumanoidModel<LivingEntity>) humanoidModelRaw;

        poseStack.pushPose();

        // Anchor to the head model part (this moves from body origin up to the head).
        ModelPart head = humanoidModel.head;
        head.translateAndRotate(poseStack);

        // If sneaking, Curios provides helpers for minor adjustments.
        ICurioRenderer.translateIfSneaking(poseStack, entity);
        ICurioRenderer.rotateIfSneaking(poseStack, entity);

        // Move to roughly eye position (left eye, per reference).
        poseStack.translate(ClientConfig.monocleOffsetX, ClientConfig.monocleOffsetY, ClientConfig.monocleOffsetZ);

        // Slight rotation to sit flatter against the face.
        poseStack.mulPose(Axis.YP.rotationDegrees((float) ClientConfig.monocleRotYDeg));
        poseStack.mulPose(Axis.XP.rotationDegrees((float) ClientConfig.monocleRotXDeg));

        // Scale down to monocle size.
        float scale = (float) ClientConfig.monocleScale;
        poseStack.scale(scale, scale, scale);

        var itemRenderer = Minecraft.getInstance().getItemRenderer();
        itemRenderer.renderStatic(
                entity,
                stack,
                ItemDisplayContext.HEAD,
                false,
                poseStack,
                buffer,
                entity.level(),
                light,
                OverlayTexture.NO_OVERLAY,
                0
        );

        poseStack.popPose();
    }
}
