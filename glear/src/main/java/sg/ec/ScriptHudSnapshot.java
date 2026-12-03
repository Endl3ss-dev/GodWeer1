package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
public final class ScriptHudSnapshot {
   private Object cachedWorld;
   private long lastUpdateNanos;
   private Map<String, String> cachedValues = Map.of();
   private static final long CACHE_INTERVAL_NANOS = 100000000L;
   private static final String HUD_VERSION_KEY = new String("hud.version");
   private static final String HUD_VERSION = new String("1");
   private static final String FPS_KEY = new String("hud.fps");
   private static final String PING_KEY = new String("hud.ping");
   private static final String SERVER_KEY = new String("hud.server");
   private static final String SINGLEPLAYER_LABEL = new String("Singleplayer");
   private static final String SELF_KEY = new String("hud.self");
   private static final String MAX_HEALTH_KEY = new String("hud.maxHealth");
   private static final String ABSORPTION_KEY = new String("hud.absorption");
   private static final String EFFECTS_KEY = new String("hud.effects");
   private static final String CUSTOM_COOLDOWN_PREFIX = new String("rw:");
   private static final String COOLDOWNS_KEY = new String("hud.cooldowns");
   private static final String TARGET_KEY = new String("hud.target");
   private static final String TARGET_MAX_HEALTH_KEY = new String("hud.targetMax");

   private static String sanitizeText(String text) {
      String sanitized = text.replace('\t', ' ').replace('\n', ' ').replace('\r', ' ');
      return sanitized.substring(0, Math.min(sanitized.length(), 100));
   }

   Map<String, String> snapshot() {
      Minecraft minecraft = Minecraft.getInstance();
      long nowNanos = System.nanoTime();
      if (minecraft.level != this.cachedWorld) {
         this.cachedWorld = minecraft.level;
         this.lastUpdateNanos = 0L;
         this.cachedValues = Map.of();
      }

      if (minecraft.player != null && minecraft.level != null) {
         if (nowNanos - this.lastUpdateNanos < 100000000L) {
            return this.cachedValues;
         } else {
            this.lastUpdateNanos = nowNanos;
            HashMap values = new HashMap();
            values.put(HUD_VERSION_KEY, HUD_VERSION);
            values.put(FPS_KEY, minecraft.getFps() + "");
            PlayerInfo playerInfo = minecraft.getConnection() == null ? null : minecraft.getConnection().getPlayerInfo(minecraft.player.getUUID());
            values.put(PING_KEY, playerInfo == null ? "" : playerInfo.getLatency() + "");
            values.put(SERVER_KEY, minecraft.getCurrentServer() == null ? SINGLEPLAYER_LABEL : sanitizeText(minecraft.getCurrentServer().ip));
            values.put(SELF_KEY, minecraft.player.getId() + "");
            values.put(MAX_HEALTH_KEY, minecraft.player.getMaxHealth() + "");
            values.put(ABSORPTION_KEY, minecraft.player.getAbsorptionAmount() + "");
            StringBuilder effects = new StringBuilder();
            int effectCount = 0;

            for (MobEffectInstance effect : minecraft.player.getActiveEffects()) {
               if (effectCount++ == 24) {
                  break;
               }

               effects.append(sanitizeText(BuiltInRegistries.MOB_EFFECT.getKey((MobEffect)effect.getEffect().value()).toString()))
                  .append('\t')
                  .append(sanitizeText(I18n.get(effect.getDescriptionId(), new Object[0])))
                  .append('\t')
                  .append(effect.getAmplifier() + 1)
                  .append('\t')
                  .append(effect.getDuration())
                  .append('\n');
            }

            values.put(EFFECTS_KEY, effects.toString());
            StringBuilder cooldowns = new StringBuilder();
            HashSet seenItems = new HashSet();
            ReallyWorldSpecialItems cooldownTracker = ReallyWorldSpecialItems.必();

            for (ReallyWorldSpecialItems.CooldownEntry cooldown : cooldownTracker.method_439__List_1wvunsu()) {
               if (seenItems.size() >= 24) {
                  break;
               }

               if (seenItems.add(cooldown.icon())) {
                  cooldowns.append(CUSTOM_COOLDOWN_PREFIX)
                     .append(cooldown.item().name())
                     .append('\t')
                     .append(sanitizeText(cooldown.icon().getDefaultInstance().getHoverName().getString()))
                     .append('\t')
                     .append(cooldown.remaining())
                     .append('\n');
               }
            }

            Inventory inventory = minecraft.player.getInventory();

            for (int slot = 0; slot < inventory.getContainerSize() && seenItems.size() < 64; slot++) {
               ItemStack stack = inventory.getItem(slot);
               if (!stack.isEmpty() && seenItems.add(stack.getItem()) && !cooldownTracker.method_32(stack.getItem())) {
                  float remainingSeconds = ItemCooldownSeconds.getRemaining(stack, 0.0F);
                  if (!(remainingSeconds <= 0.0F)) {
                     cooldowns.append(BuiltInRegistries.ITEM.getKey(stack.getItem()))
                        .append('\t')
                        .append(sanitizeText(stack.getHoverName().getString()))
                        .append('\t')
                        .append(remainingSeconds)
                        .append('\n');
                  }
               }
            }

            values.put(COOLDOWNS_KEY, cooldowns.toString());
            LivingEntity target = DimasikClient.getInstance().getManagers().getModules().getAttackAura().method_420__LivingEntity_2zo57r();
            if (target == null && minecraft.crosshairPickEntity instanceof LivingEntity crosshairTarget) {
               target = crosshairTarget;
            }

            if (target != null && target.isAlive()) {
               values.put(TARGET_KEY, target.getId() + "");
               values.put(TARGET_MAX_HEALTH_KEY, target.getMaxHealth() + "");
            }

            this.cachedValues = Map.copyOf(values);
            return this.cachedValues;
         }
      } else {
         return Map.of();
      }
   }
}
