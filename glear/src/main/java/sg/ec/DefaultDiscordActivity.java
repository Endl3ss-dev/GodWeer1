package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import offline.safety.LocalIdentity;

public final class DefaultDiscordActivity {
   private static final String DISCORD_LABEL = new String("Discord");
   private static final String DISCORD_URL = new String("https://discord.gg/dimasikclient");
   private static final String WEBSITE_LABEL = new String("Website");
   public static final long APPLICATION_ID = 1521827847151554590L;
   private static final String WEBSITE_URL = new String("https://dimasclient.fun");
   public static final String аю = null;
   public static final String ам = null;
   private static final String STATE = new String("Build: Fabric 26.2");
   public static final String аи = null;
   public static final String ае = null;
   public static final boolean Щl = false;
   public static final boolean Що = false;
   public static final long НЭ = 0L;
   public static final long НЙ = 0L;
   private static final String LARGE_IMAGE = new String("https://s13.gifyu.com/images/b7MT8.gif");
   static int userIdentifier = LocalIdentity.model().getUserIdentifier();
   static String userName = LocalIdentity.model().getName();
   static String userRole = String.valueOf(LocalIdentity.model().getRole());
   public static final String DETAILS = "Role: " + userRole;
   public static final String LARGE_TEXT = userName + " | " + userIdentifier;
   private static final long CONFIG_APPLICATION_ID = 1521827847151554590L;
   public static final List<DiscordActivityButton> BUTTONS = List.of(
      new DiscordActivityButton(DISCORD_LABEL, DISCORD_URL), new DiscordActivityButton(WEBSITE_LABEL, WEBSITE_URL)
   );
   public static final DiscordActivityConfig CONFIG = new DiscordActivityConfig(
      1521827847151554590L, DETAILS, STATE, LARGE_IMAGE, LARGE_TEXT, "", "", true, true, 15000L, 10000L, BUTTONS
   );
   private static final long UPDATE_INTERVAL_MILLIS = 15000L;
   private static final long RECONNECT_INTERVAL_MILLIS = 10000L;

   private DefaultDiscordActivity() {
   }
}
