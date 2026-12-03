package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.fabricmc.loader.api.FabricLoader;

public final class VoicechatAvailability {
   private static volatile boolean pluginInitialized;
   private static volatile boolean connected;
   private static volatile boolean disabled;
   private static final String хнк = new String("voicechat");
   private static final String хн3 = new String("voicechat_api");

   public static boolean isDisabled() {
      return disabled;
   }

   static void setPluginInitialized(boolean var0) {
      pluginInitialized = var0;
      if (!var0) {
         connected = false;
         disabled = false;
      }
   }

   private VoicechatAvailability() {
   }

   static void setConnected(boolean var0) {
      connected = var0;
      if (!var0) {
         disabled = false;
      }
   }

   public static boolean isConnected() {
      return connected;
   }

   public static boolean isReady() {
      return areModsLoaded() && pluginInitialized && connected && !disabled;
   }

   public static boolean isPluginInitialized() {
      return pluginInitialized;
   }

   static void setDisabled(boolean var0) {
      disabled = var0;
   }

   public static boolean areModsLoaded() {
      FabricLoader var0 = FabricLoader.getInstance();
      return var0.isModLoaded(хнк) && var0.isModLoaded(хн3);
   }
}
