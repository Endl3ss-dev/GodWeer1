package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public abstract class IrcCallbackPacket extends IrcPacket {
   private IrcPacketCallback callback;

   @Override
   public void process() {
   }

   public IrcCallbackPacket(IrcPacketType type) {
      super(type);
   }

   public IrcPacketCallback getCallback() {
      return this.callback;
   }

   public IrcCallbackPacket withCallback(IrcPacketCallback callback) {
      IrcConnection.method_34__C_6xA1ET4pUwJEn90p_1dy01uj().method_34__qlmoHdirG78xlsAM_cmpk9n().getPendingRequests().add(this);
      this.callback = callback;
      return this;
   }
}
