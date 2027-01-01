package glear.mixins.client;

import glear.modules.impl.movement.GuiMove;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public class LivingEntitySprintMixin {

	/** Не давать спринту стартовать, пока контроллер GuiMove держит остановку движения. */
	@Inject(method = "setSprinting", at = @At("HEAD"), cancellable = true)
	private void glear$onSetSprinting(boolean sprinting, CallbackInfo ci) {
		if (sprinting && (Object) this instanceof LocalPlayer && GuiMove.getInstance().isStopping()) {
			ci.cancel();
		}
	}
}
