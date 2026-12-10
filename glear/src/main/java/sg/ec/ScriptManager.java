package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.platform.Window;
import dimasik.script.api.Block;
import dimasik.script.api.BlockTarget;
import dimasik.script.api.ClientEvent;
import dimasik.script.api.ClientModule;
import dimasik.script.api.ContainerView;
import dimasik.script.api.Entity;
import dimasik.script.api.EntityDetails;
import dimasik.script.api.Hook;
import dimasik.script.api.Item;
import dimasik.script.api.ItemCooldown;
import dimasik.script.api.ItemDetails;
import dimasik.script.api.ModuleOption;
import dimasik.script.api.Player;
import dimasik.script.api.PlayerStatus;
import dimasik.script.api.Render2D;
import dimasik.script.api.Render3D;
import dimasik.script.api.ScoreboardObjective;
import dimasik.script.api.Script;
import dimasik.script.api.ScriptEvent;
import dimasik.script.api.ServerInfo;
import dimasik.script.api.World;
import dimasik.script.spi.HookBridge;
import dimasik.script.spi.ScriptContext;
import dimasik.script.spi.ScriptHost;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Constructor;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Stream;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.lwjgl.glfw.GLFW;
import org.slf4j.LoggerFactory;

public final class ScriptManager implements AutoCloseable {
   private static ScriptManager instance;
   private static final String STATE_FILENAME = new String(".state.json");
   private static final long MAX_STATE_BYTES = 4000000L;
   private final BuiltinScriptHooks builtinHooks = new BuiltinScriptHooks();
   private final ScriptClientEventBridge clientEventBridge = new ScriptClientEventBridge(this);
   private final Set<String> dispatchingClientEvents = new HashSet<>();
   private final ScriptHudSnapshot hudSnapshot = new ScriptHudSnapshot();
   public final ScriptLogBuffer logs = new ScriptLogBuffer();
   private final List<ScriptManager.ScriptInstance> scripts = new ArrayList<>();
   private final Set<String> deletedDuringReload = new HashSet<>();
   private final ExecutorService executor = Executors.newSingleThreadExecutor(compilerTask -> {
      Thread compilerThread = new Thread(compilerTask, COMPILER_THREAD_NAME);
      compilerThread.setDaemon(true);
      return compilerThread;
   });
   private final Gson gson = new GsonBuilder().setPrettyPrinting().create();
   private JsonObject savedState = new JsonObject();
   private final Path sourceDirectory = ScriptSourcePaths.getDirectory();
   private Path sdkPath;
   private volatile boolean reloading;
   private volatile boolean closed;
   private boolean servicesSuspended;
   private volatile String observedSourceFingerprint = "";
   private volatile String loadedSourceFingerprint = "";
   private volatile long sourceChangedAtNanos;
   private long lastSourceScanNanos;
   private boolean worldPresent;
   private boolean reloadQueued;
   private boolean dispatchingNativeEvent;
   private ScriptManager.ScriptInstance openingGuiFor;
   private ClientLevel previousWorld;
   private String previousDimension = "";
   private long lastStateSaveNanos;
   private long revision;
   private final StudioClient studioClient;
   private boolean stateDirty;
   private final EventListener<PlayerAttackEvent> attackListener = event -> this.dispatchNativeEvent(
         ATTACK_EVENT, Map.of(ATTACK_ENTITY_ID_KEY, event.getTarget().getId() + "", ATTACK_ENTITY_NAME_KEY, event.getTarget().getName().getString())
      );
   private final EventListener<UseItemOnBlockEvent> useItemOnBlockListener = event -> {
      BlockPos position = event.getHitResult().getBlockPos();
      this.dispatchNativeEvent(
         RIGHT_CLICK_BLOCK_EVENT,
         Map.of(
            BLOCK_X_KEY,
            position.getX() + "",
            BLOCK_Y_KEY,
            position.getY() + "",
            BLOCK_Z_KEY,
            position.getZ() + "",
            BLOCK_FACE_KEY,
            event.getHitResult().getDirection().getName(),
            BLOCK_HAND_KEY,
            event.getHand().name()
         )
      );
   };
   private final EventListener<EntityRemovedEvent> entityRemovedListener = event -> this.dispatchNativeEvent(
         ENTITY_REMOVED_EVENT, Map.of(REMOVED_ENTITY_ID_KEY, event.getEntity().getId() + "", REMOVED_ENTITY_NAME_KEY, event.getEntity().getName().getString())
      );
   private final EventListener<InputKeyEvent> inputKeyListener = event -> {
      if (!UnhookState.诶Б()) {
         if (event.getAction() == 1 && Minecraft.getInstance().gui.screen() == null) {
            for (ScriptManager.ScriptInstance scriptInstance : this.getScripts()) {
               if (scriptInstance.keyCode == event.getKeyCode() && scriptInstance.error.isEmpty()) {
                  this.toggle(scriptInstance);
               }
            }
         }

         this.dispatchScriptEvent(
            KEY_EVENT,
            Map.of(
               KEY_CODE_KEY,
               event.getKeyCode() + "",
               KEY_ACTION_KEY,
               event.getAction() + "",
               SCREEN_OPEN_KEY,
               (Minecraft.getInstance().gui.screen() != null) + ""
            )
         );
      }
   };
   private final EventListener<HudRenderEvent> hudRenderListener = event -> {
      if (!UnhookState.诶Б()) {
         Window window = Minecraft.getInstance().getWindow();
         if (this.scripts.stream().anyMatch(candidate -> candidate.enabled && candidate.hookSubscriptions.containsKey(HUD_FRAME_SUBSCRIPTION_NAME))) {
            Minecraft minecraft = Minecraft.getInstance();
            ScriptHudText.preloadFonts();
            this.dispatchHook(
               HUD_FRAME_HOOK,
               window.getGuiScaledWidth(),
               window.getGuiScaledHeight(),
               window.getGuiScale(),
               minecraft.gui.screen() instanceof ChatScreen,
               minecraft.getDebugOverlay().showDebugScreen(),
               minecraft.mouseHandler.xpos() * (double)window.getGuiScaledWidth() / (double)window.getScreenWidth(),
               minecraft.mouseHandler.ypos() * (double)window.getGuiScaledHeight() / (double)window.getScreenHeight(),
               GLFW.glfwGetMouseButton(window.handle(), 0) == 1
            );
         }

         this.dispatchHook(BEFORE_2D_HOOK, window.getGuiScaledWidth(), window.getGuiScaledHeight());

         for (ScriptManager.ScriptInstance scriptInstance : this.getScripts()) {
            if (scriptInstance.enabled) {
               DeferredScriptDraw2D drawBatch = null;

               try {
                  drawBatch = new DeferredScriptDraw2D(new ScriptDraw2DAdapter());
                  Render2D render = new Render2D(window.getGuiScaledWidth(), window.getGuiScaledHeight(), drawBatch);
                  scriptInstance.drawingBatch = drawBatch;

                  try {
                     this.runScript(scriptInstance, () -> scriptInstance.script.onRender2D(render));
                  } finally {
                     scriptInstance.drawingBatch = null;
                     render.close();
                  }

                  if (scriptInstance.enabled) {
                     GuiRenderContext.pushScale(0.0F, 0.0F, (float)window.getGuiScale());

                     try {
                        drawBatch.flush();
                     } finally {
                        GuiRenderContext.popTransform();
                     }
                  }
               } catch (Throwable var24) {
                  scriptInstance.enabled = false;
                  this.releaseScriptResources(scriptInstance);
                  scriptInstance.error = var24.getClass().getSimpleName() + ": " + var24.getMessage();
                  StringWriter stackTrace = new StringWriter();
                  var24.printStackTrace(new PrintWriter(stackTrace));
                  this.logs.append(scriptInstance.id, RENDER_ERROR_LEVEL, stackTrace.toString());
                  this.stateDirty = true;
               } finally {
                  if (drawBatch != null) {
                     drawBatch.discard();
                  }
               }
            }
         }

         this.dispatchHook(AFTER_2D_HOOK, window.getGuiScaledWidth(), window.getGuiScaledHeight());
      }
   };
   private final EventListener<WorldRenderEvent> worldRenderListener = EventListener.when(this::hasEnabledScripts, event -> {
      if (!UnhookState.诶Б()) {
         this.dispatchHook(BEFORE_3D_HOOK, event.getPartialTick());

         for (ScriptManager.ScriptInstance scriptInstance : this.getScripts()) {
            if (scriptInstance.enabled) {
               Render3D render = new Render3D(event.getPartialTick(), new ScriptDraw3D(event));

               try {
                  this.runScript(scriptInstance, () -> scriptInstance.script.onRender3D(render));
               } finally {
                  render.close();
               }
            }
         }

         this.dispatchHook(AFTER_3D_HOOK, event.getPartialTick());
      }
   });
   private static final String STATE_LOAD_LOG_SOURCE = new String("system");
   private static final String STATE_LOAD_LOG_LEVEL = new String("error");
   private static final String DISABLED_STATE_KEY = new String("enabled");
   private static final String DELETE_ON_CLIENT_THREAD_MESSAGE = new String("Удаляйте скрипт из интерфейса клиента");
   private static final String CLOSED_MANAGER_MESSAGE = new String("Менеджер скриптов остановлен");
   private static final String STALE_SCRIPT_SELECTION_MESSAGE = new String("Список скриптов изменился. Выберите скрипт заново");
   private static final String NONREGULAR_SOURCE_MESSAGE = new String("Файл скрипта не является обычным файлом: ");
   private static final String DELETE_WATCHER_LOG_SOURCE = new String("watcher");
   private static final String DELETE_WATCHER_LOG_LEVEL = new String("warn");
   private static final String DELETE_LOG_LEVEL = new String("info");
   private static final String DELETED_SCRIPT_MESSAGE_PREFIX = new String("Удалён скрипт ");
   private static final String SCRIPT_ERROR_MESSAGE = new String("Исправьте ошибку и перезагрузите скрипт");
   private static final String ENABLE_LOG_LEVEL = new String("info");
   private static final String CLICK_GUI_THREAD_ERROR = new String("Open ClickGUI on the client thread");
   private static final String CLICK_GUI_HOOK = new String("gui:open_clickgui");
   private static final String OWNER_MISMATCH_MESSAGE = new String("Скрипт выдан другому аккаунту. Войдите под логином получателя и перезагрузите скрипты.");
   private static final long ACCESS_MILLIS_PER_SECOND = 1000L;
   private static final String ACCESS_EXPIRED_MESSAGE = new String("Срок доступа к скрипту истёк. Продлите его на сайте и установите заново.");
   private static final String CALLBACK_ERROR_LEVEL = new String("error");
   private static final String SCRIPT_LOGGER_NAME = new String("Dimasik/Scripts");
   private static final String SCRIPT_STOPPED_LOG_FORMAT = new String("Script {} stopped");
   private static final long TICK_MILLIS_PER_SECOND = 1000L;
   private static final long SOURCE_SCAN_INTERVAL_NANOS = 1000000000L;
   private static final long STATE_SAVE_INTERVAL_NANOS = 1000000000L;
   private static final String WORLD_LEAVE_HOOK = new String("world:leave");
   private static final String WORLD_JOIN_HOOK = new String("world:join");
   private static final String JOIN_WORLD_EVENT = new String("joinWorld");
   private static final String LEAVE_WORLD_EVENT = new String("leaveWorld");
   private static final String BLOCK_OVERFLOW_LOG_SOURCE = new String("system");
   private static final String BLOCK_OVERFLOW_LOG_LEVEL = new String("warn");
   private static final String TICK_EVENT = new String("tick");
   private static final long SOURCE_SETTLE_NANOS = 700000000L;
   private static final String WATCHER_LOG_SOURCE = new String("watcher");
   private static final String WATCHER_LOG_LEVEL = new String("error");
   private static final long SOURCE_LIST_LIMIT = 65L;
   private static final String SDK_LOG_SOURCE = new String("compiler");
   private static final String SDK_LOG_LEVEL = new String("error");
   private static final String SDK_UNAVAILABLE_MESSAGE = new String("SDK недоступен. Проверьте журнал и права на папку scripts.");
   private static final String FINGERPRINT_SEPARATOR = new String(";");
   private static final String NO_ENTRYPOINT_MESSAGE = new String("Не найден класс скрипта");
   private static final String DIAGNOSTIC_SEPARATOR = new String("\n");
   private static final String SCRIPT_LOAD_ERROR_LEVEL = new String("error");
   private static final String SCRIPT_LOAD_LOG_SOURCE = new String("system");
   private static final String SCRIPT_LOAD_LOG_LEVEL = new String("info");
   private static final String SCRIPTS_LOADED_MESSAGE_PREFIX = new String("Загружено скриптов: ");
   private static final String BIND_PRESENT_KEY = new String("bind");
   private static final String BIND_VALUE_KEY = new String("bind");
   private static final String SETTINGS_PRESENT_KEY = new String("settings");
   private static final String SETTINGS_OBJECT_KEY = new String("settings");
   private static final String SETTING_VALUE_OBJECT_KEY = new String("settings");
   private static final String SETTING_RESET_LOG_LEVEL = new String("warn");
   private static final String SETTING_RESET_MESSAGE_PREFIX = new String("Сброшена настройка ");
   private static final String STORAGE_PRESENT_KEY = new String("storage");
   private static final String STORAGE_VALUE_KEY = new String("storage");
   private static final long MAX_RESTORED_STORAGE_ENTRIES = 256L;
   private static final String ENABLED_PRESENT_KEY = new String("enabled");
   private static final String ENABLED_VALUE_KEY = new String("enabled");
   private static final String STATE_RESTORE_LOG_LEVEL = new String("warn");
   private static final String STATE_RESTORE_ERROR_PREFIX = new String("Не удалось восстановить состояние: ");
   private static final String SAVE_ENABLED_KEY = new String("enabled");
   private static final String SAVE_BIND_KEY = new String("bind");
   private static final String SAVE_SETTINGS_KEY = new String("settings");
   private static final String SAVE_STORAGE_KEY = new String("storage");
   private static final String STATE_TEMP_FILENAME = new String(".state.tmp");
   private static final String STATE_TARGET_FILENAME = new String(".state.json");
   private static final String STATE_SAVE_LOG_SOURCE = new String("storage");
   private static final String STATE_SAVE_LOG_LEVEL = new String("error");
   private static final String DISABLED_SCRIPT_ERROR = new String("Script is disabled");
   private static final String COMMAND_ARGUMENT_LIMIT_ERROR = new String("Command arguments exceed 2048 characters");
   private static final String SCRIPT_CONSTRUCTOR_ERROR = new String("Public Script class and no-arg constructor required");
   private static final String COMPILE_ERROR_LEVEL = new String("error");
   private static final String COMPILE_INFO_LEVEL = new String("info");
   private static final String SCRIPT_COUNT_LIMIT_ERROR = new String("At most 64 Java scripts");
   private static final String COMPILE_LOGGER_NAME = new String("Dimasik/Scripts");
   private static final String COMPILE_FAILURE_LOG_FORMAT = new String("Could not load script {} (Java {}, vendor {})");
   private static final String JAVA_VERSION_PROPERTY = new String("java.runtime.version");
   private static final String JAVA_VENDOR_PROPERTY = new String("java.vendor");
   private static final String COMPILE_LOG_SOURCE = new String("compiler");
   private static final String COMPILE_LOG_LEVEL = new String("error");
   private static final String TICK_SUBSCRIPTION_NAME = new String("tick");
   private static final String BEFORE_3D_HOOK = new String("render:before_3d");
   private static final String AFTER_3D_HOOK = new String("render:after_3d");
   private static final String HUD_FRAME_HOOK = new String("hud:frame");
   private static final String BEFORE_2D_HOOK = new String("render:before_2d");
   private static final String RENDER_ERROR_LEVEL = new String("error");
   private static final String AFTER_2D_HOOK = new String("render:after_2d");
   private static final String HUD_FRAME_SUBSCRIPTION_NAME = new String("hud:frame");
   private static final String KEY_EVENT = new String("key");
   private static final String KEY_CODE_KEY = new String("key");
   private static final String KEY_ACTION_KEY = new String("action");
   private static final String SCREEN_OPEN_KEY = new String("screenOpen");
   private static final String ENTITY_REMOVED_EVENT = new String("entityRemoved");
   private static final String REMOVED_ENTITY_ID_KEY = new String("id");
   private static final String REMOVED_ENTITY_NAME_KEY = new String("name");
   private static final String RIGHT_CLICK_BLOCK_EVENT = new String("rightClickBlock");
   private static final String BLOCK_X_KEY = new String("x");
   private static final String BLOCK_Y_KEY = new String("y");
   private static final String BLOCK_Z_KEY = new String("z");
   private static final String BLOCK_FACE_KEY = new String("face");
   private static final String BLOCK_HAND_KEY = new String("hand");
   private static final String ATTACK_EVENT = new String("attack");
   private static final String ATTACK_ENTITY_ID_KEY = new String("id");
   private static final String ATTACK_ENTITY_NAME_KEY = new String("name");
   private static final String COMPILER_THREAD_NAME = new String("Dimasik scripts compiler");
   private static final String KNOWN_TICK_EVENT = new String("tick");
   private static final String KNOWN_KEY_EVENT = new String("key");
   private static final String KNOWN_JOIN_WORLD_EVENT = new String("joinWorld");
   private static final String KNOWN_LEAVE_WORLD_EVENT = new String("leaveWorld");
   private static final String KNOWN_ATTACK_EVENT = new String("attack");
   private static final String KNOWN_RIGHT_CLICK_BLOCK_EVENT = new String("rightClickBlock");
   private static final String KNOWN_ENTITY_REMOVED_EVENT = new String("entityRemoved");
   private static final String KNOWN_BLOCK_UPDATE_EVENT = new String("blockUpdate");
   private static final String KNOWN_BLOCK_CHANGED_EVENT = new String("blockChanged");
   private static final String KNOWN_BLOCK_PLACED_EVENT = new String("blockPlaced");
   private static final String KNOWN_BLOCK_BROKEN_EVENT = new String("blockBroken");
   public static final Set<String> KNOWN_SCRIPT_EVENTS = Set.of(
      KNOWN_TICK_EVENT,
      KNOWN_KEY_EVENT,
      KNOWN_JOIN_WORLD_EVENT,
      KNOWN_LEAVE_WORLD_EVENT,
      KNOWN_ATTACK_EVENT,
      KNOWN_RIGHT_CLICK_BLOCK_EVENT,
      KNOWN_ENTITY_REMOVED_EVENT,
      KNOWN_BLOCK_UPDATE_EVENT,
      KNOWN_BLOCK_CHANGED_EVENT,
      KNOWN_BLOCK_PLACED_EVENT,
      KNOWN_BLOCK_BROKEN_EVENT
   );
   public static final Set<String> KNOWN_BUILTIN_HOOKS = BuiltinScriptHooks.KNOWN_HOOKS;

   void renameSavedState(String oldFilename, String newFilename) {
      if (oldFilename != null && newFilename != null && !oldFilename.equals(newFilename)) {
         if (this.savedState.has(oldFilename)) {
            JsonElement previous = this.savedState.remove(oldFilename);
            if (!this.savedState.has(newFilename)) {
               this.savedState.add(newFilename, previous);
            }
         }

         this.saveState();
      }
   }

   private void dispatchScriptEvent(String name, Map<String, String> values) {
      ScriptEvent event = new ScriptEvent(name, values);

      for (ScriptManager.ScriptInstance instance : this.getScripts()) {
         if (instance.enabled) {
            for (Consumer listener : List.copyOf(instance.eventSubscriptions.getOrDefault(name, List.of()))) {
               if (!instance.enabled) {
                  break;
               }

               this.runScript(instance, () -> listener.accept(event));
            }
         }
      }
   }

   public static boolean shouldRetainScriptMining(boolean attacking) {
      DimasikClient client = DimasikClient.getInstance();
      if (client != null && client.getManagers() != null) {
         client.getManagers().getModules();
         Object var2 = null;
      }

      return ScriptBlockInteraction.shouldRetainMining(attacking);
   }

   private String sourceFingerprint() throws Exception {
      StringBuilder fingerprint = new StringBuilder();

      for (Path file : this.listSourceFiles()) {
         fingerprint.append(file.getFileName()).append(':').append(Files.size(file)).append(':').append(Files.getLastModifiedTime(file)).append(';');
      }

      return fingerprint.toString();
   }

   void dispatchClientEvent(String name, Supplier<ClientEvent> eventFactory, Consumer<ClientEvent> applyChanges) {
      if (!this.closed && !UnhookState.诶Б() && Minecraft.getInstance().isSameThread()) {
         if (!this.dispatchingClientEvents.add(name)) {
            ClientEvent event = eventFactory.get();

            try {
               if (event.cancellable()) {
                  event.cancel();
                  applyChanges.accept(event);
               }
            } catch (Throwable var20) {
               if (event != null) {
                  try {
                     event.close();
                  } catch (Throwable var18) {
                     var20.addSuppressed(var18);
                  }
               }

               throw var20;
            }

            if (event != null) {
               event.close();
            }
         } else {
            try {
               for (ScriptManager.ScriptInstance scriptInstance : this.getScripts()) {
                  if (scriptInstance.enabled) {
                     for (Consumer listener : List.copyOf(scriptInstance.clientEventSubscriptions.getOrDefault(name, List.of()))) {
                        if (!scriptInstance.enabled) {
                           break;
                        }

                        ClientEvent clientEvent = eventFactory.get();

                        try {
                           this.runScript(scriptInstance, () -> {
                              listener.accept(clientEvent);
                              if (scriptInstance.enabled && !this.closed && !UnhookState.诶Б()) {
                                 applyChanges.accept(clientEvent);
                              }
                           });
                        } catch (Throwable var19) {
                           if (clientEvent != null) {
                              try {
                                 clientEvent.close();
                              } catch (Throwable var17) {
                                 var19.addSuppressed(var17);
                              }
                           }

                           throw var19;
                        }

                        if (clientEvent != null) {
                           clientEvent.close();
                        }
                     }
                  }
               }
            } finally {
               this.dispatchingClientEvents.remove(name);
            }
         }
      }
   }

   private void scanForSourceChanges() {
      try {
         String fingerprint = this.sourceFingerprint();
         long nowNanos = System.nanoTime();
         if (!fingerprint.equals(this.observedSourceFingerprint)) {
            this.observedSourceFingerprint = fingerprint;
            this.sourceChangedAtNanos = nowNanos;
         } else if (!fingerprint.equals(this.loadedSourceFingerprint) && nowNanos - this.sourceChangedAtNanos > 700000000L) {
            Minecraft.getInstance().execute(this::reload);
         }
      } catch (Exception var4) {
         this.logs.append(WATCHER_LOG_SOURCE, WATCHER_LOG_LEVEL, var4.toString());
      }
   }

   public List<String> getCommandNames(String scriptId) {
      return List.copyOf(this.findScript(scriptId).commands.keySet());
   }

   @Override
   public void close() {
      if (!this.closed) {
         this.closed = true;
         HookBridge.install(null);

         for (ScriptManager.ScriptInstance scriptInstance : this.getScripts()) {
            if (scriptInstance.enabled) {
               this.runScript(scriptInstance, scriptInstance.script::deactivate);
            }

            this.releaseScriptResources(scriptInstance);
         }

         this.saveState();
         this.scripts.forEach(instanceToDisable -> instanceToDisable.enabled = false);
         this.clientEventBridge.close();
         this.studioClient.close();
         this.executor.shutdownNow();
         DimasikClient.getInstance().getEventBus().unregister(this);
      }
   }

   public static void onServerBlockUpdate(ClientLevel level, BlockPos position, BlockState state) {
      // Сбор изменений блоков нужен только включённым скриптам. Без них это работа на каждое
      // обновление блока от сервера: immutable(), снятие с кэша, Map.ofEntries из восьми строк
      // и копия состояния блока. В обычной игре без скриптов — чистые потери.
      if (instance != null && !instance.closed && !UnhookState.诶Б() && instance.hasEnabledScripts()) {
         ScriptBlockUpdates.onServerBlockUpdate(level, position, state);
      }
   }

   public static String getMcpUnavailableReason() {
      return "MCP отключён в восстановленной сборке: реализация сервера отсутствует";
   }

   public static ScriptManager getInstance() {
      return instance;
   }

   public void saveState() {
      try {
         for (ScriptManager.ScriptInstance scriptInstance : this.scripts) {
            if (scriptInstance.script != null) {
               JsonObject state = new JsonObject();
               state.addProperty(SAVE_ENABLED_KEY, scriptInstance.enabled);
               state.addProperty(SAVE_BIND_KEY, scriptInstance.keyCode);
               JsonObject settings = new JsonObject();
               scriptInstance.settings().forEach(setting -> settings.addProperty(setting.id(), setting.serialized()));
               state.add(SAVE_SETTINGS_KEY, settings);
               state.add(SAVE_STORAGE_KEY, this.gson.toJsonTree(scriptInstance.storage));
               this.savedState.add(scriptInstance.id, state);
            }
         }

         Path temporaryFile = this.sourceDirectory.resolve(STATE_TEMP_FILENAME);
         Files.writeString(temporaryFile, this.gson.toJson(this.savedState));
         Files.move(temporaryFile, this.sourceDirectory.resolve(STATE_TARGET_FILENAME), StandardCopyOption.REPLACE_EXISTING);
      } catch (Exception var5) {
         this.logs.append(STATE_SAVE_LOG_SOURCE, STATE_SAVE_LOG_LEVEL, var5.toString());
      }
   }

   public void markStateDirty() {
      this.stateDirty = true;
   }

   private void tick() {
      if (!this.closed) {
         ScriptBlockInteraction.expireMining();
         ScriptInventoryAccess.discardStaleContainer();
         ScriptBlockUpdates.syncWorld();
         long nowNanos = System.nanoTime();

         for (ScriptManager.ScriptInstance accessCheckedScript : this.getScripts()) {
            if (accessCheckedScript.enabled
               && (
                  !accessCheckedScript.marketOwner.isEmpty() && !accessCheckedScript.marketOwner.equals(StudioClient.currentProfile())
                     || accessCheckedScript.accessExpires > 0L && accessCheckedScript.accessExpires <= System.currentTimeMillis() / 1000L
               )) {
               this.runScript(accessCheckedScript, () -> {
               });
            }
         }

         if (nowNanos - this.lastSourceScanNanos > 1000000000L && !this.reloading) {
            this.lastSourceScanNanos = nowNanos;
            this.executor.execute(this::scanForSourceChanges);
         }

         if (this.stateDirty && nowNanos - this.lastStateSaveNanos > 1000000000L) {
            this.stateDirty = false;
            this.lastStateSaveNanos = nowNanos;
            this.saveState();
         }

         if (!UnhookState.诶Б()) {
            ClientLevel world = Minecraft.getInstance().level;
            if (world != this.previousWorld) {
               if (this.previousWorld != null) {
                  this.dispatchHook(WORLD_LEAVE_HOOK, this.previousDimension);
               }

               this.previousWorld = world;
               this.previousDimension = world == null ? "" : world.dimension().identifier().toString();
               if (world != null) {
                  this.dispatchHook(WORLD_JOIN_HOOK, this.previousDimension);
               }
            }

            boolean hasWorld = Minecraft.getInstance().level != null;
            if (hasWorld != this.worldPresent) {
               this.worldPresent = hasWorld;
               this.dispatchScriptEvent(hasWorld ? JOIN_WORLD_EVENT : LEAVE_WORLD_EVENT, Map.of());
            }

            int droppedBlockUpdates = ScriptBlockUpdates.drainEvents(this::dispatchNativeEvent);
            if (droppedBlockUpdates > 0) {
               this.logs.append(BLOCK_OVERFLOW_LOG_SOURCE, BLOCK_OVERFLOW_LOG_LEVEL, "Block event queue overflow: " + droppedBlockUpdates + " updates skipped");
            }

            for (ScriptManager.ScriptInstance scriptInstance : this.getScripts()) {
               if (scriptInstance.enabled) {
                  for (ScriptManager.AwaitTask awaitTask : List.copyOf(scriptInstance.awaitTasks)) {
                     if (scriptInstance.enabled && scriptInstance.awaitTasks.contains(awaitTask)) {
                        Runnable completion = awaitTask.world == Minecraft.getInstance().level && System.nanoTime() < awaitTask.deadline
                           ? awaitTask.poll.get()
                           : awaitTask.timeout;
                        if (completion != null) {
                           scriptInstance.awaitTasks.remove(awaitTask);
                           this.runScript(scriptInstance, completion);
                        }
                     }
                  }

                  if (scriptInstance.enabled) {
                     if (hasWorld) {
                        this.runScript(scriptInstance, scriptInstance.script::onTick);
                     }

                     List<ScriptManager.ScheduledTask> dueTasks = scriptInstance.scheduledTasks
                        .stream()
                        .filter(scheduledTask -> scheduledTask.due <= nowNanos)
                        .toList();
                     scriptInstance.scheduledTasks.removeAll(dueTasks);

                     for (ScriptManager.ScheduledTask dueTask : dueTasks) {
                        if (scriptInstance.enabled) {
                           this.runScript(scriptInstance, dueTask.body);
                        }
                     }
                  }
               }
            }

            if (hasWorld
               && this.scripts
                  .stream()
                  .anyMatch(tickSubscriber -> tickSubscriber.enabled && tickSubscriber.eventSubscriptions.containsKey(TICK_SUBSCRIPTION_NAME))) {
               this.dispatchScriptEvent(TICK_EVENT, this.hudSnapshot.snapshot());
            }
         }
      }
   }

   private void finishReload() {
      this.reloading = false;
      if (this.reloadQueued && !this.closed) {
         this.reloadQueued = false;
         this.reload();
      }
   }

   public static void onChunkUnloaded(ClientLevel level, int chunkX, int chunkZ) {
      ScriptBlockUpdates.onChunkUnloaded(level, chunkX, chunkZ);
   }

   private List<Path> listSourceFiles() throws Exception {
      List var2;
      try (Stream<Path> files = Files.list(this.sourceDirectory)) {
         var2 = files.filter(
               file -> (
                        ScriptSourceFiles.isJavaSourceName(file.getFileName().toString())
                           || MarketplaceScriptPackages.isPackageFilename(file.getFileName().toString())
                     )
                     && Files.isRegularFile(file, LinkOption.NOFOLLOW_LINKS)
            )
            .sorted()
            .limit(65L)
            .toList();
      }

      return var2;
   }

   public Path getSourceDirectory() {
      return this.sourceDirectory;
   }

   public boolean openScriptClickGui() {
      Minecraft minecraft = Minecraft.getInstance();
      if (!minecraft.isSameThread()) {
         throw new IllegalStateException(CLICK_GUI_THREAD_ERROR);
      } else if (!this.closed && this.openingGuiFor == null && !UnhookState.诶Б() && minecraft.player != null) {
         for (ScriptManager.ScriptInstance scriptInstance : this.getScripts().stream().sorted(Comparator.comparing(candidate -> candidate.id)).toList()) {
            if (scriptInstance.enabled) {
               this.openingGuiFor = scriptInstance;

               try {
                  for (Consumer listener : List.copyOf(scriptInstance.hookSubscriptions.getOrDefault(CLICK_GUI_HOOK, List.of()))) {
                     if (!scriptInstance.enabled) {
                        break;
                     }

                     Screen previousScreen = minecraft.gui.screen();
                     this.runScript(scriptInstance, () -> listener.accept(new Hook(List.of())));
                     if (scriptInstance.enabled
                        && minecraft.gui.screen() != previousScreen
                        && minecraft.gui.screen() instanceof ScriptGuiScreen scriptScreen
                        && scriptScreen.owns(scriptInstance)
                        && scriptScreen.replacesClickGui()) {
                        return true;
                     }
                  }
               } finally {
                  this.openingGuiFor = null;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private void dispatchNativeEvent(String name, Map<String, String> values) {
      if (!UnhookState.诶Б() && !this.dispatchingNativeEvent && Minecraft.getInstance().isSameThread()) {
         this.dispatchingNativeEvent = true;

         try {
            this.dispatchScriptEvent(name, values);
         } finally {
            this.dispatchingNativeEvent = false;
         }
      }
   }

   public ScriptManager.ScriptInstance findScript(String scriptId) {
      return this.scripts
         .stream()
         .filter(candidate -> candidate.id.equals(scriptId))
         .findFirst()
         .orElseThrow(() -> new IllegalArgumentException("Script not found: " + scriptId));
   }

   public void reload() {
      if (!this.closed) {
         if (this.reloading) {
            this.reloadQueued = true;
         } else if (this.sdkPath == null) {
            this.logs.append(SDK_LOG_SOURCE, SDK_LOG_LEVEL, Localization.translate(SDK_UNAVAILABLE_MESSAGE));
         } else {
            this.deletedDuringReload.clear();
            String profile = StudioClient.currentProfile();
            this.reloading = true;
            this.saveState();
            this.executor
               .execute(
                  () -> {
                     ArrayList compiledScripts = new ArrayList();
                     String fingerprint = "";

                     try {
                        fingerprint = this.sourceFingerprint();
                        List<Path> files = this.listSourceFiles();
                        if (files.size() > 64) {
                           throw new IllegalStateException(SCRIPT_COUNT_LIMIT_ERROR);
                        }

                        for (Path file : files) {
                           String filename = file.getFileName().toString();

                           try {
                              if (MarketplaceScriptPackages.isPackageFilename(filename)) {
                                 MarketplaceScriptPackages.ValidatedPackage verifiedPackage = MarketplaceScriptPackages.open(
                                    this.sourceDirectory, file, profile
                                 );
                                 compiledScripts.add(
                                    new ScriptManager.CompiledScript(
                                       filename,
                                       verifiedPackage.entry(),
                                       ScriptBytecodeSandbox.validateAndInstrument(verifiedPackage.classes()),
                                       List.of(),
                                       verifiedPackage.accessExpires(),
                                       verifiedPackage.recipient()
                                    )
                                 );
                              } else {
                                 RemoteScriptCompiler.CompileResult compileResult = RemoteScriptCompiler.compile(
                                    Map.of(filename, ScriptSourceFiles.readSource(file)), this.sdkPath.toString()
                                 );
                                 String entrypoint = compileResult.success() ? ScriptSourceFiles.findEntryPoint(filename, compileResult.classes()) : "";
                                 compiledScripts.add(
                                    new ScriptManager.CompiledScript(
                                       filename,
                                       entrypoint,
                                       compileResult.success() ? ScriptBytecodeSandbox.validateAndInstrument(compileResult.classes()) : Map.of(),
                                       compileResult.diagnostics(),
                                       0L,
                                       ""
                                    )
                                 );
                              }
                           } catch (Exception var10) {
                              LoggerFactory.getLogger(COMPILE_LOGGER_NAME)
                                 .error(
                                    COMPILE_FAILURE_LOG_FORMAT,
                                    new Object[]{filename, System.getProperty(JAVA_VERSION_PROPERTY), System.getProperty(JAVA_VENDOR_PROPERTY), var10}
                                 );
                              compiledScripts.add(new ScriptManager.CompiledScript(filename, "", Map.of(), List.of(var10.toString()), 0L, ""));
                           }
                        }
                     } catch (Exception var11) {
                        this.logs.append(COMPILE_LOG_SOURCE, COMPILE_LOG_LEVEL, var11.toString());
                        Minecraft.getInstance().execute(this::finishReload);
                        return;
                     }

                     String finalFingerprint = fingerprint;
                     Minecraft.getInstance().execute(() -> {
                        try {
                           if (!this.closed) {
                              this.installCompiledScripts(compiledScripts, finalFingerprint);
                           }
                        } finally {
                           this.finishReload();
                        }
                     });
                  }
               );
         }
      }
   }

   void runScript(ScriptManager.ScriptInstance scriptInstance, Runnable body) {
      try {
         if (!scriptInstance.marketOwner.isEmpty() && !scriptInstance.marketOwner.equals(StudioClient.currentProfile())) {
            throw new IllegalStateException(Localization.translate(OWNER_MISMATCH_MESSAGE));
         }

         if (scriptInstance.accessExpires > 0L && scriptInstance.accessExpires <= System.currentTimeMillis() / 1000L) {
            throw new IllegalStateException(Localization.translate(ACCESS_EXPIRED_MESSAGE));
         }

         ScriptContext.run(scriptInstance, body);
      } catch (Throwable var5) {
         scriptInstance.enabled = false;
         this.releaseScriptResources(scriptInstance);
         scriptInstance.error = var5.getClass().getSimpleName() + ": " + var5.getMessage();
         StringWriter stackTrace = new StringWriter();
         var5.printStackTrace(new PrintWriter(stackTrace));
         this.logs.append(scriptInstance.id, CALLBACK_ERROR_LEVEL, stackTrace.toString());
         LoggerFactory.getLogger(SCRIPT_LOGGER_NAME).error(SCRIPT_STOPPED_LOG_FORMAT, scriptInstance.id, var5);
         this.stateDirty = true;
      }
   }

   public Hook dispatchHook(String name, Object... arguments) {
      return !this.closed && !UnhookState.诶Б() ? this.builtinHooks.dispatch(name, arguments, hook -> {
         for (ScriptManager.ScriptInstance scriptInstance : this.getScripts()) {
            if (scriptInstance.enabled) {
               for (Consumer listener : List.copyOf(scriptInstance.hookSubscriptions.getOrDefault(name, List.of()))) {
                  if (!scriptInstance.enabled) {
                     break;
                  }

                  this.runScript(scriptInstance, () -> listener.accept(hook));
               }
            }
         }
      }) : new Hook(Arrays.asList(arguments));
   }

   public void executeCommand(String scriptId, String command, String arguments) {
      ScriptManager.ScriptInstance scriptInstance = this.findScript(scriptId);
      if (scriptInstance.enabled && !this.closed && !UnhookState.诶Б()) {
         Consumer<String> handler = scriptInstance.commands.get(command);
         if (handler == null) {
            throw new IllegalArgumentException("Unknown script command: " + command);
         } else if (arguments != null && arguments.length() <= 2048) {
            this.runScript(scriptInstance, () -> handler.accept(arguments));
         } else {
            throw new IllegalArgumentException(COMMAND_ARGUMENT_LIMIT_ERROR);
         }
      } else {
         throw new IllegalStateException(DISABLED_SCRIPT_ERROR);
      }
   }

   public long getRevision() {
      return this.revision;
   }

   public void toggle(ScriptManager.ScriptInstance scriptInstance) {
      this.setEnabled(scriptInstance, !scriptInstance.enabled);
   }

   void disableBeforeSourceChange(String filename) {
      for (ScriptManager.ScriptInstance scriptInstance : this.getScripts()) {
         if (scriptInstance.filename.equals(filename) && scriptInstance.enabled) {
            this.setEnabled(scriptInstance, false);
         }
      }

      JsonObject state = this.savedState.has(filename) ? this.savedState.getAsJsonObject(filename) : new JsonObject();
      state.addProperty(DISABLED_STATE_KEY, false);
      this.savedState.add(filename, state);
      this.saveState();
   }

   public void setEnabled(ScriptManager.ScriptInstance scriptInstance, boolean enabled) {
      if (scriptInstance.script != null && (!enabled || scriptInstance.error.isEmpty())) {
         if (scriptInstance.enabled != enabled) {
            Minecraft minecraft = Minecraft.getInstance();
            boolean restoreClickGui = !enabled
               && minecraft.gui.screen() instanceof ScriptGuiScreen scriptScreen
               && scriptScreen.owns(scriptInstance)
               && scriptScreen.replacesClickGui();
            scriptInstance.enabled = enabled;
            if (enabled) {
               this.runScript(scriptInstance, scriptInstance.script::activate);
            } else {
               this.runScript(scriptInstance, scriptInstance.script::deactivate);
               this.releaseScriptResources(scriptInstance);
            }

            if (restoreClickGui && minecraft.gui.screen() == null && !this.closed && !UnhookState.诶Б() && minecraft.player != null) {
               minecraft.gui.setScreen(DimasikClient.getInstance().getGuiScreens().getDropdown());
            }

            this.logs.append(scriptInstance.id, ENABLE_LOG_LEVEL, scriptInstance.status());
            this.saveState();
         }
      } else {
         throw new IllegalStateException(Localization.translate(SCRIPT_ERROR_MESSAGE));
      }
   }

   private static String truncate(String text, int maxLength) {
      return text == null ? "" : text.substring(0, Math.min(text.length(), maxLength));
   }

   public List<ScriptManager.ScriptInstance> getScripts() {
      return List.copyOf(this.scripts);
   }

   public boolean hasEnabledScripts() {
      for (ScriptManager.ScriptInstance scriptInstance : this.scripts) {
         if (scriptInstance.enabled) {
            return true;
         }
      }

      return false;
   }

   private void releaseScriptResources(ScriptManager.ScriptInstance scriptInstance) {
      Minecraft minecraft;
      boolean var10000;
      label26: {
         minecraft = Minecraft.getInstance();
         if (minecraft.gui.screen() instanceof ScriptGuiScreen scriptScreen && scriptScreen.owns(scriptInstance) && scriptScreen.replacesClickGui()) {
            var10000 = true;
            break label26;
         }

         var10000 = false;
      }

      boolean restoreClickGui = var10000;
      ScriptBlockInteraction.stopBreaking(scriptInstance);
      scriptInstance.commands.clear();
      scriptInstance.eventSubscriptions.clear();
      scriptInstance.clientEventSubscriptions.clear();
      scriptInstance.hookSubscriptions.clear();
      scriptInstance.scheduledTasks.clear();
      scriptInstance.awaitTasks.clear();
      scriptInstance.closeGui();
      scriptInstance.imageResources.close();
      if (restoreClickGui && this.openingGuiFor == null && !this.closed && !UnhookState.诶Б() && minecraft.player != null) {
         minecraft.gui.setScreen(DimasikClient.getInstance().getGuiScreens().getDropdown());
      }
   }

   public static void onContainerContentsReceived(int containerId) {
      if (Minecraft.getInstance().isSameThread()) {
         ScriptInventoryAccess.onContainerContentsReceived(containerId);
      }
   }

   private static Player playerView(net.minecraft.world.entity.player.Player player) {
      return player == null
         ? new Player(false, "", 0.0, 0.0, 0.0, 0.0F, 0.0F, 0.0F, false)
         : new Player(
            true,
            player.getName().getString(),
            player.getX(),
            player.getY(),
            player.getZ(),
            player.getYRot(),
            player.getXRot(),
            player.getHealth(),
            player.onGround()
         );
   }

   public void setScriptSetting(String scriptId, String settingId, String value) {
      this.findScript(scriptId).settings().stream().filter(setting -> setting.id().equals(settingId)).findFirst().orElseThrow().parse(value);
      this.saveState();
   }

   private void installCompiledScripts(List<ScriptManager.CompiledScript> compiledScripts, String fingerprint) {
      if (!this.deletedDuringReload.isEmpty()) {
         compiledScripts = compiledScripts.stream().filter(candidate -> !this.deletedDuringReload.contains(candidate.file)).toList();
         StringBuilder filteredFingerprint = new StringBuilder();

         for (String fingerprintEntry : fingerprint.split(FINGERPRINT_SEPARATOR)) {
            int separator = fingerprintEntry.indexOf(58);
            if (separator >= 0 && !this.deletedDuringReload.contains(fingerprintEntry.substring(0, separator))) {
               filteredFingerprint.append(fingerprintEntry).append(';');
            }
         }

         fingerprint = filteredFingerprint.toString();
      }

      for (ScriptManager.ScriptInstance previousScript : this.getScripts()) {
         if (previousScript.enabled) {
            this.runScript(previousScript, previousScript.script::deactivate);
         }

         this.releaseScriptResources(previousScript);
      }

      this.saveState();
      this.scripts.clear();

      for (ScriptManager.CompiledScript compiled : compiledScripts) {
         compiled.errors
            .forEach(diagnostic -> this.logs.append(compiled.file, compiled.classes.isEmpty() ? COMPILE_ERROR_LEVEL : COMPILE_INFO_LEVEL, diagnostic));
         ScriptManager.ScriptInstance scriptInstance = new ScriptManager.ScriptInstance(compiled.file, compiled.file);
         scriptInstance.accessExpires = compiled.accessExpires;
         scriptInstance.marketOwner = compiled.marketOwner;
         this.scripts.add(scriptInstance);
         if (compiled.classes.isEmpty()) {
            scriptInstance.error = compiled.errors.isEmpty()
               ? Localization.translate(NO_ENTRYPOINT_MESSAGE)
               : String.join(DIAGNOSTIC_SEPARATOR, compiled.errors);
         } else {
            try {
               String entrypoint = compiled.entry;
               Constructor constructor = ScriptSourceFiles.constructorOf(entrypoint, compiled.classes);
               String legacyId = compiled.file.substring(0, compiled.file.length() - 5) + ".jar/" + entrypoint;
               if (!this.savedState.has(scriptInstance.id) && this.savedState.has(legacyId)) {
                  this.savedState.add(scriptInstance.id, this.savedState.get(legacyId).deepCopy());
               }

               this.runScript(scriptInstance, () -> {
                  try {
                     scriptInstance.script = (Script)constructor.newInstance();
                     scriptInstance.displayName = truncate(scriptInstance.script.name(), 80);
                     scriptInstance.description = truncate(scriptInstance.script.description(), 300);
                  } catch (ReflectiveOperationException var3x) {
                     throw new IllegalStateException(SCRIPT_CONSTRUCTOR_ERROR, var3x);
                  }
               });
               this.restoreScriptState(scriptInstance);
            } catch (Throwable var9) {
               scriptInstance.error = var9.toString();
               this.logs.append(scriptInstance.id, SCRIPT_LOAD_ERROR_LEVEL, scriptInstance.error);
               this.releaseScriptResources(scriptInstance);
            }
         }
      }

      this.loadedSourceFingerprint = fingerprint;
      this.revision++;
      this.logs.append(SCRIPT_LOAD_LOG_SOURCE, SCRIPT_LOAD_LOG_LEVEL, Localization.translate(SCRIPTS_LOADED_MESSAGE_PREFIX) + this.scripts.size());
   }

   public ScriptManager() {
      instance = this;
      HookBridge.install(this::dispatchHook);

      try {
         Files.createDirectories(this.sourceDirectory);
         this.sdkPath = ScriptSdkResources.extract(this.sourceDirectory);
         Path stateFile = this.sourceDirectory.resolve(STATE_FILENAME);
         if (Files.exists(stateFile) && Files.size(stateFile) < 4000000L) {
            this.savedState = JsonParser.parseString(Files.readString(stateFile)).getAsJsonObject();
         }
      } catch (Exception var2) {
         this.logs.append(STATE_LOAD_LOG_SOURCE, STATE_LOAD_LOG_LEVEL, var2.toString());
      }

      this.logs.append("MCP", "warn", getMcpUnavailableReason());
      this.studioClient = new StudioClient(this);
      DimasikClient.getInstance().getEventBus().register(this);
      this.clientEventBridge.register();
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)var1x -> this.tick());
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var1x -> this.close());
      this.reload();
   }

   private void restoreScriptState(ScriptManager.ScriptInstance scriptInstance) {
      JsonObject state = this.savedState.has(scriptInstance.id) && this.savedState.get(scriptInstance.id).isJsonObject()
         ? this.savedState.getAsJsonObject(scriptInstance.id)
         : new JsonObject();

      try {
         if (state.has(BIND_PRESENT_KEY)) {
            scriptInstance.keyCode = state.get(BIND_VALUE_KEY).getAsInt();
         }

         if (state.has(SETTINGS_PRESENT_KEY)) {
            for (dimasik.script.api.Setting setting : scriptInstance.settings()) {
               if (state.getAsJsonObject(SETTINGS_OBJECT_KEY).has(setting.id())) {
                  try {
                     setting.parse(state.getAsJsonObject(SETTING_VALUE_OBJECT_KEY).get(setting.id()).getAsString());
                  } catch (Exception var6) {
                     this.logs.append(scriptInstance.id, SETTING_RESET_LOG_LEVEL, Localization.translate(SETTING_RESET_MESSAGE_PREFIX) + setting.id());
                  }
               }
            }
         }

         if (state.has(STORAGE_PRESENT_KEY)) {
            state.getAsJsonObject(STORAGE_VALUE_KEY)
               .entrySet()
               .stream()
               .limit(256L)
               .forEach(storageEntry -> scriptInstance.storage.put((String)storageEntry.getKey(), ((JsonElement)storageEntry.getValue()).getAsString()));
         }

         if (scriptInstance.script != null && scriptInstance.error.isEmpty() && state.has(ENABLED_PRESENT_KEY) && state.get(ENABLED_VALUE_KEY).getAsBoolean()) {
            scriptInstance.enabled = true;
            this.runScript(scriptInstance, scriptInstance.script::activate);
         }
      } catch (Exception var7) {
         this.logs.append(scriptInstance.id, STATE_RESTORE_LOG_LEVEL, Localization.translate(STATE_RESTORE_ERROR_PREFIX) + var7.getMessage());
      }
   }

   public boolean isReloading() {
      return this.reloading;
   }

   Hook dispatchGuiHook(ScriptManager.ScriptInstance scriptInstance, String name, Object... arguments) {
      Hook hook = new Hook(Arrays.asList(arguments));
      if (!this.closed && scriptInstance.enabled && !UnhookState.诶Б() && scriptInstance.guiOpen()) {
         for (Consumer listener : List.copyOf(scriptInstance.hookSubscriptions.getOrDefault(name, List.of()))) {
            if (!scriptInstance.enabled) {
               break;
            }

            this.runScript(scriptInstance, () -> listener.accept(hook));
         }

         return hook;
      } else {
         return hook;
      }
   }

   public void setServicesSuspended(boolean suspended) {
      if (!this.closed && this.servicesSuspended != suspended) {
         this.servicesSuspended = suspended;
         this.studioClient.setSuspended(suspended);
      }
   }

   public void deleteScript(ScriptManager.ScriptInstance scriptInstance) throws IOException {
      if (!Minecraft.getInstance().isSameThread()) {
         throw new IllegalStateException(Localization.translate(DELETE_ON_CLIENT_THREAD_MESSAGE));
      } else if (this.closed) {
         throw new IllegalStateException(Localization.translate(CLOSED_MANAGER_MESSAGE));
      } else if (!this.scripts.contains(scriptInstance)) {
         throw new IllegalStateException(Localization.translate(STALE_SCRIPT_SELECTION_MESSAGE));
      } else {
         Path file = MarketplaceScriptPackages.isPackageFilename(scriptInstance.filename)
            ? MarketplaceScriptPackages.resolve(this.sourceDirectory, scriptInstance.filename)
            : ScriptSourcePaths.resolve(scriptInstance.filename);
         if (Files.exists(file, LinkOption.NOFOLLOW_LINKS) && !Files.isRegularFile(file, LinkOption.NOFOLLOW_LINKS)) {
            throw new IOException(Localization.translate(NONREGULAR_SOURCE_MESSAGE) + scriptInstance.filename);
         } else {
            Files.deleteIfExists(file);
            if (this.reloading) {
               this.deletedDuringReload.add(scriptInstance.filename);
            }

            for (ScriptManager.ScriptInstance matchingScript : this.getScripts()) {
               if (matchingScript.filename.equals(scriptInstance.filename)) {
                  if (matchingScript.enabled && matchingScript.script != null) {
                     this.runScript(matchingScript, matchingScript.script::deactivate);
                  }

                  matchingScript.enabled = false;
                  this.releaseScriptResources(matchingScript);
               }
            }

            this.scripts.removeIf(candidate -> candidate.filename.equals(scriptInstance.filename));
            this.savedState.remove(scriptInstance.id);
            String legacyIdPrefix = scriptInstance.filename.substring(0, scriptInstance.filename.length() - 5) + ".jar/";
            this.savedState.keySet().removeIf(savedId -> savedId.startsWith(legacyIdPrefix));
            this.saveState();
            this.revision++;

            try {
               this.observedSourceFingerprint = this.loadedSourceFingerprint = this.sourceFingerprint();
               this.sourceChangedAtNanos = System.nanoTime();
            } catch (Exception var5) {
               this.logs.append(DELETE_WATCHER_LOG_SOURCE, DELETE_WATCHER_LOG_LEVEL, var5.toString());
            }

            this.logs.append(scriptInstance.id, DELETE_LOG_LEVEL, Localization.translate(DELETED_SCRIPT_MESSAGE_PREFIX) + scriptInstance.filename);
         }
      }
   }

   private static record AwaitTask(long id, long deadline, Object world, Supplier<Runnable> poll, Runnable timeout) {
   }

   private static record CompiledScript(String file, String entry, Map<String, byte[]> classes, List<String> errors, long accessExpires, String marketOwner) {
   }

   private static record ScheduledTask(long id, long due, Runnable body) {
   }

   public final class ScriptInstance implements ScriptHost {
      public final String id;
      public final String filename;
      public String displayName;
      public String description;
      public String error;
      public boolean enabled;
      private long accessExpires;
      private String marketOwner;
      public int keyCode;
      public Script script;
      private final Map<String, List<Consumer<ScriptEvent>>> eventSubscriptions;
      private final Map<String, List<Consumer<ClientEvent>>> clientEventSubscriptions;
      private final Map<String, List<Consumer<Hook>>> hookSubscriptions;
      private final Map<String, Consumer<String>> commands;
      private long lastMessageNanos;
      private final List<ScriptManager.ScheduledTask> scheduledTasks;
      private final List<ScriptManager.AwaitTask> awaitTasks;
      private final Map<String, String> storage;
      private long nextTaskId;
      private ScriptImageResources imageResources;
      DeferredScriptDraw2D drawingBatch;
      private static final String ERROR_STATUS = new String("Ошибка");
      private static final String ENABLED_STATUS = new String("Включён");
      private static final String DISABLED_STATUS = new String("Выключен");
      private static final String SUBSCRIPTION_LIMIT_ERROR = new String("Too many subscriptions");
      private static final String CLIENT_SUBSCRIPTION_LIMIT_ERROR = new String("At most 64 client-event subscriptions");
      private static final String HOOK_SUBSCRIPTION_LIMIT_ERROR = new String("At most 64 hook subscriptions");
      private static final long MAX_LISTED_PLAYERS = 256L;
      private static final String INVALID_CHAT_ERROR = new String("Chat text must be 1..256 characters without control characters");
      private static final String COMMAND_STRIP_PREFIX = new String("/");
      private static final String CHAT_COMMAND_PREFIX = new String("/");
      private static final String CLIENT_COMMAND_PREFIX = new String(".");
      private static final String USE_COMMAND_ERROR = new String("Use sendCommand for server commands");
      private static final long MESSAGE_INTERVAL_NANOS = 1000000000L;
      private static final String COMMAND_PHASE_ERROR = new String("Register commands in activate()");
      private static final String COMMAND_NAME_PATTERN = new String("[a-z][a-z0-9_-]{0,31}");
      private static final String INVALID_COMMAND_ERROR = new String("Invalid command name");
      private static final String COMMAND_LIMIT_ERROR = new String("Duplicate command or more than 32 commands");
      private static final String CONTAINER_TITLE_LIMIT_ERROR = new String("Container title is too long");
      private static final String UNLOADED_BLOCK_ERROR = new String("Watch a loaded block");
      private static final String WAIT_PHASE_ERROR = new String("Await while the script is enabled");
      private static final long MAX_WAIT_MILLIS = 60000L;
      private static final String INVALID_WAIT_TIMEOUT_ERROR = new String("Timeout must be 1..60000 ms");
      private static final String WAIT_LIMIT_ERROR = new String("At most 32 pending waits");
      private static final String WAIT_WORLD_REQUIRED_ERROR = new String("Join a world before waiting");
      private static final long WAIT_NANOS_PER_MILLI = 1000000L;
      private static final String TASK_LIMIT_ERROR = new String("Task limit exceeded");
      private static final long MAX_DELAY_MILLIS = 86400000L;
      private static final long DELAY_NANOS_PER_MILLI = 1000000L;
      private static final String STORAGE_LIMIT_ERROR = new String("Storage limit exceeded");
      private static final String BUILTIN_SCENE_RESOURCE = new String("builtin:script-scene");

      private boolean sendText(String text, boolean command) {
         if (text != null && !text.isBlank() && text.length() <= 256 && !text.chars().anyMatch(codePoint -> codePoint < 32 || codePoint == 127)) {
            if (command && text.startsWith(COMMAND_STRIP_PREFIX)) {
               text = text.substring(1);
            }

            if (!text.isBlank() && (command || !text.startsWith(CHAT_COMMAND_PREFIX) && !text.startsWith(CLIENT_COMMAND_PREFIX))) {
               LocalPlayer player = Minecraft.getInstance().player;
               long nowNanos = System.nanoTime();
               if (this.enabled && player != null && (this.lastMessageNanos == 0L || nowNanos - this.lastMessageNanos >= 1000000000L)) {
                  this.lastMessageNanos = nowNanos;
                  if (command) {
                     player.connection.sendCommand(text);
                  } else {
                     player.connection.sendChat(text);
                  }

                  return true;
               } else {
                  return false;
               }
            } else {
               throw new IllegalArgumentException(USE_COMMAND_ERROR);
            }
         } else {
            throw new IllegalArgumentException(INVALID_CHAT_ERROR);
         }
      }

      public List<Item> findContainerItems(int containerId, String itemType, boolean playerInventory) {
         return ScriptInventoryAccess.findContainerItems(containerId, itemType, playerInventory);
      }

      public boolean sendCommand(String command) {
         return this.sendText(command, true);
      }

      public boolean cancel(long taskId) {
         return this.scheduledTasks.removeIf(scheduledTask -> scheduledTask.id == taskId) | this.awaitTasks.removeIf(awaitTask -> awaitTask.id == taskId);
      }

      public ItemDetails itemDetails(int slot) {
         return ScriptInventoryAccess.itemDetails(slot);
      }

      public ContainerView container() {
         return ScriptInventoryAccess.containerView();
      }

      public boolean placeBlock(int x, int y, int z, boolean offHand) {
         return this.enabled && ScriptBlockInteraction.placeBlock(x, y, z, offHand);
      }

      public Player player() {
         return ScriptManager.playerView(Minecraft.getInstance().player);
      }

      public boolean selectSlot(int slot) {
         return ScriptGameAccess.selectSlot(slot);
      }

      public void saveClientSettings() {
         DimasikClient.getInstance().getManagers().getConfigs().getModules().save();
      }

      public void chat(String text) {
         if (text != null) {
            ChatMessages.show("[" + this.displayName + "] " + text.substring(0, Math.min(text.length(), 1024)));
         }
      }

      public ServerInfo serverInfo() {
         return ScriptGameAccess.serverInfo();
      }

      public int countItems(String query) {
         return ScriptInventoryAccess.countItems(query);
      }

      public void image(String resource, float x, float y, float width, float height, float radius, int color) {
         Runnable drawImage = () -> {
            if (BUILTIN_SCENE_RESOURCE.equals(resource)) {
               if (Minecraft.getInstance().gui.screen() instanceof ScriptGuiScreen screen && screen.owns(this)) {
                  screen.drawScene(x, y, width, height, color);
               }
            } else {
               this.imageResources.draw(resource, x, y, width, height, radius, color);
            }
         };
         if (this.drawingBatch != null) {
            this.drawingBatch.image(drawImage);
         } else {
            drawImage.run();
         }
      }

      public void clientEvent(String name, Consumer<ClientEvent> listener) {
         if (!ScriptClientEventBridge.KNOWN_HOOKS.contains(name)) {
            throw new IllegalArgumentException("Unknown client event: " + name);
         } else if (this.clientEventSubscriptions.values().stream().mapToInt(List::size).sum() >= 64) {
            throw new IllegalArgumentException(CLIENT_SUBSCRIPTION_LIMIT_ERROR);
         } else {
            this.clientEventSubscriptions.computeIfAbsent(name, ignoredName -> new ArrayList<>()).add(Objects.requireNonNull(listener));
         }
      }

      public boolean unregisterCommand(String name) {
         return this.commands.remove(name) != null;
      }

      public boolean closeContainer(int containerId) {
         return this.enabled && ScriptInventoryAccess.closeContainer(containerId);
      }

      public void registerCommand(String name, Consumer<String> handler) {
         if (!this.enabled || ScriptManager.this.closed) {
            throw new IllegalStateException(COMMAND_PHASE_ERROR);
         } else if (name != null && name.matches(COMMAND_NAME_PATTERN)) {
            if (!this.commands.containsKey(name) && this.commands.size() < 32) {
               this.commands.put(name, Objects.requireNonNull(handler));
            } else {
               throw new IllegalArgumentException(COMMAND_LIMIT_ERROR);
            }
         } else {
            throw new IllegalArgumentException(INVALID_COMMAND_ERROR);
         }
      }

      public boolean look(float yaw, float pitch) {
         return ScriptGameAccess.look(yaw, pitch);
      }

      public int bestTool(int x, int y, int z, boolean hotbarOnly) {
         return ScriptInventoryAccess.bestTool(x, y, z, hotbarOnly);
      }

      public List<Entity> entities() {
         return ScriptGameAccess.entities();
      }

      private long await(long timeoutMillis, Supplier<Runnable> poll, Runnable onTimeout) {
         if (!this.enabled || ScriptManager.this.closed) {
            throw new IllegalStateException(WAIT_PHASE_ERROR);
         } else if (timeoutMillis >= 1L && timeoutMillis <= 60000L) {
            if (this.awaitTasks.size() >= 32) {
               throw new IllegalStateException(WAIT_LIMIT_ERROR);
            } else {
               ClientLevel world = Minecraft.getInstance().level;
               if (world == null) {
                  throw new IllegalStateException(WAIT_WORLD_REQUIRED_ERROR);
               } else {
                  long taskId = ++this.nextTaskId;
                  this.awaitTasks
                     .add(new ScriptManager.AwaitTask(taskId, System.nanoTime() + timeoutMillis * 1000000L, world, poll, Objects.requireNonNull(onTimeout)));
                  return taskId;
               }
            }
         } else {
            throw new IllegalArgumentException(INVALID_WAIT_TIMEOUT_ERROR);
         }
      }

      public List<Player> players() {
         ClientLevel world = Minecraft.getInstance().level;
         return world == null ? List.of() : world.players().stream().limit(256L).map(ScriptManager::playerView).toList();
      }

      public int transferItems(int containerId, int sourceSlot, int targetSlot, int count) {
         return this.enabled ? ScriptInventoryAccess.transferItems(containerId, sourceSlot, targetSlot, count) : 0;
      }

      public List<Item> inventory() {
         return ScriptGameAccess.inventory();
      }

      public boolean breakBlock(int x, int y, int z, String face) {
         return this.enabled && ScriptBlockInteraction.breakBlock(this, x, y, z, face);
      }

      public void subscribe(String name, Consumer<ScriptEvent> listener) {
         if (!ScriptManager.KNOWN_SCRIPT_EVENTS.contains(name)) {
            throw new IllegalArgumentException("Unknown event: " + name);
         } else if (this.eventSubscriptions.values().stream().mapToInt(List::size).sum() >= 64) {
            throw new IllegalArgumentException(SUBSCRIPTION_LIMIT_ERROR);
         } else {
            this.eventSubscriptions.computeIfAbsent(name, ignoredName -> new ArrayList<>()).add(Objects.requireNonNull(listener));
         }
      }

      public List<ModuleOption> moduleOptions(String module) {
         return ScriptModuleAccess.moduleOptions(module);
      }

      public boolean visibleBlock(int x, int y, int z) {
         return ScriptBlockInteraction.visibleBlock(x, y, z);
      }

      public boolean sendChat(String text) {
         return this.sendText(text, false);
      }

      public BlockTarget targetBlock(double range, boolean includeFluids) {
         return ScriptBlockInteraction.targetBlock(range, includeFluids);
      }

      public boolean useItem(boolean offHand) {
         return ScriptGameAccess.useItem(offHand);
      }

      public boolean selectBestTool(int x, int y, int z) {
         return this.enabled && ScriptInventoryAccess.selectBestTool(x, y, z);
      }

      public void log(String level, String message) {
         ScriptManager.this.logs.append(this.id, level, message);
      }

      ScriptInstance(String id, String filename) {
         Objects.requireNonNull(ScriptManager.this);
         super();
         this.description = "";
         this.error = "";
         this.marketOwner = "";
         this.keyCode = -1;
         this.eventSubscriptions = new HashMap<>();
         this.clientEventSubscriptions = new HashMap<>();
         this.hookSubscriptions = new HashMap<>();
         this.commands = new LinkedHashMap<>();
         this.scheduledTasks = new ArrayList<>();
         this.awaitTasks = new ArrayList<>();
         this.storage = new LinkedHashMap<>();
         this.imageResources = new ScriptImageResources(Map.of());
         this.id = id;
         this.filename = filename;
         this.displayName = id;
      }

      public String status() {
         return !this.error.isEmpty()
            ? Localization.translate(ERROR_STATUS)
            : (this.enabled ? Localization.translate(ENABLED_STATUS) : Localization.translate(DISABLED_STATUS));
      }

      public PlayerStatus playerStatus() {
         return ScriptGameAccess.playerStatus();
      }

      public ItemCooldown itemCooldown(String item) {
         return ScriptGameAccess.itemCooldown(item);
      }

      public Block block(int x, int y, int z) {
         return ScriptGameAccess.blockView(x, y, z);
      }

      public boolean useBlock(int x, int y, int z, String face, boolean offHand) {
         return this.enabled && ScriptBlockInteraction.useBlock(x, y, z, face, offHand);
      }

      public boolean attack(int entityId) {
         return ScriptGameAccess.attack(entityId);
      }

      public String load(String key, String fallback) {
         return this.storage.getOrDefault(key, fallback);
      }

      public void hook(String name, Consumer<Hook> listener) {
         if (!ScriptManager.KNOWN_BUILTIN_HOOKS.contains(name)) {
            throw new IllegalArgumentException("Unknown built-in hook: " + name);
         } else if (this.hookSubscriptions.values().stream().mapToInt(List::size).sum() >= 64) {
            throw new IllegalArgumentException(HOOK_SUBSCRIPTION_LIMIT_ERROR);
         } else {
            this.hookSubscriptions.computeIfAbsent(name, ignoredName -> new ArrayList<>()).add(Objects.requireNonNull(listener));
         }
      }

      public void moduleOption(String module, String option, String value) {
         ScriptModuleAccess.setModuleOption(module, option, value);
      }

      public String resource(String name) {
         return this.imageResources.readText(name);
      }

      public List<Item> findItems(String query) {
         return ScriptInventoryAccess.findItems(query);
      }

      public World world() {
         return ScriptGameAccess.worldView();
      }

      public void stopBreaking() {
         ScriptBlockInteraction.stopBreaking(this);
      }

      public void save(String key, String value) {
         if (key != null && key.length() <= 100 && value != null && value.length() <= 4096 && (this.storage.containsKey(key) || this.storage.size() < 256)) {
            if (!Objects.equals(this.storage.put(key, value), value)) {
               ScriptManager.this.stateDirty = true;
            }
         } else {
            throw new IllegalArgumentException(STORAGE_LIMIT_ERROR);
         }
      }

      public boolean guiOpen() {
         if (Minecraft.getInstance().gui.screen() instanceof ScriptGuiScreen screen && screen.owns(this)) {
            return true;
         }

         return false;
      }

      public List<dimasik.script.api.Setting<?>> settings() {
         return this.script == null ? List.of() : this.script.settings();
      }

      public List<ClientModule> clientModules() {
         return ScriptModuleAccess.clientModules();
      }

      public List<ScoreboardObjective> scoreboard() {
         return ScriptGameAccess.scoreboard();
      }

      public void moduleEnabled(String module, boolean enabled) {
         ScriptModuleAccess.setModuleEnabled(module, enabled);
      }

      public void openGui() {
         Minecraft minecraft = Minecraft.getInstance();
         if (this.enabled
            && !ScriptManager.this.closed
            && !UnhookState.诶Б()
            && minecraft.player != null
            && (ScriptManager.this.openingGuiFor == this || minecraft.gui.screen() == null)) {
            minecraft.gui.setScreen(new ScriptGuiScreen(ScriptManager.this, this, ScriptManager.this.openingGuiFor == this));
         }
      }

      public EntityDetails entityDetails(int entityId) {
         return ScriptGameAccess.entityDetails(entityId);
      }

      public long awaitBlock(int x, int y, int z, String query, long timeoutMillis, Consumer<Block> onMatch, Runnable onTimeout) {
         ScriptInventoryAccess.validateNamespacedId(query);
         Objects.requireNonNull(onMatch);
         if (!ScriptGameAccess.blockView(x, y, z).loaded()) {
            throw new IllegalArgumentException(UNLOADED_BLOCK_ERROR);
         } else {
            long baselineRevision = ScriptBlockUpdates.getRevision();
            return this.await(timeoutMillis, () -> {
               Block matchedBlock = ScriptBlockUpdates.findUpdatedBlock(x, y, z, query, baselineRevision);
               return matchedBlock == null ? null : () -> onMatch.accept(matchedBlock);
            }, onTimeout);
         }
      }

      public long after(long delayMillis, Runnable body) {
         if (this.scheduledTasks.size() >= 128) {
            throw new IllegalStateException(TASK_LIMIT_ERROR);
         } else {
            long taskId = ++this.nextTaskId;
            this.scheduledTasks
               .add(
                  new ScriptManager.ScheduledTask(taskId, System.nanoTime() + Math.clamp(delayMillis, 0L, 86400000L) * 1000000L, Objects.requireNonNull(body))
               );
            return taskId;
         }
      }

      public boolean clickSlot(int containerId, int slot, int button, String action) {
         return this.enabled && ScriptInventoryAccess.clickSlot(containerId, slot, button, action);
      }

      public void jump() {
         LocalPlayer player = Minecraft.getInstance().player;
         if (player != null && player.onGround()) {
            player.jumpFromGround();
         }
      }

      public void closeGui() {
         if (this.guiOpen()) {
            Minecraft.getInstance().gui.setScreen(null);
         }
      }

      public List<Block> findBlocks(String query, int radius, int limit) {
         return ScriptBlockInteraction.findBlocks(query, radius, limit);
      }

      public long awaitContainer(String title, long timeoutMillis, Consumer<ContainerView> onMatch, Runnable onTimeout) {
         Objects.requireNonNull(title);
         Objects.requireNonNull(onMatch);
         if (title.length() > 256) {
            throw new IllegalArgumentException(CONTAINER_TITLE_LIMIT_ERROR);
         } else {
            return this.await(timeoutMillis, () -> {
               ContainerView matchedContainer = ScriptInventoryAccess.findObservedContainer(title);
               return matchedContainer == null ? null : () -> onMatch.accept(matchedContainer);
            }, onTimeout);
         }
      }
   }
}
