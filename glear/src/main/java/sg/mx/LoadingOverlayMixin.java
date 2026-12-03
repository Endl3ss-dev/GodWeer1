package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.LoadingOverlay;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.server.packs.resources.ReloadInstance;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.LoadingOverlayRenderer;
import sg.ec.UnhookState;

@Mixin({LoadingOverlay.class})
public abstract class LoadingOverlayMixin {
   @Shadow
   @Final
   private Minecraft minecraft;
   @Shadow
   @Final
   private ReloadInstance reload;
   @Shadow
   @Final
   private boolean fadeIn;
   @Shadow
   private float currentProgress;
   @Shadow
   private long fadeOutStart;
   @Shadow
   private long fadeInStart;
   @Unique
   private long dimasik$openedAt = -1L;
   private static final long х必б = -1L;
   private static final long х必С = -1L;
   private static final long х必д = -1L;
   private static final long х必И = -1L;
   private static final float х必9 = 100.0F;
   private static final float х必к = -1.0F;
   private static final long х必3 = -1L;
   private static final float х必衣 = 500.0F;
   private static final float х必Х = -1.0F;
   private static final int х必1 = -16447991;
   private static final int х必н = -16447991;
   private static final float х必_ = 3.0F;
   private static final int х必0 = 16777215;

   @Inject(
      method = {"registerTextures"},
      at = {@At("TAIL")}
   )
   private static void dimasik$initializeLoadingScreen(TextureManager var0, CallbackInfo var1) {
      if (!UnhookState.诶Б()) {
         LoadingOverlayRenderer.preload(var0);
      }
   }

   @Inject(
      method = {"extractRenderState"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void dimasik$renderLoadingScreen(GuiGraphicsExtractor var1, int var2, int var3, float var4, CallbackInfo var5) {
      if (!UnhookState.诶Б()) {
         int var6 = var1.guiWidth();
         int var7 = var1.guiHeight();
         long var8 = Util.getMillis();
         if (this.dimasik$openedAt == -1L) {
            this.dimasik$openedAt = var8;
         }

         if (this.fadeIn && this.fadeInStart == -1L) {
            this.fadeInStart = var8;
         }

         float var10 = this.fadeOutStart > -1L ? (float)(var8 - this.fadeOutStart) / 100.0F : -1.0F;
         float var11 = this.fadeInStart > -1L ? (float)(var8 - this.fadeInStart) / 500.0F : -1.0F;
         float var12;
         if (var10 >= 1.0F) {
            this.dimasik$renderUnderlying(var1, 0, 0, var4);
            var12 = 1.0F - dimasik$smooth(Mth.clamp(var10 - 1.0F, 0.0F, 1.0F));
         } else if (!this.fadeIn) {
            var1.fill(0, 0, var6, var7, -16447991);
            var12 = 1.0F;
         } else {
            if (this.minecraft.gui.screen() != null && var11 < 1.0F) {
               this.minecraft.gui.screen().extractRenderStateWithTooltipAndSubtitles(var1, var2, var3, var4);
            } else {
               this.minecraft.gui.hud.extractDeferredSubtitles();
            }

            var12 = dimasik$smooth(Mth.clamp(var11, 0.0F, 1.0F));
         }

         var1.nextStratum();
         var1.fill(0, 0, var6, var7, dimasik$opacity(-16447991, var12));
         this.currentProgress = Mth.clamp(this.reload.getActualProgress(), 0.0F, 1.0F);
         LoadingOverlayRenderer.queueCinematic(this.dimasik$openedAt, var8, var6, var7, var12, this.currentProgress);
         if (var10 >= 2.0F) {
            this.minecraft.gui.setOverlay(null);
         }

         var5.cancel();
      }
   }

   @Unique
   private void dimasik$renderUnderlying(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      if (this.minecraft.gui.screen() != null) {
         this.minecraft.gui.screen().extractRenderStateWithTooltipAndSubtitles(var1, var2, var3, var4);
      } else {
         this.minecraft.gui.hud.extractDeferredSubtitles();
      }
   }

   @Unique
   private static float dimasik$smooth(float var0) {
      float var1 = Mth.clamp(var0, 0.0F, 1.0F);
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   @Unique
   private static int dimasik$opacity(int var0, float var1) {
      int var2 = Math.round((float)(var0 >>> 24 & 0xFF) * Mth.clamp(var1, 0.0F, 1.0F));
      return var0 & 16777215 | var2 << 24;
   }
}
