package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;

public final class MeleeAnimationController {
   private Object animationKey;
   private Map<String, CosmeticAnimationClip> clips = Map.of();
   private CosmeticAnimationClip activeClip;
   private CosmeticAnimationClip blendSource;
   private CosmeticAnimationClip currentPose;
   private float idleTime;
   private float activeTime;
   private float blendTime;
   private int meleeSequence;
   private String activeName;
   private static final String DRAW_CLIP = new String("draw");
   private static final String INSPECT_CLIP = new String("inspect");
   private static final String MELEE_PREFIX = new String("melee_");
   private static final String ALTERNATE_MELEE_CLIP = new String("melee_3");
   private static final float MAX_DELTA_SECONDS = 0.25F;
   private static final String IDLE_CLIP = new String("static_idle");
   private static final float BLEND_DURATION_SECONDS = 0.15F;
   private static final float BLEND_RELEASE_SECONDS = 0.15F;

   public void inspect() {
      if (this.activeClip == null) {
         this.play(this.chooseVariant(INSPECT_CLIP));
      }
   }

   private void play(String name) {
      CosmeticAnimationClip clip = this.clips.get(name);
      if (clip != null) {
         this.blendSource = this.currentPose;
         this.activeClip = clip;
         this.activeName = name;
         this.activeTime = this.blendTime = 0.0F;
      }
   }

   public void bind(Object key, Map<String, CosmeticAnimationClip> animations) {
      if (!Objects.equals(this.animationKey, key) || this.clips != animations) {
         this.reset();
         this.animationKey = key;
         this.clips = animations;
         this.play(this.chooseVariant(DRAW_CLIP));
      }
   }

   public void reset() {
      this.animationKey = null;
      this.clips = Map.of();
      this.activeClip = this.blendSource = this.currentPose = null;
      this.idleTime = this.activeTime = this.blendTime = 0.0F;
      this.meleeSequence = 0;
      this.activeName = null;
   }

   private String chooseVariant(String prefix) {
      int variantCount = 1;

      while (this.clips.containsKey(prefix + "_" + variantCount)) {
         variantCount++;
      }

      int variant = ThreadLocalRandom.current().nextInt(variantCount);
      return variant == 0 ? prefix : prefix + "_" + variant;
   }

   public CosmeticAnimationClip update(float deltaSeconds) {
      deltaSeconds = Math.clamp(deltaSeconds, 0.0F, 0.25F);
      this.idleTime += deltaSeconds;
      this.activeTime += deltaSeconds;
      this.blendTime += deltaSeconds;
      if (this.activeClip != null && this.activeTime >= this.activeClip.getLength()) {
         this.blendSource = this.currentPose;
         this.activeClip = null;
         this.blendTime = 0.0F;
      }

      CosmeticAnimationClip idleClip = this.clips.get(IDLE_CLIP);
      CosmeticAnimationClip pose = idleClip == null ? null : idleClip.snapshot(this.idleTime);
      if (this.activeClip != null) {
         pose = CosmeticAnimationClip.overlay(pose, this.activeClip.snapshot(this.activeTime));
      }

      this.currentPose = CosmeticAnimationClip.blendRotations(this.blendSource, pose, this.blendTime / 0.15F);
      if (this.currentPose != null) {
         this.currentPose = this.currentPose.snapshot(0.0F);
      }

      if (this.blendTime >= 0.15F) {
         this.blendSource = null;
      }

      return this.currentPose;
   }

   public void attack(boolean primary) {
      if (this.activeName == null || !this.activeName.startsWith(MELEE_PREFIX) || this.activeClip == null) {
         this.play(primary ? "melee_" + (this.meleeSequence++ % 2 + 1) : ALTERNATE_MELEE_CLIP);
      }
   }
}
