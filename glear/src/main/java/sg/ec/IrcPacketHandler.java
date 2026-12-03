package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public abstract class IrcPacketHandler<T extends IrcPacket> {
   public abstract void handle(T var1);
}
