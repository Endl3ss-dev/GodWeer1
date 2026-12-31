package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.animal.chicken.ChickenSoundVariant;
import net.minecraft.world.entity.animal.chicken.ChickenSoundVariants.SoundSet;
public final class ScriptGuiSoundPlayer implements AutoCloseable {
   private final List<SimpleSoundInstance> trackedSounds = new ArrayList<>();
   private long lastRefillNanos = System.nanoTime();
   private float tokens = 16.0F;
   private static final float INITIAL_TOKENS = 16.0F;
   private static final String QUEUE_LENGTH_MESSAGE = new String("Sound queue is too large");
   private static final String SEPARATOR = new String(";");
   private static final String COUNT_MESSAGE = new String("Too many sounds");
   private static final String VOLUME_MESSAGE = new String("Invalid sound volume");
   private static final float MAX_TOKENS = 16.0F;
   private static final float NANOS_PER_SECOND = 1.0E9F;
   private static final float TOKENS_PER_SECOND = 40.0F;
   private static final float DEFAULT_VOLUME = 0.55F;
   private static final String BLASTER_NAME = new String("blaster");
   private static final String AUTOMATIC_NAME = new String("automatic");
   private static final String SHOTGUN_NAME = new String("shotgun");
   private static final String SNIPER_NAME = new String("sniper");
   private static final String RUN_STEP_NAME = new String("run_step");
   private static final String STEP_NAME = new String("step");
   private static final String CROUCH_STEP_NAME = new String("crouch_step");
   private static final String RELOAD_NAME = new String("reload");
   private static final String RELOAD_END_NAME = new String("reload_end");
   private static final String HIT_NAME = new String("hit");
   private static final String CHICKEN_NAME = new String("chicken");
   private static final String CHICKEN_HURT_NAME = new String("chicken_hurt");
   private static final String CHICKEN_DEATH_NAME = new String("chicken_death");
   private static final String HURT_NAME = new String("hurt");
   private static final String PICKUP_NAME = new String("pickup");
   private static final float BLASTER_PITCH = 1.35F;
   private static final float AUTOMATIC_PITCH = 0.85F;
   private static final float AUTOMATIC_VOLUME = 0.4F;
   private static final float SHOTGUN_PITCH = 0.85F;
   private static final float SHOTGUN_VOLUME = 0.5F;
   private static final float SNIPER_PITCH = 0.65F;
   private static final float SNIPER_VOLUME = 0.7F;
   private static final float RUN_STEP_VOLUME = 0.32F;
   private static final float RUN_STEP_PITCH = 1.15F;
   private static final float STEP_VOLUME = 0.22F;
   private static final float CROUCH_STEP_VOLUME = 0.07F;
   private static final float CROUCH_STEP_PITCH = 0.9F;
   private static final float RELOAD_VOLUME = 0.24F;
   private static final float RELOAD_PITCH = 1.5F;
   private static final float RELOAD_END_VOLUME = 0.24F;
   private static final float RELOAD_END_PITCH = 1.4F;
   private static final float HIT_VOLUME = 0.26F;
   private static final float HIT_PITCH = 1.5F;
   private static final float CHICKEN_VOLUME = 0.25F;
   private static final float CHICKEN_HURT_VOLUME = 0.35F;
   private static final float CHICKEN_DEATH_VOLUME = 0.4F;
   private static final float HURT_VOLUME = 0.45F;
   private static final float PICKUP_VOLUME = 0.3F;
   private static final float PICKUP_PITCH = 1.2F;

   void consumeQueue(Object value) {
      if (value instanceof String queue && !queue.isEmpty()) {
         if (queue.length() > 1024) {
            throw new IllegalArgumentException(QUEUE_LENGTH_MESSAGE);
         }

         String[] parts = queue.split(SEPARATOR);
         if (parts.length > 17) {
            throw new IllegalArgumentException(COUNT_MESSAGE);
         }

         float volume = Float.parseFloat(parts[0]);
         if (!Float.isFinite(volume) || volume < 0.0F || volume > 1.0F) {
            throw new IllegalArgumentException(VOLUME_MESSAGE);
         }

         long now = System.nanoTime();
         this.tokens = Math.min(16.0F, this.tokens + (float)(now - this.lastRefillNanos) / 1.0E9F * 40.0F);
         this.lastRefillNanos = now;
         SoundManager sounds = Minecraft.getInstance().getSoundManager();
         this.trackedSounds.removeIf(sound -> !sounds.isActive(sound));

         for (int index = 1; index < parts.length && this.tokens >= 1.0F && volume > 0.0F; index++) {
            float pitch = 1.0F;
            float gain = 0.55F;
            String soundKey = parts[index];
            SoundEvent event;
            switch (soundKey) {
               case "blaster":
                  event = SoundEvents.CROSSBOW_SHOOT;
                  pitch = 1.35F;
                  break;
               case "automatic":
                  event = SoundEvents.CROSSBOW_SHOOT;
                  pitch = 0.85F;
                  gain = 0.4F;
                  break;
               case "shotgun":
                  event = SoundEvents.FIREWORK_ROCKET_BLAST;
                  pitch = 0.85F;
                  gain = 0.5F;
                  break;
               case "sniper":
                  event = SoundEvents.FIREWORK_ROCKET_BLAST;
                  pitch = 0.65F;
                  gain = 0.7F;
                  break;
               case "run_step":
                  event = SoundEvents.GRASS_STEP;
                  gain = 0.32F;
                  pitch = 1.15F;
                  break;
               case "step":
                  event = SoundEvents.GRASS_STEP;
                  gain = 0.22F;
                  break;
               case "crouch_step":
                  event = SoundEvents.GRASS_STEP;
                  gain = 0.07F;
                  pitch = 0.9F;
                  break;
               case "reload":
                  event = SoundEvents.IRON_TRAPDOOR_OPEN;
                  gain = 0.24F;
                  pitch = 1.5F;
                  break;
               case "reload_end":
                  event = SoundEvents.IRON_TRAPDOOR_CLOSE;
                  gain = 0.24F;
                  pitch = 1.4F;
                  break;
               case "hit":
                  event = SoundEvents.CROSSBOW_HIT;
                  gain = 0.26F;
                  pitch = 1.5F;
                  break;
               case "chicken":
                  event = (SoundEvent)((ChickenSoundVariant)SoundEvents.CHICKEN_SOUNDS.get(SoundSet.CLASSIC)).adultSounds().ambientSound().value();
                  gain = 0.25F;
                  break;
               case "chicken_hurt":
                  event = (SoundEvent)((ChickenSoundVariant)SoundEvents.CHICKEN_SOUNDS.get(SoundSet.CLASSIC)).adultSounds().hurtSound().value();
                  gain = 0.35F;
                  break;
               case "chicken_death":
                  event = (SoundEvent)((ChickenSoundVariant)SoundEvents.CHICKEN_SOUNDS.get(SoundSet.CLASSIC)).adultSounds().deathSound().value();
                  gain = 0.4F;
                  break;
               case "hurt":
                  event = SoundEvents.PLAYER_HURT;
                  gain = 0.45F;
                  break;
               case "pickup":
                  event = SoundEvents.EXPERIENCE_ORB_PICKUP;
                  gain = 0.3F;
                  pitch = 1.2F;
                  break;
               default:
                  throw new IllegalArgumentException("Unknown script sound: " + parts[index]);
            }

            this.tokens--;
            if (this.trackedSounds.size() >= 32) {
               sounds.stop((SoundInstance)this.trackedSounds.removeFirst());
            }

            SimpleSoundInstance instance = SimpleSoundInstance.forUI(event, pitch, gain * volume);
            this.trackedSounds.add(instance);
            sounds.play(instance);
         }
      }
   }

   @Override
   public void close() {
      SoundManager sounds = Minecraft.getInstance().getSoundManager();
      this.trackedSounds.forEach(sounds::stop);
      this.trackedSounds.clear();
   }
}
