package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.authlib.GameProfile;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.client.ClientRecipeBook;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.CommonListenerCookie;
import net.minecraft.client.multiplayer.LevelLoadTracker;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ClientLevel.ClientLevelData;
import net.minecraft.client.multiplayer.ServerData.Type;
import net.minecraft.client.multiplayer.chat.ChatAbilities;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.telemetry.TelemetryEventSender;
import net.minecraft.client.telemetry.WorldSessionTelemetryManager;
import net.minecraft.commands.arguments.ArgumentSignatures;
import net.minecraft.core.RegistryAccess.Frozen;
import net.minecraft.network.ConnectionProtocol;
import net.minecraft.network.DisconnectionDetails;
import net.minecraft.network.chat.LastSeenMessagesTracker;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ClientboundUpdateTagsPacket;
import net.minecraft.network.protocol.game.ClientboundContainerClosePacket;
import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;
import net.minecraft.network.protocol.game.ClientboundLevelEventPacket;
import net.minecraft.network.protocol.game.ClientboundLevelParticlesPacket;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import net.minecraft.network.protocol.game.ClientboundOpenScreenPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerCombatKillPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundRespawnPacket;
import net.minecraft.network.protocol.game.ClientboundSetCameraPacket;
import net.minecraft.network.protocol.game.ClientboundSoundEntityPacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.network.protocol.game.ClientboundTabListPacket;
import net.minecraft.network.protocol.game.CommonPlayerSpawnInfo;
import net.minecraft.network.protocol.game.ServerboundChatCommandPacket;
import net.minecraft.network.protocol.game.ServerboundChatCommandSignedPacket;
import net.minecraft.network.protocol.game.ServerboundClientCommandPacket;
import net.minecraft.network.protocol.game.ServerboundClientTickEndPacket;
import net.minecraft.network.protocol.game.ServerboundClientCommandPacket.Action;
import net.minecraft.server.ServerLinks;
import net.minecraft.stats.StatsCounter;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.flag.FeatureFlagSet;
import org.slf4j.LoggerFactory;
import sg.mx.ClientPacketListenerAccessor;

public final class BotClientWorld {
   final BotSession session;
   final BotPathInput input = new BotPathInput(this);
   final BotWorldActions actions = new BotWorldActions(this);
   final BotBaritone baritone = new BotBaritone(this);
   HudStateSnapshot hud = new HudStateSnapshot();
   private final Queue<Runnable> pendingTasks = new ConcurrentLinkedQueue<>();
   private final Queue<Packet<?>> preWorldPackets = new ArrayDeque<>();
   volatile ClientLevel level;
   volatile LocalPlayer player;
   volatile MultiPlayerGameMode gameMode;
   Screen screen;
   private BotClientWorld.WorldPacketListener packetListener;
   private LevelLoadTracker loadTracker;
   private int entityId;
   private int chunkRadius = 3;
   private int simulationDistance = 3;
   private boolean hardcore;
   private long nextRespawnMillis;
   int generation;
   volatile String containerTitle = "";
   volatile boolean suppressScreen;
   long openedContainerRevision;
   long contentContainerRevision;
   private static final String CHAT_THREAD_MESSAGE = new String("Чат бота отправляется из потока клиента");
   private static final String PRE_WORLD_PACKET_LIMIT_MESSAGE = new String("Сервер прислал слишком много пакетов до создания мира.");
   private static final String PACKET_FAILURE_LOG = new String("Bot {}: failed to handle {}");
   private static final String TASK_FAILURE_LOG = new String("WORLD pending task failed");
   private static final String PACKET_FAILURE_PREFIX = new String("Ошибка пакетов бота: ");
   private static final String WORLD_FAILURE_LOG = new String("WORLD tick failed");
   private static final String WORLD_FAILURE_PREFIX = new String("Ошибка мира бота: ");
   private static final long RESPAWN_INTERVAL_MS = 1000L;
   private static final String CONFIGURATION_STATUS = new String("настраивает соединение после смены сервера");
   private static final String COOKIE_PENDING_STATUS = new String("ожидает настройки мира");
   private static final String LOGIN_PENDING_STATUS = new String("ожидает пакет входа в мир");
   private static final String CHUNK_PENDING_STATUS = new String("ожидает чанк игрока");
   private static final String LOADED_STATUS = new String("мир загружен");
   private static final String LOADED_MESSAGE = new String("Мир бота загружен.");
   private static final String CLIENT_BRAND = new String("fabric");
   private static final String SERVER_LABEL_PREFIX = new String("Бот ");

   BotClientWorld(BotSession session) {
      this.session = session;
   }

   void configure(Frozen registries, GameProfile profile, FeatureFlagSet features) {
      this.pendingTasks
         .add(
            () -> {
               this.generation++;
               BotContainerPresentation.clearWorld(this);
               BotWorldContexts.onWorldReload(this);
               BotWorldContexts.run(this, this.baritone::release);
               this.level = null;
               this.player = null;
               this.gameMode = null;
               this.screen = null;
               this.loadTracker = null;
               this.nextRespawnMillis = 0L;
               this.hud = new HudStateSnapshot();
               this.containerTitle = "";
               this.suppressScreen = false;
               this.preWorldPackets.clear();
               this.input.stop();
               WorldSessionTelemetryManager telemetry = new WorldSessionTelemetryManager(
                  TelemetryEventSender.DISABLED, false, Duration.ZERO, null, UUID.randomUUID()
               );
               CommonListenerCookie cookie = new CommonListenerCookie(
                  null,
                  profile,
                  telemetry,
                  registries,
                  features,
                  CLIENT_BRAND,
                  new ServerData(Localization.translate(SERVER_LABEL_PREFIX) + this.session.nickname(), this.session.address(), Type.OTHER),
                  null,
                  new HashMap(),
                  null,
                  Map.of(),
                  ServerLinks.EMPTY,
                  new HashMap(),
                  true
               );
               this.packetListener = new BotClientWorld.WorldPacketListener(Minecraft.getInstance(), cookie);
            }
         );
   }

   private void handlePacket(Packet<?> packet) {
      try {
         ((net.minecraft.network.protocol.Packet)packet).handle(this.packetListener);
      } catch (Exception var3) {
         LoggerFactory.getLogger(BotClientWorld.class).warn(PACKET_FAILURE_LOG, new Object[]{this.session.nickname(), packet.getClass().getSimpleName(), var3});
         throw new IllegalStateException(packet.getClass().getSimpleName() + ": " + var3.getMessage(), var3);
      }
   }

   boolean isReady() {
      return this.level != null && this.player != null && this.packetListener != null && this.packetListener.hasClientLoaded() && this.session.isInPlay();
   }

   private void requestRespawn(long nowMillis) {
      if (this.session.isInPlay() && nowMillis >= this.nextRespawnMillis) {
         this.nextRespawnMillis = nowMillis + 1000L;
         this.session.sendGamePacket(new ServerboundClientCommandPacket(Action.PERFORM_RESPAWN));
      }
   }

   void closeWorld() {
      BotContainerPresentation.clearWorld(this);
      this.pendingTasks.clear();
      this.preWorldPackets.clear();
      this.input.stop();
      this.actions.stopBreaking();

      try {
         if (this.packetListener != null || this.level != null || this.player != null || this.gameMode != null) {
            BotWorldContexts.run(this, () -> {
               this.baritone.release();
               if (this.packetListener != null) {
                  this.packetListener.clearLevel();
               }
            });
         }
      } finally {
         BotWorldContexts.onWorldClosed(this);
      }

      this.packetListener = null;
      this.nextRespawnMillis = 0L;
      this.loadTracker = null;
      this.level = null;
      this.player = null;
      this.gameMode = null;
      this.screen = null;
      this.hud = new HudStateSnapshot();
      this.containerTitle = "";
      this.suppressScreen = false;
   }

   void install() {
      Minecraft client = Minecraft.getInstance();
      client.level = this.level;
      client.player = this.player;
      client.gameMode = this.gameMode;
      client.gameRenderer.mainCamera().setEntity(this.player);
      this.hud.restore();
   }

   void tick() {
      if (this.session.isClosed()) {
         this.closeWorld();
      } else {
         try {
            if (!BotWorldContexts.isVisible(this)) {
               this.hud.tick();
            }

            if (this.level != null && this.player != null && this.packetListener != null && this.session.isInPlay()) {
               if (this.player.isDeadOrDying()) {
                  this.requestRespawn(System.currentTimeMillis());
               } else {
                  this.nextRespawnMillis = 0L;
               }

               BotWorldContexts.run(
                  this,
                  () -> {
                     this.level.pollLightUpdates();
                     if (!this.packetListener.hasClientLoaded()
                        && this.loadTracker != null
                        && this.level.getChunkSource().hasChunk(this.player.blockPosition().getX() >> 4, this.player.blockPosition().getZ() >> 4)) {
                        this.loadTracker.loadingPacketsReceived();
                        Runnable compiledCallback = this.loadTracker.getPlayerCompiledSectionCallback();
                        if (compiledCallback != null) {
                           compiledCallback.run();
                        }
                     }

                     boolean wasLoaded = this.packetListener.hasClientLoaded();
                     this.packetListener.tick();
                     if (!wasLoaded && this.packetListener.hasClientLoaded()) {
                        this.session.message(Localization.translate(LOADED_MESSAGE));
                     }
                  }
               );
            }

            BotWorldContexts.tryResumeControl(this);
            if (this.isReady()) {
               BotWorldContexts.run(this, () -> {
                  this.actions.tickBreaking();
                  if (this.isReady() && !BotWorldContexts.isVisible(this)) {
                     this.baritone.preTick();
                     BackgroundEntityTicking.tick(this.level, this.player);
                     this.level.tick(() -> true);
                     this.baritone.postTick();
                     BackgroundEntityTicking.clearChunkChanges(this.level);
                     this.session.sendGamePacket(ServerboundClientTickEndPacket.INSTANCE);
                  }
               });
            }
         } catch (Exception var2) {
            this.session.debugError(WORLD_FAILURE_LOG, var2);
            this.session.close(Localization.translate(WORLD_FAILURE_PREFIX) + var2.getClass().getSimpleName() + ": " + var2.getMessage());
         }
      }
   }

   void enqueuePacket(Packet<?> packet) {
      if (BotWorldContexts.isVisible(this) || !isPresentationPacket(packet)) {
         this.pendingTasks.add(new BotClientWorld.PacketTask(packet));
      }
   }

   void drainTasks() {
      if (this.session.isClosed()) {
         this.closeWorld();
      } else {
         try {
            int budget = 2048;

            Runnable task;
            while (budget > 0 && (task = this.pendingTasks.poll()) != null) {
               if (task instanceof BotClientWorld.PacketTask packetTask) {
                  budget -= this.runPacketBatch(packetTask, budget);
               } else {
                  task.run();
                  budget--;
               }

               if (this.session.isClosed()) {
                  break;
               }
            }

            if (this.level != null && !BotWorldContexts.isVisible(this)) {
               BackgroundEntityTicking.clearChunkChanges(this.level);
            }
         } catch (Exception var4) {
            this.session.debugError(TASK_FAILURE_LOG, var4);
            this.session.close(Localization.translate(PACKET_FAILURE_PREFIX) + var4.getClass().getSimpleName() + ": " + var4.getMessage());
         }
      }
   }

   private int runPacketBatch(BotClientWorld.PacketTask first, int budget) {
      int[] processed = new int[]{1};
      BotWorldContexts.run(
         this,
         () -> {
            boolean wasVisible = BotWorldContexts.isVisible(this);
            BotClientWorld.WorldPacketListener listener = this.packetListener;
            first.run();

            while (
               processed[0] < budget
                  && !this.session.isClosed()
                  && wasVisible == BotWorldContexts.isVisible(this)
                  && this.packetListener == listener
                  && this.pendingTasks.peek() instanceof BotClientWorld.PacketTask
            ) {
               this.pendingTasks.remove().run();
               processed[0]++;
            }
         }
      );
      return processed[0];
   }

   String getLoadingStatus() {
      if (this.session.protocol() == ConnectionProtocol.CONFIGURATION) {
         return CONFIGURATION_STATUS;
      } else if (this.packetListener == null) {
         return COOKIE_PENDING_STATUS;
      } else if (this.level != null && this.player != null) {
         return !this.packetListener.hasClientLoaded() ? CHUNK_PENDING_STATUS : LOADED_STATUS;
      } else {
         return LOGIN_PENDING_STATUS;
      }
   }

   void sendText(String text, LastSeenMessagesTracker acknowledgements) {
      if (!Minecraft.getInstance().isSameThread()) {
         throw new IllegalStateException(CHAT_THREAD_MESSAGE);
      } else {
         BotWorldContexts.run(this, () -> this.packetListener.sendFromSession(text, acknowledgements));
      }
   }

   void capture() {
      Minecraft client = Minecraft.getInstance();
      this.level = client.level;
      this.player = client.player;
      this.gameMode = client.gameMode;
      this.hud.capture();
   }

   private void processPacket(Packet<?> packet) {
      if (this.packetListener != null && (this.level != null || packet instanceof ClientboundLoginPacket)) {
         BackgroundClientOptions options = BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().getOptions();
         if ((!options.hideTab || !(packet instanceof ClientboundTabListPacket))
            && (
               !options.hideSounds
                  || !(packet instanceof ClientboundSoundPacket)
                     && !(packet instanceof ClientboundSoundEntityPacket)
                     && !(packet instanceof ClientboundLevelEventPacket)
            )
            && (!options.hideParticles || !(packet instanceof ClientboundLevelParticlesPacket))) {
            if (packet instanceof ClientboundOpenScreenPacket openScreen) {
               this.containerTitle = openScreen.getTitle().getString();
               this.openedContainerRevision++;
            } else if (packet instanceof ClientboundContainerClosePacket) {
               this.containerTitle = "";
            }

            if (BotWorldContexts.isVisible(this) || !isPresentationPacket(packet)) {
               this.handlePacket(packet);
               if (packet instanceof ClientboundContainerSetContentPacket contents
                  && this.player != null
                  && contents.containerId() == this.player.containerMenu.containerId) {
                  this.contentContainerRevision = this.openedContainerRevision;
               }

               Packet queued;
               if (packet instanceof ClientboundLoginPacket) {
                  while ((queued = this.preWorldPackets.poll()) != null) {
                     this.processPacket(queued);
                  }
               }
            }
         }
      } else {
         if (this.preWorldPackets.size() >= 4096) {
            throw new IllegalStateException(Localization.translate(PRE_WORLD_PACKET_LIMIT_MESSAGE));
         }

         this.preWorldPackets.add(packet);
      }
   }

   private static boolean isPresentationPacket(Packet<?> packet) {
      return packet instanceof ClientboundLevelParticlesPacket
         || packet instanceof ClientboundSoundPacket
         || packet instanceof ClientboundSoundEntityPacket
         || packet instanceof ClientboundLevelEventPacket
         || packet instanceof ClientboundTabListPacket;
   }

   private final class PacketTask implements Runnable {
      private final Packet<?> packet;

      @Override
      public void run() {
         BotClientWorld.this.processPacket(this.packet);
      }

      private PacketTask(Packet<?> packet) {
         Objects.requireNonNull(BotClientWorld.this);
         super();
         this.packet = packet;
      }
   }

   private final class WorldPacketListener extends ClientPacketListener {
      private static final String COMMAND_PREFIX = new String("/");

      public void handleSetCamera(ClientboundSetCameraPacket packet) {
         if (BotWorldContexts.isVisible(BotClientWorld.this)) {
            super.handleSetCamera(packet);
         }
      }

      public void send(Packet<?> packet) {
         if (BotClientWorld.this.session.canSendWorldPackets()) {
            if (packet instanceof ServerboundChatCommandPacket command && BotClientWorld.this.session.legacyChatCommands()) {
               super.send(
                  new ServerboundChatCommandSignedPacket(
                     command.command(), Instant.now(), 0L, ArgumentSignatures.EMPTY, BotClientWorld.this.session.chatAcknowledgement()
                  )
               );
               return;
            }

            super.send(packet);
         }
      }

      public void handlePlayerCombatKill(ClientboundPlayerCombatKillPacket packet) {
         BotClientWorld.this.requestRespawn(System.currentTimeMillis());
      }

      WorldPacketListener(Minecraft client, CommonListenerCookie cookie) {
         Objects.requireNonNull(BotClientWorld.this);
         super(client, BotClientWorld.this.session.connection(), cookie);
      }

      public void onDisconnect(DisconnectionDetails details) {
         BotClientWorld.this.session.close(details.reason().getString());
      }

      private void sendFromSession(String text, LastSeenMessagesTracker acknowledgements) {
         ((ClientPacketListenerAccessor)(Object)this).bot$setLastSeenMessages(acknowledgements);
         if (text.startsWith(COMMAND_PREFIX)) {
            super.sendCommand(text.substring(1));
         } else {
            super.sendChat(text);
         }
      }

      public void sendCommand(String command) {
         BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().Ф(BotClientWorld.this.session.nickname(), "/" + command);
      }

      private void createWorld(CommonPlayerSpawnInfo spawnInfo) {
         Minecraft client = Minecraft.getInstance();
         BotClientWorld.this.nextRespawnMillis = 0L;
         BotClientWorld.this.baritone.release();
         BotClientWorld.this.session.worldLoadingStarted();
         LocalPlayer previousPlayer = BotClientWorld.this.player;
         ClientLevelData levelData = new ClientLevelData(Difficulty.NORMAL, BotClientWorld.this.hardcore, spawnInfo.isFlat());
         BotClientWorld.this.level = new ClientLevel(
            this,
            levelData,
            spawnInfo.dimension(),
            spawnInfo.dimensionType(),
            BotClientWorld.this.chunkRadius,
            BotClientWorld.this.simulationDistance,
            client.levelExtractor,
            spawnInfo.isDebug(),
            spawnInfo.seed(),
            spawnInfo.seaLevel()
         );
         ((ClientPacketListenerAccessor)(Object)this).bot$setLevel(BotClientWorld.this.level);
         ((ClientPacketListenerAccessor)(Object)this).bot$setLevelData(levelData);
         ((ClientPacketListenerAccessor)(Object)this).bot$setClientLoaded(false);
         BotClientWorld.this.gameMode = new MultiPlayerGameMode(client, this);
         BotClientWorld.this.player = new LocalPlayer(
            client, BotClientWorld.this.level, this, new StatsCounter(), new ClientRecipeBook(), Input.EMPTY, false, ChatAbilities.NO_RESTRICTIONS
         );
         BotClientWorld.this.player.setShowDeathScreen(false);
         BotClientWorld.this.player.setId(BotClientWorld.this.entityId);
         BotClientWorld.this.player.input = BotClientWorld.this.input;
         if (previousPlayer != null) {
            BotClientWorld.this.player.getInventory().replaceWith(previousPlayer.getInventory());
         }

         BotClientWorld.this.player.setLastDeathLocation(spawnInfo.lastDeathLocation());
         BotClientWorld.this.player.setPortalCooldown(spawnInfo.portalCooldown());
         BotClientWorld.this.level.addEntity(BotClientWorld.this.player);
         BotClientWorld.this.install();
         BotClientWorld.this.gameMode.setLocalMode(spawnInfo.gameType(), spawnInfo.previousGameType());
         BotClientWorld.this.loadTracker = new LevelLoadTracker();
         BotClientWorld.this.loadTracker.startClientLoad(BotClientWorld.this.player, BotClientWorld.this.level);
         ((ClientPacketListenerAccessor)(Object)this).bot$setLevelLoadTracker(BotClientWorld.this.loadTracker);
         if (BotWorldContexts.isVisible(BotClientWorld.this)) {
            BotClientWorld.this.player.input = new KeyboardInput(client.options);
            client.setLevel(BotClientWorld.this.level);
            client.setCameraEntity(BotClientWorld.this.player);
         }
      }

      public void handleUpdateTags(ClientboundUpdateTagsPacket packet) {
      }

      public void handleLogin(ClientboundLoginPacket packet) {
         BotClientWorld.this.entityId = packet.playerId();
         BotClientWorld.this.chunkRadius = packet.chunkRadius();
         BotClientWorld.this.simulationDistance = packet.simulationDistance();
         BotClientWorld.this.hardcore = packet.hardcore();
         ((ClientPacketListenerAccessor)(Object)this).bot$setLevels(Set.copyOf(packet.levels()));
         this.createWorld(packet.commonPlayerSpawnInfo());
         BotClientWorld.this.player.setReducedDebugInfo(packet.reducedDebugInfo());
         BotClientWorld.this.player.setDoLimitedCrafting(packet.doLimitedCrafting());
      }

      public void handleRespawn(ClientboundRespawnPacket packet) {
         this.createWorld(packet.commonPlayerSpawnInfo());
      }

      public void handleMovePlayer(ClientboundPlayerPositionPacket packet) {
         super.handleMovePlayer(packet);
         if (!this.hasClientLoaded() && BotClientWorld.this.loadTracker != null) {
            BotClientWorld.this.loadTracker.loadingPacketsReceived();
         }
      }

      public void sendChat(String text) {
         BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().Ф(BotClientWorld.this.session.nickname(), text);
      }
   }
}
