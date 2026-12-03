package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public interface IrcResponseCallbacks {
   Map<Class<? extends IrcCallbackPacket>, IrcPacketCallback> CALLBACKS = new ConcurrentHashMap<>();

   default void notifyResponse(String... values) {
      IrcPacketCallback callback = CALLBACKS.get(this.getClass());
      if (callback != null) {
         callback.accept(values);
      }
   }

   static <T extends IrcCallbackPacket> void register(Class<T> packetType, IrcPacketCallback callback) {
      CALLBACKS.put(packetType, callback);
   }
}
