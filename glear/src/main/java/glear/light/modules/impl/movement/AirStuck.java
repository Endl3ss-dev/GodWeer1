package glear.light.modules.impl.movement;

import glear.light.client.events.impl.client.UpdateEvent;
import glear.light.client.utils.eventbus.EventHandler;
import glear.light.modules.api.Category;
import glear.light.modules.api.Function;
import glear.light.modules.api.FunctionAdd;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.phys.Vec3;

/**
 * Freezes the player in mid-air.
 *
 * <p>Ported from the {@code AirStuckModule} of the Wild/Dimasik clients, reduced to the
 * generic "Обычный" mode: the player's movement packets are withheld
 * ({@code ConnectionMixin}), the local position is held at the spot where the module was
 * enabled, and on disable one position packet with that spot is sent so the server
 * re-syncs. The server-specific modes (ReallyWorld, RwTest, the 1.17.1 variant), the
 * chestplate-swap and elytra logic and the inventory-action pausing depend on subsystems
 * that are not part of this port and are not included.</p>
 */
@FunctionAdd(name = "AirStuck", alias = "AirStuck", category = Category.Movement,
        description = "Замораживает модель игрока в воздухе")
public class AirStuck extends Function {

    private static volatile AirStuck active;

    private volatile Vec3 frozenPos;
    private volatile LocalPlayer frozenPlayer;
    private volatile boolean releasing;

    /** Called from {@code ConnectionMixin}: true while movement packets must not be sent. */
    public static boolean shouldBlockMovementPacket() {
        AirStuck module = active;
        return module != null && module.frozenPos != null && !module.releasing;
    }

    @Override
    public void onEnable() {
        super.onEnable();
        LocalPlayer player = mc.player;
        if (player == null) {
            return;
        }
        frozenPos = player.position();
        frozenPlayer = player;
        active = this;
    }

    @Override
    public void onDisable() {
        super.onDisable();
        Vec3 pos = frozenPos;
        LocalPlayer player = mc.player;
        if (pos != null && player != null && player == frozenPlayer && mc.getConnection() != null) {
            releasing = true;
            try {
                mc.getConnection().send(new ServerboundMovePlayerPacket.PosRot(
                        pos.x, pos.y, pos.z, player.getYRot(), player.getXRot(),
                        player.onGround(), player.horizontalCollision));
            } finally {
                releasing = false;
            }
        }
        reset();
    }

    @EventHandler
    public void onUpdate(UpdateEvent event) {
        Vec3 pos = frozenPos;
        if (pos == null) {
            return;
        }
        LocalPlayer player = mc.player;
        if (player == null || player != frozenPlayer) {
            // Changed world or died: drop the freeze without sending anything.
            reset();
            return;
        }
        player.setDeltaMovement(Vec3.ZERO);
        player.setPos(pos.x, pos.y, pos.z);
    }

    private void reset() {
        frozenPos = null;
        frozenPlayer = null;
        if (active == this) {
            active = null;
        }
    }
}
