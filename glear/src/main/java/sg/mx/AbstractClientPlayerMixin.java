package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.player.PlayerSkin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import sg.ec.FakeRekText;
import sg.ec.render.KillEffectsModule;
import sg.ec.VisualEffectEvent;
import sg.ec.VisualEffectQueries;

@Mixin({AbstractClientPlayer.class})
public class AbstractClientPlayerMixin {
   @ModifyReturnValue(
      method = {"getSkin"},
      at = {@At("RETURN")}
   )
   private PlayerSkin fakeRekSkin(PlayerSkin var1) {
      return FakeRekText.getPlayerSkin(((AbstractClientPlayer)(Object)this).getGameProfile().name(), var1);
   }

   @ModifyReturnValue(
      method = {"getFieldOfViewModifier"},
      at = {@At("RETURN")}
   )
   private float staticFov(float var1) {
      float var2 = VisualEffectQueries.isSuppressed(VisualEffectEvent.Type.DYNAMIC_FOV) ? 1.0F : var1;
      return var2 * KillEffectsModule.衣诶();
   }
}
