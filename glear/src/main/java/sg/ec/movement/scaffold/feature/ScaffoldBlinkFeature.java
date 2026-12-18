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
// Ported from LiquidBounce ScaffoldBlinkFeature.kt (87 lines), Kotlin -> Java 1:1.
// - Top-level ToggleableValueGroup gate: module enabled + group enabled (see G1 header).
// - LB Chronometer -> glear ElapsedTimer (hasElapsed/reset, same mapping as FakeLagModule);
//   LB `Chronometer()` starts with lastUpdate = 0, so the pulse timer is primed with
//   setStartMillis(0L) to keep the startup behaviour identical [!].
// - LB `intRange("Time", ...)` -> MinMaxSetting split (F7 precedent); suffix "ms" lost [!].
// - LB `multiEnumChoice("FlushOn")` defaults to an empty EnumSet (ValueGroup.kt:477),
//   canBeNone = true — matches glear MultiToggleSetting with nothing selected [!].
// - LB `ModuleScaffold.isTowering` -> forward-ref public static field (plan item I5) [!].
// - LB GameTickEvent is not involved; handler priority is default (0).
package sg.ec.movement.scaffold.feature;

import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import sg.ec.BlinkPacketEvent;
import sg.ec.BooleanSetting;
import sg.ec.DimasikClient;
import sg.ec.ElapsedTimer;
import sg.ec.EventListener;
import sg.ec.MinMaxSetting;
import sg.ec.MultiToggleSetting;
import sg.ec.Setting;
import sg.ec.SettingOption;
import sg.ec.SliderSetting;
import sg.ec.SliderValueType;
import sg.ec.movement.scaffold.ScaffoldModule;

import java.util.function.Predicate;

import static sg.ec.MinecraftAccess.MC;

/**
 * Blink feature: queues outgoing packets while the placement pulse is active
 * (fake-lag during scaffold), flushing on selected conditions.
 */
public final class ScaffoldBlinkFeature {

   public static final ScaffoldBlinkFeature INSTANCE = new ScaffoldBlinkFeature();

   public static final BooleanSetting ENABLED = new BooleanSetting("Blink", false);

   /**
    * LB {@code intRange("Time", 50..250, 0..3000, "ms")}; the "ms" suffix is lost [!].
    */
   private static final SliderSetting TIME_LOW =
      new SliderSetting("Time Min", 50.0F, 0.0F, 3000.0F)
         .withStep(1.0F)
         .withValueType(SliderValueType.INTEGER);

   private static final SliderSetting TIME_HIGH =
      new SliderSetting("Time Max", 250.0F, 0.0F, 3000.0F)
         .withStep(1.0F)
         .withValueType(SliderValueType.INTEGER)
         .minimumFrom(TIME_LOW);

   private static final MinMaxSetting TIME = new MinMaxSetting("Time", TIME_LOW, TIME_HIGH);

   /**
    * LB {@code multiEnumChoice<FlushOn>("FlushOn")} — default: nothing selected.
    */
   private static final MultiToggleSetting FLUSH_ON =
      new MultiToggleSetting("FlushOn", flushOnOptions());

   // Static: written from the static onBlockPlacement() (LB feature object is a
   // singleton, so its fields are effectively static here).
   private static long pulseTime = 0L;

   private final ElapsedTimer pulseTimer = new ElapsedTimer();

   private ScaffoldBlinkFeature() {
      // LB Chronometer() = lastUpdate 0L (see file header).
      pulseTimer.setStartMillis(0L);
   }

   /**
    * LB {@code fun onBlockPlacement()} — called by the scaffold module (plan item I5).
    */
   public static void onBlockPlacement() {
      pulseTime = Math.round(TIME.sample());
   }

   /**
    * LB handler on BlinkPacketEvent (default priority); registered from the I2 lifecycle [!].
    */
   private final EventListener<BlinkPacketEvent> fakeLagHandler = new EventListener<>() {

      @Override
      public void onEvent(BlinkPacketEvent event) {
         if (!isEnabled()) {
            return;
         }

         if (event.getOrigin() != BlinkPacketEvent.Origin.OUTGOING) {
            return;
         }

         if (pulseTimer.hasElapsed(pulseTime) || flushOnMatches(event.getPacket())) {
            pulseTimer.reset();
            return;
         }

         if (!MC.player.onGround() || !pulseTimer.hasElapsed(pulseTime)) {
            event.setAction(BlinkPacketEvent.Action.QUEUE);
         }
      }
   };

   /**
    * Settings of this feature; registered by the scaffold module (plan item I1).
    */
   public static Setting<?>[] settings() {
      return new Setting<?>[]{ENABLED, TIME, FLUSH_ON};
   }

   public void registerListeners() {
      DimasikClient.getInstance().getEventBus().register(this);
   }

   public void unregisterListeners() {
      DimasikClient.getInstance().getEventBus().unregister(this);
   }

   /**
    * LB {@code flushOn.matchesAny(packet)} (CollectionExtensions.kt:49).
    */
   private static boolean flushOnMatches(Packet<?> packet) {
      for (FlushOn flushOn : FlushOn.values()) {
         if (FLUSH_ON.isSelected(flushOn.getTag()) && flushOn.test(packet)) {
            return true;
         }
      }

      return false;
   }

   /**
    * LB {@code ToggleableValueGroup.running} for a top-level group (see G1 header).
    */
   private static boolean isEnabled() {
      return ENABLED.getValue()
         && ScaffoldModule.INSTANCE.isEnabled();
   }

   /**
    * LB {@code private enum class FlushOn(tag, cond) : Tagged, Predicate<Packet<?>?>}.
    */
   private enum FlushOn implements Predicate<Packet<?>> {

      PLACE("Place", packet -> packet instanceof ServerboundUseItemOnPacket),
      TOWERING("Towering", packet -> ScaffoldModule.isTowering),
      SNEAKING("Sneaking", packet -> MC.player.isShiftKeyDown()),
      NOT_SNEAKING("NotSneaking", packet -> !MC.player.isShiftKeyDown()),
      ON_GROUND("OnGround", packet -> MC.player.onGround()),
      IN_AIR("InAir", packet -> !MC.player.onGround());

      private final String tag;
      private final Predicate<Packet<?>> cond;

      FlushOn(String tag, Predicate<Packet<?>> cond) {
         this.tag = tag;
         this.cond = cond;
      }

      public String getTag() {
         return tag;
      }

      @Override
      public boolean test(Packet<?> packet) {
         return cond.test(packet);
      }
   }

   private static SettingOption[] flushOnOptions() {
      FlushOn[] values = FlushOn.values();
      SettingOption[] options = new SettingOption[values.length];

      for (int i = 0; i < values.length; i++) {
         // LB default: multiEnumChoice("FlushOn") -> empty EnumSet.
         options[i] = new SettingOption(values[i].getTag(), false);
      }

      return options;
   }
}
