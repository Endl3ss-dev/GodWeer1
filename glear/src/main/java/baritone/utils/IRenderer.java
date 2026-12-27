package baritone.utils;

import baritone.api.BaritoneAPI;
import baritone.api.Settings;
import baritone.utils.accessor.IEntityRenderManager;
import baritone.utils.accessor.IRenderPipelines;
import baritone.utils.accessor.IRenderType;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.ColorTargetState;
import com.mojang.blaze3d.pipeline.DepthStencilState;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.BlendFactor;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.awt.Color;
import java.util.function.BiFunction;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.StagedVertexBuffer;
import net.minecraft.client.renderer.StagedVertexBuffer.Draw;
import net.minecraft.client.renderer.StagedVertexBuffer.ExecuteInfo;
import net.minecraft.client.renderer.blockentity.BeaconRenderer;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public interface IRenderer {
   StagedVertexBuffer stagedVertexBuffer = new StagedVertexBuffer(() -> "Baritone Render", 256);
   IEntityRenderManager renderManager = (IEntityRenderManager)Minecraft.getInstance().getEntityRenderDispatcher();
   Settings settings = BaritoneAPI.getSettings();
   Snippet BARITONE_LINES_SNIPPET = RenderPipeline.builder(new Snippet[]{((IRenderPipelines)(new RenderPipelines())).getLinesSnippet()})
      .withColorTargetState(new ColorTargetState(new BlendFunction(BlendFactor.SRC_ALPHA, BlendFactor.ONE_MINUS_SRC_ALPHA, BlendFactor.ONE, BlendFactor.ZERO)))
      .withDepthStencilState(new DepthStencilState(CompareOp.LESS_THAN_OR_EQUAL, false))
      .withCull(false)
      .buildSnippet();
   Snippet BARITONE_BEACON_BEAM_SNIPPET = RenderPipeline.builder(new Snippet[]{((IRenderPipelines)(new RenderPipelines())).getMatricesFogSnippet()})
      .withVertexShader("core/rendertype_beacon_beam")
      .withFragmentShader("core/rendertype_beacon_beam")
      .withBindGroupLayout(BindGroupLayouts.SAMPLER0)
      .withVertexBinding(0, DefaultVertexFormat.BLOCK)
      .withPrimitiveTopology(PrimitiveTopology.QUADS)
      .buildSnippet();
   RenderPipeline BEACON_BEAM_OPAQUE = ((IRenderPipelines)(new RenderPipelines()))
      .baritone$registerPipeline(
         RenderPipeline.builder(new Snippet[]{BARITONE_BEACON_BEAM_SNIPPET})
            .withLocation("pipeline/baritone_beacon_beam_opaque")
            .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false))
            .withCull(true)
            .build()
      );
   RenderPipeline BEACON_BEAM_TRANSLUCENT = ((IRenderPipelines)(new RenderPipelines()))
      .baritone$registerPipeline(
         RenderPipeline.builder(new Snippet[]{BARITONE_BEACON_BEAM_SNIPPET})
            .withLocation("pipeline/baritone_beacon_beam_translucent")
            .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
            .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false))
            .withCull(true)
            .build()
      );
   RenderType linesWithDepthRenderType = ((IRenderType)RenderTypes.lines())
      .createRenderType(
         "renderType/baritone_lines_with_depth",
         RenderSetup.builder(
               RenderPipeline.builder(new Snippet[]{BARITONE_LINES_SNIPPET})
                  .withLocation("pipelines/baritone_lines_with_depth")
                  .withDepthStencilState(new DepthStencilState(CompareOp.LESS_THAN_OR_EQUAL, false))
                  .build()
            )
            .createRenderSetup()
      );
   RenderType linesNoDepthRenderType = ((IRenderType)RenderTypes.lines())
      .createRenderType(
         "renderType/baritone_lines_no_depth",
         RenderSetup.builder(
               RenderPipeline.builder(new Snippet[]{BARITONE_LINES_SNIPPET})
                  .withLocation("pipelines/baritone_lines_no_depth")
                  .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false))
                  .build()
            )
            .createRenderSetup()
      );
   BiFunction<Identifier, Boolean, RenderType> BEACON_BEAM = Util.memoize(
      (var0, var1) -> ((IRenderType)RenderTypes.beaconBeam(BeaconRenderer.BEAM_LOCATION, var1))
            .createRenderType(
               var1 ? "renderType/baritone_beacon_beam_translucent" : "renderType/baritone_beacon_beam_opaque",
               RenderSetup.builder(var1 ? BEACON_BEAM_TRANSLUCENT : BEACON_BEAM_OPAQUE).withTexture("Sampler0", var0).sortOnUpload().createRenderSetup()
            )
   );
   Draw[] draw = new Draw[]{null};
   float[] color = new float[]{1.0F, 1.0F, 1.0F, 255.0F};

   static void endLines(BufferBuilder var0, boolean var1) {
      endBuffer(var0, var1 ? linesNoDepthRenderType : linesWithDepthRenderType);
   }

   static void emitLine(
      BufferBuilder var0,
      PoseStack var1,
      float var2,
      float var3,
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
      double var14 = (double)var8 * (double)var8 + (double)var9 * (double)var9 + (double)var10 * (double)var10;
      if (Double.isFinite(var14)
         && !(var14 < 1.0E-12)
         && Float.isFinite(var11)
         && !(var11 <= 0.0F)
         && Float.isFinite(var12)
         && Float.isFinite(var13)
         && RenderDistance.clipSegment((double)var2, (double)var3, (double)var4, (double)var5, (double)var6, (double)var7)) {
         double sx = (double)var5 - (double)var2;
         double sxx = (double)var6 - (double)var3;
         double sxxx = (double)var7 - (double)var4;
         double sxxxx = RenderDistance.clipStart();
         double sxxxxx = RenderDistance.clipEnd();
         double sxxxxxx = Math.sqrt(sx * sx + sxx * sxx + sxxx * sxxx) * (sxxxxx - sxxxx);
         int sxxxxxxx = Math.max(1, Math.min(40, (int)Math.ceil(sxxxxxx)));
         var12 = Math.clamp(var12, 0.0F, 1.0F);
         var13 = Math.clamp(var13, 0.0F, 1.0F);
         if (!(var12 <= 0.0F) || !(var13 <= 0.0F)) {
            Pose sxxxxxxxx = var1.last();
            double sxxxxxxxxx = (double)var2 + sx * sxxxx;
            double sxxxxxxxxxx = (double)var3 + sxx * sxxxx;
            double sxxxxxxxxxxx = (double)var4 + sxxx * sxxxx;
            float sxxxxxxxxxxxx = (float)((double)var12 + (double)(var13 - var12) * sxxxx)
               * RenderDistance.alphaRelative(sxxxxxxxxx, sxxxxxxxxxx, sxxxxxxxxxxx);
            if (var12 == var13
               && !RenderDistance.hasNearFade()
               && sxxxxxxxxxxxx == var12
               && RenderDistance.alphaRelative((double)var2 + sx * sxxxxx, (double)var3 + sxx * sxxxxx, (double)var4 + sxxx * sxxxxx) == 1.0F) {
               sxxxxxxx = 1;
            }

            for (int sxxxxxxxxxxxxx = 1; sxxxxxxxxxxxxx <= sxxxxxxx; sxxxxxxxxxxxxx++) {
               double sxxxxxxxxxxxxxx = sxxxx + (sxxxxx - sxxxx) * (double)sxxxxxxxxxxxxx / (double)sxxxxxxx;
               double sxxxxxxxxxxxxxxx = (double)var2 + sx * sxxxxxxxxxxxxxx;
               double sxxxxxxxxxxxxxxxx = (double)var3 + sxx * sxxxxxxxxxxxxxx;
               double sxxxxxxxxxxxxxxxxx = (double)var4 + sxxx * sxxxxxxxxxxxxxx;
               float sxxxxxxxxxxxxxxxxxx = (float)((double)var12 + (double)(var13 - var12) * sxxxxxxxxxxxxxx)
                  * RenderDistance.alphaRelative(sxxxxxxxxxxxxxxx, sxxxxxxxxxxxxxxxx, sxxxxxxxxxxxxxxxxx);
               if (sxxxxxxxxxxxx > 0.0F || sxxxxxxxxxxxxxxxxxx > 0.0F) {
                  var0.addVertex(sxxxxxxxx, (float)sxxxxxxxxx, (float)sxxxxxxxxxx, (float)sxxxxxxxxxxx)
                     .setColor(color[0], color[1], color[2], sxxxxxxxxxxxx)
                     .setNormal(sxxxxxxxx, var8, var9, var10)
                     .setLineWidth(var11);
                  var0.addVertex(sxxxxxxxx, (float)sxxxxxxxxxxxxxxx, (float)sxxxxxxxxxxxxxxxx, (float)sxxxxxxxxxxxxxxxxx)
                     .setColor(color[0], color[1], color[2], sxxxxxxxxxxxxxxxxxx)
                     .setNormal(sxxxxxxxx, var8, var9, var10)
                     .setLineWidth(var11);
               }

               sxxxxxxxxx = sxxxxxxxxxxxxxxx;
               sxxxxxxxxxx = sxxxxxxxxxxxxxxxx;
               sxxxxxxxxxxx = sxxxxxxxxxxxxxxxxx;
               sxxxxxxxxxxxx = sxxxxxxxxxxxxxxxxxx;
            }
         }
      }
   }

   static BufferBuilder startLines(Color var0) {
      return startLines(var0, 0.4F);
   }

   static void emitTexturedVertex(
      BufferBuilder var0, Pose var1, float var2, float var3, float var4, int var5, float var6, float var7, float var8, float var9, float var10
   ) {
      var0.addVertex(var1, var2, var3, var4)
         .setColor(var5)
         .setUv(var6, var7)
         .setOverlay(OverlayTexture.NO_OVERLAY)
         .setLight(15728880)
         .setNormal(var1, var8, var9, var10);
   }

   static void beginFrame(Entity var0, float var1) {
      double var2 = renderManager.renderPosX();
      double sx = renderManager.renderPosY();
      double sxx = renderManager.renderPosZ();
      double sxxx = (double)Math.clamp(var1, 0.0F, 1.0F);
      RenderDistance.setFrame(
         var0 == null ? var2 : var0.xo + (var0.getX() - var0.xo) * sxxx,
         var0 == null ? sx : var0.yo + (var0.getY() - var0.yo) * sxxx,
         var0 == null ? sxx : var0.zo + (var0.getZ() - var0.zo) * sxxx,
         var2,
         sx,
         sxx
      );
   }

   static BufferBuilder startLines(Color var0, float var1) {
      glColor(var0, var1);
      draw[0] = stagedVertexBuffer.appendDraw(DefaultVertexFormat.POSITION_COLOR_NORMAL_LINE_WIDTH, PrimitiveTopology.LINES);
      return (BufferBuilder)stagedVertexBuffer.getVertexBuilder(draw[0]);
   }

   static void emitLine(
      BufferBuilder var0,
      PoseStack var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11
   ) {
      emitLine(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, color[3], color[3]);
   }

   static void emitLine(
      BufferBuilder var0,
      PoseStack var1,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      float var20
   ) {
      emitLine(var0, var1, (float)var2, (float)var4, (float)var6, (float)var8, (float)var10, (float)var12, (float)var14, (float)var16, (float)var18, var20);
   }

   static BufferBuilder startBlockQuads() {
      draw[0] = stagedVertexBuffer.appendDraw(DefaultVertexFormat.BLOCK, PrimitiveTopology.QUADS);
      return (BufferBuilder)stagedVertexBuffer.getVertexBuilder(draw[0]);
   }

   static RenderType beaconBeam(Identifier var0, boolean var1) {
      return BEACON_BEAM.apply(var0, var1);
   }

   static void glColor(Color var0, float var1) {
      float[] var2 = var0.getColorComponents(null);
      color[0] = var2[0];
      color[1] = var2[1];
      color[2] = var2[2];
      color[3] = var1;
   }

   static RenderType beaconBeam(Identifier var0, boolean var1, boolean var2) {
      return var2 ? beaconBeam(var0, var1) : RenderTypes.beaconBeam(var0, var1);
   }

   static void endBuffer(BufferBuilder var0, RenderType var1) {
      stagedVertexBuffer.upload();
      ExecuteInfo var2 = stagedVertexBuffer.getExecuteInfo(draw[0]);
      if (var2 != null) {
         var1.prepare().drawFromBuffer(var2);
      }

      stagedVertexBuffer.endFrame();
   }

   static void emitLine(BufferBuilder var0, PoseStack var1, Vec3 var2, Vec3 var3, float var4) {
      double var5 = renderManager.renderPosX();
      double sx = renderManager.renderPosY();
      double sxx = renderManager.renderPosZ();
      emitLine(var0, var1, var2.x - var5, var2.y - sx, var2.z - sxx, var3.x - var5, var3.y - sx, var3.z - sxx, var4);
   }

   static void emitAABB(BufferBuilder var0, PoseStack var1, AABB var2, float var3) {
      if (RenderDistance.boxVisible(var2.minX, var2.minY, var2.minZ, var2.maxX, var2.maxY, var2.maxZ)) {
         AABB var4 = var2.move(-renderManager.renderPosX(), -renderManager.renderPosY(), -renderManager.renderPosZ());
         emitLine(var0, var1, var4.minX, var4.minY, var4.minZ, var4.maxX, var4.minY, var4.minZ, 1.0, 0.0, 0.0, var3);
         emitLine(var0, var1, var4.maxX, var4.minY, var4.minZ, var4.maxX, var4.minY, var4.maxZ, 0.0, 0.0, 1.0, var3);
         emitLine(var0, var1, var4.maxX, var4.minY, var4.maxZ, var4.minX, var4.minY, var4.maxZ, -1.0, 0.0, 0.0, var3);
         emitLine(var0, var1, var4.minX, var4.minY, var4.maxZ, var4.minX, var4.minY, var4.minZ, 0.0, 0.0, -1.0, var3);
         emitLine(var0, var1, var4.minX, var4.maxY, var4.minZ, var4.maxX, var4.maxY, var4.minZ, 1.0, 0.0, 0.0, var3);
         emitLine(var0, var1, var4.maxX, var4.maxY, var4.minZ, var4.maxX, var4.maxY, var4.maxZ, 0.0, 0.0, 1.0, var3);
         emitLine(var0, var1, var4.maxX, var4.maxY, var4.maxZ, var4.minX, var4.maxY, var4.maxZ, -1.0, 0.0, 0.0, var3);
         emitLine(var0, var1, var4.minX, var4.maxY, var4.maxZ, var4.minX, var4.maxY, var4.minZ, 0.0, 0.0, -1.0, var3);
         emitLine(var0, var1, var4.minX, var4.minY, var4.minZ, var4.minX, var4.maxY, var4.minZ, 0.0, 1.0, 0.0, var3);
         emitLine(var0, var1, var4.maxX, var4.minY, var4.minZ, var4.maxX, var4.maxY, var4.minZ, 0.0, 1.0, 0.0, var3);
         emitLine(var0, var1, var4.maxX, var4.minY, var4.maxZ, var4.maxX, var4.maxY, var4.maxZ, 0.0, 1.0, 0.0, var3);
         emitLine(var0, var1, var4.minX, var4.minY, var4.maxZ, var4.minX, var4.maxY, var4.maxZ, 0.0, 1.0, 0.0, var3);
      }
   }

   static void emitAABB(BufferBuilder var0, PoseStack var1, AABB var2, double var3, float var5) {
      emitAABB(var0, var1, var2.inflate(var3, var3, var3), var5);
   }

   static void emitLine(BufferBuilder var0, PoseStack var1, double var2, double var4, double var6, double var8, double var10, double var12, float var14) {
      double var15 = var8 - var2;
      double sx = var10 - var4;
      double sxx = var12 - var6;
      double sxxx = var15 * var15 + sx * sx + sxx * sxx;
      if (Double.isFinite(sxxx) && !(sxxx < 1.0E-12)) {
         double sxxxx = 1.0 / Math.sqrt(sxxx);
         float sxxxxx = (float)(var15 * sxxxx);
         float sxxxxxx = (float)(sx * sxxxx);
         float sxxxxxxx = (float)(sxx * sxxxx);
         emitLine(var0, var1, var2, var4, var6, var8, var10, var12, (double)sxxxxx, (double)sxxxxxx, (double)sxxxxxxx, var14);
      }
   }

   static void emitLineGradient(
      BufferBuilder var0, PoseStack var1, double var2, double var4, double var6, double var8, double var10, double var12, float var14, float var15, float var16
   ) {
      double var17 = var8 - var2;
      double sx = var10 - var4;
      double sxx = var12 - var6;
      double sxxx = var17 * var17 + sx * sx + sxx * sxx;
      if (Double.isFinite(sxxx) && !(sxxx < 1.0E-12)) {
         double sxxxx = 1.0 / Math.sqrt(sxxx);
         emitLine(
            var0,
            var1,
            (float)var2,
            (float)var4,
            (float)var6,
            (float)var8,
            (float)var10,
            (float)var12,
            (float)(var17 * sxxxx),
            (float)(sx * sxxxx),
            (float)(sxx * sxxxx),
            var14,
            var15,
            var16
         );
      }
   }
}
