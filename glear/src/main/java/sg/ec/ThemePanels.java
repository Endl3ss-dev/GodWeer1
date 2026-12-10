package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import org.joml.Matrix4f;
import org.joml.Vector4i;

public final class ThemePanels {
   private static final String нO = new String("Стекло");
   private static final float нТ = 8.0F;
   private static final float нЧ = 8.0F;
   private static final float нв = 0.5F;
   private static final float нж = 18.0F;
   private static final float нщ = 22.0F;
   private static final double н7 = 255.0;
   private static final float нl = 8.0F;
   private static final float но = 8.0F;
   private static final float нЪ = 0.5F;
   private static final float нй = 14.0F;
   private static final float нЯ = 1.6F;
   private static final float нЦ = 22.0F;
   private static final double н4 = 255.0;
   private static final String ня = new String("Блюр");
   private static final float н5 = 22.0F;
   private static final float нэ = 22.0F;
   private static final double н2 = 235.0;
   private static final float н6 = 22.0F;
   private static final float н8 = 22.0F;
   private static final float ню = 8.0F;
   private static final float нм = 8.0F;
   private static final float нь = 16.0F;
   private static final float ни = 1.2F;
   private static final float не = 0.55F;
   private static final float нМ = 22.0F;
   private static final double нч = 255.0;
   private static final float нп = 8.0F;
   private static final float нЫ = 8.0F;
   private static final float н诶 = 8.0F;
   private static final float нБ = 8.0F;
   private static final float н西 = 4.0F;
   private static final float нК = 4.0F;
   private static final float н弟 = 0.01F;
   private static final float нО = 255.0F;
   private static final float нВ = 165.0F;
   private static final float нЬ = 130.0F;
   private static final String нУ = new String("This is a utility class and cannot be instantiated");
   private static final List<ThemePanels.DeferredShine> deferredShine = new ArrayList<>();

   public static Vector4i getPanelGradient(ThemeColorRole role) {
      return getPanelGradient(role, 185, 165);
   }

   public static void drawSolidPanel(float x, float y, float width, float height, float radius, boolean batched) {
      int var6 = ThemeEditor.Я(ThemeColorRole.WINDOW_BACKGROUND);
      if (batched) {
         GuiDrawing.drawRoundedRect(x, y, width, height, radius, var6);
         deferShine(x, y, width, height, radius);
      } else {
         GuiRenderContext.drawRoundedRect(x, y, width, height, radius, var6);
         drawShine(x, y, width, height, radius);
      }
   }

   public static void drawGlassCard(float x, float y, float width, float height, float radius) {
      if (!(width < 8.0F) && !(height < 8.0F)) {
         GuiRenderContext.drawShadow(x, y, width, height, Math.max(16.0F, radius * 1.2F), ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.SHADOW), 0.55F));
         GuiRenderContext.drawBlur(x, y, width, height, 22.0F, radius, ColorUtils.packArgb(255, 255, 255, 255.0));
         GuiRenderContext.drawRoundedRect(x, y, width, height, radius, getPanelGradient(ThemeColorRole.BACKGROUND));
         GuiRenderContext.drawOutline(x, y, width, height, 1.0F, radius, ThemeEditor.Я(ThemeColorRole.OUTLINE));
      }
   }

   public static void drawGlassWindow(float x, float y, float width, float height, float radius) {
      if (!(width < 8.0F) && !(height < 8.0F)) {
         int var5 = ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.WINDOW_SHADOW), 0.5F);
         GuiRenderContext.drawShadow(x, y, width, height, Math.max(14.0F, radius * 1.6F), var5);
         GuiRenderContext.drawBlur(x, y, width, height, 22.0F, radius, ColorUtils.packArgb(255, 255, 255, 255.0));
         GuiRenderContext.drawRoundedRect(x, y, width, height, radius, getPanelGradient(ThemeColorRole.WINDOW_BACKGROUND));
         drawShine(x, y, width, height, radius);
      }
   }

   public static void flushDeferredShine() {
      if (!deferredShine.isEmpty()) {
         Matrix4f var0 = new Matrix4f(GuiRenderContext.getMatrix());
         float var1 = GuiRenderContext.getOpacity();

         try {
            if (!deferredShine.isEmpty()) {
               for (ThemePanels.DeferredShine var3 : deferredShine) {
                  GuiRenderContext.setMatrix(var3.matrix);
                  GuiRenderContext.setOpacity(var3.alpha);
                  drawShine(var3.x, var3.y, var3.w, var3.h, var3.round);
               }

               deferredShine.clear();
            }
         } finally {
            GuiRenderContext.setMatrix(var0);
            GuiRenderContext.setOpacity(var1);
         }
      }
   }

   public static void drawPanel(float x, float y, float width, float height, float radius, boolean batched) {
      if (!(width <= 0.0F) && !(height <= 0.0F) && !(GuiRenderContext.getOpacity() <= 0.0F)) {
         if (isGlassStyle()) {
            if (batched) {
               drawBatchedGlassWindow(x, y, width, height, radius);
            } else {
               drawHudGlassWindow(x, y, width, height, radius);
            }
         } else {
            HudModule var6 = DimasikClient.getInstance().getManagers().getModules().getHud();
            if (var6.getStyleSetting().is(ня)) {
               Vector4i var8 = getPanelGradient(ThemeColorRole.WINDOW_BACKGROUND);
               if (batched) {
                  GuiDrawing.drawBlur(x, y, width, height, 8.0F, radius, -1);
                  GuiDrawing.drawRoundedRect(x, y, width, height, radius, var8);
               } else {
                  GuiRenderContext.drawBlur(x, y, width, height, 8.0F, radius, -1);
                  GuiRenderContext.drawRoundedRect(x, y, width, height, radius, var8);
               }
            } else {
               int var7 = ColorUtils.packArgb(23, 23, 26, 235.0);
               if (batched) {
                  GuiDrawing.drawBlur(x, y, width, height, 8.0F, radius, -1);
                  GuiDrawing.drawRoundedRect(x, y, width, height, radius, var7);
               } else {
                  GuiRenderContext.drawBlur(x, y, width, height, 8.0F, radius, -1);
                  GuiRenderContext.drawRoundedRect(x, y, width, height, radius, var7);
               }
            }
         }
      }
   }

   public static void drawWindow(float x, float y, float width, float height, float radius) {
      if (!(width < 8.0F) && !(height < 8.0F)) {
         if (isGlassStyle()) {
            GuiRenderContext.drawRoundedRect(x, y, width, height, radius, getPanelGradient(ThemeColorRole.WINDOW_BACKGROUND));
            GuiRenderContext.drawOutline(x, y, width, height, 1.0F, radius, ThemeEditor.Я(ThemeColorRole.OUTLINE));
         } else {
            GuiRenderContext.drawRoundedRect(x, y, width, height, radius, ThemeEditor.Я(ThemeColorRole.WINDOW_BACKGROUND));
         }
      }
   }

   public static void clearDeferredShine() {
      deferredShine.clear();
   }

   public static void drawSelectionHighlight(float x, float y, float width, float height, float radius, float amount) {
      if (!(width < 4.0F) && !(height < 4.0F) && !(amount <= 0.01F)) {
         float var6 = GuiRenderContext.getOpacity() / 255.0F * Math.clamp(amount, 0.0F, 1.0F);
         int var7 = ThemeEditor.Я(ThemeColorRole.SELECTED);
         int var8 = ColorUtils.red(var7);
         int var9 = ColorUtils.green(var7);
         int var10 = ColorUtils.blue(var7);
         int var11 = ColorUtils.packArgb(Math.min(255, var8 + 14), Math.min(255, var9 + 14), Math.min(255, var10 + 14), (double)((int)(165.0F * var6)));
         int var12 = ColorUtils.packArgb(var8, var9, var10, (double)((int)(130.0F * var6)));
         GuiRenderContext.drawRoundedRect(x, y, width, height, radius, new Vector4i(var11, var11, var12, var12));
      }
   }

   private static void deferShine(float x, float y, float width, float height, float radius) {
      queueShine(x, y, width, height, radius);
   }

   public static int getAccentColor(int index) {
      return ThemeEditor.Я(ThemeColorRole.MAIN);
   }

   private ThemePanels() {
      throw new UnsupportedOperationException(нУ);
   }

   public static void drawCard(float x, float y, float width, float height, float radius) {
      if (!(width < 8.0F) && !(height < 8.0F)) {
         GuiRenderContext.drawRoundedRect(x, y, width, height, radius, getPanelGradient(ThemeColorRole.BACKGROUND, 160, 135));
         GuiRenderContext.drawOutline(x, y, width, height, 1.0F, radius, ThemeEditor.Я(ThemeColorRole.OUTLINE));
      }
   }

   public static void drawShine(float x, float y, float width, float height, float radius) {
      try {
         ClickGuiModule var5 = DimasikClient.getInstance().getManagers().getModules().getClickGui();
         if (var5 == null) {
            return;
         }

         var5.drawHighlight(x, y, width, height, radius);
      } catch (Throwable var6) {
      }
   }

   public static boolean isGlassStyle() {
      try {
         HudModule var0 = DimasikClient.getInstance().getManagers().getModules().getHud();
         return var0 != null && var0.getStyleSetting().is(нO);
      } catch (Throwable var11) {
         return false;
      }
   }

   public static void drawBatchedGlassWindow(float x, float y, float width, float height, float radius) {
      if (!(width < 8.0F) && !(height < 8.0F)) {
         GuiDrawing.drawBlur(x, y, width, height, 8.0F, radius, ColorUtils.packArgb(255, 255, 255, 255.0));
         GuiDrawing.drawRoundedRect(x, y, width, height, radius, getPanelGradient(ThemeColorRole.WINDOW_BACKGROUND));
         deferShine(x, y, width, height, radius);
      }
   }

   /** Вариант стекла для HUD-панелей: слабый blur и без тени. */
   private static void drawHudGlassWindow(float x, float y, float width, float height, float radius) {
      if (!(width < 8.0F) && !(height < 8.0F)) {
         GuiRenderContext.drawBlur(x, y, width, height, 8.0F, radius, ColorUtils.packArgb(255, 255, 255, 255.0));
         GuiRenderContext.drawRoundedRect(x, y, width, height, radius, getPanelGradient(ThemeColorRole.WINDOW_BACKGROUND));
         drawShine(x, y, width, height, radius);
      }
   }

   public static void queueShine(float x, float y, float width, float height, float radius) {
      if (!(width <= 0.0F) && !(height <= 0.0F) && !(GuiRenderContext.getOpacity() <= 0.0F)) {
         ClickGuiModule var5 = DimasikClient.getInstance().getManagers().getModules().getClickGui();
         if (var5 != null && var5.isHighlightEnabled()) {
            deferredShine.add(
               new ThemePanels.DeferredShine(x, y, width, height, radius, new Matrix4f(GuiRenderContext.getMatrix()), GuiRenderContext.getOpacity())
            );
         }
      }
   }

   private static Vector4i getPanelGradient(ThemeColorRole role, int topAlpha, int bottomAlpha) {
      int var3 = ThemeEditor.Я(role);
      int var4 = ColorUtils.red(var3);
      int var5 = ColorUtils.green(var3);
      int var6 = ColorUtils.blue(var3);
      int var7 = ColorUtils.packArgb(Math.min(255, var4 + 12), Math.min(255, var5 + 12), Math.min(255, var6 + 12), (double)topAlpha);
      int var8 = ColorUtils.packArgb(var4, var5, var6, (double)bottomAlpha);
      return new Vector4i(var7, var7, var8, var8);
   }

   private static record DeferredShine(float x, float y, float w, float h, float round, Matrix4f matrix, float alpha) {
   }
}
