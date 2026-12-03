package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.joml.Vector2f;

public final class RaycastHelper implements MinecraftAccess {
   private static final float НхМ = (float) (Math.PI / 180.0);
   private static final float Нхч = (float) (Math.PI / 180.0);
   private static final String Нхп = new String("This is a utility class and cannot be instantiated");

   public static HitResult ш(Vector2f var0, double var1) {
      Vec3 var3 = MC.player.getEyePosition(MC.getDeltaTracker().getGameTimeDeltaPartialTick(true));
      Vec3 var4 = Л(var0);
      Vec3 var5 = var3.add(var4.multiply(var1, var1, var1));
      Vec3 var6 = MC.player.getEyePosition(MC.getDeltaTracker().getGameTimeDeltaPartialTick(true));
      BlockHitResult var7 = MC.level.clip(new ClipContext(var3, var5, Block.COLLIDER, Fluid.NONE, MC.player));
      return Л(var7, var6, var1);
   }

   private static Vec3 Л(Vector2f var0) {
      float var1 = var0.y * (float) (Math.PI / 180.0);
      float var2 = -var0.x * (float) (Math.PI / 180.0);
      float var3 = Mth.cos((double)var2);
      float var4 = Mth.sin((double)var2);
      float var5 = Mth.cos((double)var1);
      float var6 = Mth.sin((double)var1);
      return new Vec3((double)(var4 * var5), (double)(-var6), (double)(var3 * var5));
   }

   private static BlockHitResult Л(ClipContext var0) {
      return (BlockHitResult)BlockGetter.traverseBlocks(var0.getFrom(), var0.getTo(), var0, (var0x, var1) -> null, var0x -> {
         Vec3 var1 = var0x.getFrom().subtract(var0x.getTo());
         return BlockHitResult.miss(var0x.getTo(), Direction.getApproximateNearest(var1.x, var1.y, var1.z), BlockPos.containing(var0x.getTo()));
      });
   }

   private static boolean Л(AABB var0, Vec3 var1, Vec3 var2, double var3) {
      boolean var5 = false;
      Optional var6 = var0.clip(var1, var2);
      if (var0.contains(var1)) {
         if (var3 >= 0.0) {
            var5 = true;
         }
      } else if (var6.isPresent()) {
         Vec3 var7 = (Vec3)var6.get();
         double var8 = var1.distanceToSqr(var7);
         if (var8 < var3 || var3 == 0.0) {
            var5 = true;
         }
      }

      return var5;
   }

   public static BlockHitResult Л(Entity var0) {
      return MC.level.clip(new ClipContext(MC.player.position(), var0.position(), Block.COLLIDER, Fluid.NONE, MC.player));
   }

   public static boolean Л(AABB var0, Vector2f var1, float var2) {
      Vec3 var3 = MC.player.getEyePosition(MC.getDeltaTracker().getGameTimeDeltaPartialTick(true));
      Vec3 var4 = Л(var1);
      Vec3 var5 = var3.add(var4.multiply((double)var2, (double)var2, (double)var2));
      double var6 = (double)var2;
      double var8 = Mth.square(var6);
      Vec3 var10 = MC.player.getEyePosition(MC.getDeltaTracker().getGameTimeDeltaPartialTick(true));
      BlockHitResult var11 = Л(new ClipContext(var3, var5, Block.COLLIDER, Fluid.NONE, MC.player));
      double var12 = var11.getLocation().distanceToSqr(var10);
      if (var11.getType() != Type.MISS) {
         var8 = var12;
         var6 = Math.sqrt(var12);
      }

      float var14 = 1.0F;
      return Л(var0, var10, var3.add(var4.multiply(var6, var6, var6)), var8);
   }

   private RaycastHelper() {
      throw new UnsupportedOperationException(Нхп);
   }

   private static HitResult Л(HitResult var0, Vec3 var1, double var2) {
      Vec3 var4 = var0.getLocation();
      if (!var4.closerThan(var1, var2)) {
         Vec3 var5 = var0.getLocation();
         Direction var6 = Direction.getApproximateNearest(var5.x - var1.x, var5.y - var1.y, var5.z - var1.z);
         return BlockHitResult.miss(var5, var6, BlockPos.containing(var5));
      } else {
         return var0;
      }
   }

   public static HitResult Л(Vector2f var0, double var1) {
      Vec3 var3 = MC.player.getEyePosition(MC.getDeltaTracker().getGameTimeDeltaPartialTick(true));
      Vec3 var4 = Л(var0);
      Vec3 var5 = var3.add(var4.multiply(var1, var1, var1));
      double var6 = var1;
      double var8 = Mth.square(var1);
      Vec3 var10 = MC.player.getEyePosition(MC.getDeltaTracker().getGameTimeDeltaPartialTick(true));
      BlockHitResult var11 = MC.level.clip(new ClipContext(var3, var5, Block.COLLIDER, Fluid.NONE, MC.player));
      double var12 = var11.getLocation().distanceToSqr(var10);
      if (var11.getType() != Type.MISS) {
         var8 = var12;
         var6 = Math.sqrt(var12);
      }

      float var14 = 1.0F;
      AABB var15 = MC.player.getBoundingBox().expandTowards(var4.scale(var6)).inflate(1.0, 1.0, 1.0);
      EntityHitResult var16 = ProjectileUtil.getEntityHitResult(
         MC.player, var10, var3.add(var4.multiply(var6, var6, var6)), var15, EntitySelector.CAN_BE_PICKED, var8
      );
      return var16 != null && var16.getLocation().distanceToSqr(var10) < var12 ? Л(var16, var10, var1) : Л(var11, var10, var1);
   }

   public static HitResult И(Vector2f var0, double var1) {
      Vec3 var3 = MC.player.getEyePosition(MC.getDeltaTracker().getGameTimeDeltaPartialTick(true));
      Vec3 var4 = Л(var0);
      Vec3 var5 = var3.add(var4.multiply(var1, var1, var1));
      double var6 = var1;
      double var8 = Mth.square(var1);
      Vec3 var10 = MC.player.getEyePosition(MC.getDeltaTracker().getGameTimeDeltaPartialTick(true));
      BlockHitResult var11 = Л(new ClipContext(var3, var5, Block.COLLIDER, Fluid.NONE, MC.player));
      double var12 = var11.getLocation().distanceToSqr(var10);
      if (var11.getType() != Type.MISS) {
         var8 = var12;
         var6 = Math.sqrt(var12);
      }

      float var14 = 1.0F;
      AABB var15 = MC.player.getBoundingBox().expandTowards(var4.scale(var6)).inflate(1.0, 1.0, 1.0);
      EntityHitResult var16 = ProjectileUtil.getEntityHitResult(
         MC.player, var10, var3.add(var4.multiply(var6, var6, var6)), var15, EntitySelector.CAN_BE_PICKED, var8
      );
      return var16 != null && var16.getLocation().distanceToSqr(var10) < var12 ? Л(var16, var10, var1) : Л(var11, var10, var1);
   }
}
