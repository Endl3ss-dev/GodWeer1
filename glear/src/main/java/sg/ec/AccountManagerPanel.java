package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.textures.FilterMode;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.User;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerList;
import net.minecraft.client.multiplayer.ServerData.Type;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.minecraft.world.entity.player.PlayerSkin;
import org.joml.Vector4f;
import org.joml.Vector4i;
import sg.mx.MinecraftSessionAccessor;

public final class AccountManagerPanel implements MinecraftAccess {
   private static final float су = 640.0F;
   private static final float сI = 0.0F;
   private static final float сы = 0.0F;
   private static final float сш = 0.0F;
   private static final float сц = 0.0F;
   private static final float хЕ = 0.0F;
   private static final float хЗ = 0.0F;
   private static final float хН = 0.0F;
   private static final String Зба = new String("Dimasik");
   private static final float хЩ = 0.0F;
   private static final float ха = 0.0F;
   private static final float хс = 0.0F;
   private static final float хх = 0.0F;
   private static final float х必 = 0.0F;
   private static final float хП = 0.0F;
   private static final float хф = 0.0F;
   private static final float хл = 0.0F;
   private static final float хД = 0.0F;
   private static final String Збф = new String("EE, d MMMM");
   private static final String Збл = new String("ru");
   private static final String ЗбГ = new String("HH:mm");
   private static final String ЗбЭ = new String("С возвращением в Dimasik");
   private static final String ЗбЙ = new String("Dimasik");
   private final AccountListConfigFile accountListConfigFile = new AccountListConfigFile();
   private final List<AccountManagerPanel.AccountCard> ЕА = new ArrayList<>();
   private final ConcurrentHashMap<String, PlayerSkin> field_429__ConcurrentHashMap_lh920v = new ConcurrentHashMap<>();
   private final ConcurrentHashMap<String, Identifier> field_430__ConcurrentHashMap_lh920v = new ConcurrentHashMap<>();
   private final Set<String> ж = ConcurrentHashMap.newKeySet();
   private final Set<String> щ = ConcurrentHashMap.newKeySet();
   private final StringBuilder field_430__StringBuilder_mzd42e = new StringBuilder();
   private final MicrosoftAccountLogin field_417__yjpfNyQDBPP1BUZF_1t8wy2x = new MicrosoftAccountLogin();
   private static User field_417__User_1vwt4d7;
   private static boolean ЩТ;
   private final StringBuilder с = new StringBuilder();
   private AccountManagerPanel.FocusTarget field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd = AccountManagerPanel.FocusTarget.NONE;
   private String аЦ;
   private String а4 = "";
   private boolean ЩЧ;
   private long Нз;
   private float хШ;
   private float хР;
   private float хз;
   private float хр;
   private float хГ;
   private float хт;
   private float хА;
   private float хг;
   private float хЖ;
   private float хЭ;
   private float хЙ;
   private float хФ;
   private float хЮ;
   private float хъ;
   private float хЛ;
   private float хO;
   private float хТ;
   private float хЧ;
   private float хв;
   private boolean Щв;
   private boolean Щж;
   private float хж;
   private String ая;
   private String а5 = "";
   private long Нр;
   private float хщ;
   private float х7 = 1.0F;
   private long НГ;
   private long Нт;
   private float хl;
   private boolean Щщ;
   private float хо;
   private boolean Щ7;
   private float хЪ;
   private static final String ЗбЧ = new String("Dimasik");
   private static final float хй = 0.0F;
   private static final float хЯ = 0.0F;
   private static final float ЗУС = 0.5F;
   private static final float ЗУд = 0.5F;
   private static final float ЗУИ = 0.5F;
   private static final float ЗУ9 = 0.5F;
   private static final float ЗУк = 0.01F;
   private static final float ЗУ3 = 0.01F;
   private static final float ЗУ衣 = 255.0F;
   private static final float ЗУХ = 1920.0F;
   private static final float ЗУ1 = 1080.0F;
   private static final float ЗУн = 1920.0F;
   private static final float ЗУ_ = 0.5F;
   private static final float ЗУ0 = 1080.0F;
   private static final float ЗУу = 0.5F;
   private static final float ЗУI = 38.0F;
   private static final int ЗУы = -1677194736;
   private static final long ЗУш = 2000000000L;
   private static final float ЗУц = 2.0E9F;
   private static final float ЗбЕ = 0.5F;
   private static final float ЗбЗ = 0.5F;
   private static final double ЗбН = Math.PI;
   private static final float ЗбЩ = 0.35F;
   private static final String ЗбЪ = new String("Кто будет играть?");
   private static final float Збс = 62.0F;
   private static final float Збх = 48.0F;
   private static final float Зб必 = 17.0F;
   private static final float ЗбП = 17.0F;
   private static final String Зб5 = new String("Добавить аккаунт");
   private static final String Збм = new String("Добавить аккаунт");
   private static final float ЗбД = 1784.0F;
   private static final float ЗбШ = 14.0F;
   private static final float ЗбР = 48.0F;
   private static final float Збз = 14.0F;
   private static final int Збр = -1711276033;
   private static final String Збь = new String("Колесико / ← → — выбрать    Enter — войти    Ctrl+F — поиск    Esc — назад");
   private static final float Збт = 1800.0F;
   private static final float ЗбА = 48.0F;
   private static final float Збг = 19.0F;
   private static final int ЗбЖ = -218103809;
   private static final String Збк = new String("Старый");
   private static final String Зб3 = new String("Новый");
   private static final float ЗбФ = 960.0F;
   private static final float ЗбЮ = 35.0F;
   private static final float Збъ = 0.5F;
   private static final float ЗбЛ = 238.0F;
   private static final float ЗбO = 35.0F;
   private static final int ЗбТ = -167772161;
   private static final String Збц = new String("Нет аккаунтов");
   private static final float Збв = 35.0F;
   private static final float Збж = 35.0F;
   private static final float Збщ = 35.0F;
   private static final float Зб7 = 960.0F;
   private static final float Збl = 35.0F;
   private static final int Збо = -167772161;
   private static final String ЗСЕ = new String("Ничего не найдено");
   private static final float Збй = 960.0F;
   private static final float ЗбЯ = 279.0F;
   private static final float ЗбЦ = 18.0F;
   private static final int Зб4 = -1711276033;
   private static final float Збя = 0.001F;
   private static final String ЗСТ = new String("Лицензия");
   private static final float Збэ = 16.0F;
   private static final float Зб2 = 25.0F;
   private static final float Зб6 = 17.0F;
   private static final int Зб8 = -218103809;
   private static final float Збю = 0.001F;
   private static final String ЗСЧ = new String("Локальный");
   private static final String ЗСв = new String("Сейчас");
   private static final float Зби = 13.0F;
   private static final float Збе = 34.0F;
   private static final float ЗбМ = 960.0F;
   private static final float Збч = 1038.0F;
   private static final float Збп = 13.0F;
   private static final int ЗбЫ = -1073741825;
   private static final float Зб诶 = 840.0F;
   private static final float ЗбБ = 88.0F;
   private static final float Зб西 = 240.0F;
   private static final float ЗбК = 32.0F;
   private static final float Зб弟 = 10.0F;
   private static final int ЗбО = 604770328;
   private static final float ЗбВ = 840.0F;
   private static final float ЗбЬ = 120.0F;
   private static final float ЗбУ = 3.0F;
   private static final float Збб = 91.0F;
   private static final float ЗбС = 114.0F;
   private static final float Збд = 26.0F;
   private static final float ЗбИ = 8.0F;
   private static final int Зб9 = 687865855;
   private static final String ЗСь = new String("Создан ");
   private static final String ЗСи = new String("без серверов");
   private static final float Зб衣 = 60.0F;
   private static final float ЗбХ = 104.0F;
   private static final float Зб1 = 13.0F;
   private static final int Збн = -251658241;
   private static final int Зб_ = -2046820353;
   private static final float Зб0 = 0.01F;
   private static final float Збу = 255.0F;
   private static final float ЗбI = 640.0F;
   private static final float Збы = 620.0F;
   private static final float Збш = 16.0F;
   private static final String ЗСУ = new String("\ue138");
   private static final String ЗС0 = new String("Выбери аккаунт");
   private static final float ЗСЗ = 0.5F;
   private static final float ЗСН = 0.5F;
   private static final float ЗСЩ = 16.0F;
   private static final int ЗСа = -1929379841;
   private static final float ЗСс = 54.0F;
   private static final float ЗСх = 54.0F;
   private static final float ЗС必 = 40.0F;
   private static final float ЗСП = 54.0F;
   private static final float ЗСф = 0.016F;
   private static final float ЗСл = -12.0F;
   private static final float ЗСД = 12.0F;
   private static final float ЗСШ = 0.7F;
   private static final float ЗСР = 0.2F;
   private static final float ЗСз = 48.0F;
   private static final float ЗСр = 6.0F;
   private static final float ЗСГ = 3.0F;
   private static final float ЗСт = 1.5F;
   private static final float ЗСА = 22.0F;
   private static final float ЗСг = 54.0F;
   private static final float ЗСЖ = 16.0F;
   private static final float ЗСЭ = 8.0F;
   private static final float ЗСЙ = 11.0F;
   private static final float ЗСФ = 32.0F;
   private static final int ЗСЮ = -1579026;
   private static final int ЗСъ = -1929379841;
   private static final int ЗСЛ = -419430401;
   private static final float ЗСO = 48.0F;
   private static final String ЗдЩ = new String("Лицензия");
   private static final String Зда = new String("Локальный");
   private static final String ЗдШ = new String("Сейчас");
   private static final float ЗСж = 10.0F;
   private static final float ЗСщ = 12.0F;
   private static final float ЗС7 = 10.0F;
   private static final float ЗСl = 12.0F;
   private static final float ЗСо = 6.0F;
   private static final float ЗСЪ = 40.0F;
   private static final float ЗСй = 8.0F;
   private static final float ЗСЯ = 56.0F;
   private static final float ЗСЦ = 48.0F;
   private static final float ЗС4 = 14.0F;
   private static final float ЗСя = 18.0F;
   private static final float ЗС5 = 14.0F;
   private static final float ЗСэ = 14.0F;
   private static final float ЗС2 = 8.0F;
   private static final float ЗС6 = 9.0F;
   private static final float ЗС8 = 0.5F;
   private static final float ЗСю = 6.0F;
   private static final float ЗСм = 9.0F;
   private static final String Здр = new String("Создан ");
   private static final String Здг = new String("Ещё не заходил на серверы");
   private static final float ЗСе = 180.0F;
   private static final float ЗСМ = 11.0F;
   private static final float ЗСч = 40.0F;
   private static final float ЗСп = 48.0F;
   private static final float ЗСЫ = 10.0F;
   private static final float ЗС诶 = 11.0F;
   private static final float ЗСБ = 38.0F;
   private static final float ЗС西 = 11.0F;
   private static final float ЗСК = 11.0F;
   private static final float ЗС弟 = 11.0F;
   private static final float ЗСО = 38.0F;
   private static final float ЗСВ = 11.0F;
   private static final float ЗСЬ = 15.0F;
   private static final String Здм = new String("Сгенерировать");
   private static final float ЗСб = 40.0F;
   private static final float ЗСС = 0.5F;
   private static final float ЗСд = 54.0F;
   private static final float ЗСИ = 0.5F;
   private static final int ЗС9 = -1711276033;
   private static final int ЗСк = -45732;
   private static final float ЗС3 = 16.0F;
   private static final float ЗС衣 = 14.0F;
   private static final float ЗСХ = 608.0F;
   private static final float ЗС1 = 90.0F;
   private static final float ЗСн = 14.0F;
   private static final double ЗС_ = 16.0;
   private static final String ЗИж = new String("+");
   private static final float ЗСу = 0.5F;
   private static final float ЗСI = 45.0F;
   private static final float ЗСы = 15.0F;
   private static final int ЗСш = -1325400065;
   private static final float ЗСц = 12.0F;
   private static final float ЗдЕ = 21.0F;
   private static final float ЗдЗ = 48.0F;
   private static final float ЗдН = 70.0F;
   private static final String ЗИl = new String("Добавить");
   private static final String ЗИI = new String("Новый ник или аккаунт Microsoft");
   private static final float Здс = 130.0F;
   private static final float Здх = 15.0F;
   private static final float Зд必 = 24.0F;
   private static final float ЗдП = 15.0F;
   private static final float Здф = 36.0F;
   private static final float Здл = 10.0F;
   private static final float ЗдД = 12.0F;
   private static final String З9З = new String("Лицензия");
   private static final float ЗдР = 6.0F;
   private static final float Здз = 36.0F;
   private static final String З9Н = new String("Офлайн");
   private static final float ЗдГ = 66.0F;
   private static final float Здт = 11.0F;
   private static final int ЗдА = -1929379841;
   private static final String З9Щ = new String("Текущий");
   private static final float ЗдЖ = 8.0F;
   private static final float ЗдЭ = 13.0F;
   private static final float ЗдЙ = 0.5F;
   private static final float ЗдФ = 0.5F;
   private static final float ЗдЮ = 13.0F;
   private static final int Здъ = -1929379841;
   private static final float ЗдЛ = 20.0F;
   private static final float ЗдO = 20.0F;
   private static final float ЗдТ = 158.0F;
   private static final float ЗдЧ = 166.0F;
   private static final float Здв = 640.0F;
   private static final float Здж = 230.0F;
   private static final float Здщ = 16.0F;
   private static final float Зд7 = 608.0F;
   private static final float Здl = 14.0F;
   private static final float Здо = 90.0F;
   private static final float ЗдЪ = 12.0F;
   private static final float Здй = 36.0F;
   private static final float ЗдЯ = 12.0F;
   private static final float ЗдЦ = 620.0F;
   private static final float Зд4 = 16.0F;
   private static final float Здя = 36.0F;
   private static final float Зд5 = 8.0F;
   private static final float Здэ = 38.0F;
   private static final float Зд2 = 16.0F;
   private static final float Зд6 = 72.0F;
   private static final float Зд8 = 8.0F;
   private static final float Здю = 132.0F;
   private static final String З9а = new String("Избранный");
   private static final float Здь = 13.0F;
   private static final float Зди = 24.0F;
   private static final float Зде = 8.0F;
   private static final float ЗдМ = 36.0F;
   private static final float Здч = 8.0F;
   private static final float Здп = 8.0F;
   private static final float ЗдЫ = 36.0F;
   private static final float Зд诶 = 8.0F;
   private static final float ЗдБ = 36.0F;
   private static final float Зд西 = 8.0F;
   private static final float ЗдК = 16.0F;
   private static final float Зд弟 = 14.0F;
   private static final float ЗдО = 214.0F;
   private static final float ЗдВ = 19.0F;
   private static final float ЗдЬ = 640.0F;
   private static final float ЗдУ = 32.0F;
   private static final float Здб = 12.0F;
   private static final float ЗдС = 48.0F;
   private static final float Здд = 52.0F;
   private static final float ЗдИ = 0.45F;
   private static final float Зд9 = 640.0F;
   private static final float Здк = 620.0F;
   private static final float Зд3 = 36.0F;
   private static final float Зд衣 = 36.0F;
   private static final float ЗдХ = 36.0F;
   private static final float Зд1 = 38.0F;
   private static final float Здн = 36.0F;
   private static final float Зд_ = 54.0F;
   private static final float Зд0 = 54.0F;
   private static final float Зду = 40.0F;
   private static final float ЗдI = 54.0F;
   private static final float Зды = 0.45F;
   private static final float Здш = 134.3F;
   private static final float Здц = 72.0F;
   private static final float ЗИЕ = 540.0F;
   private static final float ЗИЗ = 140.0F;
   private static final float ЗИН = 100.0F;
   private static final float ЗИЩ = 1640.0F;
   private static final float ЗИа = 212.0F;
   private static final float ЗИс = 960.0F;
   private static final float ЗИх = 140.0F;
   private static final float ЗИ必 = 160.0F;
   private static final float ЗИП = 1760.0F;
   private static final float ЗИф = 76.0F;
   private static final float ЗИл = 36.0F;
   private static final float ЗИД = 0.16F;
   private static final float ЗИШ = 0.01F;
   private static final float ЗИР = 0.5F;
   private static final float ЗИз = 7.0F;
   private static final float ЗИр = 0.5F;
   private static final float ЗИГ = 7.0F;
   private static final float ЗИт = 14.0F;
   private static final float ЗИА = 14.0F;
   private static final float ЗИг = 3.0F;
   private static final float ЗИЖ = 14.0F;
   private static final float ЗИЭ = 0.5F;
   private static final float ЗИЙ = 0.5F;
   private static final float ЗИФ = 7.0F;
   private static final float ЗИЮ = 14.0F;
   private static final int ЗИъ = 1888392091;
   private static final float ЗИЛ = 0.5F;
   private static final float ЗИO = 0.5F;
   private static final float ЗИТ = 0.5F;
   private static final float ЗИЧ = 0.5F;
   private static final int ЗИв = 419430399;
   private static final String З9Ф = new String("Добавлен ");
   private static final float ЗИщ = 30.0F;
   private static final int ЗИ7 = -1073741825;
   private static final String З9Т = new String("Опции");
   private static final float ЗИо = 79.0F;
   private static final float ЗИЪ = 15.0F;
   private static final int ЗИй = -1711276033;
   private static final float ЗИЯ = 0.5F;
   private static final float ЗИЦ = 0.5F;
   private static final float ЗИ4 = 0.5F;
   private static final float ЗИя = 0.5F;
   private static final float ЗИ5 = 0.5F;
   private static final float ЗИэ = 0.5F;
   private static final float ЗИ2 = 0.5F;
   private static final float ЗИ6 = 0.5F;
   private static final float ЗИ8 = 0.34F;
   private static final float ЗИю = 0.34F;
   private static final float ЗИм = 11.0F;
   private static final float ЗИь = 11.0F;
   private static final float ЗИи = 22.0F;
   private static final float ЗИе = 22.0F;
   private static final float ЗИМ = 11.0F;
   private static final float ЗИч = 11.0F;
   private static final float ЗИп = 22.0F;
   private static final int ЗИЫ = -15195106;
   private static final float ЗИ诶 = 8.0F;
   private static final float ЗИБ = 8.0F;
   private static final float ЗИ西 = 16.0F;
   private static final float ЗИК = 16.0F;
   private static final float ЗИ弟 = 8.0F;
   private static final float ЗИО = 8.0F;
   private static final float ЗИВ = 16.0F;
   private static final int ЗИЬ = -9315174;
   private static final float ЗИУ = 0.34F;
   private static final float ЗИб = 0.34F;
   private static final float ЗИС = 9.0F;
   private static final float ЗИд = 9.0F;
   private static final float ЗИИ = 18.0F;
   private static final float ЗИ9 = 18.0F;
   private static final float ЗИк = 9.0F;
   private static final float ЗИ3 = 18.0F;
   private static final float ЗИ衣 = 128.0F;
   private static final float ЗИХ = 15.0F;
   private static final float ЗИ1 = 3.0F;
   private static final float ЗИн = 79.0F;
   private static final float ЗИ_ = 15.0F;
   private static final float ЗИ0 = 3.0F;
   private static final int ЗИу = -1711276033;
   private static final String З95 = new String("Убрать из избранного");
   private static final float ЗИы = 960.0F;
   private static final float ЗИш = 120.0F;
   private static final float ЗИц = 14.0F;
   private static final int З9Е = -2130706433;
   private static final String З9э = new String("В избранное");
   private static final String З92 = new String("Удалить");
   private static final String Зкз = new String("История серверов");
   private static final String ЗкА = new String("Ещё не заходил на серверы");
   private static final float З9с = 11.0F;
   private static final float З9х = 20.0F;
   private static final float З9必 = 960.0F;
   private static final float З9П = 6.0F;
   private static final float З9ф = 0.5F;
   private static final float З9л = 11.0F;
   private static final float З9Д = 14.0F;
   private static final int З9Ш = 1077856633;
   private static final int З9Р = 1088664385;
   private static final int З9з = 637534207;
   private static final float З9р = 104.0F;
   private static final float З9Г = 21.0F;
   private static final float З9т = 7.0F;
   private static final float З9А = 0.5F;
   private static final float З9г = 114.0F;
   private static final float З9Ж = 11.0F;
   private static final int З9Э = -603979777;
   private static final float З9Й = 6.0F;
   private static final String ЗкХ = new String("Поиск аккаунтов...");
   private static final float З9Ю = 960.0F;
   private static final float З9ъ = 143.0F;
   private static final float З9Л = 13.0F;
   private static final int З9O = -2130706433;
   private static final String З3Ж = new String("Продолжить как ");
   private static final float З9Ч = 960.0F;
   private static final float З9в = 176.0F;
   private static final float З9ж = 14.0F;
   private static final int З9щ = -1073741825;
   private static final float З97 = 230.0F;
   private static final float З9l = 1690.0F;
   private static final float З9о = 120.0F;
   private static final float З9Ъ = 3.0F;
   private static final float З9й = 0.5F;
   private static final float З9Я = 0.5F;
   private static final float З9Ц = 3.0F;
   private static final float З94 = 758.0F;
   private static final float З9я = 12.0F;
   private static final String З3Э = new String("Войти как ");
   private static final String З3ж = new String("s");
   private static final String З3э = new String("Введите ник...");
   private static final float З96 = 742.0F;
   private static final float З98 = 224.0F;
   private static final float З9ю = 212.0F;
   private static final float З9м = 34.0F;
   private static final float З9ь = 212.0F;
   private static final float З9и = 34.0F;
   private static final float З9е = 10.0F;
   private static final int З9М = 822083583;
   private static final int З9ч = 352321535;
   private static final float З9п = 106.0F;
   private static final float З9Ы = 17.0F;
   private static final float З9诶 = 13.0F;
   private static final int З9Б = -1012587;
   private static final int З9西 = -620756993;
   private static final float З9К = 0.45F;
   private static final float З9弟 = 840.0F;
   private static final float З9О = 88.0F;
   private static final float З9В = 240.0F;
   private static final float З9Ь = 32.0F;
   private static final float З9У = 960.0F;
   private static final float З9б = 36.0F;
   private static final float З9С = 36.0F;
   private static final float З9д = 36.0F;
   private static final float З9И = 36.0F;
   private static final float З99 = 38.0F;
   private static final float З9к = 640.0F;
   private static final float З93 = 166.0F;
   private static final float З9衣 = 0.2F;
   private static final float З9Х = 742.0F;
   private static final float З91 = 224.0F;
   private static final float З9н = 212.0F;
   private static final float З9_ = 34.0F;
   private static final float З90 = 905.0F;
   private static final float З9у = 540.0F;
   private static final float З9I = 158.0F;
   private static final float З9ы = 110.0F;
   private static final float З9ш = 34.0F;
   private static final float З9ц = 960.0F;
   private static final float ЗкЕ = 140.0F;
   private static final float ЗкЗ = 230.0F;
   private static final float ЗкН = 1690.0F;
   private static final float ЗкЩ = 62.0F;
   private static final float Зка = 540.0F;
   private static final float Зкс = 66.0F;
   private static final float Зкх = 124.0F;
   private static final float Зк必 = 155.0F;
   private static final float ЗкП = 0.45F;
   private static final float Зкф = 158.0F;
   private static final float Зкл = 0.45F;
   private static final float ЗкД = 0.5F;
   private static final float ЗкШ = 0.5F;
   private static final float ЗкР = 0.45F;
   private static final String З3诶 = new String("Сгенерировать");
   private static final float Зкр = 20.0F;
   private static final float ЗкГ = 13.0F;
   private static final int Зкт = -1711276033;
   private static final String З衣Р = new String("dimasik");
   private static final float Зкг = 8.0F;
   private static final float ЗкЖ = 13.0F;
   private static final float ЗкЭ = 0.5F;
   private static final float ЗкЙ = 0.5F;
   private static final float ЗкФ = 13.0F;
   private static final int ЗкЮ = -1929379841;
   private static final float Зкъ = 20.0F;
   private static final float ЗкЛ = 20.0F;
   private static final float ЗкO = 158.0F;
   private static final float ЗкТ = 166.0F;
   private static final float ЗкЧ = 112.0F;
   private static final float Зкв = 0.46F;
   private static final float Зкж = 0.001F;
   private static final float Зкщ = 3.0F;
   private static final float Зк7 = 0.001F;
   private static final float Зкl = 3.0F;
   private static final double Зко = 32.0;
   private static final double ЗкЪ = 16.0;
   private static final float Зкй = 158.0F;
   private static final float ЗкЯ = 158.0F;
   private static final float ЗкЦ = 52.0F;
   private static final float Зк4 = 10.0F;
   private static final float Зкя = 158.0F;
   private static final float Зк5 = 158.0F;
   private static final float Зкэ = 52.0F;
   private static final float Зк2 = 1.25F;
   private static final float Зк6 = 10.0F;
   private static final float Зк8 = 8.0F;
   private static final float Зкю = 10.0F;
   private static final float Зкм = 32.0F;
   private static final float Зкь = 32.0F;
   private static final float Зки = 32.0F;
   private static final float Зке = 6.0F;
   private static final float ЗкМ = 8.0F;
   private static final float Зкч = 32.0F;
   private static final float Зкп = 8.0F;
   private static final float ЗкЫ = 102.0F;
   private static final float Зк诶 = 12.0F;
   private static final float ЗкБ = 26.0F;
   private static final float Зк西 = 12.0F;
   private static final float ЗкК = 26.0F;
   private static final float Зк弟 = 8.0F;
   private static final float ЗкО = 12.0F;
   private static final float ЗкВ = 10.0F;
   private static final float ЗкЬ = 26.0F;
   private static final float ЗкУ = 8.0F;
   private static final float Зкб = 10.0F;
   private static final int ЗкС = -1929379841;
   private static final float Зкд = 0.5F;
   private static final float ЗкИ = 0.02F;
   private static final float Зк9 = 36.0F;
   private static final float Зкк = 36.0F;
   private static final float Зк3 = 36.0F;
   private static final float Зк衣 = 36.0F;
   private static final String З衣з = new String("Вход: ");
   private static final float Зк1 = 36.0F;
   private static final float Зкн = 15.0F;
   private static final float Зк_ = 18.0F;
   private static final float Зк0 = 18.0F;
   private static final float Зку = 15.0F;
   private static final float ЗкI = 15.0F;
   private static final float Зкы = 0.45F;
   private static final float Зкш = 0.15F;
   private static final float Зкц = 15.0F;
   private static final float З3Е = 36.0F;
   private static final float З3З = 8.0F;
   private static final float З3Н = 12.0F;
   private static final float З3Щ = 0.5F;
   private static final float З3а = 12.0F;
   private static final float З3с = 280.0F;
   private static final float З3х = 0.01F;
   private static final int З3必 = -2069642;
   private static final float З3П = 0.5F;
   private static final float З3ф = 12.0F;
   private static final float З3л = 38.0F;
   private static final float З3Д = 38.0F;
   private static final float З3Ш = 16.0F;
   private static final float З3Р = 0.35F;
   private static final float З3з = 38.0F;
   private static final float З3р = 14.0F;
   private static final float З3Г = 0.01F;
   private static final float З3т = 38.0F;
   private static final float З3А = 14.0F;
   private static final float З3г = 28.0F;
   private static final String З衣р = new String("Используй 3–16 букв, цифр или _");
   private static final String З衣Г = new String("Аккаунт добавлен");
   private static final float З3Й = 28.0F;
   private static final float З3Ф = 14.0F;
   private static final float З3Ю = 19.0F;
   private static final float З3ъ = 0.5F;
   private static final float З3Л = 14.0F;
   private static final float З3O = 36.0F;
   private static final float З3Т = 36.0F;
   private static final int З3Ч = -2069642;
   private static final float З3в = 16.0F;
   private static final String З衣А = new String("Удалён ");
   private static final float З3щ = 0.55F;
   private static final float З37 = 36.0F;
   private static final float З3l = 0.5F;
   private static final float З3о = 18.0F;
   private static final float З3Ъ = 0.5F;
   private static final float З3й = 36.0F;
   private static final float З3Я = 0.5F;
   private static final float З3Ц = 36.0F;
   private static final float З34 = 36.0F;
   private static final float З3я = 36.0F;
   private static final float З35 = 36.0F;
   private static final String З衣г = new String("Вход: ");
   private static final float З32 = 32.0F;
   private static final float З36 = 15.0F;
   private static final float З38 = 16.0F;
   private static final float З3ю = 18.0F;
   private static final float З3м = 15.0F;
   private static final float З3ь = 15.0F;
   private static final float З3и = 0.45F;
   private static final float З3е = 0.15F;
   private static final float З3М = 15.0F;
   private static final float З3ч = 36.0F;
   private static final float З3п = 36.0F;
   private static final float З3Ы = 36.0F;
   private static final String З衣Ц = new String("серверов");
   private static final float З3Б = 0.5F;
   private static final float З3西 = 18.0F;
   private static final float З3К = 15.0F;
   private static final float З3弟 = 18.0F;
   private static final int З3О = -15592681;
   private static final float З3В = 0.4F;
   private static final int З3Ь = 687865855;
   private static final float З3У = 12.0F;
   private static final double З3б = 16.0;
   private static final float З3С = 28.0F;
   private static final float З3д = 36.0F;
   private static final float З3И = 12.0F;
   private static final float З39 = 0.02F;
   private static final float З3к = 12.0F;
   private static final float З33 = 34.0F;
   private static final float З3衣 = 0.65F;
   private static final float З3Х = 0.02F;
   private static final float З31 = 8.0F;
   private static final float З3н = 24.0F;
   private static final float З3_ = 12.0F;
   private static final float З30 = 3.0F;
   private static final float З3у = 0.45F;
   private static final float З3I = 0.55F;
   private static final float З3ы = 180.0F;
   private static final float З3ш = 4.0F;
   private static final float З3ц = 0.5F;
   private static final float З衣Е = 4.0F;
   private static final float З衣З = 3.0F;
   private static final float З衣Н = 0.55F;
   private static final float З衣Щ = 0.5F;
   private static final float З衣а = 9.0F;
   private static final float З衣с = 1.2F;
   private static final float З衣х = 18.0F;
   private static final float З衣必 = 10.0F;
   private static final float З衣П = 10.0F;
   private static final float З衣ф = 64.0F;
   private static final float З衣л = 64.0F;
   private static final float З衣Д = 64.0F;
   private static final float З衣Ш = 64.0F;
   private static final String З衣4 = new String("сервер");
   private static final String З衣я = new String("сервера");
   private static final String З衣5 = new String("серверов");
   private static final String ЗХЮ = new String("_");
   private static final float З衣т = 60.0F;
   private static final String ЗХТ = new String("Player");
   private static final String ЗХЧ = new String("[A-Za-z0-9_]+");
   private static final float З衣Ж = 11.0F;
   private static final float З衣Э = 12.0F;
   private static final int З衣Й = 1441247578;
   private static final double З衣Ф = 48.0;
   private static final double З衣Ю = 28.0;
   private static final int З衣ъ = -218103809;
   private static final float З衣Л = 16.0F;
   private static final float З衣O = 5.0F;
   private static final float З衣Т = 6.0F;
   private static final float З衣Ч = 7.0F;
   private static final float З衣в = 11.0F;
   private static final float З衣ж = 11.0F;
   private static final float З衣щ = 12.0F;
   private static final float З衣7 = 16.0F;
   private static final float З衣l = 6.0F;
   private static final float З衣о = 0.85F;
   private static final float З衣Ъ = 6.0F;
   private static final float З衣й = 7.0F;
   private static final float З衣Я = 11.0F;
   private static final String ЗХщ = new String("...");
   private static final String ЗХ5 = new String("Некорректный адрес");
   private static final String ЗХэ = new String("Некорректный адрес");
   private static final String ЗХ2 = new String("Вошли как ");
   private static final long З衣э = 1700L;
   private static final float З衣2 = 0.02F;
   private static final float З衣6 = 158.0F;
   private static final float З衣8 = 8.0F;
   private static final float З衣ю = 3.0F;
   private static final float З衣м = 3.0F;
   private static final float З衣ь = 18.0F;
   private static final float З衣и = 28.0F;
   private static final float З衣е = 60.0F;
   private static final float З衣М = 6.0F;
   private static final float З衣ч = 60.0F;
   private static final float З衣п = 40.0F;
   private static final float З衣Ы = 16.0F;
   private static final float З衣诶 = 38.0F;
   private static final float З衣Б = 608.0F;
   private static final float З衣西 = 52.0F;
   private static final float З衣К = 640.0F;
   private static final float З衣弟 = 808.0F;
   private static final float З衣О = 608.0F;
   private static final float З衣В = 48.0F;
   private static final float З衣Ь = 145.0F;
   private static final float З衣У = 36.0F;
   private static final float З衣б = 16.0F;
   private static final float З衣С = 986.0F;
   private static final float З衣д = 710.0F;
   private static final float З衣И = 365.0F;
   private static final float З衣9 = 500.0F;
   private static final float З衣к = 16.0F;
   private static final float З衣3 = 90.0F;
   private static final float З衣衣 = 16.0F;
   private static final float З衣Х = 46.0F;
   private static final float З衣1 = 16.0F;
   private static final float З衣н = 8.0F;
   private static final float З衣_ = 36.0F;
   private static final float З衣0 = 16.0F;
   private static final float З衣у = 16.0F;
   private static final float З衣I = 36.0F;
   private static final float З衣ы = 16.0F;
   private static final float З衣ш = 0.016666668F;
   private static final float З衣ц = 1.0E9F;
   private static final float ЗХЕ = 0.004166667F;
   private static final float ЗХЗ = 0.05F;
   private static final float ЗХН = 14.0F;
   private static final float ЗХЩ = 18.0F;
   private static final float ЗХа = 0.26F;
   private static final float ЗХс = 0.26F;
   private static final float ЗХх = 0.22F;
   private static final float ЗХ必 = 0.22F;
   private static final float ЗХП = 0.22F;
   private static final float ЗХф = 0.22F;
   private static final float ЗХл = 0.004166667F;
   private static final float ЗХД = 1.0E-5F;
   private static final float ЗХШ = 0.15F;
   private static final float ЗХР = 8.0F;
   private static final float ЗХз = 0.15F;
   private static final float ЗХр = 8.0F;
   private static final float ЗХГ = 11.0F;
   private static final float ЗХт = 6.5F;
   private static final float ЗХА = 0.004F;
   private static final float ЗХг = 10.0F;
   private static final float ЗХЖ = 0.0015F;
   private static final float ЗХЭ = 8.0F;
   private static final float ЗХЙ = 14.0F;
   private static final float ЗХФ = 14.5F;
   private static final String ЗХ6 = new String("Вошли как ");
   private static final float ЗХъ = 0.58F;
   private static final int ЗХЛ = 100000;
   private static final int ЗХO = 1000000;
   private static final String ЗХ8 = new String("cancel");
   private static final String ЗХю = new String("Вход через Microsoft отменён");
   private static final long ЗХв = 500L;
   private static final long ЗХж = 2L;
   private static final String ЗХм = new String("cancel");
   private static final float ЗХ7 = 0.5F;
   private static final float ЗХl = 0.5F;
   private static final float ЗХо = 0.5F;
   private static final float ЗХЪ = 0.5F;
   private static final float ЗХй = 166.0F;
   private static final float ЗХЯ = 158.0F;
   private static final float ЗХЦ = 158.0F;
   private static final float ЗХ4 = 52.0F;
   private static final long ЗХя = 400L;
   private static final String ЗХь = new String("nogame");
   private static final String ЗХи = new String("noxbox");
   private static final String ЗХе = new String("child");
   private static final String ЗХМ = new String("Вход через Microsoft отменён");
   private static final String ЗХч = new String("Нет лицензии Minecraft");
   private static final String ЗХп = new String("У этого Microsoft нет Xbox");
   private static final String ЗХЫ = new String("Детский аккаунт Microsoft");
   private static final String ЗХ诶 = new String("Не удалось войти через Microsoft");
   private static final String ЗХБ = new String("Код скопирован, открой microsoft.com/link");
   private static final String ЗХК = new String("dimasik-server-icon");
   private static final String ЗХ弟 = new String("dimasik");
   private static final String ЗХО = new String("images/microsoft.png");
   private static final String ЗХВ = new String("minecraft");
   private static final String ЗХЬ = new String("textures/misc/unknown_server.png");
   private static final String ЗХУ = new String("dd.MM.yyyy");
   private static final String ЗХб = new String("Silent");
   private static final float ЗХ西 = 0.02F;
   private static final String ЗХС = new String("Night");
   private static final String ЗХд = new String("Void");
   private static final String ЗХИ = new String("Lunar");
   private static final String ЗХ9 = new String("Neon");
   private static final String ЗХк = new String("Frost");
   private static final String ЗХ3 = new String("Shadow");
   private static final String ЗХ衣 = new String("Pixel");
   private static final String ЗХХ = new String("Nova");
   private static final String ЗХ1 = new String("Dark");
   private static final String ЗХн = new String("Wild");
   private static final String ЗХ_ = new String("Ghost");
   private static final String ЗХ0 = new String("Crimson");
   private static final String ЗХу = new String("Aero");
   private static final String ЗХI = new String("Cyber");
   private static final String ЗХы = new String("Velvet");
   private static final String ЗХш = new String("Fox");
   private static final String ЗХц = new String("Soul");
   private static final String З1Е = new String("Byte");
   private static final String З1З = new String("Raven");
   private static final String З1Н = new String("Wolf");
   private static final String З1Щ = new String("Bloom");
   private static final String З1а = new String("Storm");
   private static final String З1с = new String("Echo");
   private static final String З1х = new String("Flame");
   private static final String З1必 = new String("Blade");
   private static final String З1П = new String("Mist");
   private static final String З1ф = new String("Viper");
   private static final String З1л = new String("Comet");
   private static final String З1Д = new String("Shade");
   private static final String З1Ш = new String("Pulse");
   private static final String З1Р = new String("Dream");
   private static final String З1з = new String("dimasik");
   private static final String З1р = new String("images/mainmenu/account_manager/star.png");
   private static final Identifier Ц = Identifier.fromNamespaceAndPath(ЗХ弟, ЗХО);
   private static final Identifier field_34 = Identifier.fromNamespaceAndPath(ЗХВ, ЗХЬ);
   private static final Vector4f х = new Vector4f(0.0F, 0.0F, 1.0F, 1.0F);
   private static final DateTimeFormatter field_429__DateTimeFormatter_swfmrw = DateTimeFormatter.ofPattern(ЗХУ);
   private static final String[] Ш = new String[]{ЗХб, ЗХС, ЗХд, ЗХИ, ЗХ9, ЗХк, ЗХ3, ЗХ衣, ЗХХ, ЗХ1, ЗХн, ЗХ_, ЗХ0, ЗХу, ЗХI, ЗХы};
   private static final String[] Р = new String[]{ЗХш, ЗХц, З1Е, З1З, З1Н, З1Щ, З1а, З1с, З1х, З1必, З1П, З1ф, З1л, З1Д, З1Ш, З1Р};
   private static final Identifier я = Identifier.fromNamespaceAndPath(З1з, З1р);

   public boolean Е(float var1, float var2, double var3) {
      if (!this.method_37_412()) {
         return false;
      } else if (this.accountListConfigFile.isClassicLayout()) {
         return this.Г(var1, var2, var3);
      } else if (!(this.хщ < 0.45F) && var3 != 0.0 && !this.Щщ) {
         AccountManagerPanel.Layout var5 = this.я(this.Ю_());
         AccountManagerPanel.Bounds sx = this.я(var5);
         if (this.method_42e__C_3h64rY90X9HTaSD7_irbrERWIUkUYzKht_dcscre() != null && Ю(var1, var2, sx.x, sx.y, sx.w, sx.h)) {
            this.хЙ = Е(this.хЙ - (float)var3 * 158.0F, 0.0F, this.method_42e__float(this.method_42e__C_3h64rY90X9HTaSD7_irbrERWIUkUYzKht_dcscre(), sx.w));
         } else {
            this.ы(this.l(this.method_425__List_1wvunsu()) + (var3 > 0.0 ? -1 : 1));
         }

         return true;
      } else {
         return true;
      }
   }

   public AccountManagerPanel() {
      this.ГЦ();
      if (!ЩТ) {
         ЩТ = true;
         AccountManagerPanel.AccountCard var1 = this.method_42e__C_3h64rY90X9HTaSD7_irbrERWIUkUYzKht_dcscre(this.accountListConfigFile.getLastUsedName());
         if (var1 != null) {
            this.аЦ = var1.ъМ;
            if (!var1.лЭ || field_417__User_1vwt4d7 != null && field_417__User_1vwt4d7.getName().equalsIgnoreCase(var1.ъМ)) {
               this.method_44f__void(var1);
            }
         }
      }
   }

   private void Ю(AccountManagerPanel.Layout var1, int var2) {
      AccountManagerPanel.AccountCard var3 = this.method_42e__C_3h64rY90X9HTaSD7_irbrERWIUkUYzKht_dcscre();
      SdfFont var4 = SdfFonts.mainMenuInter();
      float var5 = var1.x + 16.0F;
      float var6 = var1.y + 14.0F;
      float var7 = 608.0F;
      GuiRenderContext.drawRoundedRect(var5, var6, var7, 90.0F, 14.0F, ColorUtils.packArgb(255, 255, 255, 16.0));
      if (var3 == null) {
         this.l(var4, Localization.translate(ЗС0), var5 + var7 * 0.5F, var6 + 45.0F, 15.0F, -1325400065);
      } else {
         this.Ю(var5 + 12.0F, var6 + 21.0F, 48.0F, this.l(var3.ъМ));
         float var8 = var5 + 70.0F;
         boolean var9 = var3.ъМ.equalsIgnoreCase(this.яю());
         String var10 = var3.лЭ ? Localization.translate(ЗдЩ) : Localization.translate(Зда);
         this.method_37(var4, this.я(var3.ъМ, 130.0F, 15.0F), var8, var6 + 24.0F, 15.0F, -1);
         this.Ю(var10, var8, var6 + 36.0F, var3.лЭ, true);
         if (var9) {
            float var11 = this.Ю(var4, var10, 10.0F) + 12.0F;
            this.я(Localization.translate(ЗдШ), var8 + var11 + 6.0F, var6 + 36.0F, var2);
         }

         this.method_37(var4, Localization.translate(Здр) + var3.ъч, var8, var6 + 66.0F, 11.0F, -1929379841);
         AccountManagerPanel.Bounds var21 = this.я(var1);
         this.method_42e__void(var3, var21.w);
         if (var3.НТ.isEmpty()) {
            this.l(var4, this.я(Localization.translate(Здг), var21.w - 8.0F, 13.0F), var21.x + var21.w * 0.5F, var21.y + var21.h * 0.5F, 13.0F, -1929379841);
         } else {
            float var12 = this.method_42e__float(var3, var21.w);
            float var13 = Ья(this.хЭ / 20.0F);
            float var14 = Ья((var12 - this.хЭ) / 20.0F);
            GuiRenderContext.pushScissor(var21.x, var21.y, var21.w, var21.h);

            try {
               float var15 = var21.x - this.хЭ;

               for (AccountListConfigFile.ServerEntry var17 : var3.НТ) {
                  if (var15 + 158.0F >= var21.x && var15 <= var21.x + var21.w) {
                     this.Ю(var4, var17, var15, var21.y, method_42e__String_10kvj7p(var17).equals(this.ая), var2, var21, var13, var14);
                  }

                  var15 += 166.0F;
               }
            } finally {
               GuiRenderContext.popScissor();
            }
         }
      }
   }

   private void method_37(AccountManagerPanel.Layout var1, float var2, float var3, int var4) {
      boolean var5 = Ю(var2, var3, var1.fieldX, var1.fieldY, var1.fieldW, 36.0F);
      this.хЖ = this.хЖ + ((var5 ? 1.0F : 0.0F) - this.хЖ) * this.х7;
      this.Ю(
         var1.fieldX,
         var1.fieldY,
         var1.fieldW,
         36.0F,
         Math.max(this.хЖ, this.хЛ),
         this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd == AccountManagerPanel.FocusTarget.NICK,
         var4
      );
      this.ь(var1.fieldX, var1.fieldY, var1.fieldW, 36.0F, this.хТ);
      this.Ъ(var1.fieldX, var1.fieldY, var1.fieldW, 36.0F, this.хЛ, this.хТ, var4);
      boolean var6 = this.с.isEmpty();
      String var7 = var6 ? Localization.translate(З3э) : this.Ю(this.с.toString(), var1.fieldW - 32.0F, 15.0F);
      float var8 = var1.fieldX + 16.0F;
      float var9 = var1.fieldY + 18.0F;
      if (!var6 && this.Щж) {
         this.я(SdfFonts.mainMenuInter(), var7, var8, var9, 15.0F, var4);
      }

      this.method_37(SdfFonts.mainMenuInter(), var7, var8, var9, 15.0F, var6 ? ColorUtils.withOpacity(-1, 0.45F + 0.15F * (1.0F - this.хЛ)) : -1);
      float var10 = var8 + (var6 ? 0.0F : this.Ю(SdfFonts.mainMenuInter(), var7, 15.0F));
      this.хв = this.з(this.хв, var10);
      if (this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd == AccountManagerPanel.FocusTarget.NICK && !this.Щж && method_37_416()) {
         this.Д(this.хв, var1.fieldY, 36.0F);
      }

      boolean var11 = Ю(var2, var3, var1.genX, var1.genY, var1.genW, 36.0F);
      this.хт = this.хт + ((var11 ? 1.0F : 0.0F) - this.хт) * this.х7;
      this.Ю(var1.genX, var1.genY, var1.genW, 36.0F, this.хт, false, var4);
      this.l(SdfFonts.mainMenuInter(), Localization.translate(З3诶), var1.genX + var1.genW * 0.5F, var1.genY + 18.0F, 15.0F, -1);
   }

   private void l(SdfFont var1, String var2, float var3, float var4, float var5, int var6) {
      this.method_37(var1, var2, var3 - this.Ю(var1, var2, var5) * 0.5F, var4, var5, var6);
   }

   private void method_37(AccountManagerPanel.Layout var1, int var2) {
      if (!this.field_417__yjpfNyQDBPP1BUZF_1t8wy2x.ОЬ().isBlank()) {
         String var5 = this.field_417__yjpfNyQDBPP1BUZF_1t8wy2x.ОЬ() + "  ·  microsoft.com/link";
         this.l(SdfFonts.mainMenuInter(), this.я(var5, var1.listW - 8.0F, 12.0F), var1.listX + var1.listW * 0.5F, var1.feedbackY, 12.0F, var2);
      } else {
         float var3 = this.Нз <= System.currentTimeMillis() ? 0.0F : Ья((float)(this.Нз - System.currentTimeMillis()) / 280.0F);
         if (!(var3 <= 0.01F) && !this.а4.isEmpty()) {
            int var4 = this.ЩЧ ? -2069642 : var2;
            this.l(SdfFonts.mainMenuInter(), this.а4, var1.listX + var1.listW * 0.5F, var1.feedbackY, 12.0F, ColorUtils.withOpacity(var4, var3));
         }
      }
   }

   private void я(GuiGraphicsExtractor var1, float var2, float var3, int var4, float var5) {
      if (!(this.хщ <= 0.01F)) {
         AccountManagerPanel.Layout var6 = this.я(this.Ю_());
         List<AccountManagerPanel.AccountCard> var7 = this.method_35__List_1wvunsu();
         this.method_42e__void(var6, var7);
         float var8 = 255.0F * this.хщ;
         GuiRenderContext.setOpacity(var8);

         try {
            this.ф(var6.x, var6.y, 640.0F, 620.0F, 16.0F);
            this.я(var6, var4);
            this.method_42e__void(var6, var2, var3, var4);
            this.Ю(var6, var7, var2, var3, var4, var8);
            this.method_37(var6, var4);
            this.я(var6, var2, var3, var4);
            this.Ю(var6, var2, var3);
            this.method_37(var6, var2, var3, var4);
            this.ГЕ();
         } finally {
            GuiRenderContext.resetOpacity();
         }
      }
   }

   private static boolean method_37_416() {
      return System.currentTimeMillis() / 500L % 2L == 0L;
   }

   private static boolean method_42e__boolean(User var0) {
      if (var0.getName() != null && !var0.getName().isBlank()) {
         return var0.getXuid().filter(var0x -> !var0x.isBlank()).isPresent()
            ? true
            : var0.getProfileId() != null && !var0.getProfileId().equals(method_42e__UUID_1wvzyt7(var0.getName()));
      } else {
         return false;
      }
   }

   private float ЮЖ() {
      float var1 = Ья(this.хз);
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   private static float Ья(float var0) {
      return Е(var0, 0.0F, 1.0F);
   }

   private int method_38(int var1, float var2) {
      int var3 = Math.round((float)ColorUtils.alpha(var1) * Ья(var2));
      return var3 <= 0 ? 0 : ColorUtils.packArgb(ColorUtils.red(var1), ColorUtils.green(var1), ColorUtils.blue(var1), (double)var3);
   }

   private Vector4i Ю(float var1, float var2, int var3) {
      int var4 = this.method_38(var3, this.ЬЮ(var1));
      int var5 = this.method_38(var3, this.ЬЮ(var1 + var2));
      return new Vector4i(var4, var4, var5, var5);
   }

   private void я(int var1, float var2) {
      List<AccountManagerPanel.AccountCard> var3 = this.method_425__List_1wvunsu();
      int var4 = this.l(var3);
      this.хl = this.хl + ((float)var4 - this.хl) * this.х7;
      float var5 = 540.0F + this.Ю_();
      GuiRenderContext.pushScissor(140.0F, var5 - 100.0F, 1640.0F, 212.0F);

      try {
         for (int var6 = -1; var6 < var3.size(); var6++) {
            float var7 = (float)var6 - this.хl;
            float var8 = 960.0F + var7 * 140.0F;
            if (!(var8 < 160.0F) && !(var8 > 1760.0F)) {
               float var9 = 1.0F - Ья(Math.abs(var7));
               float var10 = 76.0F + var9 * 36.0F;
               float var11 = Ья(1.0F - Math.abs(var7) * 0.16F);
               GuiRenderContext.setOpacity(var2 * var11);
               if (var9 > 0.01F) {
                  GuiRenderContext.drawOutline(
                     var8 - var10 * 0.5F - 7.0F,
                     var5 - var10 * 0.5F - 7.0F,
                     var10 + 14.0F,
                     var10 + 14.0F,
                     3.0F,
                     (var10 + 14.0F) * 0.5F,
                     this.Ю(var8 - var10 * 0.5F - 7.0F, var10 + 14.0F, this.method_38(1888392091, var9))
                  );
               }

               if (var6 < 0) {
                  GuiRenderContext.drawRoundedRect(
                     var8 - var10 * 0.5F, var5 - var10 * 0.5F, var10, var10, var10 * 0.5F, this.Ю(var8 - var10 * 0.5F, var10, 419430399)
                  );
                  this.method_37(ЗИж, var8, var5 - 1.0F, 30.0F, -1073741825);
                  this.method_37(Localization.translate(ЗИl), var8, var5 + 79.0F, 15.0F, -1711276033);
               } else {
                  AccountManagerPanel.AccountCard var12 = var3.get(var6);
                  Identifier var13 = this.l(var12.ъМ);
                  GuiRenderContext.drawTexture(
                     var8 - var10 * 0.5F,
                     var5 - var10 * 0.5F,
                     var10,
                     var10,
                     new Vector4f(var10 * 0.5F),
                     Ю(8, 8, 8, 8),
                     this.Ю(var8 - var10 * 0.5F, var10, -1),
                     var13,
                     FilterMode.NEAREST
                  );
                  GuiRenderContext.drawTexture(
                     var8 - var10 * 0.5F,
                     var5 - var10 * 0.5F,
                     var10,
                     var10,
                     new Vector4f(var10 * 0.5F),
                     Ю(40, 8, 8, 8),
                     this.Ю(var8 - var10 * 0.5F, var10, -1),
                     var13,
                     FilterMode.NEAREST
                  );
                  if (var12.ъМ.equalsIgnoreCase(this.яю())) {
                     float var14 = var8 + var10 * 0.34F;
                     float var15 = var5 + var10 * 0.34F;
                     GuiRenderContext.drawRoundedRect(var14 - 11.0F, var15 - 11.0F, 22.0F, 22.0F, 11.0F, this.Ю(var14 - 11.0F, 22.0F, -15195106));
                     GuiRenderContext.drawRoundedRect(var14 - 8.0F, var15 - 8.0F, 16.0F, 16.0F, 8.0F, this.Ю(var14 - 8.0F, 16.0F, -9315174));
                  }

                  if (var12.лЖ) {
                     float var29 = var8 + var10 * 0.34F;
                     float var31 = var5 - var10 * 0.34F;
                     GuiRenderContext.drawTexture(
                        var29 - 9.0F, var31 - 9.0F, 18.0F, 18.0F, new Vector4f(0.0F), х, this.Ю(var29 - 9.0F, 18.0F, -1), я, FilterMode.LINEAR
                     );
                  }

                  this.method_37(this.я(var12.ъМ, 128.0F, 15.0F + var9 * 3.0F), var8, var5 + 79.0F, 15.0F + var9 * 3.0F, var6 == var4 ? -1 : -1711276033);
               }
            }
         }
      } finally {
         GuiRenderContext.popScissor();
         GuiRenderContext.setOpacity(var2);
      }

      AccountManagerPanel.AccountCard var19 = this.method_42e__C_3h64rY90X9HTaSD7_irbrERWIUkUYzKht_dcscre();
      if (var19 == null) {
         this.l(SdfFonts.mainMenuInter(), Localization.translate(ЗИI), 960.0F, var5 + 120.0F, 14.0F, -2130706433);
      } else {
         String var20 = var19.лЭ ? Localization.translate(З9З) : Localization.translate(З9Н);
         String var21 = var19.ъМ.equalsIgnoreCase(this.яю()) ? Localization.translate(З9Щ) : "";
         String var22 = var19.лЖ ? Localization.translate(З9а) : "";
         float var23 = 0.0F;

         for (String var26 : List.of(var20, var21, var22)) {
            if (!var26.isEmpty()) {
               var23 += this.Ю(SdfFonts.mainMenuInter(), var26, 11.0F) + 20.0F;
            }
         }

         float var25 = 960.0F - (var23 - 6.0F) * 0.5F;

         for (String var28 : List.of(var20, var21, var22)) {
            if (!var28.isEmpty()) {
               float var30 = this.Ю(SdfFonts.mainMenuInter(), var28, 11.0F) + 14.0F;
               int var32 = var28.equals(var21) ? 1077856633 : (var28.equals(var22) ? 1088664385 : 637534207);
               GuiRenderContext.drawRoundedRect(var25, var5 + 104.0F, var30, 21.0F, 7.0F, var32);
               this.l(SdfFonts.mainMenuInter(), var28, var25 + var30 * 0.5F, var5 + 114.0F, 11.0F, -603979777);
               var25 += var30 + 6.0F;
            }
         }

         this.l(SdfFonts.mainMenuInter(), Localization.translate(З9Ф) + var19.ъч, 960.0F, var5 + 143.0F, 13.0F, -2130706433);
         this.l(SdfFonts.mainMenuInter(), Localization.translate(З9Т), 960.0F, var5 + 176.0F, 14.0F, -1073741825);
      }
   }

   private void Ю(SdfFont var1, String var2, float var3, float var4, float var5, int var6, AccountManagerPanel.Bounds var7, float var8, float var9) {
      if (var2 != null && !var2.isEmpty()) {
         int var10 = 0;

         while (var10 < var2.length()) {
            int var11 = var2.offsetByCodePoints(var10, 1);
            float var12 = var3 + this.Ю(var1, var2.substring(0, var10), var5);
            float var13 = var3 + this.Ю(var1, var2.substring(0, var11), var5);
            float var14 = this.Ю((var12 + var13) * 0.5F, var7, var8, var9);
            if (var14 > 0.02F) {
               this.method_37(var1, var2.substring(var10, var11), var12, var4, var5, this.method_38(var6, var14));
            }

            var10 = var11;
         }
      }
   }

   private void method_42e__void(AccountListConfigFile.ServerEntry var1) {
      String var2 = var1.address().isBlank() ? var1.title() : var1.address();
      if (!var2.isBlank() && MC.gui.screen() != null) {
         ServerAddress var3;
         try {
            var3 = ServerAddress.parseString(var2);
         } catch (Exception var5) {
            this.method_37(Localization.translate(ЗХэ), true);
            return;
         }

         AccountManagerPanel.AccountCard var4 = this.method_42e__C_3h64rY90X9HTaSD7_irbrERWIUkUYzKht_dcscre();
         if (var4 != null) {
            this.method_44f__void(var4);
         }

         this.хр = 0.0F;
         ConnectScreen.startConnecting(MC.gui.screen(), MC, var3, new ServerData(var1.title(), var2, Type.OTHER), false, null);
      } else {
         this.method_37(Localization.translate(ЗХ5), true);
      }
   }

   private String я8() {
      ThreadLocalRandom var1 = ThreadLocalRandom.current();

      for (int var2 = 0; var2 < 80; var2++) {
         String var3 = var1.nextBoolean() ? "" : ЗХЮ;
         String var4 = Ш[var1.nextInt(Ш.length)] + var3 + Р[var1.nextInt(Р.length)];
         if (var1.nextFloat() < 0.58F) {
            var4 = var4 + var1.nextInt(10, 1000);
         }

         if (var4.length() > 16) {
            var4 = var4.substring(0, 16);
         }

         if (this.method_42e__C_3h64rY90X9HTaSD7_irbrERWIUkUYzKht_dcscre(var4) == null) {
            return var4;
         }
      }

      return "Player" + var1.nextInt(100000, 1000000);
   }

   private AccountManagerPanel.Layout Ю(float var1) {
      float var2 = 640.0F;
      float var3 = 230.0F + var1;
      float var4 = var2 + 16.0F;
      float var5 = 608.0F;
      float var6 = var3 + 14.0F + 90.0F + 12.0F;
      float var7 = var6 + 36.0F + 12.0F;
      float var8 = var3 + 620.0F - 16.0F - 36.0F;
      float var9 = var8 - 8.0F - 38.0F;
      float var10 = var9 - 16.0F;
      float var11 = Math.max(72.0F, var10 - 8.0F - var7);
      float var12 = Math.max(132.0F, this.Ю(SdfFonts.mainMenuInter(), Localization.translate(Здм), 13.0F) + 24.0F);
      float var13 = var5 - 8.0F - 36.0F - 8.0F - var12;
      return new AccountManagerPanel.Layout(
         var2,
         var3,
         var10,
         var4,
         var6,
         var5,
         var4,
         var7,
         var5,
         var11,
         var4,
         var9,
         var5,
         var4 + var13 + 8.0F,
         var8,
         36.0F,
         var4,
         var8,
         var13,
         var4 + var13 + 8.0F + 36.0F + 8.0F,
         var8,
         var12
      );
   }

   private float Ю(AccountManagerPanel.Layout var1, AccountManagerPanel.AccountCard var2) {
      return var1.listY + var2.тп * 60.0F - this.хШ;
   }

   private List<AccountManagerPanel.AccountCard> method_35__List_1wvunsu() {
      String var1 = this.field_430__StringBuilder_mzd42e.toString().trim().toLowerCase(Locale.ROOT);
      ArrayList var2 = new ArrayList();

      for (AccountManagerPanel.AccountCard var4 : this.ЕА) {
         if ((!var4.лЙ || !(var4.т诶 <= 0.02F)) && (var1.isEmpty() || var4.ъМ.toLowerCase(Locale.ROOT).contains(var1))) {
            var2.add(var4);
         }
      }

      return var2;
   }

   private static boolean Ю(float var0, float var1, float var2, float var3, float var4, float var5) {
      return var0 >= var2 && var1 >= var3 && var0 <= var2 + var4 && var1 <= var3 + var5;
   }

   private void Гщ() {
      ArrayList var1 = new ArrayList();

      for (AccountManagerPanel.AccountCard var3 : this.ЕА) {
         if (!var3.лЙ) {
            var1.add(new AccountListConfigFile.AccountEntry(var3.ъМ, var3.ъч, var3.лЖ, var3.лЭ, var3.НТ));
         }
      }

      this.accountListConfigFile.setAccounts(var1);
   }

   private void я(String var1, float var2, float var3, int var4) {
      SdfFont var5 = SdfFonts.mainMenuInter();
      float var6 = this.Ю(var5, var1, 11.0F) + 12.0F;
      GuiRenderContext.drawRoundedRect(var2, var3, var6, 16.0F, 6.0F, ColorUtils.withOpacity(var4, 0.85F));
      this.method_37(var5, var1, var2 + 6.0F, var3 + 7.0F, 11.0F, -1);
   }

   private float Юн() {
      return 758.0F + this.Ю_() + (1.0F - this.ЮВ()) * 12.0F;
   }

   private void ГЪ() {
      if (this.с.isEmpty()) {
         this.method_37(Localization.translate(З衣з) + this.яю(), false);
      } else {
         String var1 = method_44d__String_10kvj7p(this.с.toString());
         if (!Ч(var1)) {
            this.method_37(Localization.translate(З衣р), true);
         } else {
            AccountManagerPanel.AccountCard var2 = this.method_42e__C_3h64rY90X9HTaSD7_irbrERWIUkUYzKht_dcscre(var1);
            if (var2 != null) {
               this.аЦ = var2.ъМ;
               this.method_44f__void(var2);
               this.с.setLength(0);
               this.Щж = false;
            } else {
               AccountManagerPanel.AccountCard var3 = new AccountManagerPanel.AccountCard(
                  var1, LocalDate.now().format(field_429__DateTimeFormatter_swfmrw), false, false, new ArrayList<>(), this.Нт++
               );
               this.ЕА.add(var3);
               this.Ьи(var1);
               this.Гщ();
               this.аЦ = var1;
               this.method_44f__void(var3);
               this.с.setLength(0);
               this.Щж = false;
               this.field_430__StringBuilder_mzd42e.setLength(0);
               this.Щв = false;
               this.method_37(Localization.translate(З衣Г), false);
               this.хР = Math.max(0.0F, (float)this.ЕА.size() * 60.0F);
            }
         }
      }
   }

   private boolean method_37_43d() {
      return this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd == AccountManagerPanel.FocusTarget.SEARCH ? this.Щв : this.Щж;
   }

   private static boolean Ч(String var0) {
      return var0.length() >= 3 && var0.length() <= 16 && var0.matches(ЗХЧ);
   }

   private static Vector4f Ю(int var0, int var1, int var2, int var3) {
      return new Vector4f((float)var0 / 64.0F, (float)var1 / 64.0F, (float)var2 / 64.0F, (float)var3 / 64.0F);
   }

   private void method_42e__void(AccountManagerPanel.AccountCard var1) {
      var1.лЙ = true;
      if (var1.ъМ.equalsIgnoreCase(this.аЦ)) {
         this.аЦ = null;
      }

      this.Гщ();
      this.method_37(Localization.translate(З衣А) + var1.ъМ, false);
   }

   public boolean method_37_423() {
      return this.хр > 0.5F;
   }

   private void method_37(String var1, float var2, float var3, float var4, int var5) {
      SdfFont var6 = SdfFonts.mainMenuInter();
      float var7 = var2 - this.Ю(var6, var1, var4) * 0.5F;
      int var8 = 0;

      while (var8 < var1.length()) {
         int var9 = var1.offsetByCodePoints(var8, 1);
         String var10 = var1.substring(var8, var9);
         float var11 = this.Ю(var6, var10, var4);
         this.method_37(var6, var10, var7, var3, var4, this.method_38(var5, this.ЬЮ(var7 + var11 * 0.5F)));
         var7 += var11;
         var8 = var9;
      }
   }

   private void я(SdfFont var1, String var2, float var3, float var4, float var5, int var6) {
      float var7 = this.Ю(var1, var2, var5);
      float var8 = var5 + 4.0F;
      GuiRenderContext.drawRoundedRect(var3 - 2.0F, var4 - var8 * 0.5F, var7 + 4.0F, var8, 3.0F, ColorUtils.withOpacity(var6, 0.55F));
   }

   private static String к(int var0) {
      int var1 = var0 % 100;
      int var2 = var0 % 10;
      String var3;
      if (var1 > 10 && var1 < 20) {
         var3 = Localization.translate(З衣Ц);
      } else if (var2 == 1) {
         var3 = Localization.translate(З衣4);
      } else if (var2 >= 2 && var2 <= 4) {
         var3 = Localization.translate(З衣я);
      } else {
         var3 = Localization.translate(З衣5);
      }

      return var0 + " " + var3;
   }

   private void Ьк(boolean var1) {
      if (this.accountListConfigFile.isClassicLayout() != var1) {
         this.accountListConfigFile.setClassicLayout(var1);
         this.Щщ = this.Щ7 = false;
         this.хо = this.хЪ = 0.0F;
         this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd = AccountManagerPanel.FocusTarget.NONE;
         this.field_430__StringBuilder_mzd42e.setLength(0);
         this.с.setLength(0);
         this.Щв = this.Щж = false;
         this.хШ = this.хР = this.хФ = 0.0F;
         this.хЭ = this.хЙ = this.хЮ = 0.0F;
         this.а5 = "";
         this.ая = null;
         this.хl = (float)this.l(this.method_425__List_1wvunsu());
      }
   }

   private void Ю(
      SdfFont var1,
      AccountListConfigFile.ServerEntry var2,
      float var3,
      float var4,
      boolean var5,
      int var6,
      AccountManagerPanel.Bounds var7,
      float var8,
      float var9
   ) {
      int var10 = ColorUtils.packArgb(255, 255, 255, var5 ? 32.0 : 16.0);
      int var11 = this.method_38(var10, this.Ю(var3, var7, var8, var9));
      int var12 = this.method_38(var10, this.Ю(var3 + 158.0F, var7, var8, var9));
      if (ColorUtils.alpha(var11) > 0 || ColorUtils.alpha(var12) > 0) {
         GuiRenderContext.drawRoundedRect(var3, var4, 158.0F, 52.0F, 10.0F, new Vector4i(var11, var11, var12, var12));
      }

      if (var5) {
         int var13 = this.method_38(var6, this.Ю(var3, var7, var8, var9));
         int var14 = this.method_38(var6, this.Ю(var3 + 158.0F, var7, var8, var9));
         if (ColorUtils.alpha(var13) > 0 || ColorUtils.alpha(var14) > 0) {
            GuiRenderContext.drawOutline(var3, var4, 158.0F, 52.0F, 1.25F, 10.0F, new Vector4i(var13, var13, var14, var14));
         }
      }

      float var22 = var3 + 8.0F;
      float var23 = var4 + 10.0F;
      int var15 = this.method_38(-1, this.Ю(var22, var7, var8, var9));
      int var16 = this.method_38(-1, this.Ю(var22 + 32.0F, var7, var8, var9));
      if (ColorUtils.alpha(var15) > 0 || ColorUtils.alpha(var16) > 0) {
         GuiRenderContext.drawTexture(
            var22, var23, 32.0F, 32.0F, new Vector4f(6.0F), х, new Vector4i(var15, var15, var16, var16), this.Ц(var2.icon()), FilterMode.LINEAR
         );
      }

      float var17 = var3 + 8.0F + 32.0F + 8.0F;
      float var18 = 102.0F;
      String var19 = this.я(var2.title(), var18, 12.0F);
      String var20 = var2.address();
      boolean var21 = !var20.isBlank() && !var20.equalsIgnoreCase(var2.title());
      if (!var21) {
         this.Ю(var1, var19, var17, var4 + 26.0F, 12.0F, -1, var7, var8, var9);
      } else {
         this.Ю(var1, var19, var17, var4 + 26.0F - 8.0F, 12.0F, -1, var7, var8, var9);
         this.Ю(var1, this.я(var20, var18, 10.0F), var17, var4 + 26.0F + 8.0F, 10.0F, -1929379841, var7, var8, var9);
      }
   }

   private void Й(float var1, float var2) {
      AccountManagerPanel.AccountCard var3 = this.method_42e__C_3h64rY90X9HTaSD7_irbrERWIUkUYzKht_dcscre();
      if (var3 != null) {
         String[] var4 = new String[]{var3.лЖ ? Localization.translate(З95) : Localization.translate(З9э), Localization.translate(З92)};

         for (int var5 = 0; var5 < var4.length; var5++) {
            float var6 = 742.0F + (float)var5 * 224.0F;
            float var7 = this.Юн();
            boolean var8 = Ю(var1, var2, var6, var7, 212.0F, 34.0F);
            GuiRenderContext.drawRoundedRect(var6, var7, 212.0F, 34.0F, 10.0F, var8 ? 822083583 : 352321535);
            this.l(SdfFonts.mainMenuInter(), var4[var5], var6 + 106.0F, var7 + 17.0F, 13.0F, var5 == 1 ? -1012587 : -620756993);
         }
      }
   }

   private void я(AccountManagerPanel.Layout var1, int var2) {
      if (this.accountListConfigFile.isClassicLayout()) {
         this.Ю(var1, var2);
      } else {
         AccountManagerPanel.AccountCard var3 = this.method_42e__C_3h64rY90X9HTaSD7_irbrERWIUkUYzKht_dcscre();
         SdfFont var4 = SdfFonts.mainMenuInter();
         if (var3 != null) {
            AccountManagerPanel.Bounds var5 = this.я(var1);
            this.method_37(var4, Localization.translate(Зкз), var5.x, var5.y - 20.0F, 13.0F, -1711276033);
            this.method_42e__void(var3, var5.w);
            if (var3.НТ.isEmpty()) {
               this.l(var4, this.я(Localization.translate(ЗкА), var5.w - 8.0F, 13.0F), var5.x + var5.w * 0.5F, var5.y + var5.h * 0.5F, 13.0F, -1929379841);
            } else {
               float var6 = this.method_42e__float(var3, var5.w);
               float var7 = Ья(this.хЭ / 20.0F);
               float var8 = Ья((var6 - this.хЭ) / 20.0F);
               GuiRenderContext.pushScissor(var5.x, var5.y, var5.w, var5.h);

               try {
                  float var9 = var5.x - this.хЭ;

                  for (AccountListConfigFile.ServerEntry var11 : var3.НТ) {
                     if (var9 + 158.0F >= var5.x && var9 <= var5.x + var5.w) {
                        this.Ю(var4, var11, var9, var5.y, method_42e__String_10kvj7p(var11).equals(this.ая), var2, var5, var7, var8);
                     }

                     var9 += 166.0F;
                  }
               } finally {
                  GuiRenderContext.popScissor();
               }
            }
         }
      }
   }

   private float Ю(float var1, float var2, float var3, boolean var4) {
      float var5 = 14.5F;
      float var6 = var4 ? this.хФ : this.хЮ;
      float var7 = (float)Math.exp((double)(-var5 * var3));
      float var8 = var1 - var2;
      float var9 = (var6 + var5 * var8) * var3;
      var6 = (var6 - var5 * var9) * var7;
      if (var4) {
         this.хФ = var6;
      } else {
         this.хЮ = var6;
      }

      return var2 + (var8 + var9) * var7;
   }

   private void ы(int var1) {
      List<AccountManagerPanel.AccountCard> var2 = this.method_425__List_1wvunsu();
      int var3 = Math.max(-1, Math.min(var2.size() - 1, var1));
      this.аЦ = var3 < 0 ? null : var2.get(var3).ъМ;
      this.Щщ = false;
      this.Щ7 = false;
      this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd = AccountManagerPanel.FocusTarget.NONE;
      this.ая = null;
      this.а5 = "";
      this.хЭ = this.хЙ = this.хЮ = 0.0F;
   }

   private float з(float var1, float var2) {
      return !(Math.abs(var1 - var2) > 180.0F) && !(var1 <= 1.0F) ? var1 + (var2 - var1) * this.хж : var2;
   }

   private boolean Г(float var1, float var2, double var3) {
      if (!(this.хщ < 0.45F) && var3 != 0.0) {
         AccountManagerPanel.Layout var5 = this.я(this.Ю_());
         AccountManagerPanel.Bounds var6 = this.я(var5);
         if (Ю(var1, var2, var6.x, var6.y, var6.w, var6.h)) {
            this.хЙ = Е(this.хЙ - (float)var3 * 134.3F, 0.0F, this.method_42e__float(this.method_42e__C_3h64rY90X9HTaSD7_irbrERWIUkUYzKht_dcscre(), var6.w));
            return true;
         } else if (!Ю(var1, var2, var5.listX, var5.listY, var5.listW, var5.listH)) {
            return false;
         } else {
            this.хР = Е(this.хР - (float)var3 * 72.0F, 0.0F, this.method_42e__float(var5, this.method_35__List_1wvunsu()));
            return true;
         }
      } else {
         return false;
      }
   }

   private List<AccountManagerPanel.AccountCard> method_425__List_1wvunsu() {
      return this.method_35__List_1wvunsu().stream().filter(var0 -> !var0.лЙ).toList();
   }

   private void Г0() {
      List<AccountManagerPanel.AccountCard> var1 = this.method_35__List_1wvunsu();
      int var2 = 0;

      for (AccountManagerPanel.AccountCard var4 : var1) {
         if (!var4.лЙ) {
            float var5 = (float)(var2++);
            if (!var4.лФ) {
               var4.тп = var5;
               var4.лФ = true;
            }

            var4.тЫ = var5;
            var4.лЮ = true;
         }
      }

      for (AccountManagerPanel.AccountCard var7 : this.ЕА) {
         if (!var7.лЮ && !var7.лЙ) {
            var7.лФ = false;
         }

         var7.лЮ = false;
      }
   }

   public void ГГ() {
      this.Гл();
   }

   private float Ю_() {
      return (1.0F - this.ЮЖ()) * 28.0F;
   }

   private void Ь弟(String var1) {
      if (var1 != null) {
         for (int var2 = 0; var2 < var1.length() && this.field_430__StringBuilder_mzd42e.length() < 24; var2++) {
            char var3 = var1.charAt(var2);
            if (!Character.isISOControl(var3)) {
               this.field_430__StringBuilder_mzd42e.append(var3);
            }
         }
      }
   }

   private Identifier Ц(String var1) {
      if (var1 != null && !var1.isBlank() && !this.ж.contains(var1)) {
         Identifier var2 = this.field_430__ConcurrentHashMap_lh920v.get(var1);
         if (var2 != null) {
            return var2;
         } else {
            try {
               NativeImage var3 = NativeImage.read(Base64.getDecoder().decode(var1));
               Identifier var4 = Identifier.fromNamespaceAndPath(З衣Р, "server_icon/" + Integer.toUnsignedString(var1.hashCode()));
               MC.getTextureManager().register(var4, new DynamicTexture(() -> ЗХК, var3));
               this.field_430__ConcurrentHashMap_lh920v.put(var1, var4);
               return var4;
            } catch (Exception var51) {
               this.ж.add(var1);
               return field_34;
            }
         }
      } else {
         return field_34;
      }
   }

   private static String method_44d__String_10kvj7p(String var0) {
      if (var0 == null) {
         return "";
      } else {
         StringBuilder var1 = new StringBuilder();

         for (int var2 = 0; var2 < var0.length() && var1.length() < 16; var2++) {
            char var3 = var0.charAt(var2);
            if (var3 < 128 && (Character.isLetterOrDigit(var3) || var3 == '_')) {
               var1.append(var3);
            }
         }

         return var1.toString();
      }
   }

   private AccountManagerPanel.Bounds method_42e__C_3h64rY90X9HTaSD7_C_3tqdDL1FnocA9D3m_2tsme8(AccountManagerPanel.Layout var1) {
      float var2 = var1.x + 16.0F;
      float var3 = var1.y + 14.0F;
      float var4 = var2 + 214.0F;
      float var5 = var3 + 19.0F;
      float var6 = var2 + 640.0F - 32.0F - 12.0F - var4;
      return new AccountManagerPanel.Bounds(var4, var5, Math.max(48.0F, var6), 52.0F);
   }

   public boolean Я(float var1, float var2, int var3) {
      if (!this.method_37_412()) {
         return false;
      } else if (this.хщ < 0.45F) {
         return true;
      } else if (var3 == 0 && Ю(var1, var2, 840.0F, 88.0F, 240.0F, 32.0F)) {
         this.Ьк(var1 < 960.0F);
         return true;
      } else if (this.accountListConfigFile.isClassicLayout()) {
         return this.Щ(var1, var2, var3);
      } else {
         AccountManagerPanel.Layout var4 = this.я(this.Ю_());
         if ((
               this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd == AccountManagerPanel.FocusTarget.SEARCH
                  || !this.field_430__StringBuilder_mzd42e.isEmpty()
            )
            && Ю(var1, var2, var4.searchX, var4.searchY, var4.searchW, 36.0F)) {
            this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd = AccountManagerPanel.FocusTarget.SEARCH;
            return true;
         } else if (this.Щщ) {
            var4 = this.method_42e__C_3h64rY90X9HTaSD7_OezqaZpxSuDw9UWU_1c5cu2w();
            if (Ю(var1, var2, var4.fieldX, var4.fieldY, var4.fieldW, 36.0F)) {
               this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd = AccountManagerPanel.FocusTarget.NICK;
               return true;
            } else if (Ю(var1, var2, var4.genX, var4.genY, var4.genW, 36.0F)) {
               if (var3 == 0) {
                  this.с.setLength(0);
                  this.с.append(this.я8());
                  this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd = AccountManagerPanel.FocusTarget.NICK;
               }

               return true;
            } else if (Ю(var1, var2, var4.msX, var4.msY, var4.msW, 36.0F)) {
               if (var3 == 0) {
                  this.ГД();
               }

               return true;
            } else if (Ю(var1, var2, var4.buttonX, var4.buttonY, var4.buttonW, 38.0F)) {
               if (var3 == 0) {
                  this.ГЪ();
                  if (this.с.isEmpty() && this.method_42e__C_3h64rY90X9HTaSD7_irbrERWIUkUYzKht_dcscre() != null) {
                     this.Щщ = false;
                  }
               }

               return true;
            } else if (Ю(var1, var2, var4.x, var4.y, 640.0F, 166.0F)) {
               return true;
            } else {
               this.Щщ = false;
               this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd = AccountManagerPanel.FocusTarget.NONE;
               return true;
            }
         } else if (this.method_42e__C_3h64rY90X9HTaSD7_irbrERWIUkUYzKht_dcscre() != null && this.method_42e__boolean(var4, var1, var2, var3)) {
            return true;
         } else {
            if (this.Щ7 && this.method_42e__C_3h64rY90X9HTaSD7_irbrERWIUkUYzKht_dcscre() != null && this.хЪ > 0.2F) {
               for (int var5 = 0; var5 < 2; var5++) {
                  if (Ю(var1, var2, 742.0F + (float)var5 * 224.0F, this.Юн(), 212.0F, 34.0F)) {
                     if (var3 != 0) {
                        return true;
                     }

                     AccountManagerPanel.AccountCard var6 = this.method_42e__C_3h64rY90X9HTaSD7_irbrERWIUkUYzKht_dcscre();
                     if (var5 == 0) {
                        var6.лЖ = !var6.лЖ;
                        this.Гщ();
                     } else {
                        int var7 = this.l(this.method_425__List_1wvunsu());
                        this.method_42e__void(var6);
                        this.ы(var7 - 1);
                     }

                     return true;
                  }
               }
            }

            if (this.method_42e__C_3h64rY90X9HTaSD7_irbrERWIUkUYzKht_dcscre() != null && Ю(var1, var2, 905.0F, 540.0F + this.Ю_() + 158.0F, 110.0F, 34.0F)) {
               this.Щ7 = !this.Щ7;
               return true;
            } else {
               List<AccountManagerPanel.AccountCard> var9 = this.method_425__List_1wvunsu();

               for (int var10 = -1; var10 < var9.size(); var10++) {
                  float var11 = 960.0F + ((float)var10 - this.хl) * 140.0F;
                  if (!(var11 < 230.0F) && !(var11 > 1690.0F) && Ю(var1, var2, var11 - 62.0F, 540.0F + this.Ю_() - 66.0F, 124.0F, 155.0F)) {
                     if (var3 == 1 && var10 >= 0) {
                        this.ы(var10);
                        this.Щ7 = true;
                     } else if (var3 == 0) {
                        if (var10 < 0) {
                           this.ы(-1);
                           this.field_430__StringBuilder_mzd42e.setLength(0);
                           this.Щщ = true;
                           this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd = AccountManagerPanel.FocusTarget.NICK;
                        } else if (var10 == this.l(var9)) {
                           this.Г8();
                        } else {
                           this.ы(var10);
                        }
                     }

                     return true;
                  }
               }

               return true;
            }
         }
      }
   }

   private String Ю(String var1, float var2, float var3) {
      SdfFont var4 = SdfFonts.mainMenuInter();
      String var5 = var1;

      while (!var5.isEmpty() && this.Ю(var4, var5, var3) > var2) {
         var5 = var5.substring(var5.offsetByCodePoints(0, 1));
      }

      return var5;
   }

   private AccountManagerPanel.Layout method_42e__C_3h64rY90X9HTaSD7_OezqaZpxSuDw9UWU_1c5cu2w() {
      return this.я(this.Ю_() + (1.0F - this.ЮФ()) * 18.0F);
   }

   private void l(String var1, float var2, float var3, float var4, int var5) {
      SdfFont var6 = SdfFonts.icons();
      float var7 = var6.getRenderer().getGlyphWidth(var1.codePointAt(0), var4);
      GuiRenderContext.drawStyledText(
         var6, var1, var2 + (var4 - var7) * 1.0F, GuiRenderContext.getTextCenteredY(var6, var1, var3 + var4 * 0.5F, var4), var4, var5, 0.0F, 0.5F, 1.0F
      );
   }

   private void method_42e__void(AccountManagerPanel.Layout var1, float var2, float var3, int var4) {
      boolean var5 = Ю(var2, var3, var1.searchX, var1.searchY, var1.searchW, 36.0F);
      this.хг = this.хг + ((var5 ? 1.0F : 0.0F) - this.хг) * this.х7;
      this.Ю(
         var1.searchX,
         var1.searchY,
         var1.searchW,
         36.0F,
         Math.max(this.хг, this.хъ),
         this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd == AccountManagerPanel.FocusTarget.SEARCH,
         var4
      );
      this.ь(var1.searchX, var1.searchY, var1.searchW, 36.0F, this.хO);
      this.Ъ(var1.searchX, var1.searchY, var1.searchW, 36.0F, this.хъ, this.хO, var4);
      boolean var6 = this.field_430__StringBuilder_mzd42e.isEmpty();
      String var7 = var6 ? Localization.translate(ЗкХ) : this.Ю(this.field_430__StringBuilder_mzd42e.toString(), var1.searchW - 36.0F, 15.0F);
      float var8 = var1.searchX + 18.0F;
      float var9 = var1.searchY + 18.0F;
      if (!var6 && this.Щв) {
         this.я(SdfFonts.mainMenuInter(), var7, var8, var9, 15.0F, var4);
      }

      this.method_37(SdfFonts.mainMenuInter(), var7, var8, var9, 15.0F, var6 ? ColorUtils.withOpacity(-1, 0.45F + 0.15F * (1.0F - this.хъ)) : -1);
      float var10 = var8 + (var6 ? 0.0F : this.Ю(SdfFonts.mainMenuInter(), var7, 15.0F));
      this.хЧ = this.з(this.хЧ, var10);
      if (this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd == AccountManagerPanel.FocusTarget.SEARCH && !this.Щв && method_37_416()) {
         this.Д(this.хЧ, var1.searchY, 36.0F);
      }
   }

   private void method_42e__void(AccountManagerPanel.AccountCard var1, float var2) {
      float var3 = this.method_42e__float(var1, var2);
      this.хЙ = Е(this.хЙ, 0.0F, var3);
      if (this.хЭ > var3) {
         this.хЭ = var3;
         this.хЮ = 0.0F;
      }
   }

   private StringBuilder method_42e__StringBuilder_mzd42e() {
      return this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd == AccountManagerPanel.FocusTarget.SEARCH
         ? this.field_430__StringBuilder_mzd42e
         : this.с;
   }

   public boolean method_37_412() {
      return this.хр > 0.5F || this.хз > 0.01F;
   }

   private void ЬГ(boolean var1) {
      if (this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd == AccountManagerPanel.FocusTarget.SEARCH) {
         this.Щв = var1;
      } else if (this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd == AccountManagerPanel.FocusTarget.NICK) {
         this.Щж = var1;
      }
   }

   private float ЬЮ(float var1) {
      float var2 = Ья(Math.min(var1 - 230.0F, 1690.0F - var1) / 120.0F);
      return var2 * var2 * (3.0F - 2.0F * var2);
   }

   private void ь(float var1, float var2, float var3, float var4, float var5) {
      if (!(var5 <= 0.02F)) {
         GuiRenderContext.drawRoundedRect(var1, var2, var3, var4, 12.0F, ColorUtils.packArgb(255, 255, 255, (double)Math.round(34.0F * var5)));
      }
   }

   public float ЮУ() {
      return 1.0F - this.ЮЖ();
   }

   public boolean Ю(CharacterEvent var1) {
      if (this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd != AccountManagerPanel.FocusTarget.NONE && !(this.хщ < 0.45F)) {
         int var2 = var1.codepoint();
         if (Character.isISOControl(var2)) {
            return true;
         } else if (this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd == AccountManagerPanel.FocusTarget.SEARCH) {
            if (this.Щв) {
               this.field_430__StringBuilder_mzd42e.setLength(0);
            }

            this.Щв = false;
            if (this.field_430__StringBuilder_mzd42e.length() < 24) {
               this.field_430__StringBuilder_mzd42e.appendCodePoint(var2);
            }

            this.ГЩ();
            this.хO = 1.0F;
            return true;
         } else {
            if (var2 < 128 && (Character.isLetterOrDigit(var2) || var2 == 95)) {
               if (this.Щж) {
                  this.с.setLength(0);
               }

               this.Щж = false;
               if (this.с.length() < 16) {
                  this.с.appendCodePoint(var2);
               }

               this.хТ = 1.0F;
            }

            return true;
         }
      } else {
         return false;
      }
   }

   private void ГД() {
      if (this.field_417__yjpfNyQDBPP1BUZF_1t8wy2x.кO()) {
         this.field_417__yjpfNyQDBPP1BUZF_1t8wy2x.иЬ();
      } else {
         this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd = AccountManagerPanel.FocusTarget.NONE;
         this.field_417__yjpfNyQDBPP1BUZF_1t8wy2x.ю(this::method_42e__void, this::Ь6, (var1, var2) -> {
            MC.keyboardHandler.setClipboard(var1);
            this.method_37(Localization.translate(ЗХБ), false);

            try {
               Util.getPlatform().openUri(URI.create(var2));
            } catch (RuntimeException var4) {
            }
         });
      }
   }

   private void я(AccountManagerPanel.Layout var1, float var2, float var3, int var4) {
      boolean var5 = Ю(var2, var3, var1.buttonX, var1.buttonY, var1.buttonW, 38.0F);
      this.хГ = this.хГ + ((var5 ? 1.0F : 0.0F) - this.хГ) * this.х7;
      GuiRenderContext.drawShadow(var1.buttonX, var1.buttonY, var1.buttonW, 38.0F, 16.0F, ColorUtils.withOpacity(var4, 0.35F));
      GuiRenderContext.drawRoundedRect(var1.buttonX, var1.buttonY, var1.buttonW, 38.0F, 14.0F, var4);
      if (this.хГ > 0.01F) {
         GuiRenderContext.drawRoundedRect(
            var1.buttonX, var1.buttonY, var1.buttonW, 38.0F, 14.0F, ColorUtils.packArgb(255, 255, 255, (double)Math.round(28.0F * this.хГ))
         );
      }

      String var6 = this.с.isEmpty() ? Localization.translate(З3Ж) + this.яю() : Localization.translate(З3Э) + this.с;
      SdfFont var7 = SdfFonts.mainMenuInter();
      var6 = this.я(var6, var1.buttonW - 28.0F, 14.0F);
      float var8 = var1.buttonY + 19.0F;
      this.l(var7, var6, var1.buttonX + var1.buttonW * 0.5F, var8, 14.0F, -1);
   }

   private void Ьи(String var1) {
      String var2 = var1.toLowerCase(Locale.ROOT);
      if (this.щ.add(var2)) {
         CompletableFuture.<GameProfile>supplyAsync(
               () -> MC.services().profileResolver().fetchByName(var1).orElse(new GameProfile(method_42e__UUID_1wvzyt7(var1), var1))
            )
            .thenCompose(var0 -> MC.getSkinManager().get(var0))
            .thenAccept(var2xx -> MC.execute(() -> var2xx.ifPresent(var2xxxxx -> this.field_429__ConcurrentHashMap_lh920v.put(var2, var2xxxxx))))
            .exceptionally(var0 -> null);
      }
   }

   private void Гз() {
      if (field_417__User_1vwt4d7 == null) {
         User var1 = MC.getUser();
         if (var1 != null && method_42e__boolean(var1)) {
            field_417__User_1vwt4d7 = var1;
         }
      }

      if (field_417__User_1vwt4d7 != null) {
         String var3 = method_44d__String_10kvj7p(field_417__User_1vwt4d7.getName());
         if (Ч(var3)) {
            AccountManagerPanel.AccountCard var2 = this.method_42e__C_3h64rY90X9HTaSD7_irbrERWIUkUYzKht_dcscre(var3);
            if (var2 == null) {
               this.ЕА
                  .add(
                     0,
                     new AccountManagerPanel.AccountCard(
                        var3, LocalDate.now().format(field_429__DateTimeFormatter_swfmrw), false, true, new ArrayList<>(), this.Нт++
                     )
                  );
               this.Гщ();
            } else if (!var2.лЭ) {
               var2.лЭ = true;
               this.Гщ();
            }
         }
      }
   }

   private void method_37(String var1, boolean var2) {
      this.а4 = var1;
      this.ЩЧ = var2;
      this.Нз = System.currentTimeMillis() + 1700L;
   }

   private int l(List<AccountManagerPanel.AccountCard> var1) {
      for (int var2 = 0; var2 < var1.size(); var2++) {
         if (var1.get(var2).ъМ.equalsIgnoreCase(this.аЦ)) {
            return var2;
         }
      }

      return -1;
   }

   public void Гк() {
      this.хр = this.хр > 0.5F ? 0.0F : 1.0F;
      if (this.хр > 0.5F) {
         this.ГЦ();
         this.Щщ = false;
         this.Щ7 = false;
         this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd = AccountManagerPanel.FocusTarget.NONE;
         this.field_430__StringBuilder_mzd42e.setLength(0);
         if (this.аЦ == null) {
            AccountManagerPanel.AccountCard var1 = this.method_42e__C_3h64rY90X9HTaSD7_irbrERWIUkUYzKht_dcscre(this.яю());
            if (var1 != null) {
               this.аЦ = var1.ъМ;
            } else if (!this.ЕА.isEmpty()) {
               this.аЦ = this.ЕА.getFirst().ъМ;
            }
         }

         this.хl = (float)this.l(this.method_425__List_1wvunsu());
      } else {
         this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd = AccountManagerPanel.FocusTarget.NONE;
      }
   }

   private float Ю(float var1, AccountManagerPanel.Bounds var2, float var3, float var4) {
      float var5 = Math.min(112.0F, var2.w * 0.46F);
      float var6 = 1.0F;
      if (var3 > 0.001F) {
         float var7 = Ья((var1 - var2.x) / var5);
         float var8 = var7 * var7 * (3.0F - 2.0F * var7);
         var6 *= 1.0F - var3 + var3 * var8;
      }

      if (var4 > 0.001F) {
         float var9 = Ья((var2.x + var2.w - var1) / var5);
         float var10 = var9 * var9 * (3.0F - 2.0F * var9);
         var6 *= 1.0F - var4 + var4 * var10;
      }

      return var6;
   }

   private static float Е(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   private void Ю(float var1, float var2, float var3, float var4, float var5, boolean var6, int var7) {
      GuiRenderContext.drawRoundedRect(var1, var2, var3, var4, 12.0F, ColorUtils.packArgb(255, 255, 255, 16.0));
      int var8 = var6 ? var7 : ColorUtils.packArgb(255, 255, 255, (double)Math.round(28.0F + 36.0F * var5));
      GuiRenderContext.drawOutline(var1, var2, var3, var4, 1.0F, 12.0F, var8);
   }

   private PlayerSkin method_44f__PlayerSkin_xxhz81(String var1) {
      this.Ьи(var1);
      PlayerSkin var2 = this.field_429__ConcurrentHashMap_lh920v.get(var1.toLowerCase(Locale.ROOT));
      return var2 != null ? var2 : DefaultPlayerSkin.get(method_42e__UUID_1wvzyt7(var1));
   }

   private float ЮВ() {
      float var1 = Ья(this.хЪ);
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   private void Ю(AccountManagerPanel.Layout var1, float var2, float var3) {
      boolean var4 = Ю(var2, var3, var1.msX, var1.msY, var1.msW, 36.0F);
      this.хА = this.хА + ((var4 ? 1.0F : 0.0F) - this.хА) * this.х7;
      this.Ю(var1.msX, var1.msY, var1.msW, 36.0F, this.хА, this.field_417__yjpfNyQDBPP1BUZF_1t8wy2x.кO(), -2069642);
      if (this.field_417__yjpfNyQDBPP1BUZF_1t8wy2x.кO()) {
         float var6 = 16.0F;
         this.l(З3ж, var1.msX + (var1.msW - var6) * 0.55F, var1.msY + (36.0F - var6) * 0.5F, var6, -1);
      } else {
         float var5 = 18.0F;
         GuiRenderContext.drawTexture(var1.msX + (var1.msW - var5) * 0.5F, var1.msY + (36.0F - var5) * 0.5F, var5, var5, 2.0F, х, -1, Ц, FilterMode.LINEAR);
      }
   }

   private AccountManagerPanel.AccountCard method_42e__C_3h64rY90X9HTaSD7_irbrERWIUkUYzKht_dcscre(String var1) {
      String var2 = var1.toLowerCase(Locale.ROOT);

      for (AccountManagerPanel.AccountCard var4 : this.ЕА) {
         if (!var4.лЙ && var4.ъМ.toLowerCase(Locale.ROOT).equals(var2)) {
            return var4;
         }
      }

      return null;
   }

   private AccountManagerPanel.Bounds я(AccountManagerPanel.Layout var1) {
      return this.accountListConfigFile.isClassicLayout()
         ? this.method_42e__C_3h64rY90X9HTaSD7_C_3tqdDL1FnocA9D3m_2tsme8(var1)
         : new AccountManagerPanel.Bounds(var1.x + 16.0F, var1.y + 38.0F, 608.0F, 52.0F);
   }

   private boolean method_42e__boolean(AccountManagerPanel.Layout var1, float var2, float var3, int var4) {
      if (var4 != 0) {
         return false;
      } else {
         AccountManagerPanel.AccountCard var5 = this.method_42e__C_3h64rY90X9HTaSD7_irbrERWIUkUYzKht_dcscre();
         AccountManagerPanel.Bounds var6 = this.я(var1);
         if (var5 != null && Ю(var2, var3, var6.x, var6.y, var6.w, var6.h)) {
            this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd = AccountManagerPanel.FocusTarget.NONE;
            if (var5.НТ.isEmpty()) {
               return true;
            } else {
               for (int var7 = 0; var7 < var5.НТ.size(); var7++) {
                  float var8 = var6.x - this.хЭ + (float)var7 * 166.0F;
                  if (!(var8 + 158.0F < var6.x) && !(var8 > var6.x + var6.w) && Ю(var2, var3, var8, var6.y, 158.0F, 52.0F)) {
                     AccountListConfigFile.ServerEntry var9 = var5.НТ.get(var7);
                     String var10 = method_42e__String_10kvj7p(var9);
                     long var11 = System.currentTimeMillis();
                     boolean var13 = var10.equals(this.а5) && var11 - this.Нр < 400L;
                     this.а5 = var10;
                     this.Нр = var11;
                     this.ая = var10;
                     if (var13) {
                        this.method_42e__void(var9);
                     }

                     return true;
                  }
               }

               return true;
            }
         } else {
            return false;
         }
      }
   }

   private Identifier l(String var1) {
      return this.method_44f__PlayerSkin_xxhz81(var1).body().texturePath();
   }

   private static UUID method_42e__UUID_1wvzyt7(String var0) {
      return UUID.nameUUIDFromBytes(("OfflinePlayer:" + var0).getBytes(StandardCharsets.UTF_8));
   }

   private AccountManagerPanel.AccountCard method_42e__C_3h64rY90X9HTaSD7_irbrERWIUkUYzKht_dcscre() {
      return this.аЦ == null ? null : this.method_42e__C_3h64rY90X9HTaSD7_irbrERWIUkUYzKht_dcscre(this.аЦ);
   }

   private void ГЩ() {
      this.хР = 0.0F;
      List<AccountManagerPanel.AccountCard> var1 = this.method_425__List_1wvunsu();
      if (this.l(var1) < 0 && !var1.isEmpty()) {
         this.аЦ = var1.getFirst().ъМ;
      }
   }

   private void method_42e__void(User var1) {
      field_417__User_1vwt4d7 = var1;
      ((MinecraftSessionAccessor)MC).dimasik$setSession(var1);
      String var2 = method_44d__String_10kvj7p(var1.getName());
      if (!Ч(var2)) {
         this.method_37(Localization.translate(ЗХ2) + var1.getName(), false);
      } else {
         AccountManagerPanel.AccountCard var3 = this.method_42e__C_3h64rY90X9HTaSD7_irbrERWIUkUYzKht_dcscre(var2);
         if (var3 == null) {
            var3 = new AccountManagerPanel.AccountCard(
               var2, LocalDate.now().format(field_429__DateTimeFormatter_swfmrw), false, true, new ArrayList<>(), this.Нт++
            );
            this.ЕА.add(0, var3);
            this.Ьи(var2);
         } else if (!var3.лЭ) {
            var3.лЭ = true;
         }

         this.аЦ = var2;
         this.ая = null;
         this.хЭ = 0.0F;
         this.хЙ = 0.0F;
         this.хЮ = 0.0F;
         this.Гщ();
         this.accountListConfigFile.setLastUsedName(var2);
         this.Щщ = false;
         this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd = AccountManagerPanel.FocusTarget.NONE;
         this.method_37(Localization.translate(ЗХ6) + var2, false);
      }
   }

   private void Гц() {
      ServerList var1;
      try {
         var1 = new ServerList(MC);
         var1.load();
      } catch (RuntimeException var11) {
         return;
      }

      boolean var2 = false;

      for (AccountManagerPanel.AccountCard var4 : this.ЕА) {
         for (int var5 = 0; var5 < var4.НТ.size(); var5++) {
            AccountListConfigFile.ServerEntry var6 = var4.НТ.get(var5);
            if (var6.icon().isBlank()) {
               ServerData var7 = Ю(var1, var6);
               if (var7 != null && var7.getIconBytes() != null) {
                  byte[] var8 = ServerData.validateIcon(var7.getIconBytes());
                  if (var8 != null && var8.length != 0) {
                     String var9 = var6.name().isBlank() && var7.name != null ? var7.name : var6.name();
                     String var10 = var6.address().isBlank() && var7.ip != null ? var7.ip : var6.address();
                     var4.НТ.set(var5, new AccountListConfigFile.ServerEntry(var9, var10, Base64.getEncoder().encodeToString(var8)));
                     var2 = true;
                  }
               }
            }
         }
      }

      if (var2) {
         this.Гщ();
      }
   }

   private float Ю(SdfFont var1, String var2, float var3) {
      return GuiRenderContext.getTextWidth(var1, var2, var3, 1.0F);
   }

   private void Ю(AccountManagerPanel.Layout var1, AccountManagerPanel.AccountCard var2, float var3, int var4) {
      int var5 = ColorUtils.packArgb(255, 255, 255, (double)Math.round(22.0F * var2.тБ));
      GuiRenderContext.drawRoundedRect(var1.listX, var3, var1.listW, 54.0F, 16.0F, ColorUtils.lerpRgba(var5, var4, var2.т西));
      this.Ю(var1.listX + 8.0F, var3 + 11.0F, 32.0F, this.l(var2.ъМ));
      int var6 = ColorUtils.lerpRgba(-1579026, -1, Math.max(var2.тБ, var2.т西));
      int var7 = ColorUtils.lerpRgba(-1929379841, -419430401, var2.т西);
      float var8 = var1.listX + 48.0F;
      SdfFont var9 = SdfFonts.mainMenuInter();
      boolean var10 = var2.ъМ.equalsIgnoreCase(this.яю());
      String var11 = var2.лЭ ? Localization.translate(ЗСТ) : Localization.translate(ЗСЧ);
      String var12 = Localization.translate(ЗСв);
      float var13 = this.Ю(var9, var11, 10.0F) + 12.0F;
      float var14 = var10 ? this.Ю(var9, var12, 10.0F) + 12.0F : 0.0F;
      float var15 = var13 + (var10 ? var14 + 6.0F : 0.0F);
      float var16 = var1.listW - 40.0F - 8.0F;
      float var17 = Math.max(56.0F, var16 - 48.0F - var15);
      String var18 = this.я(var2.ъМ, var17, 14.0F);
      this.method_37(var9, var18, var8, var3 + 18.0F, 14.0F, var6);
      float var19 = var8 + this.Ю(var9, var18, 14.0F) + 8.0F;
      this.Ю(var11, var19, var3 + 9.0F, var2.лЭ, var2.т西 > 0.5F);
      if (var10) {
         this.я(var12, var19 + var13 + 6.0F, var3 + 9.0F, var4);
      }

      String var20 = Localization.translate(ЗСь) + var2.ъч;
      String var21 = var2.НТ.isEmpty() ? Localization.translate(ЗСи) : к(var2.НТ.size());
      if (!var2.НТ.isEmpty()) {
         var21 = var21 + " · " + var2.НТ.getFirst().title();
      }

      float var22 = Math.min(180.0F, this.Ю(var9, var21, 11.0F));
      float var23 = Math.max(40.0F, var16 - 48.0F - var22 - 10.0F);
      this.method_37(var9, this.я(var20, var23, 11.0F), var8, var3 + 38.0F, 11.0F, var7);
      String var24 = this.я(var21, var22, 11.0F);
      this.method_37(var9, var24, var1.listX + var16 - this.Ю(var9, var24, 11.0F), var3 + 38.0F, 11.0F, var7);
      float var25 = 15.0F;
      this.l(
         ЗСУ, this.method_42e__float(var1) + (40.0F - var25) * 0.5F, var3 + (54.0F - var25) * 0.5F, var25, ColorUtils.lerpRgba(-1711276033, -45732, var2.тК)
      );
   }

   public void ГЦ() {
      this.ЕА.clear();

      try {
         this.accountListConfigFile.load();
      } catch (RuntimeException var4) {
         return;
      }

      for (AccountListConfigFile.AccountEntry var2 : this.accountListConfigFile.getAccounts()) {
         String var3 = method_44d__String_10kvj7p(var2.name());
         if (Ч(var3) && this.method_42e__C_3h64rY90X9HTaSD7_irbrERWIUkUYzKht_dcscre(var3) == null) {
            this.ЕА.add(new AccountManagerPanel.AccountCard(var3, var2.date(), var2.favorite(), var2.licensed(), new ArrayList<>(var2.servers()), this.Нт++));
         }
      }

      if (this.аЦ != null && this.method_42e__C_3h64rY90X9HTaSD7_irbrERWIUkUYzKht_dcscre(this.аЦ) == null) {
         this.аЦ = null;
      }

      this.Гз();

      for (AccountManagerPanel.AccountCard var6 : this.ЕА) {
         this.Ьи(var6.ъМ);
      }

      this.Гц();
   }

   private float method_37(List<AccountManagerPanel.AccountCard> var1) {
      int var2 = 0;

      for (AccountManagerPanel.AccountCard var4 : var1) {
         if (!var4.лЙ) {
            var2++;
         }
      }

      return var2 == 0 ? 0.0F : (float)var2 * 60.0F - 6.0F;
   }

   private void Ю(AccountManagerPanel.Layout var1, List<AccountManagerPanel.AccountCard> var2, float var3, float var4, int var5, float var6) {
      if (var2.isEmpty()) {
         String var22 = this.field_430__StringBuilder_mzd42e.isEmpty() ? Localization.translate(Збц) : Localization.translate(ЗСЕ);
         this.l(SdfFonts.mainMenuInter(), var22, var1.listX + var1.listW * 0.5F, var1.listY + var1.listH * 0.5F, 16.0F, -1929379841);
      } else {
         GuiRenderContext.pushScissor(var1.listX, var1.listY, var1.listW, var1.listH);

         try {
            for (int var7 = 0; var7 < var2.size(); var7++) {
               AccountManagerPanel.AccountCard var8 = var2.get(var7);
               float var9 = this.Ю(var1, var8);
               if (!(var9 + 54.0F < var1.listY) && !(var9 > var1.listY + var1.listH)) {
                  boolean var10 = Ю(
                     var3,
                     var4,
                     var1.listX,
                     Math.max(var9, var1.listY),
                     var1.listW,
                     Math.min(var9 + 54.0F, var1.listY + var1.listH) - Math.max(var9, var1.listY)
                  );
                  boolean var11 = var10 && Ю(var3, var4, this.method_42e__float(var1), var9, 40.0F, 54.0F);
                  var8.тБ = var8.тБ + ((var10 ? 1.0F : 0.0F) - var8.тБ) * this.х7;
                  var8.тК = var8.тК + ((var11 ? 1.0F : 0.0F) - var8.тК) * this.х7;
                  float var12 = var8.ъМ.equalsIgnoreCase(this.аЦ) ? 1.0F : 0.0F;
                  var8.т西 = var8.т西 + (var12 - var8.т西) * this.х7;
                  float var13 = var6 * Ья(var8.т诶);
                  float var14 = Е(this.хФ * 0.016F, -12.0F, 12.0F);
                  if (Math.abs(var14) > 0.7F) {
                     byte var15 = 3;

                     for (int var16 = var15; var16 >= 1; var16--) {
                        float var17 = (float)var16 / (float)(var15 + 1);
                        GuiRenderContext.setOpacity(var13 * 0.2F * (1.0F - var17));
                        this.Ю(var1, var8, var9 + var14 * var17, var5);
                     }
                  }

                  GuiRenderContext.setOpacity(var13);
                  this.Ю(var1, var8, var9, var5);
                  GuiRenderContext.setOpacity(var6);
               }
            }
         } finally {
            GuiRenderContext.popScissor();
         }

         float var21 = this.method_42e__float(var1, var2);
         if (var21 > 1.0F) {
            float var23 = this.method_37(var2);
            float var24 = Math.max(48.0F, var1.listH * var1.listH / var23);
            float var25 = var1.listY + (var1.listH - var24) * (this.хШ / var21);
            GuiRenderContext.drawRoundedRect(var1.listX + var1.listW + 6.0F, var25, 3.0F, var24, 1.5F, var5);
         }
      }
   }

   private void Ю(String var1, float var2, float var3, boolean var4, boolean var5) {
      SdfFont var6 = SdfFonts.mainMenuInter();
      float var7 = this.Ю(var6, var1, 11.0F) + 12.0F;
      int var8 = var4 ? 1441247578 : ColorUtils.packArgb(255, 255, 255, var5 ? 48.0 : 28.0);
      int var9 = var4 ? -7261 : -218103809;
      GuiRenderContext.drawRoundedRect(var2, var3, var7, 16.0F, 5.0F, var8);
      this.method_37(var6, var1, var2 + 6.0F, var3 + 7.0F, 11.0F, var9);
   }

   private void method_42e__void(AccountManagerPanel.Layout var1, List<AccountManagerPanel.AccountCard> var2) {
      this.хР = Е(this.хР, 0.0F, this.method_42e__float(var1, var2));
   }

   private void method_44f__void(AccountManagerPanel.AccountCard var1) {
      User var2 = var1.лЭ && field_417__User_1vwt4d7 != null && field_417__User_1vwt4d7.getName().equalsIgnoreCase(var1.ъМ)
         ? field_417__User_1vwt4d7
         : new User(var1.ъМ, method_42e__UUID_1wvzyt7(var1.ъМ), "", Optional.empty(), Optional.empty());
      ((MinecraftSessionAccessor)MC).dimasik$setSession(var2);
      this.accountListConfigFile.setLastUsedName(var1.ъМ);
      this.method_37(Localization.translate(З衣г) + var1.ъМ, false);
   }

   private float method_42e__float(AccountManagerPanel.AccountCard var1, float var2) {
      if (var1 != null && !var1.НТ.isEmpty()) {
         float var3 = (float)var1.НТ.size() * 158.0F + (float)(var1.НТ.size() - 1) * 8.0F;
         return Math.max(0.0F, var3 - var2);
      } else {
         return 0.0F;
      }
   }

   private void Ь6(String var1) {
      if (ЗХ8.equals(var1)) {
         this.method_37(Localization.translate(ЗХю), false);
      } else {
         String var3 = var1 == null ? "" : var1;

         String var2 = switch (var3) {
            case "cancel" -> ЗХМ;
            case "nogame" -> ЗХч;
            case "noxbox" -> ЗХп;
            case "child" -> ЗХЫ;
            default -> ЗХ诶;
         };
         this.method_37(Localization.translate(var2), true);
      }
   }

   private boolean Щ(float var1, float var2, int var3) {
      if (this.хщ < 0.45F) {
         return false;
      } else {
         AccountManagerPanel.Layout var4 = this.я(this.Ю_());
         boolean var5 = Ю(var1, var2, var4.x, var4.y, 640.0F, 620.0F);
         if (!var5) {
            this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd = AccountManagerPanel.FocusTarget.NONE;
            return false;
         } else if (Ю(var1, var2, var4.searchX, var4.searchY, var4.searchW, 36.0F)) {
            this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd = AccountManagerPanel.FocusTarget.SEARCH;
            this.Щв = false;
            return true;
         } else if (Ю(var1, var2, var4.fieldX, var4.fieldY, var4.fieldW, 36.0F)) {
            this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd = AccountManagerPanel.FocusTarget.NICK;
            this.Щж = false;
            return true;
         } else if (Ю(var1, var2, var4.genX, var4.genY, var4.genW, 36.0F)) {
            if (var3 == 0) {
               this.с.setLength(0);
               this.Щж = false;
               this.с.append(this.я8());
               this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd = AccountManagerPanel.FocusTarget.NICK;
               this.хТ = 1.0F;
            }

            return true;
         } else if (Ю(var1, var2, var4.buttonX, var4.buttonY, var4.buttonW, 38.0F)) {
            if (var3 == 0) {
               this.ГЪ();
            }

            return true;
         } else if (Ю(var1, var2, var4.msX, var4.msY, var4.msW, 36.0F)) {
            if (var3 == 0) {
               this.ГД();
            }

            return true;
         } else if (this.method_42e__boolean(var4, var1, var2, var3)) {
            return true;
         } else {
            this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd = AccountManagerPanel.FocusTarget.NONE;
            this.Щв = false;
            this.Щж = false;
            if (!Ю(var1, var2, var4.listX, var4.listY, var4.listW, var4.listH)) {
               return true;
            } else {
               List<AccountManagerPanel.AccountCard> var6 = this.method_35__List_1wvunsu();

               for (int var7 = 0; var7 < var6.size(); var7++) {
                  AccountManagerPanel.AccountCard var8 = var6.get(var7);
                  float var9 = this.Ю(var4, var8);
                  if (!(var9 + 54.0F < var4.listY) && !(var9 > var4.listY + var4.listH) && !var8.лЙ && Ю(var1, var2, var4.listX, var9, var4.listW, 54.0F)) {
                     if (var3 != 1 && (var3 != 0 || !Ю(var1, var2, this.method_42e__float(var4), var9, 40.0F, 54.0F))) {
                        if (var3 == 0) {
                           if (this.аЦ == null || !this.аЦ.equalsIgnoreCase(var8.ъМ)) {
                              this.хЭ = 0.0F;
                              this.хЙ = 0.0F;
                              this.хЮ = 0.0F;
                              this.ая = null;
                              this.а5 = "";
                           }

                           this.аЦ = var8.ъМ;
                           this.с.setLength(0);
                           this.Щж = false;
                           this.method_44f__void(var8);
                        }
                     } else {
                        this.method_42e__void(var8);
                     }

                     return true;
                  }
               }

               return true;
            }
         }
      }
   }

   public void Ю(GuiGraphicsExtractor var1, float var2, float var3, int var4, float var5) {
      this.хщ = this.ЮЖ() * Ья(var5);
      if (!(this.хщ <= 0.01F)) {
         if (this.accountListConfigFile.isClassicLayout()) {
            this.я(var1, var2, var3, var4, var5);
         } else {
            AccountManagerPanel.Layout var6 = this.я(this.Ю_());
            float var7 = 255.0F * this.хщ;
            GuiRenderContext.setOpacity(var7);

            try {
               float var8 = Math.max(1.0F, (float)MC.getWindow().getScreenWidth());
               float var9 = Math.max(1.0F, (float)MC.getWindow().getScreenHeight());
               float var10 = Math.min(var8 / 1920.0F, var9 / 1080.0F);
               float var11 = var8 / var10;
               float var12 = var9 / var10;
               float var13 = (1920.0F - var11) * 0.5F;
               float var14 = (1080.0F - var12) * 0.5F;
               GuiRenderContext.drawBlur(var13, var14, var11, var12, 38.0F, 0.0F, -1);
               GuiRenderContext.drawRoundedRect(var13, var14, var11, var12, 0.0F, -1677194736);
               SdfFont var15 = SdfFonts.mainMenuInter();
               float var16 = (float)(System.nanoTime() % 2000000000L) / 2.0E9F;
               float var17 = 0.5F - 0.5F * (float)Math.cos(Math.PI * (double)var16);
               int var18 = ColorUtils.lerpRgbaVector(var4, -1, 0.35F);
               GuiRenderContext.drawShinyText(var15, Зба, 62.0F, GuiRenderContext.getCenteredY(var15, 48.0F, 17.0F), 17.0F, var4, var18, var17);
               this.ГЕ();
               LocalDateTime var19 = LocalDateTime.now();
               String var20 = var19.format(DateTimeFormatter.ofPattern(Збф, Locale.forLanguageTag(Збл)));
               this.method_37(var15, var20, 1784.0F - this.Ю(var15, var20, 14.0F), 48.0F, 14.0F, -1711276033);
               this.method_37(var15, var19.format(DateTimeFormatter.ofPattern(ЗбГ)), 1800.0F, 48.0F, 19.0F, -218103809);
               String var21 = Localization.translate(ЗбЭ);
               int var22 = var21.lastIndexOf(ЗбЙ);
               float var23 = 960.0F - this.Ю(var15, var21, 35.0F) * 0.5F;
               float var24 = 238.0F + this.Ю_();
               if (var22 >= 0) {
                  String var25 = var21.substring(0, var22);
                  this.method_37(var15, var25, var23, var24, 35.0F, -167772161);
                  GuiRenderContext.drawShinyText(
                     var15, ЗбЧ, var23 + this.Ю(var15, var25, 35.0F), GuiRenderContext.getCenteredY(var15, var24, 35.0F), 35.0F, var4, var18, var17
                  );
               } else {
                  this.l(var15, var21, 960.0F, var24, 35.0F, -167772161);
               }

               this.l(var15, Localization.translate(ЗбЪ), 960.0F, 279.0F + this.Ю_(), 18.0F, -1711276033);
               this.я(var4, var7);
               if (this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd == AccountManagerPanel.FocusTarget.SEARCH
                  || !this.field_430__StringBuilder_mzd42e.isEmpty()) {
                  this.method_42e__void(var6, var2, var3, var4);
               }

               if (this.хо > 0.001F) {
                  AccountManagerPanel.Layout var51 = this.method_42e__C_3h64rY90X9HTaSD7_OezqaZpxSuDw9UWU_1c5cu2w();
                  GuiRenderContext.setOpacity(var7 * this.ЮФ());

                  try {
                     this.method_37(var15, Localization.translate(Зб5), var51.x + 16.0F, var51.y + 25.0F, 17.0F, -218103809);
                     this.method_37(var51, var2, var3, var4);
                     this.Ю(var51, var2, var3);
                     this.я(var51, var2, var3, var4);
                  } finally {
                     GuiRenderContext.setOpacity(var7);
                  }
               }

               if (this.method_42e__C_3h64rY90X9HTaSD7_irbrERWIUkUYzKht_dcscre() != null) {
                  if (this.хЪ > 0.001F) {
                     GuiRenderContext.setOpacity(var7 * this.ЮВ());

                     try {
                        this.Й(var2, var3);
                     } finally {
                        GuiRenderContext.setOpacity(var7);
                     }
                  }

                  GuiRenderContext.setOpacity(var7 * (1.0F - this.ЮФ()));

                  try {
                     this.я(var6, var4);
                  } finally {
                     GuiRenderContext.setOpacity(var7);
                  }
               }

               this.method_37(var6, var4);
               List<AccountManagerPanel.AccountCard> var52 = this.method_425__List_1wvunsu();
               int var26 = this.l(var52);
               String var27 = var26 < 0 ? Localization.translate(Збм) : var26 + 1 + " / " + var52.size();
               String var28 = var27 + "     " + Localization.translate(Збь);
               float var29 = this.Ю(var15, var28, 13.0F) + 34.0F;
               this.l(var15, var28, 960.0F, 1038.0F, 13.0F, -1073741825);
            } finally {
               GuiRenderContext.resetOpacity();
            }
         }
      }
   }

   private String я(String var1, float var2, float var3) {
      if (var1 != null && !var1.isEmpty()) {
         SdfFont var4 = SdfFonts.mainMenuInter();
         if (this.Ю(var4, var1, var3) <= var2) {
            return var1;
         } else {
            String var5 = ЗХщ;
            float var6 = Math.max(0.0F, var2 - this.Ю(var4, var5, var3));
            int var7 = 0;

            while (var7 < var1.length()) {
               int var8 = var1.offsetByCodePoints(var7, 1);
               if (this.Ю(var4, var1.substring(0, var8), var3) > var6) {
                  break;
               }

               var7 = var8;
            }

            return var1.substring(0, var7) + var5;
         }
      } else {
         return "";
      }
   }

   private float ЮФ() {
      float var1 = Ья(this.хо);
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   private void Гл() {
      long var1 = System.nanoTime();
      float var3 = this.НГ == 0L ? 0.016666668F : Е((float)(var1 - this.НГ) / 1.0E9F, 0.004166667F, 0.05F);
      this.НГ = var1;
      this.х7 = 1.0F - (float)Math.exp((double)(-var3 * 14.0F));
      this.хж = 1.0F - (float)Math.exp((double)(-var3 * 18.0F));
      this.хз = this.хр > this.хз ? Math.min(this.хр, this.хз + var3 / 0.26F) : Math.max(this.хр, this.хз - var3 / 0.26F);
      float var4 = this.Щщ ? 1.0F : 0.0F;
      this.хо = var4 > this.хо ? Math.min(var4, this.хо + var3 / 0.22F) : Math.max(var4, this.хо - var3 / 0.22F);
      float var5 = this.Щ7 && this.method_42e__C_3h64rY90X9HTaSD7_irbrERWIUkUYzKht_dcscre() != null ? 1.0F : 0.0F;
      this.хЪ = var5 > this.хЪ ? Math.min(var5, this.хЪ + var3 / 0.22F) : Math.max(var5, this.хЪ - var3 / 0.22F);
      float var6 = var3;
      float var7 = 0.004166667F;

      while (var6 > 1.0E-5F) {
         float var8 = Math.min(var7, var6);
         this.хШ = this.Ю(this.хШ, this.хР, var8, true);
         this.хЭ = this.Ю(this.хЭ, this.хЙ, var8, false);
         var6 -= var8;
      }

      if (Math.abs(this.хР - this.хШ) < 0.15F && Math.abs(this.хФ) < 8.0F) {
         this.хШ = this.хР;
         this.хФ = 0.0F;
      }

      if (Math.abs(this.хЙ - this.хЭ) < 0.15F && Math.abs(this.хЮ) < 8.0F) {
         this.хЭ = this.хЙ;
         this.хЮ = 0.0F;
      }

      float var15 = 1.0F - (float)Math.exp((double)(-var3 * 11.0F));
      this.хъ = this.хъ
         + ((this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd == AccountManagerPanel.FocusTarget.SEARCH ? 1.0F : 0.0F) - this.хъ) * var15;
      this.хЛ = this.хЛ
         + ((this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd == AccountManagerPanel.FocusTarget.NICK ? 1.0F : 0.0F) - this.хЛ) * var15;
      float var9 = 1.0F - (float)Math.exp((double)(-var3 * 6.5F));
      this.хO = this.хO + (0.0F - this.хO) * var9;
      this.хТ = this.хТ + (0.0F - this.хТ) * var9;
      if (Math.abs(this.хр - this.хз) < 0.004F) {
         this.хз = this.хр;
      }

      this.Г0();
      float var10 = 1.0F - (float)Math.exp((double)(-var3 * 10.0F));

      for (AccountManagerPanel.AccountCard var12 : this.ЕА) {
         if (!var12.лЙ) {
            var12.тп = var12.тп + (var12.тЫ - var12.тп) * var10;
            if (Math.abs(var12.тЫ - var12.тп) < 0.0015F) {
               var12.тп = var12.тЫ;
            }
         }

         float var13 = var12.лЙ ? 8.0F : 14.0F;
         float var14 = 1.0F - (float)Math.exp((double)(-var3 * var13));
         var12.т诶 = var12.т诶 + ((var12.лЙ ? 0.0F : 1.0F) - var12.т诶) * var14;
      }

      this.ЕА.removeIf(var0 -> var0.лЙ && var0.т诶 <= 0.02F);
   }

   private static String method_42e__String_10kvj7p(AccountListConfigFile.ServerEntry var0) {
      String var1 = var0.address().toLowerCase(Locale.ROOT);
      return var1.isBlank() ? var0.title().toLowerCase(Locale.ROOT) : var1;
   }

   private void ГЕ() {
      SdfFont var1 = SdfFonts.mainMenuInter();
      GuiRenderContext.drawRoundedRect(840.0F, 88.0F, 240.0F, 32.0F, 10.0F, 604770328);

      for (int var2 = 0; var2 < 2; var2++) {
         float var3 = 840.0F + (float)var2 * 120.0F;
         boolean var4 = this.accountListConfigFile.isClassicLayout() == (var2 == 0);
         if (var4) {
            GuiRenderContext.drawRoundedRect(var3 + 3.0F, 91.0F, 114.0F, 26.0F, 8.0F, 687865855);
         }

         this.l(var1, var2 == 0 ? Localization.translate(Збк) : Localization.translate(Зб3), var3 + 60.0F, 104.0F, 13.0F, var4 ? -251658241 : -2046820353);
      }
   }

   private void ф(float var1, float var2, float var3, float var4, float var5) {
      GuiRenderContext.drawBlur(var1, var2, var3, var4, 18.0F, var5, -1);
      GuiRenderContext.drawRoundedRect(var1, var2, var3, var4, var5, ColorUtils.withOpacity(-15592681, 0.4F));
      GuiRenderContext.drawOutline(var1, var2, var3, var4, 1.0F, var5, 687865855);
   }

   private String яю() {
      String var1 = MC.getUser().getName();
      return var1 != null && !var1.isBlank() ? var1 : ЗХТ;
   }

   private float method_42e__float(AccountManagerPanel.Layout var1, List<AccountManagerPanel.AccountCard> var2) {
      return Math.max(0.0F, this.method_37(var2) - var1.listH);
   }

   private void Ю(float var1, float var2, float var3, Identifier var4) {
      GuiRenderContext.drawTexture(var1, var2, var3, var3, 10.0F, Ю(8, 8, 8, 8), -1, var4, FilterMode.NEAREST);
      GuiRenderContext.drawTexture(var1, var2, var3, var3, 10.0F, Ю(40, 8, 8, 8), -1, var4, FilterMode.NEAREST);
   }

   private void method_37(SdfFont var1, String var2, float var3, float var4, float var5, int var6) {
      GuiRenderContext.drawStyledText(var1, var2, var3, GuiRenderContext.getCenteredY(var1, var4, var5), var5, var6, 0.0F, 0.5F, 1.0F);
   }

   private static ServerData Ю(ServerList var0, AccountListConfigFile.ServerEntry var1) {
      if (!var1.address().isBlank()) {
         ServerData var2 = var0.get(var1.address());
         if (var2 != null) {
            return var2;
         }
      }

      String var6 = var1.address();
      String var3 = var1.title();

      for (int var4 = 0; var4 < var0.size(); var4++) {
         ServerData var5 = var0.get(var4);
         if (var5 != null) {
            if (var5.ip != null && (var5.ip.equalsIgnoreCase(var6) || var5.ip.equalsIgnoreCase(var3))) {
               return var5;
            }

            if (var5.name != null && var5.name.equalsIgnoreCase(var3)) {
               return var5;
            }
         }
      }

      return null;
   }

   public boolean Ю(KeyEvent var1) {
      if (this.хщ < 0.45F && this.хр < 0.5F) {
         return false;
      } else if (var1.key() == 256 && this.field_417__yjpfNyQDBPP1BUZF_1t8wy2x.кO()) {
         this.field_417__yjpfNyQDBPP1BUZF_1t8wy2x.иЬ();
         return true;
      } else if (this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd != AccountManagerPanel.FocusTarget.NONE) {
         if (var1.key() != 256) {
            if (var1.key() != 257 && var1.key() != 335) {
               if (var1.key() == 65 && (var1.modifiers() & 2) != 0) {
                  this.ЬГ(!this.method_42e__StringBuilder_mzd42e().isEmpty());
                  return true;
               } else if (var1.key() == 259 || var1.key() == 261) {
                  StringBuilder var3 = this.method_42e__StringBuilder_mzd42e();
                  if (this.method_37_43d()) {
                     var3.setLength(0);
                  } else if (!var3.isEmpty()) {
                     var3.deleteCharAt(var3.length() - 1);
                  }

                  this.ЬГ(false);
                  if (this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd == AccountManagerPanel.FocusTarget.SEARCH) {
                     this.ГЩ();
                     this.хO = 1.0F;
                  } else {
                     this.хТ = 1.0F;
                  }

                  return true;
               } else if (var1.key() == 86 && (var1.modifiers() & 2) != 0) {
                  String var2 = MC.keyboardHandler.getClipboard();
                  if (this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd == AccountManagerPanel.FocusTarget.SEARCH) {
                     if (this.Щв) {
                        this.field_430__StringBuilder_mzd42e.setLength(0);
                     }

                     this.Щв = false;
                     this.Ь弟(var2);
                     this.ГЩ();
                     this.хO = 1.0F;
                  } else {
                     this.с.setLength(0);
                     this.Щж = false;
                     this.с.append(method_44d__String_10kvj7p(var2));
                     this.хТ = 1.0F;
                  }

                  return true;
               } else {
                  return true;
               }
            } else {
               if (this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd == AccountManagerPanel.FocusTarget.NICK) {
                  this.ГЪ();
                  if (this.с.isEmpty() && this.method_42e__C_3h64rY90X9HTaSD7_irbrERWIUkUYzKht_dcscre() != null) {
                     this.Щщ = false;
                     this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd = AccountManagerPanel.FocusTarget.NONE;
                  }
               } else {
                  this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd = AccountManagerPanel.FocusTarget.NONE;
               }

               return true;
            }
         } else {
            if (this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd == AccountManagerPanel.FocusTarget.SEARCH
               && !this.field_430__StringBuilder_mzd42e.isEmpty()) {
               this.field_430__StringBuilder_mzd42e.setLength(0);
               this.Щв = false;
               this.ГЩ();
            } else {
               this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd = AccountManagerPanel.FocusTarget.NONE;
               this.Щщ = false;
            }

            return true;
         }
      } else if ((var1.modifiers() & 2) != 0 && var1.key() == 70) {
         this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd = AccountManagerPanel.FocusTarget.SEARCH;
         return true;
      } else if (this.accountListConfigFile.isClassicLayout() || var1.key() != 263 && var1.key() != 262) {
         if (var1.key() != 257 && var1.key() != 335) {
            if (var1.key() == 256 && this.хр > 0.5F) {
               if (!this.Щщ && !this.Щ7) {
                  this.хр = 0.0F;
               } else {
                  this.Щщ = this.Щ7 = false;
               }

               return true;
            } else {
               return this.method_37_412();
            }
         } else {
            if (this.accountListConfigFile.isClassicLayout()) {
               this.ГЪ();
            } else {
               this.Г8();
            }

            return true;
         }
      } else {
         this.ы(this.l(this.method_425__List_1wvunsu()) + (var1.key() == 263 ? -1 : 1));
         return true;
      }
   }

   private void Д(float var1, float var2, float var3) {
      GuiRenderContext.drawRoundedRect(var1, var2 + var3 * 0.5F - 9.0F, 1.2F, 18.0F, 0.0F, -1);
   }

   private void Г8() {
      AccountManagerPanel.AccountCard var1 = this.method_42e__C_3h64rY90X9HTaSD7_irbrERWIUkUYzKht_dcscre();
      if (var1 == null) {
         this.Щщ = true;
         this.field_430__StringBuilder_mzd42e.setLength(0);
         this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd = AccountManagerPanel.FocusTarget.NICK;
      } else {
         this.method_44f__void(var1);
         this.хр = 0.0F;
         this.field_417__C_3h64rY90X9HTaSD7_O86r81Voxnbb8Chn_y3mufd = AccountManagerPanel.FocusTarget.NONE;
      }
   }

   private void Ъ(float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      float var8 = Math.max(var5, var6 * 0.65F);
      if (!(var8 <= 0.02F)) {
         float var9 = Math.max(8.0F, (var3 - 24.0F) * var8);
         GuiRenderContext.drawRoundedRect(var1 + 12.0F, var2 + var4 - 3.0F, var9, 2.0F, 1.0F, ColorUtils.withOpacity(var7, 0.45F + 0.55F * var8));
      }
   }

   private AccountManagerPanel.Layout я(float var1) {
      if (this.accountListConfigFile.isClassicLayout()) {
         return this.Ю(var1);
      } else {
         float var2 = 640.0F;
         float var3 = 808.0F + var1;
         float var4 = 608.0F;
         float var5 = var3 + 48.0F;
         float var6 = 145.0F;
         float var7 = var4 - var6 - 36.0F - 16.0F;
         return new AccountManagerPanel.Layout(
            var2,
            var3,
            986.0F,
            710.0F,
            365.0F + var1,
            500.0F,
            var2 + 16.0F,
            var3,
            var4,
            90.0F,
            var2 + 16.0F,
            var5 + 46.0F,
            var4,
            var2 + 16.0F + var7 + 8.0F,
            var5,
            36.0F,
            var2 + 16.0F,
            var5,
            var7,
            var2 + 16.0F + var7 + 36.0F + 16.0F,
            var5,
            var6
         );
      }
   }

   private float method_42e__float(AccountManagerPanel.Layout var1) {
      return var1.listX + var1.listW - 40.0F;
   }

   private static final class AccountCard {
      private final String ъМ;
      private final String ъч;
      private boolean лЖ;
      private boolean лЭ;
      private final List<AccountListConfigFile.ServerEntry> НТ;
      private boolean лЙ;
      private boolean лФ;
      private boolean лЮ;
      private float тп;
      private float тЫ;
      private float т诶 = 1.0F;
      private float тБ;
      private float т西;
      private float тК;

      private AccountCard(String var1, String var2, boolean var3, boolean var4, List<AccountListConfigFile.ServerEntry> var5, long var6) {
         this.ъМ = var1;
         this.ъч = var2;
         this.лЖ = var3;
         this.лЭ = var4;
         this.НТ = var5;
      }
   }

   private static record Bounds(float x, float y, float w, float h) {
   }

   private static enum FocusTarget {
      NONE,
      SEARCH,
      NICK;
   }

   private static record Layout(
      float x,
      float y,
      float feedbackY,
      float searchX,
      float searchY,
      float searchW,
      float listX,
      float listY,
      float listW,
      float listH,
      float buttonX,
      float buttonY,
      float buttonW,
      float msX,
      float msY,
      float msW,
      float fieldX,
      float fieldY,
      float fieldW,
      float genX,
      float genY,
      float genW
   ) {
   }
}
