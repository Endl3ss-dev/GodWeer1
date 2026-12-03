package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.sprite.Material.Baked;
import net.minecraft.resources.Identifier;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public final class RenderTextureUtils {
   private static final String аэи = new String("This is a utility class and cannot be instantiated");
   private static final ItemStackRenderState itemState = new ItemStackRenderState();
   private static final RandomSource random = RandomSource.create();

   public static Identifier getItemParticleTexture(ItemStack stack) {
      Minecraft client = Minecraft.getInstance();
      client.getItemModelResolver().updateForTopItem(itemState, stack, ItemDisplayContext.GUI, client.level, null, 0);
      Baked material = itemState.pickParticleMaterial(random);
      TextureAtlasSprite sprite = material == null ? null : material.sprite();
      if (sprite == null) {
         return null;
      } else {
         Identifier spriteId = sprite.contents().name();
         return Identifier.fromNamespaceAndPath(spriteId.getNamespace(), "textures/" + spriteId.getPath() + ".png");
      }
   }

   public static Identifier getEntityTexture(LivingEntity entity) {
      if (entity instanceof AbstractClientPlayer player) {
         return player.getSkin().body().texturePath();
      } else {
         Minecraft client = Minecraft.getInstance();
         EntityRenderer renderer = client.getEntityRenderDispatcher().getRenderer(entity);
         if (renderer instanceof LivingEntityRenderer livingRenderer) {
            float tickDelta = client.getDeltaTracker().getGameTimeDeltaPartialTick(true);
            LivingEntityRenderState state = (LivingEntityRenderState)renderer.createRenderState(entity, tickDelta);
            return livingRenderer.getTextureLocation(state);
         } else {
            return null;
         }
      }
   }

   private RenderTextureUtils() {
      throw new UnsupportedOperationException(аэи);
   }

   public static GpuTextureView getEntityTextureView(LivingEntity entity) {
      Identifier texture = getEntityTexture(entity);
      return texture == null ? null : Minecraft.getInstance().getTextureManager().getTexture(texture).getTextureView();
   }
}
