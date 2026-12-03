package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.IOException;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStarted;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.StartTick;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.phys.Vec3;
import org.slf4j.LoggerFactory;

public final class BotSessionManager {
   private static final String ЩгЩ = new String("Dimasik/bot-macros.json");
   private final Map<String, BotSession> Еа = new LinkedHashMap<>();
   private final Map<String, BotSessionManager.SavedBot> Ес = new LinkedHashMap<>();
   private final Map<String, String> Ех = new LinkedHashMap<>();
   private final Map<String, PlayerSkin> Е必 = new LinkedHashMap<>();
   private final Map<String, ArrayDeque<String>> ЕП = new LinkedHashMap<>();
   private final Map<String, Long> Еф = new LinkedHashMap<>();
   private final Map<String, Integer> Ел = new LinkedHashMap<>();
   private final Map<String, Long> ЕД = new LinkedHashMap<>();
   private final Map<String, String> ЕШ = new LinkedHashMap<>();
   private final Map<String, String> ЕР = new LinkedHashMap<>();
   private final ArrayDeque<BotSessionManager.CaptchaLink> П = new ArrayDeque<>();
   private final BotHeadFarmController field_417__Y9tnE29HFpz5Ry43_1pxmmtz = new BotHeadFarmController(this);
   private final BotAutoJoinController field_417__zNYywyWgYTJXBJsr_1gdrx58 = new BotAutoJoinController(this);
   private BotSessionManager.CaptchaLink field_417__C_0zMj2RMMYqjeJIkH_MKbj6BKPJi3NIWX5_19ujlsk;
   private volatile BackgroundClientOptions options = new BackgroundClientOptions();
   private boolean Нг;
   private int аl;
   private boolean НЖ;
   private BotMacroEngine.MacroConfig field_417__C_6SMhqrznSWzVg0yL_ZAeUEVC0q7DDhXcg_banaj8;
   private String Щ4 = "";
   private static final String Щга = new String("default");
   private static final String Щгс = new String("all");
   private static final String Щгх = new String("Нет подключённых ботов. Сначала: .bot connect all");
   private static final String Щг必 = new String("Ферма голов не запущена");
   private static final String ЩгП = new String("Ферма голов остановлена.");
   private static final String Щгф = new String("all");
   private static final String Щгл = new String("Нет подключённых ботов. Сначала: .bot connect all");
   private static final String ЩгД = new String("all");
   private static final String ЩгШ = new String("Ник all зарезервирован для выбора всех ботов");
   private static final String ЩгР = new String("[A-Za-z0-9_]{1,16}");
   private static final String Щгз = new String("Ник бота: от 1 до 16 символов, латиница, цифры и _.");
   private static final String Щгр = new String("Бот ");
   private static final String ЩгГ = new String(" уже подключён или подключается.");
   private static final String Щгт = new String("Нет текущего сервера. Используй .bot connect ");
   private static final String ЩгА = new String("Некорректный адрес. Формат: example.org[:25565] или [IPv6]:25565");
   private static final String ЩгЖ = new String("Порт должен быть от 1 до 65535.");
   private static final int Щгг = 65535;
   private static final String ЩгЭ = new String("Подключаю ");
   private static final String ЩгЙ = new String(" к ");
   private static final String ЩгФ = new String("Бот ");
   private static final String ЩгЮ = new String(" не найден.");
   private static final String Щгъ = new String("Отключён командой.");
   private static final String ЩгЛ = new String("Отключён командой.");
   private static final String ЩгO = new String("Адрес этого бота ещё не сохранён. Сначала используй connect.");
   private static final String ЩгТ = new String("Переподключается…");
   private static final String ЩгЧ = new String("Управляешь ботом ");
   private static final String Щгв = new String(". Вернуться: .bot return");
   private static final String Щгж = new String("Управление возвращено твоему игроку.");
   private static final String Щгщ = new String("Бот ");
   private static final String Щг7 = new String(" не найден.");
   private static final String Щгl = new String("Сообщение должно содержать от 1 до 256 символов в одной строке.");
   private static final String Щго = new String("/");
   private static final String ЩгЪ = new String("Укажи команду после /");
   private static final String Щгй = new String("Отправлено ботами: ");
   private static final String ЩгЯ = new String("stop");
   private static final String ЩгЦ = new String("Бот ");
   private static final String Щг4 = new String(" остановлен.");
   private static final String Щгя = new String("Ты и бот должны быть на одном сервере и в одном измерении.");
   private static final String Щг5 = new String("follow");
   private static final String Щгэ = new String("Бот ");
   private static final String Щг2 = new String("follow");
   private static final String Щг6 = new String(" следует за тобой.");
   private static final String Щг8 = new String(" идёт к твоей текущей позиции.");
   private static final String Щгю = new String("Бот ");
   private static final String Щгм = new String(" не найден.");
   private static final String Щгь = new String("Мир бота ещё загружается: ");
   private static final String Щги = new String("Соединение закрыто.");
   private static final String Щге = new String("Соединение закрыто.");
   private static final String Щгч = new String("Лимит переподключений исчерпан");
   private static final long ЩгМ = 1000L;
   private static final String ЩгЫ = new String("Выключен");
   private static final long Щгп = 30000L;
   private static final String Щг西 = new String("Ты играешь");
   private static final long Щг诶 = 999L;
   private static final long ЩгБ = 1000L;
   private static final String ЩгК = new String("all");
   private static final String Щг弟 = new String("Ник all зарезервирован для выбора всех ботов");
   private static final String ЩгО = new String("[A-Za-z0-9_]{1,16}");
   private static final String ЩгВ = new String("Ник: 1–16 символов, латиница, цифры и _");
   private static final String ЩгЬ = new String("Укажи адрес сервера: example.org:25565");
   private static final String Щгб = new String("Порт должен быть от 1 до 65535");
   private static final int ЩгУ = 65535;
   private static final String ЩгС = new String("Группа: до 32 символов без пробелов");
   private static final String Щгд = new String("Пароль бота: до 100 символов без пробелов");
   private static final String ЩгИ = new String("Для автоавторизации нужен пароль");
   private static final String Щг9 = new String("Бот с таким ником уже сохранён");
   private static final String Щгк = new String("Сначала отключи бота, чтобы изменить профиль");
   private static final String Щг3 = new String("Не удалось сохранить профиль. Проверь доступ к папке Dimasik");
   private static final String Щг衣 = new String("Не удалось удалить сохранённый профиль");
   private static final String ЩгХ = new String("Dimasik/bots.json");
   private static final String Щг1 = new String("nickname");
   private static final String Щгн = new String("address");
   private static final String Щг_ = new String("proxy");
   private static final String Щг0 = new String("proxy");
   private static final String Щгу = new String("proxy");
   private static final String ЩгI = new String("type");
   private static final String Щгы = new String("host");
   private static final String Щгш = new String("port");
   private static final String Щгц = new String("username");
   private static final String ЩЖЕ = new String("username");
   private static final String ЩЖЗ = new String("password");
   private static final String ЩЖН = new String("password");
   private static final String ЩЖЩ = new String("[A-Za-z0-9_]{1,16}");
   private static final String ЩЖа = new String("group");
   private static final String ЩЖс = new String("group");
   private static final String ЩЖх = new String("password");
   private static final String ЩЖ必 = new String("password");
   private static final String ЩЖП = new String("autoLogin");
   private static final String ЩЖф = new String("autoLogin");
   private static final String ЩЖл = new String("Could not load bot profiles");
   private static final String ЩЖД = new String("nickname");
   private static final String ЩЖШ = new String("address");
   private static final String ЩЖР = new String("group");
   private static final String ЩЖз = new String("password");
   private static final String ЩЖр = new String("autoLogin");
   private static final String ЩЖГ = new String("addedAt");
   private static final String ЩЖт = new String("type");
   private static final String ЩЖА = new String("host");
   private static final String ЩЖг = new String("port");
   private static final String ЩЖЖ = new String("username");
   private static final String ЩЖЭ = new String("password");
   private static final String ЩЖЙ = new String("proxy");
   private static final String ЩЖФ = new String("bots.json.tmp");
   private static final String ЩЖЮ = new String("Could not save bot profiles");
   private static final String ЩЖъ = new String("Не удалось сохранить профили ботов на диск.");
   private static final String ЩЖЛ = new String("addedAt");
   private static final String ЩЖO = new String("addedAt");
   private static final String ЩЖТ = new String("addedAt");
   private static final String ЩЖЧ = new String("bot-settings.json");
   private static final String ЩЖв = new String("Не удалось сохранить настройки ботов");
   private static final String ЩЖж = new String("bot-settings.json");
   private static final String ЩЖщ = new String("Не удалось загрузить настройки ботов");
   private static final String ЩЖ7 = new String("bot-chat.json");
   private static final String ЩЖl = new String("Не удалось загрузить историю чатов ботов");
   private static final String ЩЖо = new String("••••");
   private static final String ЩЖЪ = new String("^→ /(?i:login|log|l|register|reg)\\s.*");
   private static final String ЩЖй = new String("→ [Команда авторизации]");
   private static final String ЩЖЯ = new String("HH:mm:ss");
   private static final String ЩЖЦ = new String("bot-chat.json");
   private static final String ЩЖ4 = new String("В группе нет ботов");
   private static final String ЩЖя = new String("start");
   private static final String ЩЖ5 = new String("stop");
   private static final String ЩЖэ = new String("chat");
   private static final String ЩЖ2 = new String("Действие группы: start, stop, chat");
   private static final String ЩЖ6 = new String("Нет профилей для распределения прокси");
   private static final String ЩЖ8 = new String("Перед распределением прокси отключи ботов группы");
   private static final String ЩЖю = new String("Не удалось сохранить распределение прокси");
   private static final String ЩЖм = new String("Не проверен");
   private static final String ЩЖь = new String("Для этого бота прокси выключен");
   private static final String ЩЖи = new String("Проверяется…");
   private static final String ЩЖе = new String("Проверяется…");
   private static final String ЩЖМ = new String("Bot proxy check");
   private static final String ЩЖЫ = new String("Некорректные координаты");
   private static final double ЩЖч = 3.0E7;
   private static final double ЩЖп = 3.0E7;
   private static final String ЩЖБ = new String("Нет туннеля до сервера: проверь адрес, авторизацию и доступность прокси");
   private static final long ЩЖ诶 = 1000000L;
   private static final String ЩЖ西 = new String("Профиль бота не найден");
   private static final String ЩЖК = new String("*");
   private static final String ЩЖ弟 = new String("all");
   private static final String ЩЖО = new String("*");
   private static final String ЩЖВ = new String("all");
   private static final BotSessionManager field_41d__C_0zMj2RMMYqjeJIkH_iwmmks = new BotSessionManager();

   public void ни(String var1) {
      this.Щ4 = var1;
   }

   public LocalPlayer method_41a__LocalPlayer_w4tbgu(String var1) {
      BotSession var2 = this.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var1);
      return var2 != null && var2.world().isReady() ? var2.world().player : null;
   }

   public void К(String var1, double var2, String var4) {
      this.method_41a__rpp1dTKyPPBFM5Qe_cvw0er(var1).autoMessage(var2, var4);
      ChatMessages.show("Бот " + var1 + ": сообщение каждые " + var2 + " с");
   }

   public void нв(String var1) {
      this.lс();
      this.field_417__zNYywyWgYTJXBJsr_1gdrx58.ьс(var1);
      BotSessionManager.SavedBot var2 = this.Ес.get(var1.toLowerCase(Locale.ROOT));
      if (var2 == null) {
         ChatMessages.show(Localization.translate(ЩгO));
      } else {
         BotSession var3 = this.Еа.remove(var1.toLowerCase(Locale.ROOT));
         if (var3 != null) {
            var3.close(Localization.translate(ЩгТ));
            var3.world().closeWorld();
         }

         this.е(var2.nickname(), var2.address());
      }
   }

   private static long К(JsonObject var0) {
      try {
         return var0.has(ЩЖЛ) && !var0.get(ЩЖO).isJsonNull() ? Math.max(0L, var0.get(ЩЖТ).getAsLong()) : 0L;
      } catch (RuntimeException var2) {
         return 0L;
      }
   }

   public void l1() {
      this.field_417__C_0zMj2RMMYqjeJIkH_MKbj6BKPJi3NIWX5_19ujlsk = null;
      this.lч();
   }

   public void нl(String var1) {
      this.method_41a__rpp1dTKyPPBFM5Qe_cvw0er(var1).startStaffSearch();
      ChatMessages.show("Бот " + var1 + ": поиск стаффа запущен. Остановить: .bot stop " + var1);
   }

   private void l0() {
      for (BotSession var2 : List.copyOf(this.Еа.values())) {
         var2.world().drainTasks();
      }
   }

   public static BotSessionManager method_418__C_0zMj2RMMYqjeJIkH_iwmmks() {
      return field_41d__C_0zMj2RMMYqjeJIkH_iwmmks;
   }

   public void К(String var1, double var2, double var4, double var6) {
      BotClientWorld var8 = this.method_41a__s2o6cfOQYKyHwVPM_as7pum(var1);
      if (var8 != null) {
         if (!Double.isFinite(var2) || !Double.isFinite(var4) || !Double.isFinite(var6) || Math.abs(var2) > 3.0E7 || Math.abs(var6) > 3.0E7) {
            throw new IllegalArgumentException(ЩЖЫ);
         }

         if (BotWorldContexts.isVisible(var8)) {
            BotWorldContexts.restorePrimary();
         }

         BotWorldContexts.run(var8, var8.baritone::cancel);
         BotWorldContexts.run(var8, var8.actions::stopBreaking);
         var8.input.come(new Vec3(var2, var4, var6));
      }
   }

   private boolean ИМ() {
      JsonArray var1 = new JsonArray();

      for (BotSessionManager.SavedBot var3 : this.Ес.values()) {
         JsonObject var4 = new JsonObject();
         var4.addProperty(ЩЖД, var3.nickname());
         var4.addProperty(ЩЖШ, var3.address());
         var4.addProperty(ЩЖР, var3.group());
         var4.addProperty(ЩЖз, var3.password());
         var4.addProperty(ЩЖр, var3.autoLogin());
         var4.addProperty(ЩЖГ, var3.addedAt());
         if (var3.proxy() != null) {
            BotProxySettings var5 = var3.proxy();
            JsonObject var6 = new JsonObject();
            var6.addProperty(ЩЖт, var5.type().name());
            var6.addProperty(ЩЖА, var5.host());
            var6.addProperty(ЩЖг, var5.port());
            var6.addProperty(ЩЖЖ, var5.username());
            var6.addProperty(ЩЖЭ, var5.password());
            var4.add(ЩЖЙ, var6);
         }

         var1.add(var4);
      }

      Path var9 = this.method_449__Path_cmjjww();
      Path var10 = var9.resolveSibling(ЩЖФ);

      try {
         Files.createDirectories(var9.getParent());
         Files.writeString(var10, new GsonBuilder().setPrettyPrinting().create().toJson(var1));

         try {
            Files.move(var10, var9, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
         } catch (AtomicMoveNotSupportedException var7) {
            Files.move(var10, var9, StandardCopyOption.REPLACE_EXISTING);
         }

         return true;
      } catch (IOException var81) {
         LoggerFactory.getLogger(BotSessionManager.class).warn(ЩЖЮ, var81);
         ChatMessages.show(Localization.translate(ЩЖъ));
         return false;
      }
   }

   private void lс() {
      if (!this.НЖ) {
         this.НЖ = true;
         this.lЙ();
         Path var1 = this.method_449__Path_cmjjww();
         if (Files.isRegularFile(var1)) {
            try (BufferedReader var2 = Files.newBufferedReader(var1)) {
               for (JsonElement var4 : JsonParser.parseReader(var2).getAsJsonArray()) {
                  try {
                     JsonObject var5 = var4.getAsJsonObject();
                     String var6 = var5.get(Щг1).getAsString();
                     String var7 = var5.get(Щгн).getAsString();
                     BotProxySettings var8 = null;
                     if (var5.has(Щг_) && !var5.get(Щг0).isJsonNull()) {
                        JsonObject var9 = var5.getAsJsonObject(Щгу);
                        var8 = new BotProxySettings(
                           BotProxySettings.Type.valueOf(var9.get(ЩгI).getAsString()),
                           var9.get(Щгы).getAsString(),
                           var9.get(Щгш).getAsInt(),
                           var9.has(Щгц) ? var9.get(ЩЖЕ).getAsString() : "",
                           var9.has(ЩЖЗ) ? var9.get(ЩЖН).getAsString() : ""
                        );
                     }

                     if (var6.matches(ЩЖЩ) && ServerAddress.isValidAddress(var7)) {
                        this.Ес
                           .putIfAbsent(
                              var6.toLowerCase(Locale.ROOT),
                              new BotSessionManager.SavedBot(
                                 var6,
                                 var7,
                                 var8,
                                 var5.has(ЩЖа) ? var5.get(ЩЖс).getAsString() : "",
                                 var5.has(ЩЖх) ? var5.get(ЩЖ必).getAsString() : "",
                                 var5.has(ЩЖП) && var5.get(ЩЖф).getAsBoolean(),
                                 К(var5)
                              )
                           );
                     }
                  } catch (RuntimeException var11) {
                  }
               }
            } catch (RuntimeException | IOException var131) {
               LoggerFactory.getLogger(BotSessionManager.class).warn(ЩЖл, var131);
            }
         }
      }
   }

   private BotSessionManager() {
      ClientTickEvents.START_CLIENT_TICK.register((StartTick)var1 -> this.l0());
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)var1 -> this.lР());
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var1 -> this.lг());
      ClientLifecycleEvents.CLIENT_STARTED.register((ClientStarted)var1 -> {
         try {
            this.lк();
         } catch (IllegalArgumentException var3) {
            ChatMessages.show(var3.getMessage());
         }
      });
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(var1, var2) -> {
         if (!(var1.getConnection() instanceof BotNetworkConnection)) {
            this.lг();
         }
      });
   }

   public String Ъ(String var1) {
      return this.Ех.getOrDefault(var1.toLowerCase(Locale.ROOT), "");
   }

   public void lк() {
      try {
         this.field_417__C_6SMhqrznSWzVg0yL_ZAeUEVC0q7DDhXcg_banaj8 = BotMacroEngine.ф(this.method_5f1f__Path_cmjjww());
      } catch (Exception var2) {
         throw new IllegalArgumentException("Не удалось загрузить bot-macros.json: " + var2.getMessage());
      }
   }

   private Path method_449__Path_cmjjww() {
      return Minecraft.getInstance().gameDirectory.toPath().resolve(ЩгХ);
   }

   private void lЛ() {
      if (this.Нг) {
         try {
            AtomicJsonWriter.write(this.method_449__Path_cmjjww().resolveSibling(ЩЖЦ), this.ЕП);
            this.Нг = false;
         } catch (IOException var2) {
         }
      }
   }

   public List<BotSessionManager.CaptchaLink> method_42b__List_1wvunsu() {
      ArrayList var1 = new ArrayList();
      if (this.field_417__C_0zMj2RMMYqjeJIkH_MKbj6BKPJi3NIWX5_19ujlsk != null) {
         var1.add(this.field_417__C_0zMj2RMMYqjeJIkH_MKbj6BKPJi3NIWX5_19ujlsk);
      }

      var1.addAll(this.П);
      return List.copyOf(var1);
   }

   public void Ф(BackgroundClientOptions options) {
      options.normalize();

      try {
         AtomicJsonWriter.write(this.method_449__Path_cmjjww().resolveSibling(ЩЖЧ), options);
         this.options = options;
         if (!options.autoReconnect) {
            this.Еф.clear();
         } else {
            this.Еф.keySet().removeIf(var2 -> this.Ел.getOrDefault(var2, 0) >= options.reconnectAttempts);
         }
      } catch (IOException var3) {
         throw new IllegalStateException(ЩЖв, var3);
      }
   }

   public PlayerSkin method_41a__PlayerSkin_xxhz81(String var1) {
      String var2 = var1.toLowerCase(Locale.ROOT);
      BotSession var3 = this.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var1);
      LocalPlayer var4 = var3 != null && !var3.isClosed() ? var3.world().player : null;
      ClientPacketListener var5 = var4 == null ? BotWorldContexts.getPrimaryConnection() : var4.connection;
      PlayerInfo var6 = var5 == null ? null : var5.getPlayerInfo(var1);
      if (var6 != null) {
         PlayerSkin var7 = var6.getSkin();
         this.Е必.put(var2, var7);
         return var7;
      } else {
         return this.Е必
            .computeIfAbsent(var2, var1xx -> DefaultPlayerSkin.get(UUID.nameUUIDFromBytes(("OfflinePlayer:" + var1).getBytes(StandardCharsets.UTF_8))));
      }
   }

   public void К(String var1, String var2, String var3, BotProxySettings var4) {
      this.lс();
      BotSessionManager.SavedBot var5 = var1 == null ? null : this.Ес.get(var1.toLowerCase(Locale.ROOT));
      this.К(var1, var2, var3, var4, var5 == null ? "" : var5.group(), var5 == null ? "" : var5.password(), var5 != null && var5.autoLogin());
   }

   public void lф() {
      if (!this.field_417__Y9tnE29HFpz5Ry43_1pxmmtz._7()) {
         throw new IllegalStateException(Щг必);
      } else {
         this.field_417__Y9tnE29HFpz5Ry43_1pxmmtz.l9(ЩгП);
      }
   }

   public void lз() {
      if (this.field_417__C_0zMj2RMMYqjeJIkH_MKbj6BKPJi3NIWX5_19ujlsk != null) {
         this.field_417__C_0zMj2RMMYqjeJIkH_MKbj6BKPJi3NIWX5_19ujlsk.session().launchCaptcha(this.field_417__C_0zMj2RMMYqjeJIkH_MKbj6BKPJi3NIWX5_19ujlsk.url());
      }
   }

   public Identifier method_418__Identifier_1cexznr(String var1) {
      return this.method_41a__PlayerSkin_xxhz81(var1).body().texturePath();
   }

   public void l(String var1, String var2, String var3) {
      this.lс();
      BotSessionManager.SavedBot var4 = var1 == null ? null : this.Ес.get(var1.toLowerCase(Locale.ROOT));
      this.К(var1, var2, var3, var4 == null ? null : var4.proxy());
   }

   public void lД() {
      this.field_417__zNYywyWgYTJXBJsr_1gdrx58.ыЮ();
   }

   public void нЗ(String var1) {
      this.field_417__zNYywyWgYTJXBJsr_1gdrx58.ьс(var1);
      this.field_417__Y9tnE29HFpz5Ry43_1pxmmtz.lЖ(var1);
      String var2 = var1.toLowerCase(Locale.ROOT);
      this.Еф.remove(var2);
      this.Ел.remove(var2);
      this.ЕД.remove(var2);
      BotSession var3 = this.Еа.remove(var1.toLowerCase(Locale.ROOT));
      if (var3 != null && !var3.isClosed()) {
         this.ЕШ.put(var2, Localization.translate(Щгъ));
         var3.close(Localization.translate(ЩгЛ));
         var3.world().closeWorld();
      } else {
         ChatMessages.show(Localization.translate(ЩгФ) + var1 + Localization.translate(ЩгЮ));
      }
   }

   public BotSession method_418__rpp1dTKyPPBFM5Qe_cvw0er(String var1) {
      return this.Еа.get(var1.toLowerCase(Locale.ROOT));
   }

   public void Ц(String var1, String var2) {
      this.method_41a__rpp1dTKyPPBFM5Qe_cvw0er(var1).autoFish(var2);
      ChatMessages.show("Бот " + var1 + ": авторыбалка " + var2 + " включена");
   }

   public Path method_5f1f__Path_cmjjww() {
      return Minecraft.getInstance().gameDirectory.toPath().resolve(ЩгЩ);
   }

   public int method_431__int(String var1, String var2) {
      List<BotProxySettings> var3 = ProxyListParser.parse(var1);
      List<BotSessionManager.SavedBot> var4 = this.method_412__List_1wvunsu()
         .stream()
         .filter(var1x -> var2.equals(ЩЖК) || var2.equalsIgnoreCase(ЩЖ弟) || var1x.group().equalsIgnoreCase(var2))
         .toList();
      if (var4.isEmpty()) {
         throw new IllegalArgumentException(ЩЖ6);
      } else if (var3.size() < var4.size()) {
         throw new IllegalArgumentException("Нужно не меньше " + var4.size() + " прокси: по одному на бота");
      } else if (var4.stream().anyMatch(var1x -> {
         BotSession var2x = this.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var1x.nickname());
         return var2x != null && !var2x.isClosed();
      })) {
         throw new IllegalArgumentException(ЩЖ8);
      } else {
         LinkedHashMap<String, BotSessionManager.SavedBot> var5 = new LinkedHashMap<>(this.Ес);

         for (int var6 = 0; var6 < var4.size(); var6++) {
            BotSessionManager.SavedBot var7 = var4.get(var6);
            this.Ес
               .put(
                  var7.nickname().toLowerCase(Locale.ROOT),
                  new BotSessionManager.SavedBot(
                     var7.nickname(), var7.address(), var3.get(var6), var7.group(), var7.password(), var7.autoLogin(), var7.addedAt()
                  )
               );
         }

         if (!this.ИМ()) {
            this.Ес.clear();
            this.Ес.putAll(var5);
            throw new IllegalStateException(ЩЖю);
         } else {
            return var4.size();
         }
      }
   }

   public void К(String var1, String var2, int var3, int var4, int var5) {
      BotClientWorld var6 = this.method_41a__s2o6cfOQYKyHwVPM_as7pum(var1);
      if (var6 != null) {
         BotWorldContexts.run(var6, var6.baritone::cancel);
         BotWorldContexts.run(var6, () -> var6.actions.execute(var2, var3, var4, var5));
      }
   }

   public List<String> l(String var1) {
      this.lс();
      ArrayDeque<String> var2 = this.ЕП.get(var1.toLowerCase(Locale.ROOT));
      return var2 == null ? List.of() : List.copyOf(var2);
   }

   public List<String> method_42d__List_1wvunsu() {
      if (this.field_417__C_6SMhqrznSWzVg0yL_ZAeUEVC0q7DDhXcg_banaj8 == null) {
         this.lк();
      }

      return this.field_417__C_6SMhqrznSWzVg0yL_ZAeUEVC0q7DDhXcg_banaj8.macros().keySet().stream().sorted().toList();
   }

   public void нм(String var1) {
      this.ЕП.remove(var1.toLowerCase(Locale.ROOT));
      this.Нг = true;
   }

   void К(BotSession var1) {
      Minecraft.getInstance()
         .execute(
            () -> {
               this.П.removeIf(var1xxx -> var1xxx.session() == var1);
               if (this.field_417__C_0zMj2RMMYqjeJIkH_MKbj6BKPJi3NIWX5_19ujlsk != null
                  && this.field_417__C_0zMj2RMMYqjeJIkH_MKbj6BKPJi3NIWX5_19ujlsk.session() == var1) {
                  this.field_417__C_0zMj2RMMYqjeJIkH_MKbj6BKPJi3NIWX5_19ujlsk = null;
                  this.lч();
               }
            }
         );
   }

   public void нэ(String var1) {
      BotSession var2 = this.method_418__rpp1dTKyPPBFM5Qe_cvw0er(this.Щ4);
      if (var2 != null && !var2.isClosed()) {
         this.в(var2.nickname(), var1);
      } else {
         List<BotSession> var3 = this.Еа.values().stream().filter(var0 -> !var0.isClosed()).toList();
         if (var3.size() != 1) {
            throw new IllegalStateException("Выбери бота в меню или используй .bot baritone nick " + var1);
         }

         this.в(var3.getFirst().nickname(), var1);
      }
   }

   public void в(String var1, String var2) {
      BotClientWorld var3 = this.method_41a__s2o6cfOQYKyHwVPM_as7pum(var1);
      if (var3 != null) {
         if (BotWorldContexts.isVisible(var3)) {
            BotWorldContexts.restorePrimary();
         }

         BotWorldContexts.run(var3, () -> {
            var3.actions.stopBreaking();
            var3.input.stop();
            var3.baritone.executeCommand(var2);
         });
         this.И(var1, "Baritone: " + var2, false);
      }
   }

   private void К(String var1, String var2, boolean var3) {
      this.lс();
      if (this.field_417__C_6SMhqrznSWzVg0yL_ZAeUEVC0q7DDhXcg_banaj8 == null) {
         try {
            this.lк();
         } catch (IllegalArgumentException var11) {
            ChatMessages.show(var11.getMessage());
         }
      }

      if (var1.equalsIgnoreCase(ЩгД)) {
         ChatMessages.show(ЩгШ);
      } else if (!var1.matches(ЩгР)) {
         ChatMessages.show(Localization.translate(Щгз));
      } else {
         String var4 = var1.toLowerCase(Locale.ROOT);
         this.field_417__zNYywyWgYTJXBJsr_1gdrx58.ьс(var1);
         if (var3) {
            this.Еф.remove(var4);
            this.Ел.remove(var4);
            this.ЕД.remove(var4);
         }

         BotSession var5 = this.Еа.get(var4);
         if (var5 != null && !var5.isClosed()) {
            ChatMessages.show(Localization.translate(Щгр) + var1 + Localization.translate(ЩгГ));
         } else {
            Minecraft var6 = Minecraft.getInstance();
            if (var2 == null) {
               if (var6.getConnection() == null || var6.getCurrentServer() == null) {
                  ChatMessages.show(Localization.translate(Щгт) + var1 + " ip[:port]");
                  return;
               }

               var2 = var6.getCurrentServer().ip;
            }

            if (!var2.isBlank() && ServerAddress.isValidAddress(var2)) {
               ServerAddress var7 = ServerAddress.parseString(var2);
               if (var7.getPort() >= 1 && var7.getPort() <= 65535) {
                  BotSessionManager.SavedBot var8 = this.Ес.get(var4);
                  BotProxySettings var9 = var8 == null ? null : var8.proxy();
                  BotSession var10 = new BotSession(
                     var1,
                     var7,
                     var9,
                     var3x -> var6.execute(() -> this.И(var1, var3x, false)),
                     var3x -> var6.execute(() -> this.И(var1, var3x, true)),
                     var8 == null ? "" : var8.password(),
                     var8 != null && var8.autoLogin()
                  );
                  var10.attachWorld(new BotClientWorld(var10));
                  var10.componentFeedback(var3x -> var6.execute(() -> this.К(var1, var3x)));
                  this.Еа.put(var4, var10);
                  this.Ес
                     .put(
                        var4,
                        new BotSessionManager.SavedBot(
                           var1,
                           var2,
                           var9,
                           var8 == null ? "" : var8.group(),
                           var8 == null ? "" : var8.password(),
                           var8 != null && var8.autoLogin(),
                           var8 == null ? System.currentTimeMillis() : var8.addedAt()
                        )
                     );
                  this.ИМ();
                  this.Ех.remove(var4);
                  ChatMessages.show(Localization.translate(ЩгЭ) + var1 + Localization.translate(ЩгЙ) + var2 + "…");
                  var10.start();
               } else {
                  ChatMessages.show(Localization.translate(ЩгЖ));
               }
            } else {
               ChatMessages.show(Localization.translate(ЩгА));
            }
         }
      }
   }

   public void К(String var1, String var2, String var3, BotProxySettings var4, String var5, String var6, boolean var7) {
      this.lс();
      var2 = var2.trim();
      if (var2.equalsIgnoreCase(ЩгК)) {
         throw new IllegalArgumentException(Щг弟);
      } else {
         var3 = var3.trim();
         if (!var2.matches(ЩгО)) {
            throw new IllegalArgumentException(Localization.translate(ЩгВ));
         } else if (!var3.isBlank() && ServerAddress.isValidAddress(var3)) {
            int var8 = ServerAddress.parseString(var3).getPort();
            if (var8 >= 1 && var8 <= 65535) {
               String var9 = var2.toLowerCase(Locale.ROOT);
               String var10 = var1 == null ? "" : var1.toLowerCase(Locale.ROOT);
               var5 = var5.trim();
               if (var5.length() > 32 || var5.chars().anyMatch(Character::isWhitespace)) {
                  throw new IllegalArgumentException(ЩгС);
               } else if (var6.length() > 100 || var6.chars().anyMatch(Character::isWhitespace)) {
                  throw new IllegalArgumentException(Щгд);
               } else if (var7 && var6.isEmpty()) {
                  throw new IllegalArgumentException(ЩгИ);
               } else if (!var9.equals(var10) && this.Ес.containsKey(var9)) {
                  throw new IllegalArgumentException(Localization.translate(Щг9));
               } else {
                  BotSession var11 = this.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var10);
                  if (var11 != null && !var11.isClosed()) {
                     throw new IllegalArgumentException(Localization.translate(Щгк));
                  } else {
                     LinkedHashMap<String, BotSessionManager.SavedBot> var12 = new LinkedHashMap<>(this.Ес);
                     BotSessionManager.SavedBot var13 = this.Ес.get(var10);
                     if (!var10.isEmpty()) {
                        this.Ес.remove(var10);
                     }

                     this.Ес
                        .put(
                           var9,
                           new BotSessionManager.SavedBot(var2, var3, var4, var5, var6, var7, var13 == null ? System.currentTimeMillis() : var13.addedAt())
                        );
                     if (!this.ИМ()) {
                        this.Ес.clear();
                        this.Ес.putAll(var12);
                        throw new IllegalStateException(Localization.translate(Щг3));
                     } else {
                        this.Еф.remove(var10);
                        this.Ел.remove(var10);
                     }
                  }
               }
            } else {
               throw new IllegalArgumentException(Localization.translate(Щгб));
            }
         } else {
            throw new IllegalArgumentException(Localization.translate(ЩгЬ));
         }
      }
   }

   private BotSession method_41a__rpp1dTKyPPBFM5Qe_cvw0er(String var1) {
      BotSession var2 = this.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var1);
      if (var2 != null && !var2.isClosed()) {
         return var2;
      } else {
         throw new IllegalStateException("Бот не подключён: " + var1);
      }
   }

   public void нЦ(String var1) {
      ChatMessages.show("Бот " + var1 + ": " + this.method_41a__rpp1dTKyPPBFM5Qe_cvw0er(var1).macroStatus());
   }

   public void lЭ() {
      BotWorldContexts.restorePrimary();
      ChatMessages.show(Localization.translate(Щгж));
   }

   public String ш(String var1) {
      return this.ЕР.getOrDefault(var1.toLowerCase(Locale.ROOT), ЩЖм);
   }

   public void е(String var1, String var2, String var3) {
      List<BotSessionManager.SavedBot> var4 = this.method_412__List_1wvunsu()
         .stream()
         .filter(var1xx -> var1.equals(ЩЖО) || var1.equalsIgnoreCase(ЩЖВ) || var1xx.group().equalsIgnoreCase(var1))
         .toList();
      if (var4.isEmpty()) {
         throw new IllegalArgumentException(ЩЖ4);
      } else {
         for (BotSessionManager.SavedBot var6 : var4) {
            switch (var2) {
               case "start":
                  BotSession var10 = this.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var6.nickname());
                  if (var10 == null || var10.isClosed()) {
                     this.нв(var6.nickname());
                  }
                  break;
               case "stop":
                  if (this.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var6.nickname()) != null || this.Еф.containsKey(var6.nickname().toLowerCase(Locale.ROOT))) {
                     this.нЗ(var6.nickname());
                  }
                  break;
               case "chat":
                  BotSession var9 = this.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var6.nickname());
                  if (var9 != null && var9.isInPlay()) {
                     this.Ф(var6.nickname(), var3);
                  }
                  break;
               default:
                  throw new IllegalArgumentException(ЩЖ2);
            }
         }
      }
   }

   private BotClientWorld method_41a__s2o6cfOQYKyHwVPM_as7pum(String var1) {
      BotSession var2 = this.Еа.get(var1.toLowerCase(Locale.ROOT));
      if (var2 == null || var2.isClosed()) {
         ChatMessages.show(Localization.translate(Щгю) + var1 + Localization.translate(Щгм));
         return null;
      } else if (!var2.world().isReady()) {
         ChatMessages.show(Localization.translate(Щгь) + var2.world().getLoadingStatus());
         return null;
      } else {
         return var2.world();
      }
   }

   private void lР() {
      for (BotSession var2 : List.copyOf(this.Еа.values())) {
         var2.tick();
         var2.world().tick();
      }

      long var11 = System.currentTimeMillis();

      for (Entry var4 : List.copyOf(this.Еа.entrySet())) {
         String var5 = (String)var4.getKey();
         BotSession var6 = (BotSession)var4.getValue();
         if (var6.isClosed()) {
            this.ЕШ.put(var5, var6.disconnectReason());
            this.ЕД.remove(var5);
            this.Еа.remove(var5);
            var6.world().closeWorld();
            if (this.options.autoReconnect && var6.canRetry() && this.Ес.containsKey(var5)) {
               int var7 = this.Ел.getOrDefault(var5, 0);
               if (var7 < this.options.reconnectAttempts) {
                  this.Еф.put(var5, var11 + (long)this.options.reconnectDelaySeconds * 1000L);
                  this.И(
                     var6.nickname(),
                     "Переподключение через " + this.options.reconnectDelaySeconds + " с, попытка " + (var7 + 1) + "/" + this.options.reconnectAttempts,
                     false
                  );
               } else {
                  this.И(var6.nickname(), Щгч, false);
               }
            }
         } else if (var6.isInPlay()) {
            long var15 = this.ЕД.computeIfAbsent(var5, var2x -> var11);
            if (var11 - var15 >= 30000L) {
               this.Ел.remove(var5);
            }
         }
      }

      if (!this.options.autoReconnect) {
         this.Еф.clear();
      }

      for (Entry var13 : List.copyOf(this.Еф.entrySet())) {
         if ((Long)var13.getValue() <= var11) {
            this.Еф.remove(var13.getKey());
            BotSessionManager.SavedBot var14 = this.Ес.get(var13.getKey());
            if (var14 != null) {
               this.Ел.merge((String)var13.getKey(), 1, Integer::sum);
               this.К(var14.nickname(), var14.address(), false);
            }
         }
      }

      this.П.removeIf(var1 -> this.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var1.nickname()) != var1.session() || var1.session().isClosed());
      if (this.field_417__C_0zMj2RMMYqjeJIkH_MKbj6BKPJi3NIWX5_19ujlsk != null
         && (
            this.field_417__C_0zMj2RMMYqjeJIkH_MKbj6BKPJi3NIWX5_19ujlsk.session().isClosed()
               || this.method_418__rpp1dTKyPPBFM5Qe_cvw0er(this.field_417__C_0zMj2RMMYqjeJIkH_MKbj6BKPJi3NIWX5_19ujlsk.nickname())
                  != this.field_417__C_0zMj2RMMYqjeJIkH_MKbj6BKPJi3NIWX5_19ujlsk.session()
         )) {
         this.field_417__C_0zMj2RMMYqjeJIkH_MKbj6BKPJi3NIWX5_19ujlsk = null;
      }

      this.lч();
      if (++this.аl >= 100) {
         this.аl = 0;
         this.lЛ();
      }

      BotWorldContexts.tickPrimary();

      try {
         this.field_417__zNYywyWgYTJXBJsr_1gdrx58.ыП();
      } catch (RuntimeException var10) {
         this.field_417__zNYywyWgYTJXBJsr_1gdrx58.ы衣();
         ChatMessages.show("Автозаход остановлен: " + var10.getMessage());
      }

      try {
         this.field_417__Y9tnE29HFpz5Ry43_1pxmmtz.Щ诶();
      } catch (RuntimeException var9) {
         this.field_417__Y9tnE29HFpz5Ry43_1pxmmtz.l9("Ферма голов остановлена: " + var9.getMessage());
      }
   }

   public String КШ() {
      ClientPacketListener var1 = BotWorldContexts.getPrimaryConnection();
      ServerData var2 = var1 == null ? null : var1.getServerData();
      return var2 == null ? "" : var2.ip;
   }

   public void нц(String var1) {
      BotClientWorld var2 = this.method_41a__s2o6cfOQYKyHwVPM_as7pum(var1);
      if (var2 != null) {
         BotWorldContexts.control(var2);
         ChatMessages.show(Localization.translate(ЩгЧ) + var1 + Localization.translate(Щгв));
      }
   }

   public void method_431__void(String var1, String var2) {
      if (this.field_417__C_6SMhqrznSWzVg0yL_ZAeUEVC0q7DDhXcg_banaj8 == null) {
         this.lк();
      }

      List<BotMacroEngine.MacroStep> var3 = this.field_417__C_6SMhqrznSWzVg0yL_ZAeUEVC0q7DDhXcg_banaj8.macros().get(var2);
      if (var3 == null) {
         throw new IllegalArgumentException("Макрос не найден: " + var2);
      } else {
         BotSession var4 = this.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var1);
         if (var4 != null && !var4.isClosed()) {
            var4.enqueueMacro(var3);
            ChatMessages.show("Бот " + var1 + ": макрос " + var2 + " добавлен в очередь");
         } else {
            throw new IllegalStateException("Бот не подключён: " + var1);
         }
      }
   }

   void И(String var1, String var2, boolean var3) {
      this.К(var1, var2, var3, null);
   }

   public List<BotSession> method_433__List_1wvunsu() {
      return this.Еа.values().stream().filter(var0 -> !var0.isClosed()).toList();
   }

   public BackgroundClientOptions getOptions() {
      this.lс();
      return this.options;
   }

   public void е(String var1, String var2) {
      this.К(var1, var2, true);
   }

   void К(BotSession var1, String var2) {
      Minecraft.getInstance().execute(() -> {
         if (!var1.isClosed() && this.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var1.nickname()) == var1) {
            this.П.add(new BotSessionManager.CaptchaLink(var1.nickname(), var1, var2));
            this.lч();
         }
      });
   }

   public void К(String var1, int var2) {
      ArrayList<String> var3 = new ArrayList<>();
      if (var1.equalsIgnoreCase(Щгс)) {
         for (BotSession var5 : this.method_433__List_1wvunsu()) {
            var3.add(var5.nickname());
         }
      } else {
         BotSession var6 = this.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var1);
         if (var6 == null || var6.isClosed()) {
            throw new IllegalStateException("Бот не подключён: " + var1);
         }

         var3.add(var6.nickname());
      }

      if (var3.isEmpty()) {
         throw new IllegalStateException(Щгх);
      } else {
         for (String var8 : var3) {
            this.field_417__zNYywyWgYTJXBJsr_1gdrx58.ьс(var8);
         }

         this.field_417__Y9tnE29HFpz5Ry43_1pxmmtz.l(var3, var2);
      }
   }

   public boolean с(String var1) {
      BotSession var2 = this.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var1);
      return var2 != null && BotWorldContexts.isVisibleOrLoading(var2.world());
   }

   public void нУ(String var1) {
      this.lс();
      this.field_417__zNYywyWgYTJXBJsr_1gdrx58.ьс(var1);
      BotSession var2 = this.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var1);
      String var3 = var1.toLowerCase(Locale.ROOT);
      LinkedHashMap<String, BotSessionManager.SavedBot> var4 = new LinkedHashMap<>(this.Ес);
      this.Ес.remove(var3);
      if (!this.ИМ()) {
         this.Ес.clear();
         this.Ес.putAll(var4);
         throw new IllegalStateException(Localization.translate(Щг衣));
      } else {
         if (var2 != null && !var2.isClosed()) {
            this.нЗ(var1);
         }

         this.Еф.remove(var3);
         this.Ел.remove(var3);
         this.ЕП.remove(var3);
         this.ЕШ.remove(var3);
         this.Нг = true;
         this.Ех.remove(var3);
         this.Е必.remove(var3);
      }
   }

   public void З(String var1, String var2) {
      BotClientWorld var3 = this.method_41a__s2o6cfOQYKyHwVPM_as7pum(var1);
      if (var3 != null) {
         BotWorldContexts.run(var3, var3.baritone::cancel);
         if (var2.equals(ЩгЯ)) {
            BotWorldContexts.run(var3, var3.actions::stopBreaking);
            var3.input.stop();
            ChatMessages.show(Localization.translate(ЩгЦ) + var1 + Localization.translate(Щг4));
         } else {
            LocalPlayer var4 = BotWorldContexts.getPrimaryPlayer();
            ClientPacketListener var5 = BotWorldContexts.getPrimaryConnection();
            ServerData var6 = var5 == null ? null : var5.getServerData();
            if (var4 != null
               && var6 != null
               && ServerAddress.parseString(var6.ip).equals(var3.session.serverAddress())
               && var4.level().dimension().equals(var3.level.dimension())) {
               if (BotWorldContexts.isVisible(var3)) {
                  BotWorldContexts.restorePrimary();
               }

               BotWorldContexts.run(var3, var3.actions::stopBreaking);
               if (var2.equals(Щг5)) {
                  var3.input.follow();
               } else {
                  var3.input.come(var4.position());
               }

               ChatMessages.show(Localization.translate(Щгэ) + var1 + (var2.equals(Щг2) ? Localization.translate(Щг6) : Localization.translate(Щг8)));
            } else {
               ChatMessages.show(Localization.translate(Щгя));
            }
         }
      }
   }

   private void lч() {
      if (this.field_417__C_0zMj2RMMYqjeJIkH_MKbj6BKPJi3NIWX5_19ujlsk == null && !this.П.isEmpty()) {
         while (!this.П.isEmpty()) {
            BotSessionManager.CaptchaLink var1 = this.П.removeFirst();
            if (!var1.session().isClosed() && this.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var1.nickname()) == var1.session()) {
               this.field_417__C_0zMj2RMMYqjeJIkH_MKbj6BKPJi3NIWX5_19ujlsk = var1;
               this.field_417__C_0zMj2RMMYqjeJIkH_MKbj6BKPJi3NIWX5_19ujlsk
                  .session()
                  .launchCaptcha(this.field_417__C_0zMj2RMMYqjeJIkH_MKbj6BKPJi3NIWX5_19ujlsk.url());
               break;
            }
         }
      }
   }

   public void нФ(String var1) {
      this.field_417__zNYywyWgYTJXBJsr_1gdrx58.ьс(var1);
      if (this.field_417__Y9tnE29HFpz5Ry43_1pxmmtz.Кп(var1)) {
         this.field_417__Y9tnE29HFpz5Ry43_1pxmmtz.lЖ(var1);
      }

      BotSession var2 = this.method_41a__rpp1dTKyPPBFM5Qe_cvw0er(var1);
      var2.stopAutomation();
      BotClientWorld var3 = var2.world();
      if (var3 != null) {
         var3.input.stop();
         if (var3.player != null && var3.gameMode != null) {
            BotWorldContexts.run(var3, () -> {
               var3.actions.stopBreaking();
               var3.baritone.cancel();
            });
         }
      }

      ChatMessages.show("Бот " + var1 + ": автоматические действия остановлены");
   }

   public void lЮ() {
      this.Ф(this.options);
   }

   public void method_6c__void(String var1, String var2) {
      int[] var3 = BotAutoJoinController.method_44c__intArray1(var2);
      ArrayList<String> var4 = new ArrayList<>();
      if (var1.equalsIgnoreCase(Щгф)) {
         for (BotSession var6 : this.method_433__List_1wvunsu()) {
            var4.add(var6.nickname());
         }
      } else {
         BotSession var7 = this.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var1);
         if (var7 == null || var7.isClosed()) {
            throw new IllegalStateException("Бот не подключён: " + var1);
         }

         var4.add(var7.nickname());
      }

      if (var4.isEmpty()) {
         throw new IllegalStateException(Щгл);
      } else {
         for (String var9 : var4) {
            this.field_417__Y9tnE29HFpz5Ry43_1pxmmtz.lЖ(var9);
         }

         this.field_417__zNYywyWgYTJXBJsr_1gdrx58.ь(var4, var3[0], var3[1]);
      }
   }

   public void Ф(String var1, String var2) {
      BotSession var3 = this.Еа.get(var1.toLowerCase(Locale.ROOT));
      if (var3 == null || var3.isClosed()) {
         ChatMessages.show(Localization.translate(Щгщ) + var1 + Localization.translate(Щг7));
      } else if (var3.chat(var2)) {
         this.И(var1, "→ " + var2, true);
      }
   }

   public String 诶(String var1) {
      BotSession var2 = this.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var1);
      if (var2 == null || var2.isClosed()) {
         Long var5 = this.Еф.get(var1.toLowerCase(Locale.ROOT));
         return var5 == null ? Localization.translate(ЩгЫ) : "Повтор через " + Math.max(0L, (var5 - System.currentTimeMillis() + 999L) / 1000L) + " с";
      } else if (this.с(var1)) {
         return Localization.translate(Щг西);
      } else {
         String var3 = this.field_417__zNYywyWgYTJXBJsr_1gdrx58.ьТ(var1);
         if (var3 != null) {
            return var3;
         } else {
            String var4 = this.field_417__Y9tnE29HFpz5Ry43_1pxmmtz.Кй(var1);
            if (var4 != null) {
               return var4;
            } else if (var2.world().baritone.isRunning()) {
               return var2.world().baritone.getStatus();
            } else {
               return var2.world().isReady() ? var2.world().input.status() : var2.status();
            }
         }
      }
   }

   public List<BotSessionManager.SavedBot> method_412__List_1wvunsu() {
      this.lс();
      return List.copyOf(this.Ес.values());
   }

   private void К(String var1, Component var2) {
      this.К(var1, ChatLinks.toTextWithTargets(var2), true, var2);
   }

   public String о(String var1) {
      return this.ЕШ.getOrDefault(var1.toLowerCase(Locale.ROOT), "");
   }

   List<BotMacroEngine.MacroStep> method_41a__List_1wvunsu(String var1, String var2) {
      if (this.field_417__C_6SMhqrznSWzVg0yL_ZAeUEVC0q7DDhXcg_banaj8 == null) {
         this.lк();
      }

      return this.field_417__C_6SMhqrznSWzVg0yL_ZAeUEVC0q7DDhXcg_banaj8.event(var1, var2);
   }

   public void lг() {
      Minecraft var1 = Minecraft.getInstance();
      if (!var1.isSameThread()) {
         var1.execute(this::lг);
      } else {
         this.Еф.clear();
         this.Ел.clear();
         this.ЕД.clear();
         this.П.clear();
         this.field_417__C_0zMj2RMMYqjeJIkH_MKbj6BKPJi3NIWX5_19ujlsk = null;
         this.field_417__Y9tnE29HFpz5Ry43_1pxmmtz.Щю();
         this.field_417__zNYywyWgYTJXBJsr_1gdrx58.ы衣();
         BotWorldContexts.restorePrimary();

         for (BotSession var3 : List.copyOf(this.Еа.values())) {
            this.ЕШ.put(var3.nickname().toLowerCase(Locale.ROOT), Localization.translate(Щги));
            var3.close(Localization.translate(Щге));
            var3.world().closeWorld();
         }

         this.Еа.clear();
         this.lЛ();
      }
   }

   public void не(String var1) {
      this.Ц(var1, Щга);
   }

   public List<String> method_30__List_1wvunsu() {
      return this.method_412__List_1wvunsu().stream().map(BotSessionManager.SavedBot::group).filter(var0 -> !var0.isBlank()).distinct().sorted().toList();
   }

   public void н_(String var1) {
      BotSessionManager.SavedBot var2 = this.method_412__List_1wvunsu()
         .stream()
         .filter(var1xx -> var1xx.nickname().equalsIgnoreCase(var1))
         .findFirst()
         .orElseThrow(() -> new IllegalArgumentException(ЩЖ西));
      if (var2.proxy() == null) {
         throw new IllegalArgumentException(ЩЖь);
      } else {
         String var3 = var1.toLowerCase(Locale.ROOT);
         if (!this.ш(var1).equals(ЩЖи)) {
            this.ЕР.put(var3, ЩЖе);
            Thread.ofVirtual().name(ЩЖМ).start(() -> {
               long var5 = System.nanoTime();

               String var4;
               try (
                  BotCaptchaProxyBridge var7 = new BotCaptchaProxyBridge(var2.proxy());
                  Socket var8 = var7.method_38(ServerAddress.parseString(var2.address()).getHost(), ServerAddress.parseString(var2.address()).getPort());
               ) {
                  var4 = "Доступен, " + (System.nanoTime() - var5) / 1000000L + " мс";
               } catch (Exception var15) {
                  var4 = ЩЖБ;
               }

               String var16 = var4;
               Minecraft.getInstance().execute(() -> {
                  this.ЕР.put(var3, var16);
                  this.И(var1, "Прокси: " + var16, false);
               });
            });
         }
      }
   }

   public void нр(String var1) {
      if (var1 != null && !var1.isBlank() && var1.length() <= 256 && var1.indexOf(10) < 0 && var1.indexOf(13) < 0) {
         if (var1.equals(Щго)) {
            throw new IllegalArgumentException(Localization.translate(ЩгЪ));
         } else {
            int var2 = 0;
            int var3 = 0;

            for (BotSession var5 : List.copyOf(this.Еа.values())) {
               if (var5.isInPlay() && (var5.world() == null || var5.world().isReady())) {
                  try {
                     if (var5.chat(var1)) {
                        this.И(var5.nickname(), "→ " + var1, true);
                        var2++;
                     } else {
                        var3++;
                     }
                  } catch (IllegalStateException | IllegalArgumentException var7) {
                     var3++;
                     ChatMessages.show("Бот " + var5.nickname() + ": " + var7.getMessage());
                  }
               } else {
                  var3++;
               }
            }

            ChatMessages.show(Localization.translate(Щгй) + var2 + "; пропущено: " + var3 + ".");
         }
      } else {
         throw new IllegalArgumentException(Localization.translate(Щгl));
      }
   }

   private void К(String var1, String var2, boolean var3, Component var4) {
      this.field_417__zNYywyWgYTJXBJsr_1gdrx58.Я(var1, var2);
      String var5 = var2;
      String var6 = var1.toLowerCase(Locale.ROOT);
      BotSessionManager.SavedBot var7 = this.Ес.get(var6);
      if (var7 != null) {
         if (var7 != null && !var7.password().isEmpty()) {
            var2 = var2.replace(var7.password(), ЩЖо);
         }

         if (var2.matches(ЩЖЪ)) {
            var2 = ЩЖй;
         }

         if (var2.length() > 4096) {
            var2 = var2.substring(0, 4096) + "…";
         }

         this.Ех.put(var6, var2);
         ArrayDeque<String> var8 = this.ЕП.computeIfAbsent(var6, var0 -> new ArrayDeque<>());
         var8.add("[" + LocalTime.now().format(DateTimeFormatter.ofPattern(ЩЖЯ)) + "] " + var2);
         if (var8.size() > 300) {
            var8.removeFirst();
         }

         this.Нг = true;
         if (!var3 || !this.options.hideChat) {
            ChatMessages.show(
               var4 != null && var2.equals(var5)
                  ? Component.literal("[Бот " + var1 + "] ")
                     .append(ChatLinks.mapClickEvents(var4, var2x -> BotChatClickRouter.bindClick(this.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var1), var2x)))
                  : ChatLinks.makeClickable("[Бот " + var1 + "] " + var2)
            );
         }
      }
   }

   private void lЙ() {
      Path var1 = this.method_449__Path_cmjjww().getParent();

      try {
         Path var2 = var1.resolve(ЩЖж);
         if (Files.isRegularFile(var2)) {
            BackgroundClientOptions var3 = (BackgroundClientOptions)AtomicJsonWriter.GSON.fromJson(Files.readString(var2), BackgroundClientOptions.class);
            if (var3 != null) {
               var3.normalize();
               this.options = var3;
            }
         }
      } catch (RuntimeException | IOException var9) {
         ChatMessages.show(ЩЖщ);
      }

      try {
         Path var11 = var1.resolve(ЩЖ7);
         if (Files.isRegularFile(var11)) {
            JsonObject var12 = JsonParser.parseString(Files.readString(var11)).getAsJsonObject();

            for (Entry var5 : var12.entrySet()) {
               ArrayDeque var6 = new ArrayDeque();

               for (JsonElement var8 : ((JsonElement)var5.getValue()).getAsJsonArray()) {
                  var6.add(var8.getAsString());
                  if (var6.size() > 300) {
                     var6.removeFirst();
                  }
               }

               this.ЕП.put((String)var5.getKey(), var6);
            }
         }
      } catch (RuntimeException | IOException var101) {
         ChatMessages.show(ЩЖl);
      }
   }

   public void нб(String var1) {
      BotSession var2 = this.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var1);
      if (var2 != null) {
         var2.stopMacros();
      }
   }

   public static record CaptchaLink(String nickname, BotSession session, String url) {
      @Override
      public String toString() {
         return "Капча бота " + this.nickname;
      }
   }

   public static record SavedBot(String nickname, String address, BotProxySettings proxy, String group, String password, boolean autoLogin, long addedAt) {
      public SavedBot(String var1, String var2, BotProxySettings var3, String var4, String var5, boolean var6) {
         this(var1, var2, var3, var4, var5, var6, System.currentTimeMillis());
      }

      public SavedBot(String nickname, String address, BotProxySettings proxy, String group, String password, boolean autoLogin, long addedAt) {
         addedAt = Math.max(0L, addedAt);
         this.nickname = nickname;
         this.address = address;
         this.proxy = proxy;
         this.group = group;
         this.password = password;
         this.autoLogin = autoLogin;
         this.addedAt = addedAt;
      }

      public SavedBot(String var1, String var2) {
         this(var1, var2, null, "", "", false);
      }

      public SavedBot(String var1, String var2, BotProxySettings var3) {
         this(var1, var2, var3, "", "", false);
      }

      @Override
      public String toString() {
         return this.nickname + " @ " + this.address + " [" + this.group + "]";
      }
   }
}
