package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.handler.codec.MessageToMessageDecoder;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

public class IrcGcmDecoder extends MessageToMessageDecoder<ByteBuf> {
   private final SecretKey key;

   protected void decode(ChannelHandlerContext context, ByteBuf input, List<Object> output) throws Exception {
      if (input.readableBytes() < 28) {
         throw new CorruptedFrameException("Truncated encrypted IRC frame");
      } else {
         byte[] nonce = new byte[12];
         input.readBytes(nonce);
         byte[] ciphertext = new byte[input.readableBytes()];
         input.readBytes(ciphertext);
         Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
         cipher.init(2, this.key, new GCMParameterSpec(128, nonce));
         output.add(Unpooled.wrappedBuffer(cipher.doFinal(ciphertext)));
      }
   }

   public void exceptionCaught(ChannelHandlerContext context, Throwable failure) {
      context.fireExceptionCaught(failure);
      context.close();
   }

   public IrcGcmDecoder(SecretKey key) {
      this.key = key;
   }
}
