package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import org.joml.Matrix4f;

public final class GlowBillboardGeometry {
   private static final String VERTEX_SHADER = new String("dead_chams");
   private static final String FRAGMENT_SHADER = new String("private_glow");
   private static final String SAMPLER = new String("Sampler0");

   public static RenderPipeline createPipeline(String location, CompareOp depthTest) {
      return RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(location)
         .withVertexShader(ResourceIdentifiers.core(VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(FRAGMENT_SHADER))
         .withDepthTest(depthTest)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.OVERLAY)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(SAMPLER)
         .build();
   }

   private GlowBillboardGeometry() {
   }

   public static void writeQuad(BufferBuilder buffer, Matrix4f matrix, float size, int color) {
      float halfSize = size / 2.0F;
      buffer.addVertex(matrix, -halfSize, halfSize, 0.0F).setUv(0.0F, 1.0F).setColor(color);
      buffer.addVertex(matrix, halfSize, halfSize, 0.0F).setUv(1.0F, 1.0F).setColor(color);
      buffer.addVertex(matrix, halfSize, -halfSize, 0.0F).setUv(1.0F, 0.0F).setColor(color);
      buffer.addVertex(matrix, -halfSize, -halfSize, 0.0F).setUv(0.0F, 0.0F).setColor(color);
   }
}
