package glear.mixins.client;

import glear.modules.impl.movement.GuiMove;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.world.entity.player.Input;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardInput.class)
public abstract class KeyboardInputMixin extends ClientInput {

	/** Во время остановки контроллера GuiMove движение полностью обнуляется (аналог MovementInputEvent). */
	@Inject(method = "tick", at = @At("TAIL"))
	private void glear$zeroInputDuringStop(CallbackInfo ci) {
		if (GuiMove.getInstance().isStopping()) {
			this.keyPresses = Input.EMPTY;
			this.forwardImpulse = 0.0F;
			this.leftImpulse = 0.0F;
		}
	}
}
