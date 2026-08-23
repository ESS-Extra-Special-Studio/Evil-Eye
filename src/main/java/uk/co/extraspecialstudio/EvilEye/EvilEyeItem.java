package uk.co.extraspecialstudio.EvilEye;

import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import javax.annotation.Nonnull;
import java.util.Objects;

public class EvilEyeItem extends Item {

    public EvilEyeItem(Properties properties) {
        super(properties);
    }

    @Override
    @Nonnull
    public InteractionResultHolder<ItemStack> use(@Nonnull Level level, @Nonnull Player player, @Nonnull InteractionHand hand) {
        @Nonnull ItemStack stack = Objects.requireNonNull(player.getItemInHand(hand), "stack");

        // Publish behavior: do NOT toggle any hidden state on right-click.
        // The only supported way to "wear" the Evil Eye is equipping it in the Curios "monocle" slot.
        if (!level.isClientSide) {
            player.displayClientMessage(
                    Objects.requireNonNull(
                            Component.translatable("message.evil_eye_evilcraft_addon.equip_in_curios"),
                            "message"
                    ),
                    true
            );
        }

        return Objects.requireNonNull(InteractionResultHolder.success(stack), "result");
    }
}


