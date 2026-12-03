package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import net.minecraft.ChatFormatting;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;

public class GpsCommand extends ClientCommand implements MinecraftAccess, ArgumentType {
   private static final String хн衣 = new String("gps");
   private static final String хнХ = new String("x");
   private static final String хн1 = new String("z");
   private static final String хнн = new String("off");
   private static final String хн_ = new String("info");
   private static final String хн0 = new String("Сейчас GPS отключен!");
   private static final String хну = new String("Информация о текущем GPS: ");
   private static final String хнI = new String("x: ");
   private static final String хны = new String("%.1f");
   private static final String хнш = new String(",");
   private static final String хнц = new String(".");
   private static final String х_Е = new String(" z: ");
   private static final String х_З = new String("%.1f");
   private static final String х_Н = new String(",");
   private static final String х_Щ = new String(".");
   private static final String х_а = new String("x");
   private static final String х_с = new String("z");
   public static boolean enabled = false;
   public static double targetX = 0.0;
   public static double targetZ = 0.0;

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      var1.then(
         this.argument(хнХ, PlayerCoordinateArgument.coordinate(PlayerCoordinateArgument.Axis.X))
            .then(this.argument(хн1, PlayerCoordinateArgument.coordinate(PlayerCoordinateArgument.Axis.Z)).executes(var0 -> {
               int var1x = (Integer)var0.getArgument(х_а, Integer.class);
               int var2 = (Integer)var0.getArgument(х_с, Integer.class);
               enabled = true;
               targetX = (double)var1x;
               targetZ = (double)var2;
               return 1;
            }))
      );
      var1.then(this.literal(хнн).executes(var0 -> {
         enabled = false;
         targetX = 0.0;
         targetZ = 0.0;
         return 1;
      }));
      var1.then(this.literal(хн_).executes(var0 -> {
         if (!enabled) {
            MutableComponent var1x = Component.literal(хн0).setStyle(Style.EMPTY.applyFormat(ChatFormatting.GRAY));
            ChatMessages.show(var1x);
         } else {
            MutableComponent var6 = Component.literal(хну).setStyle(Style.EMPTY.applyFormat(ChatFormatting.GRAY));
            MutableComponent var2 = Component.literal(хнI).setStyle(Style.EMPTY.applyFormat(ChatFormatting.GRAY));
            MutableComponent var3 = Component.literal(String.format(хны, targetX).replace(хнш, хнц)).setStyle(Style.EMPTY.applyFormat(ChatFormatting.WHITE));
            MutableComponent var4 = Component.literal(х_Е).setStyle(Style.EMPTY.applyFormat(ChatFormatting.GRAY));
            MutableComponent var5 = Component.literal(String.format(х_З, targetZ).replace(х_Н, х_Щ)).setStyle(Style.EMPTY.applyFormat(ChatFormatting.WHITE));
            ChatMessages.show(Component.literal("").append(var6).append(var2).append(var3).append(var4).append(var5));
         }

         return 1;
      }));
   }

   public GpsCommand() {
      super(хн衣);
   }

   public String parse(StringReader var1) throws CommandSyntaxException {
      return var1.readString();
   }

   private static class DecimalCoordinateArgument implements ArgumentType<Double> {
      public Double parse(StringReader reader) throws CommandSyntaxException {
         try {
            return reader.readDouble();
         } catch (CommandSyntaxException var3) {
            throw new DynamicCommandExceptionType(input -> Component.literal("Неверный формат координаты: " + input)).create(reader.getString());
         }
      }
   }
}
