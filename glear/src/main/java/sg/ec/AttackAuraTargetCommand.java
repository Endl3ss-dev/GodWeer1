package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.world.entity.player.Player;

public final class AttackAuraTargetCommand extends ClientCommand implements MinecraftAccess {
   private static final String ЗЪ9 = new String("target");
   private static final String ЗЪк = new String("off");
   private static final String ЗЪ3 = new String("name");
   private static final String ЗЪ衣 = new String("Цель не задана. ");
   private static final String ЗЪХ = new String(".target <ник>");
   private static final String ЗЪ1 = new String(" — приоритетная цель, ");
   private static final String ЗЪн = new String(".target off");
   private static final String ЗЪ_ = new String(" — снять.");
   private static final String ЗЪ0 = new String("Приоритетная цель: ");
   private static final String ЗЪу = new String("off");
   private static final String ЗЪI = new String("Приоритетная цель AttackAura: ");
   private static final String ЗЪы = new String("Цель уже снята.");
   private static final String ЗЪш = new String("Цель снята: ");
   private static final String ЗЪц = new String("name");

   private int method_440__int(String var1) {
      String var2 = this.method_440__String_10kvj7p(var1.trim());
      if (!var2.isEmpty() && !var2.equalsIgnoreCase(ЗЪу)) {
         SelectedPlayerHighlight.setSelectedName(var2);
         ChatMessages.show(
            Component.literal(ЗЪI)
               .setStyle(Style.EMPTY.withColor(ChatFormatting.GRAY))
               .append(Component.literal(var2).setStyle(Style.EMPTY.withColor(ChatFormatting.RED)))
         );
         return 1;
      } else {
         return this.method_5f__int();
      }
   }

   public AttackAuraTargetCommand() {
      super(ЗЪ9);
   }

   private String method_440__String_10kvj7p(String var1) {
      if (var1.isEmpty()) {
         return var1;
      } else {
         if (MC.player != null && MC.player.connection != null) {
            for (PlayerInfo var3 : MC.player.connection.getListedOnlinePlayers()) {
               String var4 = var3.getProfile().name();
               if (var4.equalsIgnoreCase(var1)) {
                  return var4;
               }
            }
         }

         if (MC.level != null) {
            for (Player var6 : MC.level.players()) {
               String var7 = var6.getGameProfile().name();
               if (var7.equalsIgnoreCase(var1)) {
                  return var7;
               }
            }
         }

         return var1;
      }
   }

   private int method_44a__int() {
      if (!SelectedPlayerHighlight.hasSelection()) {
         ChatMessages.show(
            Component.literal(ЗЪ衣)
               .setStyle(Style.EMPTY.withColor(ChatFormatting.GRAY))
               .append(Component.literal(ЗЪХ).setStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)))
               .append(Component.literal(ЗЪ1).setStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)))
               .append(Component.literal(ЗЪн).setStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)))
               .append(Component.literal(ЗЪ_).setStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)))
         );
         return 1;
      } else {
         ChatMessages.show(
            Component.literal(ЗЪ0)
               .setStyle(Style.EMPTY.withColor(ChatFormatting.GRAY))
               .append(Component.literal(SelectedPlayerHighlight.getSelectedName()).setStyle(Style.EMPTY.withColor(ChatFormatting.RED)))
         );
         return 1;
      }
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      ((LiteralArgumentBuilder)var1.executes(var1x -> this.method_44a__int()))
         .then(this.literal(ЗЪк).executes(var1x -> this.method_5f__int()))
         .then(
            this.argument(ЗЪ3, PlayerNameArgument.players(PlayerNameArgument.Scope.ALL))
               .executes(var1x -> this.method_440__int((String)var1x.getArgument(ЗЪц, String.class)))
         );
   }

   private int method_5f__int() {
      if (!SelectedPlayerHighlight.hasSelection()) {
         ChatMessages.show(ЗЪы);
         return 1;
      } else {
         String var1 = SelectedPlayerHighlight.getSelectedName();
         SelectedPlayerHighlight.clear();
         ChatMessages.show(
            Component.literal(ЗЪш)
               .setStyle(Style.EMPTY.withColor(ChatFormatting.GRAY))
               .append(Component.literal(var1).setStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)))
         );
         return 1;
      }
   }
}
