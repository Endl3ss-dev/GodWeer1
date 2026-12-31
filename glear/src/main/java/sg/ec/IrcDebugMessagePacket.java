package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class IrcDebugMessagePacket extends IrcCallbackPacket implements IrcResponseCallbacks {
   @Override
   public void process() {
      new IrcDebugMessageHandler().handle(this);
   }

   public IrcDebugMessagePacket() {
      super(new IrcPacketType("debug_message", IrcPacketDirection.CLIENT));
   }
}
