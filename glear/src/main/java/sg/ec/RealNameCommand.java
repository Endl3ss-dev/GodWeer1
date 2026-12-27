package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.client.multiplayer.PlayerInfo;

public class RealNameCommand extends ClientCommand implements MinecraftAccess {
   private static final String Щлф = new String("realname");
   private static final String Щлл = new String("rn");
   private static final String ЩлД = new String("name");
   private static final String ЩлШ = new String(" ");
   private static final String ЩлР = new String(" ");
   private static final String Щлз = new String("name");

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      var1.then(this.argument(ЩлД, StringArgumentType.word()).executes(var1x -> {
         String var2 = (String)var1x.getArgument(Щлз, String.class);

         for (PlayerInfo sx : MC.player.connection.getListedOnlinePlayers()) {
            String sxx = ChatFormatting.stripFormatting(sx.getTabListDisplayName().getString());
            if (this.ч(sxx, var2)) {
               ChatMessages.show(sxx + " -> " + sx.getProfile().name());
               return 1;
            }
         }

         for (PlayerInfo sxx : MC.player.connection.getListedOnlinePlayers()) {
            String sxxx = ChatFormatting.stripFormatting(sxx.getTabListDisplayName().getString());
            if (this.З(sxxx, var2)) {
               ChatMessages.show(sxxx + " -> " + sxx.getProfile().name());
            }
         }

         return 1;
      }));
   }

   public boolean З(String var1, String var2) {
      for (String var6 : var1.split(ЩлР)) {
         if (var6.toLowerCase().startsWith(var2.toLowerCase())) {
            return true;
         }
      }

      return false;
   }

   public RealNameCommand() {
      super(Щлф, Щлл);
   }

   public boolean ч(String var1, String var2) {
      for (String var6 : var1.split(ЩлШ)) {
         if (var6.equalsIgnoreCase(var2)) {
            return true;
         }
      }

      return false;
   }
}
