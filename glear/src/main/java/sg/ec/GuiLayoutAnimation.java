package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class GuiLayoutAnimation {
   private boolean initialized;
   private long transitionStartedAt;
   private float width;
   private float height;
   private float sidebarWidth;
   private float sidebarLabelAlpha;
   private float fromWidth;
   private float fromHeight;
   private float fromSidebarWidth;
   private float fromSidebarLabelAlpha;
   private float targetWidth;
   private float targetHeight;
   private float targetSidebarWidth;
   private float progress = 1.0F;
   private static final float НЭЪ = 100.0F;
   private static final float НЭй = 7.2E8F;
   private static final float НЭЯ = 0.82F;
   private static final float НЭЦ = 0.68F;
   private static final float НЭ4 = 62.0F;
   private static final float НЭя = 100.0F;
   private static final float НЭ5 = 0.3F;
   private static final float НЭэ = 0.2F;
   private static final float НЭ2 = 0.6F;
   private static final float НЭ6 = 3.0F;
   private static final float НЭ8 = 9.0F;
   private static final float НЭю = 0.72F;
   private static final float НЭм = 0.028F;
   private static final float НЭь = 0.42F;

   public float getHeight() {
      return this.height;
   }

   public float getContentReveal(int index) {
      return this.progress >= 1.0F ? 1.0F : Math.clamp((this.progress * 0.72F - (float)Math.min(index, 8) * 0.028F) / 0.42F, 0.0F, 1.0F);
   }

   private float springEase(float progress) {
      if (progress >= 1.0F) {
         return 1.0F;
      } else {
         double scaledTime = (double)(progress * 9.0F);
         return (float)(1.0 - Math.exp(-scaledTime) * (Math.cos(scaledTime) + Math.sin(scaledTime)));
      }
   }

   private void advance(long now) {
      if (!(this.progress >= 1.0F)) {
         this.progress = Math.clamp((float)(now - this.transitionStartedAt) / 7.2E8F, 0.0F, 1.0F);
         float sizeEase = this.springEase(Math.clamp(this.progress / 0.82F, 0.0F, 1.0F));
         float sidebarEase = this.springEase(Math.clamp(this.progress / 0.68F, 0.0F, 1.0F));
         this.width = this.fromWidth + (this.targetWidth - this.fromWidth) * sizeEase;
         this.height = this.fromHeight + (this.targetHeight - this.fromHeight) * sizeEase;
         this.sidebarWidth = Math.max(62.0F, this.fromSidebarWidth + (this.targetSidebarWidth - this.fromSidebarWidth) * sidebarEase);
         float targetLabelAlpha = this.targetSidebarWidth < 100.0F ? 0.0F : 1.0F;
         float labelProgress = targetLabelAlpha == 0.0F ? Math.clamp(this.progress / 0.3F, 0.0F, 1.0F) : Math.clamp((this.progress - 0.2F) / 0.6F, 0.0F, 1.0F);
         labelProgress = labelProgress * labelProgress * (3.0F - 2.0F * labelProgress);
         this.sidebarLabelAlpha = this.fromSidebarLabelAlpha + (targetLabelAlpha - this.fromSidebarLabelAlpha) * labelProgress;
      }
   }

   public float getSidebarLabelAlpha() {
      return this.sidebarLabelAlpha;
   }

   public float getWidth() {
      return this.width;
   }

   public void snapSize(float width, float height) {
      this.width = this.fromWidth = this.targetWidth = width;
      this.height = this.fromHeight = this.targetHeight = height;
   }

   public void update(float width, float height, float sidebarWidth) {
      long now = System.nanoTime();
      if (!this.initialized) {
         this.initialized = true;
         this.width = this.targetWidth = width;
         this.height = this.targetHeight = height;
         this.sidebarWidth = this.targetSidebarWidth = sidebarWidth;
         this.sidebarLabelAlpha = sidebarWidth < 100.0F ? 0.0F : 1.0F;
      } else {
         this.advance(now);
         if (width != this.targetWidth || height != this.targetHeight || sidebarWidth != this.targetSidebarWidth) {
            this.fromWidth = this.width;
            this.fromHeight = this.height;
            this.fromSidebarWidth = this.sidebarWidth;
            this.fromSidebarLabelAlpha = this.sidebarLabelAlpha;
            this.targetWidth = width;
            this.targetHeight = height;
            this.targetSidebarWidth = sidebarWidth;
            this.transitionStartedAt = now;
            this.progress = 0.0F;
         }
      }
   }

   public float getSidebarWidth() {
      return this.sidebarWidth;
   }

   public float getProgress() {
      return this.progress;
   }
}
