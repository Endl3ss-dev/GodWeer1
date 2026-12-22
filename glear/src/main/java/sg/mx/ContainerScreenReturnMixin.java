package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.BotWorldContexts;
import sg.ec.DimasikClient;
import sg.ec.misc.ItemSaverModule;
import sg.ec.misc.ScreenReturnModule;

/**
 * Перехватывает закрытие экрана контейнера, чтобы ScreenReturn мог вернуть его по клавише.
 *
 * <p>Ванильный {@code AbstractContainerScreen.onClose} первым делом вызывает
 * {@code LocalPlayer.closeContainer()} — именно он отправляет {@code ServerboundContainerClosePacket} и
 * сбрасывает {@code player.containerMenu} на инвентарь. Пока этот пакет не ушёл, сервер продолжает
 * считать меню открытым, а клиентские клики уходят с тем же {@code containerId}, который сервер ждёт.
 * Поэтому закрытие отменяется, а экран просто снимается через {@code setScreen(null)} — так же, как это
 * уже делает {@code EcExploitModule} для эндер-сундука.
 */
@Mixin({AbstractContainerScreen.class})
public class ContainerScreenReturnMixin {
   @Inject(
      method = {"onClose"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void dimasik$keepContainerForReturn(CallbackInfo callback) {
      if (BotWorldContexts.isBackgroundContext() || BotWorldContexts.isIsolatedScreenContext()) {
         return;
      }

      if (DimasikClient.getInstance() == null || DimasikClient.getInstance().getManagers() == null) {
         return;
      }

      ItemSaverModule itemSaver = DimasikClient.getInstance().getManagers().getModules().getItemSaver();
      if (itemSaver != null && itemSaver.keepMenuOnClose((AbstractContainerScreen<?>)(Object)this)) {
         Minecraft.getInstance().gui.setScreen(null);
         callback.cancel();
         return;
      }

      ScreenReturnModule screenReturn = DimasikClient.getInstance().getManagers().getModules().getScreenReturn();
      if (screenReturn != null && screenReturn.captureContainerClose((AbstractContainerScreen<?>)(Object)this)) {
         Minecraft.getInstance().gui.setScreen(null);
         callback.cancel();
      }
   }
}
