package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.net.URI;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.ClickEvent.CopyToClipboard;
import net.minecraft.network.chat.ClickEvent.Custom;
import net.minecraft.network.chat.ClickEvent.OpenUrl;
import net.minecraft.network.chat.ClickEvent.RunCommand;
import net.minecraft.network.chat.ClickEvent.SuggestCommand;
import net.minecraft.network.protocol.common.ServerboundCustomClickActionPacket;
import net.minecraft.resources.Identifier;

public final class BotChatClickRouter {
   private static final String HTTP_SCHEME = new String("http");
   private static final String HTTPS_SCHEME = new String("https");
   private static final String CLICK_NAMESPACE = new String("dimasik");
   private static final String HANDLER_NAMESPACE = new String("dimasik");
   private static final String CLICK_PATH_PREFIX = new String("bot_chat/");
   private static final String CONTROL_REQUIRED_MESSAGE = new String("Для этой кнопки возьми управление ботом, который прислал сообщение.");
   private static final String COMMAND_PREFIX = new String("/");
   private static final LinkedHashMap<Identifier, BotChatClickRouter.BoundClick> boundClicks = new LinkedHashMap<>();

   public static boolean handleClick(ClickEvent event) {
      if (event instanceof Custom customClick
         && customClick.id().getNamespace().equals(HANDLER_NAMESPACE)
         && customClick.id().getPath().startsWith(CLICK_PATH_PREFIX)) {
         BotChatClickRouter.BoundClick boundClick = boundClicks.get(customClick.id());
         if (boundClick != null
            && boundClick.session().isInPlay()
            && BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().method_418__rpp1dTKyPPBFM5Qe_cvw0er(boundClick.session().nickname())
               == boundClick.session()
            && BotWorldContexts.isVisible(boundClick.session().world())) {
            ClickEvent var10000 = boundClick.event();
            Objects.requireNonNull(var10000);
            Object var3 = var10000;
            switch (var3) {
               case RunCommand runCommand:
                  String command = runCommand.command();
                  boundClick.session().chat(command.startsWith(COMMAND_PREFIX) ? command : "/" + command);
                  break;
               case SuggestCommand suggestion:
                  Minecraft minecraft = Minecraft.getInstance();
                  if (minecraft.gui.screen() instanceof ChatScreen chatScreen) {
                     chatScreen.insertText(suggestion.command(), true);
                  } else {
                     minecraft.gui.setScreen(new ChatScreen(suggestion.command(), false));
                  }
                  break;
               case Custom action:
                  boundClick.session().sendGamePacket(new ServerboundCustomClickActionPacket(action.id(), action.payload()));
                  break;
               default:
                  break;
            }

            return true;
         }

         ChatMessages.show(CONTROL_REQUIRED_MESSAGE);
         return true;
      }

      return false;
   }

   private BotChatClickRouter() {
   }

   static ClickEvent bindClick(BotSession session, ClickEvent event) {
      if (event instanceof OpenUrl openUrl) {
         URI uri = openUrl.uri();
         return uri.getHost() != null
               && uri.getUserInfo() == null
               && (HTTP_SCHEME.equalsIgnoreCase(uri.getScheme()) || HTTPS_SCHEME.equalsIgnoreCase(uri.getScheme()))
            ? event
            : null;
      } else if (event instanceof CopyToClipboard) {
         return event;
      } else if (session != null && (event instanceof RunCommand || event instanceof SuggestCommand || event instanceof Custom)) {
         Identifier id = Identifier.fromNamespaceAndPath(CLICK_NAMESPACE, "bot_chat/" + UUID.randomUUID());
         boundClicks.put(id, new BotChatClickRouter.BoundClick(session, event));

         while (boundClicks.size() > 2048) {
            boundClicks.remove(boundClicks.keySet().iterator().next());
         }

         return new Custom(id, Optional.empty());
      } else {
         return null;
      }
   }

   private static record BoundClick(BotSession session, ClickEvent event) {
   }
}
