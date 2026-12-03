package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.world.entity.HumanoidArm;

public class HandSwingEvent extends CancellableEvent implements Event {
   public final PoseStack poseStack;
   public final HumanoidArm arm;
   public final float swingProgress;

   public HandSwingEvent(PoseStack poseStack, HumanoidArm arm, float swingProgress) {
      this.poseStack = poseStack;
      this.arm = arm;
      this.swingProgress = swingProgress;
   }
}
