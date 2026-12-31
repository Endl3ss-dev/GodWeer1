package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.minecraft.client.renderer.Projection;
import net.minecraft.client.renderer.ProjectionMatrixBuffer;

public final class OrthographicProjectionBuffer implements AutoCloseable {
   private final Projection projection = new Projection();
   private final ProjectionMatrixBuffer buffer;
   private final float nearPlane;
   private final float farPlane;
   private final boolean invertY;

   @Override
   public void close() {
      this.buffer.close();
   }

   public GpuBufferSlice getBuffer(float width, float height) {
      this.projection.setupOrtho(this.nearPlane, this.farPlane, width, height, this.invertY);
      return this.buffer.getBuffer(this.projection);
   }

   public OrthographicProjectionBuffer(String label, float near, float far, boolean inverted) {
      this.buffer = new ProjectionMatrixBuffer(label);
      this.nearPlane = near;
      this.farPlane = far;
      this.invertY = inverted;
   }
}
