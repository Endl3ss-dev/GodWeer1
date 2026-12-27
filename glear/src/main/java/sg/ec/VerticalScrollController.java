package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class VerticalScrollController {
   private final TimedAnimation hoverAnimation = new TimedAnimation(0.0F, 14.0F);
   private float offset;
   private float targetOffset;
   private float maxOffset;
   private float viewportHeight;
   private float dragGrabOffset;
   private boolean dragging;
   private long lastUpdateNanos;
   private static final float field_32_435 = 14.0F;
   private static final float field_32_41c = 0.016666668F;
   private static final float field_32_447 = 0.05F;
   private static final float field_32_43f = 1.0E9F;
   private static final float field_32_42b = -18.0F;
   private static final float field_32_8bf6 = 0.02F;
   private static final double field_32_411 = 38.0;
   private static final float field_32_897f = 24.0F;
   private static final float field_32_41a = 6.0F;
   private static final double field_32_5f1f = 12.0;
   private static final float field_32_41e = 0.28F;
   private static final float field_32_412 = 0.5F;
   private static final float field_32_42c = 0.5F;
   private static final float field_32_423 = 0.5F;
   private static final float field_32_431 = 0.45F;
   private static final float field_32_421 = 6.0F;
   private static final double field_32_434 = 12.0;
   private static final float field_32_418 = 0.5F;

   public void reset() {
      this.offset = this.targetOffset = 0.0F;
      this.dragging = false;
   }

   private float getThumbY(float viewportY) {
      return viewportY + (this.viewportHeight - this.getThumbHeight()) * this.offset / Math.max(1.0F, this.maxOffset);
   }

   public void setTargetOffset(float offset) {
      this.targetOffset = Math.max(0.0F, offset);
   }

   public void update(float contentHeight, float viewportHeight) {
      this.viewportHeight = Math.max(1.0F, viewportHeight);
      this.maxOffset = Math.max(0.0F, contentHeight - this.viewportHeight);
      this.targetOffset = Math.clamp(this.targetOffset, 0.0F, this.maxOffset);
      long nowNanos = System.nanoTime();
      float elapsedSeconds = this.lastUpdateNanos == 0L ? 0.016666668F : Math.min(0.05F, (float)(nowNanos - this.lastUpdateNanos) / 1.0E9F);
      this.lastUpdateNanos = nowNanos;
      this.offset = this.offset + (this.targetOffset - this.offset) * (1.0F - (float)Math.exp((double)(-18.0F * elapsedSeconds)));
      this.offset = Math.clamp(this.offset, 0.0F, this.maxOffset);
      if (Math.abs(this.targetOffset - this.offset) < 0.02F) {
         this.offset = this.targetOffset;
      }

      if (this.maxOffset <= 0.0F) {
         this.dragging = false;
      }
   }

   public void render(float x, float y, float mouseX, float mouseY) {
      this.hoverAnimation
         .update(
            !this.dragging && !ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)(x - 6.0F), (double)y, 12.0, (double)this.viewportHeight)
               ? 0.0F
               : 1.0F
         );
      if (!(this.maxOffset <= 0.0F)) {
         GuiRenderContext.drawRoundedRect(x, y, 2.0F, this.viewportHeight, 1.0F, ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.OUTLINE), 0.28F));
         float thumbWidth = 2.0F + this.hoverAnimation.getValue() * 2.0F;
         GuiRenderContext.drawRoundedRect(
            x - (thumbWidth - 2.0F) * 0.5F,
            this.getThumbY(y),
            thumbWidth,
            this.getThumbHeight(),
            thumbWidth * 0.5F,
            ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.MAIN), 0.5F + this.hoverAnimation.getValue() * 0.45F)
         );
      }
   }

   public boolean drag(float mouseY, float viewportY) {
      if (!this.dragging) {
         return false;
      } else {
         this.targetOffset = Math.clamp((mouseY - viewportY - this.dragGrabOffset) / Math.max(1.0F, this.viewportHeight - this.getThumbHeight()), 0.0F, 1.0F)
            * this.maxOffset;
         this.offset = this.targetOffset;
         return true;
      }
   }

   public boolean mouseClicked(float mouseX, float mouseY, int button, float x, float y) {
      if (button == 0
         && !(this.maxOffset <= 0.0F)
         && ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)(x - 6.0F), (double)y, 12.0, (double)this.viewportHeight)) {
         float thumbY = this.getThumbY(y);
         this.dragGrabOffset = mouseY >= thumbY && mouseY <= thumbY + this.getThumbHeight() ? mouseY - thumbY : this.getThumbHeight() * 0.5F;
         this.dragging = true;
         this.drag(mouseY, y);
         return true;
      } else {
         return false;
      }
   }

   public void release() {
      this.dragging = false;
   }

   private float getThumbHeight() {
      return Math.max(24.0F, this.viewportHeight * this.viewportHeight / (this.viewportHeight + this.maxOffset));
   }

   public void scroll(double amount) {
      this.targetOffset = Math.clamp((float)((double)this.targetOffset - amount * 38.0), 0.0F, this.maxOffset);
   }

   public float getOffset() {
      return this.offset;
   }
}
