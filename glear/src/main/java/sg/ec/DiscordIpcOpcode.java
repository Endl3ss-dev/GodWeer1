package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public enum DiscordIpcOpcode {
   Handshake,
   Frame,
   Close,
   Ping,
   Pong;

   private static final DiscordIpcOpcode[] OPCODES = values();

   public static DiscordIpcOpcode fromOrdinal(int ordinal) {
      return OPCODES[ordinal];
   }
}
