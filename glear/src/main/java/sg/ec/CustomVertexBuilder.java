package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import sg.ec.compat.IndexType;
import sg.ec.compat.PrimitiveTopology;
import sg.ec.compat.ByteBufferBuilder;
import sg.ec.compat.MeshData;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.ByteBufferBuilder.Result;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import java.nio.ByteOrder;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import net.minecraft.util.ARGB;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.jspecify.annotations.Nullable;
import org.lwjgl.system.MemoryUtil;

public class CustomVertexBuilder {
   private static final int Гь = 16777215;
   private static final long 必л = 0L;
   private static final long 必Д = 0L;
   private static final long Нзь = -1L;
   private final ByteBufferBuilder buffer;
   private long vertexPointer = -1L;
   public int vertexCount;
   private final VertexFormat format;
   private final PrimitiveTopology topology;
   private final int vertexSize;
   private final int requiredElements;
   private int remainingElements;
   public boolean building = true;
   private static final String Нзи = new String("Position");
   private final VertexFormatElement[] elements;
   private static final String Нзе = new String("Cannot build mesh with no position element");
   private static final long НзМ = -1L;
   private static final String Нзч = new String("Not building!");
   private static final int Нзп = 16777215;
   private static final String НзЫ = new String("Trying to write too many vertices (>16777215) into BufferBuilder");
   private static final long Нз诶 = -1L;
   private static final String НзБ = new String("Not currently building vertex");
   private static final long Нз西 = -1L;
   private static final String НзК = new String(", ");
   private static final long Нз弟 = -1L;
   private static final long НзО = 2L;
   private static final long НзВ = 3L;
   private static final float НзЬ = 255.0F;
   private static final float НзУ = 255.0F;
   private static final float Нзб = 255.0F;
   private static final float НзС = 255.0F;
   private static final long Нзд = -1L;
   private static final long НзИ = -1L;
   private static final long Нз9 = 4L;
   private static final long Нзк = -1L;
   private static final long Нз3 = 4L;
   private static final long Нз衣 = -1L;
   private static final long НзХ = 4L;
   private static final long Нз1 = -1L;
   private static final long Нзн = 4L;
   private static final long Нз_ = 8L;
   private static final long Нз0 = 12L;
   private static final long Нзу = -1L;
   private static final long НзI = 4L;
   private static final long Нзы = 8L;
   private static final long Нзш = 12L;
   private static final long Нзц = 4L;
   private static final long НрЕ = 8L;
   private static final String НрЗ = new String("Position");
   private static final String НрН = new String("Color");
   private static final String НрЩ = new String("UV0");
   private static final String Нра = new String("Parameters");
   private static final String Нрс = new String("Size");
   private static final String Нрх = new String("Radius");
   private static final String Нр必 = new String("Scissor");
   private static final boolean LITTLE_ENDIAN = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN;
   private static final String[] ELEMENT_NAMES = new String[]{НрЗ, НрН, НрЩ, Нра, Нрс, Нрх, Нр必};

   private void endVertex() {
      if (this.vertexCount != 0) {
         if (this.remainingElements != 0) {
            String var3 = IntStream.range(0, ELEMENT_NAMES.length)
               .filter(var1x -> (this.remainingElements & var1x) != 0)
               .mapToObj(var0 -> ELEMENT_NAMES[var0])
               .collect(Collectors.joining(НзК));
            throw new IllegalStateException("Missing elements in vertex: " + var3);
         }

         if (this.topology == PrimitiveTopology.LINES) {
            long var1 = this.buffer.reserve(this.vertexSize);
            MemoryUtil.memCopy(var1 - (long)this.vertexSize, var1, (long)this.vertexSize);
            this.vertexCount++;
         }
      }
   }

   private long beginVertex() {
      this.ensureBuilding();
      this.endVertex();
      if (this.vertexCount >= 16777215) {
         throw new IllegalStateException(НзЫ);
      } else {
         this.vertexCount++;
         long var1 = this.buffer.reserve(this.vertexSize);
         this.vertexPointer = var1;
         return var1;
      }
   }

   @org.jspecify.annotations.NonNull
   public CustomVertexBuilder setScissor(float minX, float minY, float maxX, float maxY) {
      long var5 = this.takeElement(6);
      if (var5 != -1L) {
         MemoryUtil.memPutFloat(var5, minX);
         MemoryUtil.memPutFloat(var5 + 4L, minY);
         MemoryUtil.memPutFloat(var5 + 8L, maxX);
         MemoryUtil.memPutFloat(var5 + 12L, maxY);
      }

      return this;
   }

   @org.jspecify.annotations.NonNull
   public CustomVertexBuilder setColor(float red, float green, float blue, float alpha) {
      return this.setColor((int)(red * 255.0F), (int)(green * 255.0F), (int)(blue * 255.0F), (int)(alpha * 255.0F));
   }

   @org.jspecify.annotations.NonNull
   public CustomVertexBuilder addVertex(Matrix4fc matrix, float x, float y, float z) {
      Vector3f var5 = matrix.transformPosition(x, y, z, new Vector3f());
      return this.addVertex(var5.x(), var5.y(), var5.z());
   }

   @org.jspecify.annotations.NonNull
   public CustomVertexBuilder setColor(int argb) {
      long var2 = this.takeElement(1);
      if (var2 != -1L) {
         putColor(var2, argb);
      }

      return this;
   }

   @org.jspecify.annotations.NonNull
   public CustomVertexBuilder setRadii(float x, float y, float z, float w) {
      long var5 = this.takeElement(5);
      if (var5 != -1L) {
         MemoryUtil.memPutFloat(var5, x);
         MemoryUtil.memPutFloat(var5 + 4L, y);
         MemoryUtil.memPutFloat(var5 + 8L, z);
         MemoryUtil.memPutFloat(var5 + 12L, w);
      }

      return this;
   }

   @org.jspecify.annotations.NonNull
   public CustomVertexBuilder addVertex(float x, float y, float z) {
      VertexFormatElement var4 = this.elements[0];
      long var5 = this.beginVertex() + (long)this.format.getOffset(var4);
      this.remainingElements = this.requiredElements;
      putPosition(var5, x, y, z);
      return this;
   }

   public CustomVertexBuilder(ByteBufferBuilder buffer, PrimitiveTopology topology, VertexFormat format) {
      this.elements = new VertexFormatElement[ELEMENT_NAMES.length];
      // Порт 1.21.4: VertexFormat не имеет contains(String)/getElement(String) — имя -> элемент через getElements/getElementName.
      java.util.Map<String, VertexFormatElement> byName = new java.util.HashMap<>();
      for (VertexFormatElement element : format.getElements()) {
         byName.put(format.getElementName(element), element);
      }

      if (!byName.containsKey(Нзи)) {
         throw new IllegalArgumentException(Нзе);
      } else {
         this.buffer = buffer;
         this.topology = topology;
         this.format = format;
         this.vertexSize = format.getVertexSize();
         int var4 = 0;

         for (int var5 = 0; var5 < ELEMENT_NAMES.length; var5++) {
            String var6 = ELEMENT_NAMES[var5];
            VertexFormatElement var7 = byName.get(var6);
            if (var7 != null) {
               var4 |= 1 << var5;
            }

            this.elements[var5] = var7;
         }

         this.requiredElements = var4 & -2;
      }
   }

   @Nullable
   public MeshData build() {
      this.ensureBuilding();
      this.endVertex();
      MeshData var1 = this.buildMesh();
      this.building = false;
      this.vertexPointer = -1L;
      return var1;
   }

   private static void putColor(long address, int argb) {
      int var3 = ARGB.toABGR(argb);
      MemoryUtil.memPutInt(address, LITTLE_ENDIAN ? var3 : Integer.reverseBytes(var3));
   }

   @Nullable
   private MeshData buildMesh() {
      if (this.vertexCount == 0) {
         return null;
      } else {
         Result var1 = this.buffer.build();
         if (var1 == null) {
            return null;
         } else {
            int var2 = this.topology.indexCount(this.vertexCount);
            IndexType var3 = IndexType.least(this.vertexCount);
            return new MeshData(var1, new DrawState(this.format, this.vertexCount, var2, this.topology, var3));
         }
      }
   }

   private static void putPosition(long address, float x, float y, float z) {
      MemoryUtil.memPutFloat(address, x);
      MemoryUtil.memPutFloat(address + 4L, y);
      MemoryUtil.memPutFloat(address + 8L, z);
   }

   @org.jspecify.annotations.NonNull
   public CustomVertexBuilder setUv(float u, float v) {
      long var3 = this.takeElement(2);
      if (var3 != -1L) {
         MemoryUtil.memPutFloat(var3, u);
         MemoryUtil.memPutFloat(var3 + 4L, v);
      }

      return this;
   }

   private void ensureBuilding() {
      if (!this.building) {
         throw new IllegalStateException(Нзч);
      }
   }

   @org.jspecify.annotations.NonNull
   public CustomVertexBuilder setColor(int red, int green, int blue, int alpha) {
      long var5 = this.takeElement(1);
      if (var5 != -1L) {
         MemoryUtil.memPutByte(var5, (byte)red);
         MemoryUtil.memPutByte(var5 + 1L, (byte)green);
         MemoryUtil.memPutByte(var5 + 2L, (byte)blue);
         MemoryUtil.memPutByte(var5 + 3L, (byte)alpha);
      }

      return this;
   }

   @org.jspecify.annotations.NonNull
   public CustomVertexBuilder setParameters(float value, float mode) {
      long var3 = this.takeElement(3);
      if (var3 != -1L) {
         MemoryUtil.memPutFloat(var3, value);
         MemoryUtil.memPutFloat(var3 + 4L, mode);
      }

      return this;
   }

   @org.jspecify.annotations.NonNull
   public CustomVertexBuilder setSize(float width, float height) {
      long var3 = this.takeElement(4);
      if (var3 != -1L) {
         MemoryUtil.memPutFloat(var3, height);
         MemoryUtil.memPutFloat(var3 + 4L, width);
      }

      return this;
   }

   private long takeElement(int elementIndex) {
      int var2 = this.remainingElements;
      int var3 = var2 & ~(1 << elementIndex);
      VertexFormatElement var4 = this.elements[elementIndex];
      if (var3 != var2 && var4 != null) {
         this.remainingElements = var3;
         long var5 = this.vertexPointer;
         if (var5 == -1L) {
            throw new IllegalArgumentException(НзБ);
         } else {
            return var5 + (long)this.format.getOffset(var4);
         }
      } else {
         return -1L;
      }
   }
}
