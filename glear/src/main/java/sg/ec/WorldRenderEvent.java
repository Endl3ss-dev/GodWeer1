package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.DeltaTracker;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public class WorldRenderEvent implements Event {
   private final DeltaTracker deltaTracker;
   private final PoseStack poseStack;
   private final WorldRenderBuffers buffers;
   private final Vec3 cameraPosition;
   private final float partialTick;
   private final Matrix4f projectionMatrix;
   private final Matrix4f viewRotationMatrix;

   public PoseStack getPoseStack() {
      return this.poseStack;
   }

   public Matrix4f getProjectionMatrix() {
      return this.projectionMatrix;
   }

   public Vec3 getCameraPosition() {
      return this.cameraPosition;
   }

   public Matrix4f getViewRotationMatrix() {
      return this.viewRotationMatrix;
   }

   public float getPartialTick() {
      return this.partialTick;
   }

   public WorldRenderEvent(
      DeltaTracker deltaTracker,
      PoseStack poseStack,
      WorldRenderBuffers buffers,
      Vec3 cameraPosition,
      float partialTick,
      Matrix4f projectionMatrix,
      Matrix4f viewRotationMatrix
   ) {
      this.deltaTracker = deltaTracker;
      this.poseStack = poseStack;
      this.buffers = buffers;
      this.cameraPosition = cameraPosition;
      this.partialTick = partialTick;
      this.projectionMatrix = projectionMatrix;
      this.viewRotationMatrix = viewRotationMatrix;
   }

   public DeltaTracker getDeltaTracker() {
      return this.deltaTracker;
   }

   public WorldRenderBuffers getBuffers() {
      return this.buffers;
   }
}
