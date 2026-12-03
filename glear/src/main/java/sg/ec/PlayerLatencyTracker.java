package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.multiplayer.PlayerInfo;

public class PlayerLatencyTracker extends ClientService {
   public static int latencyMillis;
   private final EventListener<Frame60HzEvent> frame60HzEventListener = this::onFrame;

   private void onFrame(Frame60HzEvent event) {
      if (MC.player != null && MC.getConnection() != null) {
         PlayerInfo playerInfo = MC.getConnection().getPlayerInfo(MC.player.getUUID());
         if (playerInfo != null) {
            latencyMillis = Math.clamp((long)playerInfo.getLatency(), 0, 1000);
         }
      }
   }
}
