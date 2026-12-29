package sg.ec.compat;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import net.minecraft.client.renderer.block.model.BakedQuad;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.lwjgl.system.MemoryUtil;

/**
 * Порт 1.21.4: BufferBuilder в стиле blaze3d 26.x для compat-пайплайнов.
 * Реализует MC VertexConsumer 1.21.4 и пишет вершины указателями в compat ByteBufferBuilder
 * (поверх реального ByteBufferBuilder 1.21.4), как sg.ec.CustomVertexBuilder.
 */
public final class BufferBuilder implements VertexConsumer {
   private static final int MAX_VERTICES = 16777215;

   private final ByteBufferBuilder output;
   private final PrimitiveTopology topology;
   private final VertexFormat format;
   private final int vertexSize;
   private final VertexFormatElement positionElement;
   private final VertexFormatElement colorElement;
   private final VertexFormatElement uv0Element;
   private final VertexFormatElement uv1Element;
   private final VertexFormatElement uv2Element;
   private final VertexFormatElement normalElement;
   private final VertexFormatElement lineWidthElement;
   private final int positionOffset;
   private final int colorOffset;
   private final int uv0Offset;
   private final int uv1Offset;
   private final int uv2Offset;
   private final int normalOffset;
   private final int lineWidthOffset;

   private int vertexCount;
   private long vertexPointer = -1L;
   private boolean building = true;

   public BufferBuilder(ByteBufferBuilder output, PrimitiveTopology topology, VertexFormat format) {
      this.output = output;
      this.topology = topology;
      this.format = format;
      this.vertexSize = format.getVertexSize();
      this.positionElement = this.find(VertexFormatElement.Usage.POSITION, 0);
      this.colorElement = this.find(VertexFormatElement.Usage.COLOR, 0);
      this.uv0Element = this.find(VertexFormatElement.Usage.UV, 0);
      this.uv1Element = this.find(VertexFormatElement.Usage.UV, 1);
      this.uv2Element = this.find(VertexFormatElement.Usage.UV, 2);
      this.normalElement = this.find(VertexFormatElement.Usage.NORMAL, 0);
      this.lineWidthElement = this.findByName("LineWidth");
      this.positionOffset = this.offsetOf(this.positionElement);
      this.colorOffset = this.offsetOf(this.colorElement);
      this.uv0Offset = this.offsetOf(this.uv0Element);
      this.uv1Offset = this.offsetOf(this.uv1Element);
      this.uv2Offset = this.offsetOf(this.uv2Element);
      this.normalOffset = this.offsetOf(this.normalElement);
      this.lineWidthOffset = this.offsetOf(this.lineWidthElement);
   }

   public PrimitiveTopology topology() {
      return this.topology;
   }

   public VertexFormat format() {
      return this.format;
   }

   public int vertexCount() {
      return this.vertexCount;
   }

   private VertexFormatElement find(VertexFormatElement.Usage usage, int index) {
      for (VertexFormatElement element : this.format.getElements()) {
         if (element.usage() == usage && element.index() == index) {
            return element;
         }
      }
      return null;
   }

   private VertexFormatElement findByName(String name) {
      for (VertexFormatElement element : this.format.getElements()) {
         if (name.equals(this.format.getElementName(element))) {
            return element;
         }
      }
      return null;
   }

   private int offsetOf(VertexFormatElement element) {
      return element == null ? -1 : this.format.getOffset(element);
   }

   private void ensureBuilding() {
      if (!this.building) {
         throw new IllegalStateException("Not building!");
      }
   }

   private void endVertex() {
      if (this.vertexCount != 0 && this.topology == PrimitiveTopology.LINES) {
         long pointer = this.output.reserve(this.vertexSize);
         MemoryUtil.memCopy(pointer - (long) this.vertexSize, pointer, (long) this.vertexSize);
         this.vertexCount++;
      }
   }

   private long beginVertex() {
      this.ensureBuilding();
      this.endVertex();
      if (this.vertexCount >= MAX_VERTICES) {
         throw new IllegalStateException("Trying to write too many vertices (>16777215) into BufferBuilder");
      }
      this.vertexCount++;
      this.vertexPointer = this.output.reserve(this.vertexSize);
      return this.vertexPointer;
   }

   private long currentPointer() {
      if (this.vertexPointer == -1L) {
         return this.beginVertex();
      }
      return this.vertexPointer;
   }

   private static float clamp01(float value) {
      return Math.max(0.0F, Math.min(1.0F, value));
   }

   private static float clamp(float value, float min, float max) {
      return Math.max(min, Math.min(max, value));
   }

   private void writeFloat(VertexFormatElement element, int offset, int component, float value) {
      if (element == null || offset < 0) {
         return;
      }
      long address = this.currentPointer() + (long) offset;
      switch (element.type()) {
         case FLOAT -> MemoryUtil.memPutFloat(address + (long) component * 4L, value);
         case UBYTE -> MemoryUtil.memPutByte(address + component, (byte) Math.round(clamp01(value) * 255.0F));
         case BYTE -> MemoryUtil.memPutByte(address + component, (byte) Math.round(clamp(value, -1.0F, 1.0F) * 127.0F));
         case USHORT -> MemoryUtil.memPutShort(address + (long) component * 2L, (short) Math.round(clamp01(value) * 65535.0F));
         case SHORT -> MemoryUtil.memPutShort(address + (long) component * 2L, (short) Math.round(clamp(value, -1.0F, 1.0F) * 32767.0F));
         case UINT -> MemoryUtil.memPutInt(address + (long) component * 4L, (int) (long) (clamp01(value) * 4294967295.0F));
         case INT -> MemoryUtil.memPutInt(address + (long) component * 4L, Math.round(clamp(value, -1.0F, 1.0F) * 2147483647.0F));
      }
   }

   private void writeInt(VertexFormatElement element, int offset, int component, int value) {
      if (element == null || offset < 0) {
         return;
      }
      long address = this.currentPointer() + (long) offset;
      switch (element.type()) {
         case FLOAT -> MemoryUtil.memPutFloat(address + (long) component * 4L, (float) value);
         case UBYTE -> MemoryUtil.memPutByte(address + component, (byte) value);
         case BYTE -> MemoryUtil.memPutByte(address + component, (byte) value);
         case USHORT -> MemoryUtil.memPutShort(address + (long) component * 2L, (short) value);
         case SHORT -> MemoryUtil.memPutShort(address + (long) component * 2L, (short) value);
         case UINT -> MemoryUtil.memPutInt(address + (long) component * 4L, value);
         case INT -> MemoryUtil.memPutInt(address + (long) component * 4L, value);
      }
   }

   @Override
   public VertexConsumer addVertex(float x, float y, float z) {
      long pointer = this.beginVertex();
      if (this.positionElement != null) {
         long address = pointer + (long) this.positionOffset;
         if (this.positionElement.type() == VertexFormatElement.Type.FLOAT) {
            MemoryUtil.memPutFloat(address, x);
            MemoryUtil.memPutFloat(address + 4L, y);
            MemoryUtil.memPutFloat(address + 8L, z);
         } else {
            this.writeFloat(this.positionElement, this.positionOffset, 0, x);
            this.writeFloat(this.positionElement, this.positionOffset, 1, y);
            this.writeFloat(this.positionElement, this.positionOffset, 2, z);
         }
      }
      return this;
   }

   @Override
   public VertexConsumer addVertex(Vector3f vector) {
      return this.addVertex(vector.x, vector.y, vector.z);
   }

   public VertexConsumer addVertex(Vector3fc vector) {
      return this.addVertex(vector.x(), vector.y(), vector.z());
   }

   @Override
   public VertexConsumer addVertex(Matrix4f matrix, float x, float y, float z) {
      org.joml.Vector4f transformed = matrix.transform(new org.joml.Vector4f(x, y, z, 1.0F));
      return this.addVertex(transformed.x, transformed.y, transformed.z);
   }

   public VertexConsumer addVertex(Matrix4fc matrix, float x, float y, float z) {
      Vector3f transformed = matrix.transformPosition(x, y, z, new Vector3f());
      return this.addVertex(transformed.x, transformed.y, transformed.z);
   }

   @Override
   public VertexConsumer addVertex(PoseStack.Pose pose, float x, float y, float z) {
      return this.addVertex(pose.pose(), x, y, z);
   }

   @Override
   public VertexConsumer addVertex(PoseStack.Pose pose, Vector3f vector) {
      return this.addVertex(pose.pose(), vector.x, vector.y, vector.z);
   }

   public VertexConsumer addVertex(PoseStack.Pose pose, Vector3fc vector) {
      return this.addVertex(pose.pose(), vector.x(), vector.y(), vector.z());
   }

   @Override
   public void addVertex(float x, float y, float z, float red, float green, float blue, float alpha, int u, int v, int overlay, int light, float nx, float ny, float nz) {
      this.addVertex(x, y, z);
      this.setColor(red, green, blue, alpha);
      this.setUv(u / 65536.0F, v / 65536.0F);
      this.setOverlay(overlay);
      this.setLight(light);
      this.setNormal(nx, ny, nz);
   }

   @Override
   public VertexConsumer setColor(int red, int green, int blue, int alpha) {
      this.writeInt(this.colorElement, this.colorOffset, 0, red);
      this.writeInt(this.colorElement, this.colorOffset, 1, green);
      this.writeInt(this.colorElement, this.colorOffset, 2, blue);
      this.writeInt(this.colorElement, this.colorOffset, 3, alpha);
      return this;
   }

   @Override
   public VertexConsumer setColor(float red, float green, float blue, float alpha) {
      this.writeFloat(this.colorElement, this.colorOffset, 0, red);
      this.writeFloat(this.colorElement, this.colorOffset, 1, green);
      this.writeFloat(this.colorElement, this.colorOffset, 2, blue);
      this.writeFloat(this.colorElement, this.colorOffset, 3, alpha);
      return this;
   }

   @Override
   public VertexConsumer setColor(int color) {
      return this.setColor((color >> 16) & 0xFF, (color >> 8) & 0xFF, color & 0xFF, (color >> 24) & 0xFF);
   }

   @Override
   public VertexConsumer setWhiteAlpha(int alpha) {
      if (this.colorElement != null && this.colorElement.count() >= 4) {
         this.writeInt(this.colorElement, this.colorOffset, 3, alpha);
      }
      return this;
   }

   /** Метод 26.x: ширина линии для отладочных линий; в формате без LineWidth игнорируется. */
   public VertexConsumer setLineWidth(float width) {
      this.writeFloat(this.lineWidthElement, this.lineWidthOffset, 0, width);
      return this;
   }

   @Override
   public VertexConsumer setUv(float u, float v) {
      this.writeFloat(this.uv0Element, this.uv0Offset, 0, u);
      this.writeFloat(this.uv0Element, this.uv0Offset, 1, v);
      return this;
   }

   @Override
   public VertexConsumer setUv1(int u, int v) {
      this.writeInt(this.uv1Element, this.uv1Offset, 0, u & 0xFFFF);
      this.writeInt(this.uv1Element, this.uv1Offset, 1, v & 0xFFFF);
      return this;
   }

   @Override
   public VertexConsumer setUv2(int u, int v) {
      this.writeInt(this.uv2Element, this.uv2Offset, 0, u & 0xFFFF);
      this.writeInt(this.uv2Element, this.uv2Offset, 1, v & 0xFFFF);
      return this;
   }

   @Override
   public VertexConsumer setNormal(float x, float y, float z) {
      this.writeFloat(this.normalElement, this.normalOffset, 0, x);
      this.writeFloat(this.normalElement, this.normalOffset, 1, y);
      this.writeFloat(this.normalElement, this.normalOffset, 2, z);
      return this;
   }

   @Override
   public VertexConsumer setNormal(PoseStack.Pose pose, float x, float y, float z) {
      Vector3f transformed = pose.transformNormal(x, y, z, new Vector3f());
      return this.setNormal(transformed.x, transformed.y, transformed.z);
   }

   @Override
   public VertexConsumer setNormal(PoseStack.Pose pose, Vector3f vector) {
      return this.setNormal(pose, vector.x, vector.y, vector.z);
   }

   public VertexConsumer setNormal(PoseStack.Pose pose, Vector3fc vector) {
      return this.setNormal(pose, vector.x(), vector.y(), vector.z());
   }

   @Override
   public VertexConsumer setLight(int packedLight) {
      return this.setUv2(packedLight & 0xFFFF, (packedLight >> 16) & 0xFFFF);
   }

   @Override
   public VertexConsumer setOverlay(int packedOverlay) {
      return this.setUv1(packedOverlay & 0xFFFF, (packedOverlay >> 16) & 0xFFFF);
   }

   @Override
   public void putBulkData(PoseStack.Pose pose, BakedQuad quad, float r, float g, float b, float a, int light, int overlay) {
      int[] vertices = quad.getVertices();
      this.putBulkDataInternal(pose, vertices, r, g, b, a, light, overlay, quad.isTinted() ? quad.getTintIndex() : -1, quad);
   }

   @Override
   public void putBulkData(PoseStack.Pose pose, BakedQuad quad, float[] brightness, float r, float g, float b, float a, int[] indices, int overlay, boolean shade) {
      int[] vertices = quad.getVertices();
      int tint = quad.isTinted() ? quad.getTintIndex() : -1;
      for (int i = 0; i < indices.length; i++) {
         int stride = 8;
         int base = indices[i] * stride;
         float x = Float.intBitsToFloat(vertices[base]);
         float y = Float.intBitsToFloat(vertices[base + 1]);
         float z = Float.intBitsToFloat(vertices[base + 2]);
         int color = vertices[base + 3];
         float u = Float.intBitsToFloat(vertices[base + 4]);
         float v = Float.intBitsToFloat(vertices[base + 5]);
         int packedLight = brightness != null ? packLight(brightness[i] * 15.0F) : 15728880;
         this.addVertex(pose, x, y, z)
             .setColor(tint >= 0 ? (tintColor(color, r, g, b, a)) : color)
             .setUv(u, v)
             .setOverlay(overlay)
             .setLight(packedLight);
         if (this.normalElement != null) {
            int normalPacked = vertices.length > base + 6 ? vertices[base + 6] : 0;
            this.setNormal(decodeNormal(normalPacked));
         }
      }
   }

   private void putBulkDataInternal(PoseStack.Pose pose, int[] vertices, float r, float g, float b, float a, int light, int overlay, int tint, BakedQuad quad) {
      for (int i = 0; i < 4; i++) {
         int base = i * 8;
         float x = Float.intBitsToFloat(vertices[base]);
         float y = Float.intBitsToFloat(vertices[base + 1]);
         float z = Float.intBitsToFloat(vertices[base + 2]);
         int color = vertices[base + 3];
         float u = Float.intBitsToFloat(vertices[base + 4]);
         float v = Float.intBitsToFloat(vertices[base + 5]);
         this.addVertex(pose, x, y, z)
             .setColor(tint >= 0 ? tintColor(color, r, g, b, a) : color)
             .setUv(u, v)
             .setOverlay(overlay)
             .setLight(light);
         if (this.normalElement != null && vertices.length > base + 6) {
            this.setNormal(decodeNormal(vertices[base + 6]));
         }
      }
   }

   private static int tintColor(int color, float r, float g, float b, float a) {
      int cr = Math.round(((color >> 16) & 0xFF) * r);
      int cg = Math.round(((color >> 8) & 0xFF) * g);
      int cb = Math.round((color & 0xFF) * b);
      return (Math.round(a * 255.0F) << 24) | (cr << 16) | (cg << 8) | cb;
   }

   private static int packLight(float brightness) {
      int v = Math.max(0, Math.min(15, Math.round(brightness)));
      return (v << 4) | 15728880;
   }

   private static Vector3f decodeNormal(int packed) {
      float x = ((packed >> 24 & 0xFF) - 127.0F) / 127.0F;
      float y = ((packed >> 16 & 0xFF) - 127.0F) / 127.0F;
      float z = ((packed >> 8 & 0xFF) - 127.0F) / 127.0F;
      return new Vector3f(x, y, z);
   }

   public MeshData build() {
      this.ensureBuilding();
      this.endVertex();
      MeshData mesh;
      if (this.vertexCount == 0) {
         mesh = null;
      } else {
         ByteBufferBuilder.Result result = this.output.build();
         if (result == null) {
            mesh = null;
         } else {
            int indexCount = this.topology.indexCount(this.vertexCount);
            IndexType indexType = IndexType.least(this.vertexCount);
            mesh = new MeshData(result, new MeshData.DrawState(this.format, this.vertexCount, indexCount, this.topology, indexType));
         }
      }
      this.building = false;
      this.vertexPointer = -1L;
      this.vertexCount = 0;
      return mesh;
   }

   public MeshData buildOrThrow() {
      MeshData mesh = this.build();
      if (mesh == null) {
         throw new IllegalStateException("No vertices to build");
      }
      return mesh;
   }
}
