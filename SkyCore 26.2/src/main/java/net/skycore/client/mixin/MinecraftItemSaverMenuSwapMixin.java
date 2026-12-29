package net.skycore.client.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.skycore.client.module.misc.ItemSaverModule;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public abstract class MinecraftItemSaverMenuSwapMixin {

    @Unique
    private AbstractContainerMenu skycore$originalContainerMenu;

    @Inject(method = "startUseItem", at = @At("HEAD"))
    private void skycore$swapMenuBeforeUseItem(CallbackInfo ci) {
        // При включённом Manual place миксин ручной установки сам отменяет startUseItem
        // и вызывает gameMode.useItemOn; тогда менять containerMenu нельзя, иначе TAIL
        // не выполнится и меню останется подменённым.
        if (!ItemSaverModule.shouldBypassMenuCheck() || ItemSaverModule.shouldManualPlace()) {
            return;
        }

        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null) {
            return;
        }

        if (player.containerMenu != player.inventoryMenu) {
            this.skycore$originalContainerMenu = player.containerMenu;
            player.containerMenu = player.inventoryMenu;
        }
    }

    @Inject(method = "startUseItem", at = @At("TAIL"))
    private void skycore$restoreMenuAfterUseItem(CallbackInfo ci) {
        if (this.skycore$originalContainerMenu == null) {
            return;
        }

        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player != null) {
            player.containerMenu = this.skycore$originalContainerMenu;
        }
        this.skycore$originalContainerMenu = null;
    }
}