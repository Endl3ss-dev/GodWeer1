package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.lang.annotation.Annotation;

public interface TypeQualifierValidator<A extends Annotation> {
   @NonNull
   Nullability validate(@NonNull A var1, Object var2);
}
