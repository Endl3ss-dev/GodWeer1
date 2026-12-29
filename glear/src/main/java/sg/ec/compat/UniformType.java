package sg.ec.compat;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 com.mojang.blaze3d.shaders.UniformType.
 * В glear используется только UNIFORM_BUFFER (std140 блок).
 */
public enum UniformType {
   UNIFORM_BUFFER,
   FLOAT,
   INT,
   UINT,
   SAMPLER
}
