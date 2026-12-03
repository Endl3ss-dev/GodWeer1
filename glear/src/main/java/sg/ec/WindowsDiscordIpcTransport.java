package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.function.Consumer;

public class WindowsDiscordIpcTransport extends DiscordIpcTransport {
   private final RandomAccessFile pipe;
   private final Consumer<DiscordIpcPacket> onPacket;

   private void readFully(ByteBuffer buffer) throws IOException {
      buffer.rewind();

      while (this.pipe.length() < (long)buffer.remaining()) {
         Thread.onSpinWait();

         try {
            Thread.sleep(100L);
         } catch (InterruptedException var3) {
            var3.printStackTrace();
         }
      }

      while (buffer.hasRemaining()) {
         this.pipe.getChannel().read(buffer);
      }
   }

   WindowsDiscordIpcTransport(String path, Consumer<DiscordIpcPacket> onPacket) throws IOException {
      this.pipe = new RandomAccessFile(path, "rw");
      this.onPacket = onPacket;
      Thread reader = new Thread(this::readLoop);
      reader.setName("Discord IPC - Read thread");
      reader.start();
   }

   @Override
   public void close() {
      try {
         this.pipe.close();
      } catch (IOException var2) {
         var2.printStackTrace();
      }
   }

   @Override
   protected void writeFrame(ByteBuffer frame) {
      try {
         this.pipe.write(frame.array());
      } catch (IOException var3) {
         var3.printStackTrace();
      }
   }

   private void readLoop() {
      ByteBuffer header = ByteBuffer.allocate(4);

      try {
         while (true) {
            this.readFully(header);
            DiscordIpcOpcode opcode = DiscordIpcOpcode.fromOrdinal(Integer.reverseBytes(header.getInt(0)));
            this.readFully(header);
            int length = Integer.reverseBytes(header.getInt(0));
            ByteBuffer payload = ByteBuffer.allocate(length);
            this.readFully(payload);
            String json = Charset.defaultCharset().decode(payload.rewind()).toString();
            this.onPacket.accept(new DiscordIpcPacket(opcode, JsonParser.parseString(json).getAsJsonObject()));
         }
      } catch (Exception var6) {
      }
   }
}
