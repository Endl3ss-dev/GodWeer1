package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import java.nio.ByteBuffer;

public final class GpuStaging {
   private static final long ЗБЩ = 4L;

   public static GpuBufferSlice uploadVertices(ByteBuffer vertices, int vertexSize) {
      GpuDevice var2 = RenderSystem.getDevice();
      return var2.createCommandEncoder().transientMemory().uploadStaging(vertices, 4L, 32, (long)vertices.remaining(), (long)vertexSize);
   }

   private GpuStaging() {
   }

   public static GpuBufferSlice uploadUniforms(ByteBuffer uniforms) {
      GpuDevice var1 = RenderSystem.getDevice();
      long var2 = (long)var1.getDeviceInfo().limits().minUniformOffsetAlignment();
      return var1.createCommandEncoder().transientMemory().uploadStaging(uniforms, var2, 128);
   }
}
