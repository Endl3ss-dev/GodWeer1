package net.skycore.client.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.skycore.client.module.misc.ItemSaverModule;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public abstract class MinecraftItemSaverAttackMixin {

    @Unique
    private AbstractContainerMenu skycore$originalAttackMenu;

    @Inject(method = "startAttack", at = @At("HEAD"))
    private void skycore$swapMenuBeforeAttack(CallbackInfoReturnable<Boolean> cir) {
        if (!ItemSaverModule.shouldBypassMenuCheck()) {
            return;
        }

        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null) {
            return;
        }

        if (player.containerMenu != player.inventoryMenu) {
            this.skycore$originalAttackMenu = player.containerMenu;
            player.containerMenu = player.inventoryMenu;
        }
    }

    @Inject(method = "startAttack", at = @At("RETURN"))
    private void skycore$restoreMenuAfterAttack(CallbackInfoReturnable<Boolean> cir) {
        if (this.skycore$originalAttackMenu == null) {
            return;
        }

        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player != null) {
            player.containerMenu = this.skycore$originalAttackMenu;
        }
        this.skycore$originalAttackMenu = null;
    }
}