package net.skycore.client.mixin;

import net.minecraft.client.Minecraft;
import net.skycore.client.module.misc.ItemSaverModule;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public abstract class MinecraftItemSaverMixin {

    /**
     * Если GUI скрыт, но есть сохранённый контейнер — разрешаем startUseItem
     * выполниться, даже если ваниль где-то внутри проверяет containerMenu.
     *
     * ВАЖНО: этот инжект НЕ отменяет вызов. Он просто точка входа.
     * Если блокировка сидит внутри startUseItem как ранний return,
     * нужно будет заменить @Inject на @Redirect или @ModifyExpressionValue
     * для конкретной проверки. Без исходника Minecraft 26.2
     * точное место указать невозможно.
     */
    @Inject(method = "startUseItem", at = @At("HEAD"))
    private void skycore$beforeStartUseItem(CallbackInfo ci) {
        if (ItemSaverModule.shouldBypassMenuCheck()) {
            // Здесь можно добавить логирование для отладки:
            // SkycoreClient.LOGGER.info("ItemSaver: startUseItem bypass active");
        }
    }

    /**
     * Аналогично для startAttack. Если ваниль блокирует атаку
     * из-за containerMenu, инжект в HEAD не поможет — нужен @Redirect
     * на конкретную проверку. Оставляем как точку расширения.
     */
    @Inject(method = "startAttack", at = @At("HEAD"))
    private void skycore$beforeStartAttack(CallbackInfoReturnable<Boolean> cir) {
        if (ItemSaverModule.shouldBypassMenuCheck()) {
            // Точка расширения.
        }
    }
}