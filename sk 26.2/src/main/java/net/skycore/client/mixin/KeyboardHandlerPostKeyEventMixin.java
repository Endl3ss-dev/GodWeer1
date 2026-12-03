package net.skycore.client.mixin;

import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.input.KeyEvent;
import net.skycore.client.SkycoreClient;
import net.skycore.client.module.misc.ItemSaverModule;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardHandler.class)
public abstract class KeyboardHandlerPostKeyEventMixin {
   @Inject(method = "keyPress", at = @At("HEAD"), cancellable = true)
   private void skycore$postKeyEvent(long timestamp, int action, KeyEvent keyEvent, CallbackInfo callbackInfo) {
      SkycoreClient.events().post(new net.skycore.client.event.KeyEvent(Minecraft.getInstance(), keyEvent, action));

      int keyCode = keyEvent.key();

      // Item Saver: Key не должен одновременно свапать оффхенд/уходить в открытый контейнер.
      // Отменяем только нажатие, отпускание пропускаем, чтобы ванильный KeyMapping сбросился.
      if (action == 1 && ItemSaverModule.shouldConsumeKey(keyCode)) {
         callbackInfo.cancel();
         return;
      }

      // Item Saver (Keep mode): Esc "выключает" привязанный интерфейс, не закрывая контейнер.
      if (action == 1 && ItemSaverModule.shouldDetachOnEsc(keyCode)) {
         callbackInfo.cancel();
      }
   }
}
