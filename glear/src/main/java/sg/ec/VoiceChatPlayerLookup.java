package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

public final class VoiceChatPlayerLookup {
   private static Method getStateManager;
   private static Method getPlayerStates;
   private static Method getUuid;
   private static Method getName;
   private static boolean initialized;
   private static final String CLIENT_MANAGER_CLASS = new String("de.maxhenkel.voicechat.voice.client.ClientManager");
   private static final String PLAYER_STATE_CLASS = new String("de.maxhenkel.voicechat.voice.common.PlayerState");
   private static final String STATE_MANAGER_METHOD = new String("getPlayerStateManager");
   private static final String PLAYER_STATES_METHOD = new String("getPlayerStates");
   private static final String UUID_METHOD = new String("getUuid");
   private static final String NAME_METHOD = new String("getName");

   private static boolean initialize() {
      if (initialized) {
         return getStateManager != null;
      } else {
         initialized = true;

         try {
            Class managerClass = Class.forName(CLIENT_MANAGER_CLASS);
            Class stateClass = Class.forName(PLAYER_STATE_CLASS);
            getStateManager = managerClass.getMethod(STATE_MANAGER_METHOD);
            getPlayerStates = getStateManager.getReturnType().getMethod(PLAYER_STATES_METHOD, boolean.class);
            getUuid = stateClass.getMethod(UUID_METHOD);
            getName = stateClass.getMethod(NAME_METHOD);
            return true;
         } catch (LinkageError | ReflectiveOperationException var2) {
            getStateManager = null;
            return false;
         }
      }
   }

   public static List<VoiceChatPlayerLookup.PlayerInfo> players() {
      if (!initialize()) {
         return List.of();
      } else {
         try {
            Object manager = getStateManager.invoke(null);
            if (manager == null) {
               return List.of();
            } else if (getPlayerStates.invoke(manager, false) instanceof Collection states) {
               ArrayList players = new ArrayList(states.size());

               for (Object state : states) {
                  UUID uuid = (UUID)getUuid.invoke(state);
                  String name = (String)getName.invoke(state);
                  if (uuid != null && name != null && !name.isBlank()) {
                     players.add(new VoiceChatPlayerLookup.PlayerInfo(uuid, name));
                  }
               }

               return players;
            } else {
               return List.of();
            }
         } catch (LinkageError | ReflectiveOperationException var7) {
            return List.of();
         }
      }
   }

   private VoiceChatPlayerLookup() {
   }

   public static record PlayerInfo(UUID uuid, String name) {
   }
}
