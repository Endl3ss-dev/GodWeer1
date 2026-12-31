package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.gui.GuiGraphicsExtractor;

public class HudRenderEvent extends CancellableEvent implements Event {
   private final float mouseX;
   private final float mouseY;
   private final GuiGraphicsExtractor graphics;

   public GuiGraphicsExtractor getGraphics() {
      return this.graphics;
   }

   public float getMouseX() {
      return this.mouseX;
   }

   public float getMouseY() {
      return this.mouseY;
   }

   public HudRenderEvent(float mouseX, float mouseY, GuiGraphicsExtractor graphics) {
      this.mouseX = mouseX;
      this.mouseY = mouseY;
      this.graphics = graphics;
   }

   public static class AfterGui extends HudRenderEvent {
      public AfterGui(float mouseX, float mouseY) {
         super(mouseX, mouseY, null);
      }
   }

   public static class Crosshair extends HudRenderEvent {
      public Crosshair(float mouseX, float mouseY, GuiGraphicsExtractor graphics) {
         super(mouseX, mouseY, graphics);
      }
   }

   public static class Hotbar extends HudRenderEvent {
      public Hotbar(float mouseX, float mouseY, GuiGraphicsExtractor graphics) {
         super(mouseX, mouseY, graphics);
      }
   }
}
