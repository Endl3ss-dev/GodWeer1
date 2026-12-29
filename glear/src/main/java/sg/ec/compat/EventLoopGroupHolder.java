package sg.ec.compat;

import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;

/** Порт 1.21.4: замена отсутствующего в 1.21.4 EventLoopGroupHolder (netty-группа для BotSession). */
public final class EventLoopGroupHolder {
   private EventLoopGroupHolder() {
   }

   public static EventLoopGroup remote(boolean daemonThreads) {
      return new NioEventLoopGroup(1, runnable -> {
         Thread thread = new Thread(runnable, "dimasik-bot");
         thread.setDaemon(daemonThreads);
         return thread;
      });
   }
}
