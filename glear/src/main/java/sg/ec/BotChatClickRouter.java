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
import sg.ec.compat.ServerboundCustomClickActionPacket;
import net.minecraft.resources.ResourceLocation;

public final class BotChatClickRouter {
   private static final String HTTP_SCHEME = new String("http");
   private static final String HTTPS_SCHEME = new String("https");
   private static final String CLICK_NAMESPACE = new String("dimasik");
   private static final String HANDLER_NAMESPACE = new String("dimasik");
   private static final String CLICK_PATH_PREFIX = new String("bot_chat/");
   private static final String CONTROL_REQUIRED_MESSAGE = new String("Для этой кнопки возьми управление ботом, который прислал сообщение.");
   private static final String COMMAND_PREFIX = new String("/");
   private static final LinkedHashMap<ResourceLocation, BotChatClickRouter.BoundClick> boundClicks = new LinkedHashMap<>();

   public static boolean handleClick(ClickEvent event) {
      // Порт 1.21.4: ClickEvent — не sealed; synthetic-клики кодируются RUN_COMMAND со значением "dimasik:bot_chat/<uuid>".
      if (event != null && event.getAction() == ClickEvent.Action.RUN_COMMAND && event.getValue() != null && event.getValue().startsWith(HANDLER_NAMESPACE + ":" + CLICK_PATH_PREFIX)) {
         ResourceLocation id = ResourceLocation.tryParse(event.getValue());
         if (id == null) {
            return false;
         }

         BotChatClickRouter.BoundClick boundClick = boundClicks.get(id);
         if (boundClick != null
            && boundClick.session().isInPlay()
            && BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().method_418__rpp1dTKyPPBFM5Qe_cvw0er(boundClick.session().nickname())
               == boundClick.session()
            && BotWorldContexts.isVisible(boundClick.session().world())) {
            ClickEvent stored = boundClick.event();
            if (stored.getAction() == ClickEvent.Action.RUN_COMMAND) {
               String command = stored.getValue();
               boundClick.session().chat(command.startsWith(COMMAND_PREFIX) ? command : "/" + command);
            } else if (stored.getAction() == ClickEvent.Action.SUGGEST_COMMAND) {
               Minecraft minecraft = Minecraft.getInstance();
               if (minecraft.screen instanceof ChatScreen chatScreen) {
                  chatScreen.insertText(stored.getValue(), true);
               } else {
                  minecraft.setScreen(new ChatScreen(stored.getValue(), false));
               }
            } else {
               boundClick.session().sendGamePacket(new ServerboundCustomClickActionPacket(id, Optional.empty()));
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
      if (event != null && event.getAction() == ClickEvent.Action.OPEN_URL) {
         URI uri;
         try {
            uri = URI.create(event.getValue());
         } catch (RuntimeException ignored) {
            return null;
         }

         return uri.getHost() != null
               && uri.getUserInfo() == null
               && (HTTP_SCHEME.equalsIgnoreCase(uri.getScheme()) || HTTPS_SCHEME.equalsIgnoreCase(uri.getScheme()))
            ? event
            : null;
      } else if (event != null && event.getAction() == ClickEvent.Action.COPY_TO_CLIPBOARD) {
         return event;
      } else if (session != null && event != null && (event.getAction() == ClickEvent.Action.RUN_COMMAND || event.getAction() == ClickEvent.Action.SUGGEST_COMMAND)) {
         ResourceLocation id = ResourceLocation.fromNamespaceAndPath(CLICK_NAMESPACE, CLICK_PATH_PREFIX + UUID.randomUUID());
         boundClicks.put(id, new BotChatClickRouter.BoundClick(session, event));

         while (boundClicks.size() > 2048) {
            boundClicks.remove(boundClicks.keySet().iterator().next());
         }

         return new ClickEvent(ClickEvent.Action.RUN_COMMAND, id.toString());
      } else {
         return null;
      }
   }

   private static record BoundClick(BotSession session, ClickEvent event) {
   }
}
