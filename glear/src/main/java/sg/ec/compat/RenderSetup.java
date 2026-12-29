package sg.ec.compat;

import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 net.minecraft.client.renderer.rendertype.RenderSetup.
 */
public final class RenderSetup {
   public enum OutlineProperty {
      NONE,
      IS_OUTLINE,
      IS_HALO
   }

   public enum OutputTarget {
      MAIN_TARGET,
      OUTLINE_TARGET
   }

   public record TextureBinding(String name, ResourceLocation location) {
   }

   private final RenderPipeline pipeline;
   private final Map<String, TextureBinding> textures;
   private final boolean sortOnUpload;
   private final boolean useLightmap;
   private final OutlineProperty outline;
   private final OutputTarget outputTarget;

   private RenderSetup(Builder builder) {
      this.pipeline = builder.pipeline;
      this.textures = Map.copyOf(builder.textures);
      this.sortOnUpload = builder.sortOnUpload;
      this.useLightmap = builder.useLightmap;
      this.outline = builder.outline;
      this.outputTarget = builder.outputTarget;
   }

   public RenderPipeline pipeline() {
      return this.pipeline;
   }

   public Map<String, TextureBinding> textures() {
      return this.textures;
   }

   public boolean sortOnUpload() {
      return this.sortOnUpload;
   }

   public boolean useLightmap() {
      return this.useLightmap;
   }

   public OutlineProperty outline() {
      return this.outline;
   }

   public OutputTarget outputTarget() {
      return this.outputTarget;
   }

   public static Builder builder(RenderPipeline pipeline) {
      return new Builder(pipeline);
   }

   public static final class Builder {
      private final RenderPipeline pipeline;
      private final Map<String, TextureBinding> textures = new LinkedHashMap<>();
      private boolean sortOnUpload;
      private boolean useLightmap;
      private OutlineProperty outline = OutlineProperty.NONE;
      private OutputTarget outputTarget = OutputTarget.MAIN_TARGET;

      private Builder(RenderPipeline pipeline) {
         this.pipeline = pipeline;
      }

      public Builder withTexture(String name, ResourceLocation location) {
         this.textures.put(name, new TextureBinding(name, location));
         return this;
      }

      public Builder withTexture(ResourceLocation location) {
         return this.withTexture("Sampler0", location);
      }

      public Builder sortOnUpload() {
         this.sortOnUpload = true;
         return this;
      }

      public Builder useLightmap() {
         this.useLightmap = true;
         return this;
      }

      public Builder setOutline(OutlineProperty outline) {
         this.outline = outline;
         return this;
      }

      public Builder withOutline(OutlineProperty outline) {
         this.outline = outline;
         return this;
      }

      public Builder setOutputTarget(OutputTarget outputTarget) {
         this.outputTarget = outputTarget;
         return this;
      }

      public Builder withOutputTarget(OutputTarget outputTarget) {
         this.outputTarget = outputTarget;
         return this;
      }

      public RenderSetup createRenderSetup() {
         return new RenderSetup(this);
      }
   }
}
