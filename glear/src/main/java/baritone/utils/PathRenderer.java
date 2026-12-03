package baritone.utils;

import baritone.api.BaritoneAPI;
import baritone.api.event.events.RenderEvent;
import baritone.api.pathing.calc.IPath;
import baritone.api.pathing.goals.Goal;
import baritone.api.pathing.goals.GoalComposite;
import baritone.api.pathing.goals.GoalGetToBlock;
import baritone.api.pathing.goals.GoalInverted;
import baritone.api.pathing.goals.GoalTwoBlocks;
import baritone.api.pathing.goals.GoalXZ;
import baritone.api.pathing.goals.GoalYLevel;
import baritone.api.utils.BetterBlockPos;
import baritone.api.utils.IPlayerContext;
import baritone.api.utils.interfaces.IGoalRenderPos;
import baritone.behavior.PathingBehavior;
import baritone.pathing.calc.AbstractNodeCostSearch;
import baritone.pathing.path.PathExecutor;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.mojang.math.Axis;
import java.awt.Color;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import net.minecraft.client.renderer.blockentity.BeaconRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public final class PathRenderer implements IRenderer {
   private static final float GOAL_BEACON_INNER_RADIUS = 0.2F;
   private static final float GOAL_BEACON_GLOW_RADIUS = 0.25F;
   private static final int GOAL_BEACON_GLOW_ALPHA = 32;
   private static AbstractNodeCostSearch previewSearch;
   private static IPath bestPreview;
   private static IPath recentPreview;
   private static long nextPreviewAt;
   private static Object revealWorld;
   private static Goal revealGoal;
   private static long revealStartedAt;
   private static double pathRevealLimit = 20.0;

   public static void drawPath(PoseStack var0, List<BetterBlockPos> var1, int var2, Color var3, boolean var4, int var5, int var6) {
      drawPath(var0, var1, var2, var3, var4, var5, var6, 0.5);
   }

   private static double drawSoftSegment(BufferBuilder var0, PoseStack var1, Vec3 var2, Vec3 var3, double var4, double var6, double var8, double var10) {
      Vec3 var12 = var3.subtract(var2);
      double var13 = var12.length();
      if (var13 < 1.0E-6) {
         return var4;
      } else {
         double var15 = Math.min(var13, var6 - var4);
         int var17 = Math.max(1, (int)Math.ceil(var15 * 2.0));
         double var18 = posX();
         double var20 = posY();
         double var22 = posZ();
         double var24 = var2.x;
         double var26 = var2.y;
         double var28 = var2.z;
         float var30 = pathAlpha(var4, var8, var10);

         for (int var31 = 1; var31 <= var17; var31++) {
            double var32 = var15 * (double)var31 / (double)var17;
            double var34 = var32 / var13;
            double var36 = var2.x + var12.x * var34;
            double var38 = var2.y + var12.y * var34;
            double var40 = var2.z + var12.z * var34;
            float var42 = pathAlpha(var4 + var32, var8, var10);
            IRenderer.emitLineGradient(
               var0,
               var1,
               var24 - var18,
               var26 - var20,
               var28 - var22,
               var36 - var18,
               var38 - var20,
               var40 - var22,
               settings.pathRenderLineWidthPixels.value,
               var30,
               var42
            );
            var24 = var36;
            var26 = var38;
            var28 = var40;
            var30 = var42;
         }

         return var4 + var15;
      }
   }

   private static void renderGoalXZBeaconLayer(
      PoseStack var0, double var1, float var3, int var4, float var5, boolean var6, double var7, double var9, double var11
   ) {
      BufferBuilder var13 = IRenderer.startBlockQuads();
      float var14 = Mth.frac(-var3 * 0.2F - (float)Mth.floor(-var3 * 0.1F));
      var0.pushPose();
      var0.translate(0.5, 0.0, 0.5);
      if (!var6) {
         var0.pushPose();
         var0.mulPose(Axis.YP.rotationDegrees(var3 * 2.25F - 45.0F));
      }

      float var15 = -1.0F + var14;
      float var16 = (float)(var6 ? var1 + (double)var15 : var1 * (double)(0.5F / var5) + (double)var15);
      Pose var17 = var0.last();

      for (double var18 = 0.0; var18 < var1; var18++) {
         float var20 = (float)Math.min(var1, var18 + 1.0);
         int var21 = fadeBeaconColor(var4, RenderDistance.alphaAt(var7, var9 + var18, var11));
         int var22 = fadeBeaconColor(var4, RenderDistance.alphaAt(var7, var9 + (double)var20, var11));
         float var23 = (float)((double)var16 + (double)((var15 - var16) * var20) / var1);
         float var24 = (float)((double)var16 + (double)(var15 - var16) * var18 / var1);
         if (var6) {
            emitBeaconShell(var13, var17, var21, var22, (float)var18, var20, -var5, -var5, var5, -var5, -var5, var5, var5, var5, var23, var24);
         } else {
            emitBeaconShell(var13, var17, var21, var22, (float)var18, var20, 0.0F, var5, var5, 0.0F, -var5, 0.0F, 0.0F, -var5, var23, var24);
         }
      }

      if (!var6) {
         var0.popPose();
      }

      var0.popPose();
      IRenderer.endBuffer(var13, IRenderer.beaconBeam(BeaconRenderer.BEAM_LOCATION, true, settings.renderGoalIgnoreDepth.value));
   }

   public static double posX() {
      return renderManager.renderPosX();
   }

   public static double posY() {
      return renderManager.renderPosY();
   }

   public static void drawManySelectionBoxes(PoseStack var0, Entity var1, Collection<BlockPos> var2, Color var3) {
      BufferBuilder var4 = IRenderer.startLines(var3);
      BlockStateInterface var5 = new BlockStateInterface(BaritoneAPI.getProvider().getPrimaryBaritone().getPlayerContext());
      var2.forEach(
         var4xx -> {
            if (RenderDistance.boxVisible(
               (double)var4xx.getX(),
               (double)var4xx.getY(),
               (double)var4xx.getZ(),
               (double)(var4xx.getX() + 1),
               (double)(var4xx.getY() + 1),
               (double)(var4xx.getZ() + 1)
            )) {
               BlockState var5x = var5.get0(var4xx);
               VoxelShape var6 = var5x.getShape(var1.level(), var4xx);
               AABB var7 = var6.isEmpty() ? Shapes.block().bounds() : var6.bounds();
               var7 = var7.move(var4xx);
               IRenderer.emitAABB(var4, var0, var7, 0.002, settings.pathRenderLineWidthPixels.value);
            }
         }
      );
      IRenderer.endLines(var4, settings.renderSelectionBoxesIgnoreDepth.value);
   }

   private static int fadeBeaconColor(int var0, float var1) {
      return var0 & 16777215 | Math.round((float)(var0 >>> 24) * var1) << 24;
   }

   public static double posZ() {
      return renderManager.renderPosZ();
   }

   private PathRenderer() {
   }

   private static void updateReveal(Object var0, Goal var1) {
      if (var1 == null) {
         revealWorld = null;
         revealGoal = null;
         pathRevealLimit = 20.0;
      } else {
         long var2 = System.nanoTime();
         if (var0 != revealWorld || !Objects.equals(var1, revealGoal)) {
            revealWorld = var0;
            revealGoal = var1;
            revealStartedAt = var2;
         }

         double var4 = Math.clamp((double)(var2 - revealStartedAt) / 4.0E8, 0.0, 1.0);
         pathRevealLimit = 20.0 * (1.0 - Math.pow(1.0 - var4, 3.0));
      }
   }

   private static void clearPreview() {
      previewSearch = null;
      bestPreview = null;
      recentPreview = null;
   }

   private static void drawGoal(@Nullable BufferBuilder var0, PoseStack var1, IPlayerContext var2, Goal var3, float var4, Color var5, boolean var6) {
      if (!var6 && var0 == null) {
         throw new RuntimeException("BufferBuilder must not be null if setupRender is false");
      } else {
         double var7 = posX();
         double var9 = posY();
         double var11 = posZ();
         double var25;
         if (!settings.renderGoalAnimated.value) {
            var25 = 0.999F;
         } else {
            var25 = (double)Mth.cos((double)((float)((double)((float)(System.nanoTime() / 100000L % 20000L) / 20000.0F) * Math.PI * 2.0)));
         }

         if (var3 instanceof IGoalRenderPos) {
            BlockPos var31 = ((IGoalRenderPos)var3).getGoalPos();
            double var13 = (double)var31.getX() + 0.002 - var7;
            double var15 = (double)(var31.getX() + 1) - 0.002 - var7;
            double var17 = (double)var31.getZ() + 0.002 - var11;
            double var19 = (double)(var31.getZ() + 1) - 0.002 - var11;
            if (var3 instanceof GoalGetToBlock || var3 instanceof GoalTwoBlocks) {
               var25 /= 2.0;
            }

            double var27 = 1.0 + var25 + (double)var31.getY() - var9;
            double var29 = 1.0 - var25 + (double)var31.getY() - var9;
            double var21 = (double)var31.getY() - var9;
            double var23 = var21 + 2.0;
            if (var3 instanceof GoalGetToBlock || var3 instanceof GoalTwoBlocks) {
               var27 -= 0.5;
               var29 -= 0.5;
               var23--;
            }

            drawDankLitGoalBox(var0, var1, var5, var13, var15, var17, var19, var21, var23, var27, var29, var6);
         } else if (var3 instanceof GoalXZ var55) {
            double var45 = (double)var2.world().getMinY();
            double var48 = (double)var2.world().getMaxY();
            double var37 = (double)var55.getX() + 0.002 - var7;
            double var39 = (double)(var55.getX() + 1) - 0.002 - var7;
            double var41 = (double)var55.getZ() + 0.002 - var11;
            double var43 = (double)(var55.getZ() + 1) - 0.002 - var11;
            double var51 = 0.0;
            double var53 = 0.0;
            var45 -= var9;
            var48 -= var9;
            drawDankLitGoalBox(var0, var1, var5, var37, var39, var41, var43, var45, var48, var51, var53, var6);
            drawGoalXZBeacon(var1, var2, (GoalXZ)var3, var45, var48, var4, var5);
         } else if (var3 instanceof GoalComposite) {
            boolean var56 = Arrays.stream(((GoalComposite)var3).goals()).allMatch(IGoalRenderPos.class::isInstance);
            BufferBuilder var32 = var0;
            if (var56) {
               var32 = IRenderer.startLines(var5);
            }

            for (Goal var36 : ((GoalComposite)var3).goals()) {
               drawGoal(var32, var1, var2, var36, var4, var5, !var56);
            }

            if (var56) {
               IRenderer.endLines(var32, settings.renderGoalIgnoreDepth.value);
            }
         } else if (var3 instanceof GoalInverted) {
            drawGoal(var1, var2, ((GoalInverted)var3).origin, var4, settings.colorInvertedGoalBox.value);
         } else if (var3 instanceof GoalYLevel var57) {
            double var38 = var2.player().position().x - settings.yLevelBoxSize.value - var7;
            double var42 = var2.player().position().z - settings.yLevelBoxSize.value - var11;
            double var40 = var2.player().position().x + settings.yLevelBoxSize.value - var7;
            double var44 = var2.player().position().z + settings.yLevelBoxSize.value - var11;
            double var47 = (double)((GoalYLevel)var3).level - var9;
            double var50 = var47 + 2.0;
            double var52 = 1.0 + var25 + (double)var57.level - var9;
            double var54 = 1.0 - var25 + (double)var57.level - var9;
            drawDankLitGoalBox(var0, var1, var5, var38, var40, var42, var44, var47, var50, var52, var54, var6);
         }
      }
   }

   private static void emitBeaconShell(
      BufferBuilder var0,
      Pose var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15
   ) {
      emitBeaconFace(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, 0.0F, 1.0F, var14, var15);
      emitBeaconFace(var0, var1, var2, var3, var4, var5, var12, var13, var10, var11, 0.0F, 1.0F, var14, var15);
      emitBeaconFace(var0, var1, var2, var3, var4, var5, var8, var9, var12, var13, 0.0F, 1.0F, var14, var15);
      emitBeaconFace(var0, var1, var2, var3, var4, var5, var10, var11, var6, var7, 0.0F, 1.0F, var14, var15);
   }

   private static void emitBeaconFace(
      BufferBuilder var0,
      Pose var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13
   ) {
      float var14 = var9 - var7;
      float var15 = var6 - var8;
      float var16 = Mth.sqrt(var14 * var14 + var15 * var15);
      if (var16 != 0.0F) {
         var14 /= var16;
         var15 /= var16;
      }

      IRenderer.emitTexturedVertex(var0, var1, var6, var5, var7, var3, var11, var12, var14, 0.0F, var15);
      IRenderer.emitTexturedVertex(var0, var1, var6, var4, var7, var2, var11, var13, var14, 0.0F, var15);
      IRenderer.emitTexturedVertex(var0, var1, var8, var4, var9, var2, var10, var13, var14, 0.0F, var15);
      IRenderer.emitTexturedVertex(var0, var1, var8, var5, var9, var3, var10, var12, var14, 0.0F, var15);
   }

   private static void drawGoalXZBeacon(PoseStack var0, IPlayerContext var1, GoalXZ var2, double var3, double var5, float var7, Color var8) {
      if (settings.renderGoalXZBeacon.value) {
         double var9 = (double)var2.getX() + 0.5;
         double var11 = (double)var2.getZ() + 0.5;
         double var13 = var9 - RenderDistance.centerX();
         double var15 = var11 - RenderDistance.centerZ();
         double var17 = Math.sqrt(var13 * var13 + var15 * var15) + 0.25 * Math.sqrt(2.0);
         if (!(var17 >= 20.0)) {
            double var19 = Math.sqrt(400.0 - var17 * var17);
            double var21 = Math.max(var3 + posY(), RenderDistance.centerY() - var19);
            double var23 = Math.min(var5 + posY(), RenderDistance.centerY() + var19);
            if (!(var21 >= var23)) {
               float var25 = settings.renderGoalAnimated.value ? (float)var1.world().getGameTime() + var7 : 0.0F;
               int var26 = var8.getRGB() & 16777215 | 536870912;
               double var27 = var23 - var21;
               var0.pushPose();
               var0.translate((double)var2.getX() - posX(), var21 - posY(), (double)var2.getZ() - posZ());
               renderGoalXZBeaconLayer(var0, var27, var25, var8.getRGB(), 0.2F, false, var9, var21, var11);
               renderGoalXZBeaconLayer(var0, var27, var25, var26, 0.25F, true, var9, var21, var11);
               var0.popPose();
            }
         }
      }
   }

   public static void render(RenderEvent var0, PathingBehavior var1) {
      IPlayerContext var2 = var1.ctx;
      if (var2.world() == null) {
         clearPreview();
         updateReveal(null, null);
      } else {
         IRenderer.beginFrame(var2.minecraft().player, var0.getPartialTicks());
         if (var2.minecraft().gui.screen() instanceof GuiClick) {
            ((GuiClick)var2.minecraft().gui.screen()).onRender(var0.getModelViewStack(), var0.getProjectionMatrix());
         }

         float var3 = var0.getPartialTicks();
         Goal var4 = var1.getGoal();
         updateReveal(var2.world(), var4);
         DimensionType var5 = var2.world().dimensionType();
         DimensionType var6 = BaritoneAPI.getProvider().getPrimaryBaritone().getPlayerContext().world().dimensionType();
         if (var5 == var6) {
            if (var4 != null && settings.renderGoal.value) {
               drawGoal(var0.getModelViewStack(), var2, var4, var3, settings.colorGoalBox.value);
            }

            if (!settings.renderPath.value) {
               clearPreview();
            } else {
               PathExecutor var7 = var1.getCurrent();
               PathExecutor var8 = var1.getNext();
               if (var7 != null && settings.renderSelectionBoxes.value) {
                  drawManySelectionBoxes(var0.getModelViewStack(), var2.player(), var7.toBreak(), settings.colorBlocksToBreak.value);
                  drawManySelectionBoxes(var0.getModelViewStack(), var2.player(), var7.toPlace(), settings.colorBlocksToPlace.value);
                  drawManySelectionBoxes(var0.getModelViewStack(), var2.player(), var7.toWalkInto(), settings.colorBlocksToWalkInto.value);
               }

               if (var7 != null && var7.getPath() != null) {
                  int var9 = Math.max(var7.getPosition() - 1, 0);
                  drawPath(var0.getModelViewStack(), var7.getPath().positions(), var9, settings.colorCurrentPath.value, settings.fadePath.value, 10, 20);
               }

               if (var8 != null && var8.getPath() != null) {
                  drawPath(var0.getModelViewStack(), var8.getPath().positions(), 0, settings.colorNextPath.value, settings.fadePath.value, 10, 20);
               }

               AbstractNodeCostSearch var12 = var1.getInProgress().orElse(null);
               if (var12 == null) {
                  clearPreview();
               } else {
                  long var10 = System.nanoTime();
                  if (var12 != previewSearch || var10 >= nextPreviewAt) {
                     previewSearch = var12;
                     nextPreviewAt = var10 + 100000000L;
                     bestPreview = var12.bestPathSoFar().orElse(null);
                     recentPreview = var12.pathToMostRecentNodeConsidered().orElse(null);
                  }

                  if (bestPreview != null) {
                     drawPath(var0.getModelViewStack(), bestPreview.positions(), 0, settings.colorBestPathSoFar.value, settings.fadePath.value, 10, 20);
                  }

                  if (recentPreview != null) {
                     drawPath(var0.getModelViewStack(), recentPreview.positions(), 0, settings.colorMostRecentConsidered.value, settings.fadePath.value, 10, 20);
                     drawManySelectionBoxes(
                        var0.getModelViewStack(), var2.player(), Collections.singletonList(recentPreview.getDest()), settings.colorMostRecentConsidered.value
                     );
                  }
               }
            }
         }
      }
   }

   public static void drawPath(PoseStack var0, List<BetterBlockPos> var1, int var2, Color var3, boolean var4, int var5, int var6, double var7) {
      if (var1.size() >= 2) {
         double var9 = Math.min(20.0, pathRevealLimit);
         if (!(var9 <= 1.0E-6)) {
            int var11 = Math.clamp((long)var2, 0, var1.size() - 2);
            Vec3 var12 = new Vec3(RenderDistance.centerX(), RenderDistance.centerY(), RenderDistance.centerZ());
            Vec3 var13 = pathPoint(var1.get(var11), var7);
            double var14 = 9.0;
            int var16 = Math.min(var1.size() - 1, var11 + 6);

            for (int var17 = var11; var17 < var16; var17++) {
               Vec3 var18 = pathPoint(var1.get(var17), var7);
               Vec3 var19 = pathPoint(var1.get(var17 + 1), var7);
               Vec3 var20 = var19.subtract(var18);
               double var21 = var20.lengthSqr();
               if (!(var21 < 1.0E-8)) {
                  double var23 = Math.clamp(var12.subtract(var18).dot(var20) / var21, 0.0, 1.0);
                  Vec3 var25 = var18.add(var20.scale(var23));
                  double var26 = var25.distanceToSqr(var12);
                  if (var26 < var14) {
                     var14 = var26;
                     var11 = var17;
                     var13 = var25;
                  }
               }
            }

            BufferBuilder var40 = IRenderer.startLines(var3);
            RenderDistance.setNearFade(true);

            try {
               double var41 = Math.min(var4 ? (double)Math.clamp((long)var5, 0, 16) : 16.0, Math.max(0.0, var9 - 4.0));
               double var42 = Math.min(var9, var4 ? Math.clamp((double)var6, var41 + 1.0, 20.0) : 20.0);
               double var22 = 0.0;
               int var24 = Math.min(var1.size() - 1, var11 + 64);

               for (int var43 = var11; var43 < var24 && var22 < var9; var43++) {
                  Vec3 var44 = pathPoint(var1.get(var43 + 1), var7);
                  Vec3 var27 = var44.subtract(var13);
                  double var28 = var27.length();
                  if (var28 < 1.0E-6) {
                     var13 = var44;
                  } else {
                     Vec3 var30 = var44;
                     Vec3 var31 = var44;
                     if (var43 + 2 < var1.size()) {
                        Vec3 var32 = pathPoint(var1.get(var43 + 2), var7).subtract(var44);
                        double var33 = var32.length();
                        if (var33 > 1.0E-6 && var27.normalize().dot(var32.normalize()) < 0.999) {
                           double var35 = Math.min(0.15, Math.min(var28, var33) * 0.2);
                           var31 = var44.subtract(var27.scale(var35 / var28));
                           var30 = var44.add(var32.scale(var35 / var33));
                        }
                     }

                     var22 = drawSoftSegment(var40, var0, var13, var31, var22, var9, var41, var42);
                     if (var31 != var44) {
                        Vec3 var45 = var31;

                        for (int var46 = 1; var46 <= 4 && var22 < var9; var46++) {
                           double var34 = (double)var46 / 4.0;
                           Vec3 var36 = var31.scale((1.0 - var34) * (1.0 - var34))
                              .add(var44.scale(2.0 * (1.0 - var34) * var34))
                              .add(var30.scale(var34 * var34));
                           var22 = drawSoftSegment(var40, var0, var45, var36, var22, var9, var41, var42);
                           var45 = var36;
                        }
                     }

                     var13 = var30;
                  }
               }
            } finally {
               RenderDistance.setNearFade(false);
               IRenderer.endLines(var40, settings.renderPathIgnoreDepth.value);
            }
         }
      }
   }

   public static void drawGoal(PoseStack var0, IPlayerContext var1, Goal var2, float var3, Color var4) {
      drawGoal(null, var0, var1, var2, var3, var4, true);
   }

   private static void drawDankLitGoalBox(
      BufferBuilder var0,
      PoseStack var1,
      Color var2,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      boolean var19
   ) {
      if (RenderDistance.boxVisible(var3 + posX(), var11 + posY(), var7 + posZ(), var5 + posX(), var13 + posY(), var9 + posZ())) {
         var11 = Math.max(var11, RenderDistance.centerY() - posY() - 20.0);
         var13 = Math.min(var13, RenderDistance.centerY() - posY() + 20.0);
         if (var19) {
            var0 = IRenderer.startLines(var2);
         }

         renderHorizontalQuad(var0, var1, var3, var5, var7, var9, var15, settings.goalRenderLineWidthPixels.value);
         renderHorizontalQuad(var0, var1, var3, var5, var7, var9, var17, settings.goalRenderLineWidthPixels.value);

         for (double var20 = var11; var20 < var13; var20 += 16.0) {
            double var22 = Math.min(var13, var20 + 16.0);
            IRenderer.emitLine(var0, var1, var3, var20, var7, var3, var22, var7, 0.0, 1.0, 0.0, settings.goalRenderLineWidthPixels.value);
            IRenderer.emitLine(var0, var1, var5, var20, var7, var5, var22, var7, 0.0, 1.0, 0.0, settings.goalRenderLineWidthPixels.value);
            IRenderer.emitLine(var0, var1, var5, var20, var9, var5, var22, var9, 0.0, 1.0, 0.0, settings.goalRenderLineWidthPixels.value);
            IRenderer.emitLine(var0, var1, var3, var20, var9, var3, var22, var9, 0.0, 1.0, 0.0, settings.goalRenderLineWidthPixels.value);
         }

         if (var19) {
            IRenderer.endLines(var0, settings.renderGoalIgnoreDepth.value);
         }
      }
   }

   private static float pathAlpha(double var0, double var2, double var4) {
      double var6 = Math.clamp((var4 - var0) / (var4 - var2), 0.0, 1.0);
      return (float)(0.4 * var6 * var6 * (3.0 - 2.0 * var6));
   }

   private static void renderHorizontalQuad(BufferBuilder var0, PoseStack var1, double var2, double var4, double var6, double var8, double var10, float var12) {
      if (var10 != 0.0) {
         IRenderer.emitLine(var0, var1, var2, var10, var6, var4, var10, var6, 1.0, 0.0, 0.0, var12);
         IRenderer.emitLine(var0, var1, var4, var10, var6, var4, var10, var8, 0.0, 0.0, 1.0, var12);
         IRenderer.emitLine(var0, var1, var4, var10, var8, var2, var10, var8, -1.0, 0.0, 0.0, var12);
         IRenderer.emitLine(var0, var1, var2, var10, var8, var2, var10, var6, 0.0, 0.0, -1.0, var12);
      }
   }

   private static Vec3 pathPoint(BetterBlockPos var0, double var1) {
      return new Vec3((double)var0.x + var1, (double)var0.y + var1, (double)var0.z + var1);
   }
}
