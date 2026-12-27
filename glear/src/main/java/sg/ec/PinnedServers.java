package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import java.util.Locale;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerData.Type;

public final class PinnedServers {
   private static final List<PinnedServers.Entry> entries = List.of();
   private static final String DEFAULT_PORT_SUFFIX = ":25565";
   private static final String сою = null;
   private static final String сом = null;
   private static final int соь = 0;

   public static boolean ensurePinnedOrder(List<ServerData> servers) {
      if (servers != null && !hasPinnedOrder(servers)) {
         ServerData[] pinnedServers = new ServerData[entries.size()];

         for (int sx = 0; sx < entries.size(); sx++) {
            PinnedServers.Entry entry = entries.get(sx);
            ServerData existingServer = removeMatchingServers(servers, entry.address());
            if (existingServer != null) {
               existingServer.name = entry.name();
               pinnedServers[sx] = existingServer;
            } else {
               pinnedServers[sx] = new ServerData(entry.name(), entry.address(), Type.OTHER);
            }
         }

         for (int sxx = pinnedServers.length - 1; sxx >= 0; sxx--) {
            servers.add(0, pinnedServers[sxx]);
         }

         return true;
      } else {
         return false;
      }
   }

   private static boolean hasPinnedOrder(List<ServerData> servers) {
      if (servers.size() < entries.size()) {
         return false;
      } else {
         for (int index = 0; index < entries.size(); index++) {
            PinnedServers.Entry entry = entries.get(index);
            ServerData server = servers.get(index);
            if (!addressesEqual(server.ip, entry.address()) || !entry.name().equals(server.name)) {
               return false;
            }
         }

         return true;
      }
   }

   private static boolean addressesEqual(String firstAddress, String secondAddress) {
      return normalizeAddress(firstAddress).equals(normalizeAddress(secondAddress));
   }

   public static PinnedServers.Background getBackground(ServerData server) {
      if (server == null) {
         return null;
      } else {
         for (PinnedServers.Entry entry : entries) {
            if (addressesEqual(server.ip, entry.address())) {
               return new PinnedServers.Background(entry.fill());
            }
         }

         return null;
      }
   }

   public static boolean isPinned(ServerData server) {
      return server != null && isPinnedAddress(server.ip);
   }

   private static boolean isPinnedAddress(String address) {
      for (PinnedServers.Entry entry : entries) {
         if (addressesEqual(address, entry.address())) {
            return true;
         }
      }

      return false;
   }

   private static String normalizeAddress(String address) {
      if (address == null) {
         return "";
      } else {
         String normalized = address.trim().toLowerCase(Locale.ROOT);
         return normalized.endsWith(":25565") ? normalized.substring(0, normalized.length() - 6) : normalized;
      }
   }

   private static ServerData removeMatchingServers(List<ServerData> servers, String address) {
      ServerData firstMatch = null;
      int index = 0;

      while (index < servers.size()) {
         ServerData server = servers.get(index);
         if (!addressesEqual(server.ip, address)) {
            index++;
         } else {
            ServerData removedServer = servers.remove(index);
            if (firstMatch == null) {
               firstMatch = removedServer;
            }
         }
      }

      return firstMatch;
   }

   private PinnedServers() {
   }

   public static record Background(int fill) {
      public int fill(boolean hovered) {
         if (!hovered) {
            return this.fill;
         } else {
            int alpha = Math.min(255, (this.fill >>> 24 & 0xFF) + 34);
            return alpha << 24 | this.fill & 16777215;
         }
      }
   }

   private static record Entry(String name, String address, int fill) {
   }
}
