package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.BossHealthOverlay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.HudObstacleAvoidance;
import sg.ec.VisualEffectEvent;
import sg.ec.VisualEffectQueries;

@Mixin({BossHealthOverlay.class})
public class BossHealthOverlayMixin {
   private static final float ЩФ必 = 9.0F;
   private static final float ЩФП = 19.0F;

   @Inject(
      method = {"extractRenderState"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void render(GuiGraphicsExtractor var1, CallbackInfo var2) {
      if (VisualEffectQueries.isSuppressed(VisualEffectEvent.Type.BOSSBAR)) {
         var2.cancel();
      }
   }

   @ModifyConstant(
      method = {"extractRenderState"},
      constant = {@Constant(
         intValue = 12
      )}
   )
   private int dimas$shiftBossBarY(int var1) {
      HudObstacleAvoidance.update();
      int var2 = Math.max(1, ((BossHealthOverlayAccessor)(Object)this).getBossBars().size());
      return var1 + Math.round(HudObstacleAvoidance.getPlayerListVerticalOffset((float)var1 - 9.0F, (float)var2 * 19.0F));
   }

   @ModifyExpressionValue(
      method = {"extractRenderState"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;guiHeight()I"
      )}
   )
   private int dimas$allowBossBarBelowTab(int var1) {
      return HudObstacleAvoidance.isTabObstacleVisible() ? var1 * 3 : var1;
   }
}
