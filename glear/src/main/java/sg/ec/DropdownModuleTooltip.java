package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import org.joml.Matrix4f;
public final class DropdownModuleTooltip {
   private static final float Е6 = 580.0F;
   private final TimedAnimation visibilityAnimation = new TimedAnimation(0.0F, 8.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation contentAnimation = new TimedAnimation(0.0F, 24.0F, DoubleEasings.SINE_IN_OUT);
   private Module hoveredModule;
   private Module pendingModule;
   private DropdownModuleTooltip.TooltipContent content;
   private long hoverStartNanos;
   private long lastHoverNanos;
   private boolean englishLocale;
   private static final float VISIBILITY_SPEED = 8.0F;
   private static final float CONTENT_SPEED = 24.0F;
   private static final long HOVER_DELAY_NANOS = 20000000L;
   private static final long HOVER_GRACE_NANOS = 150000000L;
   private static final float HIDE_THRESHOLD = 0.001F;
   private static final float REPLACE_THRESHOLD = 0.005F;
   private static final float DRAW_THRESHOLD = 0.001F;
   private static final float SCALE_PIVOT_OFFSET_Y = 42.0F;
   private static final float MIN_CONTENT_SCALE = 0.975F;
   private static final float CONTENT_SCALE_RANGE = 0.025F;
   private static final float TITLE_OFFSET_Y = 68.0F;
   private static final float DESCRIPTION_OFFSET_Y = 42.0F;
   private static final float MAX_TEXT_WIDTH = 580.0F;
   private static final float ELLIPSIS_MAX_WIDTH = 580.0F;

   private static String ellipsize(String text, int fontSize) {
      if (GuiRenderContext.getTextWidth(SdfFonts.suisseIntl(), text, fontSize) <= 580.0F) {
         return text;
      } else {
         String shortened = text;

         while (!shortened.isEmpty() && GuiRenderContext.getTextWidth(SdfFonts.suisseIntl(), shortened + "…", fontSize) > 580.0F) {
            shortened = shortened.substring(0, shortened.offsetByCodePoints(shortened.length(), -1));
         }

         return shortened + "…";
      }
   }

   void render(Module module, float centerX, float panelY) {
      if (this.englishLocale != Localization.isEnglish()) {
         this.reset();
         this.englishLocale = Localization.isEnglish();
      }

      long nowNanos = System.nanoTime();
      if (this.hoveredModule != module) {
         this.hoveredModule = module;
         this.hoverStartNanos = nowNanos;
      }

      if (module != null) {
         this.lastHoverNanos = nowNanos;
         if (nowNanos - this.hoverStartNanos >= 20000000L) {
            this.pendingModule = module;
         }
      }

      if (this.content == null && this.pendingModule != null) {
         this.content = new DropdownModuleTooltip.TooltipContent(this.pendingModule);
      }

      boolean visible = this.content != null && (module != null || nowNanos - this.lastHoverNanos < 150000000L);
      this.visibilityAnimation.update(visible ? 1.0F : 0.0F);
      float visibility = this.visibilityAnimation.getValue();
      if (!visible && visibility < 0.001F) {
         this.content = null;
         this.pendingModule = null;
         this.contentAnimation.reset(0.0F);
      } else if (this.content != null) {
         boolean replacing = this.pendingModule != null && this.pendingModule != this.content.module;
         this.contentAnimation.update(replacing ? 0.0F : 1.0F);
         if (replacing && this.contentAnimation.getValue() < 0.005F) {
            this.content = new DropdownModuleTooltip.TooltipContent(this.pendingModule);
            this.contentAnimation.reset(0.0F);
         }

         if (!(visibility < 0.001F)) {
            float previousOpacity = GuiRenderContext.getOpacity();
            Matrix4f previousMatrix = new Matrix4f(GuiRenderContext.getMatrix());

            try {
               float contentProgress = this.contentAnimation.getValue();
               ScreenProjection.scaleAroundRect(centerX, panelY - 42.0F, 0.0F, 0.0F, 0.975F + 0.025F * contentProgress);
               this.content.title.render(centerX, panelY - 68.0F, ThemeEditor.Я(ThemeColorRole.MAIN), previousOpacity * visibility, contentProgress, replacing);

               for (int lineIndex = 0; lineIndex < this.content.descriptionLines.size(); lineIndex++) {
                  this.content
                     .descriptionLines
                     .get(lineIndex)
                     .render(
                        centerX,
                        panelY - 42.0F + (float)(lineIndex * 17),
                        ThemeEditor.Я(ThemeColorRole.TEXT),
                        previousOpacity * visibility,
                        contentProgress,
                        replacing
                     );
               }
            } finally {
               GuiRenderContext.setMatrix(previousMatrix);
               GuiRenderContext.setOpacity(previousOpacity);
            }
         }
      }
   }

   void reset() {
      this.hoveredModule = null;
      this.pendingModule = null;
      this.content = null;
      this.hoverStartNanos = this.lastHoverNanos = 0L;
      this.visibilityAnimation.reset(0.0F);
      this.contentAnimation.reset(0.0F);
   }

   private static final class AnimatedText {
      private final List<DropdownModuleTooltip.Glyph> glyphs = new ArrayList<>();
      private final int fontSize;
      private final float width;
      private static final float GLYPH_CENTER_FACTOR = 0.5F;
      private static final float TEXT_CENTER_FACTOR = 0.5F;
      private static final float DISTANCE_NORMALIZATION_FACTOR = 0.5F;
      private static final float DISTANCE_DELAY = 0.28F;
      private static final float FADE_RANGE = 0.72F;
      private static final float SMOOTHSTEP_FACTOR = 3.0F;
      private static final float DRAW_THRESHOLD = 0.001F;
      private static final float HORIZONTAL_CENTER_FACTOR = 0.5F;

      private void render(float centerX, float y, int color, float opacity, float progress, boolean replacing) {
         for (DropdownModuleTooltip.Glyph glyph : this.glyphs) {
            float glyphProgress = replacing ? progress : Math.clamp((progress - glyph.distance * 0.28F) / 0.72F, 0.0F, 1.0F);
            glyphProgress = glyphProgress * glyphProgress * (3.0F - 2.0F * glyphProgress);
            if (!(glyphProgress < 0.001F)) {
               GuiRenderContext.setOpacity(opacity * glyphProgress);
               float x = centerX - this.width * 0.5F + glyph.offset;
               GuiRenderContext.drawText(SdfFonts.suisseIntl(), glyph.text, x, y, this.fontSize, color);
            }
         }
      }

      private AnimatedText(String text, int fontSize) {
         this.fontSize = fontSize;
         this.width = GuiRenderContext.getTextWidth(SdfFonts.suisseIntl(), text, fontSize);
         int offset = 0;

         while (offset < text.length()) {
            int nextOffset = text.offsetByCodePoints(offset, 1);
            String glyphText = text.substring(offset, nextOffset);
            float advance = GuiRenderContext.getTextWidth(SdfFonts.suisseIntl(), text.substring(0, offset), fontSize);
            float glyphCenter = advance + GuiRenderContext.getTextWidth(SdfFonts.suisseIntl(), glyphText, fontSize) * 0.5F;
            if (!glyphText.isBlank()) {
               this.glyphs
                  .add(new DropdownModuleTooltip.Glyph(glyphText, advance, Math.abs(glyphCenter - this.width * 0.5F) / Math.max(1.0F, this.width * 0.5F)));
            }

            offset = nextOffset;
         }
      }
   }

   private static record Glyph(String text, float offset, float distance) {
   }

   private static final class TooltipContent {
      private final Module module;
      private final DropdownModuleTooltip.AnimatedText title;
      private final List<DropdownModuleTooltip.AnimatedText> descriptionLines = new ArrayList<>();
      private final List<String> wrappedLines = new ArrayList<>();
      private static final String NO_DESCRIPTION_RUSSIAN = new String("Описание пока не добавлено");
      private static final String NO_DESCRIPTION_ENGLISH = new String("No description yet");
      private static final String WORD_SPLIT_REGEX = new String("\\s+");
      private static final float MAX_LINE_WIDTH = 580.0F;

      private TooltipContent(Module module) {
         this.module = module;
         this.title = new DropdownModuleTooltip.AnimatedText(DropdownModuleTooltip.ellipsize(Localization.translate(module.getName()), 16), 16);
         String description = Localization.translate(module.getDescription());
         if (description == null || description.isBlank()) {
            description = Localization.choose(NO_DESCRIPTION_RUSSIAN, NO_DESCRIPTION_ENGLISH);
         }

         String line = "";

         for (String word : description.strip().split(WORD_SPLIT_REGEX)) {
            String candidate = line.isEmpty() ? word : line + " " + word;
            if (!line.isEmpty() && GuiRenderContext.getTextWidth(SdfFonts.suisseIntl(), candidate, 13) > 580.0F) {
               this.wrappedLines.add(line);
               line = word;
            } else {
               line = candidate;
            }
         }

         if (!line.isEmpty()) {
            this.wrappedLines.add(line);
         }

         if (this.wrappedLines.size() > 2) {
            String lastLine = DropdownModuleTooltip.ellipsize(this.wrappedLines.get(1) + "…", 13);
            this.wrappedLines.subList(1, this.wrappedLines.size()).clear();
            this.wrappedLines.add(lastLine);
         }

         this.wrappedLines.replaceAll(var0 -> DropdownModuleTooltip.ellipsize(var0, 13));

         for (String wrappedLine : this.wrappedLines) {
            this.descriptionLines.add(new DropdownModuleTooltip.AnimatedText(wrappedLine, 13));
         }
      }
   }
}
