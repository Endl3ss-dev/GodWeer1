package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;

public enum BookmarkServer {
   FUNTIME("FunTime", "FT", "play.funtime.su", List.of("play.funtime.su", "mc.funtime.su", "funtime.su")),
   HOLY_WORLD("HolyWorld", "HW", "mc.holyworld.ru", List.of("mc.holyworld.ru", "play.holyworld.ru", "holyworld.ru")),
   REALLY_WORLD("ReallyWorld", "RW", "mc.reallyworld.ru", List.of("mc.reallyworld.ru", "play.reallyworld.ru", "reallyworld.ru"));

   private final String displayName;
   private final String shortName;
   private final String defaultHost;
   private final List<String> hostAliases;

   private BookmarkServer(String displayName, String shortName, String defaultHost, List<String> hostAliases) {
      this.displayName = displayName;
      this.shortName = shortName;
      this.defaultHost = defaultHost;
      this.hostAliases = hostAliases;
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public String getShortName() {
      return this.shortName;
   }

   public String getDefaultHost() {
      return this.defaultHost;
   }

   public boolean matchesAlias(String address) {
      String host = normalizeHost(address);
      if (host.isEmpty()) {
         return false;
      } else {
         for (String alias : this.hostAliases) {
            if (host.equals(alias)) {
               return true;
            }
         }

         return false;
      }
   }

   public boolean matchesDomain(String address) {
      String host = normalizeHost(address);
      if (host.isEmpty()) {
         return false;
      } else {
         String domain = this.hostAliases.get(this.hostAliases.size() - 1);
         return host.equals(domain) || host.endsWith("." + domain);
      }
   }

   public static BookmarkServer findByAlias(String address) {
      for (BookmarkServer server : values()) {
         if (server.matchesAlias(address)) {
            return server;
         }
      }

      return null;
   }

   public static BookmarkServer getCurrent() {
      Minecraft client = Minecraft.getInstance();
      ServerData serverData = client.getCurrentServer();
      if (serverData == null && client.getConnection() != null) {
         serverData = client.getConnection().getServerData();
      }

      if (serverData == null) {
         return null;
      } else {
         for (BookmarkServer server : values()) {
            if (server.matchesDomain(serverData.ip)) {
               return server;
            }
         }

         return null;
      }
   }

   private static String normalizeHost(String address) {
      if (address != null && !address.isBlank()) {
         String host = address.trim().toLowerCase(Locale.ROOT);
         if (host.startsWith("[")) {
            int closingBracket = host.indexOf(93);
            if (closingBracket != -1) {
               host = host.substring(1, closingBracket);
            }
         } else {
            int portSeparator = host.lastIndexOf(58);
            if (portSeparator != -1 && host.indexOf(58) == portSeparator) {
               host = host.substring(0, portSeparator);
            }
         }

         if (host.endsWith(".")) {
            host = host.substring(0, host.length() - 1);
         }

         return host;
      } else {
         return "";
      }
   }
}
