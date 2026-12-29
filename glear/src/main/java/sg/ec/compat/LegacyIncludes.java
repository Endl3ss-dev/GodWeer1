package sg.ec.compat;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.joml.Matrix4f;
import org.joml.Vector3f;

/**
 * Порт 1.21.4: compat-версии minecraft include-файлов шейдеров в стиле 26.2.
 * Glear-шейдеры импортируют их через #moj_import; ShaderSources подставляет этот текст
 * вместо файлов из jar 1.21.4 (там другие декларации uniform-блоков).
 * Порядок членов здесь обязан совпадать с порядком записи в LegacyGl.updateDefaultUniforms.
 */
public final class LegacyIncludes {
   public static final String PROJECTION = """
       layout(std140) uniform Projection {
           mat4 ProjMat;
       };
       """;

   public static final String DYNAMIC_TRANSFORMS = """
       layout(std140) uniform DynamicTransforms {
           mat4 ModelViewMatrix;
           vec3 ColorModulator;
           vec3 Light0_Direction;
           vec3 Light1_Direction;
           vec2 TextureSize;
       };
       """;

   public static final String FOG = """
       layout(std140) uniform Fog {
           vec4 FogColor;
           float FogNear;
           float FogFar;
           float FogWidth;
       };
       """;

   public static final String GLOBALS = """
       layout(std140) uniform Globals {
           float GameTime;
       };
       """;

   /** Возвращает compat-текст include по имени файла, или null если не наш. */
   public static String compatInclude(String fileName) {
      return switch (fileName) {
         case "projection.glsl" -> PROJECTION;
         case "dynamictransforms.glsl", "dynamic_transforms.glsl" -> DYNAMIC_TRANSFORMS;
         case "fog.glsl" -> FOG;
         case "globals.glsl" -> GLOBALS;
         default -> null;
      };
   }

   // --- Запись значений в UBO-буферы (std140, порядок = объявления выше) ---

   static ByteBuffer packMatrix(ByteBuffer buffer, Matrix4f matrix) {
      buffer.order(ByteOrder.nativeOrder());
      matrix.get(0, buffer);
      return buffer;
   }

   static void putVec3(ByteBuffer buffer, int offset, Vector3f value) {
      buffer.putFloat(offset, value.x);
      buffer.putFloat(offset + 4, value.y);
      buffer.putFloat(offset + 8, value.z);
   }

   private LegacyIncludes() {
   }
}
