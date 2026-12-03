package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class CosmeticClipTransition {
   private CosmeticAnimationClip currentClip;
   private CosmeticAnimationClip previousClip;
   private float currentTime;
   private float previousTime;
   private long lastUpdateNanos;
   private long transitionStartNanos;
   private static final float хЮн = 1.0E9F;
   private static final float хЮ_ = 0.1F;
   private static final float хЮ0 = 2.4E8F;
   private static final float хЮу = 3.0F;
   private static final float хЮI = 2.4E8F;
   private static final float хЮы = 3.0F;

   public CosmeticAnimationClip update(CosmeticAnimationClip clip, float speed) {
      long nowNanos = System.nanoTime();
      float elapsedSeconds = this.lastUpdateNanos == 0L ? 0.0F : Math.clamp((float)(nowNanos - this.lastUpdateNanos) / 1.0E9F, 0.0F, 0.1F);
      this.lastUpdateNanos = nowNanos;
      if (clip != this.currentClip) {
         float sxx = Math.clamp((float)(nowNanos - this.transitionStartNanos) / 2.4E8F, 0.0F, 1.0F);
         sxx = sxx * sxx * (3.0F - 2.0F * sxx);
         this.previousClip = CosmeticAnimationClip.blend(this.previousClip, this.previousTime, this.currentClip, sxx);
         if (this.previousClip != null) {
            this.previousClip = this.previousClip.snapshot(this.currentTime);
         }

         this.previousTime = this.currentTime;
         this.currentClip = clip;
         this.currentTime = 0.0F;
         this.transitionStartNanos = nowNanos;
      }

      this.currentTime += elapsedSeconds * speed;
      float sxx = Math.clamp((float)(nowNanos - this.transitionStartNanos) / 2.4E8F, 0.0F, 1.0F);
      sxx = sxx * sxx * (3.0F - 2.0F * sxx);
      if (sxx >= 1.0F) {
         this.previousClip = null;
      }

      return CosmeticAnimationClip.blend(this.previousClip, this.previousTime, this.currentClip, sxx);
   }

   public float getCurrentTime() {
      return this.currentTime;
   }
}
