package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonParser;
import java.io.IOException;
import java.net.UnixDomainSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.nio.charset.Charset;
import java.util.function.Consumer;

public class UnixDiscordIpcTransport extends DiscordIpcTransport {
   private final Selector selector = Selector.open();
   private final SocketChannel channel;
   private final Consumer<DiscordIpcPacket> onPacket;

   @Override
   protected void writeFrame(ByteBuffer frame) {
      try {
         this.channel.write(frame);
      } catch (IOException var3) {
         var3.printStackTrace();
      }
   }

   public UnixDiscordIpcTransport(String path, Consumer<DiscordIpcPacket> onPacket) throws IOException {
      this.channel = SocketChannel.open(UnixDomainSocketAddress.of(path));
      this.onPacket = onPacket;
      this.channel.configureBlocking(false);
      this.channel.register(this.selector, 1);
      Thread reader = new Thread(this::readLoop);
      reader.setName("Discord IPC - Read thread");
      reader.start();
   }

   private void readLoop() {
      UnixDiscordIpcTransport.ReadStage stage = UnixDiscordIpcTransport.ReadStage.Opcode;
      ByteBuffer header = ByteBuffer.allocate(4);
      ByteBuffer payload = null;
      DiscordIpcOpcode opcode = null;

      try {
         while (true) {
            this.selector.select();
            switch (stage) {
               case Opcode:
                  this.channel.read(header);
                  if (!header.hasRemaining()) {
                     opcode = DiscordIpcOpcode.fromOrdinal(Integer.reverseBytes(header.getInt(0)));
                     stage = UnixDiscordIpcTransport.ReadStage.Length;
                     header.rewind();
                  }
                  break;
               case Length:
                  this.channel.read(header);
                  if (!header.hasRemaining()) {
                     payload = ByteBuffer.allocate(Integer.reverseBytes(header.getInt(0)));
                     stage = UnixDiscordIpcTransport.ReadStage.Data;
                     header.rewind();
                  }
                  break;
               case Data:
                  this.channel.read(payload);
                  if (!payload.hasRemaining()) {
                     String json = Charset.defaultCharset().decode(payload.rewind()).toString();
                     this.onPacket.accept(new DiscordIpcPacket(opcode, JsonParser.parseString(json).getAsJsonObject()));
                     payload = null;
                     stage = UnixDiscordIpcTransport.ReadStage.Opcode;
                  }
            }
         }
      } catch (Exception var6) {
      }
   }

   @Override
   public void close() {
      try {
         this.selector.close();
         this.channel.close();
      } catch (IOException var2) {
         var2.printStackTrace();
      }
   }

   private static enum ReadStage {
      Opcode,
      Length,
      Data;
   }
}
