package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import org.joml.Vector4i;

/**
 * [!] Минимальный HUD (запрос 2026-12-10): один плоский вид панелей без
 * размытия/градиентов/тени. Стили «Стекло»/«Графит»/«Блюр» сведены к одному
 * плоскому виду; blur/тени/блики удалены из конвейера отрисовки панелей.
 */
public final class ThemePanels {
   private static final String нУ = new String("This is a utility class and cannot be instantiated");

   /** [!] Плоский цвет вместо градиента: все четыре угла одинаковые. */
   public static Vector4i getPanelGradient(ThemeColorRole role) {
      int color = ThemeEditor.Я(role);
      return new Vector4i(color, color, color, color);
   }

   public static void drawSolidPanel(float x, float y, float width, float height, float radius, boolean batched) {
      int color = ThemeEditor.Я(ThemeColorRole.WINDOW_BACKGROUND);
      if (batched) {
         GuiDrawing.drawRoundedRect(x, y, width, height, radius, color);
      } else {
         GuiRenderContext.drawRoundedRect(x, y, width, height, radius, color);
      }
   }

   public static void drawGlassCard(float x, float y, float width, float height, float radius) {
      if (!(width < 8.0F) && !(height < 8.0F)) {
         GuiRenderContext.drawRoundedRect(x, y, width, height, radius, ThemeEditor.Я(ThemeColorRole.BACKGROUND));
         GuiRenderContext.drawOutline(x, y, width, height, 1.0F, radius, ThemeEditor.Я(ThemeColorRole.OUTLINE));
      }
   }

   public static void drawGlassWindow(float x, float y, float width, float height, float radius) {
      if (!(width < 8.0F) && !(height < 8.0F)) {
         GuiRenderContext.drawRoundedRect(x, y, width, height, radius, ThemeEditor.Я(ThemeColorRole.WINDOW_BACKGROUND));
      }
   }

   /** [−] Блики удалены: метод оставлен совместимым, тело — пустое. */
   public static void flushDeferredShine() {
   }

   public static void drawPanel(float x, float y, float width, float height, float radius, boolean batched) {
      if (!(width <= 0.0F) && !(height <= 0.0F) && !(GuiRenderContext.getOpacity() <= 0.0F)) {
         drawSolidPanel(x, y, width, height, radius, batched);
      }
   }

   public static void drawWindow(float x, float y, float width, float height, float radius) {
      if (!(width < 8.0F) && !(height < 8.0F)) {
         GuiRenderContext.drawRoundedRect(x, y, width, height, radius, ThemeEditor.Я(ThemeColorRole.WINDOW_BACKGROUND));
         GuiRenderContext.drawOutline(x, y, width, height, 1.0F, radius, ThemeEditor.Я(ThemeColorRole.OUTLINE));
      }
   }

   public static void clearDeferredShine() {
   }

   /** [!] Плоская подсветка выделения без градиента. */
   public static void drawSelectionHighlight(float x, float y, float width, float height, float radius, float amount) {
      if (!(width < 4.0F) && !(height < 4.0F) && !(amount <= 0.01F)) {
         float alpha = GuiRenderContext.getOpacity() / 255.0F * Math.clamp(amount, 0.0F, 1.0F);
         int base = ThemeEditor.Я(ThemeColorRole.SELECTED);
         int color = ColorUtils.packArgb(ColorUtils.red(base), ColorUtils.green(base), ColorUtils.blue(base), (double)((int)(150.0F * alpha)));
         GuiRenderContext.drawRoundedRect(x, y, width, height, radius, color);
      }
   }

   public static int getAccentColor(int index) {
      return ThemeEditor.Я(ThemeColorRole.MAIN);
   }

   private ThemePanels() {
      throw new UnsupportedOperationException(нУ);
   }

   public static void drawCard(float x, float y, float width, float height, float radius) {
      if (!(width < 8.0F) && !(height < 8.0F)) {
         GuiRenderContext.drawRoundedRect(x, y, width, height, radius, ThemeEditor.Я(ThemeColorRole.BACKGROUND));
         GuiRenderContext.drawOutline(x, y, width, height, 1.0F, radius, ThemeEditor.Я(ThemeColorRole.OUTLINE));
      }
   }

   /** [−] Блики удалены: метод оставлен совместимым, тело — пустое. */
   public static void drawShine(float x, float y, float width, float height, float radius) {
   }

   /** [!] Стили сведены к одному плоскому виду — всегда false. */
   public static boolean isGlassStyle() {
      return false;
   }

   public static void drawBatchedGlassWindow(float x, float y, float width, float height, float radius) {
      if (!(width < 8.0F) && !(height < 8.0F)) {
         GuiDrawing.drawRoundedRect(x, y, width, height, radius, ThemeEditor.Я(ThemeColorRole.WINDOW_BACKGROUND));
      }
   }

   /** [!] HUD-панели: плоский вид, без blur/бликов. */
   private static void drawHudGlassWindow(float x, float y, float width, float height, float radius) {
      if (!(width < 8.0F) && !(height < 8.0F)) {
         GuiRenderContext.drawRoundedRect(x, y, width, height, radius, ThemeEditor.Я(ThemeColorRole.WINDOW_BACKGROUND));
      }
   }

   /** [−] Блики удалены: метод оставлен совместимым, тело — пустое. */
   public static void queueShine(float x, float y, float width, float height, float radius) {
   }
}
