package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;

public final class SantaHatRenderLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
   private static final String ЕО9 = new String("brim");
   private static final String ЕОк = new String("lower");
   private static final float А4 = -0.2892F;
   private static final float Ая = 0.0F;
   private static final float А5 = 0.0F;
   private static final float Аэ = 0.0F;
   private static final String ЕОХ = new String("upper");
   private static final float ЕОИ = 16.0F;
   private static final String ЕОу = new String("tip");
   private static final String ЕОI = new String("pom");
   private static final float ЕО3 = -0.2892F;
   private static final float ЕО衣 = -8.72718F;
   private static final String ЕВН = new String("santa_hat");
   private static final float ЕО1 = -1.03024F;
   private static final float ЕОн = -9.75039F;
   private static final float ЕО_ = 0.65F;
   private static final float ЕО0 = 0.5F;
   private static final String ЕВа = new String("tip");
   private static final String ЕВз = new String("upper");
   private static final float ЕОы = 16.0F;
   private static final float ЕОш = 16.0F;
   private static final float ЕОц = 16.0F;
   private static final float ЕВЕ = 16.0F;
   private static final float ЕВЗ = 0.01F;
   private static final String ЕВЮ = new String("lower");
   private static final float ЕВЩ = 90.0F;
   private static final String ЕВl = new String("pom");
   private static final float ЕВс = -2.5F;
   private static final float ЕВх = -5.0F;
   private static final float ЕВ必 = -1.5F;
   private static final float ЕВП = 3.0F;
   private static final float ЕВф = 3.0F;
   private static final float ЕВл = 3.0F;
   private static final float ЕВД = -0.53024F;
   private static final float ЕВШ = -10.61642F;
   private static final float ЕВР = -60.0F;
   private static final String ЕВ2 = new String("brim");
   private static final float ЕВр = -3.0F;
   private static final float ЕВГ = -3.0F;
   private static final float ЕВт = -3.0F;
   private static final float ЕВА = 6.0F;
   private static final float ЕВг = 4.0F;
   private static final float ЕВЖ = 6.0F;
   private static final float ЕВЭ = -1.03024F;
   private static final float ЕВЙ = -9.75039F;
   private static final float ЕВФ = -50.0F;
   private static final String ЕВЫ = new String("santa_hat");
   private static final float ЕВъ = -5.0F;
   private static final float ЕВЛ = -2.0F;
   private static final float ЕВO = -4.0F;
   private static final float ЕВТ = 9.0F;
   private static final float ЕВЧ = 3.0F;
   private static final float ЕВв = 8.0F;
   private static final float ЕВж = -0.2892F;
   private static final float ЕВщ = -8.72718F;
   private static final float ЕВ7 = -20.0F;
   private static final String ЕВ诶 = new String("dimasik");
   private static final float ЕВо = -3.09808F;
   private static final float ЕВЪ = -2.16987F;
   private static final float ЕВй = -2.0F;
   private static final float ЕВЯ = 4.0F;
   private static final float ЕВЦ = 4.0F;
   private static final float ЕВ4 = 4.0F;
   private static final float ЕВя = -5.78024F;
   private static final float ЕВ5 = -12.11642F;
   private static final float ЕВэ = 15.0F;
   private static final String ЕВБ = new String("textures/cosmetics/hats/santa_hat.png");
   private static final float ЕВ6 = -5.5F;
   private static final float ЕВ8 = -1.0F;
   private static final float ЕВю = -4.5F;
   private static final float ЕВм = 10.0F;
   private static final float ЕВь = 4.0F;
   private static final float ЕВи = 9.0F;
   private static final float ЕВе = 0.1F;
   private static final float ЕВМ = -0.2892F;
   private static final float ЕВч = -8.72718F;
   private static final float ЕВп = -15.0F;
   private static final Identifier Ет = Identifier.fromNamespaceAndPath(ЕВ诶, ЕВБ);
   private static final ModelPart З = bakeHat();
   private static final Map<Player, SantaHatRenderLayer.HatMotionState> НI = new WeakHashMap<>();

   private static ModelPart bakeHat() {
      MeshDefinition var0 = new MeshDefinition();
      PartDefinition sx = var0.getRoot()
         .addOrReplaceChild(ЕВН, CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, radians(90.0F), 0.0F));
      sx.addOrReplaceChild(
         ЕВа,
         CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -5.0F, -1.5F, 3.0F, 3.0F, 3.0F),
         PartPose.offsetAndRotation(-0.53024F, -10.61642F, 0.0F, 0.0F, 0.0F, radians(-60.0F))
      );
      sx.addOrReplaceChild(
         ЕВз,
         CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 4.0F, 6.0F),
         PartPose.offsetAndRotation(-1.03024F, -9.75039F, 0.0F, 0.0F, 0.0F, radians(-50.0F))
      );
      sx.addOrReplaceChild(
         ЕВЮ,
         CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -2.0F, -4.0F, 9.0F, 3.0F, 8.0F),
         PartPose.offsetAndRotation(-0.2892F, -8.72718F, 0.0F, 0.0F, 0.0F, radians(-20.0F))
      );
      sx.addOrReplaceChild(
         ЕВl,
         CubeListBuilder.create().texOffs(0, 16).addBox(-3.09808F, -2.16987F, -2.0F, 4.0F, 4.0F, 4.0F),
         PartPose.offsetAndRotation(-5.78024F, -12.11642F, 0.0F, 0.0F, 0.0F, radians(15.0F))
      );
      sx.addOrReplaceChild(
         ЕВ2,
         CubeListBuilder.create().texOffs(0, 16).addBox(-5.5F, -1.0F, -4.5F, 10.0F, 4.0F, 9.0F, new CubeDeformation(0.1F)),
         PartPose.offsetAndRotation(-0.2892F, -8.72718F, 0.0F, 0.0F, 0.0F, radians(-15.0F))
      );
      return LayerDefinition.create(var0, 64, 32).bakeRoot().getChild(ЕВЫ);
   }

   private static void bend(PoseStack var0, float var1, float var2, float var3, float var4) {
      var0.translate(var1 / 16.0F, var2 / 16.0F, 0.0F);
      var0.mulPose(Axis.XP.rotationDegrees(var3));
      var0.mulPose(Axis.ZP.rotationDegrees(var4));
      var0.translate(-var1 / 16.0F, -var2 / 16.0F, 0.0F);
   }

   private static void submitPart(String var0, PoseStack var1, SubmitNodeCollector var2, RenderType var3, int var4) {
      var2.submitModelPart(З.getChild(var0), var1, var3, var4, OverlayTexture.NO_OVERLAY, null);
   }

   private static float radians(float var0) {
      return (float)Math.toRadians((double)var0);
   }

   public SantaHatRenderLayer(RenderLayerParent<AvatarRenderState, PlayerModel> var1) {
      super(var1);
   }

   public void submit(PoseStack var1, SubmitNodeCollector var2, int var3, AvatarRenderState var4, float var5, float var6) {
      Minecraft var7 = Minecraft.getInstance();
      if (var7.player != null
         && var7.level != null
         && !var4.isInvisible
         && !var4.isSpectator
         && !UnhookState.诶Б()
         && var7.level.getEntity(var4.id) instanceof Player var8
         && shouldWearHat(var8, var7.player)) {
         SantaHatRenderLayer.HatMotionState var15 = НI.computeIfAbsent(var8, var0 -> new SantaHatRenderLayer.HatMotionState());
         var15.Е(var8, var4.bodyRot + var4.yRot, var7.isPaused());
         Object var10 = ModelBendingRenderer.pushOwnerForPart(((PlayerModel)this.getParentModel()).root());
         var1.pushPose();

         try {
            ((PlayerModel)this.getParentModel()).head.translateAndRotate(var1);
            var1.translate(0.0F, -Mth.clamp(var15.Щ.сЛ, 0.0F, 1.0F) / 16.0F, 0.0F);
            З.translateAndRotate(var1);
            RenderType var11 = RenderTypes.entityCutout(Ет);
            submitPart(ЕО9, var1, var2, var11, var3);
            submitPart(ЕОк, var1, var2, var11, var3);
            bend(var1, -0.2892F, -8.72718F, var15.З.сЛ, var15.Н.сЛ);
            submitPart(ЕОХ, var1, var2, var11, var3);
            bend(var1, -1.03024F, -9.75039F, var15.З.сЛ * 0.65F, var15.Н.сЛ * 0.5F);
            submitPart(ЕОу, var1, var2, var11, var3);
            submitPart(ЕОI, var1, var2, var11, var3);
         } finally {
            var1.popPose();
            ModelBendingRenderer.setCurrentOwner(var10);
         }
      }
   }

   private static boolean shouldWearHat(Player var0, Player var1) {
      return var0.getUUID().equals(var1.getUUID())
         ? !CosmeticSettings.areHatsEnabled() && CosmeticSettings.getHatProgress() < 0.01F
         : CosmeticSettings.isPartyCosmeticsEnabled()
            && PartyController.method_418__lPc430LIkyo22MjR_waxm6x().method_418__boolean(var0.getUUID(), var0.getGameProfile().name());
   }

   private static final class HatAngles {
      private static final float съ = 16.0F;
      private float сЛ;
      private float сO;
      private static final float Зю5 = 16.0F;
      private static final float Зюэ = -16.0F;
      private static final float Зю2 = 16.0F;

      private void 西(float var1, float var2) {
         float var3 = this.сЛ - var1;
         float sx = this.сO + 16.0F * var3;
         float sxx = (float)Math.exp((double)(-16.0F * var2));
         this.сЛ = var1 + (var3 + sx * var2) * sxx;
         this.сO = (this.сO - 16.0F * sx * var2) * sxx;
      }

      private void Н7() {
         this.сЛ = 0.0F;
         this.сO = 0.0F;
      }
   }

   private static final class HatMotionState {
      private static final float 必3 = 1.0F;
      private final SantaHatRenderLayer.HatAngles З = new SantaHatRenderLayer.HatAngles();
      private final SantaHatRenderLayer.HatAngles Н = new SantaHatRenderLayer.HatAngles();
      private final SantaHatRenderLayer.HatAngles Щ = new SantaHatRenderLayer.HatAngles();
      private long НУ;
      private static final float юЩ = 1.0E-9F;
      private static final float юа = 0.3F;
      private static final double юс = 16.0;
      private static final float юх = 0.04F;
      private static final float ю必 = 65.0F;
      private static final float юП = 48.0F;
      private static final float юф = 100.0F;
      private static final float юл = -28.0F;
      private static final float юД = 28.0F;
      private static final float юШ = 52.0F;
      private static final float юР = -14.0F;
      private static final float юз = 14.0F;
      private static final float юр = 2.5F;

      private void Е(Player var1, float var2, boolean var3) {
         long var4 = System.nanoTime();
         float sx = this.НУ == 0L ? 0.0F : (float)(var4 - this.НУ) * 1.0E-9F;
         this.НУ = var4;
         if (!var3 && !(sx <= 0.0F)) {
            double sxx = var1.getX() - var1.xo;
            double sxxx = var1.getY() - var1.yo;
            double sxxxx = var1.getZ() - var1.zo;
            if (!(sx > 0.3F) && !(sxx * sxx + sxxx * sxxx + sxxxx * sxxxx > 16.0)) {
               float sxxxxx = SantaHatRenderLayer.radians(var2);
               float sxxxxxx = Mth.sin((double)sxxxxx);
               float sxxxxxxx = Mth.cos((double)sxxxxx);
               float sxxxxxxxx = (float)(sxx * (double)sxxxxxxx + sxxxx * (double)sxxxxxx);
               float sxxxxxxxxx = (float)(sxxxx * (double)sxxxxxxx - sxx * (double)sxxxxxx);
               float sxxxxxxxxxx = var1.onGround() ? 0.0F : Math.max(0.0F, (float)(-sxxx) - 0.04F);
               float sxxxxxxxxxxx = Math.min(sxxxxxxxxxx * 65.0F, 48.0F);
               this.З.西(Mth.clamp(sxxxxxxxx * 100.0F, -28.0F, 28.0F), sx);
               this.Н.西(sxxxxxxxxxxx - Mth.clamp(sxxxxxxxxx * 52.0F, -14.0F, 14.0F), sx);
               this.Щ.西(Math.min(sxxxxxxxxxx * 2.5F, 1.0F), sx);
            } else {
               this.З.Н7();
               this.Н.Н7();
               this.Щ.Н7();
            }
         }
      }
   }
}
