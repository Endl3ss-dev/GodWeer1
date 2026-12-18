/*
 * This file is part of LiquidBounce (https://github.com/CCBlueX/LiquidBounce)
 *
 * Copyright (c) 2015 - 2026 CCBlueX
 *
 * LiquidBounce is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * LiquidBounce is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with LiquidBounce. If not, see <https://www.gnu.org/licenses/>.
 */
// Ported from LiquidBounce ScaffoldSprintControlFeature.kt (148 lines), Kotlin -> Java 1:1.
// - Top-level ToggleableValueGroup (parent = ModuleScaffold): gate as in G1 header.
// - LB `enumChoice` -> glear ModeSetting with indexed default (DO_NOT_CHANGE, index 0);
//   selected value resolved by tag name each event (Clicker precedent).
// - LB SprintEvent -> glear SprintStateEvent (plan section 3, A11.3); sources
//   INPUT/MOVEMENT_TICK/NETWORK match 1:1.
// - Priorities: FIRST_PRIORITY (1000) -> 100, MODEL_STATE (−10) -> 50 (plan section 3).
// - LB GameTickEvent -> glear PlayerTickEvent (plan section 3, G8).
// - `wasPlaced` is static so the static onBlockPlacement() (plan item I5) can reach it [!].
package sg.ec.movement.scaffold.feature;

import sg.ec.BooleanSetting;
import sg.ec.DimasikClient;
import sg.ec.EventListener;
import sg.ec.ModeSetting;
import sg.ec.PlayerTickEvent;
import sg.ec.Setting;
import sg.ec.SettingOption;
import sg.ec.SprintStateEvent;
import sg.ec.movement.scaffold.ScaffoldModule;

import static sg.ec.MinecraftAccess.MC;

/**
 * SprintControl feature: forces or suppresses sprinting client-side and/or
 * server-side while scaffold is active (5 modes per side).
 */
public final class ScaffoldSprintControlFeature {

   public static final ScaffoldSprintControlFeature INSTANCE = new ScaffoldSprintControlFeature();

   public static final BooleanSetting ENABLED = new BooleanSetting("SprintControl", false);

   private static final ModeSetting CLIENT_MODE = new ModeSetting("Client", 0,
      new SettingOption("DoNotChange"), new SettingOption("ForceSprint"),
      new SettingOption("ForceNoSprint"), new SettingOption("NoSprintOnPlace"),
      new SettingOption("NoSprintOnGround"));

   private static final ModeSetting SERVER_MODE = new ModeSetting("Server", 0,
      new SettingOption("DoNotChange"), new SettingOption("ForceSprint"),
      new SettingOption("ForceNoSprint"), new SettingOption("NoSprintOnPlace"),
      new SettingOption("NoSprintOnGround"));

   private static boolean wasPlaced = false;

   /**
    * LB {@code handler<GameTickEvent>(FIRST_PRIORITY)} — resets the placed state;
    * registered from the I2 lifecycle [!].
    */
   private final EventListener<PlayerTickEvent> gameTickHandler = new EventListener<>() {

      @Override
      public int getPriority() {
         return 100;
      }

      @Override
      public void onEvent(PlayerTickEvent event) {
         if (!isEnabled()) {
            return;
         }

         // Reset the placed state
         if (wasPlaced) {
            wasPlaced = false;
         }
      }
   };

   /**
    * LB handler on SprintEvent at {@code MODEL_STATE}; registered from the I2 lifecycle [!].
    */
   private final EventListener<SprintStateEvent> sprintHandler = new EventListener<>() {

      @Override
      public int getPriority() {
         return 50;
      }

      @Override
      public void onEvent(SprintStateEvent event) {
         if (!isEnabled()) {
            return;
         }

         final SprintStateEvent.Source source = event.getSource();

         // Movement Tick will affect the client-side sprint state,
         // while we also apply it to Input to count as pressing the Sprint-Key
         if (source == SprintStateEvent.Source.MOVEMENT_TICK
            || source == SprintStateEvent.Source.INPUT) {
            switch (selected(CLIENT_MODE)) {
               case FORCE_SPRINT -> {
                  if (event.getDirectionalInput().isMoving()) {
                     event.setSprint(true);
                  }
               }
               case FORCE_NO_SPRINT -> event.setSprint(false);
               case NO_SPRINT_ON_PLACE -> {
                  if (wasPlaced) {
                     event.setSprint(false);
                  }
               }
               case NO_SPRINT_ON_GROUND -> event.setSprint(!MC.player.onGround());
               case DO_NOT_CHANGE -> {
               }
            }
         }

         // Network and Input both count as Network Type,
         // which will make the server think we are not sprinting
         if (source == SprintStateEvent.Source.NETWORK
            || source == SprintStateEvent.Source.INPUT) {
            switch (selected(SERVER_MODE)) {
               case FORCE_SPRINT -> {
                  if (event.getDirectionalInput().isMoving()) {
                     event.setSprint(true);
                  }
               }
               case FORCE_NO_SPRINT -> event.setSprint(false);
               case NO_SPRINT_ON_PLACE -> {
                  if (wasPlaced) {
                     event.setSprint(false);
                  }
               }
               case NO_SPRINT_ON_GROUND -> event.setSprint(!MC.player.onGround());
               case DO_NOT_CHANGE -> {
               }
            }
         }
      }
   };

   private ScaffoldSprintControlFeature() {
   }

   /**
    * LB {@code fun onBlockPlacement()} — called by the scaffold module (plan item I5).
    */
   public static void onBlockPlacement() {
      wasPlaced = true;
   }

   /**
    * LB {@code val allowOmnidirectionalSprint = running && clientMode == FORCE_SPRINT} —
    * we want to sprint omnidirectional because we are walking backwards or sideways
    * to place blocks.
    */
   public static boolean isAllowOmnidirectionalSprint() {
      return isEnabled() && selected(CLIENT_MODE) == SprintMode.FORCE_SPRINT;
   }

   /**
    * Settings of this feature; registered by the scaffold module (plan item I1).
    */
   public static Setting<?>[] settings() {
      return new Setting<?>[]{ENABLED, CLIENT_MODE, SERVER_MODE};
   }

   public void registerListeners() {
      DimasikClient.getInstance().getEventBus().register(this);
   }

   public void unregisterListeners() {
      DimasikClient.getInstance().getEventBus().unregister(this);
   }

   private static SprintMode selected(ModeSetting setting) {
      final SettingOption option = setting.getSelectedOption();

      if (option != null) {
         for (SprintMode mode : SprintMode.values()) {
            if (mode.tag.equals(option.getName())) {
               return mode;
            }
         }
      }

      return SprintMode.DO_NOT_CHANGE;
   }

   /**
    * LB {@code ToggleableValueGroup.running} for a top-level group (see G1 header).
    */
   private static boolean isEnabled() {
      return ENABLED.getValue()
         && ScaffoldModule.INSTANCE.isEnabled();
   }

   /**
    * LB {@code private enum class SprintMode(override val tag) : Tagged}.
    */
   private enum SprintMode {

      /**
       * This can be used to not change the sprint state.
       */
      DO_NOT_CHANGE("DoNotChange"),

      /**
       * This can be used to force sprinting on Scaffold,
       * while not allowing to sprint omnidirectional
       * when Scaffold is not active.
       */
      FORCE_SPRINT("ForceSprint"),

      /**
       * This can be used to disable sprinting on Scaffold,
       * while still allowing to sprint omnidirectional
       * when Scaffold is not active.
       */
      FORCE_NO_SPRINT("ForceNoSprint"),

      /**
       * This mode will stop sprinting on place.
       */
      NO_SPRINT_ON_PLACE("NoSprintOnPlace"),

      /**
       * This mod will stop sprinting when the player is
       * grounded.
       */
      NO_SPRINT_ON_GROUND("NoSprintOnGround");

      private final String tag;

      SprintMode(String tag) {
         this.tag = tag;
      }

      public String getTag() {
         return tag;
      }
   }
}
