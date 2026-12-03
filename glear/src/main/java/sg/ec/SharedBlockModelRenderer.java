package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.BlockModelRenderState;
import net.minecraft.client.renderer.block.model.BlockDisplayContext;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.world.level.block.state.BlockState;

public final class SharedBlockModelRenderer implements BlockModelSubmitter {
   public static final SharedBlockModelRenderer INSTANCE = new SharedBlockModelRenderer();
   private static final BlockDisplayContext DISPLAY_CONTEXT = BlockDisplayContext.create();
   private final BlockModelRenderState renderState = new BlockModelRenderState();
   private static final long MODEL_RANDOM_SEED = 42L;
   private static final long HAND_MODEL_RANDOM_SEED = 42L;
   private static final int FULL_BRIGHT_LIGHT = 15728880;

   public void submitModel(SubmitNodeCollector collector, PoseStack pose, BlockState state, int light, int overlay, int seed) {
      this.renderState.clear();
      Minecraft.getInstance().getModelManager().getBlockModelSet().get(state).update(this.renderState, state, DISPLAY_CONTEXT, 42L);
      this.renderState.submit(pose, collector, light, overlay, seed);
   }

   @Override
   public void submit(BlockState state, PoseStack pose, SubmitNodeCollector collector, int light, ClientLevel level, AbstractClientPlayer player) {
      this.renderState.clear();
      Minecraft.getInstance().getModelManager().getBlockModelSet().get(state).update(this.renderState, state, DISPLAY_CONTEXT, 42L);
      this.renderState.blockLightCoords = state.emissiveRendering() ? 15728880 : LightCoordsUtil.pack(state.getLightEmission(), 0);
      this.renderState.submit(pose, collector, light, OverlayTexture.NO_OVERLAY, 0);
   }
}
