package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class VisualAnimationEvents {
   private VisualAnimationEvents() {
   }

   public static final class AnimationState implements Event {
      private boolean хБ;

      public boolean Т_() {
         return this.хБ;
      }

      public void еъ(boolean var1) {
         this.хБ = var1;
      }
   }

   public static final class HudOffsetQuery implements Event {
      private boolean enabled;

      public boolean isEnabled() {
         return this.enabled;
      }

      public void setEnabled(boolean enabled) {
         this.enabled = enabled;
      }
   }

   public static final class Inventory implements Event {
      private final VisualAnimationEvents$InventoryPhase phase;
      private boolean enabled;
      private float scale = 1.0F;

      public void setEnabled(boolean enabled) {
         this.enabled = enabled;
      }

      public VisualAnimationEvents$InventoryPhase getPhase() {
         return this.phase;
      }

      public float getScale() {
         return this.scale;
      }

      public Inventory(VisualAnimationEvents$InventoryPhase phase) {
         this.phase = phase;
      }

      public boolean isEnabled() {
         return this.enabled;
      }

      public void setScale(float scale) {
         this.scale = scale;
      }
   }

   public static final class Perspective implements Event {
      private final float inputProgress;
      private boolean enabled;
      private long durationMillis;
      private float progress;

      public void setEnabled(boolean enabled) {
         this.enabled = enabled;
      }

      public Perspective(float inputProgress) {
         this.inputProgress = inputProgress;
      }

      public void setDurationMillis(long durationMillis) {
         this.durationMillis = durationMillis;
      }

      public void setProgress(float progress) {
         this.progress = progress;
      }

      public float getProgress() {
         return this.progress;
      }

      public float getInputProgress() {
         return this.inputProgress;
      }

      public boolean isEnabled() {
         return this.enabled;
      }

      public long getDurationMillis() {
         return this.durationMillis;
      }
   }

   public static final class PlayerList implements Event {
      private final boolean keyDown;
      private boolean enabled;
      private float scale = 1.0F;

      public float getScale() {
         return this.scale;
      }

      public boolean isKeyDown() {
         return this.keyDown;
      }

      public void setEnabled(boolean enabled) {
         this.enabled = enabled;
      }

      public boolean isEnabled() {
         return this.enabled;
      }

      public PlayerList(boolean keyDown) {
         this.keyDown = keyDown;
      }

      public void setScale(float scale) {
         this.scale = scale;
      }
   }
}
