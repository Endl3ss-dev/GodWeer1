package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class IrcMessagePacket extends IrcCallbackPacket implements IrcResponseCallbacks {
   public IrcMessagePacket(String data) {
      super(new IrcPacketType("message", IrcPacketDirection.BOTH, data));
   }

   @Override
   public void process() {
      new IrcMessageHandler().handle(this);
   }
}
