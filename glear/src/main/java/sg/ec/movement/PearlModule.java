package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.joml.Vector2f;

public class PearlModule extends Module {
   private static final int тг = 320;
   private static final double сВ = 0.0;
   private static final double сЬ = 0.0;
   private static final double сУ = 0.0;
   private static final double сб = 0.0;
   private static final double сС = 0.0;
   private static final double сд = 0.0;
   private static final double сИ = 0.0;
   private static final double с9 = 0.0;
   private static final int тЖ = 0;
   private static final double ск = 0.0;
   private static final float тз = 0.0F;
   private static final float тр = 0.0F;
   private final SliderSetting distanceSetting;
   private final ModeSetting hitPointSetting;
   private final BooleanSetting rotateHeadSetting;
   private final BooleanSetting stopBeforeThrowSetting;
   private final BooleanSetting searchNearbyBlockSetting;
   private final BooleanSetting avoidEntitiesSetting;
   private final PearlModule.AimState З;
   private boolean фЬ;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private static final String MODULE_NAME = new String("Pearl");
   private static final String MODULE_DESCRIPTION = new String("Кидает пёрку под углом в блок чтобы войти внутрь");
   private static final String ЗЕА = new String("Дистанция");
   private static final float ЗЕг = 5.0F;
   private static final float ЗЕЖ = 1.5F;
   private static final float ЗЕЭ = 12.0F;
   private static final float ЗЕЙ = 0.5F;
   private static final String ЗЕФ = new String("Точка попадания");
   private static final String ЗЕЮ = new String("Низ блока");
   private static final String ЗЕъ = new String("Центр блока");
   private static final String ЗЕЛ = new String("Верх блока");
   private static final String ЗЕO = new String("Поворачивать голову");
   private static final String ЗЕТ = new String("Останавливаться перед броском");
   private static final String ЗЕЧ = new String("Искать блок рядом");
   private static final String ЗЕв = new String("Не кидать в энтити");
   private static final double ЗЕж = Double.MAX_VALUE;
   private static final double ЗЕщ = 4.0;
   private static final double ЗЕ7 = 0.5;
   private static final double ЗЕl = 0.5;
   private static final double ЗЕо = 0.5;
   private static final String ЗЕЪ = new String("Низ блока");
   private static final double ЗЕй = -0.35;
   private static final String ЗЕЯ = new String("Верх блока");
   private static final double ЗЕЦ = 0.35;
   private static final double ЗЕ4 = 0.02;
   private static final double ЗЕя = 0.98;
   private static final double ЗЕ5 = 0.02;
   private static final double ЗЕэ = 0.98;
   private static final double ЗЕ2 = 0.02;
   private static final double ЗЕ6 = 0.98;
   private static final float ЗЕ8 = -70.0F;
   private static final float ЗЕю = 70.0F;
   private static final float ЗЕм = -45.0F;
   private static final float ЗЕь = 45.0F;
   private static final float ЗЕи = -70.0F;
   private static final float ЗЕе = 70.0F;
   private static final float ЗЕМ = 5.0F;
   private static final float ЗЕч = 5.0F;
   private static final float ЗЕп = 1.5F;
   private static final float ЗЕЫ = -90.0F;
   private static final float ЗЕ诶 = 90.0F;
   private static final float ЗЕБ = 1.5F;
   private static final float ЗЕ西 = -90.0F;
   private static final float ЗЕК = 90.0F;
   private static final float ЗЕ弟 = -1.0F;
   private static final float ЗЕО = 0.1F;
   private static final float ЗЕВ = 0.05F;
   private static final float ЗЕЬ = -90.0F;
   private static final float ЗЕУ = 90.0F;
   private static final float ЗЕб = (float) (Math.PI / 180.0);
   private static final float ЗЕС = (float) (Math.PI / 180.0);
   private static final double ЗЕд = 1.5;
   private static final double ЗЕИ = 0.1;
   private static final double ЗЕ9 = 0.8;
   private static final double ЗЕк = 0.99;
   private static final double ЗЕ3 = -0.03;
   private static final double ЗЕ衣 = 1.3;
   private static final double ЗЕХ = Double.MAX_VALUE;
   private static final double ЗЕ1 = 0.3;
   private static final double ЗЕн = 0.1;

   private BlockPos Н(double var1) {
      BlockPos var3 = MC.player.blockPosition();
      Vec3 sx = MC.player.getEyePosition();
      int sxx = (int)Math.ceil(var1);
      BlockPos sxxx = null;
      double sxxxx = Double.MAX_VALUE;

      for (int sxxxxx = -sxx; sxxxxx <= sxx; sxxxxx++) {
         for (int sxxxxxx = -3; sxxxxxx <= 3; sxxxxxx++) {
            for (int sxxxxxxx = -sxx; sxxxxxxx <= sxx; sxxxxxxx++) {
               BlockPos sxxxxxxxx = new BlockPos(var3.getX() + sxxxxx, var3.getY() + sxxxxxx, var3.getZ() + sxxxxxxx);
               if (this.method_36_448(sxxxxxxxx) && this.method_36_412(sxxxxxxxx)) {
                  Vec3 sxxxxxxxxx = Vec3.atCenterOf(sxxxxxxxx);
                  double sxxxxxxxxxx = sx.distanceToSqr(sxxxxxxxxx);
                  if (!(sxxxxxxxxxx > var1 * var1)) {
                     double sxxxxxxxxxxx = sxxxxxxxxxx - (sx.y - sxxxxxxxxx.y) * 4.0;
                     if (!(sxxxxxxxxxxx >= sxxxx)) {
                        sxxxx = sxxxxxxxxxxx;
                        sxxx = sxxxxxxxx;
                     }
                  }
               }
            }
         }
      }

      return sxxx;
   }

   private boolean method_36_412(BlockPos var1) {
      for (Direction var5 : Direction.values()) {
         BlockState var6 = MC.level.getBlockState(var1.relative(var5));
         if (var6.isAir() || var6.canBeReplaced()) {
            return true;
         }
      }

      return false;
   }

   private Vec3 Ч() {
      double var1 = (double)this.distanceSetting.getValue().floatValue();
      Vec3 var3 = MC.player.getEyePosition();
      Vec3 var4 = var3.add(MC.player.getLookAngle().scale(var1));
      BlockHitResult var5 = MC.level.clip(new ClipContext(var3, var4, Block.COLLIDER, Fluid.NONE, MC.player));
      if (var5.getType() == Type.BLOCK && this.method_36_448(var5.getBlockPos())) {
         return this.method_4f__Vec3_1tpvibv(this.Г(var5.getBlockPos()));
      } else if (!this.searchNearbyBlockSetting.getValue()) {
         return null;
      } else {
         BlockPos var6 = this.Н(var1);
         return var6 == null ? null : this.method_4f__Vec3_1tpvibv(var6);
      }
   }

   public PearlModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.distanceSetting = new SliderSetting(ЗЕА, 5.0F, 1.5F, 12.0F).withStep(0.5F);
      this.hitPointSetting = new ModeSetting(ЗЕФ, new SettingOption(ЗЕЮ), new SettingOption(ЗЕъ), new SettingOption(ЗЕЛ));
      this.rotateHeadSetting = new BooleanSetting(ЗЕO, true);
      this.stopBeforeThrowSetting = new BooleanSetting(ЗЕТ, true);
      this.searchNearbyBlockSetting = new BooleanSetting(ЗЕЧ, true);
      this.avoidEntitiesSetting = new BooleanSetting(ЗЕв, true);
      this.З = new PearlModule.AimState();
      this.playerTickEventListener = this::НР;
      this.addSettings(
         new Setting[]{
            this.distanceSetting,
            this.hitPointSetting,
            this.rotateHeadSetting,
            this.stopBeforeThrowSetting,
            this.searchNearbyBlockSetting,
            this.avoidEntitiesSetting
         }
      );
   }

   @Override
   public void onDisable() {
      this.фЬ = false;
      this.К2();
      super.onDisable();
   }

   private Vec3 у() {
      return new Vec3(MC.player.getX(), MC.player.getEyeY() - 0.1, MC.player.getZ());
   }

   private boolean method_36_448(BlockPos var1) {
      BlockState var2 = MC.level.getBlockState(var1);
      if (!var2.isAir() && !var2.canBeReplaced()) {
         return !var2.getFluidState().isEmpty() ? false : var2.isCollisionShapeFullBlock(MC.level, var1);
      } else {
         return false;
      }
   }

   private BlockPos Г(BlockPos var1) {
      int var2 = MC.player.blockPosition().getY();
      BlockPos var3 = var1.immutable();

      for (int var4 = 0; var4 < 6; var4++) {
         BlockPos var5 = var3.below();
         if (var5.getY() < var2 || !this.method_36_448(var5)) {
            break;
         }

         var3 = var5;
      }

      return var3;
   }

   private void Н(PearlModule.RotationState var1) {
      int var2 = TrackedInventoryActions.findItemMenuSlot(Items.ENDER_PEARL);
      if (var2 != -1) {
         float var3 = MC.player.getYRot();
         float var4 = MC.player.getXRot();
         RequestedRotationService var5 = DimasikClient.getInstance().getServices().getRequestedRotationService();
         if (this.rotateHeadSetting.getValue()) {
            this.З.method_34(var1.必В, var1.必Ь);
            DimasikClient.getInstance().getManagers().getRotationRequests().setUnprioritizedStrategy(this.З);
         }

         MC.player.setYRot(var1.必В);
         MC.player.setXRot(var1.必Ь);
         SilentPacketSender.sendSilently(
            new PosRot(MC.player.getX(), MC.player.getY(), MC.player.getZ(), var1.必В, var1.必Ь, MC.player.onGround(), MC.player.horizontalCollision)
         );
         if (TrackedInventoryActions.isHotbarMenuSlot(var2)) {
            TrackedInventoryActions.sendSelectedSlot(TrackedInventoryActions.toInventorySlot(var2));
            MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND);
            TrackedInventoryActions.sendSelectedSlot(MC.player.getInventory().selected);
         } else {
            int var6 = MC.player.getInventory().selected;
            TrackedInventoryActions.swapWithHotbar(8, var2);
            TrackedInventoryActions.sendSelectedSlot(8);
            MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND);
            TrackedInventoryActions.sendSelectedSlot(var6);
            TrackedInventoryActions.swapWithHotbar(8, var2);
         }

         if (this.rotateHeadSetting.getValue()) {
            this.К2();
         } else {
            MC.player.setYRot(var3);
            MC.player.setXRot(var4);
            var5.getAppliedRotation().set(var3, var4);
         }
      }
   }

   private PearlModule.RotationState Н(Vec3 var1) {
      Vec3 var2 = this.у();
      Vec3 var3 = this.А();
      float var4 = (float)(var1.x - var2.x);
      float var5 = (float)(var1.z - var2.z);
      float var6 = (float)Math.toDegrees(Math.atan2((double)(-var4), (double)var5));
      PearlModule.RotationState var7 = null;

      for (float var8 = -70.0F; var8 <= 70.0F; var8++) {
         PearlModule.RotationState var9 = this.Н(var2, var3, var1, var6, var8);
         if (var9 != null && (var7 == null || var9.НИ < var7.НИ)) {
            var7 = var9;
         }
      }

      if (var7 == null) {
         return null;
      } else {
         if (var7.НИ > 1.0) {
            PearlModule.RotationState var13 = null;

            for (float var15 = -45.0F; var15 <= 45.0F; var15 += 5.0F) {
               for (float var10 = -70.0F; var10 <= 70.0F; var10 += 5.0F) {
                  PearlModule.RotationState var11 = this.Н(var2, var3, var1, var6 + var15, var10);
                  if (var11 != null && (var13 == null || var11.НИ < var13.НИ)) {
                     var13 = var11;
                  }
               }
            }

            if (var13 != null && var13.НИ < var7.НИ) {
               var7 = var13;
            }
         }

         float var14 = Mth.clamp(var7.必Ь - 1.5F, -90.0F, 90.0F);
         float var16 = Mth.clamp(var7.必Ь + 1.5F, -90.0F, 90.0F);

         for (float var17 = var14; var17 <= var16; var17 += 0.05F) {
            for (float var18 = -1.0F; var18 <= 1.0F; var18 += 0.1F) {
               PearlModule.RotationState var12 = this.Н(var2, var3, var1, var7.必В + var18, var17);
               if (var12 != null && var12.НИ < var7.НИ) {
                  var7 = var12;
               }
            }
         }

         return var7.НИ > 1.0 ? null : var7;
      }
   }

   private boolean К(Vec3 var1) {
      BlockPos var2 = BlockPos.containing(var1);
      FluidState var3 = MC.level.getFluidState(var2);
      return var3.is(FluidTags.WATER) && (double)var3.getHeight(MC.level, var2) > 0.0;
   }

   private Vec3 Н(BlockPos var1, Vec3 var2) {
      double var3 = 0.0;
      if (this.hitPointSetting.is(ЗЕЪ)) {
         var3 = -0.35;
      } else if (this.hitPointSetting.is(ЗЕЯ)) {
         var3 = 0.35;
      }

      return this.ш(var1, var2.add(0.0, var3, 0.0));
   }

   private PearlModule.RotationState Н(Vec3 var1, Vec3 var2, Vec3 var3, float var4, float var5) {
      Vec3 var6 = this.Н(var1, var2, var4, var5);
      return var6 == null ? null : new PearlModule.RotationState(var4, Mth.clamp(var5, -90.0F, 90.0F), var6.distanceTo(var3));
   }

   private void НР(PlayerTickEvent var1) {
      if (this.фЬ) {
         this.фЬ = false;
         if (MC.player != null
            && MC.level != null
            && MC.gameMode != null
            && MC.gui.screen() == null
            && !MC.player.isUnderWater()
            && !MC.player.isEyeInFluid(FluidTags.WATER)
            && TrackedInventoryActions.findItemMenuSlot(Items.ENDER_PEARL) != -1) {
            if (this.stopBeforeThrowSetting.getValue()) {
               Vec3 var2 = MC.player.getDeltaMovement();
               MC.player.setDeltaMovement(new Vec3(0.0, var2.y, 0.0));
            }

            Vec3 var4 = this.Ч();
            if (var4 != null) {
               PearlModule.RotationState var3 = this.Н(var4);
               if (var3 != null) {
                  this.Н(var3);
               }
            }
         }
      }
   }

   private Vec3 Н(Vec3 var1, Vec3 var2, float var3, float var4) {
      float var5 = var3 * (float) (Math.PI / 180.0);
      float var6 = var4 * (float) (Math.PI / 180.0);
      Vec3 var7 = new Vec3(
            (double)(-Mth.sin((double)var5) * Mth.cos((double)var6)), (double)(-Mth.sin((double)var6)), (double)(Mth.cos((double)var5) * Mth.cos((double)var6))
         )
         .normalize();
      Vec3 var8 = var1;
      Vec3 var9 = var7.scale(1.5).add(var2);

      for (int var10 = 0; var10 < 320; var10++) {
         Vec3 var11 = var8;
         var8 = var8.add(var9);
         if (this.avoidEntitiesSetting.getValue() && this.с(var11, var8) != null) {
            return null;
         }

         BlockHitResult var12 = MC.level.clip(new ClipContext(var11.add(0.0, 0.1, 0.0), var8, Block.COLLIDER, Fluid.NONE, MC.player));
         if (var12.getType() == Type.BLOCK) {
            return var12.getLocation();
         }

         var9 = var9.scale(this.К(var8) ? 0.8 : 0.99).add(0.0, -0.03, 0.0);
      }

      return var8;
   }

   private boolean Ц(Entity var1) {
      if (var1 != null && var1 != MC.player && var1.isAlive() && !var1.isSpectator()) {
         return var1 instanceof ThrownEnderpearl ? false : var1.canBeHitByProjectile();
      } else {
         return false;
      }
   }

   private Vec3 ш(BlockPos var1, Direction var2) {
      return Vec3.atCenterOf(var1).add((double)var2.getStepX() * 0.5, (double)var2.getStepY() * 0.5, (double)var2.getStepZ() * 0.5);
   }

   private Vec3 method_4f__Vec3_1tpvibv(BlockPos var1) {
      Direction var2 = this.method_4f__Direction_fbmv2b(var1);
      return this.Н(var1, this.ш(var1, var2));
   }

   private Direction method_4f__Direction_fbmv2b(BlockPos var1) {
      Vec3 var2 = Vec3.atCenterOf(var1).subtract(MC.player.getEyePosition());
      Direction var3 = Direction.getApproximateNearest(var2.x, var2.y, var2.z);
      return var3 == null ? Direction.UP : var3;
   }

   private Vec3 А() {
      Vec3 var1 = MC.player.getDeltaMovement();
      return MC.player.onGround() ? new Vec3(var1.x, 0.0, var1.z) : var1;
   }

   @Override
   public void onEnable() {
      this.фЬ = true;
   }

   private Vec3 ш(BlockPos var1, Vec3 var2) {
      return new Vec3(
         Mth.clamp(var2.x, (double)var1.getX() + 0.02, (double)var1.getX() + 0.98),
         Mth.clamp(var2.y, (double)var1.getY() + 0.02, (double)var1.getY() + 0.98),
         Mth.clamp(var2.z, (double)var1.getZ() + 0.02, (double)var1.getZ() + 0.98)
      );
   }

   private void К2() {
      DimasikClient.getInstance().getManagers().getRotationRequests().setUnprioritizedStrategy(null);
   }

   private Vec3 с(Vec3 var1, Vec3 var2) {
      AABB var3 = new AABB(var1, var2).inflate(1.3);
      List<Entity> var4 = MC.level.getEntities(MC.player, var3, this::Ц);
      if (var4.isEmpty()) {
         return null;
      } else {
         Vec3 var5 = null;
         double var6 = Double.MAX_VALUE;

         for (Entity var9 : var4) {
            Optional<Vec3> var10 = var9.getBoundingBox().inflate(0.3).clip(var1, var2);
            if (!var10.isEmpty()) {
               double var11 = var1.distanceToSqr(var10.get());
               if (!(var11 >= var6)) {
                  var5 = var10.get();
                  var6 = var11;
               }
            }
         }

         return var5;
      }
   }

   private static final class AimState extends RotationStrategy {
      private final Vector2f З = new Vector2f();
      private static final float ЗюЯ = 0.35F;
      private static final float ЗюЦ = 0.35F;
      private static final double Зю4 = -90.0;
      private static final double Зюя = 90.0;

      private AimState() {
         super(Vec3.ZERO);
         this.setCameraUnlocked(false);
         this.setUpdateRate(RotationStrategy.UpdateRate.SLOW);
      }

      private void method_34(float var1, float var2) {
         this.З.set(var1, var2);
      }

      @Override
      public Vector2f step(Vector2f var1, Vector2f var2) {
         if (!this.returningToCamera) {
            return new Vector2f(var2);
         } else {
            float var3 = Mth.wrapDegrees(var2.x - var1.x);
            float var4 = var2.y - var1.y;
            return new Vector2f(var1.x + var3 * 0.35F, (float)Math.clamp((double)(var1.y + var4 * 0.35F), -90.0, 90.0));
         }
      }

      @Override
      public Vector2f getDesiredRotation() {
         return new Vector2f(this.З);
      }
   }

   private static final class RotationState {
      private final float 必В;
      private final float 必Ь;
      private final double НИ;

      private RotationState(float var1, float var2, double var3) {
         this.必В = var1;
         this.必Ь = var2;
         this.НИ = var3;
      }
   }
}
