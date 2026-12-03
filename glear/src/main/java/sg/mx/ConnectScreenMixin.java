package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Base64;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerList;
import net.minecraft.client.multiplayer.TransferState;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.AccountListConfigFile;

@Mixin({ConnectScreen.class})
public class ConnectScreenMixin {
   @Inject(
      method = {"startConnecting(Lnet/minecraft/client/gui/screens/Screen;Lnet/minecraft/client/Minecraft;Lnet/minecraft/client/multiplayer/resolver/ServerAddress;Lnet/minecraft/client/multiplayer/ServerData;ZLnet/minecraft/client/multiplayer/TransferState;)V"},
      at = {@At("HEAD")}
   )
   private static void rememberAccountServer(
      Screen var0, Minecraft var1, ServerAddress var2, ServerData var3, boolean var4, TransferState var5, CallbackInfo var6
   ) {
      if (var1 != null && var2 != null) {
         try {
            String var7 = var1.getUser().getName();
            String var8 = var3 != null && var3.name != null ? var3.name.trim() : "";
            String var9 = var3 != null && var3.ip != null ? var3.ip.trim() : "";
            String var10 = var2.getHost();
            int var11 = var2.getPort();
            String var12 = var10 == null || var10.isBlank() ? "" : (var11 > 0 && var11 != 25565 ? var10 + ":" + var11 : var10);
            String var13 = !var9.isBlank() ? var9 : var12;
            byte[] var14 = var3 == null ? null : var3.getIconBytes();
            if ((var14 == null || var14.length == 0) && !var13.isBlank()) {
               ServerData var15 = new ServerList(var1).get(var13);
               if (var15 != null) {
                  var14 = var15.getIconBytes();
               }
            }

            byte[] var18 = var14 != null && var14.length != 0 ? ServerData.validateIcon(var14) : null;
            String var16 = var18 == null ? "" : Base64.getEncoder().encodeToString(var18);
            AccountListConfigFile.rememberServer(var7, !var8.isBlank() ? var8 : var13, var13, var16);
         } catch (RuntimeException var17) {
         }
      }
   }
}
