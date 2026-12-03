package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;

public abstract class SettingsWidget<T extends Setting<?>> {
   private final SmoothAnimation visibilityAnimation = new SmoothAnimation();
   private final Map<String, TimedAnimation> hoverAnimations = new HashMap<>();
   protected float x;
   protected float y;
   protected float width;
   protected float height;
   protected T setting;
   private static final float POPUP_HORIZONTAL_MARGIN = 8.0F;
   private static final float POPUP_VERTICAL_MARGIN = 8.0F;
   private static final float POPUP_ABOVE_GAP = 5.0F;
   private static final float HOVER_ANIMATION_SPEED = 14.0F;

   public void keyReleased(int keyCode) {
   }

   public Map<String, TimedAnimation> getHoverAnimations() {
      return this.hoverAnimations;
   }

   public T getSetting() {
      return this.setting;
   }

   public float getY() {
      return this.y;
   }

   public float getWidth() {
      return this.width;
   }

   public SettingsWidget(T value) {
      this.setting = value;
   }

   public void mouseReleased(float mouseX, float mouseY, int button) {
   }

   public void keyPressed(int keyCode) {
   }

   public void updateLayout() {
   }

   protected float clampPopupX(float desiredX, float popupWidth) {
      if (Minecraft.getInstance().gui.screen() instanceof GuiViewportContext viewport) {
         float margin = 8.0F;
         float minX = viewport.getModuleViewportX() + margin;
         float maxX = viewport.getModuleViewportX() + viewport.getModuleViewportWidth() - popupWidth - margin;
         return Math.clamp(desiredX, minX, Math.max(minX, maxX));
      } else {
         return desiredX;
      }
   }

   public abstract void render(float var1, float var2, float var3);

   public void renderOverlay(float mouseX, float mouseY, float delta) {
   }

   public float getHeight() {
      return this.height;
   }

   public boolean isBindingKey() {
      return false;
   }

   public abstract void tickAnimations();

   public boolean handleOverlayClick(float mouseX, float mouseY, int button) {
      return false;
   }

   public SettingsWidget(T value, float initialHeight) {
      this(value);
      this.height = initialHeight;
   }

   public void resetInteraction() {
   }

   public abstract void mouseClicked(float var1, float var2, int var3);

   public void setY(float value) {
      this.y = value;
   }

   public SmoothAnimation getVisibilityAnimation() {
      return this.visibilityAnimation;
   }

   public boolean mouseScrolled(float mouseX, float mouseY, double amount) {
      return false;
   }

   protected float clampPopupY(float desiredY, float popupHeight) {
      if (Minecraft.getInstance().gui.screen() instanceof GuiViewportContext viewport) {
         float margin = 8.0F;
         float minY = viewport.getModuleViewportY() + margin;
         float maxY = viewport.getModuleViewportY() + viewport.getModuleViewportHeight() - popupHeight - margin;
         if (desiredY > maxY) {
            desiredY = this.y - popupHeight - 5.0F;
         }

         return Math.clamp(desiredY, minY, Math.max(minY, maxY));
      } else {
         return desiredY;
      }
   }

   public void charTyped(String text, int codePoint, int modifiers) {
   }

   public float getX() {
      return this.x;
   }

   protected float animateHover(String key, boolean active) {
      TimedAnimation animation = this.hoverAnimations.computeIfAbsent(key, animationKey -> new TimedAnimation(0.0F, 14.0F, DoubleEasings.CUBIC_OUT));
      animation.update(active ? 1.0F : 0.0F);
      return Math.clamp(animation.getValue(), 0.0F, 1.0F);
   }

   public void setWidth(float value) {
      this.width = value;
   }

   public void setHeight(float value) {
      this.height = value;
   }

   public void setX(float value) {
      this.x = value;
   }
}
