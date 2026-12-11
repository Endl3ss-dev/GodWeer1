package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.events.ContainerEventHandler;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.input.MouseButtonEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.ChatMouseClickEvent;
import sg.ec.DimasikClient;
import sg.ec.HudMouseReleaseEvent;

@Mixin({ContainerEventHandler.class})
public interface ContainerEventHandlerAccessor {
   @Inject(
      method = {"mouseReleased"},
      at = {@At("TAIL")}
   )
   private void mouseReleased(MouseButtonEvent var1, CallbackInfoReturnable<Boolean> var2) {
      if ((Object)this instanceof ChatScreen && var1.button() == 0) {
         HudMouseReleaseEvent var3 = new HudMouseReleaseEvent();
         DimasikClient.getInstance().getEventBus().post(var3);
      }
   }

   /**
    * [!/?] Перетаскивание HUD-элементов: HudLayout.й слушает ChatMouseClickEvent,
    * но его никто не постил (мёртвое событие) — захват элемента при клике не
    * начинался и элементы «не передвигались». Постер добавлен парно существующему
    * mouseReleased: клик в открытом ChatScreen постит событие (координаты в пикселях,
    * как у HudRenderEvent), doubleClick пробрасывается из сигнатуры mouseClicked.
    */
   @Inject(
      method = {"mouseClicked"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mouseClicked(MouseButtonEvent var1, boolean var2, CallbackInfoReturnable<Boolean> var3) {
      if ((Object)this instanceof ChatScreen) {
         Minecraft var4 = Minecraft.getInstance();
         ChatMouseClickEvent var5 = new ChatMouseClickEvent((float)var4.mouseHandler.xpos(), (float)var4.mouseHandler.ypos(), var1.button(), var2);
         DimasikClient.getInstance().getEventBus().post(var5);
         if (var5.isCancelled()) {
            var3.setReturnValue(true);
         }
      }
   }
}
