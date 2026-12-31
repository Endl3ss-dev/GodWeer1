package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class DropdownComponent implements DropdownGuiElement {
   private float x;
   private float y;
   private float width;
   private float height;
   private DropdownCategoryPanel panel;
   private final TimedAnimation visibilityAnimation = new TimedAnimation(0.0F, 10.0F, DoubleEasings.CUBIC_OUT);
   private static final float VISIBILITY_ANIMATION_SPEED = 10.0F;

   public float getY() {
      return this.y;
   }

   public float getX() {
      return this.x;
   }

   public void setY(float y) {
      this.y = y;
   }

   public DropdownCategoryPanel getPanel() {
      return this.panel;
   }

   public void setPanel(DropdownCategoryPanel panel) {
      this.panel = panel;
   }

   public boolean contains(float mouseX, float mouseY) {
      return mouseX >= this.getX() && mouseX <= this.getX() + this.getWidth() && mouseY >= this.getY() && mouseY <= this.getY() + this.getHeight();
   }

   public boolean isVisible() {
      return true;
   }

   public void setX(float x) {
      this.x = x;
   }

   public float getHeight() {
      return this.height;
   }

   public float getWidth() {
      return this.width;
   }

   public boolean contains(float mouseX, float mouseY, float height) {
      return mouseX >= this.x && mouseX <= this.x + this.width && mouseY >= this.y && mouseY <= this.y + height;
   }

   public TimedAnimation getVisibilityAnimation() {
      return this.visibilityAnimation;
   }

   public void setWidth(float width) {
      this.width = width;
   }

   public void setHeight(float height) {
      this.height = height;
   }
}
