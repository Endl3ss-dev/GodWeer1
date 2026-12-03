package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class PlayerMotionPredictor implements MinecraftAccess {
   private static final Map<UUID, PlayerMotionPredictor.VelocitySample> velocitySamples = new HashMap<>();
   private static ClientLevel sampledLevel;
   private static final double НаФ = 1.0E-5;
   private static final double НаЮ = 1.0E-6;
   private static final double Наъ = 16.0;
   private static final double НаЛ = 0.75;
   private static final double НаO = 0.25;
   private static final double НаТ = 0.75;
   private static final double НаЧ = 0.25;
   private static final double Нав = 16.0;
   private static final double Наж = 1.0E-5;
   private static final double Нащ = 1.0E-5;
   private static final double На7 = 1.0E-5;
   private static final double Наl = 1.0E-5;
   private static final double Нао = 1.0E-5;
   private static final double НаЪ = 1.0E-5;

   public static boolean isInCobweb(Player player) {
      return player != null && intersectsCobweb(player.getBoundingBox());
   }

   public static boolean intersectsCobweb(AABB box) {
      if (MC.level == null) {
         return false;
      } else {
         for (BlockPos var2 : BlockPos.betweenClosed(
            Mth.floor(box.minX + 1.0E-5),
            Mth.floor(box.minY + 1.0E-5),
            Mth.floor(box.minZ + 1.0E-5),
            Mth.floor(box.maxX - 1.0E-5),
            Mth.floor(box.maxY - 1.0E-5),
            Mth.floor(box.maxZ - 1.0E-5)
         )) {
            if (MC.level.getBlockState(var2).is(Blocks.COBWEB)) {
               return true;
            }
         }

         return false;
      }
   }

   private static Vec3 estimateVelocity(Player player) {
      if (sampledLevel != MC.level) {
         velocitySamples.clear();
         sampledLevel = MC.level;
      }

      if (velocitySamples.size() > 128) {
         velocitySamples.clear();
      }

      int var1 = MC.player == null ? player.tickCount : MC.player.tickCount;
      Vec3 var2 = player.getPositionCodec().getBase();
      PlayerMotionPredictor.VelocitySample var3 = velocitySamples.get(player.getUUID());
      if (var3 != null && var3.tick == var1) {
         return var3.velocity;
      } else {
         Vec3 var4 = new Vec3(player.getX() - player.xo, player.getY() - player.yo, player.getZ() - player.zo);
         Vec3 var5 = player.getDeltaMovement();
         Vec3 var6 = var5.lengthSqr() > 1.0E-5 ? var5 : var4;
         int var7 = var1;
         if (var3 != null && var1 > var3.tick && var1 - var3.tick <= 5) {
            if (var2.distanceToSqr(var3.server) > 1.0E-6) {
               int var8 = Math.max(1, var1 - var3.serverTick);
               Vec3 var9 = var2.subtract(var3.server).scale(1.0 / (double)var8);
               if (var9.lengthSqr() <= 16.0) {
                  var6 = new Vec3(var9.x * 0.75 + var3.velocity.x * 0.25, var9.y, var9.z * 0.75 + var3.velocity.z * 0.25);
               }
            } else {
               var7 = var3.serverTick;
               if (var1 - var7 <= 2) {
                  var6 = var3.velocity;
               }
            }
         }

         if (!Double.isFinite(var6.lengthSqr()) || var6.lengthSqr() > 16.0) {
            var6 = Vec3.ZERO;
         }

         velocitySamples.put(player.getUUID(), new PlayerMotionPredictor.VelocitySample(var1, var7, var2, var6));
         return var6;
      }
   }

   public static AABB predictBox(Player player, int tickCount) {
      return player == null ? null : predictTicks(player, tickCount).getLast().box();
   }

   private PlayerMotionPredictor() {
   }

   public static List<MovementPredictor.TickPrediction> predictTicks(Player player, int tickCount) {
      return MC.level == null
         ? List.of(new MovementPredictor.TickPrediction(0, player.getBoundingBox(), player.onGround()))
         : MovementPredictor.predict(
            player.getBoundingBox(),
            estimateVelocity(player),
            player.onGround(),
            player.isNoGravity() ? 0.0 : player.getGravity(),
            tickCount,
            (var1x, var2) -> Entity.collideBoundingBox(player, var2, var1x, MC.level, List.of()),
            PlayerMotionPredictor::intersectsCobweb
         );
   }

   private static record VelocitySample(int tick, int serverTick, Vec3 server, Vec3 velocity) {
   }
}
