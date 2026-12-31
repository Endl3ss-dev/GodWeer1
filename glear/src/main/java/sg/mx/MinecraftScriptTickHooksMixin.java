package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Minecraft.class})
public abstract class MinecraftScriptTickHooksMixin {
   private static final String юш = new String("client:before_tick");
   private static final String юц = new String("client:after_tick");

   @Inject(
      method = {"tick"},
      at = {@At("HEAD")}
   )
   private void dimasik$scriptBeforeTick(CallbackInfo callback) {
      Object[] var10000 = new Object[]{System.currentTimeMillis()};
      Object unusedResult = null;
   }

   @Inject(
      method = {"tick"},
      at = {@At("RETURN")}
   )
   private void dimasik$scriptAfterTick(CallbackInfo callback) {
      Object[] var10000 = new Object[]{System.currentTimeMillis()};
      Object unusedResult = null;
   }
}
