package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import sg.ec.compat.ShaderSource;
import sg.ec.compat.FilterMode;
import sg.ec.compat.GpuTextureView;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.joml.Vector4i;

public final class GuiRenderContext {
   private static final float уи = 13.0F;
   private static final float уе = 13.0F;
   private static final double уМ = 255.0;
   private static Matrix4f pivotTransform;
   private static final float уч = 13.0F;
   private static final double уп = 255.0;
   private static final float уЫ = 16.0F;
   private static final float у诶 = 16.0F;
   private static final float уБ = 16.0F;
   private static final double у西 = 127.0;
   private static final float уК = 9.0F;
   private static boolean itemRendererUsed;
   private static final float у弟 = 17.0F;
   private static final float уО = 17.0F;
   private static final double уВ = 255.0;
   private static final float уЬ = 2.2F;
   private static final String уУ = new String("*");
   private static final String уб = new String("*");
   private static final float уС = 0.5F;
   private static final String уд = new String("*");
   private static final float уИ = 0.5F;
   private static final float у9 = 255.0F;
   private static final float ук = 255.0F;
   private static final float у3 = 255.0F;
   private static final float у衣 = 255.0F;
   private static final float уХ = 0.18F;
   private static final float у1 = 12.0F;
   private static final float ун = 0.5F;
   private static final float у_ = 0.5F;
   private static final float у0 = 0.1F;
   private static final float уу = 1.0E9F;
   private static final float уI = 30.0F;
   private static final float уы = 30.0F;
   private static final float уш = 30.0F;
   private static final float уц = 0.5F;
   private static final String IЕ = new String("mmm");
   private static final float IЗ = 0.5F;
   private static final float IН = 0.5F;
   private static final float IЩ = 0.5F;
   private static final float Iа = -1.0F;
   private static final float Iс = 255.0F;
   private static final String Iх = new String("This is a utility class and cannot be instantiated");
   private static final float I必 = 255.0F;
   private static Matrix4f matrix = new Matrix4f();
   private static final Matrix4f Ь = new Matrix4f();
   private static final Deque<GuiRenderContext.TransformState> transformStack = new ArrayDeque<>();
   private static boolean scissorEnabled = false;
   private static final Vector4f scissor = new Vector4f();
   private static float opacity = 255.0F;
   private static final Deque<Vector4f> scissorStack = new ArrayDeque<>();
   private static final Deque<Boolean> scissorEnabledStack = new ArrayDeque<>();
   private static final Vector3f verticalFade = new Vector3f();
   private static final Deque<Vector3f> verticalFadeStack = new ArrayDeque<>();
   private static final Map<GuiRenderContext.MarqueeKey, GuiRenderContext.MarqueeState> marqueeStates = new LinkedHashMap<>();

   public static Vector3f getVerticalFade() {
      return verticalFade;
   }

   private static TimeDialRenderer getTimeDialRenderer() {
      return GuiRenderContext.TimeDialRendererHolder.INSTANCE;
   }

   private GuiRenderContext() {
      throw new UnsupportedOperationException(Iх);
   }

   public static void popTransform() {
      if (transformStack.isEmpty()) {
         pivotTransform = null;
         matrix = new Matrix4f();
      } else {
         GuiRenderContext.TransformState var0 = transformStack.pop();
         matrix = var0.matrix();
         pivotTransform = var0.transform();
      }
   }

   private static FontTextRenderer getTextRenderer() {
      return GuiRenderContext.TextRendererHolder.INSTANCE;
   }

   public static float getCapHeight(SdfFont font, float size) {
      return font.getRenderer().getCapHeight(size);
   }

   public static void pushScale(float pivotX, float pivotY) {
      pushScale(pivotX, pivotY, HudScaleCoordinates.getScale());
   }

   private static GuiTextureRenderer getTextureRenderer() {
      return GuiRenderContext.TextureRendererHolder.INSTANCE;
   }

   public static void resetTransform() {
      transformStack.clear();
      pivotTransform = null;
      matrix = new Matrix4f();
   }

   public static void drawBlur(float x, float y, float width, float height, float amount, Vector4f radii, int argb) {
      drawBlur(x, y, width, height, amount, radii, new Vector4i(argb));
   }

   public static void drawTexture(float x, float y, float width, float height, float radius, Vector4f uvRect, int argb, ResourceLocation id, FilterMode filter) {
      drawTexture(x, y, width, height, new Vector4f(radius), uvRect, new Vector4i(argb), id, filter);
   }

   public static void drawBlur(float x, float y, float width, float height, float amount, Vector4f radii, Vector4i colors) {
   }

   public static void drawPanel(float x, float y, float width, float height, float radius) {
      ThemePanels.drawPanel(x, y, width, height, radius, false);
   }

   private static GuiBlurRenderer getBlurRenderer() {
      return GuiRenderContext.BlurRendererHolder.INSTANCE;
   }

   public static void drawOutline(float x, float y, float width, float height, float thickness, Vector4f radii, int argb) {
      drawOutline(x, y, width, height, thickness, radii, new Vector4i(argb));
   }

   public static void drawText(SdfFont font, String text, float x, float y, int size, int argb) {
      getTextRenderer().ш(font, NameProtectText.protectText(text), x, y, size, argb);
   }

   public static void drawText(SdfFont font, Component component, float x, float y, int size, int argb) {
      getTextRenderer().э(font, NameProtectText.protectComponent(component), x, y, size, argb);
   }

   public static void drawTimeDial(float x, float y, float width, float height, float phase, float hover) {
      getTimeDialRenderer().draw(x, y, width, height, phase, hover);
   }

   public static void drawFittedItem(ItemStack stack, float x, float y, float width, float height) {
      getItemRenderer().drawFitted(stack, x, y, width, height);
   }

   public static GpuTextureView getItemTexture(ItemStack stack, float scale) {
      return getItemRenderer().getTexture(stack, scale);
   }

   public static void drawItem(ItemStack stack, float x, float y, float scale) {
      drawItem(stack, x, y, scale, true);
   }

   public static void drawShadow(float x, float y, float width, float height, float spread, int argb) {
      drawShadow(x, y, width, height, new Vector4f(spread), argb);
   }

   public static void drawTexture(float x, float y, float width, float height, float radius, Vector4f uvRect, int argb, ResourceLocation id) {
      drawTexture(x, y, width, height, new Vector4f(radius), uvRect, new Vector4i(argb), id);
   }

   public static void disableScissor() {
      scissorEnabled = false;
   }

   public static void drawRoundedRect(float x, float y, float width, float height, Vector4f radii, int argb) {
      drawRoundedRect(x, y, width, height, radii, new Vector4i(argb));
   }

   public static Matrix4f getMatrix() {
      return matrix;
   }

   public static void drawTexture(float x, float y, float width, float height, float radius, Vector4f uvRect, Vector4i colors, ResourceLocation id) {
      drawTexture(x, y, width, height, new Vector4f(radius), uvRect, colors, id);
   }

   public static void drawRotatedItem(ItemStack stack, float x, float y, float scale, float pitch, float yaw, float roll) {
      getItemRenderer().drawRotated(stack, x, y, scale, pitch, yaw, roll);
   }

   public static void drawTexture(float x, float y, float width, float height, Vector4f radii, Vector4i colors, ResourceLocation id) {
      drawTexture(x, y, width, height, radii, new Vector4f(1.0F), colors, id);
   }

   public static void drawItem(ItemStack stack, float x, float y, float scale, boolean decorations) {
      if (!stack.isEmpty()) {
         getItemRenderer().draw(stack, x, y, scale);
         if (decorations) {
            drawItemDecorations(stack, x, y, scale);
         }
      }
   }

   public static void drawBlur(float x, float y, float width, float height, float amount, float radius, Vector4i colors) {
      drawBlur(x, y, width, height, amount, new Vector4f(radius), colors);
   }

   public static void advanceItemFrame() {
      if (itemRendererUsed) {
         GuiRenderContext.ItemRendererHolder.INSTANCE.tick();
      }
   }

   public static void drawTexture(float x, float y, float width, float height, float radius, int argb, ResourceLocation id) {
      drawTexture(x, y, width, height, new Vector4f(radius), new Vector4f(1.0F), new Vector4i(argb), id);
   }

   private static GuiOutlineRenderer getOutlineRenderer() {
      return GuiRenderContext.OutlineRendererHolder.INSTANCE;
   }

   public static void drawScrolledText(
      SdfFont font, String text, float x, float y, float size, int argb, float maxWidth, float scrollOffset, float fadeLeft, float fadeRight
   ) {
      if (maxWidth > 0.0F && Float.isFinite(maxWidth) && size > 0.0F) {
         getTextRenderer().э(font, NameProtectText.protectText(text), x, y, size, argb, 0.0F, 0.5F, 1.0F, maxWidth, scrollOffset, fadeLeft, fadeRight);
      }
   }

   public static void clearTransform() {
      resetTransform();
   }

   public static void popScissor() {
      if (!scissorStack.isEmpty() && !scissorEnabledStack.isEmpty()) {
         Vector4f var0 = scissorStack.pop();
         boolean var1 = scissorEnabledStack.pop();
         scissor.set(var0);
         scissorEnabled = var1;
      } else {
         disableScissor();
      }
   }

   public static void drawRoundedRect(float x, float y, float width, float height, float radius, Vector4i colors) {
      drawRoundedRect(x, y, width, height, new Vector4f(radius), colors);
   }

   public static float getTextWidth(SdfFont font, String text, float size, float glyphWidthScale) {
      return font.getRenderer().getWidth(NameProtectText.protectText(text), size, 0.0F, glyphWidthScale);
   }

   public static void drawOutline(float x, float y, float width, float height, float thickness, Vector4f radii, Vector4i colors) {
      getOutlineRenderer().draw(x, y, width, height, thickness, radii, colors);
   }

   private static StandaloneItemRenderer getItemRenderer() {
      itemRendererUsed = true;
      return GuiRenderContext.ItemRendererHolder.INSTANCE;
   }

   public static void setMatrix(Matrix4f transform) {
      Matrix4f var1 = transform == null ? new Matrix4f() : new Matrix4f(transform);
      matrix = pivotTransform == null ? var1 : new Matrix4f(pivotTransform).mul(var1);
   }

   private static void drawItemDecorations(ItemStack stack, float x, float y, float scale) {
      if (stack.isBarVisible()) {
         int var4 = stack.getBarColor();
         drawRoundedRect(x + 2.0F * scale, y + 13.0F * scale, 13.0F * scale, 2.0F * scale, 0.0F, ColorUtils.packArgb(0, 0, 0, 255.0));
         drawRoundedRect(
            x + 2.0F * scale,
            y + 13.0F * scale,
            (float)stack.getBarWidth() * scale,
            scale,
            0.0F,
            ColorUtils.packArgb(var4 >> 16 & 0xFF, var4 >> 8 & 0xFF, var4 & 0xFF, 255.0)
         );
      }

      if (MinecraftAccess.MC.player != null) {
         float var7 = MinecraftAccess.MC
            .player
            .getCooldowns()
            .getCooldownPercent(stack, MinecraftAccess.MC.getDeltaTracker().getGameTimeDeltaPartialTick(true));
         if (var7 > 0.0F) {
            drawRoundedRect(x, y + 16.0F * scale * (1.0F - var7), 16.0F * scale, 16.0F * scale * var7, 0.0F, ColorUtils.packArgb(255, 255, 255, 127.0));
         }
      }

      if (stack.getCount() != 1) {
         String var8 = String.valueOf(stack.getCount());
         int var5 = Math.max(7, Math.round(9.0F * scale));
         float var6 = getTextWidth(SdfFonts.medium(), var8, var5);
         drawText(SdfFonts.medium(), var8, x + 17.0F * scale - var6, y + 17.0F * scale - (float)var5, var5, ColorUtils.packArgb(255, 255, 255, 255.0));
      }
   }

   public static void setOpacity(float value) {
      opacity = value;
   }

   public static float getTextWidth(SdfFont font, String text, int size) {
      return font.getRenderer().getWidth(NameProtectText.protectText(text), (float)size, 0.0F);
   }

   public static Vector4f getScissor() {
      return scissor;
   }

   public static void precompileShaders(ShaderSource shaderSource) {
      getRectRenderer().precompile(shaderSource);
      getOutlineRenderer().precompile(shaderSource);
      getTextureRenderer().precompile(shaderSource);
      getTextRenderer().ф(shaderSource);
      LoadingVeilRenderer.precompile(shaderSource);
   }

   private static Matrix4f createPivotScale(float pivotX, float pivotY, float scale) {
      float var3 = Math.max(1.0F, (float)MinecraftAccess.MC.getWindow().getScreenWidth());
      float var4 = Math.max(1.0F, (float)MinecraftAccess.MC.getWindow().getScreenHeight());
      float var5 = -1.0F + pivotX * 2.0F / var3;
      float var6 = 1.0F - pivotY * 2.0F / var4;
      return new Matrix4f().translate(var5, var6, 0.0F).scale(scale, scale, 1.0F).translate(-var5, -var6, 0.0F);
   }

   public static void drawOutline(float x, float y, float width, float height, float thickness, float radius, int argb) {
      drawOutline(x, y, width, height, thickness, new Vector4f(radius), new Vector4i(argb));
   }

   private static GuiRectRenderer getRectRenderer() {
      return GuiRenderContext.RectRendererHolder.INSTANCE;
   }

   public static boolean isScissorEnabled() {
      return scissorEnabled;
   }

   public static void drawShinyText(SdfFont font, String text, float x, float y, float size, int argb, int shineColor, float shineProgress) {
      getTextRenderer().衣(font, text, x, y, size, argb, shineColor, shineProgress);
   }

   public static void drawItem(GuiGraphics extractor, ItemStack stack, float x, float y, float scale) {
      drawItem(extractor, stack, x, y, scale, true);
   }

   public static void drawRoundedRect(float x, float y, float width, float height, float radius, int argb) {
      drawRoundedRect(x, y, width, height, new Vector4f(radius), new Vector4i(argb));
   }

   public static void drawMarqueeText(
      SdfFont font, String text, float x, float y, float size, int argb, float thickness, float edge, float glyphWidthScale, boolean hovered, float maxWidth
   ) {
      if (maxWidth > 0.0F && Float.isFinite(maxWidth) && size > 0.0F) {
         String var11 = NameProtectText.protectText(text);
         float var12 = font.getRenderer().getWidth(var11, size, thickness * 0.5F * size, glyphWidthScale);
         if (var12 <= maxWidth) {
            getTextRenderer().衣(font, var11, x, y, size, argb, thickness, edge, glyphWidthScale);
         } else {
            GuiRenderContext.MarqueeKey var13 = new GuiRenderContext.MarqueeKey(font, var11, x, y, size, maxWidth, thickness, glyphWidthScale);
            long var14 = System.nanoTime();
            float var16 = 0.0F;
            GuiRenderContext.MarqueeState var17 = marqueeStates.get(var13);
            if (var17 == null && hovered) {
               if (marqueeStates.size() >= 256) {
                  marqueeStates.remove(marqueeStates.keySet().iterator().next());
               }

               var17 = new GuiRenderContext.MarqueeState();
               var17.lastUpdateNanos = var14;
               marqueeStates.put(var13, var17);
            }

            if (var17 != null) {
               float var18 = Math.min(0.1F, (float)(var14 - var17.lastUpdateNanos) / 1.0E9F);
               var17.lastUpdateNanos = var14;
               float var19 = var12 - maxWidth;
               if (!hovered) {
                  var17.pauseSeconds = 0.0F;
                  var17.scrollingBack = false;
                  var17.offset = Math.max(0.0F, var17.offset - var18 * 30.0F);
                  if (var17.offset == 0.0F) {
                     marqueeStates.remove(var13);
                  }
               } else if (var17.pauseSeconds > 0.0F) {
                  var17.pauseSeconds = Math.max(0.0F, var17.pauseSeconds - var18);
               } else if (var17.scrollingBack) {
                  var17.offset = Math.max(0.0F, var17.offset - var18 * 30.0F);
                  if (var17.offset == 0.0F) {
                     var17.scrollingBack = false;
                     var17.pauseSeconds = 1.0F;
                  }
               } else {
                  var17.offset = Math.min(var19, var17.offset + var18 * 30.0F);
                  if (var17.offset == var19) {
                     var17.scrollingBack = true;
                     var17.pauseSeconds = 1.0F;
                  }
               }

               var16 = var17.offset;
            }

            float var20 = Math.min(maxWidth * 0.5F, font.getRenderer().getWidth(IЕ, size, 0.0F, glyphWidthScale));
            getTextRenderer().衣(font, var11, x, y, size, argb, thickness, edge, glyphWidthScale, maxWidth, var16, var20, var12);
         }
      }
   }

   public static void drawStyledText(SdfFont font, String text, float x, float y, float size, int argb, float thickness, float edge, float glyphWidthScale) {
      getTextRenderer().衣(font, NameProtectText.protectText(text), x, y, size, argb, thickness, edge, glyphWidthScale);
   }

   private static ModuleGlareRenderer getGlareRenderer() {
      return GuiRenderContext.GlareRendererHolder.INSTANCE;
   }

   public static void resetOpacity() {
      opacity = 255.0F;
   }

   public static void drawItem(GuiGraphics extractor, ItemStack stack, float x, float y, float scale, boolean decorations) {
      drawItem(stack, x, y, scale, decorations);
   }

   public static void drawRoundedRect(
      float x, float y, float width, float height, float topLeft, float topRight, float bottomRight, float bottomLeft, Vector4i colors
   ) {
      drawRoundedRect(x, y, width, height, new Vector4f(topLeft, bottomLeft, bottomRight, topRight), colors);
   }

   public static void pushScale(float pivotX, float pivotY, float scale) {
      transformStack.push(new GuiRenderContext.TransformState(new Matrix4f(matrix), pivotTransform == null ? null : new Matrix4f(pivotTransform)));
      pivotTransform = createPivotScale(pivotX, pivotY, scale);
      matrix = new Matrix4f(pivotTransform);
   }

   public static void pushScissor(float x, float y, float width, float height) {
      scissorEnabledStack.push(scissorEnabled);
      scissorStack.push(new Vector4f(scissor));
      if (scissorEnabled) {
         float var4 = Math.max(scissor.x, x);
         float var5 = Math.max(scissor.y, y);
         float var6 = Math.min(scissor.x + scissor.z, x + width);
         float var7 = Math.min(scissor.y + scissor.w, y + height);
         setScissor(var4, var5, Math.max(0.0F, var6 - var4), Math.max(0.0F, var7 - var5));
      } else {
         setScissor(x, y, width, height);
      }
   }

   public static void drawBlur(float x, float y, float width, float height, float amount, float radius, int argb) {
      drawBlur(x, y, width, height, amount, new Vector4f(radius), new Vector4i(argb));
   }

   public static void drawStar(float centerX, float centerY, float size, int argb) {
      float var4 = size * 2.2F;
      SdfFont var5 = SdfFonts.icons();
      float var6 = var5.getRenderer().getWidth(уУ, var4, 0.0F);
      drawStyledText(var5, уб, centerX - var6 * 0.5F, getTextCenteredY(var5, уд, centerY, var4), var4, argb, 0.0F, 0.5F, 1.0F);
   }

   public static void drawTextFaded(SdfFont font, String text, float x, float y, float size, int argb, float maxWidth, float fadeWidth) {
      if (maxWidth > 0.0F && Float.isFinite(maxWidth) && size > 0.0F) {
         String var8 = NameProtectText.protectText(text);
         float var9 = font.getRenderer().getWidth(var8, size, 0.0F, 1.0F);
         if (var9 <= maxWidth) {
            getTextRenderer().ш(font, var8, x, y, (int)size, argb);
         } else {
            float var10 = Math.clamp(fadeWidth, 0.0F, maxWidth * 0.5F);
            getTextRenderer().衣(font, var8, x, y, size, argb, 0.0F, 0.5F, 1.0F, maxWidth, 0.0F, var10, Math.max(var9, maxWidth + var10));
         }
      }
   }

   public static void popVerticalFade() {
      if (verticalFadeStack.isEmpty()) {
         verticalFade.zero();
      } else {
         verticalFade.set((Vector3fc)verticalFadeStack.pop());
      }
   }

   public static void setScissor(float x, float y, float width, float height) {
      scissorEnabled = true;
      scissor.x = x;
      scissor.y = y;
      scissor.z = width;
      scissor.w = height;
   }

   public static void drawGlyph(
      SdfFont font, int codePoint, float x, float y, float size, int argb, int accentColor, float traceProgress, float fillProgress, float sweepProgress
   ) {
      getTextRenderer().衣(font, codePoint, x, y, size, argb, accentColor, traceProgress, fillProgress, sweepProgress);
   }

   public static float getCenteredY(SdfFont font, float centerY, float size) {
      return centerY - font.getRenderer().getVerticalCenter(size);
   }

   public static void drawTexture(float x, float y, float width, float height, Vector4f radii, Vector4f uvRect, Vector4i colors, ResourceLocation id) {
      getTextureRenderer().draw(x, y, width, height, radii, uvRect, colors, id);
   }

   public static void drawMarqueeText(SdfFont font, String text, float x, float y, int size, int argb, boolean hovered, float maxWidth) {
      drawMarqueeText(font, text, x, y, (float)size, argb, 0.0F, 0.5F, 1.0F, hovered, maxWidth);
   }

   public static void setScalePivot(float pivotX, float pivotY) {
      if (pivotTransform != null) {
         pivotTransform = createPivotScale(pivotX, pivotY, pivotTransform.m00());
         matrix = new Matrix4f(pivotTransform);
      }
   }

   public static void drawTexture(float x, float y, float width, float height, Vector4f radii, Vector4f uvRect, int argb, ResourceLocation id) {
      drawTexture(x, y, width, height, radii, uvRect, new Vector4i(argb), id);
   }

   public static float getOpacity() {
      return opacity;
   }

   public static void drawShinyText(
      SdfFont font,
      String text,
      float x,
      float y,
      float size,
      int argb,
      int shineColor,
      float shineProgress,
      float shineX,
      float shineY,
      float shineWidth,
      float shineHeight
   ) {
      getTextRenderer().衣(font, text, x, y, size, argb, shineColor, shineProgress, shineX, shineY, shineWidth, shineHeight);
   }

   public static float getTextCenteredY(SdfFont font, String text, float centerY, float size) {
      return centerY - font.getRenderer().getTextVerticalCenter(text, size);
   }

   public static void drawShadow(float x, float y, float width, float height, Vector4f radii, int argb) {
   }

   public static void drawTexture(float x, float y, float width, float height, float radius, int argb, ResourceLocation id, FilterMode filter) {
      drawTexture(x, y, width, height, new Vector4f(radius), new Vector4f(1.0F), new Vector4i(argb), id, filter);
   }

   public static void drawTexture(
      float x, float y, float width, float height, Vector4f radii, Vector4f uvRect, Vector4i colors, ResourceLocation id, FilterMode filter
   ) {
      getTextureRenderer().draw(x, y, width, height, radii, uvRect, colors, id, filter);
   }

   public static void drawGlare(float x, float y, float width, float height, float phase, float alpha, float bandWidth) {
      drawGlare(x, y, width, height, phase, alpha, bandWidth, 12.0F);
   }

   public static void drawOutline(float x, float y, float width, float height, float thickness, float radius, Vector4i colors) {
      drawOutline(x, y, width, height, thickness, new Vector4f(radius), colors);
   }

   public static void drawRoundedRect(float x, float y, float width, float height, Vector4f radii, Vector4i colors) {
      ThemeWaveRenderer.INSTANCE.addRegion(x, y, width, height);
      getRectRenderer().draw(x, y, width, height, radii, colors);
   }

   public static void drawTexture(float x, float y, float width, float height, Vector4f radii, int argb, ResourceLocation id) {
      drawTexture(x, y, width, height, radii, new Vector4f(1.0F), new Vector4i(argb), id);
   }

   public static void drawGlare(float x, float y, float width, float height, float phase, float alpha, float bandWidth, float radius) {
      getGlareRenderer().draw(x, y, width, height, phase, alpha, bandWidth, radius);
   }

   public static void drawTexture(float x, float y, float width, float height, float radius, Vector4i colors, ResourceLocation id) {
      drawTexture(x, y, width, height, new Vector4f(radius), new Vector4f(1.0F), colors, id);
   }

   public static void pushVerticalFade(float top, float bottom, float fadeHeight) {
      verticalFadeStack.push(new Vector3f(verticalFade));
      Vector2f var3 = ScreenProjection.transformPixelPosition(0.0F, top);
      Vector2f var4 = ScreenProjection.transformPixelPosition(0.0F, bottom);
      float var5 = (float)MinecraftAccess.MC.getWindow().getScreenHeight();
      float var6 = (float)MinecraftAccess.MC.gameRenderer.mainRenderTarget().height / var5;
      float var7 = Math.abs(ScreenProjection.transformPixelPosition(0.0F, top + fadeHeight).y - var3.y) * var6;
      verticalFade.set((var5 - var4.y) * var6, (var5 - var3.y) * var6, var7);
   }

   public static void drawRoundedRect(float x, float y, float width, float height, float topLeft, float topRight, float bottomRight, float bottomLeft, int argb) {
      drawRoundedRect(x, y, width, height, new Vector4f(topLeft, bottomLeft, bottomRight, topRight), new Vector4i(argb));
   }

   private static final class BlurRendererHolder {
      private static final GuiBlurRenderer INSTANCE = new GuiBlurRenderer();
   }

   private static final class GlareRendererHolder {
      private static final ModuleGlareRenderer INSTANCE = new ModuleGlareRenderer();
   }

   private static final class ItemRendererHolder {
      private static final StandaloneItemRenderer INSTANCE = new StandaloneItemRenderer();
   }

   private static record MarqueeKey(SdfFont font, String text, float x, float y, float size, float maxWidth, float thickness, float glyphWidthScale) {
   }

   private static class MarqueeState {
      long lastUpdateNanos;
      float offset;
      float pauseSeconds;
      boolean scrollingBack;
   }

   private static final class OutlineRendererHolder {
      private static final GuiOutlineRenderer INSTANCE = new GuiOutlineRenderer();
   }

   private static final class RectRendererHolder {
      private static final GuiRectRenderer INSTANCE = new GuiRectRenderer();
   }

   private static final class TextRendererHolder {
      private static final FontTextRenderer INSTANCE = new FontTextRenderer();
   }

   private static final class TextureRendererHolder {
      private static final GuiTextureRenderer INSTANCE = new GuiTextureRenderer();
   }

   private static final class TimeDialRendererHolder {
      private static final TimeDialRenderer INSTANCE = new TimeDialRenderer();
   }

   private static record TransformState(Matrix4f matrix, Matrix4f transform) {
   }
}
