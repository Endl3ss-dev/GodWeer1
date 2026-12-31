package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.InteractionHand;

public interface LivingHandAnimationState {
   float hMI5_0$getMainHandSwingProgress(float var1);

   void hMI5_0$resetMainHandSwing(boolean var1);

   boolean hMI5_0$getMHandEvent();

   boolean hMI5_0$getMInteract();

   int hMI5_0$getSwingCount();

   boolean hMI5_0$getOHandEvent();

   InteractionHand dimasik$getSwingingArm();

   boolean hMI5_0$getBlockBreak();

   float dimasik_26_2_main$getFixedMaxHp();

   boolean hMI5_0$getOInteract();

   float hMI5_0$getOffHandSwingProgress(float var1);

   void hMI5_0$resetOffHandSwing(boolean var1);
}
