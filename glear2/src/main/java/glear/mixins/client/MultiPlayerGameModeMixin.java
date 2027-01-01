package glear.mixins.client;

import glear.modules.impl.movement.GuiMove;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MultiPlayerGameMode.class)
public class MultiPlayerGameModeMixin {

	/** Клики, уходящие в очередь GuiMove, не обрабатываем ванильно (пакет всё равно перехватится). */
	@Inject(method = "handleInventoryMouseClick", at = @At("HEAD"), cancellable = true)
	private void glear$onContainerInput(int containerId, int slot, int button, ClickType type, Player player, CallbackInfo ci) {
		if (GuiMove.getInstance().shouldCancelContainerInput(button, type)) {
			ci.cancel();
		}
	}
}
