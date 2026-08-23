package uk.co.extraspecialstudio.EvilEye.vengeance;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import uk.co.extraspecialstudio.EvilEye.Config;
import uk.co.extraspecialstudio.EvilEye.EvilCraftAddon;
import uk.co.extraspecialstudio.EvilEye.curio.EvilEyeCurioHelper;

import java.util.List;

/**
 * Cancels EvilCraft vengeance spirit spawns unless a nearby player
 * is wearing the Evil Eye Curio.
 */
@Mod.EventBusSubscriber(modid = EvilCraftAddon.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class EvilEyeVengeanceHandler {

    // Registry ID for the evilcraft vengeance spirit entity
    private static final ResourceLocation VENGEANCE_SPIRIT_ID =
            ResourceLocation.fromNamespaceAndPath("evilcraft", "vengeance_spirit");

    private EvilEyeVengeanceHandler() {}

    /**
     * Run late so we can reliably apply our allow/deny decision even if other handlers run earlier.
     */
    @SubscribeEvent(priority = EventPriority.LOWEST)
    @SuppressWarnings("null")
    public static void onEntityJoinLevel(EntityJoinLevelEvent event) {
        Level level = event.getLevel();

        // Only do logic on the logical server
        if (level.isClientSide()) {
            return;
        }

        Entity entity = event.getEntity();

        // Quick exit: if this entity type doesn't match the vengeance spirit id, ignore it
        EntityType<?> type = entity.getType();
        ResourceLocation typeId = ForgeRegistries.ENTITY_TYPES.getKey(type);
        if (!VENGEANCE_SPIRIT_ID.equals(typeId)) {
            return;
        }

        // At this point we *know* this is an EvilCraft vengeance spirit
        ServerLevel serverLevel = (ServerLevel) level;

        // Find players in radius around the spawn location
        double radius = Config.vengeanceCheckRadius;
        AABB box = AABB.unitCubeFromLowerCorner(entity.position()).inflate(radius);
        List<ServerPlayer> players = serverLevel.getEntitiesOfClass(ServerPlayer.class, box);

        boolean allowed = players.stream().anyMatch(EvilEyeCurioHelper::hasEvilEyeEquipped);

        if (!allowed) {
            // Nobody with an Evil Eye nearby → cancel the spawn entirely
            event.setCanceled(true);
        }

        // If it's allowed, make sure this event isn't canceled by earlier handlers.
        // (Some mods cancel EntityJoinLevelEvent under certain conditions; for this entity we want "allowed" to mean it spawns.)
        if (allowed && event.isCanceled()) {
            event.setCanceled(false);
        }
    }
}


