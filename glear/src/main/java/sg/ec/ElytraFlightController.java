package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import net.minecraft.SharedConstants;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.animal.happyghast.HappyGhast;
import net.minecraft.world.entity.monster.Shulker;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import sg.mx.LivingEntityAccessor;

public final class ElytraFlightController implements MinecraftAccess {
   private Object field_410__Object_yenjub;
   private boolean Е9;
   private int Нв = Integer.MIN_VALUE;
   private int Нж = Integer.MIN_VALUE;
   private int Нщ = Integer.MIN_VALUE;
   private int Н7 = Integer.MIN_VALUE;
   private int Нl = Integer.MIN_VALUE;
   private int Но;
   private Vec3 field_410__Vec3_1tpvibv;
   private float На;
   private float Нс;
   private boolean Ек;
   private static final int ЩЯр = Integer.MIN_VALUE;
   private static final int ЩЯГ = Integer.MIN_VALUE;
   private static final int ЩЯт = Integer.MIN_VALUE;
   private static final int ЩЯА = Integer.MIN_VALUE;
   private static final int ЩЯг = Integer.MIN_VALUE;
   private static final int ЩЯЖ = Integer.MIN_VALUE;
   private static final int ЩЯЭ = Integer.MIN_VALUE;
   private static final double ЩЯЙ = 1.0E-8;
   private static final double ЩЯФ = 0.5;
   private static final double ЩЯЮ = 0.05;
   private static final double ЩЯъ = 0.03;
   private static final double ЩЯЛ = 0.03;
   private static final double ЩЯO = 5.0;
   private static final double ЩЯТ = 0.1;
   private static final double ЩЯЧ = 0.2;
   private static final double ЩЯв = 3.0;
   private static final double ЩЯж = 0.02;
   private static final double ЩЯщ = 0.03;
   private static final double ЩЯ7 = 2.0E-4;
   private static final double ЩЯl = 1.0E-5;
   private static final int ЩЯо = Integer.MIN_VALUE;
   private static final int ЩЯЪ = Integer.MIN_VALUE;

   public void И(FireworkBoostEvent var1) {
      if (MC.player != null && var1.getEntity() == MC.player) {
         if (this.Нl != MC.player.tickCount) {
            this.field_410__Vec3_1tpvibv = var1.getCurrentVelocity();
            this.Нl = MC.player.tickCount;
            this.Но = 1;
         } else {
            this.Но++;
         }
      }
   }

   public void ь(Packet<?> var1) {
      if (MC.player != null
         && (var1 instanceof ClientboundPlayerPositionPacket || var1 instanceof ClientboundSetEntityMotionPacket var2 && var2.id() == MC.player.getId())) {
         this.бЬ();
      }
   }

   public void И(GlidingVelocityEvent var1) {
      if (MC.player != null && MC.level != null && MC.player.isFallFlying()) {
         AttackAuraModule var2 = DimasikClient.getInstance().getManagers().getModules().getAttackAura();
         if (!var2.isEnabled() || var2.method_420__LivingEntity_2zo57r() == null || !var2.诶и()) {
            int var3 = MC.player.tickCount;
            if (this.field_410__Vec3_1tpvibv != null
               && (long)var3 - (long)this.Нl == 1L
               && this.Но > 0
               && this.Н7 != var3
               && !MC.player.isInWater()
               && !MC.player.isInLava()
               && !MC.player.onGround()
               && !MC.player.onClimbable()
               && !MC.player.isPassenger()
               && !MC.player.isSpectator()
               && !MC.player.getAbilities().flying
               && !this.Ит()) {
               this.Н7 = var3;
               float var4 = MC.player.getYRot();
               float var5 = MC.player.getXRot();
               Vec3 var6 = Vec3.directionFromRotation(var5, var4);
               Vec3 var7 = this.Ек ? Vec3.directionFromRotation(this.Нс, this.На) : var6;
               double var8 = ((LivingEntityAccessor)MC.player).dimasik$getEffectiveGravity();
               boolean var10 = MC.player.hasEffect(MobEffects.SLOW_FALLING);
               Vec3 var11 = MC.player.getDeltaMovement();
               Vec3 var12 = ElytraMovementMath.Ъ(var11, var6, var5, var11.y, var8, var10, false);
               if (!(var12.distanceToSqr(var1.getVelocity()) > 1.0E-8)) {
                  AABB var13 = MC.player.getBoundingBox();
                  Predicate<Entity> var14 = EntitySelector.pushableBy(MC.player);

                  for (Entity var16 : MC.level.getEntities(MC.player, var13.inflate(1.0))) {
                     if (var16 instanceof AbstractBoat || var16 instanceof Shulker || var16 instanceof HappyGhast) {
                        this.Нщ = var3;
                     }

                     if (var14.test(var16) && var16.getBoundingBox().intersects(var13.inflate(0.5))) {
                        this.Нж = var3;
                     }
                  }

                  double var28 = ь(this.Нж, var3, 3) ? 0.05 : 0.0;
                  double var17 = 0.0;
                  if (ь(this.Нщ, var3, 2)) {
                     var28 += 0.03;
                     var17 += 0.03;
                  }

                  if (ь(this.Нв, var3, 4)) {
                     double var19 = 1.0 - (double)(var3 - this.Нв) / 5.0;
                     var28 += 0.1 * var19;
                     var17 += 0.2 * var19;
                  }

                  double var29 = Math.max(var11.length(), this.field_410__Vec3_1tpvibv.length()) + 3.0;
                  AABB var21 = var13.inflate(var29);
                  List<VoxelShape> var22 = MC.level.getEntityCollisions(MC.player, var21);
                  UnaryOperator<Vec3> var23 = MC.level.noCollision(MC.player, var21)
                     ? UnaryOperator.identity()
                     : var2x -> Entity.collideBoundingBox(MC.player, var2x, var13, MC.level, var22);
                  ProtocolVersion var24 = ClientProtocolVersion.getTargetVersion();
                  int var25 = var24 == null ? SharedConstants.getCurrentVersion().protocolVersion() : var24.getVersion();
                  ElytraFlightInput var26 = new ElytraFlightInput(
                     this.field_410__Vec3_1tpvibv,
                     var6,
                     var7,
                     var5,
                     var8,
                     var10,
                     this.Но,
                     0.02,
                     var28,
                     var17,
                     var25 < 758 ? 0.03 : 2.0E-4,
                     var25 < 758,
                     var25 < 766,
                     var25 >= 770,
                     ь(this.Нщ, var3, 3)
                  );
                  ElytraMovementCandidate var27 = ElytraMovementMath.Ъ(var26, null, var23);
                  if (var27 != null && ElytraMovementMath.ь(var27.velocity())) {
                     var1.setVelocity(var27.velocity());
                  }
               }
            }
         }
      } else {
         this.бЬ();
      }
   }

   public void бЬ() {
      this.field_410__Object_yenjub = null;
      this.Е9 = false;
      this.Нв = this.Нж = this.Нщ = this.Н7 = this.Нl = Integer.MIN_VALUE;
      this.Но = 0;
      this.field_410__Vec3_1tpvibv = null;
      this.Ек = false;
   }

   private static boolean ь(int var0, int var1, int var2) {
      return var0 != Integer.MIN_VALUE && var1 >= var0 && (long)var1 - (long)var0 <= (long)var2;
   }

   private boolean Ит() {
      AABB var1 = MC.player.getBoundingBox().deflate(1.0E-5);

      for (BlockPos var3 : BlockPos.betweenClosed(
         Mth.floor(var1.minX), Mth.floor(var1.minY), Mth.floor(var1.minZ), Mth.floor(var1.maxX), Mth.floor(var1.maxY), Mth.floor(var1.maxZ)
      )) {
         BlockState var4 = MC.level.getBlockState(var3);
         if (var4.is(Blocks.COBWEB) || var4.is(Blocks.SWEET_BERRY_BUSH) || var4.is(Blocks.POWDER_SNOW)) {
            return true;
         }
      }

      return false;
   }

   public void бХ() {
      if (MC.player != null && MC.level != null) {
         if (this.field_410__Object_yenjub != MC.level) {
            this.бЬ();
            this.field_410__Object_yenjub = MC.level;
            this.Е9 = MC.player.isFallFlying();
         }

         boolean var1 = MC.player.isFallFlying();
         if (var1 && !this.Е9) {
            this.Нв = MC.player.tickCount;
         }

         if (!var1) {
            this.Нl = Integer.MIN_VALUE;
            this.Но = 0;
            this.field_410__Vec3_1tpvibv = null;
            this.Нв = Integer.MIN_VALUE;
         }

         this.Е9 = var1;
      } else {
         this.бЬ();
      }
   }

   public void И(Packet<?> var1) {
      if (var1 instanceof ServerboundMovePlayerPacket var2 && var2.hasRotation()) {
         this.На = var2.getYRot(this.На);
         this.Нс = var2.getXRot(this.Нс);
         this.Ек = true;
      }
   }
}
