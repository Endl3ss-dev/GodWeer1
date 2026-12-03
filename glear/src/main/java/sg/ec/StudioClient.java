package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import io.netty.channel.Channel;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Util;
import offline.safety.LocalIdentity;
import offline.safety.OptionalProfile;

public final class StudioClient implements AutoCloseable {
   public static final String BASE_URL = "https://scripts.dimasapi.tech";
   private static StudioClient instance;
   private final ScriptManager manager;
   private final ExecutorService executor = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1x = new Thread(var0, EXECUTOR_THREAD_NAME);
      var1x.setDaemon(true);
      return var1x;
   });
   private Channel channel;
   private boolean pairingHandlerReady;
   private boolean pollInFlight;
   private boolean closed;
   private boolean sessionRestoreAttempted;
   private boolean suspended;
   private String pendingPairRequest = "";
   private String sessionToken = "";
   private String profileIdentity = "";
   private String sessionProfile = "";
   private String statusMessage;
   private long pairRequestedAtMillis;
   private long nextPollAtMillis;
   private long sessionExpiresSeconds;
   private long generation;
   private final List<JsonObject> pendingAcknowledgements;
   private static final String LOGIN_REQUIRED_MESSAGE = new String("Вход на сайте не выполнен");
   private static final String SCRIPTS_PAGE_URL = new String("https://scripts.dimasapi.tech/#scripts");
   private static final String CONFIGS_PAGE_URL = new String("https://scripts.dimasapi.tech/#configs");
   private static final String PAIR_CODE_PATTERN = new String("[A-Za-z2-9]{8}");
   private static final String INVALID_PAIR_CODE_MESSAGE = new String("Код входа: 8 символов с сайта");
   private static final String IRC_NOT_CONNECTED_MESSAGE = new String("Дождитесь соединения с сервером Dimasik");
   private static final String PAIR_PENDING_MESSAGE = new String("Подтверждение уже отправлено");
   private static final String PROFILE_UNAVAILABLE_MESSAGE = new String("Профиль Dimasik ещё не загружен");
   private static final String PROFILE_INCOMPLETE_MESSAGE = new String("Профиль Dimasik заполнен не полностью");
   private static final String PAIR_VERSION_KEY = new String("v");
   private static final String PAIR_ACTION_KEY = new String("action");
   private static final String PAIR_ACTION = new String("pair");
   private static final String PAIR_REQUEST_KEY = new String("request");
   private static final String PAIR_CODE_KEY = new String("code");
   private static final String PROFILE_UID_KEY = new String("uid");
   private static final String PROFILE_NAME_KEY = new String("name");
   private static final String PROFILE_ROLE_KEY = new String("role");
   private static final String PAIR_PROFILE_KEY = new String("profile");
   private static final String PAIRING_MESSAGE = new String("Подтверждаем вход на scripts.dimasapi.tech…");
   private static final String LOGOUT_LOG_SOURCE = new String("studio");
   private static final String LOGOUT_LOG_LEVEL = new String("warn");
   private static final String DISCONNECTED_MESSAGE = new String("Синхронизация отключена");
   private static final String RESTORING_SESSION_MESSAGE = new String("Восстанавливаем связь с сайтом…");
   private static final String INVALID_SOURCE_NAME_MESSAGE = new String("Укажите имя .java-файла");
   private static final long SCRIPT_UPLOAD_MILLIS_PER_SECOND = 1000L;
   private static final String SCRIPT_UPLOAD_LOGIN_REQUIRED_MESSAGE = new String("Сначала выполните .script login с кодом сайта");
   private static final long CONFIG_UPLOAD_MILLIS_PER_SECOND = 1000L;
   private static final String CONFIG_UPLOAD_LOGIN_REQUIRED_MESSAGE = new String("Сначала выполните .script login с кодом сайта");
   private static final String REPLY_REQUEST_KEY = new String("request");
   private static final String REPLY_ERROR_PRESENT_KEY = new String("error");
   private static final String REPLY_ERROR_VALUE_KEY = new String("error");
   private static final String REPLY_TOKEN_KEY = new String("clientToken");
   private static final String REPLY_EXPIRY_KEY = new String("expires");
   private static final String TOKEN_PATTERN = new String("[A-Za-z0-9_-]{40,100}");
   private static final long PAIR_REPLY_MILLIS_PER_SECOND = 1000L;
   private static final String SESSION_SAVE_LOG_SOURCE = new String("studio");
   private static final String SESSION_SAVE_LOG_LEVEL = new String("warn");
   private static final String CONNECTED_HELP_MESSAGE = new String("Сайт подключён. Отправленные скрипты появятся во вкладке «Скрипты».");
   private static final String INVALID_PAIR_REPLY_MESSAGE = new String("Некорректный ответ сервера входа");
   private static final String WAITING_IRC_MESSAGE = new String("Ожидаем соединения с сервером Dimasik…");
   private static final long PAIR_TIMEOUT_MILLIS = 15000L;
   private static final String PAIR_TIMEOUT_MESSAGE = new String("Сервер входа не ответил. На сервере сессий нужен обработчик Dimasik Scripts.");
   private static final long POLL_MILLIS_PER_SECOND = 1000L;
   private static final String EXPIRED_SESSION_MESSAGE = new String("Сессия сайта истекла. Подтвердите новый код.");
   private static final long POLL_INTERVAL_MILLIS = 5000L;
   private static final long MAX_REPORTED_SCRIPTS = 64L;
   private static final String STATE_SCRIPTS_KEY = new String("scripts");
   private static final String STATE_CONFIGS_KEY = new String("configs");
   private static final String SYNC_STATE_KEY = new String("state");
   private static final String SYNC_ACK_KEY = new String("ack");
   private static final String HTTP_METHOD = new String("POST");
   private static final String AUTHORIZATION_HEADER = new String("Authorization");
   private static final String CONTENT_TYPE_HEADER = new String("Content-Type");
   private static final String JSON_CONTENT_TYPE = new String("application/json; charset=utf-8");
   private static final int RESPONSE_READ_LIMIT = 9437185;
   private static final int MAX_RESPONSE_BYTES = 9437184;
   private static final String RESPONSE_TOO_LARGE_MESSAGE = new String("Ответ сайта слишком большой");
   private static final String MARKET_PROTOCOL_KEY = new String("marketProtocol");
   private static final String MARKET_PUBLIC_KEY_KEY = new String("marketKey");
   private static final String SYNC_ENDPOINT = new String("sync");
   private static final long RETRY_DELAY_MILLIS = 30000L;
   private static final String SYNC_LOGIN_REQUIRED_MESSAGE = new String("Повторите вход через сайт");
   private static final String SYNC_RETRY_MESSAGE = new String("Синхронизация недоступна. Повтор через 30 секунд.");
   private static final String SYNC_LOG_SOURCE = new String("studio");
   private static final String SYNC_LOG_LEVEL = new String("warn");
   private static final String DELIVERY_ITEMS_KEY = new String("items");
   private static final String TOO_MANY_DELIVERIES_MESSAGE = new String("Слишком много доставок в ответе");
   private static final String DELIVERY_KIND_PRESENT_KEY = new String("kind");
   private static final String DELIVERY_KIND_VALUE_KEY = new String("kind");
   private static final String DEFAULT_DELIVERY_KIND = new String("script");
   private static final String DELIVERY_FILENAME_KEY = new String("filename");
   private static final String CONFIG_DELIVERY_KIND = new String("config");
   private static final String RENAME_DELIVERY_KIND = new String("rename");
   private static final String RENAME_FROM_PRESENT_KEY = new String("renamedFrom");
   private static final String RENAME_TO_PRESENT_KEY = new String("renamedTo");
   private static final String RENAME_FROM_VALUE_KEY = new String("renamedFrom");
   private static final String RENAME_TO_VALUE_KEY = new String("renamedTo");
   private static final String PACKAGE_FORMAT_PRESENT_KEY = new String("format");
   private static final String INSTALL_FROM_PRESENT_KEY = new String("renamedFrom");
   private static final String INSTALL_TO_PRESENT_KEY = new String("renamedTo");
   private static final String INSTALL_FROM_VALUE_KEY = new String("renamedFrom");
   private static final String INSTALL_TO_VALUE_KEY = new String("renamedTo");
   private static final String ERROR_DELIVERY_ID_KEY = new String("id");
   private static final String ERROR_STATE = new String("error");
   private static final String ERROR_CONFIG_KIND = new String("config");
   private static final String CONFIG_INSTALL_ERROR_PREFIX = new String("Не удалось установить CFG: ");
   private static final String SCRIPT_INSTALL_ERROR_PREFIX = new String("Не удалось установить скрипт: ");
   private static final String DELIVERY_LOG_SOURCE = new String("studio");
   private static final String DELIVERY_STATE_KEY = new String("state");
   private static final String DELIVERY_APPLIED_STATE = new String("applied");
   private static final String DELIVERY_INFO_LEVEL = new String("info");
   private static final String DELIVERY_WARNING_LEVEL = new String("warn");
   private static final String DELIVERY_DETAIL_KEY = new String("detail");
   private static final String NO_RELOAD_CONFIG_KIND = new String("config");
   private static final String RELOAD_STATE_KEY = new String("state");
   private static final String RELOAD_APPLIED_STATE = new String("applied");
   private static final String CONNECTED_MESSAGE = new String("Сайт подключён");
   private static final String INVALID_DELIVERY_MESSAGE = new String("Некорректная доставка с сайта");
   private static final String SCRIPT_STATE_FILENAME_KEY = new String("filename");
   private static final String SCRIPT_STATE_STATUS_KEY = new String("status");
   private static final String CONFIG_UPLOAD_FILENAME_KEY = new String("filename");
   private static final String CONFIG_UPLOAD_TITLE_KEY = new String("title");
   private static final String CONFIG_UPLOAD_DESCRIPTION_KEY = new String("description");
   private static final String CONFIG_UPLOAD_CATEGORY_KEY = new String("category");
   private static final String CONFIG_UPLOAD_CATEGORY = new String("other");
   private static final String CONFIG_UPLOAD_SOURCE_KEY = new String("source");
   private static final String CONFIG_UPLOAD_ENDPOINT = new String("config/upload");
   private static final String CONFIG_UPLOAD_REVISION_KEY = new String("revision");
   private static final String SCRIPT_UPLOAD_FILENAME_KEY = new String("filename");
   private static final String SCRIPT_UPLOAD_TITLE_KEY = new String("title");
   private static final String SCRIPT_UPLOAD_DESCRIPTION_KEY = new String("description");
   private static final String SCRIPT_UPLOAD_CATEGORY_KEY = new String("category");
   private static final String SCRIPT_UPLOAD_CATEGORY = new String("utility");
   private static final String SCRIPT_UPLOAD_SOURCE_KEY = new String("source");
   private static final String SCRIPT_UPLOAD_ENDPOINT = new String("upload");
   private static final String UPLOAD_CONFLICT_MESSAGE = new String("На сайте уже есть файл с таким именем. Откройте его в редакторе.");
   private static final String SCRIPT_UPLOAD_ERROR_MESSAGE = new String("Не удалось отправить файл на сайт");
   private static final String UPLOAD_LINK_LOG_SOURCE = new String("studio");
   private static final String UPLOAD_LINK_LOG_LEVEL = new String("warn");
   private static final String UPLOAD_LINK_ERROR_MESSAGE = new String("Черновик загружен, но локальный файл не удалось связать с сайтом");
   private static final long RESTORE_MILLIS_PER_SECOND = 1000L;
   private static final String RESTORE_LOGIN_REQUIRED_MESSAGE = new String("Повторите вход через сайт");
   private static final String RESTORE_LOG_SOURCE = new String("studio");
   private static final String RESTORE_LOG_LEVEL = new String("warn");
   private static final String RESTORE_LOGIN_PROMPT_MESSAGE = new String("Вход на сайте не выполнен. Подтвердите код из браузера.");
   private static final String PAIR_SEND_FAILED_MESSAGE = new String("Не удалось отправить код входа");
   private static final String EXECUTOR_THREAD_NAME = new String("Dimasik Scripts sync");

   public void uploadConfig(String name) {
      if (!this.sessionToken.isEmpty() && this.sessionExpiresSeconds > System.currentTimeMillis() / 1000L) {
         String filename = StudioConfigFiles.normalizeName(name);
         String token = this.sessionToken;
         long requestGeneration = this.generation;
         this.executor.execute(() -> {
            try {
               String source = StudioConfigFiles.read(filename);
               JsonObject request = new JsonObject();
               request.addProperty(CONFIG_UPLOAD_FILENAME_KEY, filename);
               request.addProperty(CONFIG_UPLOAD_TITLE_KEY, filename.substring(0, filename.length() - 5));
               request.addProperty(CONFIG_UPLOAD_DESCRIPTION_KEY, "");
               request.addProperty(CONFIG_UPLOAD_CATEGORY_KEY, CONFIG_UPLOAD_CATEGORY);
               request.addProperty(CONFIG_UPLOAD_SOURCE_KEY, source);
               JsonObject response = post(CONFIG_UPLOAD_ENDPOINT, token, request);
               Minecraft.getInstance().execute(() -> {
                  if (!this.closed && this.generation == requestGeneration) {
                     this.showStatus(filename + " сохранён в CloudCFG, версия " + response.get(CONFIG_UPLOAD_REVISION_KEY).getAsInt());
                  }
               });
            } catch (Exception var8) {
               Minecraft.getInstance().execute(() -> {
                  if (!this.closed && this.generation == requestGeneration) {
                     this.showStatus("Не удалось отправить CFG: " + var8.getMessage());
                  }
               });
            }
         });
      } else {
         throw new IllegalStateException(CONFIG_UPLOAD_LOGIN_REQUIRED_MESSAGE);
      }
   }

   public void setSuspended(boolean suspended) {
      if (!this.closed && this.suspended != suspended) {
         this.suspended = suspended;
         this.generation++;
         this.pollInFlight = false;
         this.pendingPairRequest = "";
         this.channel = null;
         this.pairingHandlerReady = false;
         if (!this.suspended) {
            this.sessionRestoreAttempted = false;
            this.nextPollAtMillis = 0L;
         }
      }
   }

   public void pair(String code) {
      if (!code.matches(PAIR_CODE_PATTERN)) {
         throw new IllegalArgumentException(INVALID_PAIR_CODE_MESSAGE);
      } else if (this.channel == null || !this.channel.isActive() || !this.pairingHandlerReady || !IrcConnection.method_34__C_6xA1ET4pUwJEn90p_1dy01uj().е7()) {
         throw new IllegalStateException(IRC_NOT_CONNECTED_MESSAGE);
      } else if (!this.pendingPairRequest.isEmpty()) {
         throw new IllegalStateException(PAIR_PENDING_MESSAGE);
      } else if (OptionalProfile.get() != null && LocalIdentity.model() != null) {
         LocalIdentity.Profile profile = LocalIdentity.model();
         if (profile.getName() != null && profile.getRole() != null) {
            this.generation++;
            this.pollInFlight = false;
            this.sessionRestoreAttempted = true;
            JsonObject request = new JsonObject();
            this.pendingPairRequest = UUID.randomUUID().toString();
            this.pairRequestedAtMillis = System.currentTimeMillis();
            request.addProperty(PAIR_VERSION_KEY, 1);
            request.addProperty(PAIR_ACTION_KEY, PAIR_ACTION);
            request.addProperty(PAIR_REQUEST_KEY, this.pendingPairRequest);
            request.addProperty(PAIR_CODE_KEY, code.toUpperCase(Locale.ROOT));
            JsonObject profileJson = new JsonObject();
            profileJson.addProperty(PROFILE_UID_KEY, String.valueOf(profile.getUserIdentifier()));
            profileJson.addProperty(PROFILE_NAME_KEY, profile.getName());
            profileJson.addProperty(PROFILE_ROLE_KEY, profile.getRole().name());
            request.add(PAIR_PROFILE_KEY, profileJson);
            String requestId = this.pendingPairRequest;
            this.channel.writeAndFlush(new StudioClient.PairingPacket(request.toString(), null)).addListener(future -> {
               if (!future.isSuccess()) {
                  Minecraft.getInstance().execute(() -> {
                     if (this.pendingPairRequest.equals(requestId)) {
                        this.pendingPairRequest = "";
                        this.showStatus(PAIR_SEND_FAILED_MESSAGE);
                     }
                  });
               }
            });
            this.showStatus(PAIRING_MESSAGE);
         } else {
            throw new IllegalStateException(PROFILE_INCOMPLETE_MESSAGE);
         }
      } else {
         throw new IllegalStateException(PROFILE_UNAVAILABLE_MESSAGE);
      }
   }

   public void logout() {
      String profile = this.sessionProfile.isEmpty() ? currentProfile() : this.sessionProfile;

      try {
         if (!profile.isEmpty()) {
            StudioSessionStore.delete(this.manager.getSourceDirectory(), profile);
         }
      } catch (Exception var3) {
         this.manager.logs.append(LOGOUT_LOG_SOURCE, LOGOUT_LOG_LEVEL, "Не удалось удалить сохранённую сессию: " + var3.getClass().getSimpleName());
      }

      this.resetSession();
      this.sessionRestoreAttempted = true;
      this.statusMessage = DISCONNECTED_MESSAGE;
   }

   private void tick(Minecraft minecraft) {
      if (!this.closed && !this.suspended) {
         IrcConnection ircClient = IrcConnection.method_34__C_6xA1ET4pUwJEn90p_1dy01uj();
         Channel currentChannel = ircClient == null ? null : ircClient.method_431__Channel_13hedfl();
         if (currentChannel != null && !currentChannel.isActive()) {
            currentChannel = null;
         }

         String identity = currentIdentity();
         if (currentChannel != this.channel || !identity.equals(this.profileIdentity)) {
            this.resetSession();
            this.profileIdentity = identity;
            this.channel = currentChannel;
            this.pairingHandlerReady = false;
            this.sessionRestoreAttempted = false;
            this.statusMessage = WAITING_IRC_MESSAGE;
            if (currentChannel != null) {
               Channel registeredChannel = currentChannel;
               long generation = this.generation;
               registeredChannel.eventLoop()
                  .execute(
                     () -> {
                        if (ircClient.method_431__Channel_13hedfl() == registeredChannel) {
                           CustomIrcPacketList handlers = ircClient.method_34__qlmoHdirG78xlsAM_cmpk9n().getCustomPackets();
                           handlers.removeIf(handler -> handler instanceof StudioClient.PairingPacket);
                           handlers.add(
                              new StudioClient.PairingPacket("", replyData -> minecraft.execute(() -> this.handlePairingReply(registeredChannel, replyData)))
                           );
                           minecraft.execute(() -> {
                              if (this.channel == registeredChannel && this.generation == generation) {
                                 this.pairingHandlerReady = true;
                              }
                           });
                        }
                     }
                  );
            }
         }

         if (this.channel != null && this.channel.isActive() && this.pairingHandlerReady && ircClient.е7() && !identity.isEmpty()) {
            if (this.sessionToken.isEmpty() && !this.sessionRestoreAttempted) {
               this.restoreSession(minecraft);
            }

            long nowMillis = System.currentTimeMillis();
            if (!this.pendingPairRequest.isEmpty() && nowMillis - this.pairRequestedAtMillis > 15000L) {
               this.pendingPairRequest = "";
               this.showStatus(PAIR_TIMEOUT_MESSAGE);
            }

            if (this.pendingPairRequest.isEmpty()
               && !this.sessionToken.isEmpty()
               && !this.pollInFlight
               && !this.manager.isReloading()
               && nowMillis >= this.nextPollAtMillis) {
               if (nowMillis / 1000L >= this.sessionExpiresSeconds) {
                  this.logout();
                  this.showStatus(EXPIRED_SESSION_MESSAGE);
               } else {
                  this.nextPollAtMillis = nowMillis + 5000L;
                  this.pollInFlight = true;
                  JsonObject request = new JsonObject();
                  JsonObject state = new JsonObject();
                  JsonArray scriptStates = new JsonArray();
                  JsonArray acknowledgements = new JsonArray();
                  this.manager.getScripts().stream().limit(64L).forEach(scriptInstance -> {
                     JsonObject scriptState = new JsonObject();
                     scriptState.addProperty(SCRIPT_STATE_FILENAME_KEY, scriptInstance.filename);
                     scriptState.addProperty(SCRIPT_STATE_STATUS_KEY, scriptInstance.status());
                     scriptStates.add(scriptState);
                  });
                  state.add(STATE_SCRIPTS_KEY, scriptStates);
                  JsonArray configNames = new JsonArray();
                  StudioConfigFiles.list().forEach(configNames::add);
                  state.add(STATE_CONFIGS_KEY, configNames);
                  request.add(SYNC_STATE_KEY, state);
                  List<JsonObject> ackSnapshot = List.copyOf(this.pendingAcknowledgements);
                  ackSnapshot.forEach(acknowledgements::add);
                  request.add(SYNC_ACK_KEY, acknowledgements);
                  String token = this.sessionToken;
                  String profile = currentProfile();
                  long requestGeneration = this.generation;
                  this.executor
                     .execute(
                        () -> {
                           try {
                              request.addProperty(MARKET_PROTOCOL_KEY, 3);
                              request.addProperty(MARKET_PUBLIC_KEY_KEY, MarketplaceScriptPackages.publicKey(this.manager.getSourceDirectory()));
                              JsonObject response = post(SYNC_ENDPOINT, token, request);
                              minecraft.execute(
                                 () -> {
                                    if (!this.closed && requestGeneration == this.generation) {
                                       this.pollInFlight = false;
                                       this.pendingAcknowledgements.removeAll(ackSnapshot);

                                       try {
                                          JsonArray items = response.getAsJsonArray(DELIVERY_ITEMS_KEY);
                                          if (items.size() > 1) {
                                             throw new IOException(TOO_MANY_DELIVERIES_MESSAGE);
                                          }

                                          for (JsonElement item : items) {
                                             JsonObject delivery = item.getAsJsonObject();
                                             String kind = delivery.has(DELIVERY_KIND_PRESENT_KEY)
                                                ? delivery.get(DELIVERY_KIND_VALUE_KEY).getAsString()
                                                : DEFAULT_DELIVERY_KIND;
                                             String filename = delivery.get(DELIVERY_FILENAME_KEY).getAsString();

                                             JsonObject result;
                                             try {
                                                if (CONFIG_DELIVERY_KIND.equals(kind)) {
                                                   result = StudioConfigFiles.receive(delivery);
                                                } else if (RENAME_DELIVERY_KIND.equals(kind)) {
                                                   result = MarketplaceScriptPackages.renameLegacy(this.manager.getSourceDirectory(), profile, delivery);
                                                   if (result.has(RENAME_FROM_PRESENT_KEY) && result.has(RENAME_TO_PRESENT_KEY)) {
                                                      this.manager
                                                         .renameSavedState(
                                                            result.get(RENAME_FROM_VALUE_KEY).getAsString(), result.get(RENAME_TO_VALUE_KEY).getAsString()
                                                         );
                                                   }
                                                } else {
                                                   result = delivery.has(PACKAGE_FORMAT_PRESENT_KEY)
                                                      ? MarketplaceScriptPackages.receive(
                                                         this.manager.getSourceDirectory(),
                                                         profile,
                                                         delivery,
                                                         () -> this.manager.disableBeforeSourceChange(filename)
                                                      )
                                                      : StudioScriptSync.receive(profile, delivery, () -> this.manager.disableBeforeSourceChange(filename));
                                                   if (result.has(INSTALL_FROM_PRESENT_KEY) && result.has(INSTALL_TO_PRESENT_KEY)) {
                                                      this.manager
                                                         .renameSavedState(
                                                            result.get(INSTALL_FROM_VALUE_KEY).getAsString(), result.get(INSTALL_TO_VALUE_KEY).getAsString()
                                                         );
                                                   }
                                                }
                                             } catch (Exception var14x) {
                                                result = StudioScriptSync.result(
                                                   delivery.get(ERROR_DELIVERY_ID_KEY).getAsString(),
                                                   ERROR_STATE,
                                                   (ERROR_CONFIG_KIND.equals(kind) ? CONFIG_INSTALL_ERROR_PREFIX : SCRIPT_INSTALL_ERROR_PREFIX)
                                                      + var14x.getClass().getSimpleName()
                                                );
                                             }

                                             this.pendingAcknowledgements.add(result);
                                             this.manager
                                                .logs
                                                .append(
                                                   DELIVERY_LOG_SOURCE,
                                                   result.get(DELIVERY_STATE_KEY).getAsString().equals(DELIVERY_APPLIED_STATE)
                                                      ? DELIVERY_INFO_LEVEL
                                                      : DELIVERY_WARNING_LEVEL,
                                                   result.get(DELIVERY_DETAIL_KEY).getAsString()
                                                );
                                             if (!NO_RELOAD_CONFIG_KIND.equals(kind) && result.get(RELOAD_STATE_KEY).getAsString().equals(RELOAD_APPLIED_STATE)
                                                )
                                              {
                                                this.manager.reload();
                                             }
                                          }

                                          this.statusMessage = CONNECTED_MESSAGE;
                                       } catch (Exception var15x) {
                                          this.showStatus(INVALID_DELIVERY_MESSAGE);
                                       }
                                    }
                                 }
                              );
                           } catch (Exception var9x) {
                              minecraft.execute(() -> {
                                 if (!this.closed && requestGeneration == this.generation) {
                                    this.pollInFlight = false;
                                    if (var9x instanceof StudioClient.UnauthorizedException) {
                                       this.logout();
                                    }

                                    this.nextPollAtMillis = System.currentTimeMillis() + 30000L;
                                    this.statusMessage = var9x instanceof StudioClient.UnauthorizedException ? SYNC_LOGIN_REQUIRED_MESSAGE : SYNC_RETRY_MESSAGE;
                                    this.manager
                                       .logs
                                       .append(SYNC_LOG_SOURCE, SYNC_LOG_LEVEL, this.statusMessage + " (" + var9x.getClass().getSimpleName() + ")");
                                 }
                              });
                           }
                        }
                     );
               }
            }
         }
      }
   }

   private static String currentIdentity() {
      if (OptionalProfile.get() != null && LocalIdentity.model() != null) {
         LocalIdentity.Profile profile = LocalIdentity.model();
         return profile.getName() != null && profile.getRole() != null
            ? profile.getUserIdentifier() + ":" + profile.getName().toLowerCase(Locale.ROOT) + ":" + profile.getRole().name()
            : "";
      } else {
         return "";
      }
   }

   private void handlePairingReply(Channel channel, String message) {
      if (!this.closed
         && this.channel == channel
         && !this.pendingPairRequest.isEmpty()
         && this.profileIdentity.equals(currentIdentity())
         && message != null
         && message.length() <= 4096) {
         try {
            JsonObject reply = JsonParser.parseString(message).getAsJsonObject();
            if (!this.pendingPairRequest.equals(reply.get(REPLY_REQUEST_KEY).getAsString())) {
               return;
            }

            this.pendingPairRequest = "";
            if (reply.has(REPLY_ERROR_PRESENT_KEY)) {
               this.showStatus(reply.get(REPLY_ERROR_VALUE_KEY).getAsString());
               return;
            }

            String token = reply.get(REPLY_TOKEN_KEY).getAsString();
            long expires = reply.get(REPLY_EXPIRY_KEY).getAsLong();
            if (!token.matches(TOKEN_PATTERN) || expires <= System.currentTimeMillis() / 1000L) {
               throw new IllegalArgumentException();
            }

            this.generation++;
            this.sessionToken = token;
            this.sessionExpiresSeconds = expires;
            this.nextPollAtMillis = 0L;
            this.pendingAcknowledgements.clear();
            this.sessionProfile = currentProfile();
            this.pollInFlight = false;
            this.sessionRestoreAttempted = true;

            try {
               StudioSessionStore.write(
                  this.manager.getSourceDirectory(), this.sessionProfile, this.profileIdentity, this.sessionToken, this.sessionExpiresSeconds
               );
            } catch (Exception var8) {
               this.manager
                  .logs
                  .append(SESSION_SAVE_LOG_SOURCE, SESSION_SAVE_LOG_LEVEL, "Вход выполнен, но сессию не удалось сохранить: " + var8.getClass().getSimpleName());
            }

            this.showStatus(CONNECTED_HELP_MESSAGE);
         } catch (RuntimeException var9) {
            this.showStatus(INVALID_PAIR_REPLY_MESSAGE);
         }
      }
   }

   public static void openScriptsPage() {
      Util.getPlatform().openUri(URI.create(SCRIPTS_PAGE_URL));
   }

   private void restoreSession(Minecraft minecraft) {
      this.sessionRestoreAttempted = true;
      String profile = currentProfile();
      String identity = this.profileIdentity;
      long requestGeneration = this.generation;
      this.statusMessage = RESTORING_SESSION_MESSAGE;
      this.executor
         .execute(
            () -> {
               try {
                  StudioSessionStore.SavedSession savedSession = StudioSessionStore.read(
                     this.manager.getSourceDirectory(), profile, identity, System.currentTimeMillis() / 1000L
                  );
                  minecraft.execute(() -> {
                     if (!this.closed && this.generation == requestGeneration && this.pendingPairRequest.isEmpty() && currentIdentity().equals(identity)) {
                        if (savedSession == null) {
                           this.statusMessage = RESTORE_LOGIN_PROMPT_MESSAGE;
                        } else {
                           this.sessionProfile = profile;
                           this.sessionToken = savedSession.token();
                           this.sessionExpiresSeconds = savedSession.expires();
                           this.nextPollAtMillis = 0L;
                        }
                     }
                  });
               } catch (Exception var7) {
                  minecraft.execute(() -> {
                     if (!this.closed && this.generation == requestGeneration) {
                        this.statusMessage = RESTORE_LOGIN_REQUIRED_MESSAGE;
                        this.manager.logs.append(RESTORE_LOG_SOURCE, RESTORE_LOG_LEVEL, "Сохранённая сессия недоступна: " + var7.getClass().getSimpleName());
                     }
                  });
               }
            }
         );
   }

   private static JsonObject post(String endpoint, String token, JsonObject body) throws IOException {
      HttpURLConnection connection = (HttpURLConnection)URI.create("https://scripts.dimasapi.tech/api/client/" + endpoint).toURL().openConnection();

      JsonObject var8;
      try {
         connection.setConnectTimeout(5000);
         connection.setReadTimeout(15000);
         connection.setInstanceFollowRedirects(false);
         connection.setRequestMethod(HTTP_METHOD);
         connection.setDoOutput(true);
         connection.setRequestProperty(AUTHORIZATION_HEADER, "Bearer " + token);
         connection.setRequestProperty(CONTENT_TYPE_HEADER, JSON_CONTENT_TYPE);
         byte[] requestBytes = body.toString().getBytes(StandardCharsets.UTF_8);
         connection.setFixedLengthStreamingMode(requestBytes.length);

         try (OutputStream output = connection.getOutputStream()) {
            output.write(requestBytes);
         }

         int status = connection.getResponseCode();
         if (status == 401) {
            throw new StudioClient.UnauthorizedException();
         }

         if (status == 409) {
            throw new StudioClient.ConflictException();
         }

         if (status != 200) {
            throw new IOException("HTTP " + status);
         }

         try (InputStream input = connection.getInputStream()) {
            byte[] responseBytes = input.readNBytes(9437185);
            if (responseBytes.length > 9437184) {
               throw new IOException(RESPONSE_TOO_LARGE_MESSAGE);
            }

            var8 = JsonParser.parseString(new String(responseBytes, StandardCharsets.UTF_8)).getAsJsonObject();
         }
      } finally {
         connection.disconnect();
      }

      return var8;
   }

   public void uploadScript(String filename) {
      if (!ScriptSourceFiles.isJavaSourceName(filename)) {
         throw new IllegalArgumentException(INVALID_SOURCE_NAME_MESSAGE);
      } else if (!this.sessionToken.isEmpty() && this.sessionExpiresSeconds > System.currentTimeMillis() / 1000L) {
         String token = this.sessionToken;
         String profile = currentProfile();
         long requestGeneration = this.generation;
         this.executor.execute(() -> {
            try {
               JsonObject request = new JsonObject();
               request.addProperty(SCRIPT_UPLOAD_FILENAME_KEY, filename);
               request.addProperty(SCRIPT_UPLOAD_TITLE_KEY, filename.substring(0, filename.length() - 5));
               request.addProperty(SCRIPT_UPLOAD_DESCRIPTION_KEY, "");
               request.addProperty(SCRIPT_UPLOAD_CATEGORY_KEY, SCRIPT_UPLOAD_CATEGORY);
               request.addProperty(SCRIPT_UPLOAD_SOURCE_KEY, ScriptSourceFiles.readSource(ScriptSourcePaths.resolve(filename)));
               JsonObject response = post(SCRIPT_UPLOAD_ENDPOINT, token, request);
               Minecraft.getInstance().execute(() -> {
                  if (!this.closed && this.generation == requestGeneration) {
                     try {
                        StudioScriptSync.recordUpload(profile, response);
                     } catch (Exception var7x) {
                        this.manager.logs.append(UPLOAD_LINK_LOG_SOURCE, UPLOAD_LINK_LOG_LEVEL, UPLOAD_LINK_ERROR_MESSAGE);
                     }

                     this.showStatus(filename + " сохранён в «Мои скрипты» на сайте");
                  }
               });
            } catch (Exception var8) {
               Minecraft.getInstance().execute(() -> {
                  if (!this.closed && this.generation == requestGeneration) {
                     this.showStatus(var8 instanceof StudioClient.ConflictException ? UPLOAD_CONFLICT_MESSAGE : SCRIPT_UPLOAD_ERROR_MESSAGE);
                  }
               });
            }
         });
      } else {
         throw new IllegalStateException(SCRIPT_UPLOAD_LOGIN_REQUIRED_MESSAGE);
      }
   }

   public StudioClient(ScriptManager manager) {
      this.statusMessage = LOGIN_REQUIRED_MESSAGE;
      this.pendingAcknowledgements = new ArrayList<>();
      instance = this;
      this.manager = manager;
      ClientTickEvents.END_CLIENT_TICK.register(this::tick);
   }

   public static void openConfigsPage() {
      Util.getPlatform().openUri(URI.create(CONFIGS_PAGE_URL));
   }

   @Override
   public void close() {
      this.closed = true;
      this.resetSession();
      this.executor.shutdownNow();
   }

   private void resetSession() {
      this.generation++;
      this.sessionToken = this.pendingPairRequest = "";
      this.sessionExpiresSeconds = 0L;
      this.pendingAcknowledgements.clear();
      this.pollInFlight = false;
      this.sessionProfile = "";
   }

   private void showStatus(String message) {
      this.statusMessage = message;
      ChatMessages.show("Скрипты: " + message);
   }

   public String getStatusMessage() {
      return this.statusMessage;
   }

   static String currentProfile() {
      return OptionalProfile.get() != null && LocalIdentity.model() != null && LocalIdentity.model().getName() != null
         ? "login:" + LocalIdentity.model().getName().toLowerCase(Locale.ROOT)
         : "";
   }

   public static StudioClient getInstance() {
      return instance;
   }

   private static final class ConflictException extends IOException {
   }

   private static final class PairingPacket extends CustomIrcPacket {
      private final Consumer<String> callback;
      private static final String PACKET_TYPE = new String("dimasik_scripts_v1");

      PairingPacket(String data, Consumer<String> callback) {
         super(new CustomIrcPacketType(PACKET_TYPE, CustomIrcAudience.USER_ONLY, data));
         this.callback = callback;
      }

      @Override
      public void process() {
         if (this.callback != null) {
            this.callback.accept(this.getType().getData());
         }
      }
   }

   private static final class UnauthorizedException extends IOException {
   }
}
