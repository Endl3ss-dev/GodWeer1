package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.pipeline.BindGroupLayout.Builder;
import com.mojang.blaze3d.shaders.UniformType;
import net.minecraft.client.renderer.BindGroupLayouts;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({BindGroupLayouts.class})
public class BindGroupLayoutsMixin {
   private static final String НоН = new String("ChunkSection");
   private static final String НоЩ = new String("DimasikCrystalWalls");

   @WrapOperation(
      method = {"<clinit>"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/pipeline/BindGroupLayout$Builder;withUniform(Ljava/lang/String;Lcom/mojang/blaze3d/shaders/UniformType;)Lcom/mojang/blaze3d/pipeline/BindGroupLayout$Builder;"
      )}
   )
   private static Builder dimasik$wallUniform(Builder var0, String var1, UniformType var2, Operation<Builder> var3) {
      Builder var4 = (Builder)var3.call(new Object[]{var0, var1, var2});
      if (var1.equals(НоН)) {
         var4.withUniform(НоЩ, UniformType.UNIFORM_BUFFER);
      }

      return var4;
   }
}
