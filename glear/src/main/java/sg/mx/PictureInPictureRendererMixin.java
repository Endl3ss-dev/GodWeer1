package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.render.pip.PictureInPictureRenderer;
import net.minecraft.client.renderer.Projection;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.state.gui.GuiRenderState;
import net.minecraft.client.renderer.state.gui.pip.GuiEntityRenderState;
import net.minecraft.client.renderer.state.gui.pip.PictureInPictureRenderState;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.joml.Vector4i;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.CosmeticsPanel;
import sg.ec.EntityPreviewEffects;
import sg.ec.GuiDrawing;
import sg.ec.GuiRenderContext;
import sg.ec.TargetHud;

@Mixin({PictureInPictureRenderer.class})
public abstract class PictureInPictureRendererMixin {
   @Shadow
   private GpuTexture texture;
   @Shadow
   private GpuTextureView textureView;
   @Shadow
   private GpuTextureView depthTextureView;
   @Shadow
   @Final
   private Projection projection;
   @Unique
   private GpuTextureView originalTextureView;
   @Unique
   private int entityEspPreviewColor = -1;
   @Unique
   private float[] hudModelFrame;
   @Unique
   private boolean suppressEntityBlit;
   private static final long ЫО = 2147483647L;
   private static final long ЫВ = 2147483647L;
   private static final float ЫЬ = 255.0F;
   private static final float ЫУ = 0.999F;
   private static final float Ыб = 255.0F;
   private static final float ЫС = 0.5F;

   @Inject(
      method = {"prepare"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void skipInvalidPreview(PictureInPictureRenderState var1, GuiRenderState var2, FeatureRenderDispatcher var3, int var4, CallbackInfo var5) {
      this.entityEspPreviewColor = -1;
      Window var6 = Minecraft.getInstance().getWindow();
      long var7 = (long)var1.x1() - (long)var1.x0();
      long var9 = (long)var1.y1() - (long)var1.y0();
      if (var6.isIconified()
         || var6.getScreenWidth() <= 0
         || var6.getScreenHeight() <= 0
         || var4 <= 0
         || var7 <= 0L
         || var9 <= 0L
         || var7 * (long)var4 > 2147483647L
         || var9 * (long)var4 > 2147483647L
         || !Float.isFinite(var1.scale())
         || var1.scale() <= 0.0F) {
         if (var1 instanceof GuiEntityRenderState var11) {
            EntityPreviewEffects.discard(var11.renderState());
            TargetHud.в(var11.renderState());
            CosmeticsPanel.consumePreviewAlpha();
         }

         var5.cancel();
      }
   }

   @Inject(
      method = {"prepare"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher;renderAllFeatures(Lnet/minecraft/client/renderer/SubmitNodeStorage;)V",
         shift = Shift.AFTER
      )}
   )
   private void renderEntityEspPreview(PictureInPictureRenderState var1, GuiRenderState var2, FeatureRenderDispatcher var3, int var4, CallbackInfo var5) {
      if (var1 instanceof GuiEntityRenderState var6) {
         this.hudModelFrame = TargetHud.в(var6.renderState());
         this.suppressEntityBlit = this.hudModelFrame != null;
         float var7 = EntityPreviewEffects.getAlpha(var6.renderState());
         boolean var8 = EntityPreviewEffects.isPlainPreview(var6.renderState());
         if (var7 >= 0.0F && !var8) {
            int var9 = Math.clamp((long)Math.round(var7 * 255.0F), 0, 255);
            this.entityEspPreviewColor = var9 << 24 | var9 << 16 | var9 << 8 | var9;
         } else {
            this.entityEspPreviewColor = -1;
         }

         GpuTextureView var12 = var7 >= 0.0F
            ? EntityPreviewEffects.apply(var6, this.texture, this.textureView, this.depthTextureView, this.projection.getMatrix(new Matrix4f()), var4)
            : null;
         if (var12 != null) {
            this.originalTextureView = this.textureView;
            this.textureView = var12;
         }

         if (var8) {
            GpuTextureView var10 = EntityPreviewEffects.fadePreservingColor(this.texture, this.textureView, var7);
            if (var10 != null) {
               if (this.originalTextureView == null) {
                  this.originalTextureView = this.textureView;
               }

               this.textureView = var10;
            }
         }

         float var13 = CosmeticsPanel.consumePreviewAlpha();
         if (var13 >= 0.0F && var13 < 0.999F) {
            if (this.originalTextureView == null) {
               this.originalTextureView = this.textureView;
            }

            GpuTextureView var11 = EntityPreviewEffects.fade(this.texture, this.textureView, var13);
            if (var11 != null) {
               this.textureView = var11;
            }
         }
      }
   }

   @Inject(
      method = {"blitTexture"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void drawHudModelInPlace(PictureInPictureRenderState var1, GuiRenderState var2, CallbackInfo var3) {
      if (this.suppressEntityBlit) {
         var3.cancel();
         float[] var4 = this.hudModelFrame;
         this.hudModelFrame = null;
         if (var4 != null && this.textureView != null) {
            Matrix4f var5 = new Matrix4f(GuiRenderContext.getMatrix());
            float var6 = GuiRenderContext.getOpacity();
            GuiRenderContext.setMatrix(new Matrix4f());
            GuiRenderContext.setOpacity(255.0F);

            try {
               float var7 = Math.min(var4[2], var4[3]) * 0.5F;
               GuiDrawing.drawTexture(var4[0], var4[1], var4[2], var4[3], new Vector4f(var7), new Vector4i(-1), this.textureView);
               GuiDrawing.flush();
            } finally {
               GuiRenderContext.setMatrix(var5);
               GuiRenderContext.setOpacity(var6);
            }
         }
      }
   }

   @ModifyArg(
      method = {"blitTexture"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/state/gui/BlitRenderState;<init>(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/client/gui/render/TextureSetup;Lorg/joml/Matrix3x2fc;IIIIFFFFILnet/minecraft/client/gui/navigation/ScreenRectangle;Lnet/minecraft/client/gui/navigation/ScreenRectangle;)V"
      )},
      index = 11
   )
   private int applyEntityEspPreviewAlphaToModel(int var1) {
      return this.entityEspPreviewColor;
   }

   @Inject(
      method = {"prepare"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/render/pip/PictureInPictureRenderer;blitTexture(Lnet/minecraft/client/renderer/state/gui/pip/PictureInPictureRenderState;Lnet/minecraft/client/renderer/state/gui/GuiRenderState;)V",
         ordinal = 1,
         shift = Shift.AFTER
      )}
   )
   private void restoreEntityPreviewTexture(PictureInPictureRenderState var1, GuiRenderState var2, FeatureRenderDispatcher var3, int var4, CallbackInfo var5) {
      if (this.originalTextureView != null) {
         this.textureView = this.originalTextureView;
         this.originalTextureView = null;
      }

      this.entityEspPreviewColor = -1;
      this.suppressEntityBlit = false;
      this.hudModelFrame = null;
   }
}
