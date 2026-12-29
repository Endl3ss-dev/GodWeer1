package net.skycore.client.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.skycore.client.module.misc.ItemSaverModule;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public abstract class MinecraftItemSaverManualPlaceMixin {

    /**
     * Legacy-путь ручной установки блока. По умолчанию выключен (Manual place = false),
     * потому что ванильный startUseItem и так работает, когда экран снят через setScreen(null).
     * Раньше здесь отправлялся ServerboundUseItemOnPacket с sequence = 0 — из-за этого
     * сервер не подтверждал предсказание и блок "исчезал".
     */
    @Inject(method = "startUseItem", at = @At("HEAD"), cancellable = true)
    private void skycore$manualPlaceBlock(CallbackInfo ci) {
        if (!ItemSaverModule.shouldManualPlace()) {
            return;
        }

        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null || mc.hitResult == null) {
            return;
        }

        if (mc.hitResult.getType() != HitResult.Type.BLOCK) {
            return;
        }

        BlockHitResult blockHit = (BlockHitResult) mc.hitResult;
        InteractionHand hand = InteractionHand.MAIN_HAND;

        ci.cancel();

        // useItemOn сам считает sequence и делает клиентское предсказание,
        // поэтому блок больше не рассинхронизируется с сервером.
        InteractionResult result = mc.gameMode.useItemOn(player, hand, blockHit);
        if (result instanceof InteractionResult.Success success
                && success.swingSource() == InteractionResult.SwingSource.CLIENT) {
            player.swing(hand);
        }
    }
}
