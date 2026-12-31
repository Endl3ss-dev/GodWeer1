package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.QuadInstance;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.client.resources.model.geometry.BakedQuad.MaterialInfo;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class BlockChangeAnimationRenderer {
   private static final int ГЫ = 48;
   private static final long 必з = 0L;
   private static final long 必р = 0L;
   private static final long 必Г = 0L;
   private static final long Неш = 32L;
   private final ArrayDeque<BlockChangeAnimationRenderer.BlockAnimation> А = new ArrayDeque<>();
   private ClientLevel Б;
   private static final String Нец = new String("Ломание Блоков");
   private static final String НМЕ = new String("Поставка Блоков");
   private static final int НМЗ = 16777215;
   private static final double НМН = 4096.0;
   private static final long НМЩ = 680000000L;
   private static final long НМа = 520000000L;
   private static final double НМс = 4096.0;
   private static final double НМх = 0.25;
   private static final float НМ必 = 75.0F;
   private static final float НМП = 18.0F;
   private static final float НМф = 0.08F;
   private static final float НМл = 2.70158F;
   private static final float НМД = 1.70158F;
   private static final double НМШ = -0.18;
   private static final double НМР = -0.5;
   private static final double НМз = -0.5;
   private static final double НМр = -0.5;
   private static final int НМГ = 16777215;
   private static final float НМт = 0.5F;
   private static final float НМА = 0.8F;
   private static final float НМг = 0.6F;
   private static final float НМЖ = 255.0F;
   private static final double НМЭ = 0.1;
   private static final float НМЙ = -6.0F;
   private static final float НМФ = 12.0F;
   private static final float НМЮ = 0.3F;
   private static final double НМъ = 0.004;
   private static final double НМЛ = 3.0;
   private static final double НМO = 0.012;
   private static final float НМТ = 0.85F;
   private static final float НМЧ = 0.7F;
   private static final float НМв = 0.4F;
   private static final double НМж = 0.12;
   private static final float НМщ = 0.4F;
   private static final float НМ7 = 0.65F;
   private static final float НМl = 0.5F;
   private static final double НМо = 2.3999632297;
   private static final long НМЪ = 15L;
   private static final double НМй = 0.55;
   private static final double НМЯ = 0.16;
   private static final double НМЦ = 0.5;
   private static final double НМ4 = 0.5;
   private static final double НМя = 0.25;
   private static final double НМ5 = 0.25;
   private static final double НМэ = 0.65;
   private static final double НМ2 = 0.12;
   private static final double НМ6 = 1.25;
   private static final double НМ8 = 0.045;
   private static final double НМю = 0.014;
   private static final float НМм = 210.0F;
   private static final float НМь = 160.0F;
   private static final float НМи = 0.7F;
   private static final float НМе = 0.22F;
   private static final float НММ = 0.65F;
   private static final double НМч = Math.PI;
   private static final double НМп = 4.0;
   private static final double НМЫ = 0.5;
   private static final double НМ诶 = 1.5;
   private static final double НМБ = 0.35;
   private static final double НМ西 = 0.9;
   private static final double НМК = 0.78;
   private static final double НМ弟 = 0.18;
   private static final double НМО = 0.3;
   private static final double НМВ = 0.65;
   private static final double НМЬ = 0.3;
   private static final double НМУ = 0.045;
   private static final float НМб = 0.8F;
   private static final float НМС = 255.0F;
   private static final long НМд = 680000000L;
   private static final long НМИ = 520000000L;
   private static final long НМ9 = 680000000L;
   private static final long НМк = 700000000L;
   private static final ConcurrentHashMap<BlockPos, BlockState> ф = new ConcurrentHashMap<>();

   private static float method_32(BlockChangeAnimationRenderer.BlockAnimation var0, long var1) {
      return Math.min(1.0F, (float)(var1 - var0.started) / (float)(var0.breaking ? 680000000L : 520000000L));
   }

   public void clear() {
      for (BlockChangeAnimationRenderer.BlockAnimation var2 : this.А) {
         this.method_32(var2);
      }

      this.А.clear();
      ф.clear();
      this.Б = null;
   }

   private void method_32(
      WorldRenderEvent var1, VertexConsumer var2, VertexConsumer var3, BlockChangeAnimationRenderer.BlockAnimation var4, float var5, int var6
   ) {
      for (AABB var8 : var4.boxes) {
         if (var2 != null && var5 < 0.4F) {
            method_32(var1, var2, var8.move(var4.pos).inflate((double)var5 * 0.12), method_32(var6, (1.0F - var5 / 0.4F) * 0.65F, 0.5F));
         }
      }

      for (int var25 = 0; var25 < 12; var25++) {
         AABB var26 = var4.boxes.get(var25 % var4.boxes.size());
         double var9 = (double)var25 * 2.3999632297 + (double)(var4.pos.asLong() & 15L);
         double var11 = (double)var5 * (0.55 + (double)(var25 % 3) * 0.16);
         double var13 = (double)var4.pos.getX() + (var26.minX + var26.maxX) * 0.5 + Math.cos(var9) * var11;
         double var15 = (double)var4.pos.getZ() + (var26.minZ + var26.maxZ) * 0.5 + Math.sin(var9) * var11;
         double var17 = (double)var4.pos.getY()
            + var26.minY
            + var26.getYsize() * (0.25 + (double)(var25 % 3) * 0.25)
            + (0.65 + (double)(var25 % 4) * 0.12) * (double)var5
            - 1.25 * (double)var5 * (double)var5;
         double var19 = (0.045 + (double)(var25 % 3) * 0.014) * (double)(1.0F - var5);
         PoseStack var21 = var1.getPoseStack();
         var21.pushPose();

         try {
            var21.translate(var13 - var1.getCameraPosition().x, var17 - var1.getCameraPosition().y, var15 - var1.getCameraPosition().z);
            var21.mulPose(Axis.YP.rotationDegrees((float)(var25 * 37) + var5 * 210.0F));
            var21.mulPose(Axis.XP.rotationDegrees((float)(var25 * 19) + var5 * 160.0F));
            if (var3 != null) {
               WorldGeometryRenderer.drawBox(
                  var21, var3, Vec3.ZERO, -var19, -var19, -var19, var19, var19, var19, method_32(var6, (1.0F - var5) * 0.7F, (float)(var25 % 3) * 0.22F), true
               );
            }

            if (var2 != null) {
               WorldGeometryRenderer.drawBoxOutlineWithNormals(
                  var21, var2, Vec3.ZERO, -var19, -var19, -var19, var19, var19, var19, method_32(var6, 1.0F - var5, 0.65F)
               );
            }
         } finally {
            var21.popPose();
         }
      }

      if (var2 != null) {
         this.method_32(var1, var2, var4, var5, var6, true);
      }
   }

   private void method_32(WorldRenderEvent var1, long var2, int var4) {
      for (BlockChangeAnimationRenderer.BlockAnimation var6 : this.А) {
         float var7 = method_32(var6, var2);
         this.method_32(var1, var6, var7);
      }

      VertexConsumer var9 = var1.getBuffers().getBuffer(RenderTypes.lines());

      for (BlockChangeAnimationRenderer.BlockAnimation var12 : this.А) {
         if (!(Vec3.atCenterOf(var12.pos).distanceToSqr(var1.getCameraPosition()) > 4096.0)) {
            float var8 = method_32(var12, var2);
            if (var12.breaking) {
               this.method_32(var1, var9, null, var12, var8, var4);
            } else {
               this.method_32(var1, var9, var12, var8, var4);
            }
         }
      }

      VertexConsumer var11 = var1.getBuffers().getBuffer(RenderTypes.debugQuads());

      for (BlockChangeAnimationRenderer.BlockAnimation var14 : this.А) {
         if (var14.breaking) {
            this.method_32(var1, null, var11, var14, method_32(var14, var2), var4);
         }
      }
   }

   private static void Е(BlockPos var0) {
      Minecraft var1 = Minecraft.getInstance();
      if (var1.level != null) {
         var1.levelExtractor.setBlocksDirty(var0.getX(), var0.getY(), var0.getZ(), var0.getX(), var0.getY(), var0.getZ());
      }
   }

   public static boolean Ц(BlockPos var0, BlockState var1) {
      return ф.get(var0) == var1;
   }

   private void method_32(WorldRenderEvent var1, VertexConsumer var2, BlockChangeAnimationRenderer.BlockAnimation var3, float var4, int var5, boolean var6) {
      Vec3 var7 = Vec3.atCenterOf(var3.pos);

      for (int var8 = 0; var8 < 8; var8++) {
         double var9 = (double)var8 * Math.PI / 4.0 + (double)var4 * (var6 ? 0.5 : 1.5);
         double var11 = var6 ? 0.35 + (double)var4 * 0.9 : 0.78 - (double)var4 * 0.18;
         double var13 = var7.x + Math.cos(var9) * var11;
         double var15 = var7.z + Math.sin(var9) * var11;
         double var17 = var7.y + (var6 ? (double)var4 * 0.3 : (double)var4 * 0.65 - 0.3);
         double var19 = 0.045 * (double)(1.0F - var4);
         method_32(
            var1,
            var2,
            new AABB(var13 - var19, var17 - var19, var15 - var19, var13 + var19, var17 + var19, var15 + var19),
            method_32(var5, (1.0F - var4) * (1.0F - var4), 0.8F)
         );
      }
   }

   public void method_32(WorldRenderEvent var1, BetterMinecraftModule var2) {
      this.method_32(var2);
      if (this.Б != null && !this.А.isEmpty()) {
         int var3 = ThemeEditor.Я(ThemeColorRole.MAIN) & 16777215;
         long var4 = System.nanoTime();
         this.method_32(var1, var4, var3);
      }
   }

   public void method_32(BetterMinecraftModule var1) {
      ClientLevel var2 = Minecraft.getInstance().level;
      if (var2 != this.Б) {
         this.clear();
         this.Б = var2;
      }

      long var3 = System.nanoTime();
      this.А.removeIf(var5 -> {
         long var6 = var3 - var5.started;
         boolean var8 = !method_32(var1, var5.breaking) || !var5.breaking && var2.getBlockState(var5.pos) != var5.state;
         if (var8 || var6 >= (var5.breaking ? 680000000L : 520000000L)) {
            this.method_32(var5);
         }

         return var8 || var6 >= (var5.breaking ? 680000000L : 700000000L);
      });
   }

   private static int method_32(int var0, float var1, float var2) {
      int var3 = var0 >> 16 & 0xFF;
      int var4 = var0 >> 8 & 0xFF;
      int var5 = var0 & 0xFF;
      return Math.round(255.0F * var1) << 24
         | Math.round((float)var3 + (float)(255 - var3) * var2) << 16
         | Math.round((float)var4 + (float)(255 - var4) * var2) << 8
         | Math.round((float)var5 + (float)(255 - var5) * var2);
   }

   private static void method_32(WorldRenderEvent var0, VertexConsumer var1, AABB var2, int var3) {
      WorldGeometryRenderer.drawBoxOutlineWithNormals(
         var0.getPoseStack(), var1, var0.getCameraPosition(), var2.minX, var2.minY, var2.minZ, var2.maxX, var2.maxY, var2.maxZ, var3
      );
   }

   private void method_32(BlockChangeAnimationRenderer.BlockAnimation var1) {
      if (!var1.breaking && ф.remove(var1.pos, var1.state) && this.Б == Minecraft.getInstance().level) {
         Е(var1.pos);
      }
   }

   private void method_32(WorldRenderEvent var1, VertexConsumer var2, BlockChangeAnimationRenderer.BlockAnimation var3, float var4, int var5) {
      double var6 = 0.1 * Math.exp((double)(-6.0F * var4)) * Math.cos((double)(var4 * 12.0F));
      int var8 = method_32(var5, (1.0F - var4) * (1.0F - var4), 0.3F);

      for (AABB var10 : var3.boxes) {
         AABB var11 = var10.move(var3.pos).inflate(0.004 + Math.max(0.0, var6));
         method_32(var1, var2, var11, var8);
         double var12 = var11.minY + var11.getYsize() * (1.0 - Math.pow((double)(1.0F - var4), 3.0));
         method_32(var1, var2, new AABB(var11.minX, var12, var11.minZ, var11.maxX, var12 + 0.012, var11.maxZ), method_32(var5, (1.0F - var4) * 0.85F, 0.7F));
      }

      this.method_32(var1, var2, var3, var4, var5, false);
   }

   private static List<BakedQuad> method_32(BlockState var0, BlockPos var1) {
      BlockStateModel var2 = Minecraft.getInstance().getModelManager().getBlockStateModelSet().get(var0);
      ArrayList<BlockStateModelPart> var3 = new ArrayList<>();
      var2.collectParts(RandomSource.create(var0.getSeed(var1)), var3);
      ArrayList var4 = new ArrayList();

      for (BlockStateModelPart var6 : var3) {
         var4.addAll(var6.getQuads(null));

         for (Direction var10 : Direction.values()) {
            var4.addAll(var6.getQuads(var10));
         }
      }

      return List.copyOf(var4);
   }

   public static void method_32(Level var0, Player var1, BlockPos var2, BlockState var3, boolean var4) {
      Minecraft var5 = Minecraft.getInstance();
      if (var0 == var5.level && var1 != null && var1 == var5.player && !var3.isAir() && !BotWorldContexts.isBackgroundContext()) {
         DimasikClient var6 = DimasikClient.getInstance();
         if (var6 != null && var6.getManagers() != null && var6.getManagers().getModules() != null) {
            BetterMinecraftModule var7 = var6.getManagers().getModules().getBetterMinecraft();
            if (var7 != null && var7.isEnabled() && method_32(var7, var4)) {
               BlockChangeAnimationRenderer var8 = var7.blockChangeAnimationRenderer;
               var8.method_32(var7);
               List<AABB> var9 = var3.getShape(var0, var2).toAabbs();
               if (!var9.isEmpty()) {
                  var8.А.removeIf(var2xx -> {
                     if (!var2xx.pos.equals(var2)) {
                        return false;
                     } else {
                        var8.method_32(var2xx);
                        return true;
                     }
                  });
                  List<BakedQuad> var10 = method_32(var3, var2);
                  if (!var10.isEmpty()) {
                     if (var8.А.size() >= 48) {
                        var8.method_32(var8.А.removeFirst());
                     }

                     var8.А
                        .addLast(
                           new BlockChangeAnimationRenderer.BlockAnimation(
                              var2.immutable(), var3, var9.stream().limit(32L).toList(), var10, var4, System.nanoTime()
                           )
                        );
                     if (!var4) {
                        ф.put(var2.immutable(), var3);
                        Е(var2);
                     }
                  }
               }
            }
         }
      }
   }

   private void method_32(WorldRenderEvent var1, BlockChangeAnimationRenderer.BlockAnimation var2, float var3) {
      if (!var2.quads.isEmpty() && !(Vec3.atCenterOf(var2.pos).distanceToSqr(var1.getCameraPosition()) > 4096.0)) {
         PoseStack var4 = var1.getPoseStack();
         var4.pushPose();

         try {
            Vec3 var5 = Vec3.atCenterOf(var2.pos).subtract(var1.getCameraPosition());
            var4.translate(var5.x, var5.y, var5.z);
            float var7 = 1.0F;
            float var6;
            if (var2.breaking) {
               var6 = (1.0F - var3) * (1.0F - var3);
               var4.translate(0.0, 0.25 * (double)var3, 0.0);
               var4.mulPose(Axis.YP.rotationDegrees(var3 * 75.0F));
               var4.mulPose(Axis.ZP.rotationDegrees(var3 * 18.0F));
               var7 = 1.0F - var3;
            } else {
               float var8 = var3 - 1.0F;
               var6 = Math.max(0.08F, 1.0F + 2.70158F * var8 * var8 * var8 + 1.70158F * var8 * var8);
               var4.translate(0.0, -0.18 * (double)(1.0F - var3) * (double)(1.0F - var3), 0.0);
            }

            var4.scale(var6, var6, var6);
            var4.translate(-0.5, -0.5, -0.5);
            Minecraft var23 = Minecraft.getInstance();
            int var9 = LightCoordsUtil.pack(this.Б.getBrightness(LightLayer.BLOCK, var2.pos), this.Б.getBrightness(LightLayer.SKY, var2.pos));
            QuadInstance var10 = new QuadInstance();
            var10.setLightCoords(var9);
            var10.setOverlayCoords(OverlayTexture.NO_OVERLAY);

            for (BakedQuad var12 : var2.quads) {
               MaterialInfo var13 = var12.materialInfo();
               int var14 = 16777215;
               if (var13.isTinted()) {
                  BlockTintSource var15 = var23.getBlockColors().getTintSource(var2.state, var13.tintIndex());
                  if (var15 != null) {
                     var14 = var15.colorInWorld(var2.state, this.Б, var2.pos);
                  }
               }

               float var10000;
               if (!var13.shade()) {
                  var10000 = 1.0F;
               } else {
                  switch (var12.direction()) {
                     case DOWN:
                        var10000 = 0.5F;
                        break;
                     case UP:
                        var10000 = 1.0F;
                        break;
                     case NORTH:
                     case SOUTH:
                        var10000 = 0.8F;
                        break;
                     case WEST:
                     case EAST:
                        var10000 = 0.6F;
                        break;
                     default:
                        throw new MatchException(null, null);
                  }
               }

               int var16 = Math.round((float)(var14 >> 16 & 0xFF) * var10000);
               int var17 = Math.round((float)(var14 >> 8 & 0xFF) * var10000);
               int var18 = Math.round((float)(var14 & 0xFF) * var10000);
               var10.setColor(Math.round(var7 * 255.0F) << 24 | var16 << 16 | var17 << 8 | var18);
               VertexConsumer var19 = var1.getBuffers()
                  .getBuffer(var2.breaking ? RenderTypes.entityTranslucent(var13.sprite().atlasLocation()) : var13.itemRenderType());
               var19.putBakedQuad(var4.last(), var12, var10);
            }
         } finally {
            var4.popPose();
         }
      }
   }

   private static boolean method_32(BetterMinecraftModule var0, boolean var1) {
      return var0.animatedElementsSetting.isSelected(var1 ? Нец : НМЕ);
   }

   private static record BlockAnimation(BlockPos pos, BlockState state, List<AABB> boxes, List<BakedQuad> quads, boolean breaking, long started) {
   }
}
