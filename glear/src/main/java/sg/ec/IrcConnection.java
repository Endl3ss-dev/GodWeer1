package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelPromise;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.codec.LengthFieldBasedFrameDecoder;
import io.netty.handler.codec.LengthFieldPrepender;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.DefaultThreadFactory;
import io.netty.util.concurrent.ScheduledFuture;
import java.nio.channels.ClosedChannelException;
import java.util.Objects;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

public class IrcConnection implements AutoCloseable {
   private static volatile IrcConnection Щ;
   private final IrcDataRegistry ircDataRegistry = new IrcDataRegistry();
   private final IrcChannelState ircChannelState = new IrcChannelState();
   private final EventLoopGroup field_417__EventLoopGroup_10u05tv = new NioEventLoopGroup(1, new DefaultThreadFactory("dimasik-irc", true));
   private final String лВ;
   private final int рЕ;
   private volatile Channel 必;
   private volatile boolean Пю;
   private volatile boolean Пм;
   private volatile boolean Пь;
   private volatile String лЬ = "";
   private boolean Пи;
   private int рЗ;
   private ScheduledFuture<?> Н;

   public boolean е7() {
      return !this.Пм && !this.Пь && this.Пю && this.必 != null && this.必.isActive();
   }

   private void т衣() {
      if (!this.Пм && !this.Пь && !this.Пи && (this.必 == null || !this.必.isActive())) {
         if (this.Н != null) {
            this.Н.cancel(false);
         }

         this.Н = null;
         this.Пи = true;
         this.Пю = false;
         ((Bootstrap)((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().group(this.field_417__EventLoopGroup_10u05tv)).channel(NioSocketChannel.class))
                  .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, 5000))
               .handler(
                  new ChannelInitializer<NioSocketChannel>() {
                     {
                        Objects.requireNonNull(IrcConnection.this);
                     }

                     protected void initChannel(final NioSocketChannel var1) {
                        if (!IrcConnection.this.Пм && !IrcConnection.this.Пь) {
                           IrcConnection.this.必 = var1;
                           IrcConnection.this.ircChannelState.setChannel(var1);
                           final ChannelPipeline var2 = var1.pipeline();
                           IrcConnection.this.ircChannelState.setPipeline(var2);
                           var2.addLast("pause", new ChannelDuplexHandler() {
                              {
                                 Objects.requireNonNull(IrcConnection.this);
                              }

                              public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) throws Exception {
                                 if (!IrcConnection.this.Пь && !IrcConnection.this.Пм) {
                                    super.write(var1, var2, var3);
                                 } else {
                                    ReferenceCountUtil.release(var2);
                                    var3.tryFailure(new ClosedChannelException());
                                 }
                              }

                              public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
                                 if (!IrcConnection.this.Пь && !IrcConnection.this.Пм) {
                                    super.channelRead(var1, var2);
                                 } else {
                                    ReferenceCountUtil.release(var2);
                                 }
                              }
                           });
                           var2.addLast(new ChannelHandler[]{new LengthFieldBasedFrameDecoder(1048576, 0, 4, 0, 4)});
                           var2.addLast(new ChannelHandler[]{new LengthFieldPrepender(4)});
                           var2.addLast("inbound", new IrcFrameDecoder());
                           var2.addLast(
                              "connection",
                              new ChannelInboundHandlerAdapter() {
                                 private ScheduledFuture<?> field_417__ScheduledFuture_z3g1m7;

                                 {
                                    Objects.requireNonNull(IrcConnection.this);
                                 }

                                 public void channelActive(ChannelHandlerContext var1x) throws Exception {
                                    if (!IrcConnection.this.Пм && !IrcConnection.this.Пь) {
                                       this.field_417__ScheduledFuture_z3g1m7 = var1x.executor().schedule(() -> {
                                          if (!IrcConnection.this.Пю) {
                                             IrcConnection.this.лЬ = "IRC authorization timed out";
                                             var1x.close();
                                          }
                                       }, 15L, TimeUnit.SECONDS);
                                       super.channelActive(var1x);
                                    } else {
                                       var1x.close();
                                    }
                                 }

                                 public void channelInactive(ChannelHandlerContext var1x) throws Exception {
                                    if (this.field_417__ScheduledFuture_z3g1m7 != null) {
                                       this.field_417__ScheduledFuture_z3g1m7.cancel(false);
                                    }

                                    if (IrcConnection.this.必 == var1) {
                                       IrcConnection.this.Пю = false;
                                       IrcConnection.this.Пи = false;
                                       IrcConnection.this.тв();
                                    }

                                    super.channelInactive(var1x);
                                 }

                                 public void channelRead(ChannelHandlerContext var1x, Object var2x) throws Exception {
                                    if (!IrcConnection.this.Пь && !IrcConnection.this.Пм) {
                                       super.channelRead(var1x, var2x);
                                       if (var2x instanceof IrcEncryptionPacket
                                          && var2.get("encrypt") != null
                                          && var2.get("decrypt") != null
                                          && var1.isActive()
                                          && !IrcConnection.this.Пь
                                          && !IrcConnection.this.Пм) {
                                          IrcConnection.this.Пю = true;
                                          IrcConnection.this.лЬ = "";
                                          IrcConnection.this.рЗ = 0;
                                          if (this.field_417__ScheduledFuture_z3g1m7 != null) {
                                             this.field_417__ScheduledFuture_z3g1m7.cancel(false);
                                          }
                                       }
                                    } else {
                                       ReferenceCountUtil.release(var2x);
                                    }
                                 }
                              }
                           );
                           var2.addLast("main", new IrcInboundHandler());
                           var2.addLast("budget", new ChannelInboundHandlerAdapter() {
                              {
                                 Objects.requireNonNull(IrcConnection.this);
                              }

                              public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
                                 if (var2 instanceof CustomIrcPacket var3) {
                                    String sx = var3.getType().getData();
                                    if (IrcTimeoutEvent.matches(sx)) {
                                       var3.getType().setData("{}");
                                    }
                                 }

                                 super.channelRead(var1, var2);
                              }
                           });
                           var2.addLast("custom", new CustomIrcInboundHandler());
                           var2.addLast("outbound", new IrcFrameEncoder());
                           var2.addLast("errors", new ChannelInboundHandlerAdapter() {
                              {
                                 Objects.requireNonNull(IrcConnection.this);
                              }

                              public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) {
                                 IrcConnection.this.лЬ = var2.getClass().getSimpleName() + ": " + var2.getMessage();
                                 var1.close();
                              }
                           });
                        } else {
                           var1.close();
                        }
                     }
                  }
               ))
            .connect(this.лВ, this.рЕ)
            .addListener(var1 -> {
               this.Пи = false;
               if (!var1.isSuccess()) {
                  this.лЬ = String.valueOf(var1.cause());
                  this.тв();
               }
            });
      }
   }

   public IrcConnection(String var1, int var2, String var3, String var4) {
      this(var1, var2, var3, var4, true);
   }

   public IrcConnection(String var1, int var2, String var3, String var4, boolean var5) {
      this.лВ = var1;
      this.рЕ = var2;
      this.ircChannelState.Е(var3);
      this.ircChannelState.Ц(var4);
      IrcConnection var6 = Щ;
      if (var6 != null) {
         var6.close();
      }

      Щ = this;
      if (var5) {
         this.тЕ();
      }
   }

   public Channel method_431__Channel_13hedfl() {
      return this.Пь ? null : this.必;
   }

   public void l6(boolean var1) {
      if (!this.Пм && this.Пь != var1) {
         this.Пь = var1;
         if (!var1) {
            this.тЕ();
         } else {
            this.Пю = false;

            try {
               this.field_417__EventLoopGroup_10u05tv.next().execute(() -> {
                  if (this.Пь) {
                     if (this.Н != null) {
                        this.Н.cancel(false);
                     }

                     this.Н = null;
                     if (this.必 != null) {
                        this.必.close();
                     }
                  }
               });
            } catch (RejectedExecutionException var3) {
               if (!this.Пм) {
                  throw var3;
               }
            }
         }
      }
   }

   public IrcChannelState method_34__C_48J1Sm55bqn1XY3x_ups3mb() {
      return this.ircChannelState;
   }

   private void тв() {
      if (!this.Пм && !this.Пь && (this.Н == null || this.Н.isDone())) {
         long var1 = Math.min(30L, 1L << Math.min(this.рЗ++, 5));
         this.Н = this.field_417__EventLoopGroup_10u05tv.next().schedule(this::т衣, var1, TimeUnit.SECONDS);
      }
   }

   public void тЕ() {
      if (!this.Пм && !this.Пь) {
         try {
            this.field_417__EventLoopGroup_10u05tv.next().execute(this::т衣);
         } catch (RejectedExecutionException var2) {
            if (!this.Пм) {
               throw var2;
            }
         }
      }
   }

   public String Кю() {
      return this.лЬ;
   }

   @Override
   public void close() {
      this.Пм = true;
      this.Пю = false;
      if (this.必 != null) {
         this.必.close();
      }

      this.field_417__EventLoopGroup_10u05tv.shutdownGracefully(0L, 2L, TimeUnit.SECONDS);
   }

   public static IrcConnection method_34__C_6xA1ET4pUwJEn90p_1dy01uj() {
      return Щ;
   }

   public IrcDataRegistry method_34__qlmoHdirG78xlsAM_cmpk9n() {
      return this.ircDataRegistry;
   }

   public boolean еI() {
      return this.Пь;
   }
}
