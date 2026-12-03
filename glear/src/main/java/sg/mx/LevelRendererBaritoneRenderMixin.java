package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.event.events.RenderEvent;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.resource.GraphicsResourceAllocator;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import org.joml.Matrix4fc;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({LevelRenderer.class})
public class LevelRendererBaritoneRenderMixin {
   @Inject(
      method = {"render"},
      at = {@At("RETURN")}
   )
   private void onStartHand(
      GraphicsResourceAllocator allocator,
      DeltaTracker deltaTracker,
      boolean renderBlockOutline,
      CameraRenderState cameraState,
      Matrix4fc viewMatrix,
      GpuBufferSlice cameraBuffer,
      Vector4f fogColor,
      boolean renderSky,
      CallbackInfo callback
   ) {
      for (IBaritone baritone : BaritoneAPI.getProvider().getAllBaritones()) {
         PoseStack pose = new PoseStack();
         pose.mulPose(viewMatrix);
         baritone.getGameEventHandler().onRenderPass(new RenderEvent(deltaTracker.getGameTimeDeltaPartialTick(false), pose, cameraState.projectionMatrix));
      }
   }
}
