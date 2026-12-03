package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

public class IrcGcmEncoder extends MessageToByteEncoder<ByteBuf> {
   private final SecretKey key;
   private final SecureRandom random = new SecureRandom();

   protected void encode(ChannelHandlerContext context, ByteBuf input, ByteBuf output) throws Exception {
      byte[] nonce = new byte[12];
      this.random.nextBytes(nonce);
      byte[] plaintext = new byte[input.readableBytes()];
      input.readBytes(plaintext);
      Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
      cipher.init(1, this.key, new GCMParameterSpec(128, nonce));
      output.writeBytes(nonce);
      output.writeBytes(cipher.doFinal(plaintext));
   }

   public IrcGcmEncoder(SecretKey key) {
      this.key = key;
   }
}
