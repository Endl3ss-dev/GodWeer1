package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public class HorizontalClipCommand extends ClientCommand {
   private static final double ач = 100.0;
   private static final double ап = 0.0;
   private static final String COMMAND_NAME = new String("hclip");
   private static final String DISTANCE_ARGUMENT = new String("distance");
   private static final double MAX_DISTANCE = 10000.0;
   private static final String DISTANCE_PARAMETER = new String("distance");

   private void setHorizontalPosition(double x, double z) {
      if (MinecraftAccess.MC.player != null && Double.isFinite(x) && Double.isFinite(z)) {
         MinecraftAccess.MC.player.setPos(x, MinecraftAccess.MC.player.getY(), z);
      }
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> root) {
      root.then(this.argument(DISTANCE_ARGUMENT, DoubleArgumentType.doubleArg(1.0, 10000.0)).executes(var1x -> {
         if (MinecraftAccess.MC.player == null) {
            return 0;
         } else {
            double var2 = DoubleArgumentType.getDouble(var1x, DISTANCE_PARAMETER);
            if (!Double.isFinite(var2)) {
               return 0;
            } else {
               double var4 = Math.toRadians((double)MinecraftAccess.MC.player.getYRot());
               double var6 = MinecraftAccess.MC.player.getX() - Math.sin(var4) * var2;
               double var8 = MinecraftAccess.MC.player.getZ() + Math.cos(var4) * var2;
               this.setHorizontalPosition(var6, var8);
               return 1;
            }
         }
      }));
   }

   public HorizontalClipCommand() {
      super(COMMAND_NAME);
   }
}
