package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOutboundHandlerAdapter;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelPromise;
import io.netty.handler.proxy.HttpProxyHandler;
import io.netty.handler.proxy.ProxyHandler;
import io.netty.handler.proxy.Socks5ProxyHandler;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

public record BotProxySettings(BotProxySettings.Type type, String host, int port, String username, String password) {
   public BotProxySettings(BotProxySettings.Type type, String host, int port, String username, String password) {
      if (type == null) {
         throw new IllegalArgumentException("Выбери тип прокси");
      } else {
         host = host == null ? "" : host.trim();
         username = username == null ? "" : username;
         password = password == null ? "" : password;
         if (host.isBlank() || host.contains("://") || host.chars().anyMatch(Character::isWhitespace)) {
            throw new IllegalArgumentException("Укажи хост прокси без схемы и порта");
         } else if (port < 1 || port > 65535) {
            throw new IllegalArgumentException("Порт прокси: 1–65535");
         } else if (username.isEmpty() && !password.isEmpty()) {
            throw new IllegalArgumentException("Укажи логин прокси для пароля");
         } else if (type == BotProxySettings.Type.SOCKS5
            && (username.getBytes(StandardCharsets.UTF_8).length > 255 || password.getBytes(StandardCharsets.UTF_8).length > 255)) {
            throw new IllegalArgumentException("Логин и пароль SOCKS5: не больше 255 байт каждый");
         } else {
            this.type = type;
            this.host = host;
            this.port = port;
            this.username = username;
            this.password = password;
         }
      }
   }

   public void apply(ChannelPipeline pipeline, final InetSocketAddress var2) {
      InetSocketAddress address = new InetSocketAddress(this.host, this.port);

      ProxyHandler handler = (ProxyHandler)(switch (this.type) {
         case SOCKS5 -> this.username.isEmpty() ? new Socks5ProxyHandler(address) : new Socks5ProxyHandler(address, this.username, this.password);
         case HTTP -> this.username.isEmpty() ? new HttpProxyHandler(address) : new HttpProxyHandler(address, this.username, this.password);
      });
      handler.setConnectTimeoutMillis(15000L);
      pipeline.addFirst("bot_proxy", handler);
      pipeline.addAfter("bot_proxy", "bot_proxy_destination", new ChannelOutboundHandlerAdapter() {
         {
            Objects.requireNonNull(BotProxySettings.this);
         }

         public void connect(ChannelHandlerContext var1, SocketAddress var2x, SocketAddress var3, ChannelPromise var4x) throws Exception {
            var1.connect(var2, var3, var4x);
         }
      });
   }

   @Override
   public String toString() {
      return this.type + " " + this.host + ":" + this.port;
   }

   public static enum Type {
      SOCKS5,
      HTTP;
   }
}
