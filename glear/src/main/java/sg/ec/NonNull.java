package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Documented
@TypeQualifier
@Retention(RetentionPolicy.RUNTIME)
public @interface NonNull {
   Nullability when() default Nullability.ALWAYS;

   public static class Checker implements TypeQualifierValidator<NonNull> {
      public Nullability validate(NonNull annotation, Object value) {
         return value == null ? Nullability.NEVER : Nullability.ALWAYS;
      }
   }
}
