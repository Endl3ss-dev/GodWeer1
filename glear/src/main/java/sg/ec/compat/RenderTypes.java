package sg.ec.compat;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.minecraft.resources.ResourceLocation;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 net.minecraft.client.renderer.rendertype.RenderTypes.
 * Фабрики строят compat RenderType поверх ванильных core-шейдеров 1.21.4 (entity/glint/lines/...).
 */
public final class RenderTypes {
   private static final java.util.Map<String, RenderPipeline> PIPELINE_CACHE = new java.util.concurrent.ConcurrentHashMap<>();

   private RenderTypes() {
   }

   private static RenderPipeline cached(String key, java.util.function.Supplier<RenderPipeline> supplier) {
      return PIPELINE_CACHE.computeIfAbsent(key, ignored -> supplier.get());
   }

   private static RenderPipeline entityPipeline(boolean cutout, boolean translucent, boolean emissive, boolean noOverlay) {
      String key = "entity:" + cutout + ":" + translucent + ":" + emissive + ":" + noOverlay;
      return cached(key, () -> buildEntityPipeline(cutout, translucent, emissive, noOverlay));
   }

   private static RenderPipeline buildEntityPipeline(boolean cutout, boolean translucent, boolean emissive, boolean noOverlay) {
      RenderPipeline.Builder builder = RenderPipeline.builder(new RenderPipeline.Snippet[0])
          .withLocation("dimasik:pipeline/compat/entity_" + (cutout ? "cutout" : translucent ? "translucent" : "solid") + (emissive ? "_emissive" : ""))
          .withVertexShader("core/entity")
          .withFragmentShader("core/entity")
          .withVertexBinding(0, DefaultVertexFormat.NEW_ENTITY)
          .withPrimitiveTopology(PrimitiveTopology.QUADS)
          .withSampler("Sampler0")
          .withSampler("Sampler1")
          .withSampler("Sampler2")
          .withDepthStencilState(new DepthStencilState(CompareOp.LESS_THAN_OR_EQUAL, !translucent))
          .withCull(true);
      if (translucent) {
         builder.withBlend(BlendFunction.TRANSLUCENT);
      }
      if (cutout) {
         builder.withShaderDefine("ALPHA_CUTOUT", 0.1F);
      }
      if (emissive) {
         builder.withShaderDefine("EMISSIVE");
      }
      if (noOverlay) {
         builder.withShaderDefine("NO_OVERLAY");
      }
      return builder.build();
   }

   public static RenderType entityTranslucent(ResourceLocation texture) {
      return RenderType.create(
          "dimasik:rendertype/entity_translucent",
          RenderSetup.builder(entityPipeline(false, true, false, false)).withTexture("Sampler0", texture).createRenderSetup());
   }

   public static RenderType entityTranslucentEmissive(ResourceLocation texture) {
      return RenderType.create(
          "dimasik:rendertype/entity_translucent_emissive",
          RenderSetup.builder(entityPipeline(false, true, true, false)).withTexture("Sampler0", texture).createRenderSetup());
   }

   public static RenderType entityCutout(ResourceLocation texture) {
      return RenderType.create(
          "dimasik:rendertype/entity_cutout",
          RenderSetup.builder(entityPipeline(true, false, false, false)).withTexture("Sampler0", texture).createRenderSetup());
   }

   public static RenderType entityCutoutNoCull(ResourceLocation texture) {
      return RenderType.create(
          "dimasik:rendertype/entity_cutout_no_cull",
          RenderSetup.builder(entityPipeline(true, false, false, false)).withCull(false).withTexture("Sampler0", texture).createRenderSetup());
   }

   public static RenderType entitySolid(ResourceLocation texture) {
      return RenderType.create(
          "dimasik:rendertype/entity_solid",
          RenderSetup.builder(entityPipeline(false, false, false, false)).withTexture("Sampler0", texture).createRenderSetup());
   }

   public static RenderType entityNoOutline(ResourceLocation texture) {
      return entitySolid(texture);
   }

   public static RenderType breezeWind(ResourceLocation texture, float uScale, float vScale) {
      return entityTranslucent(texture);
   }

   private static RenderPipeline glintPipeline(String name) {
      return RenderPipeline.builder(new RenderPipeline.Snippet[0])
          .withLocation("dimasik:pipeline/compat/" + name)
          .withVertexShader("core/glint")
          .withFragmentShader("core/glint")
          .withVertexBinding(0, DefaultVertexFormat.POSITION_TEX)
          .withPrimitiveTopology(PrimitiveTopology.QUADS)
          .withSampler("Sampler0")
          .withBlend(BlendFunction.ADDITIVE)
          .withDepthStencilState(new DepthStencilState(CompareOp.LESS_THAN_OR_EQUAL, false))
          .withCull(false)
          .build();
   }

   public static RenderType glint() {
      return RenderType.create("dimasik:rendertype/glint", RenderSetup.builder(glintPipeline("glint")).createRenderSetup());
   }

   public static RenderType glintTranslucent() {
      return RenderType.create("dimasik:rendertype/glint_translucent", RenderSetup.builder(glintPipeline("glint_translucent")).createRenderSetup());
   }

   public static RenderType entityGlint() {
      return glint();
   }

   public static RenderType armorEntityGlint() {
      return glint();
   }

   public static RenderType lines() {
      RenderPipeline pipeline = RenderPipeline.builder(new RenderPipeline.Snippet[0])
          .withLocation("dimasik:pipeline/compat/lines")
          .withVertexShader("core/rendertype_lines")
          .withFragmentShader("core/rendertype_lines")
          .withVertexBinding(0, DefaultVertexFormat.POSITION_COLOR_NORMAL)
          .withPrimitiveTopology(PrimitiveTopology.LINES)
          .withBlend(BlendFunction.TRANSLUCENT)
          .withDepthStencilState(new DepthStencilState(CompareOp.LESS_THAN_OR_EQUAL, false))
          .withCull(false)
          .build();
      return RenderType.create("dimasik:rendertype/lines", RenderSetup.builder(pipeline).createRenderSetup());
   }

   public static RenderType beaconBeam(ResourceLocation texture, boolean translucent) {
      RenderPipeline pipeline = RenderPipeline.builder(new RenderPipeline.Snippet[0])
          .withLocation("dimasik:pipeline/compat/beacon_beam" + (translucent ? "_translucent" : "_opaque"))
          .withVertexShader("core/rendertype_beacon_beam")
          .withFragmentShader("core/rendertype_beacon_beam")
          .withVertexBinding(0, DefaultVertexFormat.BLOCK)
          .withPrimitiveTopology(PrimitiveTopology.QUADS)
          .withSampler("Sampler0")
          .withDepthStencilState(new DepthStencilState(CompareOp.LESS_THAN_OR_EQUAL, translucent))
          .withCull(false);
      if (translucent) {
         pipeline.withBlend(BlendFunction.TRANSLUCENT);
      }
      return RenderType.create(
          "dimasik:rendertype/beacon_beam" + (translucent ? "_translucent" : "_opaque"),
          RenderSetup.builder(pipeline).withTexture("Sampler0", texture).createRenderSetup());
   }

   public static RenderType outline(ResourceLocation texture) {
      RenderPipeline pipeline = RenderPipeline.builder(new RenderPipeline.Snippet[0])
          .withLocation("dimasik:pipeline/compat/outline")
          .withVertexShader("core/rendertype_outline")
          .withFragmentShader("core/rendertype_outline")
          .withVertexBinding(0, DefaultVertexFormat.POSITION_TEX_COLOR)
          .withPrimitiveTopology(PrimitiveTopology.QUADS)
          .withSampler("Sampler0")
          .withBlend(BlendFunction.TRANSLUCENT)
          .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false))
          .withCull(false)
          .build();
      return RenderType.create(
          "dimasik:rendertype/outline",
          RenderSetup.builder(pipeline).withTexture("Sampler0", texture).setOutline(RenderSetup.OutlineProperty.IS_OUTLINE).createRenderSetup());
   }

   public static RenderType debugQuads() {
      RenderPipeline pipeline = RenderPipeline.builder(new RenderPipeline.Snippet[0])
          .withLocation("dimasik:pipeline/compat/debug_quads")
          .withVertexShader("core/position_color")
          .withFragmentShader("core/position_color")
          .withVertexBinding(0, DefaultVertexFormat.POSITION_COLOR)
          .withPrimitiveTopology(PrimitiveTopology.QUADS)
          .withDepthStencilState(new DepthStencilState(CompareOp.LESS_THAN_OR_EQUAL, false))
          .withCull(false)
          .build();
      return RenderType.create("dimasik:rendertype/debug_quads", RenderSetup.builder(pipeline).createRenderSetup());
   }
}
