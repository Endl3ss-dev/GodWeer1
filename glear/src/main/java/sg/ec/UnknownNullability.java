package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@NonNull(
   when = Nullability.UNKNOWN
)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@TypeQualifierNickname
public @interface UnknownNullability {
}
