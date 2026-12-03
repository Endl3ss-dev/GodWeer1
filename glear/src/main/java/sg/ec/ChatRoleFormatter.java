package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Locale;
import java.util.Set;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FontDescription;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.FontDescription.Resource;
import net.minecraft.resources.Identifier;
import offline.safety.LocalIdentity;
import offline.safety.OptionalProfile;

public final class ChatRoleFormatter {
   private static final String ъФ = "ꔂ";
   private static final String ъЮ = null;
   private static final String ъъ = null;
   private static final String ъЛ = null;
   private static final String ЕЖЖ = new String("ADMIN");
   private static final String ЕЖЭ = new String("BETA");
   private static final String ЕЖЙ = new String("YOUTUBE");
   private static final String ЕЖФ = new String("ADMIN");
   private static final String ЕЖЮ = new String("BETA");
   private static final String ЕЖъ = new String("MEDIA");
   private static final String ЕЖЛ = new String("USER");
   private static final String ЕЖO = new String("DEFAULT");
   private static final String ЕЖТ = new String("ADMIN");
   private static final String ЕЖЧ = new String("BETA");
   private static final String ЕЖв = new String("YOUTUBE");
   private static final String ЕЖж = new String("ꔂ");
   private static final String ЕЖщ = new String("ꔃ");
   private static final String ЕЖ7 = new String("ꔆ");
   private static final String ЕЖl = new String("ꔇ");
   private static final String ЕЖо = new String("ꔂ");
   private static final String ЕЖЪ = new String("ꔃ");
   private static final String ЕЖй = new String("ꔆ");
   private static final String ЕЖЯ = new String("ꔇ");
   private static final String ЕЖЦ = new String(" ");
   private static final String ЕЖ4 = new String("ꔂ");
   private static final String ЕЖя = new String("ꔂ");
   private static final String ЕЖ5 = new String("ꔃ");
   private static final String ЕЖэ = new String("ꔃ");
   private static final String ЕЖ2 = new String("ꔆ");
   private static final String ЕЖ6 = new String("ꔆ");
   private static final String ЕЖ8 = new String("ꔇ");
   private static final String ЕЖю = new String("ꔇ");
   private static final String ЕЖм = new String("DEFAULT");
   private static final String ЕЖь = new String("ADMIN");
   private static final String ЕЖи = new String("ADMINISTRATOR");
   private static final String ЕЖе = new String("BETA");
   private static final String ЕЖМ = new String("YOUTUBE");
   private static final String ЕЖч = new String("MEDIA");
   private static final String ЕЖп = new String("YOUTUBER");
   private static final String ЕЖЫ = new String("ADMIN");
   private static final String ЕЖ诶 = new String("BETA");
   private static final String ЕЖБ = new String("YOUTUBE");
   private static final String ЕЖ西 = new String("DEFAULT");
   private static final String ЕЖК = new String("ADMIN");
   private static final String ЕЖ弟 = new String("BETA");
   private static final String ЕЖО = new String("YOUTUBE");
   private static final String ЕЖВ = new String("DEFAULT");
   private static final String ЕЖЬ = new String("dimasik");
   private static final String ЕЖУ = new String("roles");
   private static final int ЕЖб = 16777215;
   private static final int ЕЖС = 13158600;
   private static final Set<String> WIRE_ROLES = Set.of(ЕЖК, ЕЖ弟, ЕЖО, ЕЖВ);
   private static final FontDescription ROLE_FONT = new Resource(Identifier.fromNamespaceAndPath(ЕЖЬ, ЕЖУ));
   private static final Style ROLE_STYLE = Style.EMPTY.withFont(ROLE_FONT).withColor(16777215).withBold(false);
   private static final Style MESSAGE_STYLE = Style.EMPTY.withColor(13158600).withBold(false);

   public static Component formatPartyChat(PartyChatMessage message) {
      return styledMessage(getRoleGlyph(message.role()), "<" + message.member() + "> " + message.text());
   }

   private static Component styledMessage(String glyph, String text) {
      MutableComponent var2 = Component.empty();
      if (!glyph.isEmpty()) {
         var2.append(Component.literal(glyph).setStyle(ROLE_STYLE));
         var2.append(ЕЖЦ);
      }

      return var2.append(Component.literal(text).setStyle(MESSAGE_STYLE));
   }

   public static String prefixLocalRole(String text) {
      String var1 = text == null ? "" : text;
      return !var1.startsWith(ЕЖо) && !var1.startsWith(ЕЖЪ) && !var1.startsWith(ЕЖй) && !var1.startsWith(ЕЖЯ)
         ? getRoleGlyph(getLocalRole()) + " " + var1
         : var1;
   }

   public static String getLocalRole() {
      return OptionalProfile.get() != null && LocalIdentity.model() != null && LocalIdentity.model().getRole() != null
         ? normalizeRole(String.valueOf(LocalIdentity.model().getRole()))
         : ЕЖO;
   }

   public static String formatPartyChatText(PartyChatMessage message) {
      String var1 = getRoleGlyph(message.role());
      return (var1.isEmpty() ? "" : var1 + " ") + "<" + message.member() + "> " + message.text();
   }

   private ChatRoleFormatter() {
   }

   public static Component formatDirectMessage(String sender, String message) {
      String var2 = message == null ? "" : message;
      String var3 = leadingRoleGlyph(var2);
      if (!var3.isEmpty()) {
         var2 = var2.substring(var3.length()).stripLeading();
      }

      return styledMessage(var3, sender + " -> " + var2);
   }

   public static String getRoleGlyph(String role) {
      if (role != null && !role.isBlank()) {
         String var1 = normalizeRole(role);

         return switch (var1) {
            case "ADMIN" -> ЕЖж;
            case "BETA" -> ЕЖщ;
            case "YOUTUBE" -> ЕЖ7;
            default -> ЕЖl;
         };
      } else {
         return "";
      }
   }

   public static boolean method_38_414() {
      return OptionalProfile.get() != null && LocalIdentity.model() != null && "ADMIN".equals(LocalIdentity.model().getRole().name());
   }

   public static String formatDirectMessageText(String sender, String message) {
      String var2 = message == null ? "" : message;
      String var3 = leadingRoleGlyph(var2);
      if (!var3.isEmpty()) {
         var2 = var2.substring(var3.length()).stripLeading();
      }

      return (var3.isEmpty() ? "" : var3 + " ") + sender + " -> " + var2;
   }

   private static String leadingRoleGlyph(String text) {
      if (text.startsWith(ЕЖ4)) {
         return ЕЖя;
      } else if (text.startsWith(ЕЖ5)) {
         return ЕЖэ;
      } else if (text.startsWith(ЕЖ2)) {
         return ЕЖ6;
      } else {
         return text.startsWith(ЕЖ8) ? ЕЖю : "";
      }
   }

   public static boolean isValidWireRole(String role) {
      return role == null || WIRE_ROLES.contains(role.trim().toUpperCase(Locale.ROOT));
   }

   public static String getRoleLabel(String role) {
      String var1 = normalizeRole(role);

      return switch (var1) {
         case "ADMIN" -> ЕЖФ;
         case "BETA" -> ЕЖЮ;
         case "YOUTUBE" -> ЕЖъ;
         default -> ЕЖЛ;
      };
   }

   private static String normalizeRole(String role) {
      String var1 = role == null ? ЕЖм : role.trim().toUpperCase(Locale.ROOT);

      return switch (var1) {
         case "ADMIN", "ADMINISTRATOR" -> ЕЖЫ;
         case "BETA" -> ЕЖ诶;
         case "YOUTUBE", "MEDIA", "YOUTUBER" -> ЕЖБ;
         default -> ЕЖ西;
      };
   }
}
