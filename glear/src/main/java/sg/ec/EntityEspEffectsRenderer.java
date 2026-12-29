package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import sg.ec.compat.GpuFormat;
import sg.ec.compat.IndexType;
import sg.ec.compat.PrimitiveTopology;
import sg.ec.compat.GpuBuffer;
import sg.ec.compat.Std140Builder;
import sg.ec.compat.BlendFunction;
import sg.ec.compat.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import sg.ec.compat.BlendFactor;
import sg.ec.compat.CompareOp;
import sg.ec.compat.UniformType;
import sg.ec.compat.CommandEncoder;
import sg.ec.compat.RenderPass;
import sg.ec.compat.RenderSystem;
import sg.ec.compat.ScissorState;
import sg.ec.compat.FilterMode;
import sg.ec.compat.GpuTextureView;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import sg.ec.compat.PreparedRenderType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;
import sg.mx.RenderPipelinesAccessor;

public final class EntityEspEffectsRenderer implements AutoCloseable, MinecraftAccess {
   private static final double Зэ = 22500.0;
   private static final int ае = 0;
   private static final int аМ = 0;
   private static final int ач = 0;
   private static final int ап = 0;
   private static final int аЫ = 0;
   private static final int а诶 = 0;
   private static final int аБ = 0;
   private static final int а西 = 0;
   private static final int аК = 0;
   private static final float а5 = 0.0F;
   private static final String хал = new String("hands_fullscreen");
   private static final String хаД = new String("InSampler");
   private static final String хаШ = new String("entityEspSurface");
   private static final String хаР = new String("DynamicTransforms");
   private static final String хаз = new String("EspSurfaceAnchors");
   private static final String хар = new String("entityEspGlowSurface");
   private static final String хаГ = new String("entityEspGlowSurface");
   private static final String хат = new String("DynamicTransforms");
   private static final String хаА = new String("EspGlowSurface");
   private static final String хаг = new String("entityEspSurfaceAnchors");
   private static final double хаЖ = 0.5;
   private static final double хаЭ = 0.5;
   private static final int хаЙ = -16777216;
   private static final String хаФ = new String("entity-esp-preview-surface");
   private static final String хаЮ = new String("entityEspPreviewSurface");
   private static final String хаъ = new String("PreviewSurface");
   private final Function<Entity, EntityEspCategorySettings> settingsResolver;
   private final Supplier<? extends Collection<EntityEspCategorySettings>> categoriesSupplier;
   private final List<EntityEspCategorySettings> categories;
   private final boolean[] activeCategories;
   private final int[] glowBucketMasks;
   private final float[][][] glowBounds;
   private Matrix4f viewProjection;
   private float projectionScale;
   private final Vector4f projectionScratch = new Vector4f();
   private TextureTarget categoryGlowTarget;
   private TextureTarget categoryMaskTarget;
   private GpuBuffer categoryMaskUniforms;
   private TextureTarget modelBlurHorizontalTarget;
   private TextureTarget modelBlurVerticalTarget;
   private final TextureTarget[][] glowPyramids = new TextureTarget[2][3];
   private final TextureTarget[][] glowScratchTargets = new TextureTarget[2][3];
   private GpuBuffer glowHorizontalUniforms;
   private GpuBuffer glowVerticalUniforms;
   private int cachedGlowWidth = -1;
   private int cachedGlowHeight = -1;
   private float cachedGlowSigma = Float.NaN;
   private TextureTarget previewMaskTarget;
   private TextureTarget previewOutputTarget;
   private TextureTarget previewSurfaceTarget;
   private GpuBuffer previewSurfaceUniforms;
   private boolean hasPreviewSurface;
   private GpuBuffer modelBlurHorizontalUniforms;
   private GpuBuffer modelBlurVerticalUniforms;
   private GpuBuffer glowUniforms;
   private GpuBuffer outlineUniforms;
   private GpuBuffer fillUniforms;
   private TextureTarget worldSurfaceTarget;
   private boolean hasWorldSurface;
   private TextureTarget sceneGlowTarget;
   private boolean sceneGlowNeedsClear = true;
   private final double[][] surfaceAnchors = new double[64][4];
   private int surfaceAnchorCount;
   private GpuBuffer surfaceAnchorUniforms;
   private TextureTarget worldGlowSurfaceTarget;
   private GpuBuffer worldGlowSurfaceUniforms;
   private boolean hasWorldGlowSurface;
   private boolean needsSurfaceGlow;
   private static final String хаЛ = new String("DepthSampler");
   private boolean frameInitialized;
   private boolean frameHasEntities;
   private boolean needsFillSurface;
   private final long animationStartTime = System.nanoTime();
   private final ByteBuffer cachedGlowUniforms = ByteBuffer.allocate(144).limit(0);
   private int cachedModelBlurWidth = -1;
   private int cachedModelBlurHeight = -1;
   private float cachedModelBlurRadius = Float.NaN;
   private int cachedOutlineWidth = -1;
   private int cachedOutlineHeight = -1;
   private float cachedOutlineSize = Float.NaN;
   private static final String хаO = new String("MaskSampler");
   private static final String хаТ = new String("InSampler");
   private static final float хаЧ = 255.0F;
   private static final float хав = 255.0F;
   private static final float хаж = 255.0F;
   private static final float хащ = 255.0F;
   private static final String ха7 = new String("InSampler");
   private static final String хаl = new String("PreviewMask");
   private static final double хао = 22500.0;
   private static final int хаЪ = -16711939;
   private static final float хай = 0.1F;
   private static final float хаЯ = 0.5F;
   private static final float хаЦ = 0.05F;
   private static final float ха4 = 0.03125F;
   private static final float хая = 0.75F;
   private static final float ха5 = 0.25F;
   private static final float хаэ = 1.25F;
   private static final float ха2 = 0.05F;
   private static final float ха6 = 0.5F;
   private static final float ха8 = 0.5F;
   private static final float хаю = 0.5F;
   private static final float хам = 0.5F;
   private static final double хаь = 2.0;
   private static final double хаи = 50.0;
   private static final String хае = new String("entity-esp-category-mask");
   private static final String хаМ = new String("entityEspCategoryMask");
   private static final String хач = new String("InSampler");
   private static final String хап = new String("CategoryMask");
   private static final float хаЫ = 0.002F;
   private static final float ха诶 = 8.0F;
   private static final String хаБ = new String("entityEspModelFillUniforms");
   private static final long ха西 = 120000L;
   private static final float хаК = 1000.0F;
   private static final String ха弟 = new String("MaskSampler");
   private static final String хаО = new String("SceneSampler");
   private static final String хаВ = new String("SurfaceSampler");
   private static final String хаЬ = new String("EspChamsFill");
   private static final String хаУ = new String("entityEspSceneGlow");
   private static final String хаб = new String("InSampler");
   private static final float хаС = 25.0F;
   private static final float хад = 6.0F;
   private static final float хаИ = 12.0F;
   private static final String ха9 = new String("InSampler");
   private static final float хак = 0.01F;
   private static final float ха3 = 25.0F;
   private static final float ха衣 = 18.0F;
   private static final float хаХ = 45.0F;
   private static final float ха1 = 9.0F;
   private static final float хан = 0.2025F;
   private static final float ха_ = 1.0E-4F;
   private static final float ха0 = 0.81F;
   private static final String хау = new String("MaskSampler");
   private static final String хаI = new String("RadiusSampler");
   private static final String хаы = new String("SurfaceSampler");
   private static final String хаш = new String("EspOuterGlow");
   private static final String хац = new String("BloomSampler");
   private static final String хсЕ = new String("MaskSampler");
   private static final String хсЗ = new String("EspOuterGlow");
   private static final String хсН = new String("entity-esp-filtered-glow");
   private static final String хсЩ = new String("InSampler");
   private static final String хса = new String("GlowBlur");
   private static final String хсс = new String("entityEspGlowHorizontal");
   private static final String хсх = new String("entityEspGlowVertical");
   private static final float хс必 = Float.MIN_NORMAL;
   private static final float хсП = 3.0F;
   private static final float хсф = Float.MIN_NORMAL;
   private static final float хсл = 5.0F;
   private static final float хсД = Float.MIN_NORMAL;
   private static final float хсШ = 7.0F;
   private static final float хсР = Float.MIN_NORMAL;
   private static final String хсз = new String("InSampler");
   private static final String хср = new String("EspGlow");
   private static final String хсГ = new String("InSampler");
   private static final String хст = new String("EspBlur");
   private static final String хсА = new String("entityEspModelBlurHorizontalUniforms");
   private static final String хсг = new String("entityEspModelBlurVerticalUniforms");
   private static final float хсЖ = 0.2F;
   private static final float хсЭ = 0.5F;
   private static final String хсЙ = new String("entityEspModelGlowUniforms");
   private static final String хсФ = new String("Огонь");
   private static final int хсЮ = -54784;
   private static final float хсъ = 1.0E9F;
   private static final float хсЛ = 1.5F;
   private static final String хсO = new String("entityEspModelOutlineUniforms");
   private static final float хсТ = 1.5F;
   private static final String хсЧ = new String("entity-esp-model-blur-horizontal");
   private static final String хсв = new String("entity-esp-model-blur-vertical");
   private static final String хсж = new String("entity-esp-preview-source");
   private static final String хсщ = new String("entity-esp-preview-output");
   private static final String хс7 = new String("Космос");
   private static final String хсl = new String("Плазма");
   private static final String хсо = new String("Стекло");
   private static final String хсЪ = new String("Обычное");
   private static final double хсй = 0.25;
   private static final float хсЯ = 360.0F;
   private static final float хсЦ = 255.0F;
   private static final String хс4 = new String("entityEspModelBlur");
   private static final String хся = new String("entityEspModelOutline");
   private static final String хс5 = new String("entityEspGlowFilter");
   private static final String хсэ = new String("entityEspModelGlow");
   private static final String хс2 = new String("entityEspModelMask");
   private static final String хс6 = new String("entityEspDistanceGlow");
   private static final String хс8 = new String("entityEspSceneGlowBlit");
   private static final String хсю = new String("entityEspModelFill");
   private static final String хсм = new String("entityEspCategoryMask");
   private static final String хсь = new String("entityEspPreviewMask");
   private static final String хси = new String("entityEspPreviewMaskUniforms");
   private static final String хсе = new String("entityEspPreviewCopy");
   private static final String хсМ = new String("entityEspPreviewSurface");
   private static final String хсч = new String("entityEspGlowSurface");
   private static final String хсп = new String("entityEspSurface");
   private static final String хсЫ = new String("dimasik/entity_esp_category_mask");
   private static final String хс诶 = new String("hands_fullscreen");
   private static final String хсБ = new String("entity_esp_category_mask");
   private static final String хс西 = new String("CategoryMask");
   private static final String хсК = new String("InSampler");
   private static final String хс弟 = new String("dimasik/entity_esp_model_mask");
   private static final String хсО = new String("hands_fullscreen");
   private static final String хсВ = new String("entity_esp_mask");
   private static final String хсЬ = new String("InSampler");
   private static final String хсУ = new String("dimasik/entity_esp_preview_mask");
   private static final String хсб = new String("hands_fullscreen");
   private static final String хсС = new String("entity_esp_preview_mask");
   private static final String хсд = new String("PreviewMask");
   private static final String хсИ = new String("InSampler");
   private static final String хс9 = new String("dimasik/entity_esp_model_blur");
   private static final String хск = new String("hands_fullscreen");
   private static final String хс3 = new String("entity_esp_gaussian_blur");
   private static final String хс衣 = new String("EspBlur");
   private static final String хсХ = new String("InSampler");
   private static final String хс1 = new String("dimasik/entity_esp_model_glow");
   private static final String хсн = new String("hands_fullscreen");
   private static final String хс_ = new String("entity_esp_model_glow");
   private static final String хс0 = new String("EspOuterGlow");
   private static final String хсу = new String("BloomSampler");
   private static final String хсI = new String("MaskSampler");
   private static final String хсы = new String("dimasik/entity_esp_glow_blit");
   private static final String хсш = new String("hands_fullscreen");
   private static final String хсц = new String("entity_esp_glow_accumulate");
   private static final String ххЕ = new String("InSampler");
   private static final String ххЗ = new String("dimasik/entity_esp_glow_seed");
   private static final String ххН = new String("hands_fullscreen");
   private static final String ххЩ = new String("entity_esp_glow_seed");
   private static final String хха = new String("EspOuterGlow");
   private static final String ххс = new String("MaskSampler");
   private static final String ххх = new String("SurfaceSampler");
   private static final String хх必 = new String("RadiusSampler");
   private static final String ххП = new String("dimasik/entity_esp_glow_accumulate");
   private static final String ххф = new String("hands_fullscreen");
   private static final String ххл = new String("entity_esp_glow_accumulate");
   private static final String ххД = new String("InSampler");
   private static final String ххШ = new String("dimasik/entity_esp_preview_glow");
   private static final String ххР = new String("hands_fullscreen");
   private static final String ххз = new String("entity_esp_model_glow");
   private static final String ххр = new String("EspOuterGlow");
   private static final String ххГ = new String("BloomSampler");
   private static final String ххт = new String("MaskSampler");
   private static final String ххА = new String("dimasik/entity_esp_glow_blur");
   private static final String ххг = new String("hands_fullscreen");
   private static final String ххЖ = new String("entity_esp_glow_blur");
   private static final String ххЭ = new String("GlowBlur");
   private static final String ххЙ = new String("InSampler");
   private static final String ххФ = new String("entity_esp_glow_downsample");
   private static final String ххЮ = new String("entity_esp_glow_upsample");
   private static final String ххъ = new String("dimasik/entity_esp_preview_surface");
   private static final String ххЛ = new String("hands_fullscreen");
   private static final String ххO = new String("entity_esp_preview_surface");
   private static final String ххТ = new String("PreviewSurface");
   private static final String ххЧ = new String("DepthSampler");
   private static final String ххв = new String("MaskSampler");
   private static final String ххж = new String("dimasik/entity_esp_glow_surface");
   private static final String ххщ = new String("entity_esp_glow_surface");
   private static final String хх7 = new String("entity_esp_glow_surface");
   private static final String ххl = new String("EspGlowSurface");
   private static final String ххо = new String("dimasik/entity_esp_model_outline");
   private static final String ххЪ = new String("entity_esp_glow_blit");
   private static final String ххй = new String("entity_esp_glow_blit");
   private static final String ххЯ = new String("EspGlow");
   private static final String ххЦ = new String("InSampler");
   private static final String хх4 = new String("dimasik/entity_esp_model_fill");
   private static final String ххя = new String("hands_fullscreen");
   private static final String хх5 = new String("entity_esp_chams_fill");
   private static final String ххэ = new String("EspChamsFill");
   private static final String хх2 = new String("MaskSampler");
   private static final String хх6 = new String("SurfaceSampler");
   private static final String хх8 = new String("SceneSampler");
   private static final String ххю = new String("dimasik/entity_esp_surface");
   private static final String ххм = new String("entity_esp_surface");
   private static final String ххь = new String("entity_esp_surface");
   private static final String ххи = new String("EspSurfaceAnchors");
   private static final RenderPipeline categoryMaskPipeline = RenderPipelineBuilder.create()
      .withLocation(хсЫ)
      .withVertexShader(ResourceIdentifiers.core(хс诶))
      .withFragmentShader(ResourceIdentifiers.core(хсБ))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withoutBlend()
      .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
      .withUniform(хс西, UniformType.UNIFORM_BUFFER)
      .withSampler(хсК)
      .build();
   private static final RenderPipeline previewCopyPipeline = RenderPipelineBuilder.create()
      .withLocation(хс弟)
      .withVertexShader(ResourceIdentifiers.core(хсО))
      .withFragmentShader(ResourceIdentifiers.core(хсВ))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withoutBlend()
      .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
      .withSampler(хсЬ)
      .build();
   private static final RenderPipeline previewMaskPipeline = RenderPipelineBuilder.create()
      .withLocation(хсУ)
      .withVertexShader(ResourceIdentifiers.core(хсб))
      .withFragmentShader(ResourceIdentifiers.core(хсС))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withoutBlend()
      .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
      .withUniform(хсд, UniformType.UNIFORM_BUFFER)
      .withSampler(хсИ)
      .build();
   private static final RenderPipeline modelBlurPipeline = RenderPipelineBuilder.create()
      .withLocation(хс9)
      .withVertexShader(ResourceIdentifiers.core(хск))
      .withFragmentShader(ResourceIdentifiers.core(хс3))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withoutBlend()
      .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
      .withUniform(хс衣, UniformType.UNIFORM_BUFFER)
      .withSampler(хсХ)
      .build();
   private static final RenderPipeline worldGlowPipeline = RenderPipelineBuilder.create()
      .withLocation(хс1)
      .withVertexShader(ResourceIdentifiers.core(хсн))
      .withFragmentShader(ResourceIdentifiers.core(хс_))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(BlendFunction.LIGHTNING)
      .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
      .withUniform(хс0, UniformType.UNIFORM_BUFFER)
      .withSampler(хсу)
      .withSampler(хсI)
      .build();
   private static final RenderPipeline sceneGlowBlitPipeline = RenderPipelineBuilder.create()
      .withLocation(хсы)
      .withVertexShader(ResourceIdentifiers.core(хсш))
      .withFragmentShader(ResourceIdentifiers.core(хсц))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(BlendFunction.LIGHTNING)
      .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
      .withSampler(ххЕ)
      .build();
   private static final RenderPipeline glowSeedPipeline = RenderPipelineBuilder.create()
      .withLocation(ххЗ)
      .withVertexShader(ResourceIdentifiers.core(ххН))
      .withFragmentShader(ResourceIdentifiers.core(ххЩ))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withoutBlend()
      .withColorFormat(GpuFormat.RGBA16_FLOAT)
      .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
      .withUniform(хха, UniformType.UNIFORM_BUFFER)
      .withSampler(ххс)
      .withSampler(ххх)
      .withSampler(хх必)
      .build();
   private static final RenderPipeline glowAccumulatePipeline = RenderPipelineBuilder.create()
      .withLocation(ххП)
      .withVertexShader(ResourceIdentifiers.core(ххф))
      .withFragmentShader(ResourceIdentifiers.core(ххл))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(new BlendFunction(BlendFactor.ONE, BlendFactor.ONE, BlendFactor.ONE, BlendFactor.ONE))
      .withColorFormat(GpuFormat.RGBA16_FLOAT)
      .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
      .withSampler(ххД)
      .build();
   private static final RenderPipeline previewGlowPipeline = RenderPipelineBuilder.create()
      .withLocation(ххШ)
      .withVertexShader(ResourceIdentifiers.core(ххР))
      .withFragmentShader(ResourceIdentifiers.core(ххз))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(new BlendFunction(BlendFactor.ONE, BlendFactor.ONE, BlendFactor.ONE, BlendFactor.ONE))
      .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
      .withUniform(ххр, UniformType.UNIFORM_BUFFER)
      .withSampler(ххГ)
      .withSampler(ххт)
      .build();
   private static final RenderPipeline glowBlurPipeline = RenderPipelineBuilder.create()
      .withLocation(ххА)
      .withVertexShader(ResourceIdentifiers.core(ххг))
      .withFragmentShader(ResourceIdentifiers.core(ххЖ))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withoutBlend()
      .withColorFormat(GpuFormat.RGBA16_FLOAT)
      .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
      .withUniform(ххЭ, UniformType.UNIFORM_BUFFER)
      .withSampler(ххЙ)
      .build();
   private static final RenderPipeline glowDownsamplePipeline = createGlowResamplePipeline(ххФ);
   private static final RenderPipeline glowUpsamplePipeline = createGlowResamplePipeline(ххЮ);
   private static final RenderPipeline previewSurfacePipeline = RenderPipelineBuilder.create()
      .withLocation(ххъ)
      .withVertexShader(ResourceIdentifiers.core(ххЛ))
      .withFragmentShader(ResourceIdentifiers.core(ххO))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withoutBlend()
      .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
      .withUniform(ххТ, UniformType.UNIFORM_BUFFER)
      .withSampler(ххЧ)
      .withSampler(ххв)
      .build();
   private static final RenderPipeline glowSurfacePipeline = RenderPipelinesAccessor.register(
      RenderPipelineBuilder.create(RenderPipelinesAccessor.getOutlineSnippet())
         .withLocation(ххж)
         .withVertexShader(ResourceIdentifiers.core(ххщ))
         .withFragmentShader(ResourceIdentifiers.core(хх7))
         .withUniform(ххl, UniformType.UNIFORM_BUFFER)
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(true)
         .withCull(false)
         .withoutBlend()
         .build()
   );
   private static final RenderPipeline outlinePipeline = RenderPipelineBuilder.create()
      .withLocation(ххо)
      .withVertexShader(ResourceIdentifiers.core(ххЪ))
      .withFragmentShader(ResourceIdentifiers.core(ххй))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withColorWrite(true, true)
      .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
      .withUniform(ххЯ, UniformType.UNIFORM_BUFFER)
      .withSampler(ххЦ)
      .withBlend(BlendFunction.TRANSLUCENT)
      .build();
   private static final RenderPipeline fillPipeline = RenderPipelineBuilder.create()
      .withLocation(хх4)
      .withVertexShader(ResourceIdentifiers.core(ххя))
      .withFragmentShader(ResourceIdentifiers.core(хх5))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
      .withUniform(ххэ, UniformType.UNIFORM_BUFFER)
      .withSampler(хх2)
      .withSampler(хх6)
      .withSampler(хх8)
      .build();
   private static final RenderPipeline surfacePipeline = RenderPipelinesAccessor.register(
      RenderPipelineBuilder.create(RenderPipelinesAccessor.getOutlineSnippet())
         .withLocation(ххю)
         .withVertexShader(ResourceIdentifiers.core(ххм))
         .withFragmentShader(ResourceIdentifiers.core(ххь))
         .withUniform(ххи, UniformType.UNIFORM_BUFFER)
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(true)
         .withCull(false)
         .withoutBlend()
         .build()
   );

   private void renderFill(RenderTarget mask, RenderTarget output, float opacity, int color, int mode, boolean preview) {
      if (!(opacity <= 0.002F)) {
         GpuTextureView maskView = sg.ec.compat.RenderSystem.getColorTextureView(mask);
         GpuTextureView outputView = sg.ec.compat.RenderSystem.getColorTextureView(output);
         if (maskView != null && !maskView.isClosed() && outputView != null && !outputView.isClosed()) {
            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            GpuTextureView sceneView = maskView;
            if (mode == 4) {
               int blurWidth = Math.max(1, output.width / 2);
               int blurHeight = Math.max(1, output.height / 2);
               this.ensureModelBlurTargets(blurWidth, blurHeight);
               this.updateModelBlurUniforms(encoder, blurWidth, blurHeight, 8.0F);
               this.renderModelBlurPass(encoder, output, this.modelBlurHorizontalTarget, this.modelBlurHorizontalUniforms);
               this.renderModelBlurPass(encoder, this.modelBlurHorizontalTarget, this.modelBlurVerticalTarget, this.modelBlurVerticalUniforms);
               sceneView = sg.ec.compat.RenderSystem.getColorTextureView(this.modelBlurVerticalTarget);
               if (sceneView == null || sceneView.isClosed()) {
                  return;
               }
            }

            this.fillUniforms = this.ensureUniformBuffer(this.fillUniforms, 80, хаБ);
            GpuTextureView surfaceView = !preview && this.hasWorldSurface && this.worldSurfaceTarget != null
               ? sg.ec.compat.RenderSystem.getColorTextureView(this.worldSurfaceTarget)
               : null;
            boolean hasSurface = surfaceView != null && !surfaceView.isClosed();
            MemoryStack stack = MemoryStack.stackPush();

            try {
               float red = colorChannel(color, 16);
               float green = colorChannel(color, 8);
               float blue = colorChannel(color, 0);
               Std140Builder uniforms = Std140Builder.onStack(stack, 80)
                  .putVec4(Math.clamp(opacity, 0.0F, 1.0F), preview ? 0.0F : 1.0F, 0.0F, (float)mode)
                  .putVec4(red, green, blue, 1.0F)
                  .putVec4(red, green, blue, 1.0F)
                  .putVec4(red, green, blue, 1.0F)
                  .putVec4((float)mask.width, (float)mask.height, hasSurface ? 1.0F : 0.0F, (float)(System.currentTimeMillis() % 120000L) / 1000.0F);
               encoder.writeToBuffer(this.fillUniforms.slice(), uniforms.get());
            } catch (Throwable var21) {
               if (stack != null) {
                  try {
                     stack.close();
                  } catch (Throwable var19) {
                     var21.addSuppressed(var19);
                  }
               }

               throw var21;
            }

            if (stack != null) {
               stack.close();
            }

            RenderPass pass = encoder.createRenderPass(() -> хсю, outputView, Optional.empty());

            try {
               pass.setPipeline(fillPipeline);
               pass.bindTexture(ха弟, maskView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
               pass.bindTexture(хаО, sceneView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
               pass.bindTexture(хаВ, hasSurface ? surfaceView : maskView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
               pass.setUniform(хаЬ, this.fillUniforms);
               pass.draw(3, 1, 0, 0);
            } catch (Throwable var20) {
               if (pass != null) {
                  try {
                     pass.close();
                  } catch (Throwable var18) {
                     var20.addSuppressed(var18);
                  }
               }

               throw var20;
            }

            if (pass != null) {
               pass.close();
            }
         }
      }
   }

   private void renderOutline(RenderTarget mask, RenderTarget output, float width) {
      GpuTextureView maskView = sg.ec.compat.RenderSystem.getColorTextureView(mask);
      GpuTextureView outputView = sg.ec.compat.RenderSystem.getColorTextureView(output);
      if (maskView != null && !maskView.isClosed() && outputView != null && !outputView.isClosed()) {
         CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
         this.updateOutlineUniforms(encoder, mask.width, mask.height, width);
         RenderPass pass = encoder.createRenderPass(() -> хся, outputView, Optional.empty());

         try {
            pass.setPipeline(outlinePipeline);
            pass.bindTexture(хсз, maskView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            pass.setUniform(хср, this.outlineUniforms);
            pass.draw(3, 1, 0, 0);
         } catch (Throwable var11) {
            if (pass != null) {
               try {
                  pass.close();
               } catch (Throwable var10) {
                  var11.addSuppressed(var10);
               }
            }

            throw var11;
         }

         if (pass != null) {
            pass.close();
         }
      }
   }

   private void copyPreview(CommandEncoder encoder, GpuTextureView input, TextureTarget output) {
      GpuTextureView outputView = sg.ec.compat.RenderSystem.getColorTextureView(output);
      if (outputView != null && !outputView.isClosed()) {
         RenderPass pass = encoder.createRenderPass(() -> хсе, outputView, Optional.of(new Vector4f(0.0F)));

         try {
            pass.setPipeline(previewCopyPipeline);
            pass.bindTexture(хаТ, input, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            pass.draw(3, 1, 0, 0);
         } catch (Throwable var9) {
            if (pass != null) {
               try {
                  pass.close();
               } catch (Throwable var8) {
                  var9.addSuppressed(var8);
               }
            }

            throw var9;
         }

         if (pass != null) {
            pass.close();
         }
      }
   }

   private void renderModelBlurPass(CommandEncoder encoder, RenderTarget input, RenderTarget output, GpuBuffer uniforms) {
      GpuTextureView inputView = sg.ec.compat.RenderSystem.getColorTextureView(input);
      GpuTextureView outputView = sg.ec.compat.RenderSystem.getColorTextureView(output);
      if (inputView != null && !inputView.isClosed() && outputView != null && !outputView.isClosed()) {
         RenderPass pass = encoder.createRenderPass(() -> хс4, outputView, Optional.of(new Vector4f(0.0F)));

         try {
            pass.setPipeline(modelBlurPipeline);
            pass.bindTexture(хсГ, inputView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            pass.setUniform(хст, uniforms);
            pass.draw(3, 1, 0, 0);
         } catch (Throwable var11) {
            if (pass != null) {
               try {
                  pass.close();
               } catch (Throwable var10) {
                  var11.addSuppressed(var10);
               }
            }

            throw var11;
         }

         if (pass != null) {
            pass.close();
         }
      }
   }

   private void renderPreviewMask(CommandEncoder encoder, GpuTextureView input, TextureTarget output, int color) {
      GpuTextureView outputView = sg.ec.compat.RenderSystem.getColorTextureView(output);
      if (outputView != null && !outputView.isClosed()) {
         GpuBuffer uniformBuffer = null;

         try {
            MemoryStack stack = MemoryStack.stackPush();

            try {
               ByteBuffer uniforms = Std140Builder.onStack(stack, 16)
                  .putVec4(
                     (float)(color >> 16 & 0xFF) / 255.0F,
                     (float)(color >> 8 & 0xFF) / 255.0F,
                     (float)(color & 0xFF) / 255.0F,
                     (float)(color >>> 24 & 0xFF) / 255.0F
                  )
                  .get();
               uniformBuffer = RenderSystem.getDevice().createBuffer(() -> хси, 128, uniforms);
               RenderPass pass = encoder.createRenderPass(() -> хсь, outputView, Optional.of(new Vector4f(0.0F)));

               try {
                  pass.setPipeline(previewMaskPipeline);
                  pass.bindTexture(ха7, input, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                  pass.setUniform(хаl, uniformBuffer);
                  pass.draw(3, 1, 0, 0);
               } catch (Throwable var20) {
                  if (pass != null) {
                     try {
                        pass.close();
                     } catch (Throwable var19) {
                        var20.addSuppressed(var19);
                     }
                  }

                  throw var20;
               }

               if (pass != null) {
                  pass.close();
               }
            } catch (Throwable var21) {
               if (stack != null) {
                  try {
                     stack.close();
                  } catch (Throwable var18) {
                     var21.addSuppressed(var18);
                  }
               }

               throw var21;
            }

            if (stack != null) {
               stack.close();
            }
         } finally {
            if (uniformBuffer != null) {
               uniformBuffer.close();
            }
         }
      }
   }

   private void renderGlowFilterPass(
      CommandEncoder encoder, RenderTarget input, RenderTarget output, RenderPipeline pipeline, GpuBuffer uniforms, float[] bounds
   ) {
      RenderPass pass = encoder.createRenderPass(() -> хс5, sg.ec.compat.RenderSystem.getColorTextureView(output), bounds != null ? Optional.of(new Vector4f(0.0F)) : Optional.empty());

      try {
         pass.setPipeline(pipeline);
         pass.bindTexture(хсЩ, sg.ec.compat.RenderSystem.getColorTextureView(input), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
         if (uniforms != null) {
            pass.setUniform(хса, uniforms);
         }

         this.applyScissor(pass, output, bounds);
         pass.draw(3, 1, 0, 0);
      } catch (Throwable var11) {
         if (pass != null) {
            try {
               pass.close();
            } catch (Throwable var10) {
               var11.addSuppressed(var10);
            }
         }

         throw var11;
      }

      if (pass != null) {
         pass.close();
      }
   }

   private int getOutlineColor(EntityEspCategorySettings settings) {
      return settings.getThemeColor().getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN) : settings.getOutlineColor().getValue();
   }

   private void invalidateUniformCaches() {
      this.cachedGlowUniforms.clear().limit(0);
      this.cachedModelBlurWidth = -1;
      this.cachedModelBlurHeight = -1;
      this.cachedModelBlurRadius = Float.NaN;
      this.cachedOutlineWidth = -1;
      this.cachedOutlineHeight = -1;
      this.cachedOutlineSize = Float.NaN;
   }

   private int getFillMode(EntityEspCategorySettings settings) {
      if (settings.getFillMode().is(хс7)) {
         return 2;
      } else if (settings.getFillMode().is(хсl)) {
         return 3;
      } else {
         return settings.getFillMode().is(хсо) ? 4 : 1;
      }
   }

   private void renderGlow(
      RenderTarget mask, RenderTarget output, float radius, float innerGlow, float outlineWidth, EntityEspCategorySettings settings, boolean preview
   ) {
      TextureTarget bloom = this.buildGlow(mask, output, radius, innerGlow, outlineWidth, settings, preview, mask, -1, -1, null);
      if (bloom != null) {
         this.compositeGlow(mask, output, bloom, preview);
      }
   }

   public int getCategoryMaskColor(EntityEspCategorySettings settings) {
      if (settings == null) {
         return 0;
      } else {
         int categoryIndex = this.categories.indexOf(settings);
         return categoryIndex < 0 ? 0 : -16711939 | categoryIndex + 1 << 16;
      }
   }

   private void applyScissor(RenderPass pass, RenderTarget target, float[] bounds) {
      if (bounds != null) {
         int left = Math.max(0, (int)Math.floor((double)(bounds[0] * (float)target.width)));
         int top = Math.max(0, (int)Math.floor((double)(bounds[1] * (float)target.height)));
         int right = Math.min(target.width, (int)Math.ceil((double)(bounds[2] * (float)target.width)));
         int bottom = Math.min(target.height, (int)Math.ceil((double)(bounds[3] * (float)target.height)));
         pass.enableScissor(left, top, Math.max(1, right - left), Math.max(1, bottom - top));
      }
   }

   public void onExtractEntity(EntityRenderStateEvent event) {
      if (this.isActive()) {
         Entity entity = event.getEntity();
         EntityEspCategorySettings settings = this.settingsResolver.apply(entity);
         if (settings != null) {
            if (!this.shouldRenderEntity(entity, settings)) {
               event.getRenderState().outlineColor = 0;
            } else {
               this.beginFrame();
               this.frameHasEntities = true;
               int categoryIndex = this.categories.indexOf(settings);
               if (categoryIndex >= 0) {
                  this.activeCategories[categoryIndex] = true;
               }

               this.needsSurfaceGlow = this.needsSurfaceGlow | (settings.getGlow().getValue() && this.usesSurfaceGlow(settings));
               if (this.surfaceAnchorCount < 64) {
                  double[] anchor = this.surfaceAnchors[this.surfaceAnchorCount++];
                  EntityRenderState state = event.getRenderState();
                  anchor[0] = state.x;
                  anchor[1] = state.y + (double)entity.getBbHeight() * 0.5;
                  anchor[2] = state.z;
                  anchor[3] = Math.max(0.5, (double)entity.getBbHeight());
               }

               if (settings.getFill().getValue()) {
                  int fillMode = this.getFillMode(settings);
                  this.needsFillSurface |= fillMode == 2 || fillMode == 3;
               }

               int maskColor = this.getCategoryMaskColor(settings);
               if (categoryIndex >= 0 && settings.getGlow().getValue()) {
                  int radiusBucket = this.recordGlowBounds(entity, event.getRenderState(), categoryIndex);
                  maskColor = maskColor & -256 | 253 - radiusBucket;
               }

               event.getRenderState().outlineColor = maskColor;
            }
         }
      }
   }

   public boolean renderCategory(RenderTarget mask, RenderTarget output, EntityEspCategorySettings settings) {
      this.hasPreviewSurface = false;
      if (settings == null || !this.hasEffects(settings)) {
         return false;
      } else if (mask != null && output != null && sg.ec.compat.RenderSystem.getColorTextureView(mask) != null && sg.ec.compat.RenderSystem.getColorTextureView(output) != null) {
         if (settings.getFill().getValue()) {
            this.renderFill(mask, output, settings.getFillOpacity().getValue(), this.getFillColor(settings), this.getFillMode(settings), true);
         }

         if (settings.getOutline().getValue() || settings.getGlow().getValue()) {
            if (settings.getGlow().getValue()) {
               this.renderGlow(
                  mask,
                  output,
                  settings.getGlowRadius().getValue(),
                  settings.getInnerGlow().getValue(),
                  settings.getOutline().getValue() ? settings.getOutlineWidth().getValue() : 0.0F,
                  settings,
                  true
               );
            } else {
               this.renderOutline(mask, output, settings.getOutlineWidth().getValue());
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public boolean shouldRenderEntity(Entity entity, EntityEspCategorySettings settings) {
      if (entity == null || settings == null || !this.isCategoryEnabled(settings)) {
         return false;
      } else if (!entity.isAlive() && !(entity instanceof ItemEntity)) {
         return false;
      } else if (!this.isFirstPersonCameraEntity(entity) && !this.isCameraInsideEntity(entity)) {
         Entity camera = MC.getCameraEntity();
         return camera != null && entity.distanceToSqr(camera) <= 22500.0;
      } else {
         return false;
      }
   }

   private void updateGlowUniforms(
      CommandEncoder encoder,
      int width,
      int height,
      float innerGlow,
      float outlineWidth,
      EntityEspCategorySettings settings,
      boolean preview,
      int radiusBucket,
      int categoryIndex,
      float radiusScale
   ) {
      GpuBuffer previousBuffer = this.glowUniforms;
      this.glowUniforms = this.ensureUniformBuffer(this.glowUniforms, 144, хсЙ);
      int glowMode = settings.getGlowMode().is(хсФ) ? 1 : 0;
      boolean twoColors = settings.getTwoColorGlow().getValue();
      boolean animatedColors = twoColors || glowMode > 0;
      boolean useTheme = settings.getThemeColor().getValue();
      int firstColor = useTheme ? ThemeEditor.Я(ThemeColorRole.MAIN) : settings.getFirstGlowColor().getValue();
      int secondColor = useTheme ? ThemeEditor.Я(ThemeColorRole.MAIN_TWO) : settings.getSecondGlowColor().getValue();
      if (glowMode > 0 && !twoColors && !useTheme) {
         firstColor = -11713;
         secondColor = -54784;
      }

      int outlineColor = this.getOutlineColor(settings);
      float auraSpeed = settings.getAuraSpeed().getValue();
      float cycleSpeed = settings.getColorCycleSpeed().getValue();
      float elapsedTime = glowMode == 1 && auraSpeed > 0.0F || animatedColors && cycleSpeed > 0.0F
         ? (float)(System.nanoTime() - this.animationStartTime) / 1.0E9F
         : 0.0F;
      MemoryStack stack = MemoryStack.stackPush();

      label130: {
         try {
            ByteBuffer uniforms = Std140Builder.onStack(stack, 144)
               .putVec4(settings.getGlowBrightness().getValue(), 2.0F, glowMode == 0 ? 1.5F : settings.getGlowRadius().getValue(), innerGlow)
               .putVec4(colorChannel(firstColor, 16), colorChannel(firstColor, 8), colorChannel(firstColor, 0), colorChannel(firstColor, 24))
               .putVec4(colorChannel(secondColor, 16), colorChannel(secondColor, 8), colorChannel(secondColor, 0), colorChannel(secondColor, 24))
               .putVec4(colorChannel(outlineColor, 16), colorChannel(outlineColor, 8), colorChannel(outlineColor, 0), 1.0F)
               .putVec4((float)width, (float)height, outlineWidth, (preview ? this.hasPreviewSurface : this.hasWorldGlowSurface) ? 1.0F : 0.0F)
               .putVec4((float)glowMode, settings.getGlowSoftness().getValue(), elapsedTime, auraSpeed)
               .putVec4(settings.getAuraSwirlSize().getValue(), settings.getAuraDensity().getValue(), animatedColors ? 1.0F : 0.0F, cycleSpeed)
               .putVec4(0.0F, 0.0F, 0.0F, preview ? 1.0F : 0.0F)
               .putVec4((float)radiusBucket, radiusBucket >= 0 ? 1.0F : 0.0F, radiusScale, (float)(categoryIndex + 1))
               .get();
            if (previousBuffer == this.glowUniforms && this.cachedGlowUniforms.equals(uniforms)) {
               break label130;
            }

            this.cachedGlowUniforms.clear().put(uniforms).flip();
            uniforms.rewind();
            encoder.writeToBuffer(this.glowUniforms.slice(), uniforms);
         } catch (Throwable var26) {
            if (stack != null) {
               try {
                  stack.close();
               } catch (Throwable var25) {
                  var26.addSuppressed(var25);
               }
            }

            throw var26;
         }

         if (stack != null) {
            stack.close();
         }

         return;
      }

      if (stack != null) {
         stack.close();
      }
   }

   @Override
   public void close() {
      this.resetFrameState();
      if (this.categoryGlowTarget != null) {
         this.categoryGlowTarget.destroyBuffers();
         this.categoryGlowTarget = null;
      }

      this.hasPreviewSurface = false;
      if (this.previewSurfaceTarget != null) {
         this.previewSurfaceTarget.destroyBuffers();
         this.previewSurfaceTarget = null;
      }

      if (this.previewSurfaceUniforms != null) {
         this.previewSurfaceUniforms.close();
         this.previewSurfaceUniforms = null;
      }

      if (this.worldGlowSurfaceTarget != null) {
         this.worldGlowSurfaceTarget.destroyBuffers();
         this.worldGlowSurfaceTarget = null;
      }

      if (this.worldGlowSurfaceUniforms != null) {
         this.worldGlowSurfaceUniforms.close();
         this.worldGlowSurfaceUniforms = null;
      }

      if (this.categoryMaskTarget != null) {
         this.categoryMaskTarget.destroyBuffers();
         this.categoryMaskTarget = null;
      }

      if (this.categoryMaskUniforms != null) {
         this.categoryMaskUniforms.close();
         this.categoryMaskUniforms = null;
      }

      if (this.surfaceAnchorUniforms != null) {
         this.surfaceAnchorUniforms.close();
         this.surfaceAnchorUniforms = null;
      }

      if (this.worldSurfaceTarget != null) {
         this.worldSurfaceTarget.destroyBuffers();
         this.worldSurfaceTarget = null;
      }

      if (this.sceneGlowTarget != null) {
         this.sceneGlowTarget.destroyBuffers();
         this.sceneGlowTarget = null;
      }

      if (this.modelBlurHorizontalTarget != null) {
         this.modelBlurHorizontalTarget.destroyBuffers();
         this.modelBlurHorizontalTarget = null;
      }

      if (this.modelBlurVerticalTarget != null) {
         this.modelBlurVerticalTarget.destroyBuffers();
         this.modelBlurVerticalTarget = null;
      }

      for (int group = 0; group < this.glowPyramids.length; group++) {
         for (int level = 0; level < this.glowPyramids[group].length; level++) {
            if (this.glowPyramids[group][level] != null) {
               this.glowPyramids[group][level].destroyBuffers();
            }

            if (this.glowScratchTargets[group][level] != null) {
               this.glowScratchTargets[group][level].destroyBuffers();
            }

            this.glowPyramids[group][level] = null;
            this.glowScratchTargets[group][level] = null;
         }
      }

      if (this.glowHorizontalUniforms != null) {
         this.glowHorizontalUniforms.close();
         this.glowHorizontalUniforms = null;
      }

      if (this.glowVerticalUniforms != null) {
         this.glowVerticalUniforms.close();
         this.glowVerticalUniforms = null;
      }

      if (this.previewMaskTarget != null) {
         this.previewMaskTarget.destroyBuffers();
         this.previewMaskTarget = null;
      }

      if (this.previewOutputTarget != null) {
         this.previewOutputTarget.destroyBuffers();
         this.previewOutputTarget = null;
      }

      if (this.modelBlurHorizontalUniforms != null) {
         this.modelBlurHorizontalUniforms.close();
         this.modelBlurHorizontalUniforms = null;
      }

      if (this.modelBlurVerticalUniforms != null) {
         this.modelBlurVerticalUniforms.close();
         this.modelBlurVerticalUniforms = null;
      }

      if (this.glowUniforms != null) {
         this.glowUniforms.close();
         this.glowUniforms = null;
      }

      if (this.outlineUniforms != null) {
         this.outlineUniforms.close();
         this.outlineUniforms = null;
      }

      if (this.fillUniforms != null) {
         this.fillUniforms.close();
         this.fillUniforms = null;
      }

      this.invalidateUniformCaches();
   }

   public boolean shouldReplaceVanillaOutline() {
      return this.isActive();
   }

   private void updateModelBlurUniforms(CommandEncoder encoder, int width, int height, float radius) {
      GpuBuffer previousHorizontal = this.modelBlurHorizontalUniforms;
      GpuBuffer previousVertical = this.modelBlurVerticalUniforms;
      this.modelBlurHorizontalUniforms = this.ensureUniformBuffer(this.modelBlurHorizontalUniforms, 48, хсА);
      this.modelBlurVerticalUniforms = this.ensureUniformBuffer(this.modelBlurVerticalUniforms, 48, хсг);
      boolean dirty = previousHorizontal != this.modelBlurHorizontalUniforms
         || previousVertical != this.modelBlurVerticalUniforms
         || this.cachedModelBlurWidth != width
         || this.cachedModelBlurHeight != height
         || Float.compare(this.cachedModelBlurRadius, radius) != 0;
      if (dirty) {
         float step = Math.max(radius, 1.0F) * 0.2F;
         float sigma = Math.max(Math.max(radius, 1.0F) * 0.5F, 1.0F);
         float[] weights = new float[6];
         weights[0] = 1.0F;
         float weightSum = 1.0F;

         for (int index = 1; index < weights.length; index++) {
            float distance = step * (float)index;
            weights[index] = (float)Math.exp((double)(-(distance * distance) / (2.0F * sigma * sigma)));
            weightSum += weights[index] * 2.0F;
         }

         for (int normalizedIndex = 0; normalizedIndex < weights.length; normalizedIndex++) {
            weights[normalizedIndex] /= weightSum;
         }

         MemoryStack stack = MemoryStack.stackPush();

         try {
            ByteBuffer horizontal = Std140Builder.onStack(stack, 48)
               .putVec2(1.0F / (float)width, 1.0F / (float)height)
               .putVec2(1.0F, 0.0F)
               .putVec4(step, weights[0], weights[1], weights[2])
               .putVec4(weights[3], weights[4], weights[5], 0.0F)
               .get();
            encoder.writeToBuffer(this.modelBlurHorizontalUniforms.slice(), horizontal);
            ByteBuffer vertical = Std140Builder.onStack(stack, 48)
               .putVec2(1.0F / (float)width, 1.0F / (float)height)
               .putVec2(0.0F, 1.0F)
               .putVec4(step, weights[0], weights[1], weights[2])
               .putVec4(weights[3], weights[4], weights[5], 0.0F)
               .get();
            encoder.writeToBuffer(this.modelBlurVerticalUniforms.slice(), vertical);
         } catch (Throwable var16) {
            if (stack != null) {
               try {
                  stack.close();
               } catch (Throwable var15) {
                  var16.addSuppressed(var15);
               }
            }

            throw var16;
         }

         if (stack != null) {
            stack.close();
         }

         this.cachedModelBlurWidth = width;
         this.cachedModelBlurHeight = height;
         this.cachedModelBlurRadius = radius;
      }
   }

   private void ensureModelBlurTargets(int width, int height) {
      if (this.modelBlurHorizontalTarget == null || this.modelBlurVerticalTarget == null) {
         this.modelBlurHorizontalTarget = new TextureTarget(хсЧ, width, height, false, GpuFormat.RGBA8_UNORM);
         this.modelBlurVerticalTarget = new TextureTarget(хсв, width, height, false, GpuFormat.RGBA8_UNORM);
         this.invalidateUniformCaches();
      } else if (this.modelBlurHorizontalTarget.width != width || this.modelBlurHorizontalTarget.height != height) {
         this.modelBlurHorizontalTarget.resize(width, height);
         this.modelBlurVerticalTarget.resize(width, height);
         this.invalidateUniformCaches();
      }
   }

   private void blitSceneGlow(RenderTarget output) {
      GpuTextureView glowView = this.sceneGlowTarget == null ? null : sg.ec.compat.RenderSystem.getColorTextureView(this.sceneGlowTarget);
      GpuTextureView outputView = sg.ec.compat.RenderSystem.getColorTextureView(output);
      if (glowView != null && !glowView.isClosed() && outputView != null && !outputView.isClosed()) {
         RenderPass pass = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> хс8, outputView, Optional.empty());

         try {
            pass.setPipeline(sceneGlowBlitPipeline);
            pass.bindTexture(хаб, glowView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            pass.draw(3, 1, 0, 0);
         } catch (Throwable var8) {
            if (pass != null) {
               try {
                  pass.close();
               } catch (Throwable var7) {
                  var8.addSuppressed(var7);
               }
            }

            throw var8;
         }

         if (pass != null) {
            pass.close();
         }
      }
   }

   private boolean isCameraInsideEntity(Entity entity) {
      Vec3 cameraPosition = MC.gameRenderer.mainCamera().position();
      return entity.getBoundingBox().inflate(0.25).contains(cameraPosition);
   }

   public void captureSurfaces(
      PreparedRenderType renderType, GpuBuffer vertices, GpuBuffer indices, IndexType indexType, int baseVertex, int firstIndex, int indexCount
   ) {
      if (this.needsSurfaceGlow) {
         this.captureGlowSurface(renderType, vertices, indices, indexType, baseVertex, firstIndex, indexCount);
      }

      if (this.needsFillSurface) {
         if (!this.hasWorldSurface) {
            this.uploadSurfaceAnchors();
         }

         RenderTarget output = MC.gameRenderer.mainRenderTarget();
         if (this.worldSurfaceTarget == null) {
            this.worldSurfaceTarget = new TextureTarget(хаШ, output.width, output.height, true, GpuFormat.RGBA8_UNORM);
         } else if (this.worldSurfaceTarget.width != output.width || this.worldSurfaceTarget.height != output.height) {
            this.worldSurfaceTarget.resize(output.width, output.height);
            this.hasWorldSurface = false;
         }

         GpuTextureView surfaceView = sg.ec.compat.RenderSystem.getColorTextureView(this.worldSurfaceTarget);
         GpuTextureView depthView = sg.ec.compat.RenderSystem.getDepthTextureView(this.worldSurfaceTarget);
         if (surfaceView != null && !surfaceView.isClosed() && depthView != null && !depthView.isClosed()) {
            RenderPass pass = RenderSystem.getDevice()
               .createCommandEncoder()
               .createRenderPass(
                  () -> хсп,
                  surfaceView,
                  this.hasWorldSurface ? Optional.empty() : Optional.of(new Vector4f(0.0F)),
                  depthView,
                  this.hasWorldSurface ? OptionalDouble.empty() : OptionalDouble.of(0.0)
               );

            try {
               pass.setPipeline(surfacePipeline);
               ScissorState scissor = renderType.scissorState();
               if (scissor.enabled()) {
                  pass.enableScissor(scissor.x(), scissor.y(), scissor.width(), scissor.height());
               }

               RenderSystem.bindDefaultUniforms(pass);
               pass.setUniform(хаР, renderType.dynamicTransforms());
               pass.setUniform(хаз, this.surfaceAnchorUniforms);
               pass.setVertexBuffer(0, vertices.slice());
               pass.setIndexBuffer(indices, indexType);
               renderType.textures().forEach(var1x -> pass.bindTexture(var1x.name(), var1x.textureView(), var1x.sampler()));
               pass.drawIndexed(indexCount, 1, firstIndex, baseVertex, 0);
            } catch (Throwable var15) {
               if (pass != null) {
                  try {
                     pass.close();
                  } catch (Throwable var14) {
                     var15.addSuppressed(var14);
                  }
               }

               throw var15;
            }

            if (pass != null) {
               pass.close();
            }

            this.hasWorldSurface = true;
         }
      }
   }

   private int getFillColor(EntityEspCategorySettings settings) {
      return settings.getThemeColor().getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN) : settings.getFillColor().getValue();
   }

   private TextureTarget ensureGlowTarget(TextureTarget target, int width, int height) {
      if (target == null) {
         return new TextureTarget(хсН, width, height, false, GpuFormat.RGBA16_FLOAT);
      } else {
         if (target.width != width || target.height != height) {
            target.resize(width, height);
         }

         return target;
      }
   }

   private int recordGlowBounds(Entity entity, EntityRenderState state, int categoryIndex) {
      float minX = 0.0F;
      float minY = 0.0F;
      float maxX = 1.0F;
      float maxY = 1.0F;
      float projectedScale = 1.0F;
      if (this.viewProjection != null) {
         Vec3 cameraPosition = MC.gameRenderer.mainCamera().position();
         float relativeX = (float)(state.x - cameraPosition.x);
         float relativeY = (float)(state.y - cameraPosition.y);
         float relativeZ = (float)(state.z - cameraPosition.z);
         float entityHeight = Math.max(0.1F, entity.getBbHeight());
         this.projectionScratch.set(relativeX, relativeY + entityHeight * 0.5F, relativeZ, 1.0F).mul(this.viewProjection);
         projectedScale = Math.clamp(entityHeight * this.projectionScale / Math.max(this.projectionScratch.w, 0.05F), 0.03125F, 1.0F);
         float entityHalfWidth = Math.max(entity.getBbWidth(), entityHeight * 0.75F);
         minY = 1.0F;
         minX = 1.0F;
         maxY = 0.0F;
         maxX = 0.0F;

         for (int corner = 0; corner < 8; corner++) {
            this.projectionScratch
               .set(
                  relativeX + ((corner & 1) == 0 ? -entityHalfWidth : entityHalfWidth),
                  relativeY + ((corner & 2) == 0 ? -entityHeight * 0.25F : entityHeight * 1.25F),
                  relativeZ + ((corner & 4) == 0 ? -entityHalfWidth : entityHalfWidth),
                  1.0F
               )
               .mul(this.viewProjection);
            if (this.projectionScratch.w <= 0.05F) {
               minY = 0.0F;
               minX = 0.0F;
               maxY = 1.0F;
               maxX = 1.0F;
               break;
            }

            float screenX = this.projectionScratch.x / this.projectionScratch.w * 0.5F + 0.5F;
            float screenY = this.projectionScratch.y / this.projectionScratch.w * 0.5F + 0.5F;
            minX = Math.min(minX, screenX);
            minY = Math.min(minY, screenY);
            maxX = Math.max(maxX, screenX);
            maxY = Math.max(maxY, screenY);
         }
      }

      int bucketValue = Math.clamp((long)((int)Math.round(-Math.log((double)projectedScale) / Math.log(2.0) * 50.0)), 0, 250);
      int firstBucket = bucketValue / 50;
      int lastBucket = Math.min(5, (bucketValue + 49) / 50);

      for (int bucket = firstBucket; bucket <= lastBucket; bucket++) {
         this.glowBucketMasks[categoryIndex] = this.glowBucketMasks[categoryIndex] | 1 << bucket;
         float[] bounds = this.glowBounds[categoryIndex][bucket];
         bounds[0] = Math.min(bounds[0], minX);
         bounds[1] = Math.min(bounds[1], minY);
         bounds[2] = Math.max(bounds[2], maxX);
         bounds[3] = Math.max(bounds[3], maxY);
      }

      return bucketValue;
   }

   private boolean isCategoryEnabled(EntityEspCategorySettings settings) {
      return settings.getEnabled().getValue() && this.hasEffects(settings);
   }

   private void capturePreviewSurface(CommandEncoder encoder, GpuTextureView depth, Matrix4f inverseTransform, float entityHeight, int width, int height) {
      if (depth != null && !depth.isClosed() && inverseTransform != null) {
         if (this.previewSurfaceTarget == null) {
            this.previewSurfaceTarget = new TextureTarget(хаФ, width, height, false, GpuFormat.RGBA8_UNORM);
         } else if (this.previewSurfaceTarget.width != width || this.previewSurfaceTarget.height != height) {
            this.previewSurfaceTarget.resize(width, height);
         }

         this.previewSurfaceUniforms = this.ensureUniformBuffer(this.previewSurfaceUniforms, 80, хаЮ);
         MemoryStack stack = MemoryStack.stackPush();

         try {
            ByteBuffer uniforms = Std140Builder.onStack(stack, 80).putMat4f(inverseTransform).putVec4(entityHeight, 0.0F, 0.0F, 0.0F).get();
            encoder.writeToBuffer(this.previewSurfaceUniforms.slice(), uniforms);
         } catch (Throwable var13) {
            if (stack != null) {
               try {
                  stack.close();
               } catch (Throwable var11) {
                  var13.addSuppressed(var11);
               }
            }

            throw var13;
         }

         if (stack != null) {
            stack.close();
         }

         RenderPass pass = encoder.createRenderPass(() -> хсМ, sg.ec.compat.RenderSystem.getColorTextureView(this.previewSurfaceTarget), Optional.empty());

         try {
            pass.setPipeline(previewSurfacePipeline);
            pass.setUniform(хаъ, this.previewSurfaceUniforms);
            pass.bindTexture(хаЛ, depth, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            pass.bindTexture(хаO, sg.ec.compat.RenderSystem.getColorTextureView(this.previewMaskTarget), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            pass.draw(3, 1, 0, 0);
         } catch (Throwable var12) {
            if (pass != null) {
               try {
                  pass.close();
               } catch (Throwable var10) {
                  var12.addSuppressed(var10);
               }
            }

            throw var12;
         }

         if (pass != null) {
            pass.close();
         }

         this.hasPreviewSurface = true;
      }
   }

   private void ensureGlowPyramid(int width, int height, int lastLevel, boolean preview) {
      int group = preview ? 1 : 0;

      for (int level = 0; level <= lastLevel; level++) {
         int divisor = 2 << level;
         int levelWidth = Math.max(1, (width + divisor - 1) / divisor);
         int levelHeight = Math.max(1, (height + divisor - 1) / divisor);
         this.glowPyramids[group][level] = this.ensureGlowTarget(this.glowPyramids[group][level], levelWidth, levelHeight);
         if (level == lastLevel) {
            this.glowScratchTargets[group][level] = this.ensureGlowTarget(this.glowScratchTargets[group][level], levelWidth, levelHeight);
         }
      }
   }

   private void renderCategoryMask(RenderTarget source, EntityEspCategorySettings settings, int categoryIndex) {
      if (this.categoryMaskTarget == null) {
         this.categoryMaskTarget = new TextureTarget(хае, source.width, source.height, false, GpuFormat.RGBA8_UNORM);
      } else if (this.categoryMaskTarget.width != source.width || this.categoryMaskTarget.height != source.height) {
         this.categoryMaskTarget.resize(source.width, source.height);
      }

      CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
      this.categoryMaskUniforms = this.ensureUniformBuffer(this.categoryMaskUniforms, 32, хаМ);
      int color = this.getOutlineColor(settings);
      MemoryStack stack = MemoryStack.stackPush();

      try {
         ByteBuffer uniforms = Std140Builder.onStack(stack, 32)
            .putVec4(colorChannel(color, 16), colorChannel(color, 8), colorChannel(color, 0), 1.0F)
            .putVec4((float)(categoryIndex + 1), 0.0F, 0.0F, 0.0F)
            .get();
         encoder.writeToBuffer(this.categoryMaskUniforms.slice(), uniforms);
      } catch (Throwable var12) {
         if (stack != null) {
            try {
               stack.close();
            } catch (Throwable var10) {
               var12.addSuppressed(var10);
            }
         }

         throw var12;
      }

      if (stack != null) {
         stack.close();
      }

      RenderPass pass = encoder.createRenderPass(() -> хсм, sg.ec.compat.RenderSystem.getColorTextureView(this.categoryMaskTarget), Optional.empty());

      try {
         pass.setPipeline(categoryMaskPipeline);
         pass.bindTexture(хач, sg.ec.compat.RenderSystem.getColorTextureView(source), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
         pass.setUniform(хап, this.categoryMaskUniforms);
         pass.draw(3, 1, 0, 0);
      } catch (Throwable var11) {
         if (pass != null) {
            try {
               pass.close();
            } catch (Throwable var9) {
               var11.addSuppressed(var9);
            }
         }

         throw var11;
      }

      if (pass != null) {
         pass.close();
      }
   }

   public boolean hasFrameEntities() {
      return this.frameHasEntities;
   }

   private void uploadSurfaceAnchors() {
      this.surfaceAnchorUniforms = this.ensureUniformBuffer(this.surfaceAnchorUniforms, 1056, хаг);
      Matrix4f projection = ScreenProjection.getViewRotationMatrixCopy();
      Vec3 cameraPosition = MC.gameRenderer.mainCamera().position();
      Vector4f projectedAnchor = new Vector4f();
      Vector4f up = new Vector4f(0.0F, 1.0F, 0.0F, 0.0F);
      if (projection != null) {
         up.mul(projection);
      }

      MemoryStack stack = MemoryStack.stackPush();

      try {
         Std140Builder uniforms = Std140Builder.onStack(stack, 1056)
            .putVec4(
               projection == null ? 0.0F : (float)this.surfaceAnchorCount,
               (float)MC.gameRenderer.mainRenderTarget().width,
               (float)MC.gameRenderer.mainRenderTarget().height,
               0.0F
            )
            .putVec4(up.x, up.y, up.z, 0.0F);

         for (int index = 0; index < 64; index++) {
            if (projection != null && index < this.surfaceAnchorCount) {
               double[] anchor = this.surfaceAnchors[index];
               projectedAnchor.set((float)(anchor[0] - cameraPosition.x), (float)(anchor[1] - cameraPosition.y), (float)(anchor[2] - cameraPosition.z), 1.0F)
                  .mul(projection);
               uniforms.putVec4(projectedAnchor.x, projectedAnchor.y, projectedAnchor.z, (float)anchor[3]);
            } else {
               uniforms.putVec4(0.0F, 0.0F, 0.0F, 1.0F);
            }
         }

         RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.surfaceAnchorUniforms.slice(), uniforms.get());
      } catch (Throwable var10) {
         if (stack != null) {
            try {
               stack.close();
            } catch (Throwable var9) {
               var10.addSuppressed(var9);
            }
         }

         throw var10;
      }

      if (stack != null) {
         stack.close();
      }
   }

   public GpuTextureView renderPreview(
      GpuTextureView input, int width, int height, EntityEspCategorySettings settings, GpuTextureView depth, Matrix4f inverseTransform, float entityHeight
   ) {
      if (input != null && width > 0 && height > 0 && settings != null && this.hasEffects(settings)) {
         this.ensurePreviewTargets(width, height);
         CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
         this.copyPreview(encoder, input, this.previewOutputTarget);
         this.renderPreviewMask(encoder, input, this.previewMaskTarget, this.getOutlineColor(settings) | 0xFF000000);
         this.hasPreviewSurface = false;
         if (settings.getGlow().getValue() && this.usesSurfaceGlow(settings)) {
            this.capturePreviewSurface(encoder, depth, inverseTransform, entityHeight, width, height);
         }

         if (settings.getFill().getValue()) {
            this.renderFill(
               this.previewMaskTarget,
               this.previewOutputTarget,
               settings.getFillOpacity().getValue(),
               this.getFillColor(settings),
               this.getFillMode(settings),
               true
            );
         }

         if (settings.getOutline().getValue() || settings.getGlow().getValue()) {
            if (settings.getGlow().getValue()) {
               this.renderGlow(
                  this.previewMaskTarget,
                  this.previewOutputTarget,
                  settings.getGlowRadius().getValue(),
                  settings.getInnerGlow().getValue(),
                  settings.getOutline().getValue() ? settings.getOutlineWidth().getValue() : 0.0F,
                  settings,
                  true
               );
            } else {
               this.renderOutline(this.previewMaskTarget, this.previewOutputTarget, settings.getOutlineWidth().getValue());
            }
         }

         return sg.ec.compat.RenderSystem.getColorTextureView(this.previewOutputTarget);
      } else {
         return null;
      }
   }

   private void resetFrameState() {
      this.viewProjection = null;
      Arrays.fill(this.glowBucketMasks, 0);
      this.surfaceAnchorCount = 0;
      this.hasWorldSurface = false;
      this.sceneGlowNeedsClear = true;
      this.frameInitialized = false;
      this.hasWorldGlowSurface = false;
      this.needsSurfaceGlow = false;
      this.frameHasEntities = false;
      this.needsFillSurface = false;
      Arrays.fill(this.activeCategories, false);
   }

   public EntityEspEffectsRenderer(
      Function<Entity, EntityEspCategorySettings> settingsResolver, Supplier<? extends Collection<EntityEspCategorySettings>> categoriesSupplier
   ) {
      this.settingsResolver = settingsResolver;
      this.categoriesSupplier = categoriesSupplier;
      this.categories = List.copyOf((Collection<? extends EntityEspCategorySettings>)categoriesSupplier.get());
      this.activeCategories = new boolean[this.categories.size()];
      this.glowBucketMasks = new int[this.categories.size()];
      this.glowBounds = new float[this.categories.size()][6][4];
   }

   private static float colorChannel(int color, int shift) {
      return (float)(color >>> shift & 0xFF) / 255.0F;
   }

   public boolean renderFrame(RenderTarget mask, RenderTarget output) {
      if (this.frameHasEntities && mask != null && output != null && sg.ec.compat.RenderSystem.getColorTextureView(mask) != null && sg.ec.compat.RenderSystem.getColorTextureView(output) != null) {
         boolean hasSceneGlow = false;

         boolean var11;
         try {
            for (int fillIndex = 0; fillIndex < this.activeCategories.length; fillIndex++) {
               if (this.activeCategories[fillIndex]) {
                  EntityEspCategorySettings fillSettings = this.categories.get(fillIndex);
                  if (fillSettings.getFill().getValue()) {
                     this.renderCategoryMask(mask, fillSettings, fillIndex);
                     this.renderFill(
                        this.categoryMaskTarget,
                        output,
                        fillSettings.getFillOpacity().getValue(),
                        this.getFillColor(fillSettings),
                        this.getFillMode(fillSettings),
                        false
                     );
                  }
               }
            }

            for (int effectIndex = 0; effectIndex < this.activeCategories.length; effectIndex++) {
               if (this.activeCategories[effectIndex]) {
                  EntityEspCategorySettings effectSettings = this.categories.get(effectIndex);
                  if (effectSettings.getOutline().getValue() || effectSettings.getGlow().getValue()) {
                     this.renderCategoryMask(mask, effectSettings, effectIndex);
                     float outlineWidth = effectSettings.getOutline().getValue() ? effectSettings.getOutlineWidth().getValue() : 0.0F;
                     if (effectSettings.getGlow().getValue()) {
                        if (this.renderCategoryGlow(mask, this.getSceneGlowTarget(output), effectIndex, outlineWidth, effectSettings)) {
                           hasSceneGlow = true;
                        }
                     } else {
                        this.renderOutline(this.categoryMaskTarget, output, outlineWidth);
                     }
                  }
               }
            }

            if (hasSceneGlow) {
               this.blitSceneGlow(output);
            }

            var11 = true;
         } finally {
            this.resetFrameState();
         }

         return var11;
      } else {
         this.resetFrameState();
         return false;
      }
   }

   private void beginFrame() {
      if (!this.frameInitialized) {
         Camera camera = MC.gameRenderer.mainCamera();
         this.viewProjection = camera.isInitialized() ? camera.getViewRotationProjectionMatrix(new Matrix4f()) : null;
         if (this.viewProjection != null) {
            float rowX = this.viewProjection.m01();
            float rowY = this.viewProjection.m11();
            float rowZ = this.viewProjection.m21();
            this.projectionScale = (float)Math.sqrt((double)(rowX * rowX + rowY * rowY + rowZ * rowZ))
               * (float)MC.gameRenderer.mainRenderTarget().height
               / 360.0F;
         } else {
            this.projectionScale = 1.0F;
         }

         Arrays.fill(this.glowBucketMasks, 0);

         for (float[][] categoryBounds : this.glowBounds) {
            for (float[] bounds : categoryBounds) {
               bounds[0] = bounds[1] = 1.0F;
               bounds[2] = bounds[3] = 0.0F;
            }
         }

         this.surfaceAnchorCount = 0;
         this.hasWorldSurface = false;
         this.sceneGlowNeedsClear = true;
         this.frameInitialized = true;
         this.hasWorldGlowSurface = false;
         this.needsSurfaceGlow = false;
         this.frameHasEntities = false;
         this.needsFillSurface = false;
         Arrays.fill(this.activeCategories, false);
      }
   }

   private boolean hasEnabledCategories() {
      Collection<EntityEspCategorySettings> settings = (Collection<EntityEspCategorySettings>)this.categoriesSupplier.get();
      if (settings != null && !settings.isEmpty()) {
         for (EntityEspCategorySettings category : settings) {
            if (this.isCategoryEnabled(category)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private boolean isFirstPersonCameraEntity(Entity entity) {
      return (entity == MC.player || entity == MC.getCameraEntity()) && MC.options.getCameraType().isFirstPerson();
   }

   private boolean usesSurfaceGlow(EntityEspCategorySettings settings) {
      return settings.getGlowMode().is(хсЪ) && settings.getTwoColorGlow().getValue();
   }

   private static RenderPipeline createGlowResamplePipeline(String shader) {
      return RenderPipelineBuilder.create()
         .withLocation("dimasik/" + shader)
         .withVertexShader(ResourceIdentifiers.core(хал))
         .withFragmentShader(ResourceIdentifiers.core(shader))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withColorFormat(GpuFormat.RGBA16_FLOAT)
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withSampler(хаД)
         .build();
   }

   private void compositeGlow(RenderTarget mask, RenderTarget output, RenderTarget bloom, boolean preview) {
      CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
      GpuTextureView outputView = sg.ec.compat.RenderSystem.getColorTextureView(output);
      GpuTextureView maskView = sg.ec.compat.RenderSystem.getColorTextureView(mask);
      GpuTextureView bloomView = sg.ec.compat.RenderSystem.getColorTextureView(bloom);
      RenderPass pass = encoder.createRenderPass(() -> хсэ, outputView, Optional.empty());

      try {
         pass.setPipeline(preview ? previewGlowPipeline : worldGlowPipeline);
         pass.bindTexture(хац, bloomView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
         pass.bindTexture(хсЕ, maskView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
         pass.setUniform(хсЗ, this.glowUniforms);
         pass.draw(3, 1, 0, 0);
      } catch (Throwable var13) {
         if (pass != null) {
            try {
               pass.close();
            } catch (Throwable var12) {
               var13.addSuppressed(var12);
            }
         }

         throw var13;
      }

      if (pass != null) {
         pass.close();
      }
   }

   private boolean hasEffects(EntityEspCategorySettings settings) {
      return settings != null && (settings.getOutline().getValue() || settings.getFill().getValue() || settings.getGlow().getValue());
   }

   public void reset() {
      this.resetFrameState();
   }

   private void updateGlowBlurUniforms(CommandEncoder encoder, int width, int height, float sigma) {
      GpuBuffer previousHorizontal = this.glowHorizontalUniforms;
      GpuBuffer previousVertical = this.glowVerticalUniforms;
      this.glowHorizontalUniforms = this.ensureUniformBuffer(this.glowHorizontalUniforms, 48, хсс);
      this.glowVerticalUniforms = this.ensureUniformBuffer(this.glowVerticalUniforms, 48, хсх);
      if (previousHorizontal != this.glowHorizontalUniforms
         || previousVertical != this.glowVerticalUniforms
         || this.cachedGlowWidth != width
         || this.cachedGlowHeight != height
         || Float.compare(this.cachedGlowSigma, sigma) != 0) {
         float[] weights = new float[9];
         weights[0] = 1.0F;
         float weightSum = 1.0F;

         for (int index = 1; index < weights.length; index++) {
            weights[index] = (float)Math.exp((double)((float)(-index * index) / (2.0F * sigma * sigma)));
            weightSum += weights[index] * 2.0F;
         }

         for (int normalizedIndex = 0; normalizedIndex < weights.length; normalizedIndex++) {
            weights[normalizedIndex] /= weightSum;
         }

         float pair12 = weights[1] + weights[2];
         float pair34 = weights[3] + weights[4];
         float pair56 = weights[5] + weights[6];
         float pair78 = weights[7] + weights[8];
         float offset12 = 1.0F + weights[2] / Math.max(pair12, Float.MIN_NORMAL);
         float offset34 = 3.0F + weights[4] / Math.max(pair34, Float.MIN_NORMAL);
         float offset56 = 5.0F + weights[6] / Math.max(pair56, Float.MIN_NORMAL);
         float offset78 = 7.0F + weights[8] / Math.max(pair78, Float.MIN_NORMAL);
         MemoryStack stack = MemoryStack.stackPush();

         try {
            ByteBuffer horizontal = Std140Builder.onStack(stack, 48)
               .putVec4(1.0F / (float)width, 0.0F, weights[0], 0.0F)
               .putVec4(offset12, pair12, offset34, pair34)
               .putVec4(offset56, pair56, offset78, pair78)
               .get();
            ByteBuffer vertical = Std140Builder.onStack(stack, 48)
               .putVec4(0.0F, 1.0F / (float)height, weights[0], 0.0F)
               .putVec4(offset12, pair12, offset34, pair34)
               .putVec4(offset56, pair56, offset78, pair78)
               .get();
            encoder.writeToBuffer(this.glowHorizontalUniforms.slice(), horizontal);
            encoder.writeToBuffer(this.glowVerticalUniforms.slice(), vertical);
         } catch (Throwable var21) {
            if (stack != null) {
               try {
                  stack.close();
               } catch (Throwable var20) {
                  var21.addSuppressed(var20);
               }
            }

            throw var21;
         }

         if (stack != null) {
            stack.close();
         }

         this.cachedGlowWidth = width;
         this.cachedGlowHeight = height;
         this.cachedGlowSigma = sigma;
      }
   }

   private void updateOutlineUniforms(CommandEncoder encoder, int width, int height, float outlineWidth) {
      GpuBuffer previousBuffer = this.outlineUniforms;
      this.outlineUniforms = this.ensureUniformBuffer(this.outlineUniforms, 96, хсO);
      boolean dirty = previousBuffer != this.outlineUniforms
         || this.cachedOutlineWidth != width
         || this.cachedOutlineHeight != height
         || Float.compare(this.cachedOutlineSize, outlineWidth) != 0;
      if (dirty) {
         MemoryStack stack = MemoryStack.stackPush();

         try {
            ByteBuffer uniforms = Std140Builder.onStack(stack, 96)
               .putVec4(0.0F, 0.0F, outlineWidth, 0.0F)
               .putVec4(1.0F, 1.5F, 2.0F, 0.0F)
               .putVec4(1.0F, 1.0F, 1.0F, 1.0F)
               .putVec4(1.0F, 1.0F, 1.0F, 1.0F)
               .putVec4(0.0F, 0.0F, 0.0F, 0.0F)
               .putVec2((float)width, (float)height)
               .get();
            encoder.writeToBuffer(this.outlineUniforms.slice(), uniforms);
         } catch (Throwable var11) {
            if (stack != null) {
               try {
                  stack.close();
               } catch (Throwable var10) {
                  var11.addSuppressed(var10);
               }
            }

            throw var11;
         }

         if (stack != null) {
            stack.close();
         }

         this.cachedOutlineWidth = width;
         this.cachedOutlineHeight = height;
         this.cachedOutlineSize = outlineWidth;
      }
   }

   private boolean renderCategoryGlow(RenderTarget source, RenderTarget output, int categoryIndex, float outlineWidth, EntityEspCategorySettings settings) {
      int bucketMask = this.glowBucketMasks[categoryIndex];
      if (bucketMask != 0 && output != null) {
         this.categoryGlowTarget = this.ensureGlowTarget(this.categoryGlowTarget, Math.max(1, (source.width + 1) / 2), Math.max(1, (source.height + 1) / 2));
         boolean firstPass = true;

         for (int bucket = 0; bucket < 6; bucket++) {
            if ((bucketMask & 1 << bucket) != 0) {
               float radius = Math.clamp(settings.getGlowRadius().getValue(), 1.0F, 25.0F) / (float)(1 << bucket);
               float[] bounds = this.glowBounds[categoryIndex][bucket];
               float padding = radius * 6.0F + 12.0F;
               bounds[0] = Math.clamp(bounds[0] - padding / (float)source.width, 0.0F, 1.0F);
               bounds[1] = Math.clamp(bounds[1] - padding / (float)source.height, 0.0F, 1.0F);
               bounds[2] = Math.clamp(bounds[2] + padding / (float)source.width, 0.0F, 1.0F);
               bounds[3] = Math.clamp(bounds[3] + padding / (float)source.height, 0.0F, 1.0F);
               if (!(bounds[2] <= bounds[0]) && !(bounds[3] <= bounds[1])) {
                  TextureTarget bloom = this.buildGlow(
                     this.categoryMaskTarget,
                     output,
                     radius,
                     settings.getInnerGlow().getValue(),
                     outlineWidth,
                     settings,
                     false,
                     source,
                     bucket,
                     categoryIndex,
                     bounds
                  );
                  if (bloom != null) {
                     RenderPass pass = RenderSystem.getDevice()
                        .createCommandEncoder()
                        .createRenderPass(
                           () -> хс6, sg.ec.compat.RenderSystem.getColorTextureView(this.categoryGlowTarget), firstPass ? Optional.of(new Vector4f(0.0F)) : Optional.empty()
                        );

                     try {
                        pass.setPipeline(glowAccumulatePipeline);
                        pass.bindTexture(ха9, sg.ec.compat.RenderSystem.getColorTextureView(bloom), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                        this.applyScissor(pass, this.categoryGlowTarget, bounds);
                        pass.draw(3, 1, 0, 0);
                     } catch (Throwable var17) {
                        if (pass != null) {
                           try {
                              pass.close();
                           } catch (Throwable var16) {
                              var17.addSuppressed(var16);
                           }
                        }

                        throw var17;
                     }

                     if (pass != null) {
                        pass.close();
                     }

                     firstPass = false;
                  }
               }
            }
         }

         if (!firstPass) {
            this.compositeGlow(this.categoryMaskTarget, output, this.categoryGlowTarget, false);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private TextureTarget buildGlow(
      RenderTarget mask,
      RenderTarget output,
      float radius,
      float innerGlow,
      float outlineWidth,
      EntityEspCategorySettings settings,
      boolean preview,
      RenderTarget radiusMask,
      int radiusBucket,
      int categoryIndex,
      float[] bounds
   ) {
      GpuTextureView maskView = sg.ec.compat.RenderSystem.getColorTextureView(mask);
      GpuTextureView outputView = sg.ec.compat.RenderSystem.getColorTextureView(output);
      if (maskView != null && !maskView.isClosed() && outputView != null && !outputView.isClosed()) {
         radius = Math.clamp(radius, preview ? 1.0F : 0.01F, 25.0F);
         int lastLevel = radius > 18.0F ? 1 : 0;
         this.ensureGlowPyramid(mask.width, mask.height, lastLevel, preview);
         TextureTarget[] pyramid = this.glowPyramids[preview ? 1 : 0];
         TextureTarget scratchTarget = this.glowScratchTargets[preview ? 1 : 0][lastLevel];
         GpuTextureView seedView = sg.ec.compat.RenderSystem.getColorTextureView(pyramid[0]);
         CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
         float divisor = (float)(2 << lastLevel);
         float downsampleVariance = lastLevel == 2 ? 45.0F : (lastLevel == 1 ? 9.0F : 0.0F);
         float sigma = (float)Math.sqrt((double)Math.max(preview ? 0.2025F : 1.0E-4F, (radius * radius * 0.81F - downsampleVariance) / (divisor * divisor)));
         this.updateGlowBlurUniforms(encoder, pyramid[lastLevel].width, pyramid[lastLevel].height, sigma);
         this.updateGlowUniforms(
            encoder, mask.width, mask.height, innerGlow, outlineWidth, settings, preview, radiusBucket, categoryIndex, Math.min(1.0F, radius)
         );
         RenderPass pass = encoder.createRenderPass(() -> хс2, seedView, bounds != null ? Optional.of(new Vector4f(0.0F)) : Optional.empty());

         try {
            pass.setPipeline(glowSeedPipeline);
            pass.bindTexture(хау, maskView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            pass.bindTexture(хаI, sg.ec.compat.RenderSystem.getColorTextureView(radiusMask), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            GpuTextureView surfaceView = preview
               ? (this.hasPreviewSurface ? sg.ec.compat.RenderSystem.getColorTextureView(this.previewSurfaceTarget) : maskView)
               : (this.hasWorldGlowSurface ? sg.ec.compat.RenderSystem.getColorTextureView(this.worldGlowSurfaceTarget) : maskView);
            pass.bindTexture(хаы, surfaceView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            pass.setUniform(хаш, this.glowUniforms);
            this.applyScissor(pass, pyramid[0], bounds);
            pass.draw(3, 1, 0, 0);
         } catch (Throwable var26) {
            if (pass != null) {
               try {
                  pass.close();
               } catch (Throwable var25) {
                  var26.addSuppressed(var25);
               }
            }

            throw var26;
         }

         if (pass != null) {
            pass.close();
         }

         for (int downsampleLevel = 1; downsampleLevel <= lastLevel; downsampleLevel++) {
            this.renderGlowFilterPass(encoder, pyramid[downsampleLevel - 1], pyramid[downsampleLevel], glowDownsamplePipeline, null, bounds);
         }

         this.renderGlowFilterPass(encoder, pyramid[lastLevel], scratchTarget, glowBlurPipeline, this.glowHorizontalUniforms, bounds);
         this.renderGlowFilterPass(encoder, scratchTarget, pyramid[lastLevel], glowBlurPipeline, this.glowVerticalUniforms, bounds);

         for (int upsampleLevel = lastLevel - 1; upsampleLevel >= 0; upsampleLevel--) {
            this.renderGlowFilterPass(encoder, pyramid[upsampleLevel + 1], pyramid[upsampleLevel], glowUpsamplePipeline, null, bounds);
         }

         return pyramid[0];
      } else {
         return null;
      }
   }

   private void ensurePreviewTargets(int width, int height) {
      if (this.previewMaskTarget == null || this.previewOutputTarget == null) {
         this.previewMaskTarget = new TextureTarget(хсж, width, height, false, GpuFormat.RGBA8_UNORM);
         this.previewOutputTarget = new TextureTarget(хсщ, width, height, false, GpuFormat.RGBA8_UNORM);
      } else if (this.previewMaskTarget.width != width || this.previewMaskTarget.height != height) {
         this.previewMaskTarget.resize(width, height);
         this.previewOutputTarget.resize(width, height);
         this.invalidateUniformCaches();
      }
   }

   private void captureGlowSurface(
      PreparedRenderType renderType, GpuBuffer vertices, GpuBuffer indices, IndexType indexType, int baseVertex, int firstIndex, int indexCount
   ) {
      Matrix4f projection = ScreenProjection.getViewRotationMatrixCopy();
      if (projection != null && this.surfaceAnchorCount != 0) {
         RenderTarget output = MC.gameRenderer.mainRenderTarget();
         if (this.worldGlowSurfaceTarget == null) {
            this.worldGlowSurfaceTarget = new TextureTarget(хар, output.width, output.height, true, GpuFormat.RGBA8_UNORM);
         } else if (this.worldGlowSurfaceTarget.width != output.width || this.worldGlowSurfaceTarget.height != output.height) {
            this.worldGlowSurfaceTarget.resize(output.width, output.height);
            this.hasWorldGlowSurface = false;
         }

         GpuTextureView surfaceView = sg.ec.compat.RenderSystem.getColorTextureView(this.worldGlowSurfaceTarget);
         GpuTextureView depthView = sg.ec.compat.RenderSystem.getDepthTextureView(this.worldGlowSurfaceTarget);
         if (surfaceView != null && !surfaceView.isClosed() && depthView != null && !depthView.isClosed()) {
            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            if (!this.hasWorldGlowSurface) {
               this.worldGlowSurfaceUniforms = this.ensureUniformBuffer(this.worldGlowSurfaceUniforms, 1088, хаГ);
               Vec3 cameraPosition = MC.gameRenderer.mainCamera().position();
               Vector4f right = new Vector4f(1.0F, 0.0F, 0.0F, 0.0F).mul(projection);
               Vector4f up = new Vector4f(0.0F, 1.0F, 0.0F, 0.0F).mul(projection);
               Vector4f forward = new Vector4f(0.0F, 0.0F, 1.0F, 0.0F).mul(projection);
               Vector4f projectedAnchor = new Vector4f();
               MemoryStack stack = MemoryStack.stackPush();

               try {
                  Std140Builder uniforms = Std140Builder.onStack(stack, 1088)
                     .putVec4((float)this.surfaceAnchorCount, 0.0F, 0.0F, 0.0F)
                     .putVec4(right.x, right.y, right.z, 0.0F)
                     .putVec4(up.x, up.y, up.z, 0.0F)
                     .putVec4(forward.x, forward.y, forward.z, 0.0F);

                  for (int anchorIndex = 0; anchorIndex < 64; anchorIndex++) {
                     if (anchorIndex < this.surfaceAnchorCount) {
                        double[] anchor = this.surfaceAnchors[anchorIndex];
                        projectedAnchor.set(
                              (float)(anchor[0] - cameraPosition.x), (float)(anchor[1] - cameraPosition.y), (float)(anchor[2] - cameraPosition.z), 1.0F
                           )
                           .mul(projection);
                        uniforms.putVec4(projectedAnchor.x, projectedAnchor.y, projectedAnchor.z, (float)anchor[3]);
                     } else {
                        uniforms.putVec4(0.0F, 0.0F, 0.0F, 1.0F);
                     }
                  }

                  encoder.writeToBuffer(this.worldGlowSurfaceUniforms.slice(), uniforms.get());
               } catch (Throwable var25) {
                  if (stack != null) {
                     try {
                        stack.close();
                     } catch (Throwable var23) {
                        var25.addSuppressed(var23);
                     }
                  }

                  throw var25;
               }

               if (stack != null) {
                  stack.close();
               }
            }

            RenderPass pass = encoder.createRenderPass(
               () -> хсч,
               surfaceView,
               this.hasWorldGlowSurface ? Optional.empty() : Optional.of(new Vector4f(0.0F)),
               depthView,
               this.hasWorldGlowSurface ? OptionalDouble.empty() : OptionalDouble.of(0.0)
            );

            try {
               pass.setPipeline(glowSurfacePipeline);
               ScissorState scissor = renderType.scissorState();
               if (scissor.enabled()) {
                  pass.enableScissor(scissor.x(), scissor.y(), scissor.width(), scissor.height());
               }

               RenderSystem.bindDefaultUniforms(pass);
               pass.setUniform(хат, renderType.dynamicTransforms());
               pass.setUniform(хаА, this.worldGlowSurfaceUniforms);
               pass.setVertexBuffer(0, vertices.slice());
               pass.setIndexBuffer(indices, indexType);
               renderType.textures().forEach(var1x -> pass.bindTexture(var1x.name(), var1x.textureView(), var1x.sampler()));
               pass.drawIndexed(indexCount, 1, firstIndex, baseVertex, 0);
            } catch (Throwable var24) {
               if (pass != null) {
                  try {
                     pass.close();
                  } catch (Throwable var22) {
                     var24.addSuppressed(var22);
                  }
               }

               throw var24;
            }

            if (pass != null) {
               pass.close();
            }

            this.hasWorldGlowSurface = true;
         }
      }
   }

   public boolean isActive() {
      return MC.player != null && MC.level != null && this.hasEnabledCategories();
   }

   private GpuBuffer ensureUniformBuffer(GpuBuffer buffer, int size, String var3) {
      return buffer != null && !buffer.isClosed() ? buffer : RenderSystem.getDevice().createBuffer(() -> var3, 136, (long)size);
   }

   private RenderTarget getSceneGlowTarget(RenderTarget output) {
      if (this.sceneGlowTarget == null) {
         this.sceneGlowTarget = new TextureTarget(хаУ, output.width, output.height, false, GpuFormat.RGBA8_UNORM);
         this.sceneGlowNeedsClear = true;
      } else if (this.sceneGlowTarget.width != output.width || this.sceneGlowTarget.height != output.height) {
         this.sceneGlowTarget.resize(output.width, output.height);
         this.sceneGlowNeedsClear = true;
      }

      if (this.sceneGlowNeedsClear && sg.ec.compat.RenderSystem.getColorTexture(this.sceneGlowTarget) != null && !sg.ec.compat.RenderSystem.getColorTexture(this.sceneGlowTarget).isClosed()) {
         RenderSystem.getDevice().createCommandEncoder().clearColorTexture(sg.ec.compat.RenderSystem.getColorTexture(this.sceneGlowTarget), new Vector4f(0.0F));
         this.sceneGlowNeedsClear = false;
      }

      return this.sceneGlowTarget;
   }
}
