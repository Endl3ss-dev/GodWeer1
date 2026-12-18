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
// Ported from LiquidBounce ScaffoldEagleFeature.kt (76 lines), Kotlin -> Java 1:1.
// LB asRefreshable() (RefreshableRangeValue: current = random(), refresh() re-rolls,
// onChanged re-rolls) becomes two cached sample fields re-rolled in onBlockPlacement —
// same sample-once/refresh cadence [!]. MinMax endpoints are split into two sliders
// (ScaffoldClicker precedent) [!]. Handler gating = ToggleableValueGroup.running
// reproduced by isEnabled() (see F6 header) [!].
package sg.ec.movement.scaffold.technique.normal;

import sg.ec.BooleanSetting;
import sg.ec.DirectionalInput;
import sg.ec.DimasikClient;
import sg.ec.EventListener;
import sg.ec.MinMaxSetting;
import sg.ec.MovementInputEvent;
import sg.ec.Setting;
import sg.ec.SliderSetting;
import sg.ec.movement.ScaffoldMovementMath;
import sg.ec.movement.scaffold.ScaffoldModule;
import sg.ec.movement.scaffold.technique.ScaffoldNormalTechnique;

import static sg.ec.MinecraftAccess.MC;

/**
 * Eagle feature: sneak at the edge until the first block is placed.
 */
public final class ScaffoldEagleFeature {

   public static final ScaffoldEagleFeature INSTANCE = new ScaffoldEagleFeature();

   public static final BooleanSetting ENABLED = new BooleanSetting("Eagle", false);

   private static final SliderSetting BLOCKS_TO_EAGLE_LOW =
      new SliderSetting("BlocksToEagle Min", 0, 0, 10).withStep(1);
   private static final SliderSetting BLOCKS_TO_EAGLE_HIGH =
      new SliderSetting("BlocksToEagle Max", 0, 0, 10).withStep(1).minimumFrom(BLOCKS_TO_EAGLE_LOW);
   public static final MinMaxSetting BLOCKS_TO_EAGLE =
      new MinMaxSetting("BlocksToEagle", BLOCKS_TO_EAGLE_LOW, BLOCKS_TO_EAGLE_HIGH);

   private static final SliderSetting EDGE_DISTANCE_LOW =
      new SliderSetting("EdgeDistance Min", 0.01F, 0.01F, 1.3F);
   private static final SliderSetting EDGE_DISTANCE_HIGH =
      new SliderSetting("EdgeDistance Max", 0.05F, 0.01F, 1.3F).minimumFrom(EDGE_DISTANCE_LOW);
   public static final MinMaxSetting EDGE_DISTANCE =
      new MinMaxSetting("EdgeDistance", EDGE_DISTANCE_LOW, EDGE_DISTANCE_HIGH);

   public static final BooleanSetting ONLY_ON_GROUND = new BooleanSetting("OnlyOnGround", true);

   // LB RefreshableValue.current: sampled at init, re-rolled by refresh()
   private static int blocksToEagleCurrent = Math.round(BLOCKS_TO_EAGLE.sample());
   private static double edgeDistanceCurrent = EDGE_DISTANCE.sample();

   // Makes you sneak until first block placed, so with eagle enabled you won't fall off
   private static int placedBlocks = 0;

   /**
    * Priority 30 = LB {@code SAFETY_FEATURE} (−50), plan section 3. Registered from the
    * I2 lifecycle [!].
    */
   private final EventListener<MovementInputEvent> stateUpdateHandler = new EventListener<>() {

      @Override
      public int getPriority() {
         return 30;
      }

      @Override
      public void onEvent(MovementInputEvent event) {
         if (!isEnabled()) {
            return;
         }

         if (!event.isSneaking() && shouldEagle(new DirectionalInput(
            event.isForwardPressed(),
            event.isBackwardPressed(),
            event.isLeftPressed(),
            event.isRightPressed()
         ))) {
            event.setSneaking(true);
         }
      }
   };

   private ScaffoldEagleFeature() {
   }

   /**
    * Settings of this feature; registered by the scaffold module (plan item I1).
    */
   public static Setting<?>[] settings() {
      return new Setting<?>[]{ENABLED, BLOCKS_TO_EAGLE, EDGE_DISTANCE, ONLY_ON_GROUND};
   }

   public void registerListeners() {
      DimasikClient.getInstance().getEventBus().register(this);
   }

   public void unregisterListeners() {
      DimasikClient.getInstance().getEventBus().unregister(this);
   }

   public static boolean shouldEagle(DirectionalInput input) {
      if (ScaffoldDownFeature.shouldFallOffBlock()) {
         return false;
      }

      if (!MC.player.onGround() && ONLY_ON_GROUND.getValue()) {
         return false;
      }

      boolean shouldBeActive = !MC.player.getAbilities().flying && placedBlocks == 0;

      return shouldBeActive
         && ScaffoldMovementMath.isCloseToEdge(MC.player, input, edgeDistanceCurrent);
   }

   public static void onBlockPlacement() {
      if (!ENABLED.getValue()) {
         return;
      }

      placedBlocks++;

      if (placedBlocks > blocksToEagleCurrent) {
         placedBlocks = 0;
         blocksToEagleCurrent = Math.round(BLOCKS_TO_EAGLE.sample());
         edgeDistanceCurrent = EDGE_DISTANCE.sample();
      }
   }

   /**
    * LB gates the handler through {@code ToggleableValueGroup.running} (see F6 header).
    */
   private static boolean isEnabled() {
      return ENABLED.getValue()
         && ScaffoldModule.isTechniqueSelected(ScaffoldNormalTechnique.INSTANCE);
   }
}
