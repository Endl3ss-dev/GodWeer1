package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import sg.ec.compat.PrimitiveTopology;
import sg.ec.compat.BlendFunction;
import sg.ec.compat.RenderPipeline;
import sg.ec.compat.CompareOp;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import sg.ec.compat.RenderSetup;
import sg.ec.compat.RenderType;
import net.minecraft.resources.ResourceLocation;
import sg.mx.RenderPipelinesAccessor;
import sg.mx.RenderTypeAccessor;

public final class XrayRenderTypes {
   private static final String хКи = new String("dimasik");
   private static final String хКе = new String("pipeline/xray_lines");
   private static final String хКМ = new String("dimasik_xray_lines");
   private static final String хКч = new String("dimasik");
   private static final String хКп = new String("pipeline/xray_quads");
   private static final String хКЫ = new String("dimasik_xray_quads");
   public static final RenderPipeline LINES_PIPELINE = RenderPipelinesAccessor.register(
      RenderPipelineBuilder.create(RenderPipelinesAccessor.getPositionColorSnippet())
         .withLocation(ResourceLocation.fromNamespaceAndPath(хКи, хКе))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION_COLOR, PrimitiveTopology.DEBUG_LINES)
         .build()
   );
   public static final RenderType LINES = RenderTypeAccessor.create(хКМ, RenderSetup.builder(LINES_PIPELINE).createRenderSetup());
   public static final RenderPipeline QUADS_PIPELINE = RenderPipelinesAccessor.register(
      RenderPipelineBuilder.create(RenderPipelinesAccessor.getPositionColorSnippet())
         .withLocation(ResourceLocation.fromNamespaceAndPath(хКч, хКп))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_COLOR, PrimitiveTopology.QUADS)
         .build()
   );
   public static final RenderType QUADS = RenderTypeAccessor.create(хКЫ, RenderSetup.builder(QUADS_PIPELINE).createRenderSetup());

   private XrayRenderTypes() {
   }
}
