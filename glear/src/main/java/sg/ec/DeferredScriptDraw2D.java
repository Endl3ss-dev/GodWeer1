package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import dimasik.script.spi.Draw2D;
import java.util.ArrayList;
import java.util.List;
public final class DeferredScriptDraw2D implements Draw2D {
   private final Draw2D delegate;
   private final List<Runnable> commands = new ArrayList<>();
   private final int accentColor;
   private final int mutedColor;
   private final int backgroundColor;
   private final int textColor;
   private boolean closed;
   private static final String ACCENT_LOOKUP = new String("accent");
   private static final String MUTED_LOOKUP = new String("muted");
   private static final String BACKGROUND_LOOKUP = new String("background");
   private static final String TEXT_LOOKUP = new String("text");
   private static final String ACCENT_KEY = new String("accent");
   private static final String MUTED_KEY = new String("muted");
   private static final String BACKGROUND_KEY = new String("background");
   private static final String GUI_PREFIX = new String("gui.");
   private static final String LIMIT_OR_CLOSED_MESSAGE = new String("Drawing batch closed or limit exceeded");
   private static final String CLOSED_MESSAGE = new String("Drawing batch closed");

   public int theme(String key) {
      return switch (key) {
         case "accent" -> this.accentColor;
         case "muted" -> this.mutedColor;
         case "background" -> this.backgroundColor;
         default -> key.startsWith(GUI_PREFIX) ? this.delegate.theme(key) : this.textColor;
      };
   }

   public void rect(float x, float y, float width, float height, float radius, int color) {
      this.add(() -> this.delegate.rect(x, y, width, height, radius, color));
   }

   public void outline(float x, float y, float width, float height, float radius, float thickness, int color) {
      this.add(() -> this.delegate.outline(x, y, width, height, radius, thickness, color));
   }

   public float textWidth(String text, int size, String fontName) {
      return this.delegate.textWidth(text, size, fontName);
   }

   public float textWidthScaled(String text, float size, String fontName) {
      return this.delegate.textWidthScaled(text, size, fontName);
   }

   public void text(String text, float x, float y, int size, int color, String fontName) {
      this.add(() -> this.delegate.text(text, x, y, size, color, fontName));
   }

   DeferredScriptDraw2D(Draw2D draw) {
      this.delegate = draw;
      this.accentColor = draw.theme(ACCENT_LOOKUP);
      this.mutedColor = draw.theme(MUTED_LOOKUP);
      this.backgroundColor = draw.theme(BACKGROUND_LOOKUP);
      this.textColor = draw.theme(TEXT_LOOKUP);
   }

   public void textScaled(String text, float x, float y, float size, int color, String fontName) {
      this.add(() -> this.delegate.textScaled(text, x, y, size, color, fontName));
   }

   void flush() {
      if (this.closed) {
         throw new IllegalStateException(CLOSED_MESSAGE);
      } else {
         this.closed = true;

         try {
            for (Runnable command : this.commands) {
               command.run();
            }
         } finally {
            this.commands.clear();
         }
      }
   }

   private void add(Runnable command) {
      if (!this.closed && this.commands.size() < 8192) {
         this.commands.add(command);
      } else {
         throw new IllegalStateException(LIMIT_OR_CLOSED_MESSAGE);
      }
   }

   void image(Runnable command) {
      this.add(command);
   }

   void discard() {
      this.closed = true;
      this.commands.clear();
   }
}
