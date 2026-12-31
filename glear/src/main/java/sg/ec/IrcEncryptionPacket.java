package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class IrcEncryptionPacket extends IrcPacket {
   @Override
   public void process() {
      new IrcEncryptionHandler().handle(this);
   }

   public IrcEncryptionPacket() {
      super(new IrcPacketType("encryption", IrcPacketDirection.CLIENT, ""));
   }
}
