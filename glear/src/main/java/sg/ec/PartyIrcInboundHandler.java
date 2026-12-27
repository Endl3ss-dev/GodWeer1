package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;

public final class PartyIrcInboundHandler extends ChannelInboundHandlerAdapter {
   private final Consumer<String> с;
   private final Consumer<String> х;
   private final Runnable Н;
   private static final String сС西 = new String(":");
   private static final String сСК = new String("party.");
   private static final String сС弟 = new String("NOTICE_RX");
   private static final String сСО = new String("PARTY_UPDATE_RX");
   private static final String сСВ = new String("IRC_CHANNEL_INACTIVE");

   public void channelInactive(ChannelHandlerContext var1) throws Exception {
      PartyTrace.log(сСВ, "channel=" + var1.channel().id() + " serverState=unknown");
      this.Н.run();
      super.channelInactive(var1);
   }

   public PartyIrcInboundHandler(Consumer<String> var1, Consumer<String> var2, Runnable var3) {
      this.с = var1;
      this.х = var2;
      this.Н = var3;
   }

   public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
      if (var2 instanceof IrcDebugMessagePacket var3) {
         String var5 = var3.getType().getData();
         if (var5 != null) {
            String[] var6 = var5.split(сС西, 3);
            if (var6.length >= 2) {
               String var7 = var6[1].trim();
               if (var7.startsWith(сСК)) {
                  PartyTrace.log(сС弟, "raw=" + var5);
               }

               this.с.accept(var7);
            }
         }
      } else if (var2 instanceof IrcPartyUpdatePacket var4) {
         PartyTrace.log(сСО, "names=" + var4.getType().getData());
         this.х.accept(var4.getType().getData());
      }

      super.channelRead(var1, var2);
   }

   public static final class FrameTracer extends IrcFrameDecoder {
      private static final String Зы3 = new String("custom_");
      private static final String Зы衣 = new String("party_update");
      private static final String ЗыХ = new String("debug_message");
      private static final long Зы1 = 2000L;
      private static final String Зын = new String("WIRE_RX");
      private static final String Зы_ = new String("custom_dimasik_party_presence_v2");
      private static final String Зы0 = new String("party_only");
      private static final String Зыу = new String("wire-error");
      private static final long ЗыI = 5000L;
      private static final String Зыы = new String("WIRE_PROBE_ERROR");

      private static String field(ByteBuf var0, int var1, int var2) {
         if (var1 + 4 > var0.writerIndex()) {
            return null;
         } else {
            int var3 = var0.getInt(var1);
            return var3 >= 0 && var3 <= var2 && var1 + 4 + var3 <= var0.writerIndex() ? var0.toString(var1 + 4, var3, StandardCharsets.UTF_8) : null;
         }
      }

      @Override
      public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
         if (PartyTrace.isEnabled() && var2 instanceof ByteBuf var3) {
            traceFrame(var3);
         }

         super.channelRead(var1, var2);
      }

      private static void traceFrame(ByteBuf var0) {
         try {
            int var1 = var0.readerIndex();
            String var2 = field(var0, var1, 160);
            if (var2 == null || !var2.startsWith(Зы3) && !var2.equals(Зы衣) && !var2.equals(ЗыХ)) {
               return;
            }

            var1 += 4 + var0.getInt(var1);
            String var3 = field(var0, var1, 80);
            if (var3 == null) {
               return;
            }

            var1 += 4 + var0.getInt(var1);
            if (var1 + 4 > var0.writerIndex()) {
               return;
            }

            if (PartyTrace.shouldLog("wire:" + var2 + ":" + var3, 2000L)) {
               PartyTrace.log(
                  Зын,
                  "packet=" + var2 + " route=" + var3 + " payloadBytes=" + var0.getInt(var1) + " expectedPresence=" + (var2.equals(Зы_) && var3.equals(Зы0))
               );
            }
         } catch (RuntimeException var41) {
            if (PartyTrace.shouldLog(Зыу, 5000L)) {
               PartyTrace.log(Зыы, var41.getClass().getSimpleName());
            }
         }
      }
   }

   public static final class PartyChatHandler extends CustomIrcPacket {
      private final Consumer<PartyChatMessage> т;
      private static final String Ныр = new String("dimasik_party_chat_v1");

      @Override
      public void process() {
         PartyChatMessage var1 = PartyChatMessage.decode(this.getType().getData());
         if (var1 != null && this.т != null) {
            this.т.accept(var1);
         }
      }

      public PartyChatHandler(String var1, Consumer<PartyChatMessage> var2) {
         super(new CustomIrcPacketType(Ныр, CustomIrcAudience.PARTY_ONLY, var1));
         this.т = var2;
      }
   }

   public static final class PresenceHandler extends CustomIrcPacket {
      private final Consumer<PartyPresenceMessage> Й;
      private static final String Нв4 = new String("dimasik_party_presence_v2");
      private static final String Нвя = new String("presence-dispatch");
      private static final long Нв5 = 2000L;
      private static final String Нвэ = new String("PRESENCE_DISPATCH");
      private static final String Нв2 = new String("decoded");
      private static final String Нв6 = new String("PRESENCE_DECODED");

      public PresenceHandler(String var1, Consumer<PartyPresenceMessage> var2) {
         super(new CustomIrcPacketType(Нв4, CustomIrcAudience.PARTY_ONLY, var1));
         this.Й = var2;
      }

      @Override
      public void process() {
         if (PartyTrace.shouldLog(Нвя, 2000L)) {
            PartyTrace.log(
               Нвэ, "packet=" + this.getType().getName() + " route=" + this.getType().getAudience().getWireName() + " receiverInstalled=" + (this.Й != null)
            );
         }

         PartyPresenceMessage var1 = PartyPresenceMessage.decode(this.getType().getData());
         if (var1 != null && this.Й != null) {
            if (PartyTrace.shouldLogMember(Нв2, var1)) {
               PartyTrace.log(Нв6, PartyTrace.describePresence(var1));
            }

            this.Й.accept(var1);
         }
      }
   }
}
