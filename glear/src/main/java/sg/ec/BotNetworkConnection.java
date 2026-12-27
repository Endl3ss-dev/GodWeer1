package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import java.net.InetSocketAddress;
import net.minecraft.network.Connection;
import net.minecraft.network.DisconnectionDetails;
import net.minecraft.network.protocol.PacketFlow;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class BotNetworkConnection extends Connection {
   private volatile Channel с;
   private final BotProxySettings botProxySettings;
   private final InetSocketAddress Н;
   private volatile BotSession field_429__rpp1dTKyPPBFM5Qe_cvw0er;
   private static final String аяВ = new String("OPEN_SCREEN_TITLE");
   private static final String аяЬ = new String("REPAIR null menu title ");
   private static final String аяУ = new String("PING_PADDING");
   private static final String аяб = new String("PLAYER_COMBAT_END_PADDING");
   private static final String аяС = new String("REPAIR surplus bytes after decoded packet ");
   private static final String аяд = new String("DROP malformed optional PLAY packet ");
   private static final String аяИ = new String("OPEN_SCREEN_TITLE");
   private static final String ая9 = new String("PING_PADDING");
   private static final String аяк = new String("PLAYER_COMBAT_END_PADDING");
   private static final String ая3 = new String("dimasik.bot.debug");
   private static final String ая衣 = new String("true");
   private static final String аяХ = new String("[BOT-DEBUG] {}{}; {}");
   private static final String ая1 = new String("[BOT-DEBUG] {}{}");
   private static final String аян = new String("dimasik.bot.debug");
   private static final String ая_ = new String("true");
   private static final String ая0 = new String("[BOT-DEBUG] {}");
   private static final String аяу = new String("CHANNEL exception");
   private static final String аяI = new String("CHANNEL inactive");

   public void channelInactive(ChannelHandlerContext var1) {
      if (this.field_429__rpp1dTKyPPBFM5Qe_cvw0er != null) {
         this.field_429__rpp1dTKyPPBFM5Qe_cvw0er.debug(аяI);
      }

      super.channelInactive(var1);
   }

   public BotNetworkConnection() {
      this(null, null);
   }

   void debugSession(BotSession var1) {
      this.field_429__rpp1dTKyPPBFM5Qe_cvw0er = var1;
   }

   void reportMenuHeader(int var1, int var2, int var3, int var4, int var5) {
      String var6 = "OPEN_SCREEN header container=" + var1 + " type=" + var2 + " titleTag=" + var3 + " titleBytes=" + var4 + " decodedBytes=" + var5;
      if (this.field_429__rpp1dTKyPPBFM5Qe_cvw0er != null) {
         this.field_429__rpp1dTKyPPBFM5Qe_cvw0er.debug(var6);
      } else if (Boolean.parseBoolean(System.getProperty(аян, ая_))) {
         LoggerFactory.getLogger(BotNetworkConnection.class).info(ая0, var6);
      }
   }

   public void channelActive(ChannelHandlerContext var1) throws Exception {
      this.с = var1.channel();
      if (this.field_429__rpp1dTKyPPBFM5Qe_cvw0er != null) {
         this.field_429__rpp1dTKyPPBFM5Qe_cvw0er.debug("CHANNEL active remote=" + this.с.remoteAddress() + " pipeline=" + this.с.pipeline().names());
      }

      super.channelActive(var1);
   }

   void reportRecovery(String var1, Exception var2) {
      String var3 = var1.equals(аяВ) ? аяЬ : (!var1.equals(аяУ) && !var1.equals(аяб) ? аяд : аяС);
      boolean var4 = var1.equals(аяИ) || var1.equals(ая9) || var1.equals(аяк);
      if (this.field_429__rpp1dTKyPPBFM5Qe_cvw0er != null) {
         if (var4) {
            this.field_429__rpp1dTKyPPBFM5Qe_cvw0er.debug(var3 + var1 + "; " + var2.getMessage());
         } else {
            this.field_429__rpp1dTKyPPBFM5Qe_cvw0er.debugError(var3 + var1, var2);
         }
      } else if (Boolean.parseBoolean(System.getProperty(ая3, ая衣))) {
         Logger var5 = LoggerFactory.getLogger(BotNetworkConnection.class);
         if (var4) {
            var5.info(аяХ, new Object[]{var3, var1, var2.getMessage()});
         } else {
            var5.warn(ая1, new Object[]{var3, var1, var2});
         }
      }
   }

   public BotNetworkConnection(BotProxySettings botProxySettings, InetSocketAddress var2) {
      super(PacketFlow.CLIENTBOUND);
      this.botProxySettings = botProxySettings;
      this.Н = var2;
   }

   public boolean execute(Runnable var1) {
      Channel var2 = this.с;
      if (var2 == null) {
         return false;
      } else {
         var2.eventLoop().execute(var1);
         return true;
      }
   }

   public void disconnect(DisconnectionDetails var1) {
      Channel var2 = this.с;
      if (var2 != null && !var2.eventLoop().inEventLoop()) {
         var2.eventLoop().execute(() -> super.disconnect(var1));
      } else {
         super.disconnect(var1);
      }
   }

   public void configurePacketHandler(ChannelPipeline var1) {
      super.configurePacketHandler(var1);
      if (this.botProxySettings != null) {
         this.botProxySettings.apply(var1, this.Н);
      }
   }

   public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) {
      if (this.field_429__rpp1dTKyPPBFM5Qe_cvw0er != null) {
         this.field_429__rpp1dTKyPPBFM5Qe_cvw0er.debugError(аяу, var2);
      }

      super.exceptionCaught(var1, var2);
   }
}
