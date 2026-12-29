package sg.ec.compat;

import java.util.ArrayList;
import java.util.List;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 com.mojang.blaze3d.pipeline.BindGroupLayout.
 * Хранит только имена биндингов (uniform-блоки и сэмплеры) пайплайна.
 */
public final class BindGroupLayout {
   public record UniformBinding(String name, UniformType type) {
   }

   private final List<UniformBinding> uniforms;
   private final List<String> samplers;

   private BindGroupLayout(Builder builder) {
      this.uniforms = List.copyOf(builder.uniforms);
      this.samplers = List.copyOf(builder.samplers);
   }

   public List<UniformBinding> getUniforms() {
      return this.uniforms;
   }

   public List<String> getSamplers() {
      return this.samplers;
   }

   public static Builder builder() {
      return new Builder();
   }

   public static final class Builder {
      private final List<UniformBinding> uniforms = new ArrayList<>();
      private final List<String> samplers = new ArrayList<>();

      public Builder withUniform(String name) {
         return this.withUniform(name, UniformType.UNIFORM_BUFFER);
      }

      public Builder withUniform(String name, UniformType type) {
         if (this.uniforms.stream().noneMatch(binding -> binding.name().equals(name))) {
            this.uniforms.add(new UniformBinding(name, type));
         }
         return this;
      }

      public Builder withSampler(String name) {
         if (!this.samplers.contains(name)) {
            this.samplers.add(name);
         }
         return this;
      }

      public BindGroupLayout build() {
         return new BindGroupLayout(this);
      }
   }
}
