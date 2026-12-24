package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.util.EnumMap;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;

public final class CosmeticRenderLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
   private static final CosmeticCategory[] CATEGORIES = CosmeticCategory.values();
   private final Map<Player, Map<CosmeticCategory, CosmeticClipTransition>> ЗР = new WeakHashMap<>();
   private static final float ф7 = 0.625F;
   private static final float фl = 0.0F;
   private static final float Н衣9 = 0.01F;
   private static final float Н衣к = 0.625F;
   private static final float Н衣3 = 0.625F;
   private static final float Н衣衣 = 0.75F;
   private static final float Н衣Х = 0.75F;
   private static final float Н衣1 = 0.625F;
   private static final float Н衣н = 0.625F;
   private static final float Н衣_ = 0.75F;
   private static final float Н衣0 = 0.75F;
   private static final float Н衣у = -90.0F;
   private static final float Н衣I = 180.0F;
   private static final float Н衣ы = 0.5F;
   private static final float Н衣ш = 0.51F;
   private static final float Н衣ц = 0.5F;
   private static final long НХЕ = 60000000000L;
   private static final float НХЗ = 1.0E9F;
   private static final String НХН = new String("idle");

   private void renderOn(
      ModelPart var1,
      CosmeticDefinition var2,
      AvatarRenderState var3,
      PoseStack var4,
      SubmitNodeCollector var5,
      int var6,
      float var7,
      boolean var8,
      float var9,
      boolean var10
   ) {
      var4.pushPose();
      var1.translateAndRotate(var4);
      PlayerModel var11 = (PlayerModel)this.getParentModel();
      if (var1 == var11.body) {
         EmotePoseAnimator.Ш(var3, var4);
      } else if (var1 == var11.rightArm) {
         EmotePoseAnimator.Э(var3, HumanoidArm.RIGHT, var4);
      } else if (var1 == var11.leftArm) {
         EmotePoseAnimator.Э(var3, HumanoidArm.LEFT, var4);
      } else if (var10 && var1 == var11.rightLeg) {
         EmotePoseAnimator.Э(var3, false, var4);
      } else if (var10 && var1 == var11.leftLeg) {
         EmotePoseAnimator.Э(var3, true, var4);
      }

      if (var8) {
         var4.translate(0.0F, var9, 0.0F);
         if (var10) {
            var4.mulPose(Axis.XP.rotationDegrees(-90.0F));
         }

         var4.scale(var2.scale(), var2.scale(), var2.scale());
         var4.translate(var2.x(), var2.y(), var2.z());
      } else {
         var4.mulPose(Axis.ZP.rotationDegrees(180.0F));
         var4.scale(var2.scale(), var2.scale(), var2.scale());
         var4.translate(var2.x(), var2.y(), var2.z());
         var4.translate(0.5F, 0.51F, 0.5F);
      }

      float var12 = (float)(System.nanoTime() % 60000000000L) / 1.0E9F;
      CosmeticRenderOptions var13 = CosmeticRenderOptions.forCosmetic(var2);
      var13.applyTransform(var4);
      Entity var14 = Minecraft.getInstance().level.getEntity(var3.id);
      String var15 = var14 instanceof Player var16 ? PlayerCosmeticRenderer.selectClip(var16) : НХН;
      CosmeticAnimationClip var21 = var13.resolveAnimation(var2, var15, var2.clip(var15));
      CosmeticClipTransition var17 = var14 instanceof Player var18
         ? this.ЗР.computeIfAbsent(var18, var0 -> new EnumMap<>(CosmeticCategory.class)).computeIfAbsent(var2.category(), var0 -> new CosmeticClipTransition())
         : null;
      CosmeticAnimationClip var22 = var17 == null ? var21 : var17.update(var21, var13.speed);
      float var19 = var17 == null ? var12 * var13.speed : var17.getCurrentTime();
      byte var20 = 0;
      var5.submitCustomGeometry(
         var4,
         RenderTypes.entityTranslucent(var2.texture()),
         (var7xx, var8x) -> {
            PoseStack var9x = new PoseStack();
            var9x.mulPose(var7xx.pose());
            CosmeticModelRenderer.render(
               var9x,
               var8x,
               var2.expressionModel(var20),
               var22,
               var19,
               var13.getLight(var6),
               OverlayTexture.NO_OVERLAY,
               var13.getRed(),
               var13.getGreen(),
               var13.getBlue(),
               var7
            );
         }
      );
      var4.popPose();
   }

   public CosmeticRenderLayer(RenderLayerParent<AvatarRenderState, PlayerModel> var1) {
      super(var1);
   }

   public void submit(PoseStack var1, SubmitNodeCollector var2, int var3, AvatarRenderState var4, float var5, float var6) {
      Minecraft var7 = Minecraft.getInstance();
      if (var7.level != null && !var4.isInvisible && var7.level.getEntity(var4.id) instanceof Player var8 && this.visibleFor(var8, var7)) {
         boolean self = var7.player != null && var8.getUUID().equals(var7.player.getUUID());
         // Resolve remote models once per submission, never across players or frames.
         // With no local player the preview uses local models but not the self animation.
         boolean useLocal = var7.player == null || self;
         CosmeticSelection selection = useLocal ? null : CosmeticSettings.getRemoteSelection(var8);
         if (!useLocal && (selection == null || selection.models().isEmpty())) return;

         Object var19 = ModelBendingRenderer.pushOwnerForPart(((PlayerModel)this.getParentModel()).root());

         try {
            for (CosmeticCategory category : CATEGORIES) {
               CosmeticDefinition cosmetic = useLocal ? CosmeticSettings.getLocalCosmetic(category)
                  : CosmeticSettings.getRemoteCosmetic(selection, category);
               float progress = self ? CosmeticSettings.getCategoryProgress(category) : 1.0F;
               if (cosmetic != null && !(progress < 0.01F) && !cosmetic.attach().isWorld() && cosmetic.attach() != CosmeticAttachment.PLAYER) {
                  this.render(cosmetic, var4, var1, var2, var3, progress);
               }
            }
         } finally {
            ModelBendingRenderer.setCurrentOwner(var19);
         }
      }
   }

   private boolean visibleFor(Player var1, Minecraft var2) {
      return CosmeticSettings.shouldRenderForPlayer(var1, var2);
   }

   private void render(CosmeticDefinition var1, AvatarRenderState var2, PoseStack var3, SubmitNodeCollector var4, int var5, float var6) {
      PlayerModel var7 = (PlayerModel)this.getParentModel();
      switch (var1.attach()) {
         case HEAD:
            this.renderOn(var7.head, var1, var2, var3, var4, var5, var6, false, 0.0F, false);
            break;
         case BODY:
            this.renderOn(var7.body, var1, var2, var3, var4, var5, var6, false, 0.0F, false);
            break;
         case ARMS:
            this.renderOn(var7.rightArm, var1, var2, var3, var4, var5, var6, true, 0.625F, false);
            this.renderOn(var7.leftArm, var1, var2, var3, var4, var5, var6, true, 0.625F, false);
            break;
         case LEGS:
            this.renderOn(var7.rightLeg, var1, var2, var3, var4, var5, var6, true, 0.75F, true);
            this.renderOn(var7.leftLeg, var1, var2, var3, var4, var5, var6, true, 0.75F, true);
            break;
         case PAWS:
            this.renderOn(var7.rightArm, var1, var2, var3, var4, var5, var6, true, 0.625F, false);
            this.renderOn(var7.leftArm, var1, var2, var3, var4, var5, var6, true, 0.625F, false);
            this.renderOn(var7.rightLeg, var1, var2, var3, var4, var5, var6, true, 0.75F, true);
            this.renderOn(var7.leftLeg, var1, var2, var3, var4, var5, var6, true, 0.75F, true);
            break;
         case STOCKINGS:
            this.renderOn(var7.rightLeg, var1, var2, var3, var4, var5, var6, true, 0.0F, false);
            this.renderOn(var7.leftLeg, var1, var2, var3, var4, var5, var6, true, 0.0F, false);
         case WORLD:
         case PLAYER:
      }
   }
}
