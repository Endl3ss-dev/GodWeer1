package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.AuctionPriceFormatter;
import sg.ec.BotChatClickRouter;
import sg.ec.DimasikClient;
import sg.ec.UnhookState;

@Mixin({Screen.class})
public class ScreenTooltipCommandHooksMixin {
   private static final String 西Ж = new String("/");

   @ModifyReturnValue(
      method = {"getTooltipFromItem"},
      at = {@At("RETURN")}
   )
   private static List<Component> dimasik$showNbtTooltip(List<Component> tooltip, Minecraft client, ItemStack stack) {
      return !UnhookState.诶Б()
            && DimasikClient.getInstance() != null
            && DimasikClient.getInstance().getManagers() != null
            && DimasikClient.getInstance().getManagers().getModules() != null
         ? DimasikClient.getInstance().getManagers().getModules().getNBTTooltips().appendComponentTooltip(client, stack, tooltip)
         : tooltip;
   }

   @ModifyReturnValue(
      method = {"getTooltipFromItem"},
      at = {@At("RETURN")}
   )
   private static List<Component> formatAuctionPrice(List<Component> tooltip) {
      return !UnhookState.诶Б()
            && DimasikClient.getInstance() != null
            && DimasikClient.getInstance().getManagers() != null
            && DimasikClient.getInstance().getManagers().getModules() != null
            && DimasikClient.getInstance().getManagers().getModules().getRwHelper().method_35_431()
         ? tooltip.stream().map(AuctionPriceFormatter::format).toList()
         : tooltip;
   }

   @Inject(
      method = {"defaultHandleGameClickEvent", "defaultHandleClickEvent"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void dimasik$handleBotClick(ClickEvent event, Minecraft client, @Nullable Screen screen, CallbackInfo callback) {
      if (BotChatClickRouter.handleClick(event)) {
         callback.cancel();
      }
   }

   @Inject(
      method = {"clickCommandAction"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void dimasik$runClientCommand(LocalPlayer player, String command, @Nullable Screen screen, CallbackInfo callback) {
      if (DimasikClient.getInstance() != null && DimasikClient.getInstance().getManagers() != null) {
         String commandBody = command.startsWith(西Ж) ? command.substring(1) : command;
         String prefix = DimasikClient.getInstance().getManagers().getCommands().getPrefix().toString();
         if (commandBody.startsWith(prefix) && !UnhookState.诶Б()) {
            DimasikClient.getInstance().getManagers().getCommands().execute(commandBody);
            callback.cancel();
         }
      }
   }
}
