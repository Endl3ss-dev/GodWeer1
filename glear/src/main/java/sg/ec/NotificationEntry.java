package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.network.chat.Component;

public abstract class NotificationEntry {
   protected final Component message;
   protected final long durationMillis;
   protected final ElapsedTimer timer = new ElapsedTimer();
   protected final TimedAnimation positionAnimation = new TimedAnimation(0.0F, 10.0F);
   protected final TimedAnimation visibilityAnimation = new TimedAnimation(0.0F, 7.0F);
   protected boolean dismissed = false;
   protected boolean positionInitialized = false;
   protected NotificationCategory category = NotificationCategory.OTHER;
   private static final long DEFAULT_DURATION_MILLIS = 1500L;
   private static final float POSITION_ANIMATION_SPEED = 10.0F;
   private static final float VISIBILITY_ANIMATION_SPEED = 7.0F;

   public void render(float x, float y) {
      this.render(x, y, 0.0F);
   }

   public ElapsedTimer getTimer() {
      return this.timer;
   }

   public TimedAnimation getVisibilityAnimation() {
      return this.visibilityAnimation;
   }

   public long getDurationMillis() {
      return this.durationMillis;
   }

   public abstract float getWidth();

   public boolean isDismissed() {
      return this.dismissed;
   }

   public void dismiss() {
      this.dismissed = true;
   }

   protected void initializePosition(float offset) {
      if (!this.positionInitialized) {
         this.positionAnimation.reset(offset);
         this.positionInitialized = true;
      }
   }

   public NotificationCategory getCategory() {
      return this.category;
   }

   public abstract void render(float var1, float var2, float var3);

   public boolean isPositionInitialized() {
      return this.positionInitialized;
   }

   public TimedAnimation getPositionAnimation() {
      return this.positionAnimation;
   }

   public abstract float getHeight();

   public NotificationEntry(Component message, long durationMillis) {
      this.message = message;
      this.durationMillis = Math.max(1L, durationMillis);
   }

   public boolean isExpired() {
      return this.dismissed || this.timer.hasElapsed(this.durationMillis);
   }

   public Component getMessage() {
      return this.message;
   }

   public NotificationEntry(Component message) {
      this(message, 1500L);
   }

   public void setCategory(NotificationCategory category) {
      this.category = category;
   }
}
