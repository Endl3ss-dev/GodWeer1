package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import sg.ec.ItemHandAnimationState;

@Mixin({ItemStack.class})
public class ItemStackHandAnimationStateMixin implements ItemHandAnimationState {
   @Unique
   private int transform = -1;
   @Unique
   private int swingSpeed = 10;
   @Unique
   private int shouldRenderAsBlock = -1;

   @Override
   public void hMI5_0$setTransform(boolean enabled) {
      this.transform = enabled ? 1 : 0;
   }

   @Override
   public void hMI5_0$setTransform(int transformMode) {
      this.transform = transformMode;
   }

   @Override
   public int hMI5_0$getTransform() {
      return this.transform;
   }

   @Override
   public void hMI5_0$setSwingSpeed(int ticks) {
      this.swingSpeed = ticks;
   }

   @Override
   public int hMI5_0$getSwingSpeed() {
      return this.swingSpeed;
   }

   @Override
   public void hMI5_0$setRenderAsBlock(boolean renderAsBlock) {
      this.shouldRenderAsBlock = renderAsBlock ? 1 : 0;
   }

   @Override
   public int hMI5_0$getRenderAsBlock() {
      return 0;
   }
}
