package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.UUID;
import java.util.function.Consumer;

public abstract class DiscordIpcTransport {
   private static final String[] RUNTIME_DIRECTORY_VARIABLES = new String[]{"XDG_RUNTIME_DIR", "TMPDIR", "TMP", "TEMP"};

   public abstract void close();

   protected abstract void writeFrame(ByteBuffer var1);

   public static DiscordIpcTransport connect(Consumer<DiscordIpcPacket> onPacket) {
      String operatingSystem = System.getProperty("os.name").toLowerCase();
      if (operatingSystem.contains("win")) {
         for (int sx = 0; sx < 10; sx++) {
            try {
               return new WindowsDiscordIpcTransport("\\\\.\\pipe\\discord-ipc-" + sx, onPacket);
            } catch (IOException var7) {
            }
         }
      } else {
         String sx = null;

         for (String sxx : RUNTIME_DIRECTORY_VARIABLES) {
            sx = System.getenv(sxx);
            if (sx != null) {
               break;
            }
         }

         if (sx == null) {
            sx = "/tmp";
         }

         sx = sx + "/discord-ipc-";

         for (int sxxx = 0; sxxx < 10; sxxx++) {
            try {
               return new UnixDiscordIpcTransport(sx + sxxx, onPacket);
            } catch (IOException var8) {
            }
         }
      }

      return null;
   }

   public void send(DiscordIpcOpcode opcode, JsonObject data) {
      data.addProperty("nonce", UUID.randomUUID().toString());
      byte[] payload = data.toString().getBytes();
      ByteBuffer frame = ByteBuffer.allocate(payload.length + 8);
      frame.putInt(Integer.reverseBytes(opcode.ordinal()));
      frame.putInt(Integer.reverseBytes(payload.length));
      frame.put(payload);
      frame.rewind();
      this.writeFrame(frame);
   }
}
