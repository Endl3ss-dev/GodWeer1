package sg.ec;

import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Moves the player along a found route with ordinary position packets. Call from a cancelled {@link PlayerSyncEvent}.
 *
 * <p>The vanilla server accepts a move when the squared distance from the position at the start of
 * the server tick is at most {@code 100 * packets} (up to 5 packets). With equal steps this holds for
 * every packet count when a step is at most {@code 10 / sqrt(5) = 4.47} blocks.
 */
public final class RouteFollower implements MinecraftAccess {
   /** Every packet reports onGround, so falls of up to 3 blocks between packets deal no damage. */
   private static final double MAX_DESCENT = 2.9;
   private final BedRouteFinder route;
   private int routeIndex;

   public enum Progress {
      MOVING,
      ARRIVED,
      BLOCKED
   }

   public RouteFollower(BedRouteFinder route) {
      this.route = route;
   }

   public void restart() {
      this.routeIndex = -1;
   }

   public Progress advance(double stepDistance, int packets) {
      MC.player.setDeltaMovement(Vec3.ZERO);

      for (int packet = 0; packet < packets; packet++) {
         int next = this.findFarthestStep(stepDistance);
         if (next == this.routeIndex) {
            return Progress.BLOCKED;
         }

         this.routeIndex = next;
         double x = this.route.getRouteX(next);
         double y = this.route.getRouteY(next);
         double z = this.route.getRouteZ(next);
         SilentPacketSender.sendSilently(new Pos(x, y, z, true, false));
         MC.player.setPos(x, y, z);
         if (next == this.route.getRouteLength() - 1) {
            MC.player.setOnGround(true);
            return Progress.ARRIVED;
         }
      }

      return Progress.MOVING;
   }

   /** Any axis order of the server-side collision stays inside the swept box, so a free box is never "moved wrongly". */
   private int findFarthestStep(double maxDistance) {
      double x = MC.player.getX();
      double y = MC.player.getY();
      double z = MC.player.getZ();
      AABB current = BedRouteFinder.boxAt(x, y, z);
      int farthest = this.routeIndex;

      for (int index = this.routeIndex + 1; index < this.route.getRouteLength(); index++) {
         double nextX = this.route.getRouteX(index);
         double nextY = this.route.getRouteY(index);
         double nextZ = this.route.getRouteZ(index);
         double dx = nextX - x;
         double dy = nextY - y;
         double dz = nextZ - z;
         if (dx * dx + dy * dy + dz * dz > maxDistance * maxDistance
            || dy < -MAX_DESCENT
            || !MC.level.noCollision(MC.player, current.minmax(BedRouteFinder.boxAt(nextX, nextY, nextZ)))) {
            break;
         }

         farthest = index;
      }

      return farthest;
   }
}
