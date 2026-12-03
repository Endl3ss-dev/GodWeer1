package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.WebSocket;
import java.net.http.HttpResponse.BodyHandlers;
import java.net.http.WebSocket.Listener;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Util;
import net.minecraft.world.entity.player.Player;

public final class PulseEmuModule extends Module {
   private final BooleanSetting ЗЩ;
   private final BooleanSetting За;
   private volatile String П必;
   private volatile long Щг;
   private volatile boolean ад;
   private volatile String ПП;
   private final Set<String> Ы;
   private final Set<String> 诶;
   private final HttpClient а;
   private volatile WebSocket field_417__WebSocket_11r25dr;
   private volatile boolean аИ;
   private volatile boolean а9;
   private volatile long ЩЖ;
   private String Пф;
   private volatile long ЩЭ;
   private long ЩЙ;
   private CompletableFuture<?> field_417__CompletableFuture_177i7g1;
   private int Пш;
   private int Пц;
   private long ЩФ;
   private long ЩЮ;
   private int фЕ;
   private int фЗ;
   private int фН;
   private int фЩ;
   private boolean ак;
   private boolean а3;
   private boolean а衣;
   private static final String MODULE_NAME = new String("PulseEmu");
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private static final String MODULE_DESCRIPTION = new String("Показывает значок у подтверждённых сервисом игроков Pulse");
   private static final String 必ЕЩ = new String("Войти в Pulse");
   private static final String 必Еа = new String("Выйти из Pulse");
   private static final String 必Ес = new String("Не выполнен вход");
   private static final String 必ЕП = new String("Dimasik");
   private static final long 必Ех = 8L;
   private static final long 必Е必 = Long.MIN_VALUE;
   private static final String 必Еф = new String("pulse-auth.json");
   private static final String 必Ел = new String("/ideaprojects/");
   private static final String 必ЕД = new String("/projects/");
   private static final String 必ЕШ = new String("/src/");
   private static final String 必ЕР = new String("build.gradle");
   private static final String 必Ез = new String("settings.gradle");
   private static final String 必Ер = new String("build.gradle");
   private static final String 必ЕГ = new String("settings.gradle");
   private static final String 必Ет = new String("token");
   private static final String 必ЕА = new String("Токен загружен. Ожидание подключения к серверу.");
   private static final String 必ЕЖ = new String("User-Agent");
   private static final long 必Ег = 10L;
   private static final String 必ЕЭ = new String("PulseCosmetics/0.1.0");
   private static final String 必ЕЙ = new String("Запрос входа в Pulse…");
   private static final String 必Еъ = new String("Не удалось удалить сохранённый токен.");
   private static final long 必ЕФ = 2L;
   private static final long 必ЕЮ = Long.MIN_VALUE;
   private static final String 必ЕЛ = new String("Выход из Pulse выполнен.");
   private static final String 必ЕO = new String("Вход выполнен. Для проверки значков зайди на сетевой сервер.");
   private static final String 必ЕТ = new String(":\\d+$");
   private static final String 必Ещ = new String("t");
   private static final long 必ЕЧ = Long.MIN_VALUE;
   private static final long 必Ев = 2000L;
   private static final long 必Еж = 15000L;
   private static final String 必Е7 = new String("hb");
   private static final String 必Еl = new String("t");
   private static final String 必Ео = new String("tab");
   private static final String 必ЕЪ = new String("epoch");
   private static final String 必ЕЯ = new String("players");
   private static final long 必Ей = 1024L;
   private static final String 必Е4 = new String("основной");
   private static final long 必ЕЦ = 15000L;
   private static final String 必Ея = new String("резервный");
   private static final String 必Е5 = new String("основной");
   private static final String 必Еэ = new String("резервный");
   private static final String 必Е6 = new String("Origin");
   private static final long 必Е2 = 8L;
   private static final String 必Е8 = new String("https://pulsevisuals.pro");
   private static final String 必Ею = new String("User-Agent");
   private static final String 必Ем = new String("PulseCosmetics/0.1.0");
   private static final String 必Еь = new String("Authorization");
   private static final String 必Еи = new String("t");
   private static final String 必Ее = new String("t");
   private static final String 必ЕМ = new String("batch");
   private static final String 必Еч = new String("e");
   private static final String 必Еп = new String("e");
   private static final String 必ЕЫ = new String("e");
   private static final String 必Е诶 = new String("t");
   private static final String 必ЕБ = new String("needResync");
   private static final String 必Е西 = new String("needResync");
   private static final String 必Е弟 = new String("t");
   private static final long 必ЕК = 1000L;
   private static final String 必ЕО = new String("resync");
   private static final String 必ЕВ = new String("epoch");
   private static final String 必ЕЬ = new String("t");
   private static final String 必ЕУ = new String("hello_ok");
   private static final String 必Еб = new String("hb_ok");
   private static final String 必ЕС = new String("tab_ok");
   private static final String 必Ед = new String("bulk_sync");
   private static final String 必ЕИ = new String("joined");
   private static final String 必Е9 = new String("left");
   private static final String 必Ек = new String("resync");
   private static final String 必Е3 = new String("needResync");
   private static final String 必Е衣 = new String("error");
   private static final String 必ЕХ = new String("bye");
   private static final String 必Е1 = new String("Сервис Pulse подключён. Ожидание списка игроков.");
   private static final String 必Ен = new String("needResync");
   private static final String 必Е_ = new String("needResync");
   private static final String 必Еы = new String("[debug] перебор форматов окончен — возвращаю запомнившийся рабочий");
   private static final long 必Е0 = Long.MIN_VALUE;
   private static final long 必Еу = Long.MIN_VALUE;
   private static final long 必ЕI = Long.MIN_VALUE;
   private static final String 必Еш = new String("players");
   private static final String 必Ец = new String("players");
   private static final String 必ЗЕ = new String("players");
   private static final String 必ЗЗ = new String("nick");
   private static final String 必ЗН = new String("name");
   private static final String 必ЗЩ = new String("username");
   private static final String 必За = new String("player");
   private static final String 必Зс = new String(", ");
   private static final String 必Зх = new String("nick");
   private static final String 必З必 = new String("nick");
   private static final String 必ЗП = new String("nick");
   private static final String 必Зф = new String("nick");
   private static final String 必Зл = new String("reason");
   private static final String 必ЗД = new String("reason");
   private static final String 必ЗШ = new String("t");
   private static final String 必ЗР = new String("nick");
   private static final String 必Зз = new String("uuid");
   private static final String 必Зр = new String("Время подтверждения входа истекло.");
   private static final String 必ЗГ = new String("status");
   private static final String 必Зт = new String("status");
   private static final String 必ЗА = new String("cancelled");
   private static final String 必Зг = new String("Вход отменён.");
   private static final String 必ЗЖ = new String("confirmed");
   private static final String 必ЗЭ = new String("token");
   private static final String 必ЗЙ = new String("token");
   private static final String 必ЗФ = new String("Сервис подтвердил вход, но не вернул токен.");
   private static final String 必ЗЮ = new String("token");
   private static final String 必Зъ = new String("token");
   private static final String 必ЗЛ = new String("Вход выполнен, но сохранить токен не удалось.");
   private static final String 必ЗO = new String("Вход выполнен. Ожидаю входа на сетевой сервер.");
   private static final String 必ЗТ = new String("success");
   private static final String 必ЗЧ = new String("success");
   private static final String 必Зв = new String("Не удалось начать вход. Повтори через настройку «Войти в Pulse».");
   private static final String 必Зж = new String("Подтверди вход на открывшейся странице Pulse.");
   private static final String 必З7 = new String("Не удалось открыть браузер.");
   private static final long 必Зщ = 180000L;
   private static final String 必Зl = new String("wss://cosmetics.pulsevisuals.pro/ws");
   private static final String 必Зо = new String("wss://cosmetics-eu.pulsevisuals.pro/ws");
   private static final String[] р = new String[]{必Зl, 必Зо};

   private void еБ() {
      if (this.ЗЩ.getValue()) {
         this.ЗЩ.setValue(Boolean.valueOf(false));
         this.еЫ();
      }

      if (this.За.getValue()) {
         this.За.setValue(Boolean.valueOf(false));
         this.Щг++;
         this.ад = false;
         this.П必 = "";
         this.е9();

         try {
            Files.deleteIfExists(this.method_36());
         } catch (Exception var10) {
            this.Зщ(必Еъ);
         }

         this.Зщ(必ЕЛ);
      }

      if (!this.П必.isBlank()) {
         if (MC.player != null && MC.getConnection() != null && MC.getCurrentServer() != null) {
            String var1 = MC.player.getGameProfile().name();
            String var2 = MC.getCurrentServer().ip;

            String var3 = switch (this.фЗ) {
               case 1 -> var2.toLowerCase(Locale.ROOT).replaceFirst(必ЕТ, "");
               case 2 -> var2.toLowerCase(Locale.ROOT);
               default -> var2;
            };
            String sx = var1 + "\n" + var3 + "\n" + this.фЗ;
            if (!this.Пф.equals(sx)) {
               this.е9();
               this.Пф = sx;
               this.ЩЭ = 0L;
               this.Пш = 0;
               if (!this.а衣) {
                  this.фЕ = this.фН;
                  this.фЗ = this.фЩ;
               }

               this.а衣 = false;
               this.ЩФ = Long.MIN_VALUE;
            }

            long sxx = System.currentTimeMillis();
            if (sxx >= this.ЩЭ) {
               this.ЩЭ = sxx + 2000L;
               if (this.field_417__WebSocket_11r25dr == null) {
                  if (!this.аИ) {
                     this.ы(var1, var3);
                  }
               } else if (this.а9) {
                  this.еь();
                  if (sxx >= this.ЩЙ) {
                     this.ЩЙ = sxx + 15000L;
                     JsonObject sxxx = new JsonObject();
                     sxxx.addProperty(必Ещ, 必Е7);
                     this.衣(this.field_417__WebSocket_11r25dr, sxxx, this.ЩЖ);
                  }

                  JsonObject sxxx = new JsonObject();
                  sxxx.addProperty(必Еl, 必Ео);
                  sxxx.addProperty(必ЕЪ, ++this.Пш);
                  JsonArray sxxxx = new JsonArray();
                  int[] sxxxxx = new int[]{0};
                  MC.getConnection().getListedOnlinePlayers().stream().limit(1024L).forEach(var3x -> {
                     String var4x = var3x.getProfile().name();
                     switch (this.фЕ) {
                        case 1:
                           sxxxx.add(var4x.toLowerCase(Locale.ROOT));
                           break;
                        case 2:
                           JsonObject var5x = new JsonObject();
                           var5x.addProperty(必ЗР, var4x);
                           var5x.addProperty(必Зз, var3x.getProfile().id().toString());
                           sxxxx.add(var5x);
                           break;
                        default:
                           sxxxx.add(var4x);
                     }

                     sxxxxx[0]++;
                  });
                  sxxx.add(必ЕЯ, sxxxx);
                  if (this.Пш == 1) {
                     this.Зщ("[debug] отправил tab, стиль " + this.фЕ + ", сервер-вариант " + this.фЗ + ", игроков " + sxxxxx[0]);
                  }

                  this.衣(this.field_417__WebSocket_11r25dr, sxxx, this.ЩЖ);
               }
            }
         } else {
            if (!this.Пф.isEmpty() || this.аИ) {
               this.е9();
            }

            if (MC.player != null && MC.getCurrentServer() == null) {
               this.Зщ(必ЕO);
            }
         }
      }
   }

   private CompletableFuture<JsonObject> х(String var1) {
      HttpRequest var2 = HttpRequest.newBuilder(URI.create("https://api.pulsevisuals.pro" + var1))
         .timeout(Duration.ofSeconds(10L))
         .header(必ЕЖ, 必ЕЭ)
         .GET()
         .build();
      return this.а.sendAsync(var2, BodyHandlers.ofString()).thenApply(var0 -> {
         if (var0.statusCode() != 200) {
            throw new IllegalStateException("HTTP " + var0.statusCode());
         } else {
            return JsonParser.parseString(var0.body()).getAsJsonObject();
         }
      });
   }

   private void ы(final String var1, final String var2) {
      this.аИ = true;
      this.Зщ("Подключаюсь к Pulse через " + (this.Пц == 0 ? 必Е5 : 必Еэ) + " адрес…");
      final long var3 = this.ЩЖ;
      this.а
         .newWebSocketBuilder()
         .connectTimeout(Duration.ofSeconds(8L))
         .header(必Е6, 必Е8)
         .header(必Ею, 必Ем)
         .header(必Еь, "Bearer " + this.П必)
         .buildAsync(URI.create(р[this.Пц]), new Listener() {
            private final StringBuilder field_417__StringBuilder_mzd42e;
            private static final String Е4ы = new String("t");
            private static final String Е4ш = new String("hello");
            private static final String Е4ц = new String("v");
            private static final String ЕяЕ = new String("0.1.0");
            private static final String ЕяЗ = new String("nick");
            private static final String ЕяН = new String("token");
            private static final String ЕяЩ = new String("t");
            private static final String Еяа = new String("server");
            private static final String Еяс = new String("server");
            private static final String Еях = new String("nick");
            private static final int Ея必 = 1048576;
            private static final String ЕяП = new String("слишком большой ответ сервиса");

            {
               Objects.requireNonNull(PulseEmuModule.this);
               this.field_417__StringBuilder_mzd42e = new StringBuilder();
            }

            @Override
            public CompletionStage<?> onClose(WebSocket var1x, int var2x, String var3x) {
               PulseEmuModule.this.衣(var3, "соединение закрыто, код " + var2x);
               return null;
            }

            private CompletionStage<?> 弟(WebSocket var1x, String var2x, boolean var3x) {
               if (var3 != PulseEmuModule.this.ЩЖ) {
                  var1x.abort();
                  return null;
               } else if (this.field_417__StringBuilder_mzd42e.length() + var2x.length() > 1048576) {
                  PulseEmuModule.this.衣(var3, ЕяП);
                  return null;
               } else {
                  this.field_417__StringBuilder_mzd42e.append(var2x);
                  if (var3x) {
                     try {
                        PulseEmuModule.this.衣(JsonParser.parseString(this.field_417__StringBuilder_mzd42e.toString()).getAsJsonObject(), var3);
                     } catch (RuntimeException var5) {
                        PulseEmuModule.this.衣(var3, "ошибка ответа: " + PulseEmuModule.this.м(var5));
                     }

                     this.field_417__StringBuilder_mzd42e.setLength(0);
                  }

                  var1x.request(1L);
                  return null;
               }
            }

            @Override
            public CompletionStage<?> onText(WebSocket var1x, CharSequence var2x, boolean var3x) {
               return this.弟(var1x, var2x.toString(), var3x);
            }

            @Override
            public void onError(WebSocket var1x, Throwable var2x) {
               PulseEmuModule.this.衣(var3, PulseEmuModule.this.м(var2x));
            }

            @Override
            public CompletionStage<?> onBinary(WebSocket var1x, ByteBuffer var2x, boolean var3x) {
               return this.弟(var1x, StandardCharsets.UTF_8.decode(var2x).toString(), var3x);
            }

            @Override
            public void onOpen(WebSocket var1x) {
               synchronized (PulseEmuModule.this) {
                  if (var3 != PulseEmuModule.this.ЩЖ || !PulseEmuModule.this.isEnabled()) {
                     var1x.abort();
                     return;
                  }

                  PulseEmuModule.this.field_417__WebSocket_11r25dr = var1x;
                  PulseEmuModule.this.аИ = false;
               }

               JsonObject var5 = new JsonObject();
               var5.addProperty(Е4ы, Е4ш);
               var5.addProperty(Е4ц, ЕяЕ);
               var5.addProperty(ЕяЗ, var1);
               var5.addProperty(ЕяН, PulseEmuModule.this.П必);
               JsonObject var3x = new JsonObject();
               var3x.addProperty(ЕяЩ, Еяа);
               var3x.addProperty(Еяс, var2);
               var3x.addProperty(Еях, var1);
               PulseEmuModule.this.衣(var1x, var5, var3);
               PulseEmuModule.this.衣(var1x, var3x, var3);
               var1x.request(1L);
            }
         })
         .exceptionally(var3xx -> {
            this.衣(var3, this.м(var3xx));
            return null;
         });
   }

   public Set<String> method_43c__Set_i9etj6() {
      return this.Ы;
   }

   private synchronized void Зщ(String var1) {
      if (!var1.equals(this.ПП)) {
         this.ПП = var1;
         if (ChatRoleFormatter.method_38_414() || юы()) {
            MC.execute(() -> {
               if (MC.player != null && MC.gui.hud != null) {
                  MC.gui.hud.getChat().addClientSystemMessage(Component.literal("[PulseEmu] " + var1));
               }
            });
         }
      }
   }

   private synchronized void 衣(WebSocket var1, JsonObject var2, long var3) {
      this.field_417__CompletableFuture_177i7g1 = this.field_417__CompletableFuture_177i7g1
         .<Object>handle((var0, var1x) -> null)
         .thenCompose(var5 -> var3 != this.ЩЖ ? CompletableFuture.completedFuture(var1) : var1.sendText(var2.toString(), true))
         .whenComplete((var3xx, var4) -> {
            if (var4 != null) {
               this.衣(var3, "отправка: " + this.м(var4));
            }
         });
   }

   private synchronized void еЫ() {
      if (!this.ад) {
         this.ад = true;
         long var1 = ++this.Щг;
         String var3 = UUID.randomUUID().toString();
         this.Зщ(必ЕЙ);
         this.х("/api/auth/device/init?state=" + var3 + "&scope=cosmetics").whenComplete((var4, var5) -> {
            if (var1 == this.Щг) {
               if (var5 != null || var4.has(必ЗТ) && !var4.get(必ЗЧ).getAsBoolean()) {
                  this.ад = false;
                  this.Зщ(必Зв);
               } else {
                  MC.execute(() -> {
                     if (var1 == this.Щг) {
                        try {
                           Util.getPlatform().openUri(URI.create("https://pulsevisuals.pro/auth/device?state=" + var3));
                        } catch (Exception var5x) {
                           this.ад = false;
                           this.Зщ(必З7);
                        }
                     }
                  });
                  this.Зщ(必Зж);
                  this.衣(var3, var1, System.currentTimeMillis() + 180000L);
               }
            }
         });
      }
   }

   private String м(Throwable var1) {
      Throwable var2 = var1;

      while (var2.getCause() != null) {
         var2 = var2.getCause();
      }

      String var3 = var2.getClass().getSimpleName();
      String var4 = var2.getMessage();
      if (var4 != null && !var4.isBlank()) {
         if (var4.length() > 120) {
            var4 = var4.substring(0, 120);
         }

         return var3 + ": " + var4.replace('\n', ' ').replace('\r', ' ');
      } else {
         return var3;
      }
   }

   private Path method_36() {
      return MC.gameDirectory.toPath().resolve(必ЕП).resolve(必Еф);
   }

   private void 衣(String var1, long var2, long var4) {
      CompletableFuture.delayedExecutor(2L, TimeUnit.SECONDS).execute(() -> {
         if (var2 == this.Щг && this.ад) {
            if (System.currentTimeMillis() >= var4) {
               this.ад = false;
               this.Зщ(必Зр);
            } else {
               this.х("/api/auth/device/poll?state=" + var1).whenComplete((var6, var7) -> {
                  if (var2 == this.Щг) {
                     if (var7 != null) {
                        this.衣(var1, var2, var4);
                     } else {
                        String var8 = var6.has(必ЗГ) ? var6.get(必Зт).getAsString() : "";
                        if (var8.equals(必ЗА)) {
                           this.ад = false;
                           this.Зщ(必Зг);
                        } else if (!var8.equals(必ЗЖ)) {
                           this.衣(var1, var2, var4);
                        } else if (var6.has(必ЗЭ) && !var6.get(必ЗЙ).getAsString().isBlank()) {
                           this.П必 = var6.get(必ЗЮ).getAsString();
                           this.ад = false;

                           try {
                              Files.createDirectories(this.method_36().getParent());
                              JsonObject var9 = new JsonObject();
                              var9.addProperty(必Зъ, this.П必);
                              Files.writeString(this.method_36(), var9.toString());
                           } catch (Exception var101) {
                              this.Зщ(必ЗЛ);
                           }

                           MC.execute(() -> {
                              this.е9();
                              this.ЩЭ = 0L;
                              this.Зщ(必ЗO);
                           });
                        } else {
                           this.ад = false;
                           this.Зщ(必ЗФ);
                        }
                     }
                  }
               });
            }
         }
      });
   }

   public PulseEmuModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.ЗЩ = new BooleanSetting(必ЕЩ, false);
      this.За = new BooleanSetting(必Еа, false);
      this.П必 = "";
      this.ПП = 必Ес;
      this.Ы = ConcurrentHashMap.newKeySet();
      this.诶 = new HashSet<>();
      this.а = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(8L)).build();
      this.Пф = "";
      this.field_417__CompletableFuture_177i7g1 = CompletableFuture.completedFuture(null);
      this.ЩФ = Long.MIN_VALUE;
      this.playerTickEventListener = var1 -> this.еБ();
      this.addSettings(new Setting[]{this.ЗЩ, this.За});
   }

   private String З1(String var1) {
      return var1.length() > 120 ? var1.substring(0, 117) + "…" : var1;
   }

   @Override
   public void onEnable() {
      try {
         if (Files.isRegularFile(this.method_36())) {
            this.П必 = JsonParser.parseString(Files.readString(this.method_36())).getAsJsonObject().get(必Ет).getAsString();
         }
      } catch (Exception var2) {
         this.П必 = "";
      }

      if (this.П必.isBlank()) {
         this.еЫ();
      } else {
         this.Зщ(必ЕА);
      }
   }

   public boolean 西(Player var1) {
      return this.isEnabled() && this.а9 && this.Ы.contains(var1.getGameProfile().name().toLowerCase(Locale.ROOT));
   }

   private synchronized void 衣(JsonObject var1, long var2) {
      if (var2 == this.ЩЖ) {
         if (!var1.has(必Еи)) {
            this.Зщ("[debug] пакет без типа: " + this.З1(var1.toString()));
         } else if (!var1.get(必Ее).getAsString().equals(必ЕМ)) {
            this.х(var1, var2);
         } else if (var1.has(必Еч) && var1.get(必Еп).isJsonArray()) {
            for (JsonElement var5 : var1.getAsJsonArray(必ЕЫ)) {
               if (var5.isJsonObject()) {
                  this.х(var5.getAsJsonObject(), var2);
               }
            }
         }
      }
   }

   private synchronized void е9() {
      this.ЩЖ++;
      WebSocket var1 = this.field_417__WebSocket_11r25dr;
      this.field_417__WebSocket_11r25dr = null;
      this.а9 = false;
      this.аИ = false;
      this.Пф = "";
      this.ЩФ = Long.MIN_VALUE;
      this.Ы.clear();
      this.ак = false;
      if (var1 != null) {
         var1.abort();
      }
   }

   private static boolean юы() {
      try {
         Path var0 = Paths.get("").toAbsolutePath().normalize();
         String var1 = var0.toString().replace('\\', '/').toLowerCase(Locale.ROOT);
         Path var2 = var0.getParent();
         return var1.contains(必Ел)
            || var1.contains(必ЕД)
            || var1.contains(必ЕШ)
            || Files.exists(var0.resolve(必ЕР))
            || Files.exists(var0.resolve(必Ез))
            || var2 != null && (Files.exists(var2.resolve(必Ер)) || Files.exists(var2.resolve(必ЕГ)));
      } catch (Exception var31) {
         return false;
      }
   }

   private void еь() {
      if (MC.player != null && MC.getConnection() != null && !this.Ы.isEmpty()) {
         HashSet var1 = new HashSet();

         for (PlayerInfo var3 : MC.getConnection().getListedOnlinePlayers()) {
            var1.add(var3.getProfile().name().toLowerCase(Locale.ROOT));
         }

         this.诶.removeIf(var1x -> !this.Ы.contains(var1x));

         for (String var6 : this.Ы) {
            boolean var4 = !var1.contains(var6);
            if (var4 && this.诶.add(var6)) {
               this.Зщ("В ванише (Pulse): " + var6);
            }

            if (!var4) {
               this.诶.remove(var6);
            }
         }
      } else {
         this.诶.clear();
      }
   }

   @Override
   public void onDisable() {
      this.Щг++;
      this.ад = false;
      this.е9();
   }

   private synchronized void 衣(long var1, String var3) {
      if (var1 == this.ЩЖ) {
         WebSocket var4 = this.field_417__WebSocket_11r25dr;
         this.field_417__WebSocket_11r25dr = null;
         this.аИ = false;
         this.а9 = false;
         this.Ы.clear();
         this.ЩЖ++;
         this.Пц = (this.Пц + 1) % р.length;
         this.ЩЭ = System.currentTimeMillis() + 15000L;
         if (var4 != null) {
            var4.abort();
         }

         this.Зщ("Pulse: " + var3 + ". Через 15 секунд пробую " + (this.Пц == 0 ? 必Е4 : 必Ея) + " адрес.");
      }
   }

   private synchronized void х(JsonObject var1, long var2) {
      if (!var1.has(必Е诶)) {
         this.Зщ("[debug] пакет без типа: " + this.З1(var1.toString()));
      } else {
         if (var1.has(必ЕБ) && var1.get(必Е西).getAsBoolean()) {
            long var4 = System.currentTimeMillis();
            if (var4 - this.ЩЮ >= 1000L) {
               this.ЩЮ = var4;
               this.ЩЭ = 0L;
               JsonObject var6 = new JsonObject();
               var6.addProperty(必Е弟, 必ЕО);
               var6.addProperty(必ЕВ, this.Пш);
               this.衣(this.field_417__WebSocket_11r25dr, var6, var2);
            }
         }

         String var141 = var1.get(必ЕЬ).getAsString();
         switch (var141) {
            case "hello_ok":
               this.а9 = true;
               this.Пц = 0;
               this.а衣 = false;
               this.Зщ(必Е1);
               break;
            case "hb_ok":
               boolean var15 = var1.has(必Ен) && var1.get(必Е_).getAsBoolean();
               if (var15 && this.ак && this.Ы.isEmpty() && !this.а3) {
                  if (this.фЕ < 2) {
                     this.фЕ++;
                     this.Пш = 0;
                     this.ЩФ = Long.MIN_VALUE;
                     this.Зщ("[debug] несовпадение — меняю формат списка, стиль " + this.фЕ);
                  } else if (this.фЗ < 2) {
                     this.фЗ++;
                     this.фЕ = 0;
                     this.Пш = 0;
                     this.ЩФ = Long.MIN_VALUE;
                     this.а衣 = true;
                     this.Зщ("[debug] форматы списка исчерпаны — меняю формат адреса, вариант " + this.фЗ);
                  } else {
                     this.а3 = true;
                     this.фЕ = this.фН;
                     this.фЗ = this.фЩ;
                     this.ЩФ = Long.MIN_VALUE;
                     this.а衣 = true;
                     this.Зщ(必Еы);
                  }
               }

               this.ак = var15;
            case "tab_ok":
               break;
            case "bulk_sync":
               if (!var1.has(必Еш) || !var1.get(必Ец).isJsonArray()) {
                  this.Зщ("[debug] bulk_sync без массива players: " + this.З1(var1.toString()));
                  return;
               }

               HashSet var14x = new HashSet();

               for (JsonElement var8 : var1.getAsJsonArray(必ЗЕ)) {
                  if (var8.isJsonPrimitive()) {
                     var14x.add(var8.getAsString().toLowerCase(Locale.ROOT));
                  } else {
                     JsonObject var9 = var8.getAsJsonObject();
                     String var10 = null;
                     Iterator var11 = List.of(必ЗЗ, 必ЗН, 必ЗЩ, 必За).iterator();

                     while (true) {
                        if (var11.hasNext()) {
                           String var12 = (String)var11.next();
                           if (!var9.has(var12) || var9.get(var12).getAsString().isBlank()) {
                              continue;
                           }

                           var10 = var9.get(var12).getAsString();
                        }

                        if (var10 != null) {
                           var14x.add(var10.toLowerCase(Locale.ROOT));
                        }
                        break;
                     }
                  }
               }

               boolean var16 = !var14x.equals(this.Ы);
               this.Ы.clear();
               this.Ы.addAll(var14x);
               this.фН = this.фЕ;
               this.фЩ = this.фЗ;
               if (var16) {
                  this.Зщ("Список Pulse (" + var14x.size() + "): " + this.З1(String.join(必Зс, var14x)));
               }
               break;
            case "joined":
               if (var1.has(必Зх)) {
                  this.Ы.add(var1.get(必З必).getAsString().toLowerCase(Locale.ROOT));
               }
               break;
            case "left":
               if (var1.has(必ЗП)) {
                  this.Ы.remove(var1.get(必Зф).getAsString().toLowerCase(Locale.ROOT));
               }
               break;
            case "resync":
            case "needResync":
               this.Ы.clear();
               this.ЩЭ = 0L;
               break;
            case "error":
            case "bye":
               this.衣(var2, "сервис отклонил подключение" + (var1.has(必Зл) ? ": " + var1.get(必ЗД).getAsString() : ""));
               break;
            default:
               this.Зщ("[debug] сервер шлёт тип «" + var1.get(必ЗШ).getAsString() + "»: " + this.З1(var1.toString()));
         }
      }
   }
}
