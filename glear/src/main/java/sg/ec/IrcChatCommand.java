package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public class IrcChatCommand extends ClientCommand {
   private static final long г = 2000000000L;
   private long Ж;
   private static final String ЗУЦ = new String("irc");
   private static final String ЗУ4 = new String("string");
   private static final String ЗУя = new String("IRC: admin only.");
   private static final String ЗУ5 = new String("help");
   private static final String ЗУэ = new String("IRC admin commands:");
   private static final String ЗУ2 = new String(".irc /admin help - this list");
   private static final String ЗУ6 = new String(".irc /admin list - all connected users, game nick, server");
   private static final String ЗУ8 = new String("list");
   private static final String ЗУю = new String("IRC: unknown admin command. Use .irc /admin help");
   private static final String ЗУм = new String("string");
   private static final String ЗУь = new String("Модуль IRC выключен.");
   private static final String ЗУи = new String("/admin");
   private static final String ЗУе = new String("/admin ");
   private static final long ЗУМ = 2000000000L;
   private static final long ЗУч = 999999L;
   private static final long ЗУп = 1000000L;

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      var1.then(this.argument(ЗУ4, StringArgumentType.greedyString()).executes(var1x -> {
         String var2 = (String)var1x.getArgument(ЗУм, String.class);
         if (!DimasikClient.getInstance().getManagers().getModules().getIRC().isEnabled()) {
            ChatMessages.show(ЗУь);
            return 0;
         } else {
            String sx = var2.strip();
            if (!sx.equalsIgnoreCase(ЗУи) && !sx.regionMatches(true, 0, ЗУе, 0, 7)) {
               long sxx = System.nanoTime();
               if (!ChatRoleFormatter.method_38_414() && this.Ж != 0L) {
                  long sxxx = 2000000000L - (sxx - this.Ж);
                  if (sxxx > 0L) {
                     long sxxxx = (sxxx + 999999L) / 1000000L;
                     ChatMessages.show("Подождите " + sxxxx + " мс. перед следующим сообщением в IRC.");
                     return 0;
                  }
               }

               if (!PartyController.method_418__lPc430LIkyo22MjR_waxm6x().м(var2)) {
                  return 0;
               } else {
                  if (!ChatRoleFormatter.method_38_414()) {
                     this.Ж = sxx;
                  }

                  return 1;
               }
            } else {
               return this.Ш(sx.length() > 6 ? sx.substring(6).strip() : "");
            }
         }
      }));
   }

   private int Ш(String var1) {
      if (!ChatRoleFormatter.method_38_414()) {
         ChatMessages.show(ЗУя);
         return 0;
      } else if (var1.isEmpty() || var1.equalsIgnoreCase(ЗУ5)) {
         ChatMessages.show(ЗУэ);
         ChatMessages.show(ЗУ2);
         ChatMessages.show(ЗУ6);
         return 1;
      } else if (!var1.equalsIgnoreCase(ЗУ8)) {
         ChatMessages.show(ЗУю);
         return 0;
      } else {
         MessengerClient var2 = MessengerClient.method_437__os5yWULlFNfJ5be1_7e4ht();
         if (!var2.必()) {
            ChatMessages.show("IRC: " + var2.method_416__String_10kvj7p());
            return 0;
         } else {
            return 1;
         }
      }
   }

   public IrcChatCommand() {
      super(ЗУЦ);
   }
}
