package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Map.Entry;

public final class ModuleConfigMigration {
   private static final String ATTACK_AURA_SECTION = new String("AttackAura");
   private static final String TEST_AURA_SECTION = new String("TestAura");
   private static final String LEGACY_AURA_PRESENCE_KEY = new String("Aura");
   private static final String LEGACY_AURA_TYPE_KEY = new String("Aura");
   private static final String LEGACY_AURA_SECTION_KEY = new String("Aura");
   private static final String SETTINGS_PRESENCE_KEY = new String("Settings");
   private static final String SETTINGS_TYPE_KEY = new String("Settings");
   private static final String SETTINGS_SECTION_KEY = new String("Settings");
   private static final String ROTATION_TYPE_PRESENCE_KEY = new String("Тип ротации");
   private static final String ROTATION_TYPE_VALUE_KEY = new String("Тип ротации");
   private static final String DEFAULT_LEGACY_ROTATION = new String("Matrix");
   private static final String FALLBACK_ROTATION_MODE = new String("Плавная");
   private static final String ENABLED_STATE_KEY = new String("State");
   private static final String MODE_KEY = new String("Mode");
   private static final String CLICK_MODE_KEY = new String("Режим атак");
   private static final String NORMAL_MODE = new String("1.12");
   private static final String BURST_MODE = new String("1.8");
   private static final String LEGACY_1_8_NODELAY = new String("1.8 NoDelay");
   private static final String LEGACY_CPS_KEY = new String("CPS");
   private static final String LEGACY_CPS_1_8 = new String("1.8");
   private static final String OLD_ATTACK_RANGE_KEY = new String("Дистанция атаки");
   private static final String ATTACK_RANGE_KEY = new String("Дистанция");
   private static final String OLD_ROTATION_RANGE_KEY = new String("Дистанция ротации");
   private static final String PRE_ATTACK_RANGE_KEY = new String("Дистанция перед аттакой");
   private static final String OLD_SNAP_TICKS_KEY = new String("Тики");
   private static final String SNAP_TICKS_KEY = new String("Тики снапов");
   private static final String OLD_NEURO_MODEL_KEY = new String("Нейро-модель");
   private static final String NEURO_MODE_KEY = new String("Нейро-режим");
   private static final String OLD_MOVEMENT_CORRECTION_KEY = new String("Коррекция движения");
   private static final String MOVEMENT_CORRECTION_KEY = new String("Коррекция");
   private static final String CORRECTION_PRESENCE_KEY = new String("Коррекция");
   private static final String OLD_FULL_CORRECTION_MODE = new String("Полноценная");
   private static final String CORRECTION_VALUE_KEY = new String("Коррекция");
   private static final String CORRECTION_OUTPUT_KEY = new String("Коррекция");
   private static final String FULL_CORRECTION_MODE = new String("Полная");
   private static final String ROTATION_BINDS_PRESENCE_KEY = new String("Тип ротации Binds");
   private static final String ROTATION_BINDS_TYPE_KEY = new String("Тип ротации Binds");
   private static final String ROTATION_BINDS_SECTION_KEY = new String("Тип ротации Binds");
   private static final String MODE_BINDS_KEY = new String("Mode Binds");
   private static final String OUTPUT_SETTINGS_KEY = new String("Settings");
   private static final String ЩЗ衣 = new String("Matrix");
   private static final String ЩЗХ = new String("Snap");
   private static final String ЩЗ1 = new String("FuntimeSnap");
   private static final String ЩЗн = new String("Neuro");
   private static final String SMOOTH_MODE = new String("Плавная");
   private static final String SNAP_MODE = new String("Снапы");
   private static final String FUNTIME_MODE = new String("Фантайм");
   private static final String NEURO_MODE = new String("Нейро");

   private static String mapLegacyRotation(String mode) {
      return switch (mode) {
         case "Matrix" -> SMOOTH_MODE;
         case "Snap" -> SNAP_MODE;
         case "FuntimeSnap" -> FUNTIME_MODE;
         case "Neuro" -> NEURO_MODE;
         default -> null;
      };
   }

   public static JsonObject migrateAura(JsonObject modules) {
      if (modules == null) {
         return null;
      } else {
         for (String section : new String[]{ATTACK_AURA_SECTION, TEST_AURA_SECTION}) {
            if (modules.has(section) && modules.get(section).isJsonObject()) {
               return modules.getAsJsonObject(section).deepCopy();
            }
         }

         if (modules.has(LEGACY_AURA_PRESENCE_KEY) && modules.get(LEGACY_AURA_TYPE_KEY).isJsonObject()) {
            JsonObject aura = modules.getAsJsonObject(LEGACY_AURA_SECTION_KEY).deepCopy();
            JsonObject settings = aura.has(SETTINGS_PRESENCE_KEY) && aura.get(SETTINGS_TYPE_KEY).isJsonObject()
               ? aura.getAsJsonObject(SETTINGS_SECTION_KEY)
               : new JsonObject();
            String legacyRotation = settings.has(ROTATION_TYPE_PRESENCE_KEY) ? settings.get(ROTATION_TYPE_VALUE_KEY).getAsString() : DEFAULT_LEGACY_ROTATION;
            String rotationMode = mapLegacyRotation(legacyRotation);
            if (rotationMode == null) {
               rotationMode = FALLBACK_ROTATION_MODE;
               aura.addProperty(ENABLED_STATE_KEY, false);
            }

            settings.addProperty(MODE_KEY, rotationMode);
            copySettingAlias(settings, OLD_ATTACK_RANGE_KEY, ATTACK_RANGE_KEY);
            copySettingAlias(settings, OLD_ROTATION_RANGE_KEY, PRE_ATTACK_RANGE_KEY);
            copySettingAlias(settings, OLD_SNAP_TICKS_KEY, SNAP_TICKS_KEY);
            copySettingAlias(settings, OLD_NEURO_MODEL_KEY, NEURO_MODE_KEY);
            copySettingAlias(settings, OLD_MOVEMENT_CORRECTION_KEY, MOVEMENT_CORRECTION_KEY);
            if (settings.has(CORRECTION_PRESENCE_KEY) && OLD_FULL_CORRECTION_MODE.equals(settings.get(CORRECTION_VALUE_KEY).getAsString())) {
               settings.addProperty(CORRECTION_OUTPUT_KEY, FULL_CORRECTION_MODE);
            }

            migrateLegacyClickMode(settings);

            if (settings.has(ROTATION_BINDS_PRESENCE_KEY) && settings.get(ROTATION_BINDS_TYPE_KEY).isJsonObject()) {
               JsonObject modeBinds = new JsonObject();

               for (Entry binding : settings.getAsJsonObject(ROTATION_BINDS_SECTION_KEY).entrySet()) {
                  String mappedMode = mapLegacyRotation((String)binding.getKey());
                  if (mappedMode != null) {
                     modeBinds.add(mappedMode, ((JsonElement)binding.getValue()).deepCopy());
                  }
               }

               settings.add(MODE_BINDS_KEY, modeBinds);
            }

            aura.add(OUTPUT_SETTINGS_KEY, settings);
            return aura;
         } else {
            return null;
         }
      }
   }

   /**
    * Click mode aliases, mirroring the skycore migration: a legacy Aura with the old
    * "1.8 NoDelay" option keeps NoDelay (now "Режим атак" = 1.8), and an old CPS option named
    * "1.8" becomes the vanilla-cooldown 1.12 mode instead of silently turning the burst on.
    * The setting keeps its Russian name, so no key alias is needed for existing configs — only
    * configs that still carry the skycore-era option names go through this.
    */
   private static void migrateLegacyClickMode(JsonObject settings) {
      if (!settings.has(CLICK_MODE_KEY)) {
         if (settings.has(LEGACY_1_8_NODELAY)) {
            settings.addProperty(CLICK_MODE_KEY, BURST_MODE);
            return;
         }

         if (settings.has(LEGACY_CPS_KEY)
            && settings.get(LEGACY_CPS_KEY).isJsonPrimitive()
            && LEGACY_CPS_1_8.equals(settings.get(LEGACY_CPS_KEY).getAsString())) {
            settings.addProperty(CLICK_MODE_KEY, NORMAL_MODE);
         }

         return;
      }

      if (settings.get(CLICK_MODE_KEY).isJsonPrimitive() && LEGACY_1_8_NODELAY.equals(settings.get(CLICK_MODE_KEY).getAsString())) {
         settings.addProperty(CLICK_MODE_KEY, BURST_MODE);
      }
   }

   /**
    * Flight module rename, kept for configs written before the rename: the old {@code ElytraFly}
    * (the 1.17.1 ViaFabric bypass) became {@code ElytraPlus}, and {@code ElytraFlyClimb} took over
    * the {@code ElytraFly} name. Sections are MOVED, not copied, so a config saved by the renamed
    * build is never resurrected or re-migrated on the next launch.
    *
    * <p>Order matters: the old {@code ElytraFly} section has to be moved out of the way first,
    * otherwise the climb module's settings would be loaded from the wrong section. Each move is
    * skipped when the target already exists, which also makes the pass idempotent.
    */
   public static void migrateElytraRename(JsonObject modules) {
      if (modules == null) {
         return;
      }

      renameSection(modules, "ElytraFly", "ElytraPlus");
      renameSection(modules, "ElytraFlyClimb", "ElytraFly");
   }

   private static void renameSection(JsonObject modules, String from, String to) {
      if (!modules.has(from) || !modules.get(from).isJsonObject() || modules.has(to)) {
         return;
      }

      modules.add(to, modules.remove(from));
   }

   private static void copySettingAlias(JsonObject settings, String oldKey, String newKey) {
      if (settings.has(oldKey) && !settings.has(newKey)) {
         settings.add(newKey, settings.get(oldKey).deepCopy());
      }

      if (settings.has(oldKey + " Binds") && !settings.has(newKey + " Binds")) {
         settings.add(newKey + " Binds", settings.get(oldKey + " Binds").deepCopy());
      }
   }

   private ModuleConfigMigration() {
   }
}
