package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Vector2f;
public final class BlockPlacementController implements MinecraftAccess {
   private static final double а5 = 4.5;
   private static final Direction[] с = new Direction[]{Direction.DOWN, Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST, Direction.UP};
   private final BlockPlacementController.RotationState field_417__Lf4IEd8XtdKxgDCY_ShVdZIOggmAXoiGB_hwdez0 = new BlockPlacementController.RotationState();
   private BlockPlacementController.Placement field_417__Lf4IEd8XtdKxgDCY_C_6BelhRkKRQ8kc16t_1nvrkjv;
   private final BlockFlyItemSession field_417__uUX1X2WJpvfdtzHb_oxpgg0 = new BlockFlyItemSession();
   private InteractionHand Р = InteractionHand.MAIN_HAND;
   private float ШМ;
   private float Шч;
   private float Шп;
   private static final float юя = 0.005F;
   private static final double ю5 = 4.5;
   private static final float юэ = 1.0E-4F;
   private static final double ю2 = 0.05;
   private static final double ю6 = 0.6;
   private static final double ю8 = 0.6;
   private static final double юю = Double.MAX_VALUE;
   private static final double юм = 0.5;
   private static final double юь = 0.5;
   private static final double юи = 2.0;
   private static final double юе = -5.0;
   private static final double юМ = Double.MAX_VALUE;
   private static final double юч = 0.001;
   private static final double юп = 20.25;
   private static final double юЫ = 3.0;
   private static final double ю诶 = 5.0;
   private static final double юБ = 0.11;
   private static final double ю西 = 0.25;
   private static final double юК = 0.11;
   private static final double ю弟 = 0.25;
   private static final double юО = 0.11;
   private static final double юВ = 0.25;

   public void со() {
      if (MC.player != null
         && MC.level != null
         && MC.gameMode != null
         && this.field_417__Lf4IEd8XtdKxgDCY_C_6BelhRkKRQ8kc16t_1nvrkjv != null
         && !this.field_417__uUX1X2WJpvfdtzHb_oxpgg0.УЙ()
         && BlockFlyItemSession.l(MC.player.getItemInHand(this.Р))
         && DimasikClient.getInstance().getManagers().getRotationRequests().getActiveStrategy() == this.field_417__Lf4IEd8XtdKxgDCY_ShVdZIOggmAXoiGB_hwdez0
         && (!this.НТ() || !(this.Шч > 2.0F))) {
         Vec3 var1 = MC.player.getEyePosition();
         BlockHitResult sx = MC.level.clip(new ClipContext(var1, var1.add(MC.player.getViewVector(1.0F).scale(4.5)), Block.OUTLINE, Fluid.NONE, MC.player));
         if (sx.getType() == Type.BLOCK
            && sx.getBlockPos().equals(this.field_417__Lf4IEd8XtdKxgDCY_C_6BelhRkKRQ8kc16t_1nvrkjv.neighbor())
            && sx.getDirection() == this.field_417__Lf4IEd8XtdKxgDCY_C_6BelhRkKRQ8kc16t_1nvrkjv.face()
            && MC.level.getBlockState(this.field_417__Lf4IEd8XtdKxgDCY_C_6BelhRkKRQ8kc16t_1nvrkjv.target()).canBeReplaced()
            && MC.gameMode.useItemOn(MC.player, this.Р, sx).consumesAction()) {
            MC.player.swing(this.Р);
            this.Шп = this.Шч;
         }
      }
   }

   public boolean НЧ() {
      return this.field_417__Lf4IEd8XtdKxgDCY_C_6BelhRkKRQ8kc16t_1nvrkjv != null;
   }

   public void сС() {
      this.field_417__Lf4IEd8XtdKxgDCY_C_6BelhRkKRQ8kc16t_1nvrkjv = null;
      this.Р = InteractionHand.MAIN_HAND;
      DimasikClient.getInstance().getManagers().getRotationRequests().complete(this.field_417__Lf4IEd8XtdKxgDCY_ShVdZIOggmAXoiGB_hwdez0);
   }

   private BlockPlacementController.Placement 必() {
      Vec3 var1 = MC.player.position();
      Vec3 var2 = MC.player.getEyePosition();
      int var3 = Mth.floor(var1.y - 1.0);
      BlockPos var4 = BlockPos.containing(var1.x, (double)var3, var1.z);
      if (!MC.level.getBlockState(var4).canBeReplaced()) {
         Vec3 var18 = MC.player.getDeltaMovement();
         double var19 = var18.horizontalDistance();
         if (var19 < 0.05) {
            return null;
         } else {
            BlockPos var20 = BlockPos.containing(var1.x + var18.x / var19 * 0.6, (double)var3, var1.z + var18.z / var19 * 0.6);
            return var20.equals(var4) ? null : this.必(var20, var2);
         }
      } else {
         BlockPlacementController.Placement var5 = null;
         double var6 = Double.MAX_VALUE;

         for (int var8 = 0; var8 >= -8; var8--) {
            for (int var9 = -4; var9 <= 4; var9++) {
               for (int var10 = -4; var10 <= 4; var10++) {
                  BlockPos var11 = var4.offset(var9, var8, var10);
                  BlockPlacementController.Placement var12 = this.必(var11, var2);
                  if (var12 != null) {
                     double var13 = Math.hypot((double)var11.getX() + 0.5 - var1.x, (double)var11.getZ() + 0.5 - var1.z);
                     boolean var15 = var1.x >= (double)var11.getX()
                        && var1.x <= (double)(var11.getX() + 1)
                        && var1.z >= (double)var11.getZ()
                        && var1.z <= (double)(var11.getZ() + 1);
                     double var16 = var13 + (double)(var3 - var11.getY()) * 2.0 + (var15 ? -5.0 : 0.0);
                     if (var16 < var6) {
                        var6 = var16;
                        var5 = var12;
                     }
                  }
               }
            }
         }

         return var5;
      }
   }

   public boolean Нл() {
      return this.field_417__uUX1X2WJpvfdtzHb_oxpgg0.УЙ();
   }

   private BlockPlacementController.Placement 必(BlockPos var1, Vec3 var2) {
      if (!MC.level.getBlockState(var1).canBeReplaced()) {
         return null;
      } else {
         BlockPlacementController.Placement var3 = null;
         double var4 = Double.MAX_VALUE;

         for (Direction var9 : с) {
            BlockPos var10 = var1.relative(var9);
            BlockState var11 = MC.level.getBlockState(var10);
            if (!var11.canBeReplaced() && !var11.isAir() && !var11.getShape(MC.level, var10).isEmpty()) {
               Direction var12 = var9.getOpposite();
               Vec3 var13 = new Vec3((double)var12.getStepX(), (double)var12.getStepY(), (double)var12.getStepZ());
               Vec3 var14 = this.必(Vec3.atCenterOf(var10), var10, var12);
               if (!(var2.subtract(var14).dot(var13) <= 0.001)) {
                  Vec3 var15 = this.必(var2, var10, var12);
                  double var16 = var2.distanceToSqr(var15);
                  if (!(var16 > 20.25)) {
                     double var18 = switch (var12) {
                        case UP -> 0.0;
                        case DOWN -> 3.0;
                        default -> 1.0;
                     };
                     double var20 = var16 + var18 * 5.0;
                     if (var20 < var4) {
                        var4 = var20;
                        var3 = new BlockPlacementController.Placement(var1, var10, var12);
                     }
                  }
               }
            }
         }

         return var3;
      }
   }

   public void method_35(PacketSendEvent var1) {
      if (var1.getPacket() instanceof ServerboundMovePlayerPacket var2 && var2.hasRotation()) {
         float var4 = var2.getYRot(this.ШМ);
         this.Шч = Math.abs(var4 - this.ШМ);
         this.ШМ = var4;
      }

      if (var1.getPacket() instanceof ServerboundUseItemOnPacket) {
         this.Шп = this.Шч;
      }
   }

   public void сЕ() {
      this.field_417__Lf4IEd8XtdKxgDCY_C_6BelhRkKRQ8kc16t_1nvrkjv = null;
      this.Р = InteractionHand.MAIN_HAND;
      this.ШМ = MC.player != null ? MC.player.getYRot() : 0.0F;
      this.Шч = 0.0F;
      this.Шп = 0.0F;
   }

   public void с诶() {
      if (MC.player != null && MC.level != null && MC.gameMode != null) {
         this.field_417__Lf4IEd8XtdKxgDCY_C_6BelhRkKRQ8kc16t_1nvrkjv = null;
         if (this.field_417__uUX1X2WJpvfdtzHb_oxpgg0.УЭ() && !MC.player.onGround() && SimulatedPlayer.В(4).Н诶 != 0.0) {
            BlockPlacementController.Placement var1 = this.必();
            if (var1 == null) {
               this.сС();
            } else {
               Vec3 var2 = this.必(MC.player.getEyePosition(), var1.neighbor(), var1.face());
               this.field_417__Lf4IEd8XtdKxgDCY_ShVdZIOggmAXoiGB_hwdez0.setTargetPosition(var2);
               this.field_417__Lf4IEd8XtdKxgDCY_ShVdZIOggmAXoiGB_hwdez0.ЮУ(this.НТ() ? 0.005F : 0.0F);
               if (!DimasikClient.getInstance().getManagers().getRotationRequests().request(this.field_417__Lf4IEd8XtdKxgDCY_ShVdZIOggmAXoiGB_hwdez0, 1, 5)) {
                  this.сС();
               } else {
                  this.field_417__Lf4IEd8XtdKxgDCY_C_6BelhRkKRQ8kc16t_1nvrkjv = var1;
                  this.Р = BlockFlyItemSession.l(MC.player.getOffhandItem()) ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
                  DimasikClient.getInstance().getServices().getRequestedRotationService().onPlayerTick(new PlayerTickEvent());
               }
            }
         } else {
            this.сС();
         }
      } else {
         this.сС();
      }
   }

   private Vec3 必(Vec3 var1, BlockPos var2, Direction var3) {
      VoxelShape var4 = MC.level.getBlockState(var2).getShape(MC.level, var2);
      AABB var5 = var4.isEmpty()
         ? new AABB(
            (double)var2.getX(), (double)var2.getY(), (double)var2.getZ(), (double)(var2.getX() + 1), (double)(var2.getY() + 1), (double)(var2.getZ() + 1)
         )
         : var4.bounds().move((double)var2.getX(), (double)var2.getY(), (double)var2.getZ());
      double var6 = Math.min(0.11, (var5.maxX - var5.minX) * 0.25);
      double var8 = Math.min(0.11, (var5.maxY - var5.minY) * 0.25);
      double var10 = Math.min(0.11, (var5.maxZ - var5.minZ) * 0.25);
      double var12 = Mth.clamp(var1.x, var5.minX + var6, var5.maxX - var6);
      double var14 = Mth.clamp(var1.y, var5.minY + var8, var5.maxY - var8);
      double var16 = Mth.clamp(var1.z, var5.minZ + var10, var5.maxZ - var10);

      return switch (var3) {
         case UP -> new Vec3(var12, var5.maxY, var16);
         case DOWN -> new Vec3(var12, var5.minY, var16);
         case NORTH -> new Vec3(var12, var14, var5.minZ);
         case SOUTH -> new Vec3(var12, var14, var5.maxZ);
         case WEST -> new Vec3(var5.minX, var14, var16);
         case EAST -> new Vec3(var5.maxX, var14, var16);
         default -> throw new MatchException(null, null);
      };
   }

   public int 必У() {
      return this.field_417__uUX1X2WJpvfdtzHb_oxpgg0.лД();
   }

   public void сЖ() {
      this.field_417__uUX1X2WJpvfdtzHb_oxpgg0.юь();
   }

   private boolean НТ() {
      return this.Шп != 0.0F && this.Шч != 0.0F && Math.abs(this.Шч - this.Шп) < 1.0E-4F;
   }

   private static record Placement(BlockPos target, BlockPos neighbor, Direction face) {
   }

   private static final class RotationState extends RotationStrategy {
      private float ГЭ;
      private static final float ЕС弟 = -90.0F;
      private static final float ЕСО = 90.0F;

      @Override
      public Vector2f step(Vector2f var1, Vector2f var2) {
         return new Vector2f(var1.x + Mth.wrapDegrees(var2.x - var1.x), Mth.clamp(var2.y, -90.0F, 90.0F));
      }

      private RotationState() {
         super(Vec3.ZERO);
         this.setCaptureCameraOnActivation(true);
      }

      private void ЮУ(float var1) {
         this.ГЭ = var1;
      }

      @Override
      public Vector2f getDesiredRotation() {
         Vector2f var1 = super.getDesiredRotation();
         var1.x = var1.x + this.ГЭ;
         return var1;
      }
   }
}
