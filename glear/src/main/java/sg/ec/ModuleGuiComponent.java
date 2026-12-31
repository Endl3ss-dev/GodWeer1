package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public abstract class ModuleGuiComponent {
   protected final ModuleBrowserScreen screen;
   protected float x;
   protected float y;
   protected float width;
   protected float height;

   protected ModuleGuiComponent(ModuleBrowserScreen screen) {
      this.screen = screen;
   }

   public float getHeight() {
      return this.height;
   }

   public abstract void mouseClicked(float var1, float var2, int var3);

   public void setHeight(float value) {
      this.height = value;
   }

   public float getY() {
      return this.y;
   }

   public abstract void render(float var1, float var2, float var3);

   public void mouseReleased(float mouseX, float mouseY, int button) {
   }

   public float getX() {
      return this.x;
   }

   public void setX(float value) {
      this.x = value;
   }

   public void setY(float value) {
      this.y = value;
   }

   public abstract void tick();

   public void keyPressed(int keyCode) {
   }

   public void renderOverlay(float mouseX, float mouseY, float delta) {
   }

   public void setWidth(float value) {
      this.width = value;
   }

   public void keyReleased(int keyCode) {
   }

   public void charTyped(String text, int codePoint, int modifiers) {
   }

   public float getWidth() {
      return this.width;
   }

   public boolean handleSettingsClick(float mouseX, float mouseY, int button) {
      return false;
   }
}
