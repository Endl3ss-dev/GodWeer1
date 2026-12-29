package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import sg.ec.compat.BlendFunction;
import sg.ec.compat.RenderPipeline;
import sg.ec.compat.BlendFactor;
import sg.ec.compat.CompareOp;
import java.util.function.Function;
import sg.ec.compat.RenderPipelinesCompat;
import sg.ec.compat.RenderSetup;
import sg.ec.compat.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.Util;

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
   private static final Function<ResourceLocation, RenderType> types = Util.memoize(
      var0 -> RenderType.create(RENDER_TYPE_NAME, RenderSetup.builder(pipeline).withTexture(SAMPLER_NAME, var0).createRenderSetup())
   );

   public static RenderType get(ResourceLocation texture) {
      return types.apply(texture);
   }
}
