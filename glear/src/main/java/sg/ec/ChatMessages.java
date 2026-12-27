package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.awt.Color;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.multiplayer.chat.GuiMessage;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import sg.mx.ChatComponentAccessor;

public final class ChatMessages implements MinecraftAccess {
   private static final String CUSTOM_PREFIX_SEPARATOR = new String(" > ");
   private static final String DEFAULT_PREFIX = new String("Dimasik");
   private static final String DEFAULT_PREFIX_SEPARATOR = new String(" > ");
   private static final String SERVER_COMMAND_PREFIX = new String("/");
   private static final String UTILITY_CLASS_MESSAGE = new String("This is a utility class and cannot be instantiated");
   private static final Set<Component> trackedMessages = Collections.newSetFromMap(new IdentityHashMap<>());

   public static void showTemporaryPrefixed(Object value, long durationMillis) {
      showTemporaryMessage(value, durationMillis, true);
   }

   private static void showTemporaryMessage(Object value, long durationMillis, boolean prefixed) {
      if (!MC.isSameThread()) {
         MC.execute(() -> showTemporaryMessage(value, durationMillis, prefixed));
      } else if (MC.player != null && MC.gui.hud != null) {
         Component displayed = addTrackedMessage(
            (Component)(prefixed ? format(value) : (value instanceof Component componentValue ? componentValue : Component.literal(String.valueOf(value))))
         );
         if (displayed != null) {
            CompletableFuture.delayedExecutor(Math.max(0L, durationMillis), TimeUnit.MILLISECONDS).execute(() -> MC.execute(() -> {
                  if (MC.gui.hud != null && MC.gui.hud.getChat() instanceof ChatComponentAccessor chat) {
                     if (chat.getMessages().removeIf(entry -> entry.content() == displayed)) {
                        chat.invokeRefreshTrimmedMessages();
                     }

                     trackedMessages.remove(displayed);
                  }
               }));
         }
      }
   }

   public static void sendText(String message) {
      if (MC.player != null && !DimasikClient.getInstance().getManagers().method_445__L5T1QCCjVKEnCU1H_1uf0v18().нл()) {
         message = FriendTeleportAliasRewriter.rewrite(message);
         if (message.startsWith(DimasikClient.getInstance().getManagers().getCommands().getPrefix().toString())) {
            DimasikClient.getInstance().getManagers().getCommands().execute(message);
         } else {
            if (BotWorldContexts.sendVisibleText(message)) {
               return;
            }

            if (message.startsWith(SERVER_COMMAND_PREFIX)) {
               MC.player.connection.sendCommand(message.substring(1));
            } else {
               MC.player.connection.sendChat(message);
            }
         }
      }
   }

   public static void show(Object value) {
      if (!MC.isSameThread()) {
         MC.execute(() -> show(value));
      } else if (MC.player != null && !UnhookState.诶Б()) {
         addTrackedMessage(format(value));
      }
   }

   public static void showWithPrefix(Object value, String prefix) {
      if (!MC.isSameThread()) {
         MC.execute(() -> show(value));
      } else if (MC.player != null && !UnhookState.诶Б()) {
         addTrackedMessage(formatWithPrefix(value, prefix));
      }
   }

   private static MutableComponent formatWithPrefix(Object value, String prefix) {
      MutableComponent message = Component.literal("");
      message.append(ColorUtils.rainbowText(prefix)).setStyle(Style.EMPTY.withBold(true));
      message.append(
         Component.literal(CUSTOM_PREFIX_SEPARATOR).setStyle(Style.EMPTY.withBold(false).withColor(TextColor.fromRgb(new Color(200, 200, 200).getRGB())))
      );
      if (value instanceof Component componentValue) {
         message.append(componentValue).setStyle(Style.EMPTY.withBold(false));
      } else {
         message.append(
            Component.literal(String.valueOf(value)).setStyle(Style.EMPTY.withBold(false).withColor(TextColor.fromRgb(new Color(200, 200, 200).getRGB())))
         );
      }

      return message;
   }

   public static void showPlain(String message) {
      if (!MC.isSameThread()) {
         MC.execute(() -> showPlain(message));
      } else if (MC.player != null && !UnhookState.诶Б()) {
         addTrackedMessage(Component.nullToEmpty(message));
      }
   }

   private static Component addTrackedMessage(Component message) {
      if (MC.player != null && MC.gui.hud != null) {
         ChatComponentAccessor chat = (ChatComponentAccessor)MC.gui.hud.getChat();
         GuiMessage previousEntry = chat.getMessages().isEmpty() ? null : chat.getMessages().getFirst();
         MC.gui.hud.getChat().addClientSystemMessage(message);
         trackedMessages.removeIf(tracked -> chat.getMessages().stream().noneMatch(entry -> entry.content() == tracked));
         if (!chat.getMessages().isEmpty() && chat.getMessages().getFirst() != previousEntry) {
            Component displayed = chat.getMessages().getFirst().content();
            trackedMessages.add(displayed);
            return displayed;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static void showTemporaryPlain(Object value, long durationMillis) {
      showTemporaryMessage(value, durationMillis, false);
   }

   private static MutableComponent format(Object value) {
      MutableComponent message = Component.literal("");
      message.append(ColorUtils.rainbowText(DEFAULT_PREFIX)).setStyle(Style.EMPTY.withBold(true));
      message.append(
         Component.literal(DEFAULT_PREFIX_SEPARATOR).setStyle(Style.EMPTY.withBold(false).withColor(TextColor.fromRgb(new Color(200, 200, 200).getRGB())))
      );
      if (value instanceof Component componentValue) {
         message.append(componentValue).setStyle(Style.EMPTY.withBold(false));
      } else {
         message.append(
            Component.literal(String.valueOf(value)).setStyle(Style.EMPTY.withBold(false).withColor(TextColor.fromRgb(new Color(200, 200, 200).getRGB())))
         );
      }

      return message;
   }

   private ChatMessages() {
      throw new UnsupportedOperationException(UTILITY_CLASS_MESSAGE);
   }

   public static void clearTrackedMessages() {
      if (!MC.isSameThread()) {
         MC.execute(ChatMessages::clearTrackedMessages);
      } else {
         if (MC.gui.hud != null
            && MC.gui.hud.getChat() instanceof ChatComponentAccessor chat
            && chat.getMessages().removeIf(entry -> trackedMessages.contains(entry.content()))) {
            chat.invokeRefreshTrimmedMessages();
         }

         trackedMessages.clear();
      }
   }
}
