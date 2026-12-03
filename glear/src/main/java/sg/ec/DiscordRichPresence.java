package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.lang.management.ManagementFactory;
import java.util.function.BiConsumer;

public class DiscordRichPresence {
   private static final Gson GSON = new Gson();
   private static BiConsumer<Integer, String> onError = DiscordRichPresence::logError;
   private static DiscordIpcTransport transport;
   private static Runnable onReady;
   private static boolean ready;
   private static JsonObject pendingActivity;
   private static DiscordUser user;

   public static boolean connect(long clientId, Runnable readyCallback) {
      transport = DiscordIpcTransport.connect(DiscordRichPresence::handlePacket);
      if (transport == null) {
         return false;
      } else {
         onReady = readyCallback;
         JsonObject handshake = new JsonObject();
         handshake.addProperty("v", 1);
         handshake.addProperty("client_id", Long.toString(clientId));
         transport.send(DiscordIpcOpcode.Handshake, handshake);
         return true;
      }
   }

   private static void sendActivity() {
      JsonObject arguments = new JsonObject();
      arguments.addProperty("pid", getProcessId());
      arguments.add("activity", pendingActivity);
      JsonObject request = new JsonObject();
      request.addProperty("cmd", "SET_ACTIVITY");
      request.add("args", arguments);
      transport.send(DiscordIpcOpcode.Frame, request);
      pendingActivity = null;
   }

   public static void setActivity(DiscordActivity activity) {
      if (transport != null) {
         pendingActivity = activity.toJson();
         if (ready) {
            sendActivity();
         }
      }
   }

   private static void logError(int code, String message) {
      System.err.println("Discord IPC error " + code + " with message: " + message);
   }

   private static void handlePacket(DiscordIpcPacket packet) {
      if (packet.opcode() == DiscordIpcOpcode.Close) {
         if (onError != null) {
            onError.accept(packet.data().get("code").getAsInt(), packet.data().get("message").getAsString());
         }

         close();
      } else if (packet.opcode() == DiscordIpcOpcode.Frame) {
         if (packet.data().has("evt") && packet.data().get("evt").getAsString().equals("ERROR")) {
            JsonObject error = packet.data().getAsJsonObject("data");
            if (onError != null) {
               onError.accept(error.get("code").getAsInt(), error.get("message").getAsString());
            }
         } else if (packet.data().has("cmd") && packet.data().get("cmd").getAsString().equals("DISPATCH")) {
            ready = true;
            user = (DiscordUser)GSON.fromJson(packet.data().getAsJsonObject("data").getAsJsonObject("user"), DiscordUser.class);
            if (onReady != null) {
               onReady.run();
            }

            if (pendingActivity != null) {
               sendActivity();
            }
         }
      }
   }

   public static boolean isConnected() {
      return transport != null;
   }

   public static DiscordUser getUser() {
      return user;
   }

   private static int getProcessId() {
      String runtimeName = ManagementFactory.getRuntimeMXBean().getName();
      return Integer.parseInt(runtimeName.substring(0, runtimeName.indexOf(64)));
   }

   public static void setErrorCallback(BiConsumer<Integer, String> callback) {
      onError = callback;
   }

   public static void close() {
      if (transport != null) {
         transport.close();
         transport = null;
         onReady = null;
         ready = false;
         pendingActivity = null;
         user = null;
      }
   }
}
