package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.multiplayer.chat.GuiMessage;
import net.minecraft.client.multiplayer.chat.GuiMessage.Line;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import sg.mx.ChatComponentAccessor;

public final class ChatMessageCopier {
   private static final int хИ = 40;
   private static FormattedCharSequence hoveredSequence;
   private static final String NOTIFICATION_ICON = new String("H");
   private static final String COPIED_MESSAGE = new String("Скопировано");
   private static final double CHAT_LEFT_OFFSET = 4.0;
   private static final double CHAT_BOTTOM_OFFSET = 40.0;

   private static int findLineAtMouse(Minecraft minecraft, ChatComponent chat, ChatComponentAccessor accessor, List<Line> lines) {
      double chatScale = accessor.invokeGetChatScale();
      if (chatScale <= 0.0) {
         return -1;
      } else {
         double mouseX = minecraft.mouseHandler.xpos() * (double)minecraft.getWindow().getGuiScaledWidth() / (double)minecraft.getWindow().getScreenWidth();
         double mouseY = minecraft.mouseHandler.ypos() * (double)minecraft.getWindow().getGuiScaledHeight() / (double)minecraft.getWindow().getScreenHeight();
         double chatX = mouseX / chatScale - 4.0;
         double lineY = ((double)minecraft.getWindow().getGuiScaledHeight() - mouseY - 40.0) / ((double)accessor.invokeGetLineHeight() * chatScale);
         if (!(chatX < 0.0) && !(chatX > (double)accessor.invokeGetWidth() / chatScale) && !(lineY < 0.0)) {
            int lineIndex = Mth.floor(lineY + (double)accessor.getScrolledLines());
            int visibleCount = Math.min(chat.getLinesPerPage(), lines.size());
            return lineIndex >= 0 && lineIndex < lines.size() && lineIndex < visibleCount + accessor.getScrolledLines() ? lineIndex : -1;
         } else {
            return -1;
         }
      }
   }

   public static void setHoveredSequence(FormattedCharSequence sequence) {
      hoveredSequence = sequence;
   }

   private static int findSequenceLine(List<Line> lines, FormattedCharSequence sequence) {
      if (sequence == null) {
         return -1;
      } else {
         for (int identityIndex = 0; identityIndex < lines.size(); identityIndex++) {
            if (lines.get(identityIndex).content() == sequence) {
               return identityIndex;
            }
         }

         String text = toPlainText(sequence);
         if (text.isEmpty()) {
            return -1;
         } else {
            for (int contentIndex = 0; contentIndex < lines.size(); contentIndex++) {
               if (text.equals(toPlainText(lines.get(contentIndex).content()))) {
                  return contentIndex;
               }
            }

            return -1;
         }
      }
   }

   private ChatMessageCopier() {
   }

   public static void clearHoveredSequence() {
      hoveredSequence = null;
   }

   private static String getMessageText(ChatComponentAccessor accessor, List<Line> lines, int lineIndex) {
      int entryStart = lineIndex;

      while (entryStart > 0 && !lines.get(entryStart).endOfEntry()) {
         entryStart--;
      }

      List messages = accessor.getMessages();
      if (messages != null && !messages.isEmpty()) {
         int messageIndex = 0;

         for (int boundaryIndex = 0; boundaryIndex < entryStart; boundaryIndex++) {
            if (lines.get(boundaryIndex).endOfEntry()) {
               messageIndex++;
            }
         }

         if (messageIndex >= 0 && messageIndex < messages.size()) {
            Component component = ((GuiMessage)messages.get(messageIndex)).content();
            if (component != null) {
               String messageText = component.getString();
               if (messageText != null && !messageText.isBlank()) {
                  return messageText.strip();
               }
            }
         }
      }

      int entryEnd = entryStart;

      while (entryEnd + 1 < lines.size() && !lines.get(entryEnd + 1).endOfEntry()) {
         entryEnd++;
      }

      StringBuilder text = new StringBuilder();

      for (int index = entryEnd; index >= entryStart; index--) {
         text.append(toPlainText(lines.get(index).content()));
      }

      return text.toString().strip();
   }

   private static String toPlainText(FormattedCharSequence sequence) {
      if (sequence == null) {
         return "";
      } else {
         StringBuilder text = new StringBuilder();
         sequence.accept((index, style, codePoint) -> {
            text.appendCodePoint(codePoint);
            return true;
         });
         return text.toString();
      }
   }

   public static boolean copyHoveredMessage() {
      Minecraft minecraft = Minecraft.getInstance();
      if (minecraft != null && minecraft.gui.hud != null) {
         ChatComponent chat = minecraft.gui.hud.getChat();
         ChatComponentAccessor accessor = (ChatComponentAccessor)chat;
         List lines = accessor.getVisibleMessages();
         if (lines != null && !lines.isEmpty()) {
            int lineIndex = findSequenceLine(lines, hoveredSequence);
            if (lineIndex < 0) {
               lineIndex = findLineAtMouse(minecraft, chat, accessor, lines);
            }

            if (lineIndex < 0) {
               return false;
            } else {
               String messageText = getMessageText(accessor, lines, lineIndex);
               if (messageText != null && !messageText.isBlank()) {
                  minecraft.keyboardHandler.setClipboard(messageText);
                  NotificationOverlay.З(NOTIFICATION_ICON, Localization.translate(COPIED_MESSAGE), -1);
                  return true;
               } else {
                  return false;
               }
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }
}
