package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public enum IrcPacketDirection {
   CLIENT("cli"),
   SERVER("srv"),
   BOTH("both");

   private final String wireName;

   public String getWireName() {
      return this.wireName;
   }

   private IrcPacketDirection(String wireName) {
      this.wireName = wireName;
   }
}
