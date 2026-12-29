package sg.ec.compat;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 com.mojang.blaze3d.pipeline.DepthStencilState.
 */
public record DepthStencilState(CompareOp depthTest, boolean writeDepth, float depthBiasScaleFactor, float depthBiasConstant) {
   public DepthStencilState(CompareOp depthTest, boolean writeDepth) {
      this(depthTest, writeDepth, 0.0F, 0.0F);
   }
}
