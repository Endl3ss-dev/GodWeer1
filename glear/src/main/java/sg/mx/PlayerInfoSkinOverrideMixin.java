package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.world.entity.player.PlayerSkin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import sg.ec.FakeRekText;

@Mixin({PlayerInfo.class})
public abstract class PlayerInfoSkinOverrideMixin {
   @ModifyReturnValue(
      method = {"getSkin"},
      at = {@At("RETURN")}
   )
   private PlayerSkin fakeRekSkin(PlayerSkin fallback) {
      return FakeRekText.getPlayerSkin(((PlayerInfo)(Object)this).getProfile().name(), fallback);
   }
}
