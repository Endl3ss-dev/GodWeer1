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
import sg.ec.compat.SubmitNodeCollector;
import sg.ec.compat.BlockModelRenderState;
import sg.ec.compat.BlockDisplayContext;
import net.minecraft.client.renderer.texture.OverlayTexture;
import sg.ec.compat.LightCoordsUtil;
import net.minecraft.world.level.block.state.BlockState;

public final class SharedBlockModelRenderer implements BlockModelSubmitter {
   public static final SharedBlockModelRenderer INSTANCE = new SharedBlockModelRenderer();
   private static final BlockDisplayContext DISPLAY_CONTEXT = BlockDisplayContext.create();
   private final BlockModelRenderState renderState = new BlockModelRenderState();
   private static final long MODEL_RANDOM_SEED = 42L;
   private static final long HAND_MODEL_RANDOM_SEED = 42L;
   private static final int FULL_BRIGHT_LIGHT = 15728880;

   public void submitModel(SubmitNodeCollector collector, PoseStack pose, BlockState state, int light, int overlay, int seed) {
      this.fillQuads(state);
      this.renderState.submit(pose, collector, light, overlay, seed);
   }

   @Override
   public void submit(BlockState state, PoseStack pose, SubmitNodeCollector collector, int light, ClientLevel level, AbstractClientPlayer player) {
      this.fillQuads(state);
      this.renderState.blockLightCoords = state.emissiveRendering() ? 15728880 : LightCoordsUtil.pack(state.getLightEmission(), 0);
      this.renderState.submit(pose, collector, light, OverlayTexture.NO_OVERLAY, 0);
   }

   private void fillQuads(BlockState state) {
      this.renderState.clear();
      net.minecraft.client.resources.model.BakedModel model = Minecraft.getInstance().getModelManager().getBlockModelShaper().getBlockModel(state);
      if (model == null) {
         return;
      }
      net.minecraft.util.RandomSource random = net.minecraft.util.RandomSource.create(42L);
      this.renderState.quads.addAll(model.getQuads(state, null, random));
      for (net.minecraft.core.Direction direction : net.minecraft.core.Direction.values()) {
         this.renderState.quads.addAll(model.getQuads(state, direction, random));
      }
   }
}
