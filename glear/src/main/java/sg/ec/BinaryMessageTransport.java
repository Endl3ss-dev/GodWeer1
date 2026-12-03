package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.IOException;
public interface BinaryMessageTransport {
   void send(byte[] var1) throws IOException;

   byte[] receive(int var1) throws IOException;
}
