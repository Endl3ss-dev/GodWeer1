package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.GenericMessageScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.PacketListener;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundStartConfigurationPacket;
import net.minecraft.network.protocol.game.ServerboundClientTickEndPacket;
import net.minecraft.world.entity.Entity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class BotWorldContexts {
   private static final String VISIBLE_SWITCH_THREAD_MESSAGE = new String("Visible worlds must be switched on the client thread");
   private static final String VISIBLE_WORLD_RESTORED_LOG = new String(
      "[BOT-DEBUG] Visible world restored player={} dimension={} loadedChunks={} replayedChunks={} playerChunk={}"
   );
   private static final String NO_PLAYER_LABEL = new String("none");
   private static final ThreadLocal<Boolean> backgroundContext = ThreadLocal.withInitial(() -> false);
   private static volatile BotWorldContexts.ClientStateSnapshot primarySnapshot;
   private static volatile BotWorldContexts.ClientStateSnapshot fallbackSnapshot;
   private static volatile BotClientWorld visibleWorld;
   private static BotClientWorld loadingWorld;
   private static final ThreadLocal<BotWorldContexts.ClientStateSnapshot> outerSnapshot = new ThreadLocal<>();
   private static final ThreadLocal<BotClientWorld> currentWorld = new ThreadLocal<>();
   private static final ThreadLocal<Boolean> isolatedScreenContext = ThreadLocal.withInitial(() -> false);

   public static LocalPlayer getPrimaryPlayer() {
      BotWorldContexts.ClientStateSnapshot snapshot = primarySnapshot != null ? primarySnapshot : fallbackSnapshot;
      return snapshot == null ? Minecraft.getInstance().player : snapshot.player;
   }

   public static boolean isBackgroundContext() {
      return backgroundContext.get();
   }

   public static void restorePrimary() {
      Minecraft client = Minecraft.getInstance();
      if (!client.isSameThread()) {
         client.execute(BotWorldContexts::restorePrimary);
      } else {
         boolean wasLoading = loadingWorld != null;
         loadingWorld = null;
         if (primarySnapshot == null) {
            if (wasLoading && client.gui.screen() instanceof BotWorldContexts.LoadingWorldScreen) {
               client.gui.setScreen(null);
            }

            if (visibleWorld == null
               && client.player != null
               && client.level != null
               && !(client.player.connection.getConnection() instanceof BotNetworkConnection)) {
               installVisible(client.level, client.player, client.gameMode, client.player);
            }
         } else {
            if (visibleWorld != null && visibleWorld.player != null) {
               visibleWorld.player.input = visibleWorld.input;
            }

            if (visibleWorld != null) {
               visibleWorld.hud.capture();
            }

            BotWorldContexts.ClientStateSnapshot snapshot = primarySnapshot;
            visibleWorld = null;
            primarySnapshot = null;
            installVisible(snapshot.level, snapshot.player, snapshot.gameMode, snapshot.camera);
            snapshot.hud.restore();
            client.gui.setScreen(null);
         }
      }
   }

   public static void onWorldReload(BotClientWorld world) {
      if (isVisible(world)) {
         restorePrimary();
         loadingWorld = world;
         Minecraft.getInstance().gui.setScreen(new BotWorldContexts.LoadingWorldScreen());
      }
   }

   private static void installVisible(ClientLevel level, LocalPlayer player, MultiPlayerGameMode gameMode, Entity cameraEntity) {
      Minecraft client = Minecraft.getInstance();
      if (!client.isSameThread()) {
         throw new IllegalStateException(VISIBLE_SWITCH_THREAD_MESSAGE);
      } else {
         boolean wasBackground = backgroundContext.get();
         backgroundContext.set(false);

         try {
            client.player = player;
            client.gameMode = gameMode;
            client.setLevel(level);
            Camera camera = client.gameRenderer.mainCamera();
            camera.reset();
            camera.setLevel(level);
            camera.killFrustum();
            client.setCameraEntity((Entity)(cameraEntity == null ? player : cameraEntity));
            Entity entity = (Entity)(cameraEntity == null ? player : cameraEntity);
            if (entity != null) {
               camera.setPosition(entity.getEyePosition());
               camera.setRotation(entity.getYRot(), entity.getXRot());
            }

            if (level != null) {
               client.levelExtractor.setLevel(level);
               client.levelExtractor.allChanged();
               client.levelExtractor.resetSampler();
               int replayedChunks = player == null
                  ? 0
                  : ChunkVisibilityResynchronizer.replayLoadedChunks(
                     level, player.blockPosition().getX() >> 4, player.blockPosition().getZ() >> 4, client.options.getEffectiveRenderDistance()
                  );
               Logger logger = LoggerFactory.getLogger(BotWorldContexts.class);
               logger.info(
                  VISIBLE_WORLD_RESTORED_LOG,
                  new Object[]{
                     player == null ? NO_PLAYER_LABEL : player.getGameProfile().name(),
                     level.dimension().identifier(),
                     level.getChunkSource().getLoadedChunksCount(),
                     replayedChunks,
                     player != null && level.getChunkSource().hasChunk(player.blockPosition().getX() >> 4, player.blockPosition().getZ() >> 4)
                  }
               );
            }
         } finally {
            backgroundContext.set(wasBackground);
         }
      }
   }

   public static void runWithIsolatedScreen(BotClientWorld world, Runnable action) {
      run(world, action, true);
   }

   public static boolean isVisibleOrLoading(BotClientWorld world) {
      return visibleWorld == world || loadingWorld == world;
   }

   public static boolean hasVisibleWorld() {
      return visibleWorld != null;
   }

   private static void runInPrimary(Runnable action) {
      BotWorldContexts.ClientStateSnapshot snapshot = BotWorldContexts.ClientStateSnapshot.capture();
      boolean wasBackground = backgroundContext.get();
      backgroundContext.set(true);
      primarySnapshot.install();

      try {
         action.run();
         if (primarySnapshot != null) {
            primarySnapshot = BotWorldContexts.ClientStateSnapshot.capture();
         }
      } finally {
         backgroundContext.set(wasBackground);
         if (visibleWorld != null) {
            snapshot.install();
            if (Minecraft.getInstance().gui.screen() != snapshot.screen) {
               Minecraft.getInstance().gui.setScreen(snapshot.screen);
            }
         }
      }
   }

   public static boolean sendVisibleText(String text) {
      BotClientWorld world = visibleWorld;
      if (world == null) {
         return false;
      } else {
         BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().Ф(world.session.nickname(), text);
         return true;
      }
   }

   public static void tickPrimary() {
      if (primarySnapshot != null && primarySnapshot.player != null && primarySnapshot.level != null) {
         primarySnapshot.hud.tick();
         runInPrimary(() -> {
            Minecraft client = Minecraft.getInstance();
            ClientInput input = client.player.input;
            client.player.input = new ClientInput();

            try {
               BackgroundEntityTicking.tick(client.level, client.player);
               client.level.tick(() -> true);
               client.level.pollLightUpdates();
               BackgroundEntityTicking.clearChunkChanges(client.level);
               client.player.connection.getConnection().tick();
               client.player.connection.send(ServerboundClientTickEndPacket.INSTANCE);
            } finally {
               client.player.input = input;
            }
         });
      }
   }

   private BotWorldContexts() {
   }

   public static void run(BotClientWorld world, Runnable action) {
      run(world, action, false);
   }

   public static boolean isVisible(BotClientWorld world) {
      return visibleWorld == world;
   }

   public static void control(BotClientWorld world) {
      Minecraft client = Minecraft.getInstance();
      if (!client.isSameThread()) {
         client.execute(() -> {
            if (!world.session.isClosed() && world.isReady()) {
               control(world);
            }
         });
      } else if (visibleWorld != world) {
         loadingWorld = null;
         BotContainerPresentation.releaseForControl(world);
         run(world, world.baritone::cancel);
         if (primarySnapshot == null) {
            primarySnapshot = BotWorldContexts.ClientStateSnapshot.capture();
         }

         if (visibleWorld != null) {
            visibleWorld.hud.capture();
         }

         if (visibleWorld != null) {
            visibleWorld.player.input = visibleWorld.input;
         }

         visibleWorld = world;
         world.input.stop();
         world.player.input = new KeyboardInput(client.options);
         installVisible(world.level, world.player, world.gameMode, world.player);
         world.hud.restore();
         client.gui.setScreen(world.screen);
      }
   }

   public static boolean hasLoadingWorld() {
      return loadingWorld != null;
   }

   public static void processPrimaryPacket(PacketListener listener, Packet<?> packet, Runnable action) {
      if (primarySnapshot == null || primarySnapshot.player == null || listener != primarySnapshot.player.connection) {
         action.run();
      } else if (packet instanceof ClientboundStartConfigurationPacket) {
         restorePrimary();
         action.run();
      } else {
         runInPrimary(action);
      }
   }

   public static ClientPacketListener getPrimaryConnection() {
      LocalPlayer player = getPrimaryPlayer();
      return player == null ? null : player.connection;
   }

   static void onWorldClosed(BotClientWorld world) {
      if (isVisibleOrLoading(world)) {
         restorePrimary();
      }
   }

   public static BotClientWorld getCurrentWorld() {
      return currentWorld.get();
   }

   public static boolean isIsolatedScreenContext() {
      return isolatedScreenContext.get();
   }

   private static void run(BotClientWorld world, Runnable action, boolean isolateScreen) {
      BotWorldContexts.ClientStateSnapshot snapshot = BotWorldContexts.ClientStateSnapshot.capture();
      boolean wasVisible = isVisible(world);
      boolean wasBackground = backgroundContext.get();
      BotWorldContexts.ClientStateSnapshot previousOuter = outerSnapshot.get();
      BotWorldContexts.ClientStateSnapshot previousFallback = fallbackSnapshot;
      BotClientWorld previousWorld = currentWorld.get();
      boolean previousIsolateScreen = isolatedScreenContext.get();
      currentWorld.set(world);
      isolatedScreenContext.set(isolateScreen);
      if (!wasVisible && previousOuter == null) {
         outerSnapshot.set(snapshot);
      }

      if (!wasVisible && fallbackSnapshot == null) {
         fallbackSnapshot = snapshot;
      }

      backgroundContext.set(!wasVisible);

      try {
         world.install();
         action.run();
         if (!wasVisible || isVisible(world)) {
            world.capture();
         }

         if (!isolateScreen && !wasVisible && Minecraft.getInstance().gui.screen() != snapshot.screen) {
            world.screen = Minecraft.getInstance().gui.screen();
         }
      } finally {
         backgroundContext.set(wasBackground);
         if (previousWorld == null) {
            currentWorld.remove();
         } else {
            currentWorld.set(previousWorld);
         }

         isolatedScreenContext.set(previousIsolateScreen);
         if (previousOuter == null) {
            outerSnapshot.remove();
         } else {
            outerSnapshot.set(previousOuter);
         }

         if (wasVisible && isVisible(world)) {
            world.install();
         } else if (!wasVisible) {
            snapshot.install();
            if (!isolateScreen && Minecraft.getInstance().gui.screen() != snapshot.screen) {
               Minecraft.getInstance().gui.setScreen(snapshot.screen);
            }
         }

         fallbackSnapshot = previousFallback;
         if (previousWorld == null) {
            BotContainerPresentation.refresh();
         }
      }
   }

   static void tryResumeControl(BotClientWorld world) {
      if (loadingWorld == world && !world.session.isClosed() && world.isReady()) {
         control(world);
      }
   }

   public static ClientLevel getPrimaryLevel() {
      BotWorldContexts.ClientStateSnapshot snapshot = primarySnapshot != null ? primarySnapshot : fallbackSnapshot;
      return snapshot == null ? Minecraft.getInstance().level : snapshot.level;
   }

   private static record ClientStateSnapshot(
      ClientLevel level, LocalPlayer player, MultiPlayerGameMode gameMode, Entity camera, Screen screen, HudStateSnapshot hud
   ) {
      static BotWorldContexts.ClientStateSnapshot capture() {
         Minecraft client = Minecraft.getInstance();
         Entity camera = client.gameRenderer.mainCamera().entity();
         if (camera == null) {
            camera = client.getCameraEntity();
         }

         return new BotWorldContexts.ClientStateSnapshot(
            client.level, client.player, client.gameMode, camera, client.gui.screen(), HudStateSnapshot.captureCurrent()
         );
      }

      void install() {
         Minecraft client = Minecraft.getInstance();
         client.level = this.level;
         client.player = this.player;
         client.gameMode = this.gameMode;
         client.gameRenderer.mainCamera().setEntity(this.camera);
         this.hud.restore();
      }
   }

   private static final class LoadingWorldScreen extends GenericMessageScreen {
      private static final String LOADING_MESSAGE = new String("Загрузка мира бота... (Esc — выйти из управления)");

      public void onClose() {
         BotWorldContexts.restorePrimary();
      }

      public boolean shouldCloseOnEsc() {
         return true;
      }

      private LoadingWorldScreen() {
         super(Component.literal(LOADING_MESSAGE));
      }
   }
}
