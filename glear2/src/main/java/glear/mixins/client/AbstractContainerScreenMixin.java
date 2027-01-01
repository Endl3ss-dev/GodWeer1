package glear.mixins.client;

import glear.modules.impl.movement.GuiMove;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractContainerScreen.class)
public class AbstractContainerScreenMixin {

	/** Grim2-обход: не закрывать контейнер штатно — контроллер остановит движение, флешнет клики и закроет сам. */
	@Inject(method = "onClose", at = @At("HEAD"), cancellable = true)
	private void glear$onClose(CallbackInfo ci) {
		if (GuiMove.getInstance().tryBeginStopOnClose()) {
			ci.cancel();
		}
	}
}
