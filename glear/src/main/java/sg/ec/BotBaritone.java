package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;



import baritone.Baritone;
import baritone.api.IBaritone;
import baritone.api.behavior.IPathingBehavior;
import baritone.api.cache.IWorldProvider;
import baritone.api.event.events.PlayerUpdateEvent;
import baritone.api.event.events.TickEvent;
import baritone.api.event.events.WorldEvent;
import baritone.api.event.events.type.EventState;
import baritone.api.event.listener.IEventBus;
import baritone.api.utils.BetterBlockPos;
import baritone.api.utils.IPlayerContext;
import baritone.api.utils.IPlayerController;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerData.Type;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.client.player.LocalPlayer;
import org.slf4j.LoggerFactory;

public final class BotBaritone {
   private static final String PAUSED_MESSAGE = new String("Baritone приостановлен во время Unhook");
   private static final String FALLBACK_COMMAND_PREFIX = new String("#");
   private static final String EMPTY_COMMAND_MESSAGE = new String("Укажи команду Baritone, например goto 100 64 100");
   private static final String STOP_COMMAND = new String("stop");
   private static final String CANCEL_COMMAND = new String("cancel");
   private final BotClientWorld world;
   private IBaritone baritone;
   private IPlayerContext playerContext;
   private IEventBus eventBus;
   private IPlayerController controller;
   private IWorldProvider worldProvider;
   private ClientLevel lastLevel;
   private boolean running;
   private int tickCount;
   private static final String MISSING_HOOKS_MESSAGE = new String("Не подключены хуки Baritone для ботов; перезапусти клиент");
   private static final String CANCEL_FAILURE_LOG = new String("Cannot cancel Baritone for {}");
   private static final String RELEASE_WORLD_FAILURE_LOG = new String("Cannot release bot Baritone world");
   private static final String NOT_STARTED_STATUS = new String("Baritone не запущен");
   private static final String RUNNING_STATUS = new String("Baritone");
   private static final String STOPPED_STATUS = new String("Baritone остановлен");
   private static final Map<Object, BotBaritone> byPlayerContext = new ConcurrentHashMap<>();
   private static final Map<Object, BotBaritone> byEventBus = new ConcurrentHashMap<>();
   private static final Map<Object, BotBaritone> byWorldProvider = new ConcurrentHashMap<>();
   private static final Set<Object> releasedContexts = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap<>()));
   private static final ThreadLocal<Object> currentEventBus = new ThreadLocal<>();

   public static List<?> includeIndependentInstances(List<?> instances) {
      if (byPlayerContext.isEmpty()) {
         return instances;
      } else {
         ArrayList combined = new ArrayList(instances);

         for (BotBaritone owner : byPlayerContext.values()) {
            if (owner.baritone != null && !combined.contains(owner.baritone)) {
               combined.add(owner.baritone);
            }
         }

         return List.copyOf(combined);
      }
   }

   void release() {
      this.cancel();
      if (this.eventBus != null && this.lastLevel != null) {
         try {
            this.dispatch(var0 -> var0.onWorldEvent(new WorldEvent(null, EventState.PRE)));
            this.dispatch(var0 -> var0.onWorldEvent(new WorldEvent(null, EventState.POST)));
         } catch (RuntimeException var2) {
            LoggerFactory.getLogger(BotBaritone.class).warn(RELEASE_WORLD_FAILURE_LOG, var2);
         }
      }

      if (this.playerContext != null) {
         releasedContexts.add(this.playerContext);
         byPlayerContext.remove(this.playerContext);
      }

      if (this.eventBus != null) {
         byEventBus.remove(this.eventBus);
      }

      if (this.worldProvider != null) {
         byWorldProvider.remove(this.worldProvider);
      }

      this.baritone = null;
      this.playerContext = null;
      this.eventBus = null;
      this.controller = null;
      this.worldProvider = null;
      this.lastLevel = null;
   }

   public static boolean isReleasedContext(Object context) {
      return releasedContexts.contains(context);
   }

   private void tickPhase(boolean post) {
      if (this.baritone != null && this.running) {
         if (UnhookState.诶Б()) {
            this.cancel();
         } else {
            try {
               this.syncWorld();
               if (!this.running) {
                  return;
               }

               if (!post) {
                  this.tickCount++;
               }

               TickEvent event = new TickEvent(post ? EventState.POST : EventState.PRE, TickEvent.Type.IN, this.tickCount);
               if (post && !BotWorldContexts.isVisible(this.world)) {
                  this.dispatch(bus -> bus.onPlayerUpdate(new PlayerUpdateEvent(EventState.POST)));
               }

               this.dispatch(busForTick -> {
                  if (post) {
                     busForTick.onPostTick(event);
                  } else {
                     busForTick.onTick(event);
                  }
               });
               if (post && !this.hasActiveProcess()) {
                  this.cancel();
               }
            } catch (RuntimeException var3) {
               this.cancel();
               BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().И(this.world.session.nickname(), "Baritone остановлен: " + var3.getMessage(), false);
            }
         }
      }
   }

   public BetterBlockPos getPlayerFeet() {
      return new BetterBlockPos(this.world.player.blockPosition());
   }

   public static boolean shouldSkipTick(Object bus) {
      return byEventBus.containsKey(bus) ? currentEventBus.get() != bus : BotWorldContexts.hasVisibleWorld() || BotWorldContexts.isBackgroundContext();
   }

   public static BotBaritone findByPlayerContext(Object context) {
      return byPlayerContext.get(context);
   }

   boolean isRunning() {
      return this.running;
   }

   public IPlayerController getController() {
      return this.controller;
   }

   String getStatus() {
      return this.baritone == null ? NOT_STARTED_STATUS : (this.running ? RUNNING_STATUS : STOPPED_STATUS);
   }

   void cancel() {
      this.running = false;
      if (this.baritone != null) {
         try {
            this.baritone.getPathingBehavior().cancelEverything();
            this.baritone.getInputOverrideHandler().clearAllKeys();
         } catch (RuntimeException var2) {
            LoggerFactory.getLogger(BotBaritone.class).warn(CANCEL_FAILURE_LOG, this.world.session.nickname(), var2);
         }
      }

      if (this.world.player != null) {
         this.world.player.input = (ClientInput)(BotWorldContexts.isVisible(this.world) ? new KeyboardInput(Minecraft.getInstance().options) : this.world.input);
      }
   }

   private void syncWorld() {
      if (this.lastLevel != this.world.level) {
         this.cancel();
         this.dispatch(var1 -> var1.onWorldEvent(new WorldEvent(this.world.level, EventState.PRE)));
         this.dispatch(var1 -> var1.onWorldEvent(new WorldEvent(this.world.level, EventState.POST)));
         this.lastLevel = this.world.level;
      }
   }

   public ClientLevel getLevel() {
      return this.world.level;
   }

   private boolean hasActiveProcess() {
      IPathingBehavior pathing = this.baritone.getPathingBehavior();
      return !pathing.isPathing() && !pathing.getInProgress().isPresent()
         ? this.baritone.getMineProcess().isActive()
            || this.baritone.getCustomGoalProcess().isActive()
            || this.baritone.getFollowProcess().isActive()
            || this.baritone.getBuilderProcess().isActive()
            || this.baritone.getFarmProcess().isActive()
            || this.baritone.getExploreProcess().isActive()
            || this.baritone.getGetToBlockProcess().isActive()
            || this.baritone.getElytraProcess().isActive()
         : true;
   }

   void postTick() {
      this.tickPhase(true);
   }

   public ServerData getServerData() {
      return new ServerData("Bot " + this.world.session.nickname(), this.world.session.address(), Type.OTHER);
   }

   void executeCommand(String command) {
      if (UnhookState.诶Б()) {
         throw new IllegalStateException(PAUSED_MESSAGE);
      } else {
         String normalized = command.trim();
         String prefix = BaritoneModule.getCommandPrefix();
         if (normalized.startsWith(prefix)) {
            normalized = normalized.substring(prefix.length()).trim();
         } else if (normalized.startsWith(FALLBACK_COMMAND_PREFIX)) {
            normalized = normalized.substring(1).trim();
         }

         if (normalized.isEmpty()) {
            throw new IllegalArgumentException(EMPTY_COMMAND_MESSAGE);
         } else {
            this.ensureInitialized();
            if (!normalized.equalsIgnoreCase(STOP_COMMAND) && !normalized.equalsIgnoreCase(CANCEL_COMMAND)) {
               this.syncWorld();
               if (!this.baritone.getCommandManager().execute(normalized)) {
                  throw new IllegalArgumentException("Неизвестная команда Baritone: " + normalized);
               }

               this.running = true;
            } else {
               this.cancel();
            }
         }
      }
   }

   private void dispatch(Consumer<IEventBus> action) {
      Object previous = currentEventBus.get();
      currentEventBus.set(this.eventBus);

      try {
         action.accept(this.eventBus);
      } finally {
         if (previous == null) {
            currentEventBus.remove();
         } else {
            currentEventBus.set(previous);
         }
      }
   }

   public LocalPlayer getPlayer() {
      return this.world.player;
   }

   void preTick() {
      this.tickPhase(false);
   }

   public static boolean shouldSkipPlayerUpdate(Object bus) {
      return byEventBus.containsKey(bus) ? currentEventBus.get() != bus : BotWorldContexts.isBackgroundContext() || BotWorldContexts.hasVisibleWorld();
   }

   public static BotBaritone findByWorldProvider(Object provider) {
      return byWorldProvider.get(provider);
   }

   BotBaritone(BotClientWorld world) {
      this.world = world;
   }

   private void ensureInitialized() {
      if (this.baritone == null) {
         try {
            this.baritone = Baritone.createIndependent(Minecraft.getInstance());
            this.playerContext = this.baritone.getPlayerContext();
            this.eventBus = this.baritone.getGameEventHandler();
            this.worldProvider = this.baritone.getWorldProvider();
            this.controller = new ContextualBaritoneController(this.world, this.playerContext.playerController());
            byPlayerContext.put(this.playerContext, this);
            byEventBus.put(this.eventBus, this);
            byWorldProvider.put(this.worldProvider, this);
            if (this.playerContext.playerController() != this.controller) {
               throw new IllegalStateException(MISSING_HOOKS_MESSAGE);
            }
         } catch (RuntimeException var2) {
            this.release();
            throw var2;
         }
      }
   }

   public static boolean ownsEventBus(Object bus) {
      return byEventBus.containsKey(bus);
   }
}
