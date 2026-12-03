package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Options;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin({Options.class})
public abstract class OptionsFovLimitMixin {
   @ModifyConstant(
      method = {"<init>"},
      constant = {@Constant(
         intValue = 110
      )},
      require = 1
   )
   private int replace110With150(int originalLimit) {
      return 150;
   }
}
