package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import sg.ec.ScriptMemberName;

@Mixin(
   targets = {"org/luaj/vm2/lib/jse/JavaClass"},
   remap = false
)
public class LuaJavaClassMemberNamesMixin {
   @Redirect(
      method = {"getMethod"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/lang/reflect/Method;getName()Ljava/lang/String;"
      )},
      remap = false
   )
   private String hmiStableMethodName(Method reflectedMethod) {
      ScriptMemberName alias = reflectedMethod.getAnnotation(ScriptMemberName.class);
      return alias != null && !alias.value().isEmpty() ? alias.value() : reflectedMethod.getName();
   }

   @Redirect(
      method = {"getField"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/lang/reflect/Field;getName()Ljava/lang/String;"
      )},
      remap = false
   )
   private String hmiStableFieldName(Field reflectedField) {
      ScriptMemberName alias = reflectedField.getAnnotation(ScriptMemberName.class);
      return alias != null && !alias.value().isEmpty() ? alias.value() : reflectedField.getName();
   }
}
