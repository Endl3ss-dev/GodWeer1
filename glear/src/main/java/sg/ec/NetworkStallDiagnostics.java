package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import io.netty.channel.ChannelHandlerContext;
import java.util.Arrays;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.Packet;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class NetworkStallDiagnostics {
   private static final String STALL_LOG_FORMAT = new String(
      "[NETWORK-STALL] inboundIdleMs={} outboundIdleMs={} listenerBusyMs={} lastInbound={} cancelled={} lastCancelled={} channelActive={} autoRead={} readerState={} lastOutbound={} outboundCancelled={} lastOutboundCancelled={}"
   );
   private static final String UNKNOWN_THREAD_STATE = new String("unknown");
   private static volatile NetworkStallDiagnostics.ConnectionState activeState;
   private static final long UNKNOWN_OUTBOUND_IDLE_MILLIS = -1L;
   private static final long INBOUND_STALL_MILLIS = 8000L;
   private static final long RECENT_OUTBOUND_MILLIS = 3000L;
   private static final long LOG_INTERVAL_SECONDS = 10L;
   private static final String STACK_LOG_FORMAT = new String("[NETWORK-STALL] readerStack={}");
   private static final String STACK_SEPARATOR = new String(" <- ");
   private static final String DIAGNOSTICS_ERROR_MESSAGE = new String("Network diagnostics unavailable");
   private static final long MAX_STACK_FRAMES = 14L;
   private static final String WATCHDOG_THREAD_NAME = new String("Dimasik-NetworkDiagnostics");
   private static final String LOGGER_NAME = new String("Dimasik/NetworkDiagnostics");
   private static final Logger LOGGER = LoggerFactory.getLogger(LOGGER_NAME);
   private static final AtomicBoolean WATCHDOG_STARTED = new AtomicBoolean();

   public static void setListenerBusy(Connection connection, boolean busy) {
      NetworkStallDiagnostics.ConnectionState state = activeState;
      if (state != null && state.connection == connection) {
         state.listenerBusySinceNanos = busy ? System.nanoTime() : 0L;
      }
   }

   public static void recordOutboundCancelled(Connection connection, Packet<?> packet) {
      NetworkStallDiagnostics.ConnectionState state = activeState;
      if (state != null && state.connection == connection) {
         state.cancelledOutboundCount++;
         state.lastCancelledOutboundPacket = packet.getClass().getSimpleName();
      }
   }

   private NetworkStallDiagnostics() {
   }

   public static void recordInboundCancelled(Connection connection, Packet<?> packet) {
      NetworkStallDiagnostics.ConnectionState state = activeState;
      if (state != null && state.connection == connection) {
         state.cancelledInboundCount++;
         state.lastCancelledInboundPacket = packet.getClass().getSimpleName();
      }
   }

   public static void recordInbound(Connection connection, ChannelHandlerContext context, Packet<?> packet) {
      NetworkStallDiagnostics.ConnectionState state = activeState;
      if (state == null || state.connection != connection) {
         state = new NetworkStallDiagnostics.ConnectionState(connection);
         activeState = state;
      }

      state.context = context;
      state.readerThread = Thread.currentThread();
      state.lastInboundNanos = System.nanoTime();
      state.lastInboundPacket = packet.getClass().getSimpleName();
      if (WATCHDOG_STARTED.compareAndSet(false, true)) {
         Executors.newSingleThreadScheduledExecutor(task -> {
            Thread thread = new Thread(task, WATCHDOG_THREAD_NAME);
            thread.setDaemon(true);
            return thread;
         }).scheduleWithFixedDelay(NetworkStallDiagnostics::checkForStall, 1L, 1L, TimeUnit.SECONDS);
      }
   }

   private static void checkForStall() {
      try {
         NetworkStallDiagnostics.ConnectionState state = activeState;
         if (state == null) {
            return;
         }

         if (!state.connection.isConnected()) {
            if (activeState == state) {
               activeState = null;
            }

            return;
         }

         long nowNanos = System.nanoTime();
         long inboundIdleMillis = TimeUnit.NANOSECONDS.toMillis(nowNanos - state.lastInboundNanos);
         long outboundIdleMillis = state.lastOutboundNanos == 0L ? -1L : TimeUnit.NANOSECONDS.toMillis(nowNanos - state.lastOutboundNanos);
         if (inboundIdleMillis < 8000L
            || outboundIdleMillis < 0L
            || outboundIdleMillis > 3000L
            || nowNanos - state.lastLogNanos < TimeUnit.SECONDS.toNanos(10L)) {
            return;
         }

         state.lastLogNanos = nowNanos;
         ChannelHandlerContext context = state.context;
         Thread readerThread = state.readerThread;
         long listenerBusyMillis = state.listenerBusySinceNanos == 0L ? 0L : TimeUnit.NANOSECONDS.toMillis(nowNanos - state.listenerBusySinceNanos);
         LOGGER.warn(
            STALL_LOG_FORMAT,
            new Object[]{
               inboundIdleMillis,
               outboundIdleMillis,
               listenerBusyMillis,
               state.lastInboundPacket,
               state.cancelledInboundCount,
               state.lastCancelledInboundPacket,
               context != null && context.channel().isActive(),
               context != null && context.channel().config().isAutoRead(),
               readerThread == null ? UNKNOWN_THREAD_STATE : readerThread.getState(),
               state.lastOutboundPacket,
               state.cancelledOutboundCount,
               state.lastCancelledOutboundPacket
            }
         );
         if (readerThread != null) {
            LOGGER.warn(
               STACK_LOG_FORMAT,
               Arrays.stream(readerThread.getStackTrace()).limit(14L).map(StackTraceElement::toString).collect(Collectors.joining(STACK_SEPARATOR))
            );
         }
      } catch (RuntimeException var11) {
         LOGGER.debug(DIAGNOSTICS_ERROR_MESSAGE, var11);
      }
   }

   public static void recordOutbound(Connection connection, Packet<?> packet) {
      NetworkStallDiagnostics.ConnectionState state = activeState;
      if (state != null && state.connection == connection) {
         state.lastOutboundNanos = System.nanoTime();
         state.lastOutboundPacket = packet.getClass().getSimpleName();
      }
   }

   private static final class ConnectionState {
      private final Connection connection;
      private volatile ChannelHandlerContext context;
      private volatile Thread readerThread;
      private volatile long lastInboundNanos = System.nanoTime();
      private volatile long lastOutboundNanos;
      private volatile long listenerBusySinceNanos;
      private volatile String lastInboundPacket;
      private volatile String lastCancelledInboundPacket;
      private volatile long cancelledInboundCount;
      private volatile String lastOutboundPacket;
      private volatile String lastCancelledOutboundPacket;
      private volatile long cancelledOutboundCount;
      private long lastLogNanos;
      private static final String DEFAULT_INBOUND_PACKET = new String("none");
      private static final String DEFAULT_CANCELLED_INBOUND_PACKET = new String("none");
      private static final String DEFAULT_OUTBOUND_PACKET = new String("none");
      private static final String DEFAULT_CANCELLED_OUTBOUND_PACKET = new String("none");

      private ConnectionState(Connection connection) {
         this.lastInboundPacket = DEFAULT_INBOUND_PACKET;
         this.lastCancelledInboundPacket = DEFAULT_CANCELLED_INBOUND_PACKET;
         this.lastOutboundPacket = DEFAULT_OUTBOUND_PACKET;
         this.lastCancelledOutboundPacket = DEFAULT_CANCELLED_OUTBOUND_PACKET;
         this.connection = connection;
      }
   }
}
