package sg.ec.compat;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 net.minecraft.client.renderer.BindGroupLayouts.
 * Только те лейауты, что использует glear.
 */
public final class BindGroupLayouts {
   public static final BindGroupLayout MATRICES_PROJECTION = BindGroupLayout.builder()
       .withUniform("Projection", UniformType.UNIFORM_BUFFER)
       .build();
   public static final BindGroupLayout PROJECTION = MATRICES_PROJECTION;
   public static final BindGroupLayout SAMPLER0 = BindGroupLayout.builder()
       .withSampler("Sampler0")
       .build();
   public static final BindGroupLayout SAMPLER = SAMPLER0;
   public static final BindGroupLayout DYNAMIC_TRANSFORMS = BindGroupLayout.builder()
       .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
       .build();
   public static final BindGroupLayout FOG = BindGroupLayout.builder()
       .withUniform("Fog", UniformType.UNIFORM_BUFFER)
       .build();
   public static final BindGroupLayout GLOBALS = BindGroupLayout.builder()
       .withUniform("Globals", UniformType.UNIFORM_BUFFER)
       .build();

   private BindGroupLayouts() {
   }
}
