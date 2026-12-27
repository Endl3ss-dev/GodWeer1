package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;

/**
 * Тонкая заглушка вместо модуля {@code NameProtect} (редактор значений скорборда).
 *
 * <p>Модуль удалён, поэтому редактирования и подсветки больше нет: методы возвращают исходные
 * значения, а редактирование никогда не считается активным. Класс оставлен ради миксинов шрифта,
 * скорборда и клавиатуры, которые обращаются к нему напрямую.
 */
public final class ScoreboardValueEditor {
   public static boolean isEnabled() {
      return false;
   }

   public static boolean isCapturing() {
      return false;
   }

   public static Component protectComponent(Component component) {
      return component;
   }

   public static String protectText(String text) {
      return text;
   }

   public static void beginCapture() {
   }

   public static void endCapture() {
   }

   public static void finishEditing() {
   }

   public static boolean charTyped(String text) {
      return false;
   }

   public static boolean keyPressed(int keyCode) {
      return false;
   }

   public static boolean mouseClicked(float mouseX, float mouseY, int button) {
      return false;
   }

   public static void renderHighlights(GuiGraphicsExtractor graphics, Font font, Component component, int x, int y) {
   }

   public static void loadValues(JsonObject json) {
   }

   public static JsonObject saveValues() {
      return new JsonObject();
   }

   private ScoreboardValueEditor() {
   }
}
