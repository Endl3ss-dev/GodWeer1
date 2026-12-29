package sg.ec.compat;

import org.joml.Matrix4f;

/**
 * Порт 1.21.4: в 1.21.4 класса Projection нет (матрица живёт в RenderSystem/Camera).
 * Минимальный носитель матрицы для OrthographicProjectionBuffer.
 */
public class Projection {
   private final Matrix4f matrix = new Matrix4f();

   public void setupOrtho(float near, float far, float width, float height, boolean invertY) {
      float left = 0.0F;
      float bottom = invertY ? height : 0.0F;
      float top = invertY ? 0.0F : height;
      this.matrix.identity();
      this.matrix.m00(2.0F / width);
      this.matrix.m11(2.0F / (bottom - top));
      this.matrix.m22(-2.0F / (far - near));
      this.matrix.m30(-1.0F);
      this.matrix.m31(-(bottom + top) / (bottom - top));
      this.matrix.m32(-(far + near) / (far - near));
   }

   public void setupPerspective(float fov, float aspect, float near, float far) {
      this.matrix.perspective(fov, aspect, near, far);
   }

   public Matrix4f getMatrix() {
      return this.matrix;
   }

   public Matrix4f matrix() {
      return this.matrix;
   }
}
