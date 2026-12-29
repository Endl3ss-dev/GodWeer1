package sg.ec.compat;

import java.util.Optional;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 com.mojang.blaze3d.pipeline.ColorTargetState.
 */
public record ColorTargetState(Optional<BlendFunction> blendFunction, GpuFormat format, int writeMask) {
   public ColorTargetState(BlendFunction blendFunction) {
      this(Optional.ofNullable(blendFunction), GpuFormat.RGBA8_UNORM, 15);
   }

   public ColorTargetState(Optional<BlendFunction> blendFunction) {
      this(blendFunction, GpuFormat.RGBA8_UNORM, 15);
   }
}
