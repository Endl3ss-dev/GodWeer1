package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import io.netty.channel.ChannelFuture;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientRegistryLayer;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.multiplayer.resolver.ResolvedServerAddress;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.client.multiplayer.resolver.ServerNameResolver;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.commands.arguments.ArgumentSignatures;
import net.minecraft.core.BlockPos;
import net.minecraft.core.RegistryAccess.Frozen;
import net.minecraft.network.Connection;
import net.minecraft.network.ConnectionProtocol;
import net.minecraft.network.DisconnectionDetails;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.LastSeenMessagesTracker;
import net.minecraft.network.chat.LastSeenMessages.Update;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.common.ClientboundDisconnectPacket;
import net.minecraft.network.protocol.common.ClientboundKeepAlivePacket;
import net.minecraft.network.protocol.common.ClientboundPingPacket;
import net.minecraft.network.protocol.common.ClientboundResourcePackPushPacket;
import net.minecraft.network.protocol.common.ClientboundStoreCookiePacket;
import net.minecraft.network.protocol.common.ClientboundTransferPacket;
import net.minecraft.network.protocol.common.ClientboundUpdateTagsPacket;
import net.minecraft.network.protocol.common.ServerboundClientInformationPacket;
import net.minecraft.network.protocol.common.ServerboundCustomPayloadPacket;
import net.minecraft.network.protocol.common.ServerboundKeepAlivePacket;
import net.minecraft.network.protocol.common.ServerboundPongPacket;
import net.minecraft.network.protocol.common.ServerboundResourcePackPacket;
import net.minecraft.network.protocol.common.ServerboundResourcePackPacket.Action;
import net.minecraft.network.protocol.common.custom.BrandPayload;
import net.minecraft.network.protocol.configuration.ClientboundCodeOfConductPacket;
import net.minecraft.network.protocol.configuration.ClientboundFinishConfigurationPacket;
import net.minecraft.network.protocol.configuration.ClientboundRegistryDataPacket;
import net.minecraft.network.protocol.configuration.ClientboundSelectKnownPacks;
import net.minecraft.network.protocol.configuration.ClientboundUpdateEnabledFeaturesPacket;
import net.minecraft.network.protocol.configuration.ConfigurationProtocols;
import net.minecraft.network.protocol.configuration.ServerboundFinishConfigurationPacket;
import net.minecraft.network.protocol.configuration.ServerboundSelectKnownPacks;
import net.minecraft.network.protocol.cookie.ClientboundCookieRequestPacket;
import net.minecraft.network.protocol.cookie.ServerboundCookieResponsePacket;
import net.minecraft.network.protocol.game.ClientboundBundlePacket;
import net.minecraft.network.protocol.game.ClientboundChunkBatchFinishedPacket;
import net.minecraft.network.protocol.game.ClientboundDisguisedChatPacket;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerChatPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerCombatKillPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerRotationPacket;
import net.minecraft.network.protocol.game.ClientboundRespawnPacket;
import net.minecraft.network.protocol.game.ClientboundStartConfigurationPacket;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.network.protocol.game.GameProtocols;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.network.protocol.game.ServerboundChatAckPacket;
import net.minecraft.network.protocol.game.ServerboundChatCommandPacket;
import net.minecraft.network.protocol.game.ServerboundChatCommandSignedPacket;
import net.minecraft.network.protocol.game.ServerboundChatPacket;
import net.minecraft.network.protocol.game.ServerboundChunkBatchReceivedPacket;
import net.minecraft.network.protocol.game.ServerboundClientCommandPacket;
import net.minecraft.network.protocol.game.ServerboundClientTickEndPacket;
import net.minecraft.network.protocol.game.ServerboundConfigurationAcknowledgedPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerLoadedPacket;
import net.minecraft.network.protocol.game.GameProtocols.Context;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Rot;
import net.minecraft.network.protocol.login.ClientboundCustomQueryPacket;
import net.minecraft.network.protocol.login.ClientboundHelloPacket;
import net.minecraft.network.protocol.login.ClientboundLoginCompressionPacket;
import net.minecraft.network.protocol.login.ClientboundLoginDisconnectPacket;
import net.minecraft.network.protocol.login.ClientboundLoginFinishedPacket;
import net.minecraft.network.protocol.login.ServerboundCustomQueryAnswerPacket;
import net.minecraft.network.protocol.login.ServerboundHelloPacket;
import net.minecraft.network.protocol.login.ServerboundKeyPacket;
import net.minecraft.network.protocol.login.ServerboundLoginAcknowledgedPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ClientInformation;
import net.minecraft.server.network.EventLoopGroupHolder;
import net.minecraft.util.Crypt;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.PositionMoveRotation;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class BotSession extends BotPacketListenerAdapter {
   private volatile StaffSearcherModule staffSearcherModule;
   private static final String х3Я = new String("Бот ещё не вошёл в мир");
   private static final String х3Ц = new String("Бот уже ищет стафф");
   private static final String х34 = new String("none");
   private final long field_4f__long;
   private final long field_422__long;
   private volatile String Ю;
   private volatile String ъ;
   private final Set<String> field_41d__Set_i9etj6;
   private long field_427__long;
   private static final long field_432__long = 30000000000L;
   private final String Л;
   private final ServerAddress field_417__ServerAddress_jqb4b1;
   private final Consumer<String> field_41d__Consumer_14l0c31;
   private final Consumer<String> field_429__Consumer_14l0c31;
   private volatile Consumer<Component> field_430__Consumer_14l0c31;
   private final String field_4f__String_10kvj7p;
   private final boolean l;
   private volatile String field_422__String_10kvj7p;
   private long field_436__long;
   private int field_432__int;
   private volatile String field_427__String_10kvj7p;
   private volatile boolean о;
   private final BotProxySettings botProxySettings;
   private final Object field_417__Object_yenjub;
   private static final String х3я = new String("none");
   private final Set<String> field_429__Set_i9etj6;
   private String field_432__String_10kvj7p;
   private BotCaptchaProxyBridge field_417__C_6VWDAfxVju0TxQyS_1yxpk2w;
   private volatile boolean Ъ;
   private final BotMacroEngine.RunningMacro field_417__C_6SMhqrznSWzVg0yL_NHArbHOQGuyD10ou_1enl9bq;
   private final BotAutoFishing field_417__H0557502aBtVBcS3_wbl1qa;
   private boolean й;
   private boolean Я;
   private int field_436__int;
   private boolean Ц;
   private final Map<Identifier, byte[]> х;
   private final AtomicBoolean field_429__AtomicBoolean_icsk9d;
   private final ArrayDeque<Packet<?>> field_41d__ArrayDeque_tt8jl3;
   private boolean field_34;
   private RemoteRegistryCollector registryCollector;
   private Frozen field_417__RegistryAccess_Frozen_lb8007;
   private volatile ConnectionProtocol field_417__ConnectionProtocol_1jqiakr;
   private volatile String field_436__String_10kvj7p;
   private volatile boolean я;
   private volatile BotNetworkConnection field_417__Yi1opjltHVSK2Hok_1g6gd32;
   private ChannelFuture field_417__ChannelFuture_vdv6w4;
   private volatile long field_449__long;
   private volatile boolean field_35;
   private boolean э;
   private int field_449__int;
   private LastSeenMessagesTracker field_417__LastSeenMessagesTracker_1p3ndax;
   private GameProfile field_417__GameProfile_1dl1zme;
   private FeatureFlagSet field_417__FeatureFlagSet_1fryx5e;
   private BotClientWorld botClientWorld;
   private PositionMoveRotation field_417__PositionMoveRotation_1d3j4xf;
   private static final String х35 = new String("подключается");
   private static final String х3э = new String("viafabricplus");
   private static final String х32 = new String(":");
   private static final String х36 = new String("26.2");
   private static final String х38 = new String("Без прокси");
   private static final String х3ю = new String("загружает мир");
   private static final String х3м = new String("\\n");
   private static final String х3ь = new String("\n");
   private static final String х3и = new String("[Капча — в браузере]");
   private static final String х3е = new String("\\n");
   private static final String х3М = new String("\n");
   private static final String х3ч = new String("Слишком много ссылок капчи. Переподключи бота для повторной попытки.");
   private static final String х3п = new String("§.");
   private static final String х3Ы = new String("/register");
   private static final String х3诶 = new String("/login");
   private static final String х3Б = new String("§.");
   private static final String х3西 = new String("ваш аккаунт был успешно зарегистрирован");
   private static final String х3К = new String("вы успешно авторизовались");
   private static final String х3弟 = new String("успешная авторизация");
   private static final String х3О = new String("вы успешно вошли в аккаунт");
   private static final String х3В = new String(";");
   private static final String х3У = new String("/register");
   private static final String х3б = new String("/register");
   private static final String х3С = new String("Отправлена автоматическая регистрация");
   private static final String х3д = new String("Отправлена автоматическая авторизация");
   private static final long х3Ь = 5000L;
   private static final String х3И = new String("Бот ещё не вошёл в мир.");
   private static final String х39 = new String("Сообщение должно содержать от 1 до 256 символов в одной строке.");
   private static final String х3к = new String("/");
   private static final String х33 = new String("Укажи команду после /");
   private static final String х3衣 = new String("Мир бота ещё загружается.");
   private static final String х3Х = new String("/");
   private static final String х31 = new String("Слишком много пакетов при смене протокола бота");
   private static final String х3н = new String("IN");
   private static final String х3_ = new String("Сервер требует принятия правил. Сначала зайди обычным клиентом.");
   private static final String х30 = new String("Сервер перенаправляет на ");
   private static final String х3у = new String(". Укажи этот адрес в .bot connect.");
   private static final String х3I = new String("загружает мир");
   private static final String х3ы = new String("Подключён к ");
   private static final String х3ц = new String("net.minecraft.network.protocol.game");
   private static final String х衣Е = new String("Сервер проверяет лицензию: для входа по этому нику нужен отдельный Microsoft-аккаунт.");
   private static final String х衣З = new String("Канал бота недоступен для смены протокола");
   private static final String х衣Н = new String("настраивает соединение");
   private static final float х3ш = 20.0F;
   private static final String х衣Щ = new String("fabric");
   private static final String х衣а = new String("CONFIGURATION collecting registries");
   private static final String х衣с = new String("ожидает входа в мир");
   private static final String х衣х = new String("PLAY protocols installed; waiting for join");
   private static final String х衣必 = new String("подключён");
   private static final String х衣л = new String("headless");
   private static final String х衣Д = new String("подключён");
   private static final String х衣Ш = new String("READY world loaded");
   private static final String х衣Р = new String("подключён");
   private static final long х衣П = 5000000000L;
   private static final long х衣ф = 1000000L;
   private static final String х衣р = new String("Мир бота не загрузился за 60 секунд: ");
   private static final String х衣т = new String("Сервер не завершил подключение за 30 секунд.");
   private static final String х衣А = new String("onJoin");
   private static final String х衣г = new String("onWorld");
   private static final long х衣з = 60000000000L;
   private static final String х衣Ж = new String("onAuth");
   private static final long х衣Г = 30000000000L;
   private static final String х衣Э = new String("condition");
   private static final String х衣Й = new String("ground");
   private static final String х衣Ф = new String("menu");
   private static final String х衣Ю = new String("no_menu");
   private static final String х衣ъ = new String("auth");
   private static final String х衣Л = new String("near");
   private static final String х衣O = new String("rod");
   private static final String х衣Т = new String("x");
   private static final String х衣Ч = new String("y");
   private static final String х衣в = new String("z");
   private static final String х衣ж = new String("radius");
   private static final String х衣7 = new String("{nick}");
   private static final String х衣l = new String("{server}");
   private static final String х衣о = new String("{x}");
   private static final String х衣Ъ = new String("{y}");
   private static final double х衣щ = 2.0;
   private static final String х衣й = new String("{z}");
   private static final String х衣Я = new String("Соединение с сервером потеряно.");
   private static final String х衣Ц = new String("OUT");
   private static final String х衣4 = new String("IN");
   private static final String х衣я = new String("[BOT-DEBUG] [{}#{}] [{}] +{}ms {}");
   private static final String х衣э = new String("<redacted>");
   private static final String х衣2 = new String("<redacted>");
   private static final String х衣6 = new String("отключён");
   private static final String х衣8 = new String("FAIL");
   private static final long х衣5 = 1000000L;
   private static final String х衣ю = new String("Ошибка подключения: ");
   private static final String х衣м = new String("неизвестная ошибка");
   private static final String х衣ь = new String("jump");
   private static final String х衣и = new String("look");
   private static final String х衣е = new String("turn");
   private static final String х衣М = new String("chat");
   private static final String х衣ч = new String("command");
   private static final String х衣п = new String("baritone");
   private static final String х衣Ы = new String("automsg");
   private static final String х衣诶 = new String("autofish");
   private static final String х衣Б = new String("stopmsg");
   private static final String х衣西 = new String("stopfish");
   private static final String х衣К = new String("stop_all");
   private static final String х衣弟 = new String("stop");
   private static final String х衣О = new String("follow");
   private static final String х衣В = new String("come");
   private static final String х衣Ь = new String("goto");
   private static final String х衣У = new String("interact");
   private static final String х衣б = new String("break");
   private static final String х衣С = new String("click");
   private static final String х衣д = new String("quickmove");
   private static final String х衣И = new String("move");
   private static final String х衣9 = new String("dropstack");
   private static final String х衣к = new String("use_offhand");
   private static final String х衣3 = new String("slot");
   private static final String х衣衣 = new String("yaw");
   private static final String х衣Х = new String("turn");
   private static final String х衣1 = new String("pitch");
   private static final String х衣н = new String("turn");
   private static final String х衣у = new String("text");
   private static final String х衣I = new String("text");
   private static final String х衣ы = new String("seconds");
   private static final String х衣ш = new String("text");
   private static final float х衣_ = -90.0F;
   private static final float х衣0 = 90.0F;
   private static final String х衣ц = new String("mode");
   private static final String хХЕ = new String("mode");
   private static final String хХЗ = new String("default");
   private static final String хХН = new String("stop");
   private static final String хХЩ = new String("x");
   private static final String хХа = new String("y");
   private static final String хХс = new String("z");
   private static final String хХх = new String("x");
   private static final String хХ必 = new String("y");
   private static final String хХП = new String("z");
   private static final String хХф = new String("slot");
   private static final String хХл = new String("move");
   private static final String хХД = new String("from");
   private static final String хХШ = new String("to");
   private static final String хХР = new String("drop");
   private static final String хХз = new String("slot");
   private static final String хХр = new String("slot");
   private static final String хХГ = new String("ENCRYPTION enabled");
   private static final String хХт = new String("проверяет прокси");
   private static final String хХА = new String("PROXY checking tunnel");
   private static final String хХг = new String("PROXY check failed");
   private static final String хХЖ = new String("Прокси недоступен или не пропускает соединение с сервером. Проверь адрес, порт и авторизацию.");
   private static final String хХЭ = new String("RESOLVE starting");
   private static final String хХЙ = new String("Подключение отменено.");
   private static final String хХФ = new String("входит на сервер");
   private static final String хХЮ = new String("CONNECT established; sending handshake and login hello");
   private static final String хХъ = new String("Адрес сервера не найден.");
   private static final String хХЛ = new String("CAPTCHA window closed after authentication");
   private static final String хХO = new String("Капча открыта в браузере по умолчанию.");
   private static final String хХТ = new String("SHA-256");
   private static final String хХЧ = new String("Dimasik/bot-browser");
   private static final String хХв = new String("proxy-port.txt");
   private static final String хХщ = new String("Некорректный порт браузерного прокси");
   private static final String хХ7 = new String("Капча открыта в отдельном окне через прокси бота. Профиль браузера сохранён.");
   private static final String хХl = new String("<captcha-url>");
   private static final String хХо = new String("dimasik.bot.debug");
   private static final int хХж = 65535;
   private static final String хХЪ = new String("true");
   private static final String хХй = new String("https://captcha\\.reallyworld\\.me/authorize/[^\\s'\"<>]+");
   private static final boolean field_37 = Boolean.parseBoolean(System.getProperty(хХо, хХЪ));
   private static final Logger field_417__Logger_wsispz = LoggerFactory.getLogger(BotSession.class);
   private static final AtomicLong field_417__AtomicLong_118325v = new AtomicLong();
   private static final Pattern field_430__Pattern_17u1w88 = Pattern.compile(хХй, 2);

   public void onPacketError(Packet var1, Exception var2) {
      this.debugError("PACKET handler failed: " + var1.getClass().getSimpleName(), var2);
      this.fail(var2);
   }

   void enqueueMacro(List<BotMacroEngine.MacroStep> var1) {
      this.field_417__C_6SMhqrznSWzVg0yL_NHArbHOQGuyD10ou_1enl9bq.西(var1);
   }

   ServerAddress serverAddress() {
      return this.field_417__ServerAddress_jqb4b1;
   }

   synchronized void sendGamePacket(Packet<?> var1) {
      if (this.isInPlay()) {
         this.send(var1);
      }
   }

   public boolean canRetry() {
      return this.о;
   }

   void autoMessage(double var1, String var3) {
      this.field_417__H0557502aBtVBcS3_wbl1qa.П(var1, var3, System.currentTimeMillis());
   }

   void autoFish(String var1) {
      this.field_417__H0557502aBtVBcS3_wbl1qa.зФ(var1);
   }

   void stopMacros() {
      this.field_417__C_6SMhqrznSWzVg0yL_NHArbHOQGuyD10ou_1enl9bq.хБ();
   }

   private String macroText(String var1) {
      BlockPos var2 = this.botClientWorld.player.blockPosition();
      return var1.replace(х衣7, this.Л)
         .replace(х衣l, this.address())
         .replace(х衣о, Integer.toString(var2.getX()))
         .replace(х衣Ъ, Integer.toString(var2.getY()))
         .replace(х衣й, Integer.toString(var2.getZ()));
   }

   private synchronized void tickAuth() {
      if (this.field_422__String_10kvj7p != null
         && this.botClientWorld != null
         && this.botClientWorld.isReady()
         && System.currentTimeMillis() - this.field_436__long >= 5000L) {
         String var1 = this.field_422__String_10kvj7p;
         this.field_422__String_10kvj7p = null;
         this.field_436__long = System.currentTimeMillis();
         this.field_432__int++;
         this.chat(var1 + " " + this.field_4f__String_10kvj7p + (var1.equals(х3У) ? " " + this.field_4f__String_10kvj7p : ""));
         this.field_41d__Consumer_14l0c31.accept(var1.equals(х3б) ? х3С : х3д);
      }
   }

   private void serverChat(Component var1, boolean var2) {
      this.staffResponse(var1.getString(), () -> this.displayServerChat(var1, var2));
   }

   private void serverChat(String var1, boolean var2) {
      this.staffResponse(var1, () -> this.displayServerChat(var1, var2));
   }

   public boolean isAcceptingMessages() {
      return !this.я;
   }

   private void detectAuth(String var1) {
      if (isAuthenticationSuccess(var1) || BotContextOperations.observeAuthentication(this, var1)) {
         synchronized (this) {
            this.Ъ = true;
            this.field_422__String_10kvj7p = null;
         }

         BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().К(this);
      } else if (this.l && !this.field_4f__String_10kvj7p.isEmpty() && this.field_432__int < 5) {
         String var2 = var1.replaceAll(х3п, "").toLowerCase(Locale.ROOT);
         BackgroundClientOptions var3 = BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().getOptions();
         if (matchesPrompt(var2, var3.registerTriggers)) {
            this.field_422__String_10kvj7p = х3Ы;
         } else if (matchesPrompt(var2, var3.loginTriggers)) {
            this.field_422__String_10kvj7p = х3诶;
         }
      }
   }

   private synchronized void fail(Throwable var1) {
      if (!this.я) {
         this.debugError(х衣8, var1);
         String var2 = var1 == null ? null : var1.getMessage();
         this.close(
            Localization.translate(х衣ю)
               + (var2 != null && !var2.isBlank() ? var2 : (var1 == null ? Localization.translate(х衣м) : var1.getClass().getSimpleName()))
         );
      }
   }

   private static boolean matchesPrompt(String var0, String var1) {
      for (String var5 : var1.split(х3В)) {
         var5 = var5.trim().toLowerCase(Locale.ROOT);
         if (!var5.isEmpty() && var0.contains(var5)) {
            return true;
         }
      }

      return false;
   }

   void message(String var1) {
      this.field_41d__Consumer_14l0c31.accept(var1);
   }

   private void tickMacros() {
      boolean var1 = this.botClientWorld != null && this.botClientWorld.isReady() && !BotWorldContexts.isVisible(this.botClientWorld);

      try {
         if (var1 && !this.Ц && !this.й) {
            this.й = true;
            this.field_417__C_6SMhqrznSWzVg0yL_NHArbHOQGuyD10ou_1enl9bq
               .西(BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().method_41a__List_1wvunsu(this.Л, х衣А));
         }

         if (var1 && !this.Ц && this.field_436__int != this.botClientWorld.generation) {
            this.field_436__int = this.botClientWorld.generation;
            this.field_417__C_6SMhqrznSWzVg0yL_NHArbHOQGuyD10ou_1enl9bq
               .西(BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().method_41a__List_1wvunsu(this.Л, х衣г));
         }

         if (var1 && !this.Ц && this.Ъ && !this.Я) {
            this.Я = true;
            this.field_417__C_6SMhqrznSWzVg0yL_NHArbHOQGuyD10ou_1enl9bq
               .西(BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().method_41a__List_1wvunsu(this.Л, х衣Ж));
         }

         this.field_417__C_6SMhqrznSWzVg0yL_NHArbHOQGuyD10ou_1enl9bq
            .Х(
               System.nanoTime(),
               var1,
               this::macroCondition,
               var1x -> BotWorldContexts.run(
                     this.botClientWorld,
                     () -> {
                        JsonObject var2 = var1x.arguments();
                        String s0$ = var1x.action();
                        switch (s0$) {
                           case "jump":
                              this.botClientWorld.input.requestJump();
                              break;
                           case "look":
                           case "turn":
                              this.botClientWorld
                                 .player
                                 .setYRot(var2.get(х衣衣).getAsFloat() + (var1x.action().equals(х衣Х) ? this.botClientWorld.player.getYRot() : 0.0F));
                              this.botClientWorld
                                 .player
                                 .setXRot(
                                    Math.clamp(
                                       var2.get(х衣1).getAsFloat() + (var1x.action().equals(х衣н) ? this.botClientWorld.player.getXRot() : 0.0F), -90.0F, 90.0F
                                    )
                                 );
                              this.sendGamePacket(
                                 new Rot(
                                    this.botClientWorld.player.getYRot(),
                                    this.botClientWorld.player.getXRot(),
                                    this.botClientWorld.player.onGround(),
                                    this.botClientWorld.player.horizontalCollision
                                 )
                              );
                              break;
                           case "chat":
                           case "command":
                              BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().Ф(this.Л, this.macroText(var2.get(х衣у).getAsString()));
                              break;
                           case "baritone":
                              this.botClientWorld.baritone.executeCommand(this.macroText(var2.get(х衣I).getAsString()));
                              break;
                           case "automsg":
                              this.field_417__H0557502aBtVBcS3_wbl1qa
                                 .П(var2.get(х衣ы).getAsDouble(), this.macroText(var2.get(х衣ш).getAsString()), System.currentTimeMillis());
                              break;
                           case "autofish":
                              this.field_417__H0557502aBtVBcS3_wbl1qa.зФ(var2.has(х衣ц) ? var2.get(хХЕ).getAsString() : хХЗ);
                              break;
                           case "stopmsg":
                              this.field_417__H0557502aBtVBcS3_wbl1qa.вф();
                              break;
                           case "stopfish":
                              this.field_417__H0557502aBtVBcS3_wbl1qa.вР();
                              break;
                           case "stop_all":
                              BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().нФ(this.Л);
                              break;
                           case "stop":
                              this.botClientWorld.actions.execute(хХН, 0, 0, 0);
                              this.botClientWorld.baritone.cancel();
                              break;
                           case "follow":
                           case "come":
                              BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().З(this.Л, var1x.action());
                              break;
                           case "goto":
                              this.botClientWorld.actions.stopBreaking();
                              this.botClientWorld.baritone.cancel();
                              this.botClientWorld.input.come(new Vec3(var2.get(хХЩ).getAsDouble(), var2.get(хХа).getAsDouble(), var2.get(хХс).getAsDouble()));
                              break;
                           case "interact":
                           case "break":
                              this.botClientWorld.actions.execute(var1x.action(), var2.get(хХх).getAsInt(), var2.get(хХ必).getAsInt(), var2.get(хХП).getAsInt());
                              break;
                           case "click":
                           case "quickmove":
                              this.botClientWorld.actions.execute(var1x.action(), var2.get(хХф).getAsInt(), 0, 0);
                              break;
                           case "move":
                              this.botClientWorld.actions.execute(хХл, var2.get(хХД).getAsInt(), var2.get(хХШ).getAsInt(), 0);
                              break;
                           case "dropstack":
                              this.botClientWorld.actions.execute(хХР, 1, 0, 0);
                              break;
                           case "use_offhand":
                              this.botClientWorld.gameMode.useItem(this.botClientWorld.player, InteractionHand.OFF_HAND);
                              break;
                           case "slot":
                              this.botClientWorld.actions.execute(хХз, var2.get(хХр).getAsInt(), 0, 0);
                              break;
                           default:
                              this.botClientWorld.actions.execute(var1x.action(), 0, 0, 0);
                        }

                        this.debug("MACRO step=" + var1x.action());
                     }
                  )
            );
      } catch (Exception var3) {
         this.field_417__C_6SMhqrznSWzVg0yL_NHArbHOQGuyD10ou_1enl9bq.хБ();
         this.message("Макрос остановлен: " + var3.getMessage());
         this.debug("MACRO failed: " + var3.getClass().getSimpleName());
      }
   }

   void componentFeedback(Consumer<Component> var1) {
      this.field_430__Consumer_14l0c31 = var1;
   }

   public int ping() {
      LocalPlayer var1 = this.botClientWorld == null ? null : this.botClientWorld.player;
      PlayerInfo var2 = var1 == null ? null : var1.connection.getPlayerInfo(this.Л);
      return var2 == null ? -1 : var2.getLatency();
   }

   void launchCaptcha(String var1) {
      if (!this.я) {
         this.field_41d__Consumer_14l0c31.accept("Автоматический браузер капчи отключён в восстановленной сборке. Ссылка доступна через .bot captcha.");
      }
   }

   private void finishConfiguration() {
      this.debug(х衣а);
      this.field_417__RegistryAccess_Frozen_lb8007 = this.registryCollector.collect(this.field_417__RegistryAccess_Frozen_lb8007);
      if (this.botClientWorld != null) {
         this.botClientWorld
            .configure(this.field_417__RegistryAccess_Frozen_lb8007, this.field_417__GameProfile_1dl1zme, this.field_417__FeatureFlagSet_1fryx5e);
      }

      this.field_417__ConnectionProtocol_1jqiakr = ConnectionProtocol.PLAY;
      this.field_417__Yi1opjltHVSK2Hok_1g6gd32
         .setupInboundProtocol(GameProtocols.CLIENTBOUND_TEMPLATE.bind(RegistryFriendlyByteBuf.decorator(this.field_417__RegistryAccess_Frozen_lb8007)), this);
      this.send(ServerboundFinishConfigurationPacket.INSTANCE);
      if (!this.я) {
         this.field_417__Yi1opjltHVSK2Hok_1g6gd32
            .setupOutboundProtocol(
               GameProtocols.SERVERBOUND_TEMPLATE
                  .bind(
                     RegistryFriendlyByteBuf.decorator(this.field_417__RegistryAccess_Frozen_lb8007),
                     (Context)() -> this.botClientWorld != null && this.botClientWorld.player != null && this.botClientWorld.player.getAbilities().instabuild
                  )
            );
         this.field_436__String_10kvj7p = х衣с;
         this.field_449__long = System.nanoTime();
         this.debug(х衣х);
      }
   }

   private void scheduleProtocolTransition(Runnable var1) {
      if (!this.field_417__Yi1opjltHVSK2Hok_1g6gd32.execute(() -> {
         synchronized (this) {
            if (!this.я) {
               try {
                  this.field_34 = true;

                  try {
                     var1.run();
                  } finally {
                     this.field_34 = false;
                  }

                  while (!this.я && !this.field_41d__ArrayDeque_tt8jl3.isEmpty()) {
                     this.handlePacket(this.field_41d__ArrayDeque_tt8jl3.removeFirst());
                  }
               } catch (Exception var9) {
                  this.fail(var9);
               }
            }
         }
      })) {
         this.fail(new IllegalStateException(х衣З));
      }
   }

   public String disconnectReason() {
      return this.field_427__String_10kvj7p;
   }

   void debugError(String var1, Throwable var2) {
      if (field_37) {
         field_417__Logger_wsispz.warn(
            "[BOT-DEBUG] ["
               + this.Л
               + "#"
               + this.field_4f__long
               + "] ["
               + this.field_417__ConnectionProtocol_1jqiakr
               + "] "
               + this.redactDebug(var1)
               + " lastIn="
               + this.Ю
               + " lastOut="
               + this.ъ,
            var2
         );
      }
   }

   @Override
   public ConnectionProtocol protocol() {
      return this.field_417__ConnectionProtocol_1jqiakr;
   }

   boolean legacyChatCommands() {
      return this.field_417__Object_yenjub != null && BotProtocolCompatibility.method_429__boolean(this.field_417__Object_yenjub);
   }

   private void displayServerChat(Component var1, boolean var2) {
      String var3 = ChatLinks.toTextWithTargets(var1);
      if (!var3.replace(х3е, х3М).isBlank()) {
         if (field_430__Pattern_17u1w88.matcher(var3).find()) {
            this.displayServerChat(var3, var2);
         } else {
            if (var2) {
               this.detectAuth(var1.getString());
            }

            Consumer var4 = this.field_430__Consumer_14l0c31;
            if (var4 == null) {
               this.field_429__Consumer_14l0c31.accept(var3);
            } else {
               var4.accept(var1.copy());
            }
         }
      }
   }

   BotClientWorld world() {
      return this.botClientWorld;
   }

   private boolean macroCondition(BotMacroEngine.MacroStep var1) {
      JsonObject var2 = var1.arguments();
      String var3 = var2.get(х衣Э).getAsString();

      return switch (var3) {
         case "ground" -> this.botClientWorld.player.onGround();
         case "menu" -> this.botClientWorld.player.containerMenu != this.botClientWorld.player.inventoryMenu;
         case "no_menu" -> this.botClientWorld.player.containerMenu == this.botClientWorld.player.inventoryMenu;
         case "auth" -> this.Ъ;
         case "near" -> this.botClientWorld
            .player
            .position()
            .distanceToSqr(new Vec3(var2.get(х衣Т).getAsDouble(), var2.get(х衣Ч).getAsDouble(), var2.get(х衣в).getAsDouble()))
         <= Math.pow(var2.get(х衣ж).getAsDouble(), 2.0);
         case "rod" -> {
            boolean var5 = this.botClientWorld.player.getOffhandItem().is(Items.FISHING_ROD);

            for (int var6 = 0; var6 < 9; var6++) {
               var5 |= this.botClientWorld.player.getInventory().getItem(var6).is(Items.FISHING_ROD);
            }

            yield var5;
         }
         default -> false;
      };
   }

   boolean authenticated() {
      return this.Ъ;
   }

   private void send(Packet<?> var1) {
      if (!this.я) {
         this.debugPacket(х衣Ц, var1);
         this.field_417__Yi1opjltHVSK2Hok_1g6gd32.send(var1, var2 -> {
            if (!var2.isSuccess()) {
               if (ProtocolCancellationCheck.isCancelled(var2.cause())) {
                  String var3 = var1.getClass().getSimpleName();
                  if (field_37 && this.field_41d__Set_i9etj6.add("VIA_CANCEL:" + var3)) {
                     this.debug("VIA_CANCEL " + var3 + " (expected for target protocol " + this.versionName() + ")");
                  }
               } else {
                  this.fail(var2.cause());
               }
            }
         });
      }
   }

   private synchronized void tickConnection() {
      if (!this.я && this.field_417__ChannelFuture_vdv6w4 != null && this.field_417__ChannelFuture_vdv6w4.isDone()) {
         try {
            if (!this.field_417__Yi1opjltHVSK2Hok_1g6gd32.isConnected()) {
               this.field_417__Yi1opjltHVSK2Hok_1g6gd32.handleDisconnection();
               if (!this.я) {
                  this.close(Localization.translate(х衣Я));
               }

               return;
            }

            this.field_417__Yi1opjltHVSK2Hok_1g6gd32.tick();
            if (this.botClientWorld == null && this.field_35 && this.field_417__ConnectionProtocol_1jqiakr == ConnectionProtocol.PLAY) {
               if (this.э && ++this.field_449__int % 20 == 0) {
                  this.sendPosition();
               }

               this.send(ServerboundClientTickEndPacket.INSTANCE);
            }
         } catch (Exception var2) {
            this.fail(var2);
         }
      }
   }

   public boolean isClosed() {
      return this.я;
   }

   void autoFish() {
      this.field_417__H0557502aBtVBcS3_wbl1qa.вМ();
   }

   public synchronized boolean chat(String var1) {
      if (!this.isInPlay()) {
         this.message(Localization.translate(х3И));
         return false;
      } else if (var1 == null || var1.isBlank() || var1.length() > 256 || var1.indexOf(10) >= 0 || var1.indexOf(13) >= 0) {
         this.message(Localization.translate(х39));
         return false;
      } else if (var1.equals(х3к)) {
         this.message(Localization.translate(х33));
         return false;
      } else if (this.botClientWorld != null) {
         if (!this.botClientWorld.isReady()) {
            this.message(Localization.translate(х3衣));
            return false;
         } else {
            this.botClientWorld.sendText(var1, this.field_417__LastSeenMessagesTracker_1p3ndax);
            return true;
         }
      } else {
         if (var1.startsWith(х3Х)) {
            if (var1.length() > 1) {
               String var2 = var1.substring(1);
               if (this.legacyChatCommands()) {
                  this.send(
                     new ServerboundChatCommandSignedPacket(
                        var2, Instant.now(), 0L, ArgumentSignatures.EMPTY, this.field_417__LastSeenMessagesTracker_1p3ndax.generateAndApplyUpdate().update()
                     )
                  );
               } else {
                  this.send(new ServerboundChatCommandPacket(var2));
               }
            }
         } else {
            this.send(
               new ServerboundChatPacket(var1, Instant.now(), 0L, null, this.field_417__LastSeenMessagesTracker_1p3ndax.generateAndApplyUpdate().update())
            );
         }

         return true;
      }
   }

   public String proxyName() {
      return this.botProxySettings == null ? х38 : this.botProxySettings.toString();
   }

   BotNetworkConnection connection() {
      return this.field_417__Yi1opjltHVSK2Hok_1g6gd32;
   }

   private String redactDebug(String var1) {
      String var2 = var1.replace('\n', ' ').replace('\r', ' ');
      if (this.field_4f__String_10kvj7p != null && !this.field_4f__String_10kvj7p.isEmpty()) {
         var2 = var2.replace(this.field_4f__String_10kvj7p, х衣э);
      }

      if (this.botProxySettings != null && !this.botProxySettings.password().isEmpty()) {
         var2 = var2.replace(this.botProxySettings.password(), х衣2);
      }

      return var2;
   }

   String macroStatus() {
      return this.field_417__C_6SMhqrznSWzVg0yL_NHArbHOQGuyD10ou_1enl9bq.АЦ();
   }

   private void displayServerChat(String var1, boolean var2) {
      if (!var1.replace(х3м, х3ь).isBlank()) {
         if (var2) {
            this.detectAuth(var1);
         }

         Matcher var3 = field_430__Pattern_17u1w88.matcher(var1);
         if (var3.find()) {
            if (var1.equals(this.field_432__String_10kvj7p)) {
               return;
            }

            this.field_432__String_10kvj7p = var1;
            var3.reset();
         }

         StringBuilder var4 = new StringBuilder();

         while (var3.find()) {
            this.queueCaptcha(var3.group());
            var3.appendReplacement(var4, Matcher.quoteReplacement(х3и));
         }

         var3.appendTail(var4);
         this.field_429__Consumer_14l0c31.accept(var4.toString());
      }
   }

   private void debugPacket(String var1, Packet<?> var2) {
      if (field_37) {
         String var3 = var2.getClass().getSimpleName();
         if (var1.equals(х衣4)) {
            this.Ю = var3;
         } else {
            this.ъ = var3;
         }

         if (this.field_41d__Set_i9etj6.add(this.field_417__ConnectionProtocol_1jqiakr + ":" + var1 + ":" + var3)) {
            this.debug(var1 + " " + var3);
         }
      }
   }

   public BotSession(String var1, ServerAddress var2, Consumer<String> var3) {
      this(var1, var2, null, var3);
   }

   private synchronized void queueCaptcha(String var1) {
      if (!this.я && !this.field_429__Set_i9etj6.contains(var1)) {
         if (this.field_429__Set_i9etj6.size() >= 32) {
            this.field_41d__Consumer_14l0c31.accept(Localization.translate(х3ч));
         } else {
            this.field_429__Set_i9etj6.add(var1);
            BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().К(this, var1);
         }
      }
   }

   void worldLoadingStarted() {
      this.field_449__long = System.nanoTime();
      this.field_436__String_10kvj7p = х3ю;
   }

   public synchronized void close(String var1) {
      if (!this.я) {
         this.debug("CLOSE reason=" + var1 + " retry=" + this.о + " status=" + this.field_436__String_10kvj7p + " lastIn=" + this.Ю + " lastOut=" + this.ъ);
         this.я = true;
         StaffSearcherModule var2 = this.staffSearcherModule;
         if (var2 != null) {
            var2.ЪЫ();
         }

         this.staffSearcherModule = null;
         this.field_427__String_10kvj7p = var1;
         this.field_436__String_10kvj7p = х衣6;
         if (this.field_417__Yi1opjltHVSK2Hok_1g6gd32 != null) {
            this.field_417__Yi1opjltHVSK2Hok_1g6gd32.disconnect(Component.literal(var1));
         }

         if (this.field_417__ChannelFuture_vdv6w4 != null && !this.field_417__ChannelFuture_vdv6w4.isDone()) {
            this.field_417__ChannelFuture_vdv6w4.cancel(false);
         }

         this.х.clear();
         this.field_41d__ArrayDeque_tt8jl3.clear();
         this.field_422__String_10kvj7p = null;
         if (this.field_417__C_6VWDAfxVju0TxQyS_1yxpk2w != null) {
            this.field_417__C_6VWDAfxVju0TxQyS_1yxpk2w.close();
         }

         this.field_429__Set_i9etj6.clear();
         this.field_41d__Consumer_14l0c31.accept(var1);
      }
   }

   private void sendPosition() {
      this.send(
         new PosRot(
            this.field_417__PositionMoveRotation_1d3j4xf.position(),
            this.field_417__PositionMoveRotation_1d3j4xf.yRot(),
            this.field_417__PositionMoveRotation_1d3j4xf.xRot(),
            false,
            false
         )
      );
   }

   void stopAutomation() {
      StaffSearcherModule var1 = this.staffSearcherModule;
      if (var1 != null) {
         var1.ЪЫ();
      }

      this.staffSearcherModule = null;
      this.field_417__H0557502aBtVBcS3_wbl1qa.вч();
      this.field_417__C_6SMhqrznSWzVg0yL_NHArbHOQGuyD10ou_1enl9bq.хБ();
      this.й = true;
      this.Я = true;
      this.Ц = true;
   }

   public synchronized void onDisconnect(DisconnectionDetails var1) {
      this.close(var1.reason().getString());
   }

   public String address() {
      String var1 = this.field_417__ServerAddress_jqb4b1.getHost();
      return (var1.contains(х32) ? "[" + var1 + "]" : var1) + ":" + this.field_417__ServerAddress_jqb4b1.getPort();
   }

   synchronized boolean canSendWorldPackets() {
      return this.isInPlay() && !this.field_34;
   }

   synchronized Update chatAcknowledgement() {
      return this.field_417__LastSeenMessagesTracker_1p3ndax.generateAndApplyUpdate().update();
   }

   public String status() {
      return Localization.translate(this.field_436__String_10kvj7p);
   }

   private void staffResponse(String var1, Runnable var2) {
      BotContextOperations.recordMessage(this, var1);
      StaffSearcherModule var3 = this.staffSearcherModule;
      if (var3 == null) {
         var2.run();
      } else {
         Minecraft.getInstance().execute(() -> {
            if (!this.я && (this.staffSearcherModule != var3 || !var3.method_33_44e(var1))) {
               var2.run();
            }
         });
      }
   }

   @Override
   protected synchronized void handlePacket(Packet<?> var1) {
      if (!this.я) {
         if (this.field_34) {
            if (this.field_41d__ArrayDeque_tt8jl3.size() >= 4096) {
               this.fail(new IllegalStateException(х31));
            } else {
               this.field_41d__ArrayDeque_tt8jl3.addLast(var1);
            }
         } else {
            this.debugPacket(х3н, var1);

            try {
               Objects.requireNonNull(var1);
               switch (var1) {
                  case ClientboundHelloPacket var4:
                     this.encrypt(var4);
                     break;
                  case ClientboundLoginCompressionPacket var5:
                     this.debug("COMPRESSION threshold=" + var5.getCompressionThreshold());
                     this.field_417__Yi1opjltHVSK2Hok_1g6gd32.setupCompression(var5.getCompressionThreshold(), false);
                     break;
                  case ClientboundCustomQueryPacket var6:
                     this.debug("LOGIN_QUERY id=" + var6.transactionId() + " response=unsupported");
                     this.send(new ServerboundCustomQueryAnswerPacket(var6.transactionId(), null));
                     break;
                  case ClientboundLoginDisconnectPacket var7:
                     this.close(var7.reason().getString());
                     break;
                  case ClientboundDisconnectPacket var8:
                     this.close(var8.reason().getString());
                     break;
                  case ClientboundLoginFinishedPacket var9:
                     this.field_417__GameProfile_1dl1zme = var9.gameProfile();
                     this.scheduleProtocolTransition(() -> this.beginConfiguration(true));
                     break;
                  case ClientboundStartConfigurationPacket var10:
                     this.scheduleProtocolTransition(() -> this.beginConfiguration(false));
                     break;
                  case ClientboundUpdateEnabledFeaturesPacket var11:
                     this.field_417__FeatureFlagSet_1fryx5e = FeatureFlags.REGISTRY.fromNames(var11.features());
                     break;
                  case ClientboundRegistryDataPacket var12:
                     this.registryCollector.appendEntries(var12.registry(), var12.entries());
                     break;
                  case ClientboundUpdateTagsPacket var13:
                     if (this.field_417__ConnectionProtocol_1jqiakr == ConnectionProtocol.CONFIGURATION) {
                        this.registryCollector.appendTags(var13.getTags());
                     }
                     break;
                  case ClientboundSelectKnownPacks var14:
                     this.send(new ServerboundSelectKnownPacks(List.of()));
                     break;
                  case ClientboundFinishConfigurationPacket var15:
                     this.scheduleProtocolTransition(this::finishConfiguration);
                     break;
                  case ClientboundKeepAlivePacket var16:
                     this.send(new ServerboundKeepAlivePacket(var16.getId()));
                     break;
                  case ClientboundPingPacket var17:
                     if (this.botClientWorld != null && this.field_417__ConnectionProtocol_1jqiakr == ConnectionProtocol.PLAY) {
                        this.botClientWorld.enqueuePacket(var17);
                     } else {
                        this.send(new ServerboundPongPacket(var17.getId()));
                     }
                     break;
                  case ClientboundCookieRequestPacket var18:
                     this.send(new ServerboundCookieResponsePacket(var18.key(), this.х.get(var18.key())));
                     break;
                  case ClientboundStoreCookiePacket var19:
                     this.х.put(var19.key(), var19.payload());
                     break;
                  case ClientboundCodeOfConductPacket var20:
                     this.closeWithoutRetry(Localization.translate(х3_));
                     break;
                  case ClientboundResourcePackPushPacket var21:
                     this.debug("RESOURCE_PACK required=" + var21.required() + " response=spoof_loaded");
                     this.send(new ServerboundResourcePackPacket(var21.id(), Action.ACCEPTED));
                     this.send(new ServerboundResourcePackPacket(var21.id(), Action.DOWNLOADED));
                     this.send(new ServerboundResourcePackPacket(var21.id(), Action.SUCCESSFULLY_LOADED));
                     break;
                  case ClientboundTransferPacket var22:
                     this.close(Localization.translate(х30) + var22.host() + ":" + var22.port() + Localization.translate(х3у));
                     break;
                  case ClientboundLoginPacket var23:
                     this.field_35 = true;
                     this.field_449__long = System.nanoTime();
                     this.field_436__String_10kvj7p = х3I;
                     this.field_41d__Consumer_14l0c31.accept(Localization.translate(х3ы) + this.address() + ".");
                     if (this.botClientWorld != null) {
                        this.botClientWorld.enqueuePacket(var1);
                     }
                     break;
                  case ClientboundPlayerPositionPacket var24:
                     if (this.botClientWorld != null) {
                        this.botClientWorld.enqueuePacket(var1);
                     } else {
                        this.field_417__PositionMoveRotation_1d3j4xf = PositionMoveRotation.calculateAbsolute(
                           this.field_417__PositionMoveRotation_1d3j4xf, var24.change(), var24.relatives()
                        );
                        this.send(new ServerboundAcceptTeleportationPacket(var24.id()));
                        this.sendPosition();
                        if (!this.э) {
                           this.э = true;
                           this.send(new ServerboundPlayerLoadedPacket());
                        }
                     }
                     break;
                  case ClientboundPlayerRotationPacket var25:
                     if (this.botClientWorld != null) {
                        this.botClientWorld.enqueuePacket(var1);
                     } else {
                        this.field_417__PositionMoveRotation_1d3j4xf = this.field_417__PositionMoveRotation_1d3j4xf
                           .withRotation(
                              var25.relativeY() ? this.field_417__PositionMoveRotation_1d3j4xf.yRot() + var25.yRot() : var25.yRot(),
                              var25.relativeX() ? this.field_417__PositionMoveRotation_1d3j4xf.xRot() + var25.xRot() : var25.xRot()
                           );
                        this.sendPosition();
                     }
                     break;
                  case ClientboundChunkBatchFinishedPacket var26:
                     if (this.botClientWorld != null) {
                        this.botClientWorld.enqueuePacket(var26);
                     } else {
                        this.send(new ServerboundChunkBatchReceivedPacket(20.0F));
                     }
                     break;
                  case ClientboundPlayerCombatKillPacket var27:
                     if (this.botClientWorld != null) {
                        this.botClientWorld.enqueuePacket(var1);
                     } else {
                        this.send(new ServerboundClientCommandPacket(net.minecraft.network.protocol.game.ServerboundClientCommandPacket.Action.PERFORM_RESPAWN));
                     }
                     break;
                  case ClientboundRespawnPacket var28:
                     this.э = false;
                     this.worldLoadingStarted();
                     if (this.botClientWorld != null) {
                        this.botClientWorld.enqueuePacket(var1);
                     }
                     break;
                  case ClientboundPlayerChatPacket var29:
                     if (var29.signature() != null) {
                        this.field_417__LastSeenMessagesTracker_1p3ndax.addPending(var29.signature(), true);
                        if (this.field_417__LastSeenMessagesTracker_1p3ndax.offset() >= 64) {
                           this.send(new ServerboundChatAckPacket(this.field_417__LastSeenMessagesTracker_1p3ndax.getAndClearOffset()));
                        }
                     }

                     this.serverChat((Component)(var29.unsignedContent() == null ? Component.literal(var29.body().content()) : var29.unsignedContent()), false);
                     break;
                  case ClientboundSystemChatPacket var30:
                     if (var30.overlay()) {
                        if (this.botClientWorld != null) {
                           this.botClientWorld.enqueuePacket(var30);
                        }
                     } else {
                        this.serverChat(var30.content(), true);
                     }
                     break;
                  case ClientboundDisguisedChatPacket var31:
                     this.serverChat(var31.message(), true);
                     break;
                  case ClientboundBundlePacket var32:
                     for (Packet var34 : var32.subPackets()) {
                        this.handlePacket(var34);
                     }
                     break;
                  default:
                     if (this.botClientWorld != null
                        && this.field_417__ConnectionProtocol_1jqiakr == ConnectionProtocol.PLAY
                        && var1.getClass().getPackageName().equals(х3ц)) {
                        this.botClientWorld.enqueuePacket(var1);
                     }
               }
            } catch (Exception var35) {
               this.fail(var35);
            }
         }
      }
   }

   public void tick() {
      if (!this.я) {
         StaffSearcherModule var1 = this.staffSearcherModule;
         if (var1 != null) {
            var1.Ъl();
            if (!var1.чЮ()) {
               this.staffSearcherModule = null;
            }
         }

         this.tickMacros();
         if (this.botClientWorld != null) {
            try {
               this.field_417__H0557502aBtVBcS3_wbl1qa.П(this.botClientWorld, System.currentTimeMillis());
            } catch (Exception var5) {
               this.field_417__H0557502aBtVBcS3_wbl1qa.вч();
               this.message("Автоматические действия остановлены: " + var5.getMessage());
               this.debug("AUTOMATION failed: " + var5.getClass().getSimpleName());
            }
         }

         long var2 = System.nanoTime();
         if (field_37 && var2 >= this.field_427__long && !х衣必.equals(this.field_436__String_10kvj7p)) {
            this.field_427__long = var2 + 5000000000L;
            this.debug(
               "PROGRESS status="
                  + this.field_436__String_10kvj7p
                  + " phaseMs="
                  + (var2 - this.field_449__long) / 1000000L
                  + " lastIn="
                  + this.Ю
                  + " lastOut="
                  + this.ъ
                  + " world="
                  + (this.botClientWorld == null ? х衣л : this.botClientWorld.getLoadingStatus())
            );
         }

         this.tickAuth();
         if (this.field_35 && this.botClientWorld != null) {
            if (this.botClientWorld.isReady()) {
               if (!х衣Д.equals(this.field_436__String_10kvj7p)) {
                  this.debug(х衣Ш);
               }

               this.field_436__String_10kvj7p = х衣Р;
            } else if (System.nanoTime() - this.field_449__long > 60000000000L) {
               this.close(Localization.translate(х衣р) + this.botClientWorld.getLoadingStatus());
               return;
            }
         }

         if (!this.field_35 && System.nanoTime() - this.field_449__long > 30000000000L) {
            this.close(Localization.translate(х衣т));
         } else {
            BotNetworkConnection var4 = this.field_417__Yi1opjltHVSK2Hok_1g6gd32;
            if (var4 != null && this.field_429__AtomicBoolean_icsk9d.compareAndSet(false, true) && !var4.execute(() -> {
               try {
                  this.tickConnection();
               } finally {
                  this.field_429__AtomicBoolean_icsk9d.set(false);
               }
            })) {
               this.field_429__AtomicBoolean_icsk9d.set(false);
            }
         }
      }
   }

   public PacketFlow flow() {
      return PacketFlow.CLIENTBOUND;
   }

   public void startStaffSearch() {
      if (!this.isInPlay() || this.botClientWorld == null || !this.botClientWorld.isReady()) {
         throw new IllegalStateException(х3Я);
      } else if (this.staffSearcherModule != null && this.staffSearcherModule.чЮ()) {
         throw new IllegalStateException(х3Ц);
      } else {
         StaffSearcherModule var1 = new StaffSearcherModule();
         var1.method_39(this);
         this.staffSearcherModule = var1;
      }
   }

   public String versionName() {
      return this.field_417__Object_yenjub == null ? х36 : this.field_417__Object_yenjub.toString();
   }

   void debug(String var1) {
      if (field_37) {
         field_417__Logger_wsispz.info(
            х衣я,
            new Object[]{
               this.Л,
               this.field_4f__long,
               this.field_417__ConnectionProtocol_1jqiakr,
               (System.nanoTime() - this.field_422__long) / 1000000L,
               this.redactDebug(var1)
            }
         );
      }
   }

   public String nickname() {
      return this.Л;
   }

   public BotSession(
      String var1, ServerAddress var2, BotProxySettings botProxySettings, Consumer<String> var4, Consumer<String> var5, String var6, boolean var7
   ) {
      this.field_4f__long = field_417__AtomicLong_118325v.incrementAndGet();
      this.field_422__long = System.nanoTime();
      this.Ю = х34;
      this.ъ = х3я;
      this.field_41d__Set_i9etj6 = ConcurrentHashMap.newKeySet();
      this.field_427__String_10kvj7p = "";
      this.о = true;
      this.field_429__Set_i9etj6 = new HashSet<>();
      this.field_417__C_6SMhqrznSWzVg0yL_NHArbHOQGuyD10ou_1enl9bq = new BotMacroEngine.RunningMacro();
      this.field_417__H0557502aBtVBcS3_wbl1qa = new BotAutoFishing();
      this.field_436__int = -1;
      this.х = new HashMap<>();
      this.field_429__AtomicBoolean_icsk9d = new AtomicBoolean();
      this.field_41d__ArrayDeque_tt8jl3 = new ArrayDeque<>();
      this.registryCollector = new RemoteRegistryCollector();
      this.field_417__RegistryAccess_Frozen_lb8007 = ClientRegistryLayer.createRegistryAccess().compositeAccess();
      this.field_417__ConnectionProtocol_1jqiakr = ConnectionProtocol.LOGIN;
      this.field_436__String_10kvj7p = х35;
      this.field_449__long = System.nanoTime();
      this.field_417__LastSeenMessagesTracker_1p3ndax = new LastSeenMessagesTracker(20);
      this.field_417__FeatureFlagSet_1fryx5e = FeatureFlags.DEFAULT_FLAGS;
      this.field_417__PositionMoveRotation_1d3j4xf = new PositionMoveRotation(Vec3.ZERO, Vec3.ZERO, 0.0F, 0.0F);
      this.Л = var1;
      this.field_417__ServerAddress_jqb4b1 = var2;
      this.botProxySettings = botProxySettings;
      this.field_417__Object_yenjub = FabricLoader.getInstance().isModLoaded(х3э) ? BotProtocolCompatibility.Д() : null;
      this.field_41d__Consumer_14l0c31 = var4;
      this.field_429__Consumer_14l0c31 = var5;
      this.field_4f__String_10kvj7p = var6;
      this.l = var7;
      if (BotContextOperations.isInternalCreation()) {
         BotContextOperations.register(this);
      }
   }

   static boolean isAuthenticationSuccess(String var0) {
      String var1 = var0.replaceAll(х3Б, "").toLowerCase(Locale.ROOT);
      return var1.contains(х3西) || var1.contains(х3К) || var1.contains(х3弟) || var1.contains(х3О);
   }

   public void start() {
      if (this.field_417__Object_yenjub != null) {
         try {
            this.debug(BotProtocolCompatibility.method_429__String_10kvj7p(this.field_417__Object_yenjub));
         } catch (Exception var2) {
            this.fail(var2);
            return;
         }
      }

      this.debug("START server=" + this.address() + " version=" + this.versionName() + " proxy=" + this.proxyName());
      Thread.ofVirtual()
         .name("Dimasik bot connect " + this.Л)
         .start(
            () -> {
               try {
                  if (this.botProxySettings != null && BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().getOptions().checkProxy) {
                     this.field_436__String_10kvj7p = хХт;
                     this.debug(хХА);

                     try (
                        BotCaptchaProxyBridge var1 = new BotCaptchaProxyBridge(this.botProxySettings);
                        Socket var2x = var1.method_38(this.field_417__ServerAddress_jqb4b1.getHost(), this.field_417__ServerAddress_jqb4b1.getPort());
                     ) {
                        if (this.я) {
                           return;
                        }
                     } catch (Exception var11) {
                        this.debugError(хХг, var11);
                        this.close(хХЖ);
                        return;
                     }
                  }

                  this.debug(хХЭ);
                  InetSocketAddress var13 = this.botProxySettings == null
                     ? ((ResolvedServerAddress)ServerNameResolver.DEFAULT
                           .resolveAddress(this.field_417__ServerAddress_jqb4b1)
                           .orElseThrow(() -> new IllegalArgumentException(Localization.translate(хХъ))))
                        .asInetSocketAddress()
                     : new InetSocketAddress(InetAddress.getLoopbackAddress(), this.field_417__ServerAddress_jqb4b1.getPort());
                  this.debug("RESOLVE endpoint=" + var13);
                  synchronized (this) {
                     if (this.я) {
                        return;
                     }

                     this.field_449__long = System.nanoTime();
                     this.field_417__Yi1opjltHVSK2Hok_1g6gd32 = new BotNetworkConnection(
                        this.botProxySettings,
                        InetSocketAddress.createUnresolved(this.field_417__ServerAddress_jqb4b1.getHost(), this.field_417__ServerAddress_jqb4b1.getPort())
                     );
                     this.field_417__Yi1opjltHVSK2Hok_1g6gd32.debugSession(this);
                     if (this.field_417__Object_yenjub != null) {
                        BotProtocolCompatibility.I(this.field_417__Yi1opjltHVSK2Hok_1g6gd32, this.field_417__Object_yenjub);
                     }

                     this.debug("CONNECT version applied=" + this.versionName());
                     this.field_417__ChannelFuture_vdv6w4 = Connection.connect(
                        var13, EventLoopGroupHolder.remote(false), this.field_417__Yi1opjltHVSK2Hok_1g6gd32
                     );
                     this.field_417__ChannelFuture_vdv6w4
                        .addListener(
                           var1x -> {
                              synchronized (this) {
                                 if (this.я) {
                                    this.field_417__Yi1opjltHVSK2Hok_1g6gd32.disconnect(Component.literal(Localization.translate(хХЙ)));
                                 } else if (!var1x.isSuccess()) {
                                    this.fail(var1x.cause());
                                 } else {
                                    try {
                                       this.field_436__String_10kvj7p = хХФ;
                                       this.field_449__long = System.nanoTime();
                                       this.debug(хХЮ);
                                       UUID var3 = UUID.nameUUIDFromBytes(("OfflinePlayer:" + this.Л).getBytes(StandardCharsets.UTF_8));
                                       this.field_417__Yi1opjltHVSK2Hok_1g6gd32
                                          .initiateServerboundPlayConnection(
                                             this.field_417__ServerAddress_jqb4b1.getHost(), this.field_417__ServerAddress_jqb4b1.getPort(), this
                                          );
                                       this.send(new ServerboundHelloPacket(this.Л, var3));
                                    } catch (Exception var51) {
                                       this.fail(var51);
                                    }
                                 }
                              }
                           }
                        );
                  }
               } catch (Exception var121) {
                  this.fail(var121);
               }
            }
         );
   }

   private void encrypt(ClientboundHelloPacket var1) throws Exception {
      this.debug("ENCRYPTION authenticate=" + var1.shouldAuthenticate());
      if (var1.shouldAuthenticate()) {
         this.closeWithoutRetry(Localization.translate(х衣Е));
      } else {
         SecretKey var2 = Crypt.generateSecretKey();
         Cipher var3 = Crypt.getCipher(2, var2);
         Cipher var4 = Crypt.getCipher(1, var2);
         this.field_417__Yi1opjltHVSK2Hok_1g6gd32.send(new ServerboundKeyPacket(var2, var1.getPublicKey(), var1.getChallenge()), var3xx -> {
            if (var3xx.isSuccess()) {
               this.field_417__Yi1opjltHVSK2Hok_1g6gd32.setEncryptionKey(var3, var4);
               this.debug(хХГ);
            } else {
               this.fail(var3xx.cause());
            }
         });
      }
   }

   public BotSession(String var1, ServerAddress var2, BotProxySettings var3, Consumer<String> var4) {
      this(var1, var2, var3, var4, var4, "", false);
   }

   void attachWorld(BotClientWorld botClientWorld) {
      this.botClientWorld = botClientWorld;
   }

   private void closeWithoutRetry(String var1) {
      this.о = false;
      this.close(var1);
   }

   public boolean isInPlay() {
      return !this.я && this.field_417__ConnectionProtocol_1jqiakr == ConnectionProtocol.PLAY && this.field_35;
   }

   private void beginConfiguration(boolean var1) {
      this.debug("CONFIGURATION begin login=" + var1);
      this.field_35 = false;
      this.э = false;
      this.field_417__LastSeenMessagesTracker_1p3ndax = new LastSeenMessagesTracker(20);
      if (this.botClientWorld != null) {
         Minecraft.getInstance().execute(() -> BotWorldContexts.onWorldReload(this.botClientWorld));
      }

      this.field_449__long = System.nanoTime();
      this.field_436__String_10kvj7p = х衣Н;
      this.registryCollector = new RemoteRegistryCollector();
      this.field_417__ConnectionProtocol_1jqiakr = ConnectionProtocol.CONFIGURATION;
      this.field_417__Yi1opjltHVSK2Hok_1g6gd32.setupInboundProtocol(ConfigurationProtocols.CLIENTBOUND, this);
      this.send((Packet<?>)(var1 ? ServerboundLoginAcknowledgedPacket.INSTANCE : ServerboundConfigurationAcknowledgedPacket.INSTANCE));
      if (!this.я) {
         this.field_417__Yi1opjltHVSK2Hok_1g6gd32.setupOutboundProtocol(ConfigurationProtocols.SERVERBOUND);
         this.send(new ServerboundCustomPayloadPacket(new BrandPayload(х衣Щ)));
         this.send(new ServerboundClientInformationPacket(ClientInformation.createDefault()));
      }
   }
}
