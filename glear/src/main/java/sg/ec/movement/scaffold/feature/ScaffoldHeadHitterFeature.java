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
// Ported from LiquidBounce ScaffoldHeadHitterFeature.kt (46 lines), Kotlin -> Java 1:1.
// - Technique-scoped group (parent = ScaffoldNormalTechnique): isEnabled() gate as in F6.
// - LB GameTickEvent -> glear PlayerTickEvent (plan A precedent), default priority.
// - LB `intRange("JumpDelay", 0..0, 0..20, "ticks")` -> MinMaxSetting split (F7
//   precedent); suffix "ticks" lost [!]; default low = high = 0 (sample() -> 0).
// - LB `player.moving` -> ScaffoldMovementMath.moving (ported in A4) [!].
// - LB `BlockPos.collisionShape` (BlockExtensions.kt:180, state.getCollisionShape(world,
//   pos) ?: Shapes.empty()) -> direct state.getCollisionShape(level, pos); outside the
//   world getBlockState returns VOID_AIR whose shape is empty (verified in G4), so the
//   null branch of LB is unreachable here [!].
package sg.ec.movement.scaffold.feature;

import net.minecraft.core.BlockPos;
import sg.ec.BooleanSetting;
import sg.ec.DimasikClient;
import sg.ec.EventListener;
import sg.ec.MinMaxSetting;
import sg.ec.PlayerTickEvent;
import sg.ec.Setting;
import sg.ec.SliderSetting;
import sg.ec.SliderValueType;
import sg.ec.movement.ScaffoldMovementMath;
import sg.ec.movement.scaffold.ScaffoldModule;
import sg.ec.movement.scaffold.technique.ScaffoldNormalTechnique;

import static sg.ec.MinecraftAccess.MC;

/**
 * HeadHitter feature: jumps into the block above the player's head when moving
 * against a low ceiling (ceiling-cap scaffold).
 */
public final class ScaffoldHeadHitterFeature {

   public static final ScaffoldHeadHitterFeature INSTANCE = new ScaffoldHeadHitterFeature();

   public static final BooleanSetting ENABLED = new BooleanSetting("HeadHitter", false);

   /**
    * LB {@code intRange("JumpDelay", 0..0, 0..20, "ticks")}; the "ticks" suffix is lost [!].
    */
   private static final SliderSetting JUMP_DELAY_LOW =
      new SliderSetting("JumpDelay Min", 0.0F, 0.0F, 20.0F)
         .withStep(1.0F)
         .withValueType(SliderValueType.INTEGER);

   private static final SliderSetting JUMP_DELAY_HIGH =
      new SliderSetting("JumpDelay Max", 0.0F, 0.0F, 20.0F)
         .withStep(1.0F)
         .withValueType(SliderValueType.INTEGER)
         .minimumFrom(JUMP_DELAY_LOW);

   private static final MinMaxSetting JUMP_DELAY =
      new MinMaxSetting("JumpDelay", JUMP_DELAY_LOW, JUMP_DELAY_HIGH);

   private int jumpCooldown = 0;

   /**
    * LB handler on GameTickEvent (default priority); registered from the I2 lifecycle [!].
    */
   private final EventListener<PlayerTickEvent> repeatable = new EventListener<>() {

      @Override
      public void onEvent(PlayerTickEvent event) {
         if (!isEnabled()) {
            return;
         }

         if (jumpCooldown > 0) {
            jumpCooldown--;
            return;
         }

         if (canHeadHit() && ScaffoldMovementMath.moving(MC.player)) {
            jumpCooldown = Math.round(JUMP_DELAY.sample());
            MC.player.jumpFromGround();
         }
      }
   };

   private ScaffoldHeadHitterFeature() {
   }

   /**
    * Settings of this feature; registered by the scaffold module (plan item I1).
    */
   public static Setting<?>[] settings() {
      return new Setting<?>[]{ENABLED, JUMP_DELAY};
   }

   public void registerListeners() {
      DimasikClient.getInstance().getEventBus().register(this);
   }

   public void unregisterListeners() {
      DimasikClient.getInstance().getEventBus().unregister(this);
   }

   /**
    * LB {@code private fun canHeadHit()} — a solid collision shape above the head,
    * on the ground.
    */
   private static boolean canHeadHit() {
      final BlockPos above = MC.player.blockPosition().above(2);
      return !MC.level.getBlockState(above).getCollisionShape(MC.level, above).isEmpty()
         && MC.player.onGround();
   }

   /**
    * LB {@code ToggleableValueGroup.running} for a technique-scoped group (F6 header).
    */
   private static boolean isEnabled() {
      return ENABLED.getValue()
         && ScaffoldModule.isTechniqueSelected(ScaffoldNormalTechnique.INSTANCE);
   }
}
