package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.lang.reflect.Method;
import java.util.Map;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.ScriptMemberName;

@Mixin(
   targets = {"org/luaj/vm2/lib/jse/JavaMethod"},
   remap = false
)
public class LuaJavaMethodResultFilterMixin {
   @Shadow(
      remap = false
   )
   @Final
   private Method method;
   @Shadow(
      remap = false
   )
   @Final
   private static Map methods;
   private static final String сда = new String("getOrDefault");
   private static final String сдс = new String("put");
   private static final String сдх = new String("HMI Lua safety layer loaded!");

   @Inject(
      method = {"invokeMethod"},
      at = {@At("RETURN")},
      cancellable = true,
      remap = false
   )
   private void hmiIsSafe(Object instance, Varargs arguments, CallbackInfoReturnable<LuaValue> result) {
      if (!this.method.isAnnotationPresent(ScriptMemberName.class) && !this.method.getName().equals(сда) && !this.method.getName().equals(сдс)) {
         result.setReturnValue(LuaValue.NIL);
      }
   }

   static {
      System.out.println(сдх);
   }
}
