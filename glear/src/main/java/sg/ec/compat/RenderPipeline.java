package sg.ec.compat;

import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.resources.ResourceLocation;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 com.mojang.blaze3d.pipeline.RenderPipeline.
 * Описание пайплайна (шейдеры, биндинги, состояние), исполнение — LegacyGl (raw GL).
 */
public final class RenderPipeline {
   private final ResourceLocation location;
   private final ResourceLocation vertexShader;
   private final ResourceLocation fragmentShader;
   private final List<String> uniformNames;
   private final List<String> samplerNames;
   private final Optional<ColorTargetState> colorTargetState;
   private final Optional<DepthStencilState> depthStencilState;
   private final boolean cull;
   private final PolygonMode polygonMode;
   private final VertexFormat vertexFormat;
   private final PrimitiveTopology primitiveTopology;
   private final Map<String, String> shaderDefines;

   private RenderPipeline(Builder builder) {
      this.location = builder.location;
      this.vertexShader = builder.vertexShader;
      this.fragmentShader = builder.fragmentShader;
      List<String> uniforms = new ArrayList<>();
      List<String> samplers = new ArrayList<>();
      for (BindGroupLayout layout : builder.bindGroupLayouts) {
         for (BindGroupLayout.UniformBinding binding : layout.getUniforms()) {
            if (!uniforms.contains(binding.name())) {
               uniforms.add(binding.name());
            }
         }
         for (String sampler : layout.getSamplers()) {
            if (!samplers.contains(sampler)) {
               samplers.add(sampler);
            }
         }
      }
      this.uniformNames = List.copyOf(uniforms);
      this.samplerNames = List.copyOf(samplers);
      this.colorTargetState = builder.colorTargetState;
      this.depthStencilState = builder.depthStencilState;
      this.cull = builder.cull;
      this.polygonMode = builder.polygonMode;
      this.vertexFormat = builder.vertexFormat;
      this.primitiveTopology = builder.primitiveTopology;
      this.shaderDefines = Map.copyOf(builder.shaderDefines);
   }

   public ResourceLocation location() {
      return this.location;
   }

   public ResourceLocation getVertexShader() {
      return this.vertexShader;
   }

   public ResourceLocation getFragmentShader() {
      return this.fragmentShader;
   }

   public List<String> uniformNames() {
      return this.uniformNames;
   }

   public List<String> samplerNames() {
      return this.samplerNames;
   }

   public Optional<ColorTargetState> colorTargetState() {
      return this.colorTargetState;
   }

   public Optional<BlendFunction> blendFunction() {
      return this.colorTargetState.flatMap(ColorTargetState::blendFunction);
   }

   public Optional<DepthStencilState> depthStencilState() {
      return this.depthStencilState;
   }

   public boolean cull() {
      return this.cull;
   }

   public PolygonMode polygonMode() {
      return this.polygonMode;
   }

   public VertexFormat vertexFormat() {
      return this.vertexFormat;
   }

   public PrimitiveTopology primitiveTopology() {
      return this.primitiveTopology;
   }

   public Map<String, String> shaderDefines() {
      return this.shaderDefines;
   }

   public static Builder builder() {
      return new Builder();
   }

   public static Builder builder(Snippet... snippets) {
      Builder builder = new Builder();
      for (Snippet snippet : snippets) {
         builder.applySnippet(snippet);
      }
      return builder;
   }

   public static ResourceLocation parseShaderLocation(String value) {
      int colon = value.indexOf(':');
      if (colon >= 0) {
         return ResourceLocation.parse(value);
      }
      return ResourceLocation.fromNamespaceAndPath("minecraft", value);
   }

   /** Сниппет: часть состояния пайплайна (bind groups + depth/color state). */
   public static final class Snippet {
      private final List<BindGroupLayout> bindGroupLayouts;
      private final DepthStencilState depthStencilState;
      private final ColorTargetState[] colorTargetStates;
      private final int activeColorTargetStateCount;

      private Snippet(Builder builder) {
         this.bindGroupLayouts = List.copyOf(builder.bindGroupLayouts);
         this.depthStencilState = builder.depthStencilState.orElse(null);
         this.colorTargetStates = builder.colorTargetState.map(state -> new ColorTargetState[]{state}).orElse(new ColorTargetState[0]);
         this.activeColorTargetStateCount = this.colorTargetStates.length;
      }

      public Optional<List<BindGroupLayout>> bindGroupLayouts() {
         return this.bindGroupLayouts.isEmpty() ? Optional.empty() : Optional.of(this.bindGroupLayouts);
      }

      public Optional<DepthStencilState> depthStencilState() {
         return Optional.ofNullable(this.depthStencilState);
      }

      public ColorTargetState[] colorTargetStates() {
         return this.colorTargetStates;
      }

      public int activeColorTargetStateCount() {
         return this.activeColorTargetStateCount;
      }
   }

   public static final class Builder {
      private ResourceLocation location;
      private ResourceLocation vertexShader;
      private ResourceLocation fragmentShader;
      private final List<BindGroupLayout> bindGroupLayouts = new ArrayList<>();
      private Optional<ColorTargetState> colorTargetState = Optional.empty();
      private Optional<DepthStencilState> depthStencilState = Optional.empty();
      private boolean cull = true;
      private PolygonMode polygonMode = PolygonMode.FILL;
      private VertexFormat vertexFormat;
      private PrimitiveTopology primitiveTopology = PrimitiveTopology.TRIANGLES;
      private final Map<String, String> shaderDefines = new LinkedHashMap<>();

      private Builder() {
      }

      void applySnippet(Snippet snippet) {
         snippet.bindGroupLayouts().ifPresent(this.bindGroupLayouts::addAll);
         snippet.depthStencilState().ifPresent(state -> this.depthStencilState = Optional.of(state));
         if (snippet.activeColorTargetStateCount() > 0 && snippet.colorTargetStates()[0] != null) {
            this.colorTargetState = Optional.of(snippet.colorTargetStates()[0]);
         }
      }

      public Builder withLocation(String location) {
         this.location = parseShaderLocation(location);
         return this;
      }

      public Builder withLocation(ResourceLocation location) {
         this.location = location;
         return this;
      }

      public Builder withVertexShader(String shader) {
         this.vertexShader = parseShaderLocation(shader);
         return this;
      }

      public Builder withVertexShader(ResourceLocation shader) {
         this.vertexShader = shader;
         return this;
      }

      public Builder withFragmentShader(String shader) {
         this.fragmentShader = parseShaderLocation(shader);
         return this;
      }

      public Builder withFragmentShader(ResourceLocation shader) {
         this.fragmentShader = shader;
         return this;
      }

      public Builder withBindGroupLayout(BindGroupLayout layout) {
         this.bindGroupLayouts.add(layout);
         return this;
      }

      public Builder withUniform(String name, UniformType type) {
         BindGroupLayout layout = BindGroupLayout.builder().withUniform(name, type).build();
         this.bindGroupLayouts.add(layout);
         return this;
      }

      public Builder withSampler(String name) {
         BindGroupLayout layout = BindGroupLayout.builder().withSampler(name).build();
         this.bindGroupLayouts.add(layout);
         return this;
      }

      public Builder withColorTargetState(ColorTargetState state) {
         this.colorTargetState = Optional.of(state);
         return this;
      }

      public Builder withDepthStencilState(Optional<DepthStencilState> state) {
         this.depthStencilState = state;
         return this;
      }

      public Builder withDepthStencilState(DepthStencilState state) {
         this.depthStencilState = Optional.of(state);
         return this;
      }

      public Builder withCull(boolean cull) {
         this.cull = cull;
         return this;
      }

      public Builder withPolygonMode(PolygonMode polygonMode) {
         this.polygonMode = polygonMode;
         return this;
      }

      public Builder withVertexBinding(int slot, VertexFormat format) {
         this.vertexFormat = format;
         return this;
      }

      public Builder withPrimitiveTopology(PrimitiveTopology topology) {
         this.primitiveTopology = topology;
         return this;
      }

      public Builder withShaderDefine(String name) {
         this.shaderDefines.put(name, "1");
         return this;
      }

      public Builder withShaderDefine(String name, int value) {
         this.shaderDefines.put(name, Integer.toString(value));
         return this;
      }

      public Builder withShaderDefine(String name, float value) {
         this.shaderDefines.put(name, Float.toString(value));
         return this;
      }

      public RenderPipeline build() {
         return new RenderPipeline(this);
      }

      public Snippet buildSnippet() {
         return new Snippet(this);
      }
   }
}
