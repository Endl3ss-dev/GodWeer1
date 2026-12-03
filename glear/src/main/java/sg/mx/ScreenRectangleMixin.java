package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import org.joml.Matrix3x2fc;
import org.spongepowered.asm.mixin.Mixin;
import sg.ec.ScreenRectangleTransform;

@Mixin({ScreenRectangle.class})
public class ScreenRectangleMixin {
   @WrapMethod(
      method = {"transformMaxBounds"}
   )
   private ScreenRectangle transformMaxBounds(Matrix3x2fc var1, Operation<ScreenRectangle> var2) {
      return ScreenRectangleTransform.transform((ScreenRectangle)(Object)this, var1);
   }
}
