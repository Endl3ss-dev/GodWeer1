package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;

public final class ScoreboardValueEditor {
   private static final long хЮш = 400L;
   private static final String хЮц = new String("0");
   private static final float хъЕ = 11.0F;
   private static final int хъЗ = -670398;
   private static final int хъН = 1728053247;
   private static final long хъЩ = 2L;
   private static final String хъа = new String("\\d+(?:[.,]\\d+)*");
   private static final float хъс = 0.75F;
   private static final Pattern numberPattern = Pattern.compile(хъа);
   private static final int хК = 32;
   private static final int х弟 = 0;
   private static final Map<String, String> values = new ConcurrentHashMap<>();
   private static final ThreadLocal<Boolean> capturing = ThreadLocal.withInitial(() -> false);
   private static final Map<String, Optional<ScoreboardValueEditor.ParsedLine>> lineCache = new LinkedHashMap<>(64, 0.75F, true);
   private static final ComponentTransformCache<ScoreboardValueEditor.TransformResult> componentCache = new ComponentTransformCache<>(128);
   private static boolean captureWasEnabled;
   private static final List<ScoreboardValueEditor.HitRegion> pendingRegions = new ArrayList<>();
   private static volatile List<ScoreboardValueEditor.HitRegion> hitRegions = List.of();
   private static String editingKey;
   private static String originalValue = "";
   private static String editBuffer = "";
   private static boolean selectAll;

   public static boolean mouseClicked(float mouseX, float mouseY, int button) {
      if (isEnabled() && button == 0) {
         for (int index = hitRegions.size() - 1; index >= 0; index--) {
            ScoreboardValueEditor.HitRegion region = hitRegions.get(index);
            if (!((double)mouseX < region.x)
               && !((double)mouseY < region.y)
               && !((double)mouseX > region.x + region.width)
               && !((double)mouseY > region.y + region.height)) {
               commitEdit();
               beginEdit(region.key(), getDisplayValue(region.key(), region.original()));
               return true;
            }
         }

         if (editingKey != null) {
            commitEdit();
         }

         return false;
      } else {
         return false;
      }
   }

   public static void renderHighlights(GuiGraphicsExtractor graphics, Font font, Component component, int x, int y) {
      if (isCapturing() && component != null && font != null) {
         Minecraft client = Minecraft.getInstance();
         if (client.gui.screen() instanceof ChatScreen) {
            ScoreboardValueEditor.ParsedLine line = getParsedLine(component.getString());
            if (line != null) {
               double guiScale = (double)client.getWindow().getGuiScale();
               long blinkPhase = System.currentTimeMillis() / 400L;

               for (ScoreboardValueEditor.ValueSpan span : line.spans) {
                  String prefix = line.output.substring(0, span.start);
                  String value = line.output.substring(span.start, span.end);
                  int prefixWidth = Math.round(ScoreboardPanelRenderer.measureText(Component.literal(prefix)));
                  int valueWidth = Math.max(4, Math.round(ScoreboardPanelRenderer.measureText(Component.literal(value.isEmpty() ? хЮц : value))));
                  int valueX = x + prefixWidth;
                  float hudScale = ScoreboardHud.lт();
                  pendingRegions.add(
                     new ScoreboardValueEditor.HitRegion(
                        span.key,
                        span.original,
                        (double)ScoreboardHud.必ъ((float)(valueX - 1)) * guiScale,
                        (double)ScoreboardHud.必I((float)(y - 1)) * guiScale,
                        (double)((float)(valueWidth + 2) * hudScale) * guiScale,
                        (double)(11.0F * hudScale) * guiScale
                     )
                  );
                  boolean focused = span.key.equals(editingKey);
                  int underlineColor = focused ? -670398 : 1728053247;
                  graphics.fill(valueX, y + 9 - 1, valueX + valueWidth, y + 9, underlineColor);
                  if (focused && blinkPhase % 2L == 0L) {
                     int caretX = valueX + Math.round(ScoreboardPanelRenderer.measureText(Component.literal(editBuffer)));
                     graphics.fill(caretX, y, caretX + 1, y + 9 - 1, -1);
                  }
               }
            }
         }
      }
   }

   private static Component applyStyledLine(Component component, ScoreboardValueEditor.ParsedLine line) {
      String text = component.getString();
      ArrayList styles = new ArrayList(text.length());
      component.visit((var1x, var2x) -> {
         for (int var3x = 0; var3x < var2x.length(); var3x++) {
            styles.add(var1x);
         }

         return Optional.empty();
      }, Style.EMPTY);
      if (styles.size() != text.length()) {
         return Component.literal(line.output).setStyle(component.getStyle());
      } else {
         MutableComponent output = Component.empty();
         int cursor = 0;
         int spanIndex = 0;

         while (cursor < text.length()) {
            if (spanIndex < line.spans.size() && cursor == line.spans.get(spanIndex).origStart) {
               ScoreboardValueEditor.ValueSpan span = line.spans.get(spanIndex++);
               Style replacementStyle = (Style)styles.get(Math.min(span.origStart, styles.size() - 1));
               output.append(Component.literal(line.output.substring(span.start, span.end)).setStyle(replacementStyle));
               cursor = span.origEnd;
            } else {
               int runLimit = spanIndex < line.spans.size() ? line.spans.get(spanIndex).origStart : text.length();
               int runStart = cursor;
               Style runStyle = (Style)styles.get(cursor);
               cursor++;

               while (cursor < runLimit && Objects.equals(styles.get(cursor), runStyle)) {
                  cursor++;
               }

               output.append(Component.literal(text.substring(runStart, cursor)).setStyle(runStyle));
            }
         }

         return output;
      }
   }

   public static boolean charTyped(String text) {
      if (!isEnabled() || editingKey == null || text == null || text.isEmpty()) {
         return false;
      } else if (Character.isISOControl(text.charAt(0))) {
         return false;
      } else {
         if (selectAll) {
            editBuffer = "";
            selectAll = false;
         }

         if (editBuffer.codePointCount(0, editBuffer.length()) >= 32) {
            return true;
         } else {
            editBuffer = editBuffer + text;
            clearCaches();
            return true;
         }
      }
   }

   private static String getDisplayValue(String key, String original) {
      return key.equals(editingKey) ? editBuffer : values.getOrDefault(key, original);
   }

   private static Component transformComponent(Component component) {
      if (isCapturing() && component != null) {
         ScoreboardValueEditor.TransformResult result = componentCache.getOrCompute(component, var0x -> {
            String var1x = var0x.getString();
            ScoreboardValueEditor.ParsedLine var2 = getParsedLine(var1x);
            return new ScoreboardValueEditor.TransformResult(var2 != null && !var2.output.equals(var1x) ? applyStyledLine(var0x, var2) : null);
         });
         return result.value == null ? component : result.value;
      } else {
         return component;
      }
   }

   private static ScoreboardValueEditor.ValueKind findValueKind(String text) {
      String normalized = text.toLowerCase(Locale.ROOT);

      for (ScoreboardValueEditor.ValueKind kind : ScoreboardValueEditor.ValueKind.values()) {
         if (normalized.contains(kind.token)) {
            return kind;
         }
      }

      return null;
   }

   private static ScoreboardValueEditor.ParsedLine parseLine(String text, ScoreboardValueEditor.ValueKind kind) {
      Matcher matcher = numberPattern.matcher(text);
      if (!matcher.find()) {
         return null;
      } else {
         String original = matcher.group();
         String replacement = getDisplayValue(kind.name(), original);
         String output = text.substring(0, matcher.start()) + replacement + text.substring(matcher.end());
         return new ScoreboardValueEditor.ParsedLine(
            output,
            List.of(
               new ScoreboardValueEditor.ValueSpan(
                  kind.name(), original, matcher.start(), matcher.end(), matcher.start(), matcher.start() + replacement.length()
               )
            )
         );
      }
   }

   private static void cancelEdit() {
      editingKey = null;
      editBuffer = "";
      selectAll = false;
      clearCaches();
   }

   private static String getOriginalValue(String key, String fallback) {
      for (ScoreboardValueEditor.HitRegion region : hitRegions) {
         if (region.key().equals(key)) {
            return region.original();
         }
      }

      return fallback;
   }

   private static void beginEdit(String key, String value) {
      editingKey = key;
      originalValue = getOriginalValue(key, value);
      editBuffer = value == null ? "" : value;
      selectAll = true;
      clearCaches();
   }

   public static boolean keyPressed(int keyCode) {
      if (isEnabled() && editingKey != null) {
         switch (keyCode) {
            case 256:
               cancelEdit();
               return true;
            case 257:
            case 335:
               commitEdit();
               return true;
            case 259:
            case 261:
               if (selectAll) {
                  editBuffer = "";
                  selectAll = false;
               } else if (!editBuffer.isEmpty()) {
                  editBuffer = editBuffer.substring(0, editBuffer.offsetByCodePoints(editBuffer.length(), -1));
               }

               clearCaches();
               return true;
            default:
               return false;
         }
      } else {
         return false;
      }
   }

   public static boolean isEnabled() {
      if (!NameProtectText.isEnabled()) {
         return false;
      } else {
         NameProtectModule module = DimasikClient.getInstance().getManagers().getModules().getNameProtect();
         return module != null && module.isFullCustomEnabled();
      }
   }

   public static void loadValues(JsonObject json) {
      cancelEdit();
      values.clear();
      if (json != null) {
         for (ScoreboardValueEditor.ValueKind kind : ScoreboardValueEditor.ValueKind.values()) {
            JsonElement value = json.get(kind.name());
            if (value != null && value.isJsonPrimitive() && value.getAsJsonPrimitive().isString()) {
               String text = value.getAsString();
               if (!text.isEmpty() && text.codePointCount(0, text.length()) <= 32 && text.codePoints().noneMatch(Character::isISOControl)) {
                  values.put(kind.name(), text);
               }
            }
         }
      }

      clearCaches();
   }

   public static Component protectComponent(Component component) {
      return transformComponent(component);
   }

   private static void commitEdit() {
      if (editingKey != null) {
         String value = editBuffer == null ? "" : editBuffer;
         if (!value.isEmpty() && !value.equals(originalValue)) {
            values.put(editingKey, value);
         } else {
            values.remove(editingKey);
         }

         editingKey = null;
         editBuffer = "";
         selectAll = false;
         clearCaches();
      }
   }

   private ScoreboardValueEditor() {
   }

   private static ScoreboardValueEditor.ParsedLine getParsedLine(String text) {
      if (text != null && !text.isEmpty()) {
         Optional cached = lineCache.get(text);
         if (cached != null) {
            return (ScoreboardValueEditor.ParsedLine)cached.orElse(null);
         } else {
            ScoreboardValueEditor.ValueKind kind = findValueKind(text);
            ScoreboardValueEditor.ParsedLine line = kind == null ? null : parseLine(text, kind);
            if (lineCache.size() >= 128) {
               lineCache.remove(lineCache.keySet().iterator().next());
            }

            lineCache.put(text, Optional.ofNullable(line));
            return line;
         }
      } else {
         return null;
      }
   }

   public static void endCapture() {
      hitRegions = List.copyOf(pendingRegions);
      pendingRegions.clear();
      capturing.set(false);
   }

   public static String protectText(String text) {
      if (isCapturing() && text != null && !text.isEmpty()) {
         ScoreboardValueEditor.ParsedLine line = getParsedLine(text);
         return line == null ? text : line.output;
      } else {
         return text;
      }
   }

   public static void finishEditing() {
      commitEdit();
   }

   public static boolean isCapturing() {
      return Boolean.TRUE.equals(capturing.get());
   }

   private static void clearCaches() {
      lineCache.clear();
      componentCache.clear();
   }

   public static void beginCapture() {
      pendingRegions.clear();
      boolean enabled = isEnabled();
      capturing.set(enabled);
      if (captureWasEnabled != enabled) {
         clearCaches();
         captureWasEnabled = enabled;
      }

      if (!enabled) {
         editingKey = null;
         selectAll = false;
      }
   }

   public static JsonObject saveValues() {
      commitEdit();
      JsonObject json = new JsonObject();
      values.forEach(json::addProperty);
      return json;
   }

   private static record HitRegion(String key, String original, double x, double y, double width, double height) {
   }

   private static record ParsedLine(String output, List<ScoreboardValueEditor.ValueSpan> spans) {
   }

   private static record TransformResult(Component value) {
   }

   private static enum ValueKind {
      RILLIKI("риллик"),
      ROMASHKI("ромашк"),
      BALANCE("баланс"),
      ELO("elo");

      private final String token;

      private ValueKind(String token) {
         this.token = token;
      }
   }

   private static record ValueSpan(String key, String original, int origStart, int origEnd, int start, int end) {
   }
}
