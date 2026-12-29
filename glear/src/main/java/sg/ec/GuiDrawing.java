package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.pipeline.RenderTarget;
import sg.ec.compat.GpuTextureView;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector4f;
import org.joml.Vector4i;

public final class GuiDrawing implements MinecraftAccess, GuiRenderSupport {
   private static final float З8Л = 0.12F;
   private static final float З8O = 0.5F;
   private static final float З8Ч = 22.0F;
   private static final float З8в = 18.0F;
   private static final float З8ж = 0.5F;
   private static final float З8щ = 22.0F;
   private static final float З87 = 11.0F;
   private static final float З8l = 11.0F;
   private static final float З8о = 255.0F;
   private static final float З8Ъ = 255.0F;
   private static final double З8й = 255.0;
   private static final float З8Я = 1.5F;
   private static final float З8Ц = 3.0F;
   private static final float З84 = 1.5F;
   private static final float З8я = 3.0F;
   private static final float З85 = 16.0F;
   private static final float З8э = 16.0F;
   private static final float З82 = 13.0F;
   private static final float З86 = 13.0F;
   private static final int З88 = -16777216;
   private static final float З8ю = 13.0F;
   private static final int З8м = -16777216;
   private static final float З8ь = 16.0F;
   private static final float З8и = 16.0F;
   private static final float З8е = 16.0F;
   private static final int З8М = Integer.MAX_VALUE;
   private static final float З8ч = 9.0F;
   private static final float З8п = 17.0F;
   private static final float З8Ы = 17.0F;
   private static final float З8诶 = 36.0F;
   private static final float З8Б = 3.0F;
   private static final float З8西 = 16.0F;
   private static final float З8К = 15.0F;
   private static final float З8弟 = 36.0F;
   private static final float З8О = 4.0F;
   private static final float З8В = 16.0F;
   private static final float З8Ь = 14.0F;
   private static final float З8У = 255.0F;
   private static final float З8б = 255.0F;
   private static final double З8С = 255.0;
   private static final float З8д = 3.0F;
   private static final float З8И = 3.0F;
   private static final float З89 = 3.0F;
   private static final float З8к = 3.0F;
   private static final float З83 = 255.0F;
   private static final float З8衣 = 255.0F;
   private static final float З8Х = 255.0F;
   private static final float З81 = 255.0F;
   private static final float З8н = 0.12F;
   private static final String З8_ = new String("This is a utility class and cannot be instantiated");
   private static final GuiBatchRenderer renderer = new GuiBatchRenderer();

   /** [!] Минимальный HUD: одна плоская панель без blur/теней/градиентов. */
   public static void drawWindowBackground(float x, float y, float width, float height, float radius) {
      if (!(width <= 0.0F) && !(height <= 0.0F) && !(GuiRenderContext.getOpacity() <= 0.0F)) {
         ThemePanels.drawPanel(x, y, width, height, Math.clamp(radius, 0.0F, Math.min(width, height) * 0.5F), true);
      }
   }

   public static void drawRoundedRect(float x, float y, float width, float height, float radius, int argb) {
      drawRoundedRect(x, y, width, height, new Vector4f(radius), new Vector4i(argb));
   }

   public static void drawProgressRing(float x, float y, float diameter, float strokeWidth, float progress, Vector4i colors) {
      renderer.drawShaderQuad(x, y, diameter, diameter, Math.clamp(progress, 0.0F, 1.0F), 10, new Vector4f(strokeWidth), colors);
   }

   public static void drawFlippedTextureNearest(
      float x, float y, float width, float height, Vector4f radii, Vector4f uvRect, Vector4i colors, GpuTextureView texture
   ) {
      renderer.drawFlippedTextureNearest(x, y, width, height, radii, uvRect, colors, texture);
   }

   public static void drawInventoryItem(ItemStack stack, float x, float y, float scale, boolean decorations, BatchedItemAtlas.Handle cache) {
      if (stack != null && !stack.isEmpty() && !(scale <= 0.0F) && !(GuiRenderContext.getOpacity() <= 0.0F)) {
         drawItem(x, y, 16.0F * scale, 16.0F * scale, stack, false, cache);
         if (decorations) {
            if (stack.isBarVisible()) {
               drawRoundedRect(x + 2.0F * scale, y + 13.0F * scale, 13.0F * scale, 2.0F * scale, 0.0F, -16777216);
               drawRoundedRect(x + 2.0F * scale, y + 13.0F * scale, (float)stack.getBarWidth() * scale, scale, 0.0F, 0xFF000000 | stack.getBarColor());
            }

            if (MC.player != null) {
               float var6 = MC.player.getCooldowns().getCooldownPercent(stack, MC.getDeltaTracker().getGameTimeDeltaPartialTick(true));
               if (var6 > 0.0F) {
                  drawRoundedRect(x, y + 16.0F * scale * (1.0F - var6), 16.0F * scale, 16.0F * scale * var6, 0.0F, Integer.MAX_VALUE);
               }
            }

            if (stack.getCount() != 1) {
               String var9 = Integer.toString(stack.getCount());
               int var7 = Math.max(7, Math.round(9.0F * scale));
               float var8 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var9, var7);
               drawText(SdfFonts.medium(), var9, x + 17.0F * scale - var8, y + 17.0F * scale - (float)var7, var7, -1);
            }
         }
      }
   }

   public static void drawItemTexture(
      float x, float y, float width, float height, Vector4f radii, Vector4i colors, ItemStack stack, BatchedItemAtlas.Handle cache
   ) {
      renderer.drawItemTexture(x, y, width, height, radii, colors, stack, cache);
   }

   public static void drawItemTexture(float x, float y, float width, float height, Vector4f radii, Vector4i colors, ItemStack stack) {
      renderer.drawItemTexture(x, y, width, height, radii, colors, stack);
   }

   public static void drawRect(float x, float y, float width, float height, Vector4i colors) {
      renderer.drawShaderQuad(x, y, width, height, 0.0F, 13, new Vector4f(0.0F), colors);
   }

   public static void drawRawText(SdfFont font, String text, float x, float y, int size, int argb) {
      if (size > 0 && argb >>> 24 != 0 && !(GuiRenderContext.getOpacity() <= 0.0F)) {
         renderer.drawText(font, text, x, y, size, argb);
      }
   }

   public static void drawText(SdfFont font, String text, float x, float y, int size, int argb) {
      if (size > 0 && argb >>> 24 != 0 && !(GuiRenderContext.getOpacity() <= 0.0F)) {
         renderer.drawText(font, NameProtectText.protectText(text), x, y, size, argb);
      }
   }

   public static void drawAtlasItem(float x, float y, float width, float height, Vector4f radii, Vector4i colors, ItemStack stack) {
      renderer.drawAtlasItem(x, y, width, height, radii, colors, stack);
   }

   public static void drawOutline(float x, float y, float width, float height, float thickness, Vector4f radii, Vector4i colors) {
      renderer.drawShaderQuad(x, y, width, height, thickness, 8, radii, colors);
   }

   public static void drawRect(float x, float y, float width, float height, int argb) {
      drawRect(x, y, width, height, new Vector4i(argb));
   }

   public static void drawTexture(float x, float y, float width, float height, Vector4f radii, Vector4i colors, GpuTextureView texture) {
      renderer.drawTexture(x, y, width, height, radii, colors, texture);
   }

   public static void beginBatch(SdfFont... fonts) {
      renderer.beginBatch(fonts);
   }

   public static void drawBlur(float x, float y, float width, float height, float amount, Vector4f radii, int argb) {
      drawBlur(x, y, width, height, amount, radii, new Vector4i(argb));
   }

   /** [−] Тени удалены (минимальный HUD): тело пустое. */
   public static void drawLayeredShadow(float x, float y, float width, float height, Vector4f radii, int argb) {
   }

   public static void drawOutline(float x, float y, float width, float height, float thickness, Vector4f radii, int argb) {
      drawOutline(x, y, width, height, thickness, radii, new Vector4i(argb));
   }

   public static void setLightningBlend(boolean enabled) {
      renderer.setLightningBlend(enabled);
   }

   public static void drawProgressRing(float x, float y, float diameter, float strokeWidth, float progress, int argb) {
      renderer.drawShaderQuad(x, y, diameter, diameter, Math.clamp(progress, 0.0F, 1.0F), 10, new Vector4f(strokeWidth), argb);
   }

   /** [−] Размытие удалено (минимальный HUD): тело пустое. */
   public static void drawBlur(float x, float y, float width, float height, float amount, Vector4f radii, Vector4i colors) {
   }

   /** [−] Тени удалены (минимальный HUD): тело пустое. */
   public static void drawStackedShadows(
      float x, float y, float[] widths, float[] heights, float alignWidth, boolean alignRight, float spread, Vector4i[] colors
   ) {
   }

   public static void drawFlippedTexture(float x, float y, float width, float height, Vector4f radii, Vector4f uvRect, Vector4i colors, GpuTextureView texture) {
      renderer.drawFlippedTexture(x, y, width, height, radii, uvRect, colors, texture);
   }

   public static void endBatch(SdfFont... fonts) {
      renderer.endBatch(fonts);
   }

   public static void reset() {
      renderer.reset();
   }

   // [+] Submit queued draws in sampler order before an immediate backdrop pass.
   static void flushPending() {
      renderer.flushPending();
   }

   public static void flush(SdfFont... fonts) {
      renderer.flush(fonts);
   }

   public static void finish() {
      renderer.finish();
   }

   public static void drawThemedPanel(float x, float y, float width, float height, float radius) {
      ThemePanels.drawPanel(x, y, width, height, radius, true);
   }

   /** [−] Тени удалены (минимальный HUD): тело пустое. */
   public static void drawShadow(float x, float y, float width, float height, float spread, Vector4i colors) {
   }

   public static void drawRoundedRect(float x, float y, float width, float height, Vector4f radii, Vector4i colors) {
      renderer.drawShaderQuad(x, y, width, height, 0.0F, 7, radii, colors);
   }

   public static void drawBlur(float x, float y, float width, float height, float amount, float radius, int argb) {
      drawBlur(x, y, width, height, amount, new Vector4f(radius), new Vector4i(argb));
   }

   public static void drawTexture(float x, float y, float width, float height, Vector4f radii, Vector4i colors, ResourceLocation id) {
      drawTexture(x, y, width, height, radii, new Vector4f(0.0F, 0.0F, 1.0F, 1.0F), colors, id);
   }

   public static void drawBlur(float x, float y, float width, float height, float amount, float radius, Vector4i colors) {
      drawBlur(x, y, width, height, amount, new Vector4f(radius), colors);
   }

   public static void drawItem(float x, float y, float width, float height, ItemStack stack, boolean decorations) {
      drawItem(x, y, width, height, stack, decorations, null);
   }

   public static void drawItem(float x, float y, float width, float height, ItemStack stack, boolean decorations, BatchedItemAtlas.Handle cache) {
      if (stack != null && !stack.isEmpty() && !(width <= 0.0F) && !(height <= 0.0F) && !(GuiRenderContext.getOpacity() <= 0.0F)) {
         if (cache == null) {
            drawAtlasItem(x, y, width, height, new Vector4f(0.0F), new Vector4i(-1), stack);
         } else {
            renderer.drawAtlasItem(x, y, width, height, new Vector4f(0.0F), new Vector4i(-1), stack, cache);
         }

         if (decorations) {
            if (stack.getCount() > 1) {
               drawText(
                  SdfFonts.medium(),
                  stack.getCount() + "",
                  x + width / 2.0F - SdfFonts.medium().getRenderer().getWidth(stack.getCount() + "", 11.0F, 0.0F) / 2.0F,
                  y - 11.0F,
                  11,
                  -1
               );
            }

            if (stack.isDamageableItem() && stack.isDamaged()) {
               float var7 = (float)(stack.getMaxDamage() - stack.getDamageValue()) / (float)stack.getMaxDamage();
               int var8 = Math.round(width * var7);
               int var9 = ColorUtils.packArgb((int)(255.0F * (1.0F - var7)), (int)(255.0F * var7), 0, 255.0);
               drawRoundedRect(x, y + height - 1.5F, width, 3.0F, 0.0F, ColorUtils.opaqueRgb(0, 0, 0));
               drawRoundedRect(x, y + height - 1.5F, (float)var8, 3.0F, 0.0F, var9);
            }
         }
      }
   }

   public static void drawRoundedRect(float x, float y, float width, float height, Vector4f radii, int argb) {
      drawRoundedRect(x, y, width, height, radii, new Vector4i(argb));
   }

   public static void drawTextFaded(SdfFont font, Component component, float x, float y, int size, int argb, float maxWidth, float fadeWidth) {
      if (size > 0 && argb >>> 24 != 0 && !(GuiRenderContext.getOpacity() <= 0.0F)) {
         renderer.drawTextFaded(font, NameProtectText.protectComponent(component), x, y, size, argb, maxWidth, fadeWidth);
      }
   }

   public static void drawText(SdfFont font, Component component, float x, float y, int size, int argb) {
      if (size > 0 && argb >>> 24 != 0 && !(GuiRenderContext.getOpacity() <= 0.0F)) {
         renderer.drawText(font, NameProtectText.protectComponent(component), x, y, size, argb);
      }
   }

   public static void drawTexture(float x, float y, float width, float height, Vector4f radii, Vector4f uvRect, Vector4i colors, ResourceLocation id) {
      renderer.drawAtlasTexture(x, y, width, height, radii, uvRect, colors, id);
   }

   public static void drawThemedWindow(float x, float y, float width, float height, float radius) {
      ThemePanels.drawPanel(x, y, width, height, radius, true);
   }

   public static void drawRoundedRect(float x, float y, float width, float height, float radius, Vector4i colors) {
      drawRoundedRect(x, y, width, height, new Vector4f(radius), colors);
   }

   public static void drawItemWithCountShadow(float x, float y, float width, float height, ItemStack stack, boolean decorations) {
      drawAtlasItem(x, y, width, height, new Vector4f(0.0F), new Vector4i(-1), stack);
      if (decorations) {
         if (stack.getCount() > 1) {
            drawText(
               SdfFonts.medium(),
               stack.getCount() + "",
               x + 36.0F - 3.0F - SdfFonts.medium().getRenderer().getWidth(stack.getCount() + "", 16.0F, 0.0F),
               y + 15.0F,
               16,
               ColorUtils.opaqueRgb(0, 0, 0)
            );
            drawText(
               SdfFonts.medium(),
               stack.getCount() + "",
               x + 36.0F - 4.0F - SdfFonts.medium().getRenderer().getWidth(stack.getCount() + "", 16.0F, 0.0F),
               y + 14.0F,
               16,
               -1
            );
         }

         if (stack.isDamageableItem() && stack.isDamaged()) {
            float var6 = (float)(stack.getMaxDamage() - stack.getDamageValue()) / (float)stack.getMaxDamage();
            int var7 = Math.round(width * var6);
            int var8 = ColorUtils.packArgb((int)(255.0F * (1.0F - var6)), (int)(255.0F * var6), 0, 255.0);
            drawRoundedRect(x, y + height - 3.0F, width, 3.0F, 0.0F, ColorUtils.opaqueRgb(0, 0, 0));
            drawRoundedRect(x, y + height - 3.0F, (float)var7, 3.0F, 0.0F, var8);
         }
      }
   }

   public static void drawOutline(float x, float y, float width, float height, float thickness, float radius, int argb) {
      drawOutline(x, y, width, height, thickness, new Vector4f(radius), argb);
   }

   public static void setRenderTarget(RenderTarget target) {
      renderer.setRenderTarget(target);
   }

   private GuiDrawing() {
      throw new UnsupportedOperationException(З8_);
   }

   public static void drawLayeredShadow(float x, float y, float width, float height, float radius, int argb) {
      drawLayeredShadow(x, y, width, height, new Vector4f(radius), argb);
   }
}
