package sg.ec.compat;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 com.mojang.blaze3d.buffers.Std140Builder.
 * Упаковывает данные по правилам std140 (выравнивания vec4=16, vec2=8, скаляры=4).
 */
public final class Std140Builder {
   private final ByteBuffer buffer;
   private int offset;

   private Std140Builder(ByteBuffer buffer) {
      this.buffer = buffer;
      this.buffer.order(ByteOrder.nativeOrder());
      this.offset = 0;
   }

   public static Std140Builder onStack(MemoryStack stack, int size) {
      ByteBuffer buffer = stack.malloc(size);
      buffer.order(ByteOrder.nativeOrder());
      return new Std140Builder(buffer);
   }

   public static Std140Builder intoBuffer(ByteBuffer buffer) {
      return new Std140Builder(buffer);
   }

   private void align(int alignment) {
      int aligned = (this.offset + alignment - 1) & ~(alignment - 1);
      while (this.offset < aligned) {
         this.buffer.put(this.offset++, (byte) 0);
      }
   }

   public Std140Builder putFloat(float value) {
      this.align(4);
      this.buffer.putFloat(this.offset, value);
      this.offset += 4;
      return this;
   }

   public Std140Builder putInt(int value) {
      this.align(4);
      this.buffer.putInt(this.offset, value);
      this.offset += 4;
      return this;
   }

   public Std140Builder putVec2(float x, float y) {
      this.align(8);
      this.buffer.putFloat(this.offset, x);
      this.buffer.putFloat(this.offset + 4, y);
      this.offset += 8;
      return this;
   }

   public Std140Builder putVec2(Vector2f value) {
      return this.putVec2(value.x, value.y);
   }

   public Std140Builder putVec3(float x, float y, float z) {
      this.align(16);
      this.buffer.putFloat(this.offset, x);
      this.buffer.putFloat(this.offset + 4, y);
      this.buffer.putFloat(this.offset + 8, z);
      this.offset += 16;
      return this;
   }

   public Std140Builder putVec3(Vector3f value) {
      return this.putVec3(value.x, value.y, value.z);
   }

   public Std140Builder putVec4(float x, float y, float z, float w) {
      this.align(16);
      this.buffer.putFloat(this.offset, x);
      this.buffer.putFloat(this.offset + 4, y);
      this.buffer.putFloat(this.offset + 8, z);
      this.buffer.putFloat(this.offset + 12, w);
      this.offset += 16;
      return this;
   }

   public Std140Builder putVec4(Vector4f value) {
      return this.putVec4(value.x, value.y, value.z, value.w);
   }

   public Std140Builder putVec4(Vector2f value, float z, float w) {
      return this.putVec4(value.x, value.y, z, w);
   }

   public Std140Builder putVec4(float x, float y, float z) {
      return this.putVec4(x, y, z, 0.0F);
   }

   public ByteBuffer get() {
      ByteBuffer out = this.buffer.duplicate();
      out.position(0);
      out.limit(this.offset <= this.buffer.capacity() ? this.offset : this.buffer.capacity());
      return out;
   }

   int currentOffset() {
      return this.offset;
   }
}
