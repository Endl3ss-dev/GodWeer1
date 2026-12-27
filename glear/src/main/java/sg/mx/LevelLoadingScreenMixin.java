package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.multiplayer.LevelLoadTracker;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.LoadingOverlayRenderer;
import sg.ec.UnhookState;

@Mixin({LevelLoadingScreen.class})
public class LevelLoadingScreenMixin {
   @Shadow
   private LevelLoadTracker loadTracker;
   @Shadow
   private float smoothedProgress;
   @Unique
   private long dimasik$openedAt = -1L;
   private static final long ЩСэ = -1L;
   private static final float ЩС2 = -1.0F;

   @Inject(
      method = {"extractRenderState"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void dimasik$menuWallpaper(GuiGraphicsExtractor var1, int var2, int var3, float var4, CallbackInfo var5) {
      if (!UnhookState.诶Б()) {
         long var6 = Util.getMillis();
         if (this.dimasik$openedAt < 0L) {
            this.dimasik$openedAt = var6;
         }

         float var8 = this.loadTracker != null && this.loadTracker.hasProgress() ? Mth.clamp(this.smoothedProgress, 0.0F, 1.0F) : -1.0F;
         LoadingOverlayRenderer.queue(this.dimasik$openedAt, var6, var1.guiWidth(), var1.guiHeight(), var8);
         var5.cancel();
      }
   }
}
