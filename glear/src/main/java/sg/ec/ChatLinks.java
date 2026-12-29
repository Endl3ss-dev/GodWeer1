package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.function.UnaryOperator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;

public final class ChatLinks {
   private static final String ащ必 = new String(")]}");
   private static final String ащП = new String(".,;!");
   private static final String ащф = new String("www.");
   private static final String ащл = new String("http");
   private static final String ащД = new String("https");
   private static final int ащШ = 5636095;
   private static final String ащР = new String(" [");
   private static final String ащз = new String("http");
   private static final String ащр = new String("https");
   private static final String ащГ = new String("([{");
   private static final String ащт = new String("(?:https?://|www\\.)[^\\s\\p{Cntrl}\\\"'<>§]+");
   private static final Pattern LINK_PATTERN = Pattern.compile(ащт, 2);

   private static boolean isAllowedUri(URI uri) {
      return uri.getHost() != null && uri.getUserInfo() == null && (ащз.equalsIgnoreCase(uri.getScheme()) || ащр.equalsIgnoreCase(uri.getScheme()));
   }

   public static String toTextWithTargets(Component component) {
      StringBuilder var1 = new StringBuilder();
      LinkedHashSet<URI> var2 = new LinkedHashSet<>();
      component.visit((var2xx, var3) -> {
         var1.append(var3);
         ClickEvent click4x = var2xx.getClickEvent();
         if (click4x != null && click4x.getAction() == ClickEvent.Action.OPEN_URL) {
            try {
               URI uri4x = URI.create(click4x.getValue());
               if (isAllowedUri(uri4x)) {
                  var2.add(uri4x);
               }
            } catch (RuntimeException ignored) {
            }
         }

         return Optional.empty();
      }, Style.EMPTY);

      for (URI var4 : var2) {
         if (var1.indexOf(var4.toString()) < 0) {
            var1.append(ащР).append(var4).append(']');
         }
      }

      return var1.toString();
   }

   public static MutableComponent makeClickable(String text) {
      MutableComponent var1 = Component.empty();
      int var2 = 0;

      for (ChatLinks.LinkSpan var4 : findLinks(text)) {
         var1.append(Component.literal(text.substring(var2, var4.start())));
         var1.append(
            Component.literal(text.substring(var4.start(), var4.end()))
               .setStyle(Style.EMPTY.withColor(5636095).withUnderlined(true).withClickEvent(new net.minecraft.network.chat.ClickEvent(net.minecraft.network.chat.ClickEvent.Action.OPEN_URL, var4.target())))
         );
         var2 = var4.end();
      }

      var1.append(Component.literal(text.substring(var2)));
      return var1;
   }

   public static List<ChatLinks.LinkSpan> findLinks(String text) {
      ArrayList var1 = new ArrayList();
      Matcher var2 = LINK_PATTERN.matcher(text);

      while (var2.find()) {
         String var3;
         for (var3 = var2.group(); !var3.isEmpty(); var3 = var3.substring(0, var3.length() - 1)) {
            char var4 = var3.charAt(var3.length() - 1);
            int var5 = ащ必.indexOf(var4);
            boolean var6 = var5 >= 0 && var3.chars().filter(var1x -> var1x == var4).count() > var3.chars().filter(var1x -> var1x == ащГ.charAt(var5)).count();
            if (ащП.indexOf(var4) < 0 && !var6) {
               break;
            }
         }

         try {
            URI var8 = URI.create(var3.regionMatches(true, 0, ащф, 0, 4) ? "https://" + var3 : var3);
            if (var8.getHost() != null && var8.getUserInfo() == null && (ащл.equalsIgnoreCase(var8.getScheme()) || ащД.equalsIgnoreCase(var8.getScheme()))) {
               var1.add(new ChatLinks.LinkSpan(var2.start(), var2.start() + var3.length(), var8));
            }
         } catch (IllegalArgumentException var7) {
         }
      }

      return List.copyOf(var1);
   }

   private ChatLinks() {
   }

   public static MutableComponent mapClickEvents(Component component, UnaryOperator<ClickEvent> mapper) {
      MutableComponent var2 = Component.empty();
      component.visit((var2xx, var3) -> {
         ClickEvent var4 = var2xx.getClickEvent();
         var2xx = var2xx.withClickEvent(var4 == null ? null : mapper.apply(var4));
         var2.append(makeClickable(var3).withStyle(var2xx));
         return Optional.empty();
      }, Style.EMPTY);
      return var2;
   }

   public static MutableComponent sanitize(Component component) {
      return mapClickEvents(component, var0x -> {
         if (var0x != null && var0x.getAction() == ClickEvent.Action.OPEN_URL) {
            try {
               if (isAllowedUri(URI.create(var0x.getValue()))) {
                  return var0x;
               }
            } catch (RuntimeException ignored) {
            }
         }

         return null;
      });
   }

   public static record LinkSpan(int start, int end, URI target) {
   }
}
