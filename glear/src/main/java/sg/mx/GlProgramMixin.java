package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.opengl.GlProgram;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({GlProgram.class})
public class GlProgramMixin {
   @Unique
   private static boolean dimasik$warnedNullUniform;
   private static final String аПК = new String("[Dimasik] Skipping a shader uniform block with a null name; the affected shader effect may be unavailable.");

   @WrapOperation(
      method = {"setupBindGroupLayouts"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/opengl/GL33C;glGetUniformBlockIndex(ILjava/lang/CharSequence;)I"
      )}
   )
   private int dimasik$skipNullUniformName(int var1, CharSequence var2, Operation<Integer> var3) {
      if (var2 != null) {
         return (Integer)var3.call(new Object[]{var1, var2});
      } else {
         if (!dimasik$warnedNullUniform) {
            dimasik$warnedNullUniform = true;
            System.err.println(аПК);
         }

         return -1;
      }
   }
}
