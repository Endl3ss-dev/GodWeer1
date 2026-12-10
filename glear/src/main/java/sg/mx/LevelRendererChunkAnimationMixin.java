package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher.RenderSection;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;
import sg.ec.render.BetterMinecraftModule;
import sg.ec.DimasikClient;
import sg.ec.MixinModConditions;

@MixinModConditions({"!sodium"})
@Mixin({LevelRenderer.class})
public class LevelRendererChunkAnimationMixin {
   private static final double Ныэ = 1.0E-12;

   @ModifyArgs(
      method = {"prepareChunkRenders"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/DynamicUniforms$ChunkSectionInfo;<init>(Lorg/joml/Matrix4fc;IIIFII)V"
      )}
   )
   private void animateSection(Args arguments, @Local RenderSection section) {
      // Проверка стоит здесь, а не только внутри: метод вызывается на каждую секцию кадра,
      // и без раннего выхода выключенный модуль всё равно платил за вход и очистку карты.
      BetterMinecraftModule animationModule = module();
      if (animationModule != null && animationModule.isEnabled() && animationModule.chunkAnimationSetting.getValue()) {
         Vec3 offset = animationModule.field_417__aRPclqLaEPv3NXl9_4ido7n.method_32(section, animationModule);
         if (offset.lengthSqr() > 1.0E-12) {
            Matrix4fc matrix = (Matrix4fc)arguments.get(0);
            arguments.set(0, new Matrix4f(matrix).translate((float)offset.x, (float)offset.y, (float)offset.z));
         }
      }
   }

   @Unique
   private static BetterMinecraftModule module() {
      DimasikClient client = DimasikClient.getInstance();
      return client != null && client.getManagers() != null && client.getManagers().getModules() != null
         ? client.getManagers().getModules().getBetterMinecraft()
         : null;
   }
}
