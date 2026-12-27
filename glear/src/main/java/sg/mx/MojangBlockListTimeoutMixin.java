package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import java.net.URLConnection;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(
   targets = {"com.mojang.patchy.MojangBlockListSupplier"},
   remap = false
)
public abstract class MojangBlockListTimeoutMixin {
   @ModifyExpressionValue(
      method = {"createBlockList()Ljava/util/function/Predicate;"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/net/URL;openConnection()Ljava/net/URLConnection;"
      )},
      remap = false
   )
   private URLConnection dimasik$boundBlockListTimeouts(URLConnection connection) {
      connection.setConnectTimeout(2000);
      connection.setReadTimeout(2000);
      return connection;
   }
}
