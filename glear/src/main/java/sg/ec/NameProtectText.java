package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.player.Player;

/**
 * Тонкая заглушка вместо модуля {@code NameProtect}.
 *
 * <p>Модуль удалён из клиента, поэтому скрывать ники больше нечем: все методы возвращают исходные
 * значения, а флаги контекста отрисовки остаются выключенными. Класс сохранён, потому что точки
 * отрисовки текста (миксины шрифта, таб-листа, скорборда, ESP) обращаются к нему напрямую — так
 * удаление модуля не тянет за собой переписывание десятка миксинов, а поведение остаётся честным:
 * текст выводится как есть.
 */
public final class NameProtectText {
   public static boolean isEnabled() {
      return false;
   }

   public static Component protectComponent(Component component) {
      return component;
   }

   public static Component protectScoreboardComponent(Component component) {
      return component;
   }

   public static Component protectDisplayComponent(Component component) {
      return component;
   }

   public static Component protectPlayerComponent(Component component, String name) {
      return component;
   }

   public static Component protectServerLinks(Component component) {
      return component;
   }

   public static Component protectSelfName(Component component) {
      return component;
   }

   public static Component К(Component component) {
      return component;
   }

   public static String protectText(String text) {
      return text;
   }

   public static String protectDisplayText(String text) {
      return text;
   }

   public static String protectLegacyText(String text) {
      return text;
   }

   public static String protectExactName(String name) {
      return name;
   }

   public static String getProtectedPlayerName(Player player) {
      return player == null ? "" : player.getGameProfile().name();
   }

   public static FormattedCharSequence protectOrderedRanks(FormattedCharSequence sequence) {
      return sequence;
   }

   public static int getProtectionSignature() {
      return 0;
   }

   public static boolean isManualTransform() {
      return false;
   }

   public static boolean isProtectedDraw() {
      return false;
   }

   public static boolean isRawText() {
      return false;
   }

   public static boolean isScoreboard() {
      return false;
   }

   public static boolean isTabList() {
      return false;
   }

   public static void beginManualTransform() {
   }

   public static void endManualTransform() {
   }

   public static void beginProtectedDraw() {
   }

   public static void endProtectedDraw() {
   }

   public static void beginScoreboard() {
   }

   public static void endScoreboard() {
   }

   public static void beginTabList() {
   }

   public static void endTabList() {
   }

   public static void beginRawText() {
   }

   public static void endRawText() {
   }

   public static void invalidateReplacementTable() {
   }

   private NameProtectText() {
   }
}
