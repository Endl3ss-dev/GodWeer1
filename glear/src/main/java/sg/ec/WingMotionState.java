package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.function.Consumer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;

public abstract class WingMotionState {
   static final int DEFAULT_DELAY_TICKS = 2;
   private final int delayTicks;
   private final Consumer<WingAnimator> animationCommand;
   private int ageTicks;

   protected WingMotionState restingState() {
      return new WingMotionState.Resting();
   }

   protected WingMotionState onGroundVerticalMotion(double movementY) {
      return this.restingState();
   }

   public final WingMotionState update(boolean airborne, double movementX, double movementY, double movementZ, Player player) {
      return this.ageTicks++ > this.delayTicks ? this.chooseNextState(airborne, movementX, movementY, movementZ, player) : this;
   }

   private WingMotionState chooseNextState(boolean airborne, double movementX, double movementY, double movementZ, Player player) {
      if (!airborne) {
         return movementY < 0.0 ? this.onGroundDescent(player) : this.onGroundVerticalMotion(movementY);
      } else {
         return movementY < 0.0 && player.getXRot() >= this.movementPitch(movementX, movementY, movementZ) ? this.divingState() : this.flappingState();
      }
   }

   protected WingMotionState(int delayTicks, Consumer<WingAnimator> animationCommand) {
      this.delayTicks = delayTicks;
      this.animationCommand = animationCommand;
   }

   public final void apply(WingAnimator animator) {
      this.animationCommand.accept(animator);
   }

   private float movementPitch(double movementX, double movementY, double movementZ) {
      return WingAnimationMath.radiansToDegrees((float)(-Math.atan2(movementY, Math.sqrt(movementX * movementX + movementZ * movementZ))));
   }

   protected WingMotionState fallingState() {
      return new WingMotionState.Falling();
   }

   protected WingMotionState onGroundDescent(Player player) {
      return this.fallingState();
   }

   protected WingMotionState(Consumer<WingAnimator> animationCommand) {
      this(2, animationCommand);
   }

   protected WingMotionState divingState() {
      return new WingMotionState.Diving();
   }

   protected WingMotionState fastFlappingState() {
      return new WingMotionState.FastFlapping();
   }

   protected WingMotionState flappingState() {
      return new WingMotionState.Flapping();
   }

   public static final class Diving extends WingMotionState {
      @Override
      protected WingMotionState divingState() {
         return this;
      }

      @Override
      protected WingMotionState flappingState() {
         return new WingMotionState.Flapping(6);
      }

      public Diving() {
         super(WingAnimator::dive);
      }
   }

   public static final class Falling extends WingMotionState {
      public Falling() {
         super(WingAnimator::fall);
      }

      @Override
      protected WingMotionState fallingState() {
         return this;
      }
   }

   public static final class FastFlapping extends WingMotionState {
      public FastFlapping() {
         super(WingAnimator::fastFlap);
      }

      @Override
      protected WingMotionState fastFlappingState() {
         return this;
      }
   }

   public static final class Flapping extends WingMotionState {
      public Flapping() {
         this(2);
      }

      @Override
      protected WingMotionState onGroundVerticalMotion(double movementY) {
         return movementY >= 0.0 ? this.divingState() : super.onGroundVerticalMotion(movementY);
      }

      public Flapping(int delayTicks) {
         super(delayTicks, WingAnimator::flap);
      }

      @Override
      protected WingMotionState flappingState() {
         return this;
      }
   }

   public static final class Resting extends WingMotionState {
      private static final double аБл = 0.25;

      @Override
      protected WingMotionState onGroundDescent(Player player) {
         BlockPos var2 = BlockPos.containing(player.getX(), player.getY() - 0.25, player.getZ());
         return player.level().getBlockState(var2).isAir() && player.level().getBlockState(var2.below()).isAir()
            ? super.onGroundDescent(player)
            : this.restingState();
      }

      @Override
      protected WingMotionState restingState() {
         return this;
      }

      public Resting() {
         super(WingAnimator::rest);
      }
   }
}
