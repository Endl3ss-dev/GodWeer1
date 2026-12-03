package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import org.joml.Vector4f;

public final class SdfGlyph implements CustomGuiRenderSupport {
   private final int unicode;
   private final float u0;
   private final float u1;
   private final float v0;
   private final float v1;
   private final float advance;
   private final float planeTop;
   private final float planeWidth;
   private final float planeHeight;
   private static final float Щк6 = -1.0F;
   private static final float Щк8 = 255.0F;
   private static final float Щкю = 255.0F;
   private static final float Щкм = 255.0F;
   private static final float Щкь = 255.0F;
   private static final float Щки = -1.0F;
   private static final float Щке = 255.0F;
   private static final float ЩкМ = 255.0F;
   private static final float Щкч = 255.0F;
   private static final float Щкп = 255.0F;
   private static final float ЩкЫ = -1.0F;
   private static final float Щк诶 = 255.0F;
   private static final float ЩкБ = 0.5F;
   private static final float Щк西 = 255.0F;
   private static final float ЩкК = 4.0F;
   private static final float Щк弟 = 4.0F;
   private static final float ЩкО = 4.0F;
   private static final float ЩкВ = 4.0F;
   private static final float ЩкЬ = 3.0F;

   public float getPlaneHeight() {
      return this.planeHeight;
   }

   public float renderFaded(
      VertexConsumer vertices, float size, float distanceRange, int samplerIndex, float x, float y, int color, float fadeStart, float fadeEnd
   ) {
      y -= this.planeTop * size;
      float var10 = this.planeWidth * size;
      float var11 = this.planeHeight * size;
      float var12 = this.advance * size;
      if (x >= fadeEnd) {
         return var12;
      } else {
         float var13 = 2.0F / (float)Minecraft.getInstance().getWindow().getScreenWidth() * var10;
         float var14 = 2.0F / (float)Minecraft.getInstance().getWindow().getScreenHeight() * var11;
         float var15 = -1.0F + x * 2.0F / (float)Minecraft.getInstance().getWindow().getScreenWidth();
         float var16 = 1.0F - y * 2.0F / (float)Minecraft.getInstance().getWindow().getScreenHeight() - var14;
         Vector4f var17 = ColorUtils.normalizedArgb(color);
         float var18 = GuiRenderContext.getOpacity() / 255.0F;
         float var19 = this.fadeAlpha(x, fadeStart, fadeEnd);
         float var20 = this.fadeAlpha(x + var10, fadeStart, fadeEnd);
         vertices.addVertex(GuiRenderContext.getMatrix(), var15, var16, 0.0F)
            .setUv(this.u0, this.v1)
            .setColor(var17.x, var17.y, var17.z, var17.w * var18 * var19)
            .setUv1(Math.round(distanceRange), samplerIndex)
            .setUv2(0, 0);
         vertices.addVertex(GuiRenderContext.getMatrix(), var15 + var13, var16, 0.0F)
            .setUv(this.u1, this.v1)
            .setColor(var17.x, var17.y, var17.z, var17.w * var18 * var20)
            .setUv1(Math.round(distanceRange), samplerIndex)
            .setUv2(0, 0);
         vertices.addVertex(GuiRenderContext.getMatrix(), var15 + var13, var16 + var14, 0.0F)
            .setUv(this.u1, this.v0)
            .setColor(var17.x, var17.y, var17.z, var17.w * var18 * var20)
            .setUv1(Math.round(distanceRange), samplerIndex)
            .setUv2(0, 0);
         vertices.addVertex(GuiRenderContext.getMatrix(), var15, var16 + var14, 0.0F)
            .setUv(this.u0, this.v0)
            .setColor(var17.x, var17.y, var17.z, var17.w * var18 * var19)
            .setUv1(Math.round(distanceRange), samplerIndex)
            .setUv2(0, 0);
         return var12;
      }
   }

   public float render(CustomVertexBuilder vertices, float x, float y, float size, float distanceRange, int color, int samplerIndex) {
      y -= this.planeTop * size;
      float var8 = this.planeWidth * size;
      float var9 = this.planeHeight * size;
      float var10 = 0.5F;
      float var11 = CustomGuiRenderContext.getOpacity() / 255.0F;
      Vector4f var12 = this.toClipRect(x, y, var8, var9);
      Vector4f var13 = ColorUtils.normalizedArgb(color);
      Vector4f var14 = this.getScissorBounds(new Vector4f(x, y, var8, var9));
      vertices.addVertex(CustomGuiRenderContext.getMatrix(), var12.x, var12.y, 0.0F)
         .setColor(var13.x, var13.y, var13.z, var13.w * var11)
         .setUv(this.u0, this.v1)
         .setParameters(distanceRange, 4.0F)
         .setSize(var10, (float)samplerIndex)
         .setRadii(0.0F, 0.0F, 0.0F, 0.0F)
         .setScissor(var14.x, var14.y, var14.z, var14.w);
      vertices.addVertex(CustomGuiRenderContext.getMatrix(), var12.x + var12.z, var12.y, 0.0F)
         .setColor(var13.x, var13.y, var13.z, var13.w * var11)
         .setUv(this.u1, this.v1)
         .setParameters(distanceRange, 4.0F)
         .setSize(var10, (float)samplerIndex)
         .setRadii(0.0F, 0.0F, 0.0F, 0.0F)
         .setScissor(var14.x, var14.y, var14.z, var14.w);
      vertices.addVertex(CustomGuiRenderContext.getMatrix(), var12.x + var12.z, var12.y + var12.w, 0.0F)
         .setColor(var13.x, var13.y, var13.z, var13.w * var11)
         .setUv(this.u1, this.v0)
         .setParameters(distanceRange, 4.0F)
         .setSize(var10, (float)samplerIndex)
         .setRadii(0.0F, 0.0F, 0.0F, 0.0F)
         .setScissor(var14.x, var14.y, var14.z, var14.w);
      vertices.addVertex(CustomGuiRenderContext.getMatrix(), var12.x, var12.y + var12.w, 0.0F)
         .setColor(var13.x, var13.y, var13.z, var13.w * var11)
         .setUv(this.u0, this.v0)
         .setParameters(distanceRange, 4.0F)
         .setSize(var10, (float)samplerIndex)
         .setRadii(0.0F, 0.0F, 0.0F, 0.0F)
         .setScissor(var14.x, var14.y, var14.z, var14.w);
      return this.advance * size;
   }

   public float getWidth(float size) {
      return this.planeWidth * size;
   }

   public float getPlaneTop() {
      return this.planeTop;
   }

   public float render(VertexConsumer vertices, float size, float distanceRange, int samplerIndex, float x, float y, int color) {
      y -= this.planeTop * size;
      float var8 = this.planeWidth * size;
      float var9 = this.planeHeight * size;
      float var10 = 2.0F / (float)Minecraft.getInstance().getWindow().getScreenWidth() * var8;
      float var11 = 2.0F / (float)Minecraft.getInstance().getWindow().getScreenHeight() * var9;
      float var12 = -1.0F + x * 2.0F / (float)Minecraft.getInstance().getWindow().getScreenWidth();
      float var13 = 1.0F - y * 2.0F / (float)Minecraft.getInstance().getWindow().getScreenHeight() - var11;
      Vector4f var14 = ColorUtils.normalizedArgb(color);
      vertices.addVertex(GuiRenderContext.getMatrix(), var12, var13, 0.0F)
         .setUv(this.u0, this.v1)
         .setColor(var14.x, var14.y, var14.z, var14.w * (GuiRenderContext.getOpacity() / 255.0F))
         .setUv1(Math.round(distanceRange), samplerIndex)
         .setUv2(0, 0);
      vertices.addVertex(GuiRenderContext.getMatrix(), var12 + var10, var13, 0.0F)
         .setUv(this.u1, this.v1)
         .setColor(var14.x, var14.y, var14.z, var14.w * (GuiRenderContext.getOpacity() / 255.0F))
         .setUv1(Math.round(distanceRange), samplerIndex)
         .setUv2(0, 0);
      vertices.addVertex(GuiRenderContext.getMatrix(), var12 + var10, var13 + var11, 0.0F)
         .setUv(this.u1, this.v0)
         .setColor(var14.x, var14.y, var14.z, var14.w * (GuiRenderContext.getOpacity() / 255.0F))
         .setUv1(Math.round(distanceRange), samplerIndex)
         .setUv2(0, 0);
      vertices.addVertex(GuiRenderContext.getMatrix(), var12, var13 + var11, 0.0F)
         .setUv(this.u0, this.v0)
         .setColor(var14.x, var14.y, var14.z, var14.w * (GuiRenderContext.getOpacity() / 255.0F))
         .setUv1(Math.round(distanceRange), samplerIndex)
         .setUv2(0, 0);
      return this.advance * size;
   }

   public float render(VertexConsumer vertices, float size, float x, float y, int color) {
      y -= this.planeTop * size;
      float var6 = this.planeWidth * size;
      float var7 = this.planeHeight * size;
      float var8 = 2.0F / (float)Minecraft.getInstance().getWindow().getScreenWidth() * var6;
      float var9 = 2.0F / (float)Minecraft.getInstance().getWindow().getScreenHeight() * var7;
      float var10 = -1.0F + x * 2.0F / (float)Minecraft.getInstance().getWindow().getScreenWidth();
      float var11 = 1.0F - y * 2.0F / (float)Minecraft.getInstance().getWindow().getScreenHeight() - var9;
      Vector4f var12 = ColorUtils.normalizedArgb(color);
      vertices.addVertex(GuiRenderContext.getMatrix(), var10, var11, 0.0F)
         .setUv(this.u0, this.v1)
         .setColor(var12.x, var12.y, var12.z, var12.w * (GuiRenderContext.getOpacity() / 255.0F));
      vertices.addVertex(GuiRenderContext.getMatrix(), var10 + var8, var11, 0.0F)
         .setUv(this.u1, this.v1)
         .setColor(var12.x, var12.y, var12.z, var12.w * (GuiRenderContext.getOpacity() / 255.0F));
      vertices.addVertex(GuiRenderContext.getMatrix(), var10 + var8, var11 + var9, 0.0F)
         .setUv(this.u1, this.v0)
         .setColor(var12.x, var12.y, var12.z, var12.w * (GuiRenderContext.getOpacity() / 255.0F));
      vertices.addVertex(GuiRenderContext.getMatrix(), var10, var11 + var9, 0.0F)
         .setUv(this.u0, this.v0)
         .setColor(var12.x, var12.y, var12.z, var12.w * (GuiRenderContext.getOpacity() / 255.0F));
      return this.advance * size;
   }

   public int getUnicode() {
      return this.unicode;
   }

   private float fadeAlpha(float x, float fadeStart, float fadeEnd) {
      if (x <= fadeStart) {
         return 1.0F;
      } else if (x >= fadeEnd) {
         return 0.0F;
      } else {
         float var4 = (fadeEnd - x) / (fadeEnd - fadeStart);
         return var4 * var4 * (3.0F - 2.0F * var4);
      }
   }

   public Vector4f getUv() {
      return new Vector4f(this.u0, this.v0, this.u1, this.v1);
   }

   public float getAdvance(float size) {
      return this.advance * size;
   }

   public SdfGlyph(FontMetadata.Glyph glyph, float atlasWidth, float atlasHeight) {
      this.unicode = glyph.getUnicode();
      this.advance = glyph.getAdvance();
      FontMetadata.Bounds var4 = glyph.getAtlasBounds();
      if (var4 != null) {
         this.u0 = var4.getLeft() / atlasWidth;
         this.u1 = var4.getRight() / atlasWidth;
         this.v0 = 1.0F - var4.getTop() / atlasHeight;
         this.v1 = 1.0F - var4.getBottom() / atlasHeight;
      } else {
         this.u0 = this.u1 = this.v0 = this.v1 = 0.0F;
      }

      FontMetadata.Bounds var5 = glyph.getPlaneBounds();
      if (var5 != null) {
         this.planeWidth = var5.getRight() - var5.getLeft();
         this.planeHeight = var5.getTop() - var5.getBottom();
         this.planeTop = var5.getTop();
      } else {
         this.planeWidth = this.planeHeight = this.planeTop = 0.0F;
      }
   }
}
