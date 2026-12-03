package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.entity.player.Player;

public final class WingAnimationController {
   private final WingType type;
   private final WingAnimator animator;
   private WingMotionState motionState;
   private int lastPlayerTick = Integer.MIN_VALUE;
   private static final int сФп = Integer.MIN_VALUE;

   public void tick(Player player) {
      if (player.tickCount != this.lastPlayerTick) {
         this.lastPlayerTick = player.tickCount;
         this.animator.tick();
         double var2 = player.getX() - player.xo;
         double sx = player.getY() - player.yo;
         double sxx = player.getZ() - player.zo;
         WingMotionState sxxx = this.motionState.update(!player.onGround(), var2, sx, sxx, player);
         if (sxxx != this.motionState) {
            sxxx.apply(this.animator);
            this.motionState = sxxx;
         }
      }
   }

   public WingAnimator getAnimator() {
      return this.animator;
   }

   public WingAnimationController(WingType type) {
      this.type = type;
      this.animator = type.createAnimator();
      this.motionState = new WingMotionState.Resting();
   }

   public WingType getType() {
      return this.type;
   }
}
