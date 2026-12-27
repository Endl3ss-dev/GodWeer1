package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;

public final class BotContextOperations {
   private static final String MISSING_CONTEXT_MESSAGE = new String("Нет контекста бота");
   private static final Map<BotSession, BotContextOperations.ChatState> states = new ConcurrentHashMap<>();
   private static final ThreadLocal<Boolean> internalCreation = new ThreadLocal<>();

   public static boolean isAuthenticated(BotSession bot) {
      BotContextOperations.ChatState state = states.get(bot);
      return state != null && state.authenticated;
   }

   public static void setContainerViewSuppressed(boolean suppressed) {
      BotClientWorld world = BotWorldContexts.getCurrentWorld();
      if (world != null) {
         world.suppressScreen = suppressed;
         if (suppressed) {
            BotContainerPresentation.clearWorld(world);
         }
      }
   }

   static boolean observeAuthentication(BotSession bot, String text) {
      BotContextOperations.ChatState state = states.get(bot);
      if (state != null && ReallyWorldText.isWelcomeMessage(text)) {
         state.authenticated = true;
         return true;
      } else {
         return false;
      }
   }

   public static List<String> drainMessages(BotSession bot) {
      BotContextOperations.ChatState state = states.get(bot);
      if (state == null) {
         return List.of();
      } else {
         ArrayList messages = new ArrayList();
         state.messages.drainTo(messages);
         return messages;
      }
   }

   static boolean isInternalCreation() {
      return Boolean.TRUE.equals(internalCreation.get());
   }

   public static void register(BotSession bot) {
      states.computeIfAbsent(bot, var1 -> {
         BotContextOperations.ChatState var2 = new BotContextOperations.ChatState();
         var2.authenticated = bot.authenticated();
         return var2;
      });
   }

   public static String getContainerTitle() {
      BotClientWorld world = BotWorldContexts.getCurrentWorld();
      return world == null ? "" : world.containerTitle;
   }

   public static void stopNavigation() {
      BotClientWorld world = BotWorldContexts.getCurrentWorld();
      if (world != null) {
         world.input.stop();
         world.actions.stopBreaking();
         world.baritone.cancel();
      }
   }

   public static boolean isNavigating() {
      BotClientWorld world = BotWorldContexts.getCurrentWorld();
      return world != null && world.input.active();
   }

   public static void comeWithin(BlockPos position, double radius) {
      BotClientWorld world = BotWorldContexts.getCurrentWorld();
      if (world == null) {
         throw new IllegalStateException(MISSING_CONTEXT_MESSAGE);
      } else {
         world.input.comeWithin(Vec3.atBottomCenterOf(position), radius);
      }
   }

   public static boolean isRegistered(BotSession bot) {
      return states.containsKey(bot);
   }

   public static void unregister(BotSession bot) {
      states.remove(bot);
   }

   public static void createManagedBot(BotSessionManager manager, String nickname, String address) {
      Boolean previousScope = internalCreation.get();
      internalCreation.set(true);

      try {
         manager.е(nickname, address);
      } finally {
         if (previousScope == null) {
            internalCreation.remove();
         } else {
            internalCreation.set(previousScope);
         }
      }
   }

   static void recordMessage(BotSession bot, String text) {
      BotContextOperations.ChatState state = states.get(bot);
      if (state != null) {
         if (ReallyWorldText.isWelcomeMessage(text)) {
            state.authenticated = true;
         }

         state.messages.offer(text);
      }
   }

   private BotContextOperations() {
   }

   public static LocalPlayer getPlayer(BotSession bot) {
      return BotWorldQueries.isReady(bot) ? bot.world().player : null;
   }

   public static boolean runInWorld(BotSession bot, Runnable action) {
      if (BotWorldQueries.isReady(bot) && !BotWorldContexts.isVisibleOrLoading(bot.world())) {
         BotWorldContexts.run(bot.world(), action);
         return true;
      } else {
         return false;
      }
   }

   private static final class ChatState {
      final ArrayBlockingQueue<String> messages = new ArrayBlockingQueue<>(1024);
      volatile boolean authenticated;
   }
}
