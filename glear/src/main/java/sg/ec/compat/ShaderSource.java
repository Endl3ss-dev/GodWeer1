package sg.ec.compat;

import net.minecraft.resources.ResourceLocation;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 com.mojang.blaze3d.shaders.ShaderSource.
 * Реализация glear — sg.ec.ShaderSources (читает .vsh/.fsh из ресурсов, HCU1-расшифровка).
 */
@FunctionalInterface
public interface ShaderSource {
   String getShaderSource(ResourceLocation shaderId, ShaderType shaderType);
}
