package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.pipeline.BindGroupLayout;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.ColorTargetState;
import com.mojang.blaze3d.pipeline.DepthStencilState;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.platform.PolygonMode;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.resources.Identifier;

public final class RenderPipelineBuilder {
   public static final VertexFormat EMPTY_VERTEX_FORMAT = VertexFormat.builder(0).build();
   public static final Snippet PROJECTION_SNIPPET = RenderPipeline.builder(new Snippet[0])
      .withBindGroupLayout(BindGroupLayouts.MATRICES_PROJECTION)
      .buildSnippet();
   private final Builder builder;
   private final com.mojang.blaze3d.pipeline.BindGroupLayout.Builder bindGroupBuilder = BindGroupLayout.builder();
   private final Set<String> bindingNames = new HashSet<>();
   private boolean bindingsPending;
   private CompareOp depthTest = CompareOp.GREATER_THAN_OR_EQUAL;
   private boolean writeDepth = true;
   private boolean depthStatePending;
   private float depthBiasScaleFactor;
   private float depthBiasConstant;
   private Optional<BlendFunction> blendFunction = Optional.empty();
   private int colorWriteMask = 15;
   private boolean colorStatePending;
   private GpuFormat colorFormat = GpuFormat.RGBA8_UNORM;

   public RenderPipelineBuilder withCull(boolean cull) {
      this.builder.withCull(cull);
      return this;
   }

   public RenderPipelineBuilder withShaderDefine(String name, int value) {
      this.builder.withShaderDefine(name, value);
      return this;
   }

   public Snippet buildSnippet() {
      this.applyPendingState();
      return this.builder.buildSnippet();
   }

   public RenderPipelineBuilder withPolygonMode(PolygonMode polygonMode) {
      this.builder.withPolygonMode(polygonMode);
      return this;
   }

   public RenderPipelineBuilder withUniform(String name, UniformType type) {
      if (this.bindingNames.add(name)) {
         this.bindGroupBuilder.withUniform(name, type);
         this.bindingsPending = true;
      }

      return this;
   }

   public RenderPipelineBuilder withLocation(Identifier location) {
      this.builder.withLocation(location);
      return this;
   }

   public static RenderPipelineBuilder create(Snippet... snippets) {
      return new RenderPipelineBuilder(snippets);
   }

   public RenderPipelineBuilder withVertexShader(String shader) {
      this.builder.withVertexShader(shader);
      return this;
   }

   public RenderPipelineBuilder withLocation(String location) {
      this.builder.withLocation(location);
      return this;
   }

   private RenderPipelineBuilder(Snippet... snippets) {
      this.builder = RenderPipeline.builder(snippets);

      for (Snippet snippet : snippets) {
         snippet.bindGroupLayouts().ifPresent(var1x -> var1x.forEach(var1xx -> {
               this.bindingNames.addAll(var1xx.getSamplers());
               var1xx.getUniforms().forEach(var1xxx -> this.bindingNames.add(var1xxx.name()));
            }));
         snippet.depthStencilState().ifPresent(var1x -> {
            this.depthTest = var1x.depthTest();
            this.writeDepth = var1x.writeDepth();
            this.depthBiasScaleFactor = var1x.depthBiasScaleFactor();
            this.depthBiasConstant = var1x.depthBiasConstant();
         });
         if (snippet.colorTargetStates() != null && snippet.activeColorTargetStateCount() > 0 && snippet.colorTargetStates()[0] != null) {
            this.colorFormat = snippet.colorTargetStates()[0].format();
            this.blendFunction = snippet.colorTargetStates()[0].blendFunction();
            this.colorWriteMask = snippet.colorTargetStates()[0].writeMask();
         }
      }
   }

   private void applyPendingState() {
      if (this.bindingsPending) {
         this.builder.withBindGroupLayout(this.bindGroupBuilder.build());
         this.bindingsPending = false;
      }

      if (this.depthStatePending) {
         this.builder
            .withDepthStencilState(
               this.depthTest == CompareOp.ALWAYS_PASS
                  ? Optional.empty()
                  : Optional.of(new DepthStencilState(this.depthTest, this.writeDepth, this.depthBiasScaleFactor, this.depthBiasConstant))
            );
      }

      if (this.colorStatePending) {
         this.builder.withColorTargetState(new ColorTargetState(this.blendFunction, this.colorFormat, this.colorWriteMask));
      }
   }

   public RenderPipelineBuilder withFragmentShader(String shader) {
      this.builder.withFragmentShader(shader);
      return this;
   }

   public RenderPipelineBuilder withShaderDefine(String name, float value) {
      this.builder.withShaderDefine(name, value);
      return this;
   }

   public RenderPipelineBuilder withSampler(String name) {
      if (this.bindingNames.add(name)) {
         this.bindGroupBuilder.withSampler(name);
         this.bindingsPending = true;
      }

      return this;
   }

   public RenderPipelineBuilder withDepthTest(CompareOp depthTest) {
      this.depthTest = depthTest;
      this.depthStatePending = true;
      return this;
   }

   public RenderPipelineBuilder withBlend(BlendFunction blendFunction) {
      this.blendFunction = Optional.of(blendFunction);
      this.colorStatePending = true;
      return this;
   }

   public RenderPipelineBuilder withFragmentShader(Identifier shader) {
      this.builder.withFragmentShader(shader);
      return this;
   }

   public RenderPipelineBuilder withColorWrite(boolean writeColor, boolean writeAlpha) {
      this.colorWriteMask = (writeColor ? 7 : 0) | (writeAlpha ? 8 : 0);
      this.colorStatePending = true;
      return this;
   }

   public RenderPipelineBuilder withColorFormat(GpuFormat format) {
      this.colorFormat = format;
      this.colorStatePending = true;
      return this;
   }

   public RenderPipelineBuilder withDepthBias(float scaleFactor, float constant) {
      this.depthBiasScaleFactor = scaleFactor;
      this.depthBiasConstant = constant;
      this.depthStatePending = true;
      return this;
   }

   public RenderPipelineBuilder withVertexFormat(VertexFormat vertexFormat, PrimitiveTopology topology) {
      if (vertexFormat.getVertexSize() != 0) {
         this.builder.withVertexBinding(0, vertexFormat);
      }

      this.builder.withPrimitiveTopology(topology);
      return this;
   }

   public RenderPipelineBuilder withVertexShader(Identifier shader) {
      this.builder.withVertexShader(shader);
      return this;
   }

   public RenderPipelineBuilder withoutBlend() {
      this.blendFunction = Optional.empty();
      this.colorStatePending = true;
      return this;
   }

   public RenderPipeline build() {
      this.applyPendingState();
      return this.builder.build();
   }

   public RenderPipelineBuilder withShaderDefine(String name) {
      this.builder.withShaderDefine(name);
      return this;
   }

   public RenderPipelineBuilder withDepthWrite(boolean writeDepth) {
      this.writeDepth = writeDepth;
      this.depthStatePending = true;
      return this;
   }
}
