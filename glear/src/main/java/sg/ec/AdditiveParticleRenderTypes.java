package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.BlendFactor;
import com.mojang.blaze3d.platform.CompareOp;
import java.util.function.Function;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;

public class AdditiveParticleRenderTypes {
   private static final String RENDER_TYPE_NAME = new String("fire_screen_effect");
   private static final String SAMPLER_NAME = new String("Sampler0");
   private static final String PIPELINE_LOCATION = new String("pipeline/additive_particle_effect");
   static BlendFunction blend = new BlendFunction(BlendFactor.SRC_ALPHA, BlendFactor.ONE);
   static RenderPipeline pipeline = RenderPipelines.register(
      RenderPipelineBuilder.create(RenderPipelines.GUI_TEXTURED_SNIPPET)
         .withLocation(PIPELINE_LOCATION)
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withBlend(blend)
         .build()
   );
   private static final Function<Identifier, RenderType> types = Util.memoize(
      var0 -> RenderType.create(RENDER_TYPE_NAME, RenderSetup.builder(pipeline).withTexture(SAMPLER_NAME, var0).createRenderSetup())
   );

   public static RenderType get(Identifier texture) {
      return types.apply(texture);
   }
}
