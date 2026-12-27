package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.lang.Character.UnicodeScript;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.FontDescription.Resource;
import net.minecraft.world.scores.Objective;
import org.joml.Matrix4f;
import org.joml.Vector2f;

public final class ScoreboardPanelRenderer {
   private final List<Runnable> deferredDraws = new ArrayList<>();
   private boolean active;
   private boolean batching;
   private static final ComponentTransformCache<ScoreboardPanelRenderer.TextLayout> LAYOUT_CACHE = new ComponentTransformCache<>(192);
   private static final IdentityHashMap<Component, ScoreboardPanelRenderer.TextLayout> FRAME_LAYOUTS = new IdentityHashMap<>();
   private int minX;
   private int minY;
   private int maxX;
   private int maxY;
   private static final int EMPTY_MIN = Integer.MAX_VALUE;
   private static final int EMPTY_MAX = Integer.MIN_VALUE;
   private static final float RIGHT_INSET_RATIO = 0.05F;
   private static final float BATCH_TEXT_SIZE = 8.0F;
   private static final float TEXT_SIZE = 8.0F;
   private static final float PADDING_LEFT = 3.0F;
   private static final float PADDING_TOP = 3.0F;
   private static final float PADDING_RIGHT = 3.0F;
   private static final float PADDING_BOTTOM = 3.0F;
   private static final float PANEL_RADIUS = 12.0F;

   public static int insetRightEdge(int left, int right) {
      return Math.max(left, right) - Math.round((float)Math.abs(right - left) * 0.05F);
   }

   public void deferOrRun(Runnable draw) {
      if (this.active) {
         this.deferredDraws.add(draw);
      } else {
         draw.run();
      }
   }

   private static ScoreboardPanelRenderer.TextLayout getLayout(Component component) {
      ScoreboardPanelRenderer.TextLayout cached = FRAME_LAYOUTS.get(component);
      if (cached != null) {
         return cached;
      } else {
         ScoreboardPanelRenderer.TextLayout layout = LAYOUT_CACHE.getOrCompute(component, var0x -> {
            List<ScoreboardPanelRenderer.TextRun> runs = splitRuns(var0x);
            float totalWidth = 0.0F;

            for (ScoreboardPanelRenderer.TextRun run : runs) {
               totalWidth += run.width();
            }

            return new ScoreboardPanelRenderer.TextLayout(List.copyOf(runs), totalWidth);
         });
         if (FRAME_LAYOUTS.size() < 256) {
            FRAME_LAYOUTS.put(component, layout);
         }

         return layout;
      }
   }

   public static float measureText(Component component) {
      return !ScoreboardHud.т9() ? (float)Minecraft.getInstance().font.width(component) : getLayout(component).width();
   }

   private static List<ScoreboardPanelRenderer.TextRun> splitRuns(Component component) {
      final ArrayList var1 = new ArrayList();
      class TextRunBuilder {
         private final StringBuilder text = new StringBuilder();
         private Style style;
         private boolean nativeFont;
         private static final String MINECRAFT_NAMESPACE = new String("minecraft");
         private static final String DEFAULT_FONT = new String("default");
         private static final String UNIFORM_FONT = new String("uniform");

         private void flush() {
            if (!this.text.isEmpty()) {
               Component component = Component.literal(this.text.toString()).withStyle(this.style);
               float width = this.nativeFont
                  ? (float)Minecraft.getInstance().font.width(component)
                  : GuiRenderContext.getTextWidth(SdfFonts.medium(), component.getString(), 8);
               var1.add(new ScoreboardPanelRenderer.TextRun(component, this.nativeFont, width));
               this.text.setLength(0);
            }
         }

         private boolean accept(int index, Style nextStyle, int codePoint) {
            boolean var10000;
            label48: {
               if (nextStyle.getFont() instanceof Resource resourceFont
                  && resourceFont.id().getNamespace().equals(MINECRAFT_NAMESPACE)
                  && (resourceFont.id().getPath().equals(DEFAULT_FONT) || resourceFont.id().getPath().equals(UNIFORM_FONT))) {
                  var10000 = true;
                  break label48;
               }

               var10000 = false;
            }

            boolean defaultFont = var10000;
            UnicodeScript script = UnicodeScript.of(codePoint);
            boolean useNativeFont = !defaultFont || (codePoint < 32 || codePoint > 126) && script != UnicodeScript.LATIN && script != UnicodeScript.CYRILLIC;
            if (!this.text.isEmpty() && (this.nativeFont != useNativeFont || !nextStyle.equals(this.style))) {
               this.flush();
            }

            this.style = nextStyle;
            this.nativeFont = useNativeFont;
            this.text.appendCodePoint(codePoint);
            return true;
         }
      }

      TextRunBuilder builder = new TextRunBuilder();
      component.getVisualOrderText().accept(builder::accept);
      builder.flush();
      return var1;
   }

   public void begin(Objective objective) {
      this.deferredDraws.clear();
      FRAME_LAYOUTS.clear();
      this.minX = this.minY = Integer.MAX_VALUE;
      this.maxX = this.maxY = Integer.MIN_VALUE;
      HudModule hud = DimasikClient.getInstance().getManagers().getModules().getHud();
      this.active = !UnhookState.诶Б() && hud.isEnabled() && hud.getCustomScoreboardSetting().getValue();
   }

   public boolean drawText(GuiGraphicsExtractor graphics, Component component, int x, int y, int color) {
      if (!this.active) {
         return false;
      } else {
         float guiScale = (float)Minecraft.getInstance().getWindow().getGuiScale();
         float pixelScale = graphics.pose().transformDirection(1.0F, 0.0F, new Vector2f()).length() * guiScale;
         Matrix4f previousMatrix = new Matrix4f(GuiRenderContext.getMatrix());
         float previousOpacity = GuiRenderContext.getOpacity();
         float offsetX = 0.0F;

         try {
            GuiRenderContext.setMatrix(new Matrix4f());
            GuiRenderContext.resetOpacity();

            for (ScoreboardPanelRenderer.TextRun run : getLayout(component).runs()) {
               if (run.nativeFont()) {
                  graphics.pose().pushMatrix();

                  try {
                     graphics.pose().translate((float)x + offsetX, (float)y);
                     graphics.text(Minecraft.getInstance().font, run.value(), 0, 0, color, false);
                  } finally {
                     graphics.pose().popMatrix();
                  }
               } else {
                  Vector2f position = graphics.pose().transformPosition((float)x + offsetX, (float)y, new Vector2f());
                  if (this.batching) {
                     GuiDrawing.drawText(
                        SdfFonts.medium(), run.value(), position.x * guiScale, position.y * guiScale, Math.max(1, Math.round(8.0F * pixelScale)), color
                     );
                  } else {
                     GuiRenderContext.drawText(
                        SdfFonts.medium(), run.value(), position.x * guiScale, position.y * guiScale, Math.max(1, Math.round(8.0F * pixelScale)), color
                     );
                  }
               }

               offsetX += run.width();
            }
         } finally {
            GuiRenderContext.setMatrix(previousMatrix);
            GuiRenderContext.setOpacity(previousOpacity);
         }

         return true;
      }
   }

   public void end(GuiGraphicsExtractor graphics) {
      try {
         if (this.active && this.maxX > this.minX && this.maxY > this.minY) {
            GuiIntermediatePass.render();
            float guiScale = (float)Minecraft.getInstance().getWindow().getGuiScale();
            Vector2f topLeft = graphics.pose().transformPosition((float)this.minX - 3.0F, (float)this.minY - 3.0F, new Vector2f());
            Vector2f bottomRight = graphics.pose().transformPosition((float)this.maxX + 3.0F, (float)this.maxY + 3.0F, new Vector2f());
            Matrix4f previousMatrix = new Matrix4f(GuiRenderContext.getMatrix());
            float previousOpacity = GuiRenderContext.getOpacity();

            try {
               GuiRenderContext.setMatrix(new Matrix4f());
               GuiRenderContext.resetOpacity();
               ThemePanels.drawPanel(
                  topLeft.x * guiScale, topLeft.y * guiScale, (bottomRight.x - topLeft.x) * guiScale, (bottomRight.y - topLeft.y) * guiScale, 12.0F, false
               );
            } finally {
               GuiRenderContext.setMatrix(previousMatrix);
               GuiRenderContext.setOpacity(previousOpacity);
            }
         }

         if (this.active && !this.deferredDraws.isEmpty()) {
            GuiDrawing.beginBatch(SdfFonts.medium());
            this.batching = true;

            try {
               for (Runnable batchedDraw : this.deferredDraws) {
                  batchedDraw.run();
               }
            } finally {
               this.batching = false;
               GuiDrawing.endBatch(SdfFonts.medium());
            }
         } else {
            for (Runnable directDraw : this.deferredDraws) {
               directDraw.run();
            }
         }
      } finally {
         this.deferredDraws.clear();
         FRAME_LAYOUTS.clear();
         this.batching = false;
         this.active = false;
      }
   }

   public boolean captureFill(int left, int top, int right, int bottom) {
      if (!this.active) {
         return false;
      } else {
         this.minX = Math.min(this.minX, Math.min(left, right));
         this.minY = Math.min(this.minY, Math.min(top, bottom));
         this.maxX = Math.max(this.maxX, insetRightEdge(left, right));
         this.maxY = Math.max(this.maxY, Math.max(top, bottom));
         return true;
      }
   }

   private static record TextLayout(List<ScoreboardPanelRenderer.TextRun> runs, float width) {
   }

   private static record TextRun(Component value, boolean nativeFont, float width) {
   }
}
