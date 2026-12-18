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
// Ported from LiquidBounce ScaffoldTellyFeature.kt (94 lines), Kotlin -> Java 1:1.
// LB GameTickEvent -> glear PlayerTickEvent (A-stage precedent, ScaffoldSilentSlot) [!].
// LB RotationManager.currentRotation == null maps to "no active rotation strategy"
// (RotationRequestManager.getActiveStrategy(), the old glear scaffold idiom) [!].
// Handler gating = ToggleableValueGroup.running reproduced by isEnabled() (F6 header) [!];
// forward references: ScaffoldModule.blockCount (I5), ScaffoldModule.isTowering (I5) [!].
// The LB int-suffix "ticks" is dropped (no glear equivalent) [!].
package sg.ec.movement.scaffold.technique.normal;

import sg.ec.BooleanSetting;
import sg.ec.DimasikClient;
import sg.ec.EventListener;
import sg.ec.MinMaxSetting;
import sg.ec.MovementInputEvent;
import sg.ec.ModeSetting;
import sg.ec.PlayerAfterJumpEvent;
import sg.ec.PlayerTickEvent;
import sg.ec.Setting;
import sg.ec.SettingOption;
import sg.ec.SliderSetting;
import sg.ec.SliderValueType;
import sg.ec.movement.ScaffoldMovementMath;
import sg.ec.movement.scaffold.ScaffoldModule;
import sg.ec.movement.scaffold.technique.ScaffoldNormalTechnique;

import static sg.ec.MinecraftAccess.MC;

/**
 * Telly feature: the player jumps while moving for a faster scaffold.
 *
 * <p>Depending on the SameY setting, we might scaffold upwards.</p>
 */
public final class ScaffoldTellyFeature {

   public static final ScaffoldTellyFeature INSTANCE = new ScaffoldTellyFeature();

   public static final BooleanSetting ENABLED = new BooleanSetting("Telly", false);

   public static final ModeSetting RESET_MODE =
      new ModeSetting("ResetMode", Mode.RESET.ordinal(), modeOptions());

   public static final SliderSetting STRAIGHT =
      new SliderSetting("Straight", 0.0F, 0.0F, 5.0F)
         .withStep(1.0F)
         .withValueType(SliderValueType.INTEGER);

   private static final SliderSetting JUMP_LOW = new SliderSetting("Jump Min", 0, 0, 10).withStep(1);
   private static final SliderSetting JUMP_HIGH =
      new SliderSetting("Jump Max", 0, 0, 10).withStep(1).minimumFrom(JUMP_LOW);
   public static final MinMaxSetting JUMP = new MinMaxSetting("Jump", JUMP_LOW, JUMP_HIGH);

   public static final BooleanSetting AIM_ON_TOWER = new BooleanSetting("AimOnTower", true);

   private static int ticksUntilJump = 0;
   private static int jumpTicks = Math.round(JUMP.sample());

   public enum Mode {
      REVERSE("Reverse"),
      RESET("Reset");

      private final String tag;

      Mode(String tag) {
         this.tag = tag;
      }

      public String getTag() {
         return this.tag;
      }
   }

   /**
    * Priority 0 (LB default handler priority). Registered from the I2 lifecycle [!].
    */
   private final EventListener<PlayerTickEvent> gameHandler = new EventListener<>() {

      @Override
      public void onEvent(PlayerTickEvent event) {
         if (!isEnabled()) {
            return;
         }

         if (MC.player.onGround()) {
            ticksUntilJump++;
         }
      }
   };

   private final EventListener<MovementInputEvent> movementInputHandler = new EventListener<>() {

      @Override
      public void onEvent(MovementInputEvent event) {
         if (!isEnabled()) {
            return;
         }

         if (!ScaffoldMovementMath.moving(MC.player)
            || ScaffoldModule.blockCount <= 0
            || !MC.player.onGround()) {
            return;
         }

         boolean isStraight = isRotationInactive() || STRAIGHT.getValue().intValue() == 0;

         switch (getResetMode()) {
            case REVERSE -> event.setJumping(true);
            case RESET -> {
               if (isStraight && ticksUntilJump >= jumpTicks) {
                  event.setJumping(true);
               }
            }
         }
      }
   };

   private final EventListener<PlayerAfterJumpEvent> afterJumpHandler = new EventListener<>() {

      @Override
      public void onEvent(PlayerAfterJumpEvent event) {
         if (!isEnabled()) {
            return;
         }

         ticksUntilJump = 0;
         jumpTicks = Math.round(JUMP.sample());
      }
   };

   private ScaffoldTellyFeature() {
   }

   /**
    * Settings of this feature; registered by the scaffold module (plan item I1).
    */
   public static Setting<?>[] settings() {
      return new Setting<?>[]{ENABLED, RESET_MODE, STRAIGHT, JUMP, AIM_ON_TOWER};
   }

   public void registerListeners() {
      DimasikClient.getInstance().getEventBus().register(this);
   }

   public void unregisterListeners() {
      DimasikClient.getInstance().getEventBus().unregister(this);
   }

   /**
    * LB {@code doNotAim} does not include {@code enabled} itself — F2 checks it
    * alongside (exactly as LB does).
    */
   public static boolean doNotAim() {
      return ScaffoldMovementMath.getAirTicks() <= STRAIGHT.getValue().intValue()
         && ticksUntilJump >= jumpTicks
         && !(ScaffoldModule.isTowering && AIM_ON_TOWER.getValue());
   }

   /** New val to determine if the player is telly bridging */
   public static boolean isTellyBridging() {
      return ticksUntilJump >= jumpTicks
         && ScaffoldMovementMath.moving(MC.player)
         && ENABLED.getValue();
   }

   public static Mode getResetMode() {
      String selected = RESET_MODE.getSelectedOption().getName();

      for (Mode mode : Mode.values()) {
         if (mode.getTag().equals(selected)) {
            return mode;
         }
      }

      return Mode.RESET;
   }

   /**
    * LB {@code RotationManager.currentRotation == null}: no rotation is currently being
    * managed (plan mapping to {@code RotationRequestManager.getActiveStrategy()}) [!].
    */
   private static boolean isRotationInactive() {
      return DimasikClient.getInstance().getManagers().getRotationRequests()
         .getActiveStrategy() == null;
   }

   /**
    * LB gates the handlers through {@code ToggleableValueGroup.running} (see F6 header).
    */
   private static boolean isEnabled() {
      return ENABLED.getValue()
         && ScaffoldModule.isTechniqueSelected(ScaffoldNormalTechnique.INSTANCE);
   }

   private static SettingOption[] modeOptions() {
      Mode[] modes = Mode.values();
      SettingOption[] options = new SettingOption[modes.length];

      for (int i = 0; i < modes.length; i++) {
         options[i] = new SettingOption(modes[i].getTag());
      }

      return options;
   }
}
