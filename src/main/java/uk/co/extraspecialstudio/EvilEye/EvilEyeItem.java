package uk.co.extraspecialstudio.EvilEye;

import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class EvilEyeItem extends Item {

    public EvilEyeItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        // Publish behavior: do NOT toggle any hidden state on right-click.
        // The only supported way to "wear" the Evil Eye is equipping it in the Curios "monocle" slot.
        if (!level.isClientSide) {
            player.displayClientMessage(
                    Component.translatable("message.evil_eye_evilcraft_addon.equip_in_curios"),
                    true
            );
        }

        return InteractionResultHolder.success(stack);
    }
}
