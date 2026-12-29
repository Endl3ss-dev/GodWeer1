package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance.Attenuation;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class TotemSoundModule extends Module {
   private final ModeSetting modeSetting;
   private final SliderSetting volumeSetting;
   private final BooleanSetting affectSelfSetting;
   private final ArrayDeque<Integer> pendingSelfSoundTicks;
   private final Map<String, TotemSoundModule.SoundVariantCycle> selfVariants;
   private final Map<UUID, Long> recentAttackNanos;
   private final Map<String, TotemSoundModule.SoundVariantCycle> opponentVariants;
   private static final String MODULE_NAME = new String("TotemSound");
   private boolean wasDead;
   private Object levelIdentity;
   private Object playerIdentity;
   private SoundInstance activeSound;
   private UUID lastPopPlayerId;
   private int lastPopTick;
   private final EventListener<AttackEntityEvent> attackListener;
   private final EventListener<PacketReceiveEvent> packetListener;
   private final EventListener<PlayerTickEvent> tickListener;
   private static final String MODULE_DESCRIPTION = new String("Дополнительный звук при сносе тотема противнику");
   private static final String MODE_LABEL = new String("Мод");
   private static final String MELLSTROY_OPTION = new String("Mellstroy");
   private static final String MIYAGI_OPTION = new String("Мияги");
   private static final String GIRL_OPTION = new String("Girl");
   private static final String SECRET_OPTION = new String("Secret");
   private static final String VOLUME_LABEL = new String("Громкость");
   private static final float DEFAULT_VOLUME_PERCENT = 70.0F;
   private static final float MAX_VOLUME_PERCENT = 100.0F;
   private static final String AFFECT_SELF_LABEL = new String("Работать на себя");
   private static final String MELLSTROY_SELF_MODE = new String("Mellstroy");
   private static final String MELLSTROY_SELF_PREFIX = new String("mellstroy_self");
   private static final String GIRL_SELF_MODE = new String("Girl");
   private static final String GIRL_SELF_PREFIX = new String("girl_self");
   private static final String MELLSTROY_MODE = new String("Mellstroy");
   private static final String MELLSTROY_PREFIX = new String("mellstroy");
   private static final String MIYAGI_MODE = new String("Мияги");
   private static final String MIYAGI_PREFIX = new String("miyagi");
   private static final String GIRL_MODE = new String("Girl");
   private static final String GIRL_PREFIX = new String("girl");
   private static final String SECRET_MODE = new String("Secret");
   private static final String SECRET_PREFIX = new String("secret");
   private static final String SOUND_NAMESPACE = new String("dimasik");
   private static final float VOLUME_NORMALIZATION = 100.0F;
   private static final String MELLSTROY_WARNING_MODE = new String("Mellstroy");
   private static final String MELLSTROY_ONE_TOTEM_WARNING = new String("totem_sound.mellstroy_self_warn_one");
   private static final String GIRL_WARNING_MODE = new String("Girl");
   private static final String GIRL_THREE_TOTEMS_WARNING = new String("totem_sound.girl_self_warn_three");
   private static final long ATTACK_EXPIRY_NANOS = 3000000000L;
   private static final long POP_ATTACK_WINDOW_NANOS = 3000000000L;
   private static final String MELLSTROY_DEATH_MODE = new String("Mellstroy");
   private static final String MELLSTROY_DEATH_SOUND = new String("totem_sound.mellstroy_1");
   private static final String GIRL_DEATH_MODE = new String("Girl");
   private static final String GIRL_DEATH_SOUND = new String("totem_sound.girl_2");
   private static final Map<String, String> deathSoundByMode = Map.of(MELLSTROY_DEATH_MODE, MELLSTROY_DEATH_SOUND, GIRL_DEATH_MODE, GIRL_DEATH_SOUND);

   private void resetPlaybackState() {
      if (this.activeSound != null) {
         MC.getSoundManager().stop(this.activeSound);
      }

      this.activeSound = null;
      this.levelIdentity = this.playerIdentity = null;
      this.recentAttackNanos.clear();
      this.pendingSelfSoundTicks.clear();
      this.lastPopPlayerId = null;
      this.lastPopTick = -1;
   }

   private int countTotems() {
      int count = 0;

      for (int slot = 0; slot < 36; slot++) {
         ItemStack stack = MC.player.getInventory().getItem(slot);
         if (stack.is(Items.TOTEM_OF_UNDYING)) {
            count += stack.getCount();
         }
      }

      ItemStack offhand = MC.player.getOffhandItem();
      return count + (offhand.is(Items.TOTEM_OF_UNDYING) ? offhand.getCount() : 0);
   }

   private void playSound(String path) {
      if (!(this.volumeSetting.getValue() <= 0.0F)) {
         if (this.activeSound != null) {
            MC.getSoundManager().stop(this.activeSound);
         }

         this.activeSound = new SimpleSoundInstance(
            ResourceLocation.fromNamespaceAndPath(SOUND_NAMESPACE, path),
            SoundSource.MASTER,
            this.volumeSetting.getValue() / 100.0F,
            1.0F,
            RandomSource.create(),
            false,
            0,
            Attenuation.NONE,
            0.0,
            0.0,
            0.0,
            true
         );
         MC.getSoundManager().play(this.activeSound);
      }
   }

   @Override
   public void onEnable() {
      this.levelIdentity = MC.level;
      this.playerIdentity = MC.player;
      this.wasDead = MC.player != null && MC.player.isDeadOrDying();
   }

   public TotemSoundModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.modeSetting = new ModeSetting(
         MODE_LABEL, new SettingOption(MELLSTROY_OPTION), new SettingOption(MIYAGI_OPTION), new SettingOption(GIRL_OPTION), new SettingOption(SECRET_OPTION)
      );
      this.volumeSetting = new SliderSetting(VOLUME_LABEL, 70.0F, 0.0F, 100.0F).withStep(1.0F);
      this.affectSelfSetting = new BooleanSetting(AFFECT_SELF_LABEL, false);
      this.pendingSelfSoundTicks = new ArrayDeque<>();
      this.selfVariants = Map.of(
         MELLSTROY_SELF_MODE,
         new TotemSoundModule.SoundVariantCycle(MELLSTROY_SELF_PREFIX, 1, 2, 3),
         GIRL_SELF_MODE,
         new TotemSoundModule.SoundVariantCycle(GIRL_SELF_PREFIX, 1, 2)
      );
      this.recentAttackNanos = new HashMap<>();
      this.opponentVariants = Map.of(
         MELLSTROY_MODE,
         new TotemSoundModule.SoundVariantCycle(MELLSTROY_PREFIX, 2, 3, 4),
         MIYAGI_MODE,
         new TotemSoundModule.SoundVariantCycle(MIYAGI_PREFIX, 1),
         GIRL_MODE,
         new TotemSoundModule.SoundVariantCycle(GIRL_PREFIX, 1, 3, 4),
         SECRET_MODE,
         new TotemSoundModule.SoundVariantCycle(SECRET_PREFIX, 1)
      );
      this.lastPopTick = -1;
      this.attackListener = attackEvent -> {
         if (!BotWorldContexts.isBackgroundContext()
            && attackEvent.getStage() == AttackEntityEvent.Stage.POST
            && attackEvent.getPlayer() == MC.player
            && attackEvent.getTarget() instanceof Player target
            && target != MC.player) {
            if (this.levelIdentity != MC.level || this.playerIdentity != MC.player) {
               this.resetPlaybackState();
            }

            this.levelIdentity = MC.level;
            this.playerIdentity = MC.player;
            this.recentAttackNanos.put(target.getUUID(), System.nanoTime());
         }
      };
      this.packetListener = packetEvent -> {
         if (!BotWorldContexts.isBackgroundContext()
            && !packetEvent.isCancelled()
            && MC.level != null
            && packetEvent.getPacket() instanceof ClientboundEntityEventPacket packet
            && packet.getEventId() == 35) {
            ClientLevel level = MC.level;
            if (packet.getEntity(level) instanceof Player player) {
               UUID playerId = player.getUUID();
               MC.execute(
                  () -> {
                     if (this.isEnabled() && MC.player != null && MC.level == level && this.levelIdentity == level) {
                        if (player != MC.player) {
                           Long lastAttackNanos = this.recentAttackNanos.get(playerId);
                           if (lastAttackNanos != null
                              && System.nanoTime() - lastAttackNanos <= 3000000000L
                              && !player.isRemoved()
                              && (!playerId.equals(this.lastPopPlayerId) || this.lastPopTick != MC.player.tickCount)) {
                              this.lastPopPlayerId = playerId;
                              this.lastPopTick = MC.player.tickCount;
                              if (!(this.volumeSetting.getValue() <= 0.0F)) {
                                 TotemSoundModule.SoundVariantCycle var5 = this.opponentVariants.get(this.modeSetting.getSelectedOption().getName());
                                 if (var5 != null) {
                                    this.playSound(var5.nextSoundId());
                                 }
                              }
                           }
                        } else if (this.affectSelfSetting.getValue() && (!playerId.equals(this.lastPopPlayerId) || this.lastPopTick != MC.player.tickCount)) {
                           this.lastPopPlayerId = playerId;
                           this.lastPopTick = MC.player.tickCount;
                           this.pendingSelfSoundTicks.addLast(MC.player.tickCount + 2);
                        }
                     }
                  }
               );
            }
         }
      };
      this.tickListener = tickEvent -> {
         if (!BotWorldContexts.isBackgroundContext()) {
            if (this.levelIdentity == MC.level && this.playerIdentity == MC.player && MC.player != null) {
               boolean dead = MC.player.isDeadOrDying();
               if (dead || !this.affectSelfSetting.getValue()) {
                  this.pendingSelfSoundTicks.clear();
               }

               while (!this.pendingSelfSoundTicks.isEmpty() && MC.player.tickCount >= this.pendingSelfSoundTicks.getFirst()) {
                  this.pendingSelfSoundTicks.removeFirst();
                  String mode = this.modeSetting.getSelectedOption().getName();
                  int totemCount = this.countTotems();
                  if (mode.equals(MELLSTROY_WARNING_MODE) && totemCount == 1) {
                     this.playSound(MELLSTROY_ONE_TOTEM_WARNING);
                  } else if (mode.equals(GIRL_WARNING_MODE) && totemCount == 3) {
                     this.playSound(GIRL_THREE_TOTEMS_WARNING);
                  } else {
                     TotemSoundModule.SoundVariantCycle var5 = this.selfVariants.getOrDefault(mode, this.opponentVariants.get(mode));
                     if (var5 != null) {
                        this.playSound(var5.nextSoundId());
                     }
                  }
               }

               if (dead && !this.wasDead) {
                  String deathSound = deathSoundByMode.get(this.modeSetting.getSelectedOption().getName());
                  if (deathSound != null) {
                     this.playSound(deathSound);
                  }

                  this.recentAttackNanos.clear();
               }

               this.wasDead = dead;
               long nowNanos = System.nanoTime();
               this.recentAttackNanos.values().removeIf(attackNanos -> nowNanos - attackNanos > 3000000000L);
            } else {
               this.resetPlaybackState();
               this.levelIdentity = MC.level;
               this.playerIdentity = MC.player;
               this.wasDead = MC.player != null && MC.player.isDeadOrDying();
            }
         }
      };
      this.addSettings(new Setting[]{this.modeSetting, this.volumeSetting, this.affectSelfSetting});
   }

   @Override
   public void onDisable() {
      this.resetPlaybackState();
   }

   private static final class SoundVariantCycle {
      private final String profile;
      private final List<Integer> shuffledIndices = new ArrayList<>();
      private final int[] variantIndices;
      private int nextIndex;
      private int lastVariant = -1;

      private SoundVariantCycle(String profile, int... variantIndices) {
         this.profile = profile;
         this.variantIndices = variantIndices;
      }

      private String nextSoundId() {
         if (this.nextIndex >= this.shuffledIndices.size()) {
            this.shuffledIndices.clear();

            for (int variant : this.variantIndices) {
               this.shuffledIndices.add(variant);
            }

            Collections.shuffle(this.shuffledIndices);
            if (this.variantIndices.length > 1 && this.shuffledIndices.getFirst() == this.lastVariant) {
               Collections.swap(this.shuffledIndices, 0, 1);
            }

            this.nextIndex = 0;
         }

         this.lastVariant = this.shuffledIndices.get(this.nextIndex++);
         return "totem_sound." + this.profile + "_" + this.lastVariant;
      }
   }
}
