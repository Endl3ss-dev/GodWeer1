package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.BotContainerPresentation;

@Mixin({MultiPlayerGameMode.class})
public abstract class MultiPlayerMenuMirrorMixin {
   @Inject(
      method = {"handleContainerInput"},
      at = {@At("HEAD")}
   )
   private void dimasik$mirrorBotMenu(int containerId, int slot, int button, ContainerInput input, Player player, CallbackInfo callback) {
      BotContainerPresentation.mirrorClick(containerId, slot, button, input);
   }
}
