package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;

public class IrcPacketTemplates extends ArrayList<IrcPacket> {
   public IrcPacketTemplates() {
      this.add(new IrcAuthPacket(""));
      this.add(new IrcPingPacket());
      this.add(new IrcMessagePacket(""));
      this.add(new IrcEncryptionPacket());
      this.add(new IrcDebugMessagePacket());
      this.add(new IrcPartyUpdatePacket());
      this.add(new IrcClientUpdatePacket());
   }
}
