package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Optional;
import net.minecraft.client.Camera;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction.Axis;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.CollisionContext;
import sg.mx.MultiPlayerGameModeAccessor;

public final class PearlHelperModule extends Module {
   private static final double ЗШ = 2.5;
   private static final double ЗР = 0.0;
   private static final double Зз = 0.0;
   private static final double Зр = 0.0;
   private static final double ЗГ = 0.0;
   private static final double Зт = 0.0;
   private static final double ЗА = 0.0;
   private static final int ЩУ = 0;
   private final EventListener<PlayerTickEvent> playerTickEventListener = this::а;
   private final EventListener<PlayerSyncEvent.Post> postListener = this::э;
   private LocalPlayer с;
   private PearlHelperModule.ClippedBlock field_417__PearlHelperModule_dyAgKlCRo7XJlt43_1go1cs6;
   private ObservedMovementPackets.Snapshot field_417__ezptMHERIXUDF2CB_C_0Zkwl7LYy9qXQN5s_wd89n8;
   private Vec3 Л = Vec3.ZERO;
   private static final String MODULE_NAME = new String("PearlHelper");
   private static final String MODULE_DESCRIPTION = new String("Кидает пёрку в щель у полублока или стола зачарований при полёте на элитрах");
   private static final double ЩюУ = -0.1;
   private static final double Щюб = 2.5;
   private static final double ЩюС = 0.35;
   private static final double Щюд = 1.25;
   private static final double ЩюИ = 0.5;
   private static final double Щю9 = 0.88;
   private static final double Щюк = 0.99F;
   private static final double Щю3 = 0.03;
   private static final double Щю衣 = 0.99F;
   private static final double ЩюХ = 2.25;
   private static final double Щю1 = 1.0E-9;
   private static final double Щюн = 1.5;
   private static final double Щю_ = -0.03;
   private static final double Щю0 = 0.8F;
   private static final double Щюу = 0.99F;

   private PearlHelperModule.ClippedBlock method_32(BlockPos var1) {
      if (!MC.level.getChunkSource().hasChunk(var1.getX() >> 4, var1.getZ() >> 4)) {
         return null;
      } else {
         BlockState var2 = MC.level.getBlockState(var1);
         boolean sx = var2.getBlock() instanceof SlabBlock;
         if ((sx || var2.is(Blocks.ENCHANTING_TABLE)) && var2.getFluidState().isEmpty()) {
            SlabType sxx = sx ? (SlabType)var2.getValue(SlabBlock.TYPE) : SlabType.BOTTOM;
            if (sxx == SlabType.DOUBLE) {
               return null;
            } else if (sxx == SlabType.TOP) {
               return new PearlHelperModule.ClippedBlock(var1.immutable(), 0.0, 0.5);
            } else {
               BlockPos sxxx = var1.above();
               if (!MC.level.getBlockState(sxxx).isCollisionShapeFullBlock(MC.level, sxxx)) {
                  return null;
               } else {
                  double sxxxx = var2.getCollisionShape(MC.level, var1, CollisionContext.empty()).max(Axis.Y);
                  return sxxxx < 0.88 ? new PearlHelperModule.ClippedBlock(var1.immutable(), sxxxx, 1.0) : null;
               }
            }
         } else {
            return null;
         }
      }
   }

   private PearlHelperModule.ClippedBlock method_32(Vec3 var1, Vec3 var2, Vec3 var3) {
      if (var2.x * var3.x + var2.z * var3.z <= 0.0) {
         return null;
      } else {
         Vec3 var4 = var1.add(var2.scale(2.5));
         double var5 = Math.clamp(-var3.y, 0.35, 1.25);
         AABB var7 = new AABB(var1, var4).inflate(0.0, var5, 0.0);
         PearlHelperModule.ClippedBlock var8 = null;
         double var9 = Double.POSITIVE_INFINITY;

         for (BlockPos var12 : BlockPos.betweenClosed(
            BlockPos.containing(var7.minX, var7.minY, var7.minZ), BlockPos.containing(var7.maxX, var7.maxY, var7.maxZ)
         )) {
            PearlHelperModule.ClippedBlock var13 = this.method_32(var12);
            if (var13 != null) {
               AABB var14 = var13.opening();
               if (!method_32(var14, var1)) {
                  Optional var15 = var14.inflate(0.0, var5, 0.0).clip(var1, var4);
                  if (!var15.isEmpty()) {
                     double var16 = var1.distanceToSqr((Vec3)var15.get());
                     if (var16 < var9) {
                        var8 = var13;
                        var9 = var16;
                     }
                  }
               }
            }
         }

         return var8;
      }
   }

   private void а(PlayerTickEvent var1) {
      LocalPlayer var2 = MC.player;
      if (var2 != this.с) {
         this.с = var2;
         this.field_417__PearlHelperModule_dyAgKlCRo7XJlt43_1go1cs6 = null;
         this.field_417__ezptMHERIXUDF2CB_C_0Zkwl7LYy9qXQN5s_wd89n8 = null;
         this.Л = Vec3.ZERO;
      }

      if (var2 != null) {
         Vec3 var3 = this.field_417__ezptMHERIXUDF2CB_C_0Zkwl7LYy9qXQN5s_wd89n8 == null ? Vec3.ZERO : this.Л;
         this.Л = Vec3.ZERO;
         this.field_417__ezptMHERIXUDF2CB_C_0Zkwl7LYy9qXQN5s_wd89n8 = ObservedMovementPackets.ш(
            var2.connection.getConnection(), var2.getX(), var2.getY(), var2.getZ(), var2.getYRot(), var2.getXRot(), var2.onGround(), var2.horizontalCollision
         );
         if (!var2.isFallFlying()) {
            this.field_417__PearlHelperModule_dyAgKlCRo7XJlt43_1go1cs6 = null;
         } else if (!var2.isSpectator() && ElytraInventoryActions.canUseInventory() && MC.gui.screen() == null && !var2.isUsingItem()) {
            Camera var4 = MC.gameRenderer.mainCamera();
            if (var4.isInitialized() && var4.entity() == var2) {
               Vec3 var5 = var2.getEyePosition();
               Vec3 var6 = Vec3.directionFromRotation(var4.xRot(), var4.yRot());
               PearlHelperModule.ClippedBlock var7 = this.method_32(var5, var6, var2.getDeltaMovement());
               if (var7 != null && !var7.equals(this.field_417__PearlHelperModule_dyAgKlCRo7XJlt43_1go1cs6)) {
                  Vec3 var8 = var5.add(0.0, -0.1, 0.0);
                  AABB var9 = var7.opening();
                  if (!this.method_32(var9, var8, var6, var3)) {
                     var6 = this.method_32(var9, var8, var3);
                     if (var6 == null) {
                        return;
                     }
                  }

                  float var10 = (float)Math.toDegrees(Math.atan2(-var6.x, var6.z));
                  float var11 = (float)(-Math.toDegrees(Math.atan2(var6.y, var6.horizontalDistance())));
                  if (this.method_32(var2, var10, var11)) {
                     this.field_417__PearlHelperModule_dyAgKlCRo7XJlt43_1go1cs6 = var7;
                  }
               }
            }
         }
      }
   }

   private Vec3 method_32(AABB var1, Vec3 var2, Vec3 var3) {
      Vec3 var4 = var1.getCenter().subtract(var2);
      double var5 = 0.0;
      double var7 = 0.0;
      double var9 = 1.0;
      double var11 = 0.0;

      for (int var13 = 0; var13 < 6; var13++) {
         var9 *= 0.99F;
         var11 = (var11 - 0.03) * 0.99F;
         double var14 = var11 / var9;
         Vec3 var16 = var4.add(0.0, var14 * var5 - var7, 0.0);
         Vec3 var17 = var3.add(0.0, var14, 0.0);
         double var18 = var16.lengthSqr();
         double var20 = var16.dot(var17);
         double var22 = var17.lengthSqr() - 2.25;
         double var24 = var20 * var20 - var18 * var22;
         if (var18 > 1.0E-9 && var24 >= 0.0) {
            double var26 = Math.sqrt(var24);

            for (byte var28 = 1; var28 >= -1; var28 = (byte)(var28 - 2)) {
               double var29 = (var20 + (double)var28 * var26) / var18;
               if (!(var29 <= 0.0)) {
                  double var31 = 1.0 / var29;
                  if (!(var31 < var5) && !(var31 > var5 + var9)) {
                     Vec3 var33 = var16.scale(var29).subtract(var17).normalize();
                     if (this.method_32(var1, var2, var33, var3)) {
                        return var33;
                     }
                  }
               }
            }
         }

         var5 += var9;
         var7 += var11;
      }

      return null;
   }

   public PearlHelperModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
   }

   private boolean method_32(LocalPlayer var1, InteractionHand var2, float var3, float var4) {
      float var5 = var1.getYRot();
      float var6 = var1.getXRot();

      boolean var7;
      try {
         var1.setYRot(var3);
         var1.setXRot(var4);
         var7 = MC.gameMode.useItem(var1, var2).consumesAction();
      } finally {
         var1.setYRot(var5);
         var1.setXRot(var6);
      }

      return var7;
   }

   private static boolean method_32(AABB var0, Vec3 var1) {
      return var1.x > var0.minX && var1.x < var0.maxX && var1.z > var0.minZ && var1.z < var0.maxZ;
   }

   @Override
   public void onDisable() {
      this.с = null;
      this.field_417__PearlHelperModule_dyAgKlCRo7XJlt43_1go1cs6 = null;
      this.field_417__ezptMHERIXUDF2CB_C_0Zkwl7LYy9qXQN5s_wd89n8 = null;
      this.Л = Vec3.ZERO;
   }

   private boolean method_32(LocalPlayer var1, ItemStack var2) {
      return var2.is(Items.ENDER_PEARL) && !var1.getCooldowns().isOnCooldown(var2);
   }

   private boolean method_32(LocalPlayer var1, float var2, float var3) {
      if (this.method_32(var1, var1.getMainHandItem())) {
         return this.method_32(var1, InteractionHand.MAIN_HAND, var2, var3);
      } else if (this.method_32(var1, var1.getOffhandItem())) {
         return this.method_32(var1, InteractionHand.OFF_HAND, var2, var3);
      } else {
         Inventory var4 = var1.getInventory();

         for (int var5 = 0; var5 < 36; var5++) {
            if (this.method_32(var1, var4.getItem(var5))) {
               int var6 = var4.getSelectedSlot();
               if (Inventory.isHotbarSlot(var5)) {
                  var4.setSelectedSlot(var5);

                  boolean var16;
                  try {
                     var16 = this.method_32(var1, InteractionHand.MAIN_HAND, var2, var3);
                  } finally {
                     var4.setSelectedSlot(var6);
                     ((MultiPlayerGameModeAccessor)MC.gameMode).syncSelectedSlot$drug();
                  }

                  return var16;
               }

               MC.gameMode.handleContainerInput(0, var5, var6, ContainerInput.SWAP, var1);

               boolean var7;
               try {
                  var7 = this.method_32(var1, var1.getMainHandItem()) && this.method_32(var1, InteractionHand.MAIN_HAND, var2, var3);
               } finally {
                  MC.gameMode.handleContainerInput(0, var5, var6, ContainerInput.SWAP, var1);
               }

               return var7;
            }
         }

         return false;
      }
   }

   private boolean method_32(AABB var1, Vec3 var2, Vec3 var3, Vec3 var4) {
      Vec3 var5 = var2;
      Vec3 var6 = var3.scale(1.5).add(var4);
      boolean var7 = false;

      for (int var8 = 0; var8 < 6; var8++) {
         boolean var9 = MC.level.getFluidState(BlockPos.containing(var5)).is(FluidTags.WATER);
         var6 = var6.add(0.0, -0.03, 0.0).scale(var9 ? 0.8F : 0.99F);
         Vec3 var10 = var5.add(var6);
         BlockHitResult var11 = MC.level.clip(new ClipContext(var5, var10, Block.COLLIDER, Fluid.NONE, CollisionContext.empty()));
         Vec3 var12 = var11.getLocation();
         if (!var7) {
            var7 = var1.clip(var5, var12).filter(var1xx -> !method_32(var1, var1xx)).isPresent();
         }

         if (var7 && var1.clip(var12, var5).filter(var1xx -> !method_32(var1, var1xx)).isPresent()) {
            return true;
         }

         if (var11.getType() != Type.MISS) {
            return false;
         }

         var5 = var10;
      }

      return false;
   }

   private void э(PlayerSyncEvent.Post var1) {
      if (this.field_417__ezptMHERIXUDF2CB_C_0Zkwl7LYy9qXQN5s_wd89n8 != null && this.с == MC.player && var1.isConnectionOpen()) {
         ObservedMovementPackets.Observation var2 = ObservedMovementPackets.ш(this.field_417__ezptMHERIXUDF2CB_C_0Zkwl7LYy9qXQN5s_wd89n8);
         if (this.field_417__ezptMHERIXUDF2CB_C_0Zkwl7LYy9qXQN5s_wd89n8.positionKnown() && var2.positionKnown() && var2.positionObserved()) {
            this.Л = new Vec3(
               var2.x() - this.field_417__ezptMHERIXUDF2CB_C_0Zkwl7LYy9qXQN5s_wd89n8.x(),
               var2.onGround() ? 0.0 : var2.y() - this.field_417__ezptMHERIXUDF2CB_C_0Zkwl7LYy9qXQN5s_wd89n8.y(),
               var2.z() - this.field_417__ezptMHERIXUDF2CB_C_0Zkwl7LYy9qXQN5s_wd89n8.z()
            );
         }
      }
   }

   private static record ClippedBlock(BlockPos block, double bottom, double top) {
      AABB opening() {
         return new AABB(
            (double)this.block.getX(),
            (double)this.block.getY() + this.bottom + 0.06,
            (double)this.block.getZ(),
            (double)(this.block.getX() + 1),
            (double)this.block.getY() + this.top - 0.06,
            (double)(this.block.getZ() + 1)
         );
      }
   }
}
