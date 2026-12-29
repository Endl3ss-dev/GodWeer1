package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.Window;
import sg.ec.compat.CursorType;
import sg.ec.compat.CursorTypes;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import sg.ec.compat.CharacterEvent;
import sg.ec.compat.KeyEvent;
import sg.ec.compat.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.Level;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector4f;

public class ModuleBrowserScreen extends Screen implements ModuleLayoutContext, MinecraftAccess {
   public static final float field_32 = 848.0F;
   public static final float field_36 = 0.0F;
   private static final float field_38 = 0.0F;
   private static final float ю = 0.0F;
   private static final float м = 0.0F;
   private static final float ь = 0.0F;
   private static final float и = 0.0F;
   private static final float е = 0.0F;
   private static final float М = 0.0F;
   private static final int field_44a__int = 0;
   private static final float ч = 0.0F;
   private static final float п = 0.0F;
   private final CopyOnWriteArrayList<ModuleBindingPopup> field_417__CopyOnWriteArrayList_giui9w = new CopyOnWriteArrayList<>();
   private final ArrayList<ModuleCard> field_417__ArrayList_3992yf = new ArrayList<>();
   private final ArrayList<ModuleCard> field_41d__ArrayList_3992yf = new ArrayList<>();
   private ClickGuiProfilePanel previewProfilePanel;
   private boolean field_424__boolean;
   private final AuctionCatalogPanel field_417__rwythvCZ5QWeZTuL_1e63swm = new AuctionCatalogPanel(this);
   private final CosmeticsPanel cosmeticsPanel = new CosmeticsPanel(this);
   private final ThemeEditor themeEditor = new ThemeEditor(this);
   private final ScriptBrowserPanel field_417__EQgzB6CLiyd1tEIV_rzlgjx = new ScriptBrowserPanel(this);
   private final ClickGuiProfilePanel profilePanel = new ClickGuiProfilePanel(this);
   private final GuiLayoutAnimation layoutAnimation = new GuiLayoutAnimation();
   private final Matrix4f field_41d__Matrix4f_1s5ad83 = new Matrix4f();
   private float Ы;
   private float 诶;
   private float Б;
   private final EntityEspEditorPanel entityEspEditor = new EntityEspEditorPanel(this);
   private final EntityEspEditorPanel entityEspPreview = new EntityEspEditorPanel(this);
   private Level field_417__Level_1p8rweg;
   private int field_41b__int;
   private final TimedAnimation field_430__TimedAnimation_1vb7k8n = new TimedAnimation(0.0F, 9.0F, DoubleEasings.CUBIC_OUT);
   private final ClickGuiBackgroundShader clickGuiBackgroundShader = new ClickGuiBackgroundShader();
   private final GuiWindowShadowRenderer windowShadowRenderer = new GuiWindowShadowRenderer();
   private final SmoothAnimation smoothAnimation = new SmoothAnimation();
   private final TimedAnimation field_441__TimedAnimation_1vb7k8n = new TimedAnimation(0.0F, 8.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation х = new TimedAnimation(0.0F, 7.5F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation 必 = new TimedAnimation(0.0F, 9.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation П = new TimedAnimation(1.0F, 10.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation ф = new TimedAnimation(1.0F, 9.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation л = new TimedAnimation(0.0F, 9.0F, DoubleEasings.CUBIC_OUT);
   private final ArrayList<ModuleBrowserScreen.SearchMatch> field_429__ArrayList_3992yf = new ArrayList<>();
   private final ArrayList<ModuleBrowserScreen.SearchSelection> field_430__ArrayList_3992yf = new ArrayList<>();
   private final HashSet<ModuleBrowserScreen.SettingTarget> field_417__HashSet_rsqvo = new HashSet<>();
   private final HashMap<ModuleBrowserScreen.SettingTarget, Integer> field_417__HashMap_rsmby = new HashMap<>();
   private final EnumMap<ModuleCategory, Float> field_41d__EnumMap_xyhovv = new EnumMap<>(ModuleCategory.class);
   private boolean field_42e__boolean = true;
   private Screen field_417__Screen_1tyywuw;
   private boolean field_44a__boolean;
   private float 西;
   private float К;
   private float 弟;
   private float О;
   private float В;
   private float Ь;
   private float У;
   private float б;
   private float С;
   private float д;
   private boolean field_41b__boolean;
   private final TimedAnimation Д = new TimedAnimation(0.0F, 7.0F, DoubleEasings.CUBIC_OUT);
   private long Э;
   private float И = Float.NaN;
   private float field_39 = Float.NaN;
   private int field_4f__int;
   private float к;
   private float field_33;
   private float 衣;
   private float Х;
   private float field_31;
   private float н;
   private float field_5f;
   private float field_30;
   private long Й;
   private long field_424__long;
   private long field_42e__long = System.nanoTime();
   private GuiGraphics field_417__GuiGraphicsExtractor_1o51b5u;
   private String т = "";
   private String А;
   private String г = "";
   private long field_44a__long;
   private boolean field_4f__boolean;
   private int field_422__int;
   private boolean field_422__boolean;
   private boolean field_427__boolean;
   private float у;
   private float I;
   private float ы;
   private float ш = Float.NaN;
   private String Ж = "";
   private int field_427__int;
   private float ц;
   private float ЕЕ;
   private float ЕЗ = 1.0F;
   private float ЕН = 1.0F;
   private boolean в;
   private boolean ж;
   private Boolean field_417__Boolean_to8alw;
   private final TimedAnimation Ш = new TimedAnimation(0.0F, 10.0F, DoubleEasings.CUBIC_OUT);
   private ModuleCard field_417__C_5Yi4lGrqLYRfPMu8_15x26ao;
   private long field_41b__long;
   private ModuleCard field_41d__C_5Yi4lGrqLYRfPMu8_15x26ao;
   private ModuleCard field_429__C_5Yi4lGrqLYRfPMu8_15x26ao;
   private ModuleCategory moduleCategory;
   private boolean щ;
   private final Map<String, TimedAnimation> field_441__Map_i9eozg;
   private final TimedAnimation Р;
   private final TimedAnimation з;
   private final EventListener<HudRenderEvent.AfterGui> afterGuiListener;
   private static final float Щ衣衣 = 16.0F;
   private static final float Щ衣Х = 12.0F;
   private static final float Щ衣1 = 176.0F;
   private static final float Щ衣н = 0.65F;
   private static final float Щ衣_ = 0.5F;
   private static final float Щ衣0 = 28.0F;
   private static final float Щ衣у = 0.5F;
   private static final float Щ衣I = 42.0F;
   private static final float Щ衣ы = 90.0F;
   private static final float Щ衣ш = 4.0F;
   private static final float Щ衣ц = 1.7F;
   private static final float ЩХЕ = 0.62F;
   private static final float ЩХЗ = 0.38F;
   private static final float ЩХН = 0.5F;
   private static final float ЩХЩ = 0.64F;
   private static final float ЩХа = 0.5F;
   private static final float ЩХс = 0.5F;
   private static final float ЩХх = 0.23F;
   private static final float ЩХ必 = 0.77F;
   private static final float ЩХП = 4.0F;
   private static final float ЩХф = 28.0F;
   private static final float ЩХл = 6.0F;
   private static final float ЩХД = 0.5F;
   private static final float ЩХШ = 11.0F;
   private static final String ЩХР = new String("‹");
   private static final float ЩХз = 8.0F;
   private static final float ЩХр = 6.0F;
   private static final String ЩХГ = new String("›");
   private static final float ЩХт = 18.0F;
   private static final float ЩХА = 6.0F;
   private static final float ЩХг = 36.0F;
   private static final float ЩХЖ = 28.0F;
   private static final float ЩХЭ = 6.0F;
   private static final String ЩХЙ = new String("Сбросить EntityESP");
   private static final float ЩХФ = 0.5F;
   private static final float ЩХЮ = 7.0F;
   private static final String ЩХъ = new String("selfcode");
   private static final float ЩХЛ = 9.0F;
   private static final float ЩХO = 8.0F;
   private static final float ЩХТ = 7.5F;
   private static final float ЩХЧ = 9.0F;
   private static final float ЩХв = 10.0F;
   private static final float ЩХж = 9.0F;
   private static final float ЩХщ = 9.0F;
   private static final float ЩХ7 = 7.0F;
   private static final float ЩХl = 10.0F;
   private static final float ЩХо = 12.0F;
   private static final float ЩХЪ = 8.0F;
   private static final float ЩХй = 0.001F;
   private static final float ЩХЯ = 255.0F;
   private static final float ЩХЦ = 30.0F;
   private static final float ЩХ4 = 18.0F;
   private static final float ЩХя = 40.0F;
   private static final double ЩХ5 = 255.0;
   private static final float ЩХэ = 40.0F;
   private static final float ЩХ2 = 0.016666668F;
   private static final float ЩХ6 = 1.0E9F;
   private static final float ЩХ8 = 0.05F;
   private static final float ЩХю = 10.0F;
   private static final float ЩХм = 18.0F;
   private static final float ЩХь = 44.0F;
   private static final float ЩХи = 36.0F;
   private static final float ЩХе = 0.016666668F;
   private static final float ЩХМ = 1.0E9F;
   private static final float ЩХч = 0.05F;
   private static final float ЩХп = 10.0F;
   private static final float ЩХЫ = 0.05F;
   private static final float ЩХ诶 = 0.25F;
   private static final float ЩХБ = 54.0F;
   private static final String ЩХ西 = new String("Нет избранных. Нажми на звезду на карточке модуля.");
   private static final String ЩХК = new String("No favorites. Tap the star on a module card.");
   private static final float ЩХ弟 = 26.0F;
   private static final float ЩХО = 54.0F;
   private static final float ЩХВ = 18.0F;
   private static final float ЩХЬ = 54.0F;
   private static final float ЩХУ = 12.0F;
   private static final float ЩХб = 6.0F;
   private static final float ЩХС = 54.0F;
   private static final float ЩХд = 3.0F;
   private static final float ЩХИ = 1.5F;
   private static final float ЩХ9 = 54.0F;
   private static final float ЩХк = 0.001F;
   private static final float ЩХ3 = 54.0F;
   private static final float ЩХ衣 = 40.0F;
   private static final float ЩХХ = 28.0F;
   private static final float ЩХ1 = 0.5F;
   private static final float ЩХн = 54.0F;
   private static final float ЩХ_ = 54.0F;
   private static final float ЩХ0 = 54.0F;
   private static final float ЩХу = 9.0F;
   private static final float ЩХI = 10.0F;
   private static final float ЩХы = 5.0F;
   private static final float ЩХш = 0.001F;
   private static final float ЩХц = -Float.MAX_VALUE;
   private static final float Щ1Е = -Float.MAX_VALUE;
   private static final float Щ1З = 10.0F;
   private static final float Щ1Н = 10.0F;
   private static final float Щ1Щ = 34.0F;
   private static final float Щ1а = 0.5F;
   private static final float Щ1с = 9.0F;
   private static final float Щ1х = 16.0F;
   private static final float Щ1必 = 54.0F;
   private static final float Щ1П = 22.0F;
   private static final float Щ1ф = 54.0F;
   private static final float Щ1л = 54.0F;
   private static final float Щ1Д = 5.0F;
   private static final float Щ1Ш = 4.0F;
   private static final float Щ1Р = 0.75F;
   private static final float Щ1з = 40.0F;
   private static final float Щ1р = 40.0F;
   private static final float Щ1Г = 0.001F;
   private static final float Щ1т = -Float.MAX_VALUE;
   private static final float Щ1А = -Float.MAX_VALUE;
   private static final float Щ1г = 16.0F;
   private static final float Щ1Ж = 0.5F;
   private static final float Щ1Э = 32.0F;
   private static final float Щ1Й = 0.5F;
   private static final float Щ1Ф = 22.0F;
   private static final float Щ1Ю = 24.0F;
   private static final float Щ1ъ = 24.0F;
   private static final float Щ1Л = 0.12F;
   private static final float Щ1O = 0.2F;
   private static final float Щ1Т = 0.5F;
   private static final float Щ1Ч = 0.5F;
   private static final float Щ1в = 0.28F;
   private static final double Щ1ж = Math.PI;
   private static final float Щ1щ = 18.0F;
   private static final double Щ17 = Math.PI;
   private static final long Щ1l = 900000000L;
   private static final float Щ1о = 26.0F;
   private static final float Щ1Ъ = 46.0F;
   private static final float Щ1й = 0.09F;
   private static final float Щ1Я = 22.0F;
   private static final float Щ1Ц = -2.0F;
   private static final float Щ14 = 0.001F;
   private static final float Щ1я = 0.98F;
   private static final float Щ15 = 255.0F;
   private static final float Щ1э = 14.0F;
   private static final float Щ12 = 40.0F;
   private static final float Щ16 = 220.0F;
   private static final float Щ18 = 0.001F;
   private static final float Щ1ю = 0.98F;
   private static final float Щ1м = 54.0F;
   private static final float Щ1ь = 42.0F;
   private static final float Щ1и = 40.0F;
   private static final float Щ1е = 8.0F;
   private static final double Щ1М = 28.0;
   private static final double Щ1ч = 28.0;
   private static final float Щ1п = 0.5F;
   private static final float Щ1Ы = 14.0F;
   private static final double Щ1诶 = 28.0;
   private static final double Щ1Б = 28.0;
   private static final float Щ1西 = 0.5F;
   private static final float Щ1К = 42.0F;
   private static final double Щ1弟 = 28.0;
   private static final double Щ1О = 28.0;
   private static final float Щ1В = 40.0F;
   private static final float Щ1Ь = 8.0F;
   private static final double Щ1У = 28.0;
   private static final double Щ1б = 28.0;
   private static final float Щ1С = 0.1F;
   private static final float Щ1д = 186.0F;
   private static final float Щ1И = 8.0F;
   private static final double Щ19 = 106.0;
   private static final double Щ1к = 28.0;
   private static final float Щ13 = 8.0F;
   private static final double Щ1衣 = 28.0;
   private static final float Щ1Х = 4.0F;
   private static final double Щ11 = 28.0;
   private static final float Щ1н = 0.5F;
   private static final float Щ1_ = 36.0F;
   private static final double Щ10 = 28.0;
   private static final float Щ1у = 0.22F;
   private static final float Щ1I = 0.78F;
   private static final float Щ1ы = 13.0F;
   private static final float Щ1ш = 28.0F;
   private static final float Щ1ц = 8.0F;
   private static final double ЩнЕ = 28.0;
   private static final float ЩнЗ = 4.0F;
   private static final float ЩнН = 4.0F;
   private static final float ЩнЩ = 8.0F;
   private static final float Щна = 8.0F;
   private static final float Щнс = 270.0F;
   private static final float Щнх = 23.0F;
   private static final float Щн必 = 36.0F;
   private static final float ЩнП = 26.0F;
   private static final float Щнф = 13.0F;
   private static final float Щнл = 28.0F;
   private static final float ЩнД = 42.0F;
   private static final float ЩнШ = 32.0F;
   private static final float ЩнР = 54.0F;
   private static final float Щнз = 42.0F;
   private static final float Щнр = 54.0F;
   private static final float ЩнГ = 0.001F;
   private static final float Щнт = 255.0F;
   private static final float ЩнА = 0.5F;
   private static final float Щнг = 0.5F;
   private static final float ЩнЖ = 0.5F;
   private static final float ЩнЭ = 0.5F;
   private static final float ЩнЙ = 0.5F;
   private static final float ЩнФ = 0.5F;
   private static final float ЩнЮ = -Float.MAX_VALUE;
   private static final float Щнъ = 0.45F;
   private static final float ЩнЛ = 0.5F;
   private static final String ЩнO = new String("Настройки");
   private static final String ЩнТ = new String("Settings");
   private static final String ЩнЧ = new String("Избранное");
   private static final String Щнв = new String("Favorites");
   private static final float Щнж = 0.5F;
   private static final float Щнщ = 16.0F;
   private static final float Щн7 = 44.0F;
   private static final float Щнl = 88.0F;
   private static final float Щно = 32.0F;
   private static final float ЩнЪ = 12.0F;
   private static final float Щнй = 44.0F;
   private static final float ЩнЯ = 88.0F;
   private static final float ЩнЦ = 32.0F;
   private static final float Щн4 = 30.0F;
   private static final float Щня = 16.0F;
   private static final float Щн5 = 44.0F;
   private static final float Щнэ = 88.0F;
   private static final float Щн2 = 32.0F;
   private static final float Щн6 = 16.0F;
   private static final float Щн8 = 0.5F;
   private static final float Щню = 44.0F;
   private static final float Щнм = 88.0F;
   private static final float Щнь = 32.0F;
   private static final float Щни = 16.0F;
   private static final float Щне = 41.0F;
   private static final float ЩнМ = 56.0F;
   private static final float Щнч = 3.0F;
   private static final float Щнп = 26.0F;
   private static final float ЩнЫ = 26.0F;
   private static final float Щн诶 = 13.0F;
   private static final float ЩнБ = 42.0F;
   private static final double Щн西 = 28.0;
   private static final double ЩнК = 28.0;
   private static final float Щн弟 = 3.0F;
   private static final float ЩнО = 26.0F;
   private static final float ЩнВ = 26.0F;
   private static final float ЩнЬ = 13.0F;
   private static final float ЩнУ = 0.07F;
   private static final String Щнб = new String("\ue136");
   private static final float ЩнС = 37.5F;
   private static final float Щнд = 9.0F;
   private static final String ЩнИ = new String("\ue133");
   private static final float Щн9 = 20.5F;
   private static final float Щнк = 10.0F;
   private static final float Щн3 = 0.1F;
   private static final float Щн衣 = 186.0F;
   private static final float ЩнХ = 8.0F;
   private static final float Щн1 = 106.0F;
   private static final float Щнн = 28.0F;
   private static final float Щн_ = 8.0F;
   private static final String Щн0 = new String("\ue130");
   private static final float Щну = 9.0F;
   private static final String ЩнI = new String("\ue130");
   private static final float Щны = 22.0F;
   private static final float Щнш = 15.0F;
   private static final String Щнц = new String("English");
   private static final String Щ_Е = new String("Русский");
   private static final float Щ_З = 34.0F;
   private static final float Щ_Н = 15.0F;
   private static final float Щ_Щ = 40.0F;
   private static final float Щ_а = 8.0F;
   private static final float Щ_с = 28.0F;
   private static final float Щ_х = 28.0F;
   private static final float Щ_必 = 8.0F;
   private static final float Щ_П = 14.0F;
   private static final float Щ_ф = 26.0F;
   private static final float Щ_л = 0.5F;
   private static final float Щ_Д = 22.0F;
   private static final float Щ_Ш = 14.0F;
   private static final String Щ_Р = new String("Combat");
   private static final String Щ_з = new String("Movement");
   private static final String Щ_р = new String("Visuals");
   private static final String Щ_Г = new String("Miscellaneous");
   private static final String Щ_т = new String("AutoBuy");
   private static final String Щ_А = new String("Cosmetics");
   private static final String Щ_г = new String("Themes");
   private static final String Щ_Ж = new String("Scripts");
   private static final float Щ_Э = 40.0F;
   private static final long Щ_Й = 2000000000L;
   private static final float Щ_Ф = 2.0E9F;
   private static final float Щ_Ю = 0.5F;
   private static final float Щ_ъ = 0.5F;
   private static final double Щ_Л = Math.PI;
   private static final float Щ_O = 0.35F;
   private static final String Щ_Т = new String("Dimasik");
   private static final float Щ_Ч = 23.5F;
   private static final float Щ_в = 15.0F;
   private static final String Щ_ж = new String("26.2");
   private static final float Щ_щ = 24.5F;
   private static final float Щ_7 = 10.0F;
   private static final float Щ_l = 63.0F;
   private static final String Щ_о = new String("26.2");
   private static final String Щ_Ъ = new String("Dimasik");
   private static final float Щ_й = 15.0F;
   private static final float Щ_Я = 15.0F;
   private static final float Щ_Ц = 15.0F;
   private static final float Щ_4 = 15.0F;
   private static final String Щ_я = new String("26.2");
   private static final float Щ_5 = 76.0F;
   private static final float Щ_э = 10.0F;
   private static final float Щ_2 = 0.35F;
   private static final float Щ_6 = 15.0F;
   private static final float Щ_8 = 15.0F;
   private static final float Щ_ю = 16.0F;
   private static final float Щ_м = 99.0F;
   private static final float Щ_ь = 32.0F;
   private static final float Щ_и = 13.0F;
   private static final float Щ_е = 108.0F;
   private static final float Щ_М = 26.0F;
   private static final float Щ_ч = 24.0F;
   private static final String Щ_п = new String("Косметика");
   private static final String Щ_Ы = new String("Cosmetics");
   private static final float Щ_诶 = 13.0F;
   private static final float Щ_Б = 112.0F;
   private static final String Щ_西 = new String("\ue160");
   private static final float Щ_К = 13.0F;
   private static final float Щ_弟 = 26.0F;
   private static final float Щ_О = 28.0F;
   private static final float Щ_В = 10.0F;
   private static final float Щ_Ь = 22.0F;
   private static final float Щ_У = 7.0F;
   private static final float Щ_б = 44.0F;
   private static final float Щ_С = 54.0F;
   private static final float Щ_д = 28.0F;
   private static final float Щ_И = 44.0F;
   private static final float Щ_9 = 7.0F;
   private static final String Щ_к = new String("Main");
   private static final float Щ_3 = 13.0F;
   private static final float Щ_衣 = 112.0F;
   private static final String Щ_Х = new String("Player");
   private static final float Щ_1 = 13.0F;
   private static final float Щ_н = 214.0F;
   private static final String Щ__ = new String("Client");
   private static final float Щ_0 = 13.0F;
   private static final float Щ_у = 318.0F;
   private static final float Щ_I = 16.0F;
   private static final float Щ_ы = 99.0F;
   private static final float Щ_ш = 32.0F;
   private static final float Щ_ц = 13.0F;
   private static final float Щ0Е = 26.0F;
   private static final float Щ0З = 28.0F;
   private static final float Щ0Н = 13.0F;
   private static final float Щ0Щ = 26.0F;
   private static final float Щ0а = 28.0F;
   private static final float Щ0с = 10.0F;
   private static final float Щ0х = 0.08F;
   private static final float Щ0必 = 22.0F;
   private static final float Щ0П = 7.0F;
   private static final float Щ0ф = 44.0F;
   private static final float Щ0л = 54.0F;
   private static final float Щ0Д = 28.0F;
   private static final float Щ0Ш = 44.0F;
   private static final float Щ0Р = 7.0F;
   private static final float Щ0з = 0.01F;
   private static final float Щ0р = 13.0F;
   private static final float Щ0Г = 270.0F;
   private static final float Щ0т = 26.0F;
   private static final String Щ0А = new String("\ue180");
   private static final String Щ0г = new String("\ue181");
   private static final float Щ0Ж = 25.0F;
   private static final float Щ0Э = 6.0F;
   private static final String Щ0Й = new String("Player");
   private static final String Щ0Ф = new String("World");
   private static final float Щ0Ю = 45.0F;
   private static final float Щ0ъ = 6.0F;
   private static final float Щ0Л = 0.999F;
   private static final float Щ0O = 0.016666668F;
   private static final float Щ0Т = 1.0E9F;
   private static final float Щ0Ч = 0.05F;
   private static final float Щ0в = 14.0F;
   private static final float Щ0ж = 0.05F;
   private static final float Щ0щ = 8.0F;
   private static final float Щ07 = 0.001F;
   private static final float Щ0l = 28.0F;
   private static final float Щ0о = 8.0F;
   private static final float Щ0Ъ = 0.001F;
   private static final float Щ0й = 28.0F;
   private static final float Щ0Я = 14.0F;
   private static final float Щ0Ц = 0.1F;
   private static final float Щ04 = 28.0F;
   private static final float Щ0я = 6.0F;
   private static final float Щ05 = 255.0F;
   private static final float Щ0э = 0.6F;
   private static final float Щ02 = 14.0F;
   private static final String Щ06 = new String("t");
   private static final float Щ08 = 14.0F;
   private static final float Щ0ю = 0.5F;
   private static final String Щ0м = new String("t");
   private static final float Щ0ь = 14.0F;
   private static final float Щ0и = 0.5F;
   private static final float Щ0е = 0.001F;
   private static final float Щ0М = 30.0F;
   private static final float Щ0ч = 35.0F;
   private static final float Щ0п = 28.0F;
   private static final String Щ0Ы = new String("CTRL + F");
   private static final float Щ0诶 = 22.0F;
   private static final float Щ0Б = 7.0F;
   private static final float Щ0西 = 5.0F;
   private static final float Щ0К = 10.0F;
   private static final String Щ0弟 = new String("@");
   private static final float Щ0О = 8.0F;
   private static final float Щ0В = 46.0F;
   private static final float Щ0Ь = 14.0F;
   private static final float Щ0У = 0.05F;
   private static final float Щ0б = 29.0F;
   private static final float Щ0С = 37.0F;
   private static final float Щ0д = 28.0F;
   private static final float Щ0И = 32.0F;
   private static final float Щ09 = 7.0F;
   private static final float Щ0к = 4.0F;
   private static final float Щ03 = 16.0F;
   private static final float Щ0衣 = 0.55F;
   private static final float Щ0Х = 34.0F;
   private static final String Щ01 = new String("Поиск...");
   private static final float Щ0н = 8.0F;
   private static final float Щ0_ = 8.0F;
   private static final float Щ00 = 22.0F;
   private static final float Щ0у = 0.38F;
   private static final float Щ0I = 0.62F;
   private static final float Щ0ы = 0.5F;
   private static final float Щ0ш = 0.5F;
   private static final double Щ0ц = 1.0E9;
   private static final double ЩуЕ = 5.4;
   private static final float ЩуЗ = 7.5F;
   private static final float ЩуН = 1.1F;
   private static final float ЩуЩ = 15.0F;
   private static final float Щуа = 0.55F;
   private static final float Щус = 0.999F;
   private static final float Щух = 0.18F;
   private static final float Щу必 = 0.045F;
   private static final float ЩуП = 0.01F;
   private static final float Щуф = 11.15F;
   private static final float Щул = 0.85F;
   private static final float ЩуД = 0.5F;
   private static final float ЩуШ = 2.2F;
   private static final float ЩуР = 255.0F;
   private static final float Щуз = 0.5F;
   private static final float Щур = 0.001F;
   private static final float ЩуГ = 255.0F;
   private static final float Щут = 0.9F;
   private static final float ЩуА = 0.1F;
   private static final float Щуг = 255.0F;
   private static final float ЩуЖ = 24.0F;
   private static final float ЩуЭ = 255.0F;
   private static final float ЩуЙ = 255.0F;
   private static final float ЩуФ = 255.0F;
   private static final float ЩуЮ = 22.0F;
   private static final float Щуъ = 20.0F;
   private static final float ЩуЛ = 20.0F;
   private static final float ЩуO = 255.0F;
   private static final float ЩуТ = 0.2F;
   private static final float ЩуЧ = 20.0F;
   private static final float Щув = 255.0F;
   private static final String Щуж = new String("t");
   private static final float Щущ = 15.0F;
   private static final float Щу7 = 13.0F;
   private static final float Щуl = 255.0F;
   private static final float Щуо = 0.999F;
   private static final String ЩуЪ = new String("Открыть");
   private static final float Щуй = 15.0F;
   private static final float ЩуЯ = 13.0F;
   private static final float ЩуЦ = 255.0F;
   private static final float Щу4 = 12.0F;
   private static final float Щуя = 38.0F;
   private static final float Щу5 = 5.0F;
   private static final float Щуэ = 24.0F;
   private static final float Щу2 = 0.5F;
   private static final float Щу6 = 255.0F;
   private static final float Щу8 = 38.0F;
   private static final float Щую = 38.0F;
   private static final float Щум = 7.0F;
   private static final float Щуь = 6.0F;
   private static final float Щуи = 12.0F;
   private static final float Щуе = 0.999F;
   private static final float ЩуМ = 224.0F;
   private static final float Щуч = 32.0F;
   private static final float Щуп = 24.0F;
   private static final float ЩуЫ = 5.0F;
   private static final float Щу诶 = 255.0F;
   private static final float ЩуБ = 0.001F;
   private static final String Щу西 = new String("Результаты поиска");
   private static final float ЩуК = 35.0F;
   private static final float Щу弟 = 12.0F;
   private static final float ЩуО = 255.0F;
   private static final float ЩуВ = 0.001F;
   private static final String ЩуЬ = new String("Ничего не найдено");
   private static final float ЩуУ = 14.0F;
   private static final float Щуб = 8.0F;
   private static final float ЩуС = 13.0F;
   private static final float Щуд = 4.0F;
   private static final float ЩуИ = 255.0F;
   private static final float Щу9 = 32.0F;
   private static final float Щук = 32.0F;
   private static final float Щу3 = 224.0F;
   private static final float Щу衣 = 10.0F;
   private static final float ЩуХ = 8.0F;
   private static final float Щу1 = 3.0F;
   private static final float Щун = 0.001F;
   private static final String Щу_ = new String("Ничего не найдено");
   private static final float Щу0 = 14.0F;
   private static final float Щуу = 5.0F;
   private static final float ЩуI = 13.0F;
   private static final float Щуы = 4.0F;
   private static final float Щуш = 255.0F;
   private static final float Щуц = 0.55F;
   private static final float ЩIЕ = 0.45F;
   private static final float ЩIЗ = 3.0F;
   private static final float ЩIН = 32.0F;
   private static final float ЩIЩ = 0.16F;
   private static final float ЩIа = 0.025F;
   private static final float ЩIс = 0.01F;
   private static final float ЩIх = 3.0F;
   private static final float ЩI必 = 5.0F;
   private static final float ЩIП = 32.0F;
   private static final float ЩIф = 32.0F;
   private static final float ЩIл = 224.0F;
   private static final float ЩIД = 0.24F;
   private static final float ЩIШ = 0.035F;
   private static final float ЩIР = 0.01F;
   private static final float ЩIз = 10.0F;
   private static final float ЩIр = 8.0F;
   private static final float ЩIГ = 0.9F;
   private static final float ЩIт = 20.0F;
   private static final double ЩIА = 27.0;
   private static final float ЩIг = 0.001F;
   private static final float ЩIЖ = 20.0F;
   private static final float ЩIЭ = 27.0F;
   private static final float ЩIЙ = 6.0F;
   private static final float ЩIФ = 255.0F;
   private static final String ЩIЮ = new String("Module");
   private static final float ЩIъ = 24.0F;
   private static final float ЩIЛ = 0.52F;
   private static final float ЩIO = 18.0F;
   private static final float ЩIТ = 18.0F;
   private static final float ЩIЧ = 78.0F;
   private static final float ЩIв = 12.0F;
   private static final float ЩIж = 8.0F;
   private static final float ЩIщ = 255.0F;
   private static final float ЩI7 = 36.0F;
   private static final float ЩIl = 7.0F;
   private static final float ЩIо = 255.0F;
   private static final float ЩIЪ = 8.0F;
   private static final float ЩIй = 9.0F;
   private static final float ЩIЯ = 8.0F;
   private static final float ЩIЦ = 255.0F;
   private static final float ЩI4 = 0.001F;
   private static final long ЩIя = 110000000L;
   private static final float ЩI5 = 0.98F;
   private static final long ЩIэ = 1000000000L;
   private static final float ЩI2 = 38.0F;
   private static final float ЩI6 = 32.0F;
   private static final float ЩI8 = 28.0F;
   private static final float ЩIю = 218.0F;
   private static final float ЩIм = 380.0F;
   private static final float ЩIь = 48.0F;
   private static final float ЩIи = 0.5F;
   private static final float ЩIе = 0.5F;
   private static final float ЩIМ = 269.0F;
   private static final float ЩIч = 32.0F;
   private static final float ЩIп = 0.001F;
   private static final float ЩIЫ = 40.0F;
   private static final float ЩI诶 = 128.0F;
   private static final float ЩIБ = 0.001F;
   private static final float ЩI西 = 54.0F;
   private static final float ЩIК = 8.0F;
   private static final float ЩI弟 = 76.0F;
   private static final float ЩIО = 62.0F;
   private static final float ЩIВ = 204.0F;
   private static final float ЩIЬ = 194.0F;
   private static final float ЩIУ = 848.0F;
   private static final float ЩIб = 542.0F;
   private static final float ЩIС = 720.0F;
   private static final float ЩIд = 32.0F;
   private static final float ЩIИ = 504.0F;
   private static final float ЩI9 = 32.0F;
   private static final float ЩIк = 32.0F;
   private static final float ЩI3 = 32.0F;
   private static final float ЩI衣 = 84.0F;
   private static final float ЩIХ = 0.1F;
   private static final float ЩI1 = 0.5F;
   private static final float ЩIн = 0.5F;
   private static final float ЩI_ = 0.98F;
   private static final float ЩI0 = 6.0F;
   private static final float ЩIу = 6.0F;
   private static final float ЩII = 6.0F;
   private static final float ЩIы = 6.0F;
   private static final float ЩIш = 24.0F;
   private static final float ЩIц = 24.0F;
   private static final float ЩыЕ = 6.0F;
   private static final float ЩыЗ = 6.0F;
   private static final float ЩыН = 6.0F;
   private static final float ЩыЩ = 6.0F;
   private static final float Щыа = 720.0F;
   private static final float Щыс = 1910.0F;
   private static final float Щых = 32.0F;
   private static final float Щы必 = 504.0F;
   private static final float ЩыП = 1200.0F;
   private static final float Щыф = 32.0F;
   private static final float Щыл = 720.0F;
   private static final float ЩыД = 504.0F;
   private static final float ЩыШ = 0.5F;
   private static final float ЩыР = 0.5F;
   private static final float Щыз = 9.0F;
   private static final float Щыр = 9.0F;
   private static final float ЩыГ = 22.0F;
   private static final float Щыт = 7.0F;
   private static final float ЩыА = 255.0F;
   private static final float Щыг = 255.0F;
   private static final float ЩыЖ = 28.0F;
   private static final float ЩыЭ = 10.0F;
   private static final float ЩыЙ = 54.0F;
   private static final double ЩыФ = 12.0;
   private static final float ЩыЮ = 54.0F;
   private static final float Щыъ = 54.0F;
   private static final float ЩыЛ = 56.0F;
   private static final float ЩыO = 128.0F;
   private static final float ЩыТ = 360.0F;
   private static final float ЩыЧ = 112.0F;
   private static final float Щыв = 112.0F;
   private static final float Щыж = 136.0F;
   private static final float Щыщ = 170.0F;
   private static final float Щы7 = 240.0F;
   private static final float Щыl = 274.0F;
   private static final float Щыо = 342.0F;
   private static final float ЩыЪ = 376.0F;
   private static final float Щый = 410.0F;
   private static final double ЩыЯ = 1.0E9;
   private static final double ЩыЦ = 0.045;
   private static final double Щы4 = 0.32;
   private static final float Щыя = 0.5F;
   private static final float Щы5 = 15.0F;
   private static final float Щыэ = 10.0F;
   private static final double Щы2 = 30.0;
   private static final double Щы6 = 28.0;
   private static final double Щы8 = 255.0;
   private static final double Щыю = 255.0;
   private static final float Щым = 15.0F;
   private static final float Щыь = 14.0F;
   private static final float Щыи = 5.0F;
   private static final float Щые = 14.0F;
   private static final float ЩыМ = -Float.MAX_VALUE;
   private static final float Щыч = -Float.MAX_VALUE;
   private static final float Щып = 18.0F;
   private static final float ЩыЫ = 44.0F;
   private static final float Щы诶 = 36.0F;
   private static final float ЩыБ = 18.0F;
   private static final String Щы西 = new String("t");
   private static final float ЩыК = 28.0F;
   private static final float Щы弟 = 0.5F;
   private static final String ЩыО = new String("t");
   private static final float ЩыВ = 22.0F;
   private static final float ЩыЬ = 18.0F;
   private static final String ЩыУ = new String("Игроки");
   private static final String Щыб = new String("Себя");
   private static final String ЩыС = new String("Друзья");
   private static final String Щыд = new String("Мобы");
   private static final String ЩыИ = new String("Жители");
   private static final String Щы9 = new String("Предметы");
   private static final String Щык = new String("EntityEsp1");
   private static final String Щы3 = new String("Hands");
   private static final String Щы衣 = new String("AntiAim");
   private static final String ЩыХ = new String("Trails");
   private static final String Щы1 = new String("SkeletonEsp");
   private static final String Щын = new String("SeeInvisible");
   private static final String Щы_ = new String("GhostHit");
   private static final String Щы0 = new String("HitEffect");
   private static ModuleCategory field_417__ModuleCategory_1uuh5ws = ModuleCategory.COMBAT;
   private static final EnumMap<ModuleCategory, Float> field_417__EnumMap_xyhovv = new EnumMap<>(ModuleCategory.class);
   private static final String[] field_429__String_10kvj7pArray1 = new String[]{ЩыУ, Щыб, ЩыС, Щыд, ЩыИ, Щы9};
   private static final Set<String> field_417__Set_i9etj6 = Set.of(Щык, Щы3, Щы衣, ЩыХ, Щы1, Щын, Щы_, Щы0);

   private boolean isScrollbarHovered(float var1, float var2) {
      return ScreenProjection.containsPoint(
         (double)var1,
         (double)var2,
         (double)(this.getModuleViewportX() + this.getModuleViewportWidth() - 10.0F),
         (double)(this.К + 54.0F),
         12.0,
         (double)this.getModuleViewportHeight()
      );
   }

   private void renderModuleFocus() {
      float var1 = Math.clamp(this.л.getValue(), 0.0F, 1.0F);
      if (!(var1 < 0.001F) && this.field_429__C_5Yi4lGrqLYRfPMu8_15x26ao != null) {
         GuiRenderContext.drawRoundedRect(
            this.西, this.К, this.弟, this.О, WindowThemePalette.negativeRadius(40.0F), ColorUtils.packArgb(3, 5, 10, (double)(128.0F * var1))
         );
      }
   }

   private void renderCurrentSearchResults(float var1, float var2, float var3, float var4, float var5, boolean var6) {
      float var7 = Math.clamp(this.必.getValue(), 0.0F, 1.0F);
      float var8 = var5 * var5 * (3.0F - 2.0F * var5);
      if (this.field_429__ArrayList_3992yf.isEmpty()) {
         float var28 = var4 * var7 * (var6 ? var8 : 1.0F);
         if (!(var28 <= 0.001F)) {
            GuiRenderContext.drawText(
               SdfFonts.medium(),
               Localization.translate(Щу_),
               var1 + 14.0F + (var6 ? 5.0F * (1.0F - var8) : 0.0F),
               var3 + 13.0F + (1.0F - var7) * 4.0F,
               12,
               ColorUtils.withOpacity(
                  WindowThemePalette.getColor(ThemeColorRole.DEACTIVE_TEXT), WindowThemePalette.getAlpha(ThemeColorRole.DEACTIVE_TEXT) / 255.0F * var28
               )
            );
         }
      } else {
         float var9 = Math.clamp((var5 - 0.55F) / 0.45F, 0.0F, 1.0F);
         var9 = var9 * var9 * (3.0F - 2.0F * var9);
         int var10 = Math.max(0, (int)(this.у / 32.0F));
         int var11 = Math.min(this.field_429__ArrayList_3992yf.size(), var10 + 7 + 2);
         int var12 = 0;

         for (int var13 = var10; var13 < var11; var13++) {
            ModuleBrowserScreen.SearchMatch var14 = this.field_429__ArrayList_3992yf.get(var13);
            ModuleBrowserScreen.SettingTarget var15 = this.searchKey(var14);
            boolean var16 = this.field_417__HashSet_rsqvo.contains(var15);
            float var17 = 1.0F;
            float var18 = 0.0F;
            if (var16 && var6) {
               float var19 = Math.min(0.16F, (float)(var12++) * 0.025F);
               float var20 = Math.clamp((var5 - var19) / Math.max(0.01F, 1.0F - var19), 0.0F, 1.0F);
               float var21 = var20 * var20 * (3.0F - 2.0F * var20);
               var17 = var21;
               var18 = 5.0F * (1.0F - var21);
            }

            Integer var29 = this.field_417__HashMap_rsmby.get(var15);
            float var30 = var29 == null ? (float)var13 : (float)var29.intValue() + (float)(var13 - var29) * var9;
            float var31 = var3 + var30 * 32.0F - this.у;
            if (!(var31 + 32.0F < var3) && !(var31 > var3 + 224.0F)) {
               float var22 = Math.min(0.24F, (float)(var13 - var10) * 0.035F);
               float var23 = Math.clamp((var7 - var22) / Math.max(0.01F, 1.0F - var22), 0.0F, 1.0F);
               float var24 = var4 * var17 * (float)DoubleEasings.CUBIC_OUT.к((double)var23);
               float var25 = var1 + 10.0F + var18 + (1.0F - var7) * 8.0F;
               boolean var26 = (!var6 || var5 > 0.9F)
                  && ScreenProjection.containsPoint((double)this.В, (double)this.Ь, (double)var25, (double)(var31 + 2.0F), (double)(var2 - 20.0F), 27.0);
               this.drawSearchResultRow(var14, var25, var31, var2, var24, var26);
            }
         }
      }
   }

   public boolean intersectsModuleViewport(float var1, float var2, float var3, float var4) {
      float var5 = this.getModuleViewportX();
      float var6 = this.getModuleViewportY();
      float var7 = var5 + this.getModuleViewportWidth();
      float var8 = var6 + this.getModuleViewportHeight();
      return var1 + var3 > var5 && var1 < var7 && var2 + var4 > var6 && var2 < var8;
   }

   private boolean isFavoritesButtonHovered(float var1, float var2) {
      return this.moduleCategory != ModuleCategory.COSMETICS
         && ScreenProjection.containsPoint((double)var1, (double)var2, (double)this.favoritesButtonX(), (double)(this.navigationY() + 2.0F), 30.0, 28.0);
   }

   public boolean isPlayerVisualsView() {
      return !this.щ && !this.profilePanel.isVisible() && this.moduleCategory == ModuleCategory.RENDER && Boolean.FALSE.equals(this.field_417__Boolean_to8alw);
   }

   private void renderCosmeticSidebar() {
      this.renderShinyBrand();
      this.renderProfileBlock();
      GuiRenderContext.drawRoundedRect(this.西 + 16.0F, this.К + 99.0F, this.getSidebarWidth() - 32.0F, 1.0F, 0.0F, WindowThemePalette.getDividerColor());
      float var1 = GuiRenderContext.getOpacity();
      GuiRenderContext.pushScissor(this.西 + 13.0F, this.К + 108.0F, Math.max(0.0F, this.getSidebarWidth() - 26.0F), 24.0F);
      GuiRenderContext.setOpacity(var1 * this.getSidebarLabelAlpha());
      GuiRenderContext.drawText(
         SdfFonts.medium(), Localization.choose(Щ_п, Щ_Ы), this.西 + 13.0F, this.К + 112.0F, 13, WindowThemePalette.getColor(ThemeColorRole.SUR_TEXT)
      );
      GuiRenderContext.setOpacity(var1);
      GuiRenderContext.popScissor();
   }

   private float searchX() {
      return this.西 + this.弟 - 46.0F - this.getSearchWidth();
   }

   private void renderPlayerVisualPreview() {
      if (this.isPlayerVisualsView() && MC.player != null && MC.level != null) {
         if (!this.entityEspPreview.isOpen() || this.field_417__Level_1p8rweg != MC.level) {
            this.entityEspPreview.close();
            this.entityEspPreview.open(DimasikClient.getInstance().getManagers().getModules().getEntityESP());
            this.field_417__Level_1p8rweg = MC.level;
         }

         float var1 = this.visualPreviewLeft();
         float var2 = this.getModuleViewportY();
         float var3 = this.visualPreviewWidth();
         this.field_430__TimedAnimation_1vb7k8n.update(0.0F);
         float var4 = this.field_430__TimedAnimation_1vb7k8n.getValue();
         float var5 = var2 + 42.0F;
         float var6 = this.getModuleViewportHeight() - 90.0F;
         Vector2f var7 = ScreenProjection.transformPixelPosition(var1 + 2.0F, var5);
         Vector2f var8 = ScreenProjection.transformPixelPosition(var1 + var3 - 2.0F, var5 + var6);
         float var9 = (float)MC.getWindow().getGuiScale();
         GuiRenderContext.pushScissor(var1 + 2.0F, var5, var3 - 4.0F, var6);
         this.field_417__GuiGraphicsExtractor_1o51b5u
            .enableScissor(Math.round(var7.x / var9), Math.round(var7.y / var9), Math.round(var8.x / var9), Math.round(var8.y / var9));

         try {
            for (int var10 = 0; var10 < 2; var10++) {
               for (int var11 = -2; var11 <= 2; var11++) {
                  if (var11 == 0 == (var10 == 1)) {
                     float var12 = (float)var11 + var4;
                     if (!(Math.abs(var12) > 1.7F)) {
                        float var13 = Math.max(0.0F, 1.0F - Math.abs(var12));
                        float var14 = 0.62F + 0.38F * var13;
                        float var15 = var3 * var14;
                        float var16 = var6 * var14;
                        float var17 = var1 + var3 * 0.5F + var12 * var3 * 0.64F;
                        this.entityEspPreview.selectSettings(this.visualSettingsFor(this.field_41b__int + var11));
                        this.entityEspPreview
                           .renderEmbeddedPreview(
                              this.field_417__GuiGraphicsExtractor_1o51b5u,
                              var17 - var15 * 0.5F,
                              var5 + (var6 - var16) * 0.5F,
                              var15,
                              var16,
                              this.В,
                              (0.23F + 0.77F * var13) * this.getGuiAlpha(),
                              var11 == 0
                           );
                     }
                  }
               }
            }
         } finally {
            this.field_417__GuiGraphicsExtractor_1o51b5u.disableScissor();
            GuiRenderContext.popScissor();
            this.entityEspPreview.selectSettings(this.selectedVisualSettings());
         }

         float var211 = this.visualButtonX();
         float var221 = this.visualButtonWidth();
         String var231 = field_429__String_10kvj7pArray1[this.field_41b__int];
         GuiRenderContext.drawRoundedRect(var211, var2 + 4.0F, var221, 28.0F, 6.0F, WindowThemePalette.getTranslucentBackground());
         GuiRenderContext.drawText(
            SdfFonts.medium(),
            var231,
            var211 + (var221 - GuiRenderContext.getTextWidth(SdfFonts.medium(), var231, 13)) * 0.5F,
            var2 + 11.0F,
            13,
            WindowThemePalette.getColor(ThemeColorRole.TEXT)
         );
         GuiRenderContext.drawText(SdfFonts.medium(), ЩХР, var211 + 8.0F, var2 + 6.0F, 18, WindowThemePalette.getColor(ThemeColorRole.TEXT));
         GuiRenderContext.drawText(SdfFonts.medium(), ЩХГ, var211 + var221 - 18.0F, var2 + 6.0F, 18, WindowThemePalette.getColor(ThemeColorRole.TEXT));
         float var241 = var2 + this.getModuleViewportHeight() - 36.0F;
         GuiRenderContext.drawRoundedRect(var211, var241, var221, 28.0F, 6.0F, WindowThemePalette.getTranslucentBackground());
         String var251 = ЩХЙ;
         GuiRenderContext.drawText(
            SdfFonts.medium(),
            var251,
            var211 + (var221 - GuiRenderContext.getTextWidth(SdfFonts.medium(), var251, 12)) * 0.5F,
            var241 + 7.0F,
            12,
            WindowThemePalette.getColor(ThemeColorRole.TEXT)
         );
      } else {
         if (this.entityEspPreview.isOpen()) {
            this.entityEspPreview.close();
         }

         this.field_417__Level_1p8rweg = null;
      }
   }

   public void onClose() {
      ColorSettingWidget.ДО();
      this.finishResize();
      if (this.field_44a__boolean) {
         ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.CLOSE);
      }

      this.field_44a__boolean = false;
      this.profilePanel.close();
      this.field_417__EQgzB6CLiyd1tEIV_rzlgjx.Фн();
      this.cosmeticsPanel.clearInputFocus();
      this.saveCategoryScroll();
      this.field_42e__boolean = false;
   }

   private float categoryButtonY(ModuleCategory var1) {
      return this.К + this.sidebarOffset((var1.ordinal() > ModuleCategory.RENDER.ordinal() ? this.visualSubmenuHeight() : 0.0F) + switch (var1) {
         case COMBAT -> 136.0F;
         case MOVEMENT -> 170.0F;
         case RENDER -> 240.0F;
         case MISC -> 274.0F;
         case AUTOBUY -> 342.0F;
         case COSMETICS -> Float.NaN;
         case THEMES -> 376.0F;
         case SCRIPTS -> 410.0F;
      });
   }

   public void renderBackdrop(int var1, int var2, float var3) {
      ClickGuiModule var4 = DimasikClient.getInstance().getManagers().getModules().getClickGui();
      if (var4.isBackgroundShaderEnabled() && ClickGuiConfig.getQuality() == 2) {
         float var5 = this.getAnimatedGuiScale();
         float var6 = (float)MC.getWindow().getScreenWidth() * 0.5F;
         float var7 = (float)MC.getWindow().getScreenHeight() * 0.5F;
         float var8 = this.getGuiLift();
         this.clickGuiBackgroundShader
            .draw(
               (float)(var1 * MC.getWindow().getGuiScale()),
               (float)(var2 * MC.getWindow().getGuiScale()),
               var3,
               WindowThemePalette.getColor(ThemeColorRole.MAIN),
               WindowThemePalette.getColor(ThemeColorRole.MAIN_TWO),
               var6 + (this.西 - var6) * var5,
               var7 + (this.К - var7) * var5 + var8,
               this.弟 * var5,
               this.О * var5,
               var5
            );
      }
   }

   @Override
   public boolean mouseReleased(double mouseX, double mouseY, int button) {
      return this.mouseReleasedOriginalCompat(new sg.ec.compat.MouseButtonEvent(mouseX, mouseY, new sg.ec.compat.MouseButtonInfo(button, 0), 0, 0));
   }

   public boolean mouseReleasedOriginalCompat(MouseButtonEvent var1) {
      if (this.field_4f__int != 0 && var1.button() == 0) {
         this.dragResize(var1.x(), var1.y());
         this.finishResize();
         return true;
      } else {
         Vector2f var2 = this.toGuiPosition(var1.x(), var1.y());
         if (this.moduleCategory == ModuleCategory.COSMETICS) {
            this.cosmeticsPanel.stopPreviewDrag();
         }

         if (!this.щ && this.moduleCategory == ModuleCategory.SCRIPTS) {
            this.field_417__EQgzB6CLiyd1tEIV_rzlgjx.е(var2.x, var2.y, var1.button());
         }

         if (var1.button() == 0) {
            HudLayout var3 = DimasikClient.getInstance().getManagers().getHudLayout();
            if (var3 != null) {
               var3.ЧЖ();
            }
         }

         if (this.profilePanel.isOpen()) {
            if (var1.button() == 0) {
               this.profilePanel.finishScaleDrag();
            }

            return true;
         } else if (this.entityEspEditor.isOpen()) {
            return this.entityEspEditor.mouseReleased((double)var2.x, (double)var2.y, var1.button());
         } else {
            if (var1.button() == 0) {
               this.field_41b__boolean = false;
            }

            if (this.moduleCategory == ModuleCategory.THEMES) {
               this.themeEditor.У(var2.x, var2.y, var1.button());
               return true;
            } else {
               for (ModuleCard var4 : this.field_417__ArrayList_3992yf) {
                  if (this.visibleInCurrentView(var4)) {
                     var4.mouseReleased(var2.x, var2.y, var1.button());
                  }
               }

               return true;
            }
         }
      }
   }

   @Override
   public float getGuiY() {
      return this.К;
   }

   private float getScrollbarOverflow() {
      return Math.max(0.0F, this.д - this.getModuleViewportHeight());
   }

   private void renderGlobalSearch(float var1, float var2) {
      this.ц = this.西;
      this.ЕЕ = this.К;
      this.ЕЗ = var1;
      this.ЕН = var2;
      this.в = true;
      this.renderSearch();
   }

   private float totalGuiWidth() {
      return this.弟 + this.guiLeftInset();
   }

   private float favoritesButtonX() {
      return this.西 + this.弟 * 0.5F - 15.0F;
   }

   private boolean isExpandedLayout() {
      return ClickGuiConfig.getLayout().showsSettings() && !this.entityEspEditor.isOpen();
   }

   private void renderBindOverlay() {
      if (!this.field_417__CopyOnWriteArrayList_giui9w.isEmpty() && this.moduleCategory != ModuleCategory.COSMETICS && !this.entityEspEditor.isOpen()) {
         GuiIntermediatePass.render();
         float var1 = this.西;
         float var2 = this.К;
         float var3 = GuiRenderContext.getOpacity();
         Matrix4f var4 = new Matrix4f(GuiRenderContext.getMatrix());
         this.西 = this.Ы;
         this.К = this.诶;
         GuiRenderContext.setMatrix(new Matrix4f(this.field_41d__Matrix4f_1s5ad83));
         GuiRenderContext.disableScissor();

         try {
            GuiRenderContext.setOpacity(255.0F * this.Б);

            for (ModuleBindingPopup var6 : this.field_417__CopyOnWriteArrayList_giui9w) {
               var6.render(this.В, this.Ь, MC.getDeltaTracker().getGameTimeDeltaPartialTick(true));
            }
         } finally {
            GuiRenderContext.setOpacity(var3);
            GuiRenderContext.setMatrix(var4);
            this.西 = var1;
            this.К = var2;
         }
      }
   }

   private EntityEspCategorySettings visualSettingsFor(int var1) {
      EntityESPModule var2 = DimasikClient.getInstance().getManagers().getModules().getEntityESP();

      return switch (Math.floorMod(var1, field_429__String_10kvj7pArray1.length)) {
         case 1 -> var2.getSelfSettings();
         case 2 -> var2.getFriendSettings();
         case 3 -> var2.getMobSettings();
         case 4 -> var2.getVillagerSettings();
         case 5 -> var2.getItemSettings();
         default -> var2.getPlayerSettings();
      };
   }

   public void openCosmetics(Screen var1) {
      if (var1 != this) {
         this.field_417__Screen_1tyywuw = var1;
         MC.setScreen(this);
         this.profilePanel.reset();
         this.entityEspEditor.close();
         this.closeSettingPopups();
         this.cosmeticsPanel.clearInputFocus();
         this.т = "";
         this.field_422__boolean = false;
         this.field_427__boolean = false;
         this.field_441__TimedAnimation_1vb7k8n.reset(0.0F);
         this.щ = false;
         this.selectCategory(ModuleCategory.COSMETICS);
         this.resetGuiScroll();
      }
   }

   private float sidebarOffset(float var1) {
      return 112.0F + (var1 - 112.0F) * this.sidebarScale();
   }

   public void adjustAutoBuyScroll(float var1) {
      this.б = Math.clamp(this.б + var1 * 42.0F, this.getMinScroll(), 0.0F);
   }

   @Override
   public boolean keyPressed(int keyCode, int scancode, int modifiers) {
      return this.keyPressedOriginalCompat(new sg.ec.compat.KeyEvent(keyCode, scancode, 1, modifiers));
   }

   public boolean keyPressedOriginalCompat(KeyEvent var1) {
      if (this.field_4f__int != 0) {
         if (var1.key() == 256) {
            this.finishResize();
         }

         return true;
      } else if (this.profilePanel.keyPressed(var1.key())) {
         return true;
      } else if (ColorSettingWidget.Й(var1.key())) {
         if (this.moduleCategory == ModuleCategory.THEMES) {
            this.themeEditor.method_425__ThemeRegistry_n6eyj0().commitEdits();
         }

         return true;
      } else if (this.entityEspEditor.isOpen()) {
         return this.entityEspEditor.keyPressed(var1.key());
      } else if (this.isCosmeticsView()) {
         return this.cosmeticsPanel.keyPressed(var1.key(), var1.modifiers()) ? true : super.keyPressed(var1.key(), var1.scancode(), var1.modifiers());
      } else if (!this.щ && this.moduleCategory == ModuleCategory.SCRIPTS && this.field_417__EQgzB6CLiyd1tEIV_rzlgjx.ш(var1.key(), var1.modifiers())) {
         return true;
      } else if (this.moduleCategory == ModuleCategory.AUTOBUY && this.field_417__rwythvCZ5QWeZTuL_1e63swm.з(var1.key(), var1.modifiers())) {
         this.field_422__boolean = false;
         return true;
      } else if (this.moduleCategory == ModuleCategory.THEMES && this.themeEditor.УХ()) {
         if (var1.key() == 256) {
            this.themeEditor.к5(false);
            return true;
         } else {
            return true;
         }
      } else if (this.moduleCategory == ModuleCategory.THEMES && this.themeEditor.У7()) {
         return this.themeEditor.method_43c__C_6WVxGzMk1YfyQXIe_m0svvs().Э(var1);
      } else if (this.moduleCategory != ModuleCategory.COSMETICS && var1.key() == 70 && (var1.modifiers() & 2) != 0) {
         this.field_422__boolean = true;
         this.field_427__boolean = !this.т.isEmpty();
         return true;
      } else if (this.field_422__boolean) {
         if (var1.key() == 65 && (var1.modifiers() & 2) != 0) {
            this.field_427__boolean = !this.т.isEmpty();
            return true;
         } else if (var1.key() == 259) {
            if (this.field_427__boolean) {
               this.т = "";
            } else if (!this.т.isEmpty()) {
               int var5 = this.т.offsetByCodePoints(this.т.length(), -1);
               this.т = this.т.substring(0, var5);
            }

            this.field_427__boolean = false;
            this.I = 0.0F;
            return true;
         } else if (var1.key() == 261) {
            this.т = "";
            this.field_427__boolean = false;
            this.I = 0.0F;
            return true;
         } else if (var1.key() != 257 && var1.key() != 335 && var1.key() != 258) {
            if (var1.key() == 256) {
               this.field_422__boolean = false;
               this.field_427__boolean = false;
               return true;
            } else {
               return true;
            }
         } else {
            if (this.moduleCategory != ModuleCategory.SCRIPTS && !this.field_429__ArrayList_3992yf.isEmpty()) {
               this.activateSearchResult(this.field_429__ArrayList_3992yf.getFirst());
            }

            return true;
         }
      } else {
         for (ModuleCard var3 : this.field_417__ArrayList_3992yf) {
            if (this.visibleInCurrentView(var3)) {
               var3.keyPressed(var1.key());
            }
         }

         for (ModuleBindingPopup var6 : this.field_417__CopyOnWriteArrayList_giui9w) {
            var6.keyPressed(var1.key());
         }

         return super.keyPressed(this.field_417__EQgzB6CLiyd1tEIV_rzlgjx.ш(var1.key(.key(), this.field_417__EQgzB6CLiyd1tEIV_rzlgjx.ш(var1.key(.scancode(), this.field_417__EQgzB6CLiyd1tEIV_rzlgjx.ш(var1.key(.modifiers());
      }
   }

   public void renders(HudRenderEvent.AfterGui var1) {
   }

   public boolean isSidebarCompact() {
      return ClickGuiConfig.getLayout().isCompact() && !this.entityEspEditor.isOpen();
   }

   public float getSearchOverlayAlpha() {
      float var1 = Math.clamp(this.х.getValue(), 0.0F, 1.0F);
      return var1 > 0.98F ? 1.0F : var1;
   }

   private float controlHover(String var1, boolean var2) {
      TimedAnimation var3 = this.field_441__Map_i9eozg.computeIfAbsent(var1, var0 -> new TimedAnimation(0.0F, 14.0F, DoubleEasings.CUBIC_OUT));
      var3.update(var2 ? 1.0F : 0.0F);
      return Math.clamp(var3.getValue(), 0.0F, 1.0F);
   }

   public float cosmeticSidebarWidth() {
      return this.getSidebarWidth();
   }

   private void stepVisualTarget(int var1) {
      this.field_41b__int = Math.floorMod(this.field_41b__int + var1, field_429__String_10kvj7pArray1.length);
      this.field_430__TimedAnimation_1vb7k8n.reset(this.field_430__TimedAnimation_1vb7k8n.getValue() + (float)var1);
      this.closeSettingPopups();

      for (ModuleCard var3 : this.field_417__ArrayList_3992yf) {
         var3.Чй();
      }

      this.resetGuiScroll();
   }

   @Override
   public boolean keyReleased(int keyCode, int scancode, int modifiers) {
      return this.keyReleasedOriginalCompat(new sg.ec.compat.KeyEvent(keyCode, scancode, 0, modifiers));
   }

   public boolean keyReleasedOriginalCompat(KeyEvent var1) {
      if (!this.щ && this.moduleCategory == ModuleCategory.SCRIPTS) {
         this.field_417__EQgzB6CLiyd1tEIV_rzlgjx.ЦЮ(var1.key());
      }

      if (this.profilePanel.isOpen()) {
         return true;
      } else if (this.entityEspEditor.isOpen()) {
         return this.entityEspEditor.keyReleased(var1.key());
      } else {
         for (ModuleCard var3 : this.field_417__ArrayList_3992yf) {
            var3.keyReleased(var1.key());
         }

         return true;
      }
   }

   private int renderModuleGroups() {
      List<ModuleCard> var1 = this.field_417__ArrayList_3992yf.stream().filter(this::visibleInCurrentView).toList();
      this.д = this.renderModuleView(var1, false, this.У);
      return var1.size();
   }

   private void renderGui() {
      this.в = false;
      Window var1 = MC.getWindow();
      if (!var1.isIconified() && var1.getScreenWidth() > 0 && var1.getScreenHeight() > 0) {
         DimasikClient.getInstance().getManagers().getModules().getClickGui().applyLanguage();
         GuiRenderContext.setMatrix(new Matrix4f());
         GuiRenderContext.disableScissor();
         this.л.update(this.field_41d__C_5Yi4lGrqLYRfPMu8_15x26ao != null ? 1.0F : 0.0F);
         if (this.field_41d__C_5Yi4lGrqLYRfPMu8_15x26ao == null && this.л.getValue() < 0.001F) {
            this.field_429__C_5Yi4lGrqLYRfPMu8_15x26ao = null;
         }

         for (ModuleCategory var5 : ModuleCategory.values()) {
            var5.getSelectionAnimation().update(var5 == this.moduleCategory ? 1.0F : 0.0F);
         }

         float var20 = Math.clamp(this.smoothAnimation.getEasedValue(), 0.0F, 1.0F);
         float var21 = this.西;
         float var22 = this.К;
         boolean var23 = false;
         float var6 = this.getAnimatedGuiScale();
         this.applyGuiTransform(var6);
         this.field_41d__Matrix4f_1s5ad83.set(GuiRenderContext.getMatrix());
         this.Ы = this.西;
         this.诶 = this.К;
         this.Б = var20;
         GuiRenderContext.setOpacity(255.0F * var20);
         float var7 = this.弟;
         if (!var23) {
            this.windowShadowRenderer.draw(this.西, this.К, var7, this.О, var20);
            if (ClickGuiConfig.getQuality() > 0) {
               GuiRenderContext.drawBlur(
                  this.西,
                  this.К,
                  var7,
                  this.О,
                  30.0F + 18.0F * (1.0F - var20),
                  WindowThemePalette.negativeRadius(40.0F),
                  ColorUtils.packArgb(255, 255, 255, 255.0)
               );
            }

            this.renderWindowSurfaces();
         }

         if (this.entityEspEditor.isOpen()) {
            this.renderCategorySidebar();
            this.renderHeaderControls();
            this.renderProfileBlock();
            this.entityEspEditor.render(this.field_417__GuiGraphicsExtractor_1o51b5u, this.В, this.Ь, MC.getDeltaTracker().getGameTimeDeltaPartialTick(true));
            DimasikClient.getInstance()
               .getManagers()
               .getModules()
               .getClickGui()
               .drawHighlight(this.西, this.К, this.弟, this.О, WindowThemePalette.negativeRadius(40.0F));
            GuiRenderContext.resetOpacity();
            this.undoGuiTransform(var6);
            this.西 = var21;
            this.К = var22;
         } else if (this.isCosmeticsView()) {
            long var24 = System.nanoTime();
            float var10 = this.Й == 0L ? 0.016666668F : Math.clamp((float)(var24 - this.Й) / 1.0E9F, 0.0F, 0.05F);
            this.Й = var24;
            float var25 = 1.0F - (float)Math.exp((double)(-var10 * 10.0F));
            this.У = this.У + (this.б - this.У) * var25;
            this.renderCosmeticSidebar();
            this.renderHeaderControls();
            this.cosmeticsPanel.render(this.field_417__GuiGraphicsExtractor_1o51b5u, this.В, this.Ь, this.У);
            this.renderGlobalSearch(var6, var20);
            this.renderResizeHandle();
            this.д = this.cosmeticsPanel.getContentHeight();
            float var26 = this.getMinScroll();
            this.б = Math.clamp(this.б, var26, 0.0F);
            this.У = Math.clamp(this.У, var26, 0.0F);
            GuiRenderContext.resetOpacity();
            this.undoGuiTransform(var6);
            this.西 = var21;
            this.К = var22;
         } else {
            this.renderCategorySidebar();
            GuiRenderContext.drawRoundedRect(this.西 + 18.0F, this.К + 44.0F, this.弟 - 36.0F, 1.0F, 0.0F, WindowThemePalette.getDividerColor());
            this.renderHeaderControls();
            this.renderProfileBlock();
            if (this.profilePanel.isVisible()) {
               this.renderGlobalSearch(var6, var20);
               GuiRenderContext.resetOpacity();
               this.undoGuiTransform(var6);
               this.西 = var21;
               this.К = var22;
            } else {
               float var8 = this.getMinScroll();
               this.б = Math.clamp(this.б, var8, 0.0F);
               long var9 = System.nanoTime();
               float var11 = this.Й == 0L ? 0.016666668F : Math.clamp((float)(var9 - this.Й) / 1.0E9F, 0.0F, 0.05F);
               this.Й = var9;
               float var12 = 1.0F - (float)Math.exp((double)(-var11 * 10.0F));
               this.У = this.У + (this.б - this.У) * var12;
               if (Math.abs(this.б - this.У) < 0.05F) {
                  this.У = this.б;
               }

               if (Math.abs(this.У - this.С) > 0.25F) {
                  this.closeSettingPopups();
               }

               this.С = this.У;
               boolean var13 = !this.щ
                  && (
                     this.moduleCategory == ModuleCategory.AUTOBUY
                        || this.moduleCategory == ModuleCategory.COSMETICS
                        || this.moduleCategory == ModuleCategory.THEMES
                        || this.moduleCategory == ModuleCategory.SCRIPTS
                  );
               if (!var13) {
                  GuiRenderContext.setScissor(this.getModuleViewportX(), this.К + 54.0F, this.getModuleViewportWidth(), this.getModuleViewportHeight());
               }

               int var14 = 0;
               if (!this.щ && this.moduleCategory == ModuleCategory.SCRIPTS) {
                  this.field_417__EQgzB6CLiyd1tEIV_rzlgjx.О4(this.т);
                  this.field_417__EQgzB6CLiyd1tEIV_rzlgjx.ь(this.В, this.Ь);
                  this.д = 0.0F;
               } else if (!this.щ && this.moduleCategory == ModuleCategory.AUTOBUY) {
                  this.field_417__rwythvCZ5QWeZTuL_1e63swm.р(this.field_417__GuiGraphicsExtractor_1o51b5u, this.В, this.Ь, this.У);
                  this.д = this.field_417__rwythvCZ5QWeZTuL_1e63swm.Oт();
               } else if (!this.щ && this.moduleCategory == ModuleCategory.COSMETICS) {
                  this.cosmeticsPanel.render(this.field_417__GuiGraphicsExtractor_1o51b5u, this.В, this.Ь, this.У);
                  this.д = this.cosmeticsPanel.getContentHeight();
               } else if (!this.щ && this.moduleCategory == ModuleCategory.THEMES) {
                  this.themeEditor.method_30(this.field_417__GuiGraphicsExtractor_1o51b5u, this.В, this.Ь, this.У);
                  this.д = this.themeEditor.method_37_443();
               } else {
                  var14 = this.renderModuleGroups();
               }

               if (this.щ && var14 == 0) {
                  GuiRenderContext.drawText(
                     SdfFonts.medium(),
                     Localization.choose(ЩХ西, ЩХК),
                     this.西 + this.getSidebarWidth() + 26.0F,
                     this.К + 54.0F + 18.0F,
                     13,
                     WindowThemePalette.getColor(ThemeColorRole.SUR_TEXT)
                  );
               }

               float var15 = this.getMinScroll();
               if (this.field_417__C_5Yi4lGrqLYRfPMu8_15x26ao != null && this.visibleInCurrentView(this.field_417__C_5Yi4lGrqLYRfPMu8_15x26ao)) {
                  float var16 = this.field_417__C_5Yi4lGrqLYRfPMu8_15x26ao.getY() - this.У;
                  float var17 = this.К + 54.0F + 12.0F - var16;
                  this.б = Math.clamp(var17, var15, 0.0F);
                  this.У = this.б;
                  if (System.nanoTime() >= this.field_41b__long) {
                     this.field_417__C_5Yi4lGrqLYRfPMu8_15x26ao = null;
                  }
               }

               this.б = Math.clamp(this.б, var15, 0.0F);
               this.У = Math.clamp(this.У, var15, 0.0F);
               if (this.field_41b__boolean) {
                  this.updateScrollbar(this.Ь);
               }

               if (!var13) {
                  GuiRenderContext.disableScissor();
               }

               if (!this.isPlayerVisualsView() && this.moduleCategory != ModuleCategory.COSMETICS && this.д > this.getModuleViewportHeight()) {
                  float var27 = this.getScrollbarThumbHeight();
                  float var29 = this.getModuleViewportHeight() - var27;
                  float var18 = -this.У / Math.max(1.0F, this.д - this.getModuleViewportHeight());
                  float var19 = this.updateScrollbarVisibility();
                  GuiRenderContext.drawRoundedRect(
                     this.getModuleViewportX() + this.getModuleViewportWidth() - 6.0F,
                     this.К + 54.0F + var29 * var18,
                     3.0F,
                     var27,
                     1.5F,
                     ColorUtils.withOpacity(WindowThemePalette.getColor(ThemeColorRole.SCROLL), var19)
                  );
               }

               if (!var13) {
                  GuiRenderContext.setScissor(this.getModuleViewportX(), this.К + 54.0F, this.getModuleViewportWidth(), this.getModuleViewportHeight());
               }

               for (ModuleCard var30 : this.field_417__ArrayList_3992yf) {
                  if (var13) {
                     break;
                  }

                  if (this.visibleInCurrentView(var30)
                     && var30 != this.field_41d__C_5Yi4lGrqLYRfPMu8_15x26ao
                     && (this.field_42e__boolean || this.field_429__C_5Yi4lGrqLYRfPMu8_15x26ao == null)) {
                     var30.renderOverlay(this.В, this.Ь, MC.getDeltaTracker().getGameTimeDeltaPartialTick(true));
                  }
               }

               if (!var13) {
                  GuiRenderContext.disableScissor();
               }

               this.renderPlayerVisualPreview();
               this.renderModuleFocus();
               this.renderResizeHandle();
               if (this.field_429__C_5Yi4lGrqLYRfPMu8_15x26ao != null && this.л.getValue() > 0.001F) {
                  GuiRenderContext.setScissor(this.getModuleViewportX(), this.К + 54.0F, this.getModuleViewportWidth(), this.getModuleViewportHeight());
                  this.field_429__C_5Yi4lGrqLYRfPMu8_15x26ao.render(this.В, this.Ь, MC.getDeltaTracker().getGameTimeDeltaPartialTick(true));
                  GuiRenderContext.disableScissor();
                  this.field_429__C_5Yi4lGrqLYRfPMu8_15x26ao.renderOverlay(this.В, this.Ь, MC.getDeltaTracker().getGameTimeDeltaPartialTick(true));
               }

               DimasikClient.getInstance()
                  .getManagers()
                  .getModules()
                  .getClickGui()
                  .drawHighlight(this.西, this.К, this.弟, this.О, WindowThemePalette.negativeRadius(40.0F));
               if (this.moduleCategory == ModuleCategory.THEMES) {
                  this.themeEditor.method_34(this.field_417__GuiGraphicsExtractor_1o51b5u, this.В, this.Ь, this.У);
               }

               this.renderGlobalSearch(var6, var20);
               GuiRenderContext.resetOpacity();
               this.undoGuiTransform(var6);
               this.西 = var21;
               this.К = var22;
            }
         }
      }
   }

   private void drawSearchResultRow(ModuleBrowserScreen.SearchMatch var1, float var2, float var3, float var4, float var5, boolean var6) {
      if (!(var5 <= 0.001F)) {
         float var7 = var4 - 20.0F;
         float var8 = var3 + 2.0F;
         float var9 = 27.0F;
         if (var6) {
            GuiRenderContext.drawRoundedRect(
               var2,
               var8,
               var7,
               var9,
               6.0F,
               ColorUtils.withOpacity(
                  WindowThemePalette.getColor(ThemeColorRole.SELECTED), WindowThemePalette.getAlpha(ThemeColorRole.SELECTED) / 255.0F * var5
               )
            );
         }

         Module var10 = var1.component().getModule();
         String var11 = Localization.translate(var10.getName());
         String var12 = var1.setting() == null ? ЩIЮ : Localization.translate(var1.setting().getName());
         float var13 = Math.max(24.0F, var7 * 0.52F - 18.0F);
         var12 = this.fitSearchText(var12, var13, 11);
         float var14 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var12, 11);
         float var15 = var14 + 18.0F;
         float var16 = Math.max(0.0F, var4 - var15 - 78.0F);
         var11 = this.fitSearchText(var11, var16, 12);
         GuiRenderContext.pushScissor(var2 + 1.0F, var8 + 1.0F, var7 - 2.0F, var9 - 2.0F);
         GuiRenderContext.drawText(
            SdfFonts.icons(),
            categoryIcon(var10.getCategory()),
            var2 + 12.0F,
            var8 + 8.0F,
            11,
            ColorUtils.withOpacity(WindowThemePalette.getColor(ThemeColorRole.MAIN), WindowThemePalette.getAlpha(ThemeColorRole.MAIN) / 255.0F * var5)
         );
         ThemeColorRole var17 = var6 ? ThemeColorRole.ACTIVE_TEXT : ThemeColorRole.DEACTIVE_TEXT;
         GuiRenderContext.drawText(
            SdfFonts.medium(),
            var11,
            var2 + 36.0F,
            var8 + 7.0F,
            12,
            ColorUtils.withOpacity(WindowThemePalette.getColor(var17), WindowThemePalette.getAlpha(var17) / 255.0F * var5)
         );
         float var18 = var2 + var7 - var15 - 8.0F;
         ThemeColorRole var19 = var1.setting() == null ? ThemeColorRole.DEACTIVE_TEXT : ThemeColorRole.ACTIVE_TEXT;
         GuiRenderContext.drawText(
            SdfFonts.medium(),
            var12,
            var18 + 9.0F,
            var8 + 8.0F,
            10,
            ColorUtils.withOpacity(WindowThemePalette.getColor(var19), WindowThemePalette.getAlpha(var19) / 255.0F * var5)
         );
         GuiRenderContext.popScissor();
      }
   }

   public void renderCosmeticCategoryRow(String var1, String var2, float var3, float var4) {
      if (var1 == null) {
         var1 = "";
      }

      if (var2 == null || var2.isEmpty()) {
         var2 = Щ_西;
      }

      GuiRenderContext.drawRoundedRect(
         this.西 + 13.0F, var3, this.getSidebarWidth() - 26.0F, 28.0F, 10.0F, ColorUtils.withOpacity(WindowThemePalette.getColor(ThemeColorRole.MAIN), var4)
      );
      int var5 = ColorUtils.lerpRgbaVector(WindowThemePalette.getColor(ThemeColorRole.SUR_TEXT), WindowThemePalette.getColor(ThemeColorRole.TEXT), var4);
      GuiRenderContext.drawText(SdfFonts.icons(), var2, this.西 + 22.0F, var3 + 7.0F, 13, var5);
      float var6 = GuiRenderContext.getOpacity();
      GuiRenderContext.pushScissor(this.西 + 44.0F, var3, Math.max(0.0F, this.getSidebarWidth() - 54.0F), 28.0F);
      GuiRenderContext.setOpacity(var6 * this.getSidebarLabelAlpha());
      GuiRenderContext.drawText(SdfFonts.medium(), var1, this.西 + 44.0F, var3 + 7.0F, 13, var5);
      GuiRenderContext.setOpacity(var6);
      GuiRenderContext.popScissor();
   }

   private float visualSubmenuHeight() {
      return 56.0F * Math.clamp(this.Ш.getValue(), 0.0F, 1.0F);
   }

   private Vector2f toGuiPosition(double var1, double var3) {
      Vector2f var5 = ScreenProjection.guiToPixels(var1, var3);
      float var6 = this.getAnimatedGuiScale();
      float var7 = (float)MC.getWindow().getScreenWidth() * 0.5F;
      float var8 = (float)MC.getWindow().getScreenHeight() * 0.5F;
      return new Vector2f(var7 + (var5.x - var7) / var6, var8 + (var5.y - var8 - this.getGuiLift()) / var6);
   }

   public void setLayout(ClickGuiConfig.LayoutMode var1) {
      if (var1 != ClickGuiConfig.getLayout()) {
         this.finishResize();
         if (var1 == ClickGuiConfig.LayoutMode.CUSTOM && !ClickGuiConfig.hasCustomSize()) {
            ClickGuiConfig.setCustomSize(this.弟, this.О);
         }

         this.closeSettingPopups();
         this.clearFocusedModule();
         this.field_429__C_5Yi4lGrqLYRfPMu8_15x26ao = null;
         this.л.reset(0.0F);

         for (ModuleCard var3 : this.field_417__ArrayList_3992yf) {
            var3.Жl(false);
         }

         ClickGuiConfig.setLayout(var1);
         this.field_41d__EnumMap_xyhovv.clear();
         field_417__EnumMap_xyhovv.clear();
         this.resetGuiScroll();
         this.closeSearch();
         this.updateCoordinates();
         if (this.moduleCategory == ModuleCategory.THEMES) {
            this.themeEditor.жш();
         }
      }
   }

   private int searchScoreLocalized(String var1, String... var2) {
      return MultilingualSearch.score(var1, var2);
   }

   public void clearFocusedModule() {
      if (this.field_41d__C_5Yi4lGrqLYRfPMu8_15x26ao != null) {
         this.field_41d__C_5Yi4lGrqLYRfPMu8_15x26ao.Жl(false);
      }

      this.field_41d__C_5Yi4lGrqLYRfPMu8_15x26ao = null;
   }

   private float guiLeftInset() {
      return this.profilePanel.getLeftInset();
   }

   @Override
   public GuiGraphics getFrameContext() {
      return this.field_417__GuiGraphicsExtractor_1o51b5u;
   }

   private int searchScore(String var1, String var2, String var3) {
      return this.searchScoreLocalized(var1, var2, var3);
   }

   private ModuleBrowserScreen.SettingTarget searchKey(ModuleBrowserScreen.SearchMatch var1) {
      return new ModuleBrowserScreen.SettingTarget(var1.component(), var1.setting());
   }

   private void applyGuiTransform(float var1) {
      GuiRenderContext.getMatrix().translate(0.0F, -2.0F * this.getGuiLift() / (float)MC.getWindow().getScreenHeight(), 0.0F);
      ScreenProjection.scaleAroundRect(this.西 - this.guiLeftInset(), this.К, this.totalGuiWidth(), this.О, var1);
   }

   public void tick() {
      this.updateCoordinates();
      if (!this.щ && this.moduleCategory == ModuleCategory.SCRIPTS) {
         this.field_417__EQgzB6CLiyd1tEIV_rzlgjx.Ф_();
      }

      this.smoothAnimation.tick(this.field_42e__boolean);

      for (ModuleCard var2 : this.field_417__ArrayList_3992yf) {
         var2.tick();
      }

      if (this.entityEspEditor.isOpen()) {
         this.entityEspEditor.tick();
      }

      if (this.moduleCategory == ModuleCategory.THEMES) {
         this.themeEditor.жб();
      }

      for (ModuleBindingPopup var5 : this.field_417__CopyOnWriteArrayList_giui9w) {
         var5.tick();
      }

      if (!this.field_42e__boolean && this.smoothAnimation.getEasedValue() <= 0.001F) {
         this.field_42e__boolean = true;
         Screen var4 = this.field_417__Screen_1tyywuw;
         this.field_417__Screen_1tyywuw = null;
         if (var4 != null) {
            MC.setScreen(var4);
         } else {
            super.onClose();
         }
      }
   }

   protected void extractPanorama(GuiGraphics var1, float var2) {
   }

   private float visualButtonX() {
      return this.visualPreviewLeft() + (this.visualPreviewWidth() - this.visualButtonWidth()) * 0.5F;
   }

   @Override
   public float getSidebarLabelAlpha() {
      return this.layoutAnimation.getSidebarLabelAlpha();
   }

   private void closeSearch() {
      this.field_422__boolean = false;
      this.field_427__boolean = false;
      this.т = "";
      this.resetSearchScroll();
   }

   public float getLayoutReveal(int var1) {
      return this.layoutAnimation.getContentReveal(var1);
   }

   private void saveCategoryScroll() {
      this.field_41d__EnumMap_xyhovv.put(this.moduleCategory, this.б);
      field_417__EnumMap_xyhovv.put(this.moduleCategory, this.б);
      field_417__ModuleCategory_1uuh5ws = this.moduleCategory == ModuleCategory.COSMETICS ? ModuleCategory.COMBAT : this.moduleCategory;
   }

   public CopyOnWriteArrayList<ModuleBindingPopup> getBinds() {
      return this.field_417__CopyOnWriteArrayList_giui9w;
   }

   @Override
   public float getModuleViewportHeight() {
      return this.О - 76.0F;
   }

   private float visualButtonWidth() {
      return Math.min(176.0F, this.visualPreviewWidth() * 0.65F);
   }

   private int commonPrefixLength(String var1, String var2) {
      int var3 = Math.min(var1.length(), var2.length());
      int var4 = 0;

      while (var4 < var3 && var1.charAt(var4) == var2.charAt(var4)) {
         var4++;
      }

      return var4;
   }

   private void updateScrollbar(float var1) {
      float var2 = this.getScrollbarOverflow();
      float var3 = this.getScrollbarThumbHeight();
      float var4 = this.getModuleViewportHeight() - var3;
      if (!(var2 <= 0.0F) && !(var4 <= 0.0F)) {
         float var5 = Math.clamp((var1 - this.field_30 - (this.К + 54.0F)) / var4, 0.0F, 1.0F);
         float var6 = this.б;
         this.У = -var5 * var2;
         this.б = this.У;
         if (var6 != this.б) {
            ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.SCROLL);
         }
      } else {
         this.У = 0.0F;
         this.б = 0.0F;
         this.field_41b__boolean = false;
      }
   }

   protected void extractBlurredBackground(GuiGraphics var1) {
   }

   private float getSearchExpandedWidth() {
      return Math.min(380.0F, this.弟 - 48.0F);
   }

   private void renderProfileOverlay() {
      float var1 = this.西;
      float var2 = this.К;
      float var3 = GuiRenderContext.getOpacity();
      Matrix4f var4 = new Matrix4f(GuiRenderContext.getMatrix());
      this.西 = this.Ы;
      this.К = this.诶;
      GuiRenderContext.setMatrix(new Matrix4f(this.field_41d__Matrix4f_1s5ad83));

      try {
         GuiRenderContext.setOpacity(255.0F * this.Б);
         this.profilePanel.renderPanel(this.В, this.Ь);
      } finally {
         GuiRenderContext.setOpacity(var3);
         GuiRenderContext.setMatrix(var4);
         this.西 = var1;
         this.К = var2;
      }
   }

   public void openEntityEsp1Editor(EntityESPModule var1) {
      this.clearFocusedModule();
      this.closeSearch();
      this.entityEspEditor.close();
      this.щ = false;
      this.selectCategory(ModuleCategory.RENDER);
      this.field_417__Boolean_to8alw = false;
      this.ж = true;
      this.resetGuiScroll();

      for (ModuleCard var3 : this.field_417__ArrayList_3992yf) {
         var3.Ч0();
         if (var3.getModule() == var1) {
            var3.Чй();
            var3.Чж();
         }
      }
   }

   private void renderSearch() {
      if (!this.т.equals(this.Ж)) {
         this.field_427__int = this.commonPrefixLength(this.Ж, this.т);
         this.Ж = this.т;
         this.П.reset(0.0F);
         this.г = this.т.trim().toLowerCase(Locale.ROOT);
         this.field_44a__long = System.nanoTime();
      }

      this.field_441__TimedAnimation_1vb7k8n.update(!this.field_422__boolean && this.т.isEmpty() ? 0.0F : 1.0F);
      this.П.update(1.0F);
      this.updateSearchResults();
      this.х.update(this.isSearchDropdownVisible() ? 1.0F : 0.0F);
      this.必.update(this.isSearchDropdownVisible() ? 1.0F : 0.0F);
      this.ф.update(1.0F);
      if (this.ф.getValue() >= 0.999F) {
         this.field_430__ArrayList_3992yf.clear();
         this.field_417__HashSet_rsqvo.clear();
         this.field_417__HashMap_rsmby.clear();
         this.field_4f__boolean = false;
         this.field_422__int = 0;
      }

      long var1 = System.nanoTime();
      float var3 = this.field_424__long == 0L ? 0.016666668F : Math.clamp((float)(var1 - this.field_424__long) / 1.0E9F, 0.0F, 0.05F);
      this.field_424__long = var1;
      this.I = Math.clamp(this.I, 0.0F, this.getSearchMaxScroll());
      float var4 = 1.0F - (float)Math.exp((double)(-var3 * 14.0F));
      this.у = this.у + (this.I - this.у) * var4;
      if (Math.abs(this.I - this.у) < 0.05F) {
         this.у = this.I;
      }

      float var5 = Math.clamp(this.field_441__TimedAnimation_1vb7k8n.getValue(), 0.0F, 1.0F);
      float var6 = this.getSearchWidth();
      float var7 = this.searchX();
      float var8 = this.К + 8.0F;
      if (var5 <= 0.001F) {
         GuiRenderContext.drawRoundedRect(var7, var8, var6, 28.0F, 8.0F, this.headerButtonFill());
      }

      if (var5 > 0.001F) {
         GuiRenderContext.drawShadow(var7, var8, var6, 28.0F, 14.0F, ColorUtils.withOpacity(WindowThemePalette.getColor(ThemeColorRole.MAIN), 0.1F * var5));
         int var9 = WindowThemePalette.getInactiveStateColor();
         GuiRenderContext.drawRoundedRect(var7, var8, var6, 28.0F, 6.0F, ColorUtils.withOpacity(var9, (float)ColorUtils.alpha(var9) / 255.0F * var5));
         int var27 = ColorUtils.lerpRgbaVector(
            WindowThemePalette.getColor(ThemeColorRole.OUTLINE), WindowThemePalette.getColor(ThemeColorRole.MAIN), var5 * 0.6F
         );
      }

      float var26 = 14.0F;
      float var27 = SdfFonts.icons().getRenderer().getGlyphWidth(116, var26);
      int var11 = ColorUtils.lerpRgbaVector(WindowThemePalette.getColor(ThemeColorRole.SUR_TEXT), WindowThemePalette.getColor(ThemeColorRole.TEXT), var5);
      GuiRenderContext.drawStyledText(
         SdfFonts.icons(),
         Щ06,
         var7 + 14.0F - var27 * 0.5F,
         GuiRenderContext.getTextCenteredY(SdfFonts.icons(), Щ0м, var8 + 14.0F, var26),
         var26,
         var11,
         0.0F,
         0.5F,
         1.0F
      );
      if (!(var5 <= 0.001F)) {
         float var12 = GuiRenderContext.getOpacity();
         GuiRenderContext.setOpacity(var12 * var5);
         GuiRenderContext.pushScissor(var7 + 30.0F, var8, Math.max(0.0F, var6 - 35.0F), 28.0F);
         String var13 = Щ0Ы;
         float var14 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var13, 9);
         float var15 = var7 + var6 - 22.0F;
         float var16 = var15 - var14 - 7.0F;
         int var17 = WindowThemePalette.getColor(ThemeColorRole.DEACTIVE_TEXT);
         GuiRenderContext.drawText(SdfFonts.medium(), var13, var16 - 5.0F, var8 + 10.0F, 10, var17);
         GuiRenderContext.drawText(SdfFonts.icons(), Щ0弟, var15, var8 + 8.0F, 13, var17);
         int var18 = this.т.isEmpty() ? WindowThemePalette.getColor(ThemeColorRole.DEACTIVE_TEXT) : WindowThemePalette.getColor(ThemeColorRole.ACTIVE_TEXT);
         float var19 = GuiRenderContext.getTextWidth(SdfFonts.medium(), this.т, 12);
         float var20 = Math.max(0.0F, var16 - var7 - 46.0F);
         float var21 = this.т.isEmpty() ? 0.0F : Math.max(0.0F, var19 - var20);
         float var22 = 1.0F - (float)Math.exp((double)(-var3 * 14.0F));
         this.ы = this.ы + (var21 - this.ы) * var22;
         if (Math.abs(var21 - this.ы) < 0.05F) {
            this.ы = var21;
         }

         GuiRenderContext.pushScissor(var7 + 29.0F, var8, Math.max(0.0F, var16 - var7 - 37.0F), 28.0F);
         if (this.field_427__boolean && !this.т.isEmpty()) {
            float var23 = GuiRenderContext.getTextWidth(SdfFonts.medium(), this.т, 12);
            GuiRenderContext.drawRoundedRect(
               var7 + 32.0F - this.ы, var8 + 7.0F, var23 + 4.0F, 16.0F, 2.0F, ColorUtils.withOpacity(WindowThemePalette.getColor(ThemeColorRole.MAIN), 0.55F)
            );
         }

         float var28 = var7 + 34.0F - this.ы;
         if (this.т.isEmpty()) {
            GuiRenderContext.drawText(SdfFonts.medium(), Localization.translate(Щ01), var28, var8 + 8.0F, 12, var18);
         } else {
            this.renderAnimatedSearchText(var28, var8 + 8.0F, var18);
         }

         float var24 = var28 + var19 + 1.0F;
         if (!Float.isNaN(this.ш) && !(Math.abs(this.ш - var24) > var6)) {
            this.ш = this.ш + (var24 - this.ш) * (1.0F - (float)Math.exp((double)(-var3 * 22.0F)));
         } else {
            this.ш = var24;
         }

         if (this.field_422__boolean && !this.field_427__boolean) {
            float var25 = 0.38F + 0.62F * (0.5F + 0.5F * (float)Math.sin((double)System.nanoTime() / 1.0E9 * 5.4));
            GuiRenderContext.drawRoundedRect(
               this.ш, var8 + 7.5F, 1.1F, 15.0F, 0.55F, ColorUtils.withOpacity(WindowThemePalette.getColor(ThemeColorRole.ACTIVE_TEXT), var25)
            );
         }

         GuiRenderContext.popScissor();
         GuiRenderContext.popScissor();
         GuiRenderContext.setOpacity(var12);
      }
   }

   public void clearFocus() {
   }

   private void activateSearchResult(ModuleBrowserScreen.SearchMatch var1) {
      ModuleCard var2 = var1.component();
      this.closeSettingPopups();

      for (ModuleBindingPopup var4 : this.field_417__CopyOnWriteArrayList_giui9w) {
         var4.close();
      }

      this.щ = false;
      if (var2.getModule().getCategory() == ModuleCategory.RENDER) {
         this.field_417__Boolean_to8alw = !field_417__Set_i9etj6.contains(var2.getModule().getClass().getSimpleName());
         this.ж = true;
      }

      this.selectCategory(var2.getModule().getCategory());

      for (ModuleCard var6 : this.field_417__ArrayList_3992yf) {
         var6.Ч0();
      }

      this.У = 0.0F;
      this.б = 0.0F;
      this.field_417__C_5Yi4lGrqLYRfPMu8_15x26ao = var2;
      this.field_41b__long = System.nanoTime() + 1000000000L;
      var2.Чж();
      var2.Чу();
      this.field_422__boolean = false;
      this.field_427__boolean = false;
      this.т = "";
      this.resetSearchScroll();
   }

   private void renderResizeHandle() {
      if (ClickGuiConfig.getLayout() == ClickGuiConfig.LayoutMode.CUSTOM && !this.entityEspEditor.isOpen()) {
         boolean var1 = this.field_4f__int != 0 || this.resizeEdgesAt(this.В, this.Ь) != 0;
         int var2 = WindowThemePalette.getColor(var1 ? ThemeColorRole.MAIN : ThemeColorRole.DEACTIVE_TEXT);
         float var3 = this.西 + this.弟 - 9.0F;
         float var4 = this.К + this.О - 9.0F;

         for (int var5 = 0; var5 < 3; var5++) {
            for (int var6 = 0; var6 < 3 - var5; var6++) {
               GuiRenderContext.drawRoundedRect(var3 - (float)(var5 * 4), var4 - (float)(var6 * 4), 2.0F, 2.0F, 1.0F, var2);
            }
         }

         if (var1) {
            String var7 = Math.round(this.弟) + " × " + Math.round(this.О);
            GuiRenderContext.drawText(SdfFonts.medium(), var7, var3 - 22.0F - GuiRenderContext.getTextWidth(SdfFonts.medium(), var7, 10), var4 - 7.0F, 10, var2);
         }
      }
   }

   private float getGuiLift() {
      float var1 = 1.0F - this.getGuiAlpha();
      return 22.0F * var1 * var1 * this.getInterfaceScale();
   }

   private void finishResize() {
      if (this.field_4f__int != 0) {
         this.field_4f__int = 0;
         this.profilePanel.saveConfig();
      }
   }

   public boolean isAutoBuyViewportHovered() {
      return ScreenProjection.containsPoint(
         (double)this.В,
         (double)this.Ь,
         (double)this.getModuleViewportX(),
         (double)(this.К + 54.0F),
         (double)this.getModuleViewportWidth(),
         (double)this.getModuleViewportHeight()
      );
   }

   @Override
   public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
      return this.mouseDraggedOriginalCompat(new sg.ec.compat.MouseButtonEvent(mouseX, mouseY, new sg.ec.compat.MouseButtonInfo(button, 0), 1, 0), dragX, dragY);
   }

   public boolean mouseDraggedOriginalCompat(MouseButtonEvent var1, double var2, double var4) {
      if (this.field_4f__int != 0) {
         if (var1.button() == 0) {
            this.dragResize(var1.x(), var1.y());
         }

         return true;
      } else if (this.profilePanel.isOpen()) {
         if (var1.button() == 0) {
            this.profilePanel.mouseDragged(this.toGuiPosition(var1.x(), var1.y()).x);
         }

         return true;
      } else if (this.entityEspEditor.isOpen()) {
         return true;
      } else {
         if (this.isCosmeticsView()) {
            Vector2f var6 = this.toGuiPosition(var1.x(), var1.y());
            if (this.cosmeticsPanel.mouseDragged(var6.x, var6.y)) {
               return true;
            }
         }

         return super.mouseDragged(var1.x(), var1.y(), var1.button(), var2, var4);
      }
   }

   private float getSearchMaxScroll() {
      return Math.max(0.0F, (float)(this.field_429__ArrayList_3992yf.size() - 7) * 32.0F);
   }

   public ModuleBrowserScreen() {
      super(Component.nullToEmpty(ЩХъ));
      this.moduleCategory = field_417__ModuleCategory_1uuh5ws;
      this.field_441__Map_i9eozg = new HashMap<>();
      this.Р = new TimedAnimation(0.0F, 12.0F, DoubleEasings.CUBIC_OUT);
      this.з = new TimedAnimation(0.0F, 8.0F, DoubleEasings.CUBIC_OUT);
      this.afterGuiListener = this::renders;
      this.field_41d__EnumMap_xyhovv.putAll(field_417__EnumMap_xyhovv);

      for (Module var2 : DimasikClient.getInstance().getManagers().getModules()) {
         if (!(var2 instanceof CosmeticModule)) {
            this.field_417__ArrayList_3992yf.add(new ModuleCard(var2, this));
         }
      }

      DimasikClient.getInstance().getEventBus().register(this);
   }

   private int headerButtonFill() {
      return ColorUtils.withOpacity(WindowThemePalette.getTranslucentBackground(), 0.45F);
   }

   public void removed() {
      this.field_417__Screen_1tyywuw = null;
      this.entityEspPreview.close();
      this.field_417__Level_1p8rweg = null;
      this.finishResize();
      CursorType.DEFAULT.select(MC.getWindow());
      super.removed();
   }

   private void undoGuiTransform(float var1) {
      ScreenProjection.unscaleAroundRect(this.西 - this.guiLeftInset(), this.К, this.totalGuiWidth(), this.О, var1);
      GuiRenderContext.getMatrix().translate(0.0F, 2.0F * this.getGuiLift() / (float)MC.getWindow().getScreenHeight(), 0.0F);
   }

   private void renderWindowSurfaces() {
      GuiRenderContext.drawRoundedRect(this.西, this.К, this.弟, this.О, WindowThemePalette.negativeRadius(40.0F), WindowThemePalette.getPanelBackground());
      float var1 = this.西 + this.getSidebarWidth();
      float var2 = this.弟 - this.getSidebarWidth();
   }

   public static String categoryIcon(ModuleCategory var0) {
      return var0.getIconGlyph();
   }

   public void renderThemePreview(int[] var1, float var2, float var3, float var4, float var5, boolean var6) {
      if (!this.field_424__boolean && !(var4 <= 0.0F) && !(var5 <= 0.0F)) {
         if (this.previewProfilePanel == null) {
            this.previewProfilePanel = new ClickGuiProfilePanel(this);
         }

         if (this.field_41d__ArrayList_3992yf.isEmpty()) {
            for (ModuleCard var8 : this.field_417__ArrayList_3992yf) {
               if (var8.getModule().getCategory() == ModuleCategory.COMBAT) {
                  this.field_41d__ArrayList_3992yf.add(new ModuleCard(var8.getModule(), this));
               }
            }
         }

         float var21 = this.西;
         float var22 = this.К;
         float var9 = this.В;
         float var10 = this.Ь;
         ModuleCategory var11 = this.moduleCategory;
         Matrix4f var12 = new Matrix4f(GuiRenderContext.getMatrix());
         float var13 = GuiRenderContext.getOpacity();
         float var14 = var6 ? var4 / this.弟 : Math.min(var4 / this.弟, var5 / this.О);
         float var15 = var2 + (var4 - this.弟 * var14) * 0.5F;
         float var16 = var6 ? var3 : var3 + (var5 - this.О * var14) * 0.5F;
         GuiRenderContext.pushScissor(var2, var3, var4, var5);
         Vector4f var17 = new Vector4f(GuiRenderContext.getScissor());

         try {
            this.西 = var2 + var4 * 0.5F - this.弟 * 0.5F;
            this.К = var16 + this.О * var14 * 0.5F - this.О * 0.5F;
            this.В = this.Ь = -Float.MAX_VALUE;
            this.moduleCategory = ModuleCategory.COMBAT;
            this.field_424__boolean = true;
            ScreenProjection.scaleAroundRect(this.西, this.К, this.弟, this.О, var14);
            GuiRenderContext.setScissor(this.西 + (var17.x - var15) / var14, this.К + (var17.y - var16) / var14, var17.z / var14, var17.w / var14);
            WindowThemePalette.withPalette(
               var1,
               () -> {
                  this.renderWindowSurfaces();
                  this.renderCategorySidebar();
                  this.previewProfilePanel.renderProfile(-Float.MAX_VALUE, -Float.MAX_VALUE);
                  GuiRenderContext.drawRoundedRect(this.西 + 18.0F, this.К + 44.0F, this.弟 - 36.0F, 1.0F, 0.0F, WindowThemePalette.getDividerColor());
                  this.renderHeaderControls();
                  float var1x = SdfFonts.icons().getRenderer().getGlyphWidth(116, 18.0F);
                  GuiRenderContext.drawText(
                     SdfFonts.icons(),
                     Щы西,
                     this.西 + this.弟 - 28.0F - var1x * 0.5F,
                     GuiRenderContext.getTextCenteredY(SdfFonts.icons(), ЩыО, this.К + 22.0F, 18.0F),
                     18,
                     WindowThemePalette.getColor(ThemeColorRole.SUR_TEXT)
                  );
                  GuiRenderContext.pushScissor(
                     this.getModuleViewportX(), this.getModuleViewportY(), this.getModuleViewportWidth(), this.getModuleViewportHeight()
                  );

                  try {
                     this.renderModuleView(this.field_41d__ArrayList_3992yf, true, 0.0F);
                  } finally {
                     GuiRenderContext.popScissor();
                  }
               }
            );
         } finally {
            this.field_424__boolean = false;
            this.moduleCategory = var11;
            this.西 = var21;
            this.К = var22;
            this.В = var9;
            this.Ь = var10;
            GuiRenderContext.setOpacity(var13);
            GuiRenderContext.setMatrix(var12);
            GuiRenderContext.popScissor();
         }
      }
   }

   private float sidebarScale() {
      return Math.min(1.0F, (this.О - 128.0F) / (360.0F + this.visualSubmenuHeight()));
   }

   public boolean isUnderSearch(float var1, float var2, float var3, float var4) {
      if (!this.isSearchOverlayVisible()) {
         return false;
      } else {
         float var5 = this.getSearchPanelX();
         float var6 = this.getSearchPanelY();
         float var7 = this.getSearchExpandedWidth();
         float var8 = this.getSearchDropdownHeight();
         return var1 + var3 > var5 && var1 < var5 + var7 && var2 + var4 > var6 && var2 < var6 + var8;
      }
   }

   private String fitSearchText(String var1, float var2, int var3) {
      if (GuiRenderContext.getTextWidth(SdfFonts.medium(), var1, var3) <= var2) {
         return var1;
      } else {
         String var4 = var1;

         while (!var4.isEmpty() && GuiRenderContext.getTextWidth(SdfFonts.medium(), var4 + "...", var3) > var2) {
            var4 = var4.substring(0, var4.length() - 1);
         }

         return var4 + "...";
      }
   }

   private void updateSearchResults() {
      String var1 = this.т.trim().toLowerCase(Locale.ROOT);
      if (var1.isEmpty()) {
         this.А = var1;
         if (this.х.getValue() <= 0.001F) {
            this.field_429__ArrayList_3992yf.clear();
            this.field_430__ArrayList_3992yf.clear();
            this.field_417__HashSet_rsqvo.clear();
            this.field_417__HashMap_rsmby.clear();
            this.field_4f__boolean = false;
            this.field_422__int = 0;
         }
      } else if (!var1.equals(this.г)) {
         this.г = var1;
         this.field_44a__long = System.nanoTime();
      } else if (!var1.equals(this.А)
         && System.nanoTime() - this.field_44a__long >= 110000000L
         && (this.А == null || this.А.isEmpty() || !(this.ф.getValue() < 0.98F))) {
         ArrayList<ModuleBrowserScreen.SearchMatch> var2 = new ArrayList<>();

         for (ModuleCard var4 : this.field_417__ArrayList_3992yf) {
            Module var5 = var4.getModule();
            int var6 = this.searchScoreLocalized(var1, var5.getName(), var5.getDescription(), var5.getCategory().getDisplayName());
            if (var6 >= 0) {
               var2.add(new ModuleBrowserScreen.SearchMatch(var4, null, var6));
            }

            for (Setting var8 : var5.getSettings()) {
               int var9 = this.searchScoreLocalized(var1, var8.getName());
               if (var9 >= 0) {
                  var2.add(new ModuleBrowserScreen.SearchMatch(var4, var8, var9 - 5));
               }
            }
         }

         var2.sort(
            Comparator.comparingInt(ModuleBrowserScreen.SearchMatch::score)
               .reversed()
               .thenComparing(var0 -> var0.component().getModule().getName(), String.CASE_INSENSITIVE_ORDER)
               .thenComparing(var0 -> var0.setting() == null ? "" : var0.setting().getName(), String.CASE_INSENSITIVE_ORDER)
         );
         HashMap var10 = new HashMap();

         for (ModuleBrowserScreen.SearchMatch var13 : var2) {
            var10.put(this.searchKey(var13), var13);
         }

         this.field_422__int = this.field_429__ArrayList_3992yf.size();
         this.field_4f__boolean = this.field_429__ArrayList_3992yf.isEmpty() && !var2.isEmpty() && this.А != null && !this.А.isEmpty();
         this.field_430__ArrayList_3992yf.clear();
         this.field_417__HashSet_rsqvo.clear();
         this.field_417__HashMap_rsmby.clear();
         ArrayList var12 = new ArrayList();

         for (int var14 = 0; var14 < this.field_429__ArrayList_3992yf.size(); var14++) {
            ModuleBrowserScreen.SearchMatch var16 = this.field_429__ArrayList_3992yf.get(var14);
            ModuleBrowserScreen.SettingTarget var18 = this.searchKey(var16);
            ModuleBrowserScreen.SearchMatch var20 = (ModuleBrowserScreen.SearchMatch)var10.remove(var18);
            if (var20 != null) {
               this.field_417__HashMap_rsmby.put(var18, var14);
               var12.add(var20);
            } else {
               this.field_430__ArrayList_3992yf.add(new ModuleBrowserScreen.SearchSelection(var16, var14));
            }
         }

         for (ModuleBrowserScreen.SearchMatch var17 : var2) {
            ModuleBrowserScreen.SettingTarget var19 = this.searchKey(var17);
            if (var10.remove(var19) != null) {
               this.field_417__HashSet_rsqvo.add(var19);
               var12.add(var17);
            }
         }

         this.field_429__ArrayList_3992yf.clear();
         this.field_429__ArrayList_3992yf.addAll(var12);
         this.А = var1;
         if (this.field_430__ArrayList_3992yf.isEmpty() && this.field_417__HashSet_rsqvo.isEmpty() && !this.field_4f__boolean) {
            this.ф.reset(1.0F);
            this.field_417__HashMap_rsmby.clear();
         } else {
            this.ф.reset(0.0F);
         }

         this.I = 0.0F;
      }
   }

   private void renderProfileBlock() {
      this.profilePanel.renderProfile(this.В, this.Ь);
   }

   @Override
   public float getGuiScroll() {
      return this.У;
   }

   private void dragResize(double var1, double var3) {
      Vector2f var5 = ScreenProjection.guiToPixels(var1, var3);
      float var6 = (var5.x - this.к) * 2.0F / this.field_31;
      float var7 = (var5.y - this.field_33) * 2.0F / this.field_31;
      float var8 = this.衣 + ((this.field_4f__int & 1) != 0 ? -var6 : ((this.field_4f__int & 2) != 0 ? var6 : 0.0F));
      float var9 = this.Х + ((this.field_4f__int & 4) != 0 ? -var7 : ((this.field_4f__int & 8) != 0 ? var7 : 0.0F));
      var8 = Math.clamp(var8, 720.0F, this.н);
      var9 = Math.clamp(var9, 504.0F, this.field_5f);
      if (!(Math.abs(var8 - this.弟) < 0.5F) || !(Math.abs(var9 - this.О) < 0.5F)) {
         ClickGuiConfig.setCustomSize(var8, var9);
         this.layoutAnimation.snapSize(ClickGuiConfig.getCustomWidth(), ClickGuiConfig.getCustomHeight());
         this.updateCoordinates();
      }
   }

   @Override
   public boolean charTyped(char codePoint, int modifiers) {
      return this.charTypedOriginalCompat(new sg.ec.compat.CharacterEvent(codePoint, modifiers));
   }

   public boolean charTypedOriginalCompat(CharacterEvent var1) {
      if (this.profilePanel.isOpen()) {
         return true;
      } else if (ColorSettingWidget.ю(var1.codepointAsString(), var1.codepoint(), KeyboardModifiers.getMask())) {
         if (this.moduleCategory == ModuleCategory.THEMES) {
            this.themeEditor.method_425__ThemeRegistry_n6eyj0().commitEdits();
         }

         return true;
      } else if (this.entityEspEditor.isOpen()) {
         return this.entityEspEditor.charTyped(var1.codepointAsString(), var1.codepoint(), KeyboardModifiers.getMask());
      } else if (!this.isCosmeticsView()) {
         if (!this.щ && this.moduleCategory == ModuleCategory.SCRIPTS && this.field_417__EQgzB6CLiyd1tEIV_rzlgjx.ЦO(var1.codepointAsString())) {
            return true;
         } else if (this.moduleCategory == ModuleCategory.AUTOBUY && this.field_417__rwythvCZ5QWeZTuL_1e63swm.method_432__boolean(var1.codepointAsString())) {
            return true;
         } else if (this.moduleCategory == ModuleCategory.THEMES && this.themeEditor.У7()) {
            return this.themeEditor.method_43c__C_6WVxGzMk1YfyQXIe_m0svvs().Кl(var1.codepointAsString());
         } else if (this.field_422__boolean) {
            if (!Character.isISOControl(var1.codepoint())) {
               if (this.field_427__boolean) {
                  this.т = "";
                  this.field_427__boolean = false;
               }

               if (this.т.codePointCount(0, this.т.length()) < 64) {
                  this.т = this.т + var1.codepointAsString();
                  this.I = 0.0F;
                  ClientSoundsModule.playKeyboardSound();
               }
            }

            return true;
         } else {
            for (ModuleCard var3 : this.field_417__ArrayList_3992yf) {
               if (this.visibleInCurrentView(var3)) {
                  var3.charTyped(var1.codepointAsString(), var1.codepoint(), KeyboardModifiers.getMask());
               }
            }

            return super.charTyped((char) var1.codepoint(), var1.modifiers());
         }
      } else {
         return this.cosmeticsPanel.charTyped(var1.codepointAsString()) || super.charTyped((char) this.cosmeticsPanel.charTyped(var1.codepointAsString(.codepoint(), this.cosmeticsPanel.charTyped(var1.codepointAsString(.modifiers());
      }
   }

   private void renderEntranceFocus() {
      float var1 = this.getGuiAlpha();
      if (ClickGuiConfig.getQuality() != 0 && !(var1 <= 0.001F) && !(var1 >= 0.98F)) {
         float var2 = 1.0F - var1;
         float var3 = this.getAnimatedGuiScale();
         Matrix4f var4 = new Matrix4f(GuiRenderContext.getMatrix());
         float var5 = GuiRenderContext.getOpacity();

         try {
            GuiRenderContext.setMatrix(new Matrix4f());
            this.applyGuiTransform(var3);
            GuiRenderContext.setOpacity(255.0F);
            GuiRenderContext.drawBlur(
               this.西,
               this.К,
               this.弟,
               this.О,
               14.0F * var2,
               WindowThemePalette.negativeRadius(40.0F),
               ColorUtils.packArgb(255, 255, 255, (double)(220.0F * var2 * var2))
            );
         } finally {
            GuiRenderContext.setMatrix(var4);
            GuiRenderContext.setOpacity(var5);
         }
      }
   }

   public void renderThemePreview(int[] var1, float var2, float var3, float var4, float var5) {
      this.renderThemePreview(var1, var2, var3, var4, var5, false);
   }

   @Override
   public float getModuleViewportY() {
      return this.К + 54.0F;
   }

   private void renderHeaderControls() {
      float var1 = this.西 + this.弟 * 0.5F;
      String var2 = this.profilePanel.isOpen()
         ? Localization.choose(ЩнO, ЩнТ)
         : (this.щ ? Localization.choose(ЩнЧ, Щнв) : this.categoryTitle(this.moduleCategory));
      float var3 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var2, 12);
      GuiRenderContext.drawText(SdfFonts.medium(), var2, var1 - var3 * 0.5F, this.К + 16.0F, 12, WindowThemePalette.getColor(ThemeColorRole.TEXT));
      if (!this.field_424__boolean) {
         float var4 = this.navigationY();
         GuiRenderContext.drawShadow(var1 - 44.0F, var4, 88.0F, 32.0F, 12.0F, WindowThemePalette.getColor(ThemeColorRole.SHADOW));
         if (ClickGuiConfig.getQuality() > 0) {
            GuiRenderContext.drawBlur(var1 - 44.0F, var4, 88.0F, 32.0F, 30.0F, 16.0F, -1);
         }

         GuiRenderContext.drawRoundedRect(
            var1 - 44.0F, var4, 88.0F, 32.0F, 16.0F, PackedColorMath.withOpacity(WindowThemePalette.getColor(ThemeColorRole.BACKGROUND), 0.5F)
         );
         GuiRenderContext.drawOutline(var1 - 44.0F, var4, 88.0F, 32.0F, 1.0F, 16.0F, WindowThemePalette.getOutlineColor());
         this.Р.update(this.profilePanel.isOpen() ? 1.0F : 0.0F);
         float var5 = Math.clamp(this.Р.getValue(), 0.0F, 1.0F);
         GuiRenderContext.drawRoundedRect(var1 - 41.0F + 56.0F * var5, var4 + 3.0F, 26.0F, 26.0F, 13.0F, WindowThemePalette.getColor(ThemeColorRole.MAIN));

         for (int var6 = 0; var6 < 3; var6++) {
            float var7 = var1 - 42.0F + (float)(var6 * 28);
            float var8 = this.controlHover(
               "navigation:" + var6, ScreenProjection.containsPoint((double)this.В, (double)this.Ь, (double)var7, (double)(var4 + 2.0F), 28.0, 28.0)
            );
            GuiRenderContext.drawRoundedRect(
               var7 + 1.0F, var4 + 3.0F, 26.0F, 26.0F, 13.0F, ColorUtils.withOpacity(WindowThemePalette.getColor(ThemeColorRole.TEXT), 0.07F * var8)
            );
         }

         GuiRenderContext.drawText(
            SdfFonts.icons(),
            Щнб,
            var1 - 37.5F,
            var4 + 9.0F,
            14,
            ColorUtils.lerpRgbaVector(WindowThemePalette.getColor(ThemeColorRole.TEXT), WindowThemePalette.getColor(ThemeColorRole.SUR_TEXT), var5)
         );
         GuiRenderContext.drawText(
            SdfFonts.icons(),
            ЩнИ,
            var1 + 20.5F,
            var4 + 10.0F,
            12,
            ColorUtils.lerpRgbaVector(WindowThemePalette.getColor(ThemeColorRole.SUR_TEXT), WindowThemePalette.getColor(ThemeColorRole.TEXT), var5)
         );
         this.renderFavoritesButton();
      }

      if (!this.field_422__boolean && this.т.isEmpty() && this.field_441__TimedAnimation_1vb7k8n.getValue() < 0.1F) {
         float var9 = this.西 + this.弟 - 186.0F;
         GuiRenderContext.drawRoundedRect(var9, this.К + 8.0F, 106.0F, 28.0F, 8.0F, this.headerButtonFill());
         GuiRenderContext.drawText(
            SdfFonts.icons(),
            Щн0,
            var9 + 9.0F,
            GuiRenderContext.getTextCenteredY(SdfFonts.icons(), ЩнI, this.К + 22.0F, 15.0F),
            15,
            WindowThemePalette.getColor(ThemeColorRole.SUR_TEXT)
         );
         GuiRenderContext.drawText(
            SdfFonts.medium(), ClickGuiConfig.isEnglish() ? Щнц : Щ_Е, var9 + 34.0F, this.К + 15.0F, 12, WindowThemePalette.getColor(ThemeColorRole.TEXT)
         );
      }

      GuiRenderContext.drawRoundedRect(this.西 + this.弟 - 40.0F, this.К + 8.0F, 28.0F, 28.0F, 8.0F, this.headerButtonFill());
      String var10 = categoryIcon(ModuleCategory.COSMETICS);
      float var11 = SdfFonts.icons().getRenderer().getGlyphWidth(var10.codePointAt(0), 14.0F);
      GuiRenderContext.drawText(
         SdfFonts.icons(),
         var10,
         this.西 + this.弟 - 26.0F - var11 * 0.5F,
         GuiRenderContext.getTextCenteredY(SdfFonts.icons(), var10, this.К + 22.0F, 14.0F),
         14,
         WindowThemePalette.getColor(this.isCosmeticsView() ? ThemeColorRole.MAIN : ThemeColorRole.SUR_TEXT)
      );
   }

   public void focusModule(ModuleCard var1) {
      if (!this.areSettingsPinned() && var1 != null) {
         for (ModuleCard var3 : this.field_417__ArrayList_3992yf) {
            if (var3 != var1) {
               var3.Жl(false);
            }
         }

         var1.Жl(true);
         this.field_41d__C_5Yi4lGrqLYRfPMu8_15x26ao = null;
         this.field_429__C_5Yi4lGrqLYRfPMu8_15x26ao = null;
         this.closeSearch();
      }
   }

   private float getMinScroll() {
      float var1 = this.moduleCategory == ModuleCategory.COSMETICS ? this.cosmeticsPanel.getScrollViewportHeight() : this.getModuleViewportHeight();
      return Math.min(0.0F, var1 - this.д);
   }

   @Override
   public float getLayoutOffset(int var1) {
      float var2 = this.getLayoutReveal(var1);
      return 18.0F * (float)Math.sin(Math.PI * (double)var2) * (1.0F - var2);
   }

   @Override
   public float getSidebarWidth() {
      return this.layoutAnimation.getSidebarWidth();
   }

   private void resetSearchScroll() {
      this.у = 0.0F;
      this.I = 0.0F;
   }

   protected void init() {
      if (this.field_44a__boolean) {
         this.updateCoordinates();
      } else {
         this.finishResize();
         if (!this.field_44a__boolean) {
            ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.OPEN);
         }

         this.field_44a__boolean = true;
         this.profilePanel.reset();
         if (this.isCosmeticsView()) {
            this.moduleCategory = ModuleCategory.COMBAT;
         }

         this.updateCoordinates();
         this.entityEspEditor.close();
         this.entityEspPreview.close();
         this.field_417__Level_1p8rweg = null;
         this.clearFocusedModule();
         this.field_429__C_5Yi4lGrqLYRfPMu8_15x26ao = null;
         this.л.reset(0.0F);
         this.closeSettingPopups();

         for (ModuleCard var2 : this.field_417__ArrayList_3992yf) {
            var2.Ч0();
         }

         this.field_42e__boolean = true;
         this.smoothAnimation.setCurrent(0.0F);
         this.smoothAnimation.setPrevious(0.0F);
         this.smoothAnimation.setEasedValue(0.0F);
         this.restoreCategoryScroll();
         this.field_42e__long = System.nanoTime();
         if (this.moduleCategory == ModuleCategory.THEMES) {
            this.themeEditor.жш();
         }
      }
   }

   private boolean visibleInCurrentView(ModuleCard var1) {
      if (this.щ) {
         return var1.getModule().isFavorite();
      } else if (var1.getModule().getCategory() != this.moduleCategory) {
         return false;
      } else if (this.moduleCategory == ModuleCategory.RENDER && this.field_417__Boolean_to8alw != null) {
         String var2 = var1.getModule().getClass().getSimpleName();
         return this.field_417__Boolean_to8alw ? !field_417__Set_i9etj6.contains(var2) : field_417__Set_i9etj6.contains(var2);
      } else {
         return true;
      }
   }

   private void closeSettingPopups() {
      for (ModuleCard var2 : this.field_417__ArrayList_3992yf) {
         var2.Чф();
      }
   }

   private void selectCategory(ModuleCategory moduleCategory) {
      if (this.moduleCategory != moduleCategory) {
         if (this.field_417__Screen_1tyywuw != null && this.moduleCategory == ModuleCategory.COSMETICS && moduleCategory != ModuleCategory.COSMETICS) {
            this.onClose();
         } else {
            this.field_417__C_5Yi4lGrqLYRfPMu8_15x26ao = null;
            ColorSettingWidget.ДО();
            ClientSoundsModule.playUiSound(
               ClientSoundsModule.UiSound.TAB, (float)moduleCategory.ordinal() / (float)Math.max(1, ModuleCategory.values().length - 1)
            );
            this.saveCategoryScroll();
            this.field_417__EQgzB6CLiyd1tEIV_rzlgjx.Фн();

            for (ModuleCard var3 : this.field_417__ArrayList_3992yf) {
               var3.Ч0();
            }

            this.moduleCategory = moduleCategory;
            this.щ = false;
            field_417__ModuleCategory_1uuh5ws = moduleCategory == ModuleCategory.COSMETICS ? ModuleCategory.COMBAT : moduleCategory;
            this.updateCoordinates();
            this.restoreCategoryScroll();
            this.field_42e__long = System.nanoTime();
            this.field_41b__boolean = false;
            this.clearFocusedModule();
            if (moduleCategory == ModuleCategory.THEMES) {
               this.themeEditor.жш();
            }
         }
      }
   }

   public void render(GuiGraphics var1, int var2, int var3, float var4) {
      this.field_417__GuiGraphicsExtractor_1o51b5u = var1;
      this.updateCoordinates();
      this.smoothAnimation
         .configure(0.0F, 1.0F, this.field_42e__boolean ? 0.12F : 0.2F, FloatEasings.SINE_OUT, MC.getDeltaTracker().getGameTimeDeltaPartialTick(true));
      Vector2f var5 = this.toGuiPosition((double)var2, (double)var3);
      this.В = var5.x;
      this.Ь = var5.y;
      GuiRenderContext.setMatrix(new Matrix4f());
      GuiRenderContext.disableScissor();
      ThemeWaveRenderer.INSTANCE.beginFrame();
      this.renderBackdrop(var2, var3, this.getGuiAlpha());
      this.renderGui();
      ThemeWaveRenderer.INSTANCE.renderFrame();
      this.renderSearchOverlayTopmost();
      this.renderBindOverlay();
      this.renderProfileOverlay();
      this.renderEntranceFocus();
      CursorType var6 = this.getResizeCursor();
      if (var6 != null) {
         var1.requestCursor(var6);
      }
   }

   private void drawSearchTitle(float var1, float var2, int var3, float var4) {
      if (!(var4 <= 0.001F)) {
         String var5 = Localization.translate(Щу西) + "  " + var3;
         GuiRenderContext.drawText(
            SdfFonts.medium(),
            var5,
            var1 + 35.0F,
            var2 + 12.0F,
            12,
            ColorUtils.withOpacity(
               WindowThemePalette.getColor(ThemeColorRole.ACTIVE_TEXT), WindowThemePalette.getAlpha(ThemeColorRole.ACTIVE_TEXT) / 255.0F * var4
            )
         );
      }
   }

   private float getModuleEntrancePhase(int var1) {
      double var2 = (double)(System.nanoTime() - this.field_42e__long) / 1.0E9 - (double)var1 * 0.045;
      return (float)Math.clamp(var2 / 0.32, 0.0, 1.0);
   }

   private float getSearchPanelX() {
      return this.西 + (this.弟 - this.getSearchExpandedWidth()) * 0.5F;
   }

   private void renderSearchOverlayTopmost() {
      float var1 = Math.clamp(this.х.getValue(), 0.0F, 1.0F);
      if (this.в && !(var1 <= 0.001F)) {
         float var2 = this.西;
         float var3 = this.К;
         float var4 = GuiRenderContext.getOpacity();
         this.西 = this.ц;
         this.К = this.ЕЕ;
         this.applyGuiTransform(this.ЕЗ);
         GuiRenderContext.setOpacity(255.0F * this.ЕН);
         this.renderSearchDropdown(var1);
         GuiRenderContext.setOpacity(var4);
         this.undoGuiTransform(this.ЕЗ);
         this.西 = var2;
         this.К = var3;
      }
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (this.field_4f__int != 0) {
         return true;
      } else if (this.profilePanel.isOpen()) {
         return true;
      } else {
         Vector2f var9 = this.toGuiPosition(var1, var3);
         if (this.isPlayerVisualsView()
            && ScreenProjection.containsPoint(
               (double)var9.x,
               (double)var9.y,
               (double)this.visualPreviewLeft(),
               (double)this.getModuleViewportY(),
               (double)this.visualPreviewWidth(),
               (double)this.getModuleViewportHeight()
            )) {
            if (var7 != 0.0) {
               this.stepVisualTarget(var7 > 0.0 ? -1 : 1);
            }

            return true;
         } else if (this.entityEspEditor.isOpen()) {
            return this.entityEspEditor.mouseScrolled((double)var9.x, (double)var9.y, var7);
         } else if (!this.щ && this.moduleCategory == ModuleCategory.SCRIPTS && this.field_417__EQgzB6CLiyd1tEIV_rzlgjx.method_37(var9.x, var9.y, var7)) {
            return true;
         } else if (this.isCosmeticsView()) {
            if (this.cosmeticsPanel.mouseScrolled(var9.x, var9.y, var7)) {
               return true;
            } else {
               if (this.cosmeticsPanel.isViewportHovered(var9.x, var9.y)) {
                  float var16 = this.б;
                  this.б = Math.clamp(this.б + (float)var7 * 42.0F, this.getMinScroll(), 0.0F);
                  if (var16 != this.б) {
                     ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.SCROLL);
                  }
               }

               return true;
            }
         } else if (this.isSearchDropdownVisible()
            && ScreenProjection.containsPoint(
               (double)var9.x,
               (double)var9.y,
               (double)this.getSearchPanelX(),
               (double)this.getSearchPanelY(),
               (double)this.getSearchExpandedWidth(),
               (double)this.getSearchDropdownHeight()
            )) {
            float var15 = this.I;
            this.I = Math.clamp(this.I - (float)var7 * 32.0F * 2.0F, 0.0F, this.getSearchMaxScroll());
            if (var15 != this.I) {
               ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.SCROLL);
            }

            return true;
         } else {
            this.field_417__C_5Yi4lGrqLYRfPMu8_15x26ao = null;

            for (ModuleCard var11 : this.field_417__ArrayList_3992yf) {
               if (this.visibleInCurrentView(var11) && var11.mouseScrolled(var9.x, var9.y, var7)) {
                  return true;
               }
            }

            this.closeSettingPopups();

            for (ModuleBindingPopup var17 : this.field_417__CopyOnWriteArrayList_giui9w) {
               var17.close();
            }

            if (!this.щ && this.moduleCategory == ModuleCategory.AUTOBUY && this.field_417__rwythvCZ5QWeZTuL_1e63swm.р(var9.x, var9.y, (float)var7)) {
               return true;
            } else if (this.moduleCategory == ModuleCategory.THEMES && this.themeEditor.method_39(var9.x, var9.y, var7)) {
               return true;
            } else if (ScreenProjection.containsPoint(
               (double)var9.x,
               (double)var9.y,
               (double)this.getModuleViewportX(),
               (double)(this.К + 54.0F),
               (double)this.getModuleViewportWidth(),
               (double)this.getModuleViewportHeight()
            )) {
               this.Э = System.nanoTime();
               float var14 = this.getMinScroll();
               float var18 = this.б;
               float var12 = this.б + (float)var7 * 42.0F;
               this.б = Math.clamp(var12, var14, 0.0F);
               if (var18 != this.б) {
                  ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.SCROLL);
               }

               if (this.б == 0.0F && this.У > 0.0F) {
                  this.У = 0.0F;
               }

               if (this.б == var14 && this.У < var14) {
                  this.У = var14;
               }

               return true;
            } else {
               return super.mouseScrolled(var1, var3, var5, var7);
            }
         }
      }
   }

   @Override
   public float getLayoutContentAlpha(int var1) {
      return 1.0F - 0.28F * (float)Math.sin(Math.PI * (double)this.getLayoutReveal(var1));
   }

   public void collapseModules() {
      this.closeSettingPopups();
      this.clearFocusedModule();
      this.field_429__C_5Yi4lGrqLYRfPMu8_15x26ao = null;
      this.л.reset(0.0F);

      for (ModuleCard var2 : this.field_417__ArrayList_3992yf) {
         var2.Ч0();
      }

      this.field_41d__EnumMap_xyhovv.clear();
      field_417__EnumMap_xyhovv.clear();
      this.resetGuiScroll();
   }

   private float getSearchPanelY() {
      return this.К + (this.О - this.getSearchDropdownHeight()) * 0.5F;
   }

   private float categoryButtonWidth() {
      return this.getSidebarWidth() - 26.0F;
   }

   public boolean isPauseScreen() {
      return false;
   }

   public float getInterfaceScale() {
      if (this.field_4f__int != 0) {
         return this.field_31;
      } else {
         float var1 = Math.min(
            ((float)MC.getWindow().getScreenWidth() - 32.0F) / this.totalGuiWidth(),
            ((float)MC.getWindow().getScreenHeight() - 32.0F) / (this.О + (this.moduleCategory == ModuleCategory.COSMETICS ? 0.0F : 84.0F))
         );
         return Math.max(0.1F, Math.min(ClickGuiConfig.getScale(), var1));
      }
   }

   private float getSearchWidth() {
      return 28.0F + 218.0F * Math.clamp(this.field_441__TimedAnimation_1vb7k8n.getValue(), 0.0F, 1.0F);
   }

   private void renderFavoritesButton() {
      this.з.update(this.щ ? 1.0F : 0.0F);
      float var1 = this.favoritesButtonX();
      float var2 = this.navigationY() + 2.0F;
      float var3 = this.з.getValue();
      int var4 = ColorUtils.lerpRgbaVector(ColorUtils.packArgb(186, 190, 200, 255.0), ColorUtils.packArgb(255, 210, 64, 255.0), var3);
      GuiRenderContext.drawStar(var1 + 15.0F, var2 + 14.0F, 5.0F, var4);
   }

   private float renderModuleCards(List<ModuleCard> var1, boolean var2, float var3) {
      float[] var4 = new float[]{0.0F, 0.0F};
      float var5 = (this.弟 - this.getSidebarWidth() - 28.0F) * 0.5F;
      float var6 = MC.getDeltaTracker().getGameTimeDeltaPartialTick(true);
      int var7 = 0;

      for (int var8 = 0; var8 < var1.size(); var8++) {
         ModuleCard var9 = var1.get(var8);
         int var10 = this.isPlayerVisualsView() ? 0 : var8 % 2;
         var9.Жы(false);
         var9.setWidth(var5);
         if (var2) {
            var9.Ч8();
         } else {
            var9.Жж(var6);
         }

         float var11 = this.К + 54.0F + var3 + var4[var10];
         boolean var12 = var11 + var9.getHeight() > this.К + 54.0F && var11 < this.К + 54.0F + this.getModuleViewportHeight();
         float var13 = !var2 && var12 ? this.getModuleEntrancePhase(var7++) : 1.0F;
         float var14 = (float)DoubleEasings.CUBIC_OUT.к((double)var13);
         var9.setX(this.西 + this.getSidebarWidth() + 9.0F + (float)var10 * (var5 + 10.0F) + (float)(var10 == 0 ? -4 : 4) * (1.0F - var14));
         var9.setY(var11 + 5.0F * (1.0F - var14));
         float var15 = GuiRenderContext.getOpacity();
         boolean var16 = !var2
            && (
               var9 == this.field_429__C_5Yi4lGrqLYRfPMu8_15x26ao && this.л.getValue() > 0.001F
                  || !this.field_42e__boolean && this.field_429__C_5Yi4lGrqLYRfPMu8_15x26ao != null && var9 != this.field_429__C_5Yi4lGrqLYRfPMu8_15x26ao
            );

         try {
            GuiRenderContext.setOpacity(var16 ? 0.0F : var15 * var14 * (var2 ? 1.0F : this.getLayoutContentAlpha(var8)));
            var9.render(var2 ? -Float.MAX_VALUE : this.В, var2 ? -Float.MAX_VALUE : this.Ь, var6);
         } finally {
            GuiRenderContext.setOpacity(var15);
         }

         var4[var10] += var9.getHeight() + 10.0F;
      }

      return Math.max(0.0F, Math.max(var4[0], var4[1]) - 10.0F);
   }

   private void restoreCategoryScroll() {
      float var1 = this.field_41d__EnumMap_xyhovv.getOrDefault(this.moduleCategory, Float.valueOf(0.0F));
      this.У = var1;
      this.б = var1;
      this.field_41b__boolean = false;
   }

   public CursorType getResizeCursor() {
      if (MC.screen != this) {
         return null;
      } else {
         int var1 = this.field_4f__int != 0 ? this.field_4f__int : this.resizeEdgesAt(this.В, this.Ь);

         return switch (var1) {
            case 1, 2 -> CursorTypes.RESIZE_EW;
            default -> null;
            case 4, 8 -> CursorTypes.RESIZE_NS;
            case 5, 10 -> ModuleBrowserScreen.ResizeCursors.З;
            case 6, 9 -> ModuleBrowserScreen.ResizeCursors.Н;
         };
      }
   }

   private void drawCategoryButton(float var1, float var2, float var3, float var4, float var5, float var6) {
      if (!(var6 <= 0.001F)) {
         GuiRenderContext.drawRoundedRect(
            var1,
            var2,
            var3,
            var4,
            var5,
            ColorUtils.withOpacity(WindowThemePalette.getColor(ThemeColorRole.SELECTED), WindowThemePalette.getAlpha(ThemeColorRole.SELECTED) / 255.0F * var6)
         );
      }
   }

   private float visualPreviewWidth() {
      return this.弟 - (this.visualPreviewLeft() - this.西) - 12.0F;
   }

   private void renderCategorySidebar() {
      this.Ш.update(this.ж ? 1.0F : 0.0F);
      float var1 = this.getSidebarWidth();
      float var2 = this.getSidebarLabelAlpha();
      this.renderShinyBrand();
      float var3 = GuiRenderContext.getOpacity();
      GuiRenderContext.setOpacity(var3 * var2);
      GuiRenderContext.drawText(SdfFonts.medium(), Щ_к, this.西 + 13.0F, this.К + 112.0F, 13, WindowThemePalette.getColor(ThemeColorRole.SUR_TEXT));
      GuiRenderContext.drawText(
         SdfFonts.medium(), Щ_Х, this.西 + 13.0F, this.К + this.sidebarOffset(214.0F), 13, WindowThemePalette.getColor(ThemeColorRole.SUR_TEXT)
      );
      GuiRenderContext.drawText(
         SdfFonts.medium(),
         Щ__,
         this.西 + 13.0F,
         this.К + this.sidebarOffset(318.0F + this.visualSubmenuHeight()),
         13,
         WindowThemePalette.getColor(ThemeColorRole.SUR_TEXT)
      );
      GuiRenderContext.setOpacity(var3);
      GuiRenderContext.drawRoundedRect(this.西 + 16.0F, this.К + 99.0F, var1 - 32.0F, 1.0F, 0.0F, WindowThemePalette.getDividerColor());

      for (ModuleCategory var7 : ModuleCategory.values()) {
         if (var7 != ModuleCategory.COSMETICS) {
            float var8 = this.categoryButtonY(var7);
            float var9 = this.field_424__boolean ? (float)(var7 == this.moduleCategory ? 1 : 0) : var7.getSelectionAnimation().getValue();
            boolean var10 = ScreenProjection.containsPoint(
               (double)this.В, (double)this.Ь, (double)(this.西 + 13.0F), (double)var8, (double)(var1 - 26.0F), (double)(28.0F * this.sidebarScale())
            );
            float var11 = this.field_424__boolean ? 0.0F : this.controlHover("category:" + var7.name(), var10);
            GuiRenderContext.drawRoundedRect(
               this.西 + 13.0F,
               var8,
               var1 - 26.0F,
               28.0F * this.sidebarScale(),
               10.0F,
               ColorUtils.withOpacity(WindowThemePalette.getColor(ThemeColorRole.MAIN), var9 + 0.08F * var11 * (1.0F - var9))
            );
            int var12 = ColorUtils.lerpRgbaVector(WindowThemePalette.getColor(ThemeColorRole.SUR_TEXT), WindowThemePalette.getColor(ThemeColorRole.TEXT), var9);
            GuiRenderContext.drawText(SdfFonts.icons(), categoryIcon(var7), this.西 + 22.0F, var8 + 7.0F, 13, var12);
            GuiRenderContext.pushScissor(this.西 + 44.0F, var8, Math.max(0.0F, var1 - 54.0F), 28.0F);
            GuiRenderContext.setOpacity(var3 * var2);
            GuiRenderContext.drawText(SdfFonts.medium(), this.categoryTitle(var7), this.西 + 44.0F, var8 + 7.0F, 13, var12);
            GuiRenderContext.setOpacity(var3);
            GuiRenderContext.popScissor();
         }
      }

      float var13 = this.Ш.getValue();
      if (var13 > 0.01F) {
         float var14 = GuiRenderContext.getOpacity();
         GuiRenderContext.pushScissor(this.西 + 13.0F, this.К + this.sidebarOffset(270.0F), var1 - 26.0F, this.visualSubmenuHeight() * this.sidebarScale());
         GuiRenderContext.setOpacity(var14 * var13);

         for (int var15 = 0; var15 < 2; var15++) {
            float var16 = this.К + this.sidebarOffset((float)(270 + var15 * 28));
            boolean var17 = this.moduleCategory == ModuleCategory.RENDER
               && !this.щ
               && this.field_417__Boolean_to8alw != null
               && this.field_417__Boolean_to8alw == (var15 == 1);
            int var18 = WindowThemePalette.getColor(var17 ? ThemeColorRole.TEXT : ThemeColorRole.SUR_TEXT);
            GuiRenderContext.drawText(SdfFonts.icons(), var15 == 0 ? Щ0А : Щ0г, this.西 + 25.0F, var16 + 6.0F, 13, var18);
            if (!this.isSidebarCompact()) {
               GuiRenderContext.drawText(SdfFonts.medium(), var15 == 0 ? Щ0Й : Щ0Ф, this.西 + 45.0F, var16 + 6.0F, 13, var18);
            }
         }

         GuiRenderContext.setOpacity(var14);
         GuiRenderContext.popScissor();
      }
   }

   private float playerModulesWidth() {
      return (this.弟 - this.getSidebarWidth() - 28.0F) * 0.5F;
   }

   @Override
   public float getGuiWidth() {
      return this.弟;
   }

   public boolean areSettingsPinned() {
      return !ClickGuiConfig.areModulesCollapsed();
   }

   private boolean beginResize(float var1, float var2, double var3, double var5) {
      int var7 = this.resizeEdgesAt(var1, var2);
      if (var7 == 0) {
         return false;
      } else {
         this.closeSettingPopups();
         this.clearFocusedModule();
         this.closeSearch();
         this.field_41b__boolean = false;
         Vector2f var8 = ScreenProjection.guiToPixels(var3, var5);
         this.к = var8.x;
         this.field_33 = var8.y;
         this.衣 = this.弟;
         this.Х = this.О;
         this.field_31 = this.getInterfaceScale();
         this.н = (float)Math.floor(
            (double)Math.max(
               720.0F, Math.min(1910.0F, ((float)MC.getWindow().getScreenWidth() - 32.0F) / ClickGuiConfig.getScale() - (this.totalGuiWidth() - this.弟))
            )
         );
         this.field_5f = (float)Math.floor(
            (double)Math.max(504.0F, Math.min(1200.0F, ((float)MC.getWindow().getScreenHeight() - 32.0F) / ClickGuiConfig.getScale()))
         );
         this.field_4f__int = var7;
         return true;
      }
   }

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      return this.mouseClickedOriginalCompat(new sg.ec.compat.MouseButtonEvent(mouseX, mouseY, new sg.ec.compat.MouseButtonInfo(button, 0), 1, 0), false);
   }

   public boolean mouseClickedOriginalCompat(MouseButtonEvent var1, boolean var2) {
      Vector2f var3 = this.toGuiPosition(var1.x(), var1.y());
      if (this.moduleCategory == ModuleCategory.COSMETICS
         && var1.button() == 0
         && ScreenProjection.containsPoint((double)var3.x, (double)var3.y, (double)(this.西 + this.弟 - 40.0F), (double)(this.К + 8.0F), 28.0, 28.0)) {
         this.selectCategory(ModuleCategory.COMBAT);
         this.resetGuiScroll();
         return true;
      } else {
         if (var1.button() == 0) {
            if (ScreenProjection.containsPoint(
               (double)var3.x, (double)var3.y, (double)(this.西 + this.弟 * 0.5F + 14.0F), (double)(this.navigationY() + 2.0F), 28.0, 28.0
            )) {
               this.closeSettingPopups();
               this.closeSearch();
               this.clearFocusedModule();
               this.profilePanel.toggle();
               return true;
            }

            if (ScreenProjection.containsPoint(
               (double)var3.x, (double)var3.y, (double)(this.西 + this.弟 * 0.5F - 42.0F), (double)(this.navigationY() + 2.0F), 28.0, 28.0
            )) {
               this.entityEspEditor.close();
               this.щ = false;
               this.selectCategory(ModuleCategory.COMBAT);
               return true;
            }

            if (this.isFavoritesButtonHovered(var3.x, var3.y) && (this.moduleCategory != ModuleCategory.THEMES || !this.themeEditor.Ук())) {
               this.щ = !this.щ;
               this.field_422__boolean = false;
               this.clearFocusedModule();
               this.restoreCategoryScroll();
               this.field_42e__long = System.nanoTime();
               return true;
            }

            if (ScreenProjection.containsPoint((double)var3.x, (double)var3.y, (double)(this.西 + this.弟 - 40.0F), (double)(this.К + 8.0F), 28.0, 28.0)) {
               this.entityEspEditor.close();
               this.closeSearch();
               this.closeSettingPopups();
               this.clearFocusedModule();
               this.profilePanel.close();
               this.щ = false;
               this.selectCategory(ModuleCategory.COSMETICS);
               this.resetGuiScroll();
               return true;
            }

            if (!this.field_422__boolean
               && this.т.isEmpty()
               && this.field_441__TimedAnimation_1vb7k8n.getValue() < 0.1F
               && ScreenProjection.containsPoint((double)var3.x, (double)var3.y, (double)(this.西 + this.弟 - 186.0F), (double)(this.К + 8.0F), 106.0, 28.0)) {
               ClickGuiConfig.setEnglish(!ClickGuiConfig.isEnglish());
               DimasikClient.getInstance().getManagers().getModules().getClickGui().applyLanguage();
               DimasikClient.getInstance().getManagers().getConfigs().getModules().save();
               return true;
            }
         }

         if (var1.button() == 0 && this.profilePanel.isProfileHovered(var3.x, var3.y)) {
            this.clearFocusedModule();
            this.closeSearch();
            this.closeSettingPopups();
            this.field_41b__boolean = false;
            this.themeEditor.ку(false);
            this.themeEditor.к5(false);
            this.profilePanel.toggle();
            return true;
         } else if (var1.button() == 0
            && (this.moduleCategory == ModuleCategory.COSMETICS || this.profilePanel.isVisible())
            && ScreenProjection.containsPoint(
               (double)var3.x, (double)var3.y, (double)this.searchX(), (double)(this.К + 8.0F), (double)this.getSearchWidth(), 28.0
            )) {
            this.profilePanel.close();
            if (this.isCosmeticsView()) {
               this.selectCategory(ModuleCategory.COMBAT);
               this.resetGuiScroll();
            }

            this.closeSettingPopups();
            this.clearFocusedModule();
            this.field_422__boolean = true;
            this.field_427__boolean = false;
            return true;
         } else if (this.profilePanel.mouseClicked(var3.x, var3.y, var1.button())) {
            return true;
         } else if (this.isPlayerVisualsView()
            && var3.x > this.getModuleViewportX() + this.getModuleViewportWidth()
            && ScreenProjection.containsPoint(
               (double)var3.x,
               (double)var3.y,
               (double)(this.西 + this.getSidebarWidth()),
               (double)this.getModuleViewportY(),
               (double)(this.弟 - this.getSidebarWidth()),
               (double)this.getModuleViewportHeight()
            )) {
            float var12 = this.visualPreviewLeft();
            float var20 = this.getModuleViewportY();
            float var31 = this.visualPreviewWidth();
            if (var1.button() == 0) {
               if (ScreenProjection.containsPoint(
                  (double)var3.x, (double)var3.y, (double)this.visualButtonX(), (double)(var20 + 4.0F), (double)this.visualButtonWidth(), 28.0
               )) {
                  this.stepVisualTarget(var3.x < var12 + var31 * 0.5F ? -1 : 1);
               } else if (ScreenProjection.containsPoint(
                  (double)var3.x,
                  (double)var3.y,
                  (double)this.visualButtonX(),
                  (double)(var20 + this.getModuleViewportHeight() - 36.0F),
                  (double)this.visualButtonWidth(),
                  28.0
               )) {
                  this.closeSettingPopups();
                  this.selectedVisualSettings().resetToDefaults();

                  for (ModuleCard var42 : this.field_417__ArrayList_3992yf) {
                     var42.Чй();
                  }

                  this.resetGuiScroll();
               } else if (var3.x < var12 + var31 * 0.22F) {
                  this.stepVisualTarget(-1);
               } else if (var3.x > var12 + var31 * 0.78F) {
                  this.stepVisualTarget(1);
               }
            }

            if (var1.button() == 1) {
               this.entityEspPreview.startPreviewDrag(var3.x);
            }

            return true;
         } else if (var1.button() == 0 && this.beginResize(var3.x, var3.y, var1.x(), var1.y())) {
            return true;
         } else if (this.entityEspEditor.isOpen()) {
            this.field_41b__boolean = false;
            if (var1.button() == 0) {
               for (ModuleCategory var36 : ModuleCategory.values()) {
                  float var41 = this.categoryButtonY(var36);
                  if (!Float.isNaN(var41)
                     && ScreenProjection.containsPoint(
                        (double)var3.x,
                        (double)var3.y,
                        (double)(this.西 + 13.0F),
                        (double)var41,
                        (double)this.categoryButtonWidth(),
                        (double)(28.0F * this.sidebarScale())
                     )) {
                     this.entityEspEditor.close();
                     this.selectCategory(var36);
                     return true;
                  }
               }
            }

            return this.entityEspEditor.mouseClicked((double)var3.x, (double)var3.y, var1.button());
         } else if (this.isCosmeticsView()) {
            return this.cosmeticsPanel.mouseClicked(var3.x, var3.y, var1.button()) ? true : super.mouseClicked(var1.x(), var1.y(), var1.button());
         } else {
            boolean var4 = this.moduleCategory == ModuleCategory.THEMES && this.themeEditor.Ук();
            if (!var4 && this.isSearchDropdownVisible()) {
               float var5 = this.getSearchDropdownHeight();
               if (ScreenProjection.containsPoint(
                  (double)var3.x,
                  (double)var3.y,
                  (double)this.getSearchPanelX(),
                  (double)this.getSearchPanelY(),
                  (double)this.getSearchExpandedWidth(),
                  (double)var5
               )) {
                  if (var1.button() == 0) {
                     int var29 = this.getSearchResultIndex(var3.y);
                     if (var29 >= 0 && var29 < this.field_429__ArrayList_3992yf.size()) {
                        this.activateSearchResult(this.field_429__ArrayList_3992yf.get(var29));
                     }
                  }

                  return true;
               }

               if (var1.button() == 0) {
                  this.field_422__boolean = false;
                  this.field_427__boolean = false;
                  return true;
               }
            }

            if (!var4
               && var1.button() == 0
               && ScreenProjection.containsPoint(
                  (double)var3.x, (double)var3.y, (double)this.searchX(), (double)(this.К + 8.0F), (double)this.getSearchWidth(), 28.0
               )) {
               this.closeSettingPopups();

               for (ModuleBindingPopup var28 : this.field_417__CopyOnWriteArrayList_giui9w) {
                  var28.close();
               }

               this.clearFocusedModule();
               if (!this.щ && this.moduleCategory == ModuleCategory.SCRIPTS) {
                  this.field_417__EQgzB6CLiyd1tEIV_rzlgjx.Фн();
               }

               this.field_422__boolean = true;
               this.field_427__boolean = false;
               return true;
            } else {
               if (!var4) {
                  for (int var13 = this.field_417__CopyOnWriteArrayList_giui9w.size() - 1; var13 >= 0; var13--) {
                     ModuleBindingPopup var6 = this.field_417__CopyOnWriteArrayList_giui9w.get(var13);
                     if (ScreenProjection.containsPoint(
                        (double)var3.x, (double)var3.y, (double)var6.getX(), (double)var6.getY(), (double)var6.getWidth(), (double)var6.getHeight()
                     )) {
                        var6.mouseClicked(var3.x, var3.y, var1.button());
                        return true;
                     }
                  }
               }

               for (ModuleCard var21 : this.field_417__ArrayList_3992yf) {
                  if (this.visibleInCurrentView(var21) && var21.handleSettingsClick(var3.x, var3.y, var1.button())) {
                     this.field_41b__boolean = false;
                     return true;
                  }
               }

               if (!this.isPlayerVisualsView() && var1.button() == 0 && this.д > this.getModuleViewportHeight() && this.isScrollbarHovered(var3.x, var3.y)) {
                  this.beginScrollbarDragging(var3.y);
                  return true;
               } else {
                  if (this.moduleCategory != ModuleCategory.COSMETICS && var1.button() != 2) {
                     for (ModuleBindingPopup var22 : this.field_417__CopyOnWriteArrayList_giui9w) {
                        var22.close();
                     }
                  }

                  if (!ScreenProjection.containsPoint((double)var3.x, (double)var3.y, (double)this.西, (double)this.К, (double)this.弟, (double)this.О)) {
                     HudLayout var16 = DimasikClient.getInstance().getManagers().getHudLayout();
                     Vector2f var23 = ScreenProjection.guiToPixels(var1.x(), var1.y());
                     if (var16 != null && (var16.ь(var23.x, var23.y, var1.button()) || var16.я(var23.x, var23.y, var1.button()))) {
                        return true;
                     }
                  }

                  if (var1.button() == 0) {
                     this.field_422__boolean = false;
                     this.field_427__boolean = false;
                  }

                  boolean var17 = this.isModuleViewportHovered(var3.x, var3.y);
                  if (var17) {
                     for (ModuleCard var7 : this.field_417__ArrayList_3992yf) {
                        if (this.visibleInCurrentView(var7) && var7.handleSettingsClick(var3.x, var3.y, var1.button())) {
                           return true;
                        }
                     }
                  }

                  if (this.field_41d__C_5Yi4lGrqLYRfPMu8_15x26ao != null
                     && !ScreenProjection.containsPoint(
                        (double)var3.x,
                        (double)var3.y,
                        (double)(this.field_41d__C_5Yi4lGrqLYRfPMu8_15x26ao.getX() - 4.0F),
                        (double)(this.field_41d__C_5Yi4lGrqLYRfPMu8_15x26ao.getY() - 4.0F),
                        (double)(this.field_41d__C_5Yi4lGrqLYRfPMu8_15x26ao.getWidth() + 8.0F),
                        (double)(this.field_41d__C_5Yi4lGrqLYRfPMu8_15x26ao.getHeight() + 8.0F)
                     )) {
                     this.clearFocusedModule();
                     return true;
                  } else {
                     if (var1.button() == 0 && this.ж) {
                        for (int var25 = 0; var25 < 2; var25++) {
                           float var32 = this.К + this.sidebarOffset((float)(270 + var25 * 28));
                           if (var3.y < this.К + this.sidebarOffset(270.0F + this.visualSubmenuHeight())
                              && ScreenProjection.containsPoint(
                                 (double)var3.x,
                                 (double)var3.y,
                                 (double)(this.西 + 23.0F),
                                 (double)var32,
                                 (double)(this.getSidebarWidth() - 36.0F),
                                 (double)(26.0F * this.sidebarScale())
                              )) {
                              this.closeSettingPopups();
                              this.clearFocusedModule();
                              this.щ = false;
                              this.selectCategory(ModuleCategory.RENDER);
                              this.field_417__Boolean_to8alw = var25 == 1;

                              for (ModuleCard var9 : this.field_417__ArrayList_3992yf) {
                                 var9.Ч0();
                              }

                              this.resetGuiScroll();
                              this.field_417__C_5Yi4lGrqLYRfPMu8_15x26ao = null;
                              this.closeSearch();
                              this.field_42e__long = System.nanoTime();
                              return true;
                           }
                        }
                     }

                     for (ModuleCategory var43 : ModuleCategory.values()) {
                        float var10 = this.categoryButtonY(var43);
                        if (!Float.isNaN(var10)
                           && ScreenProjection.containsPoint(
                              (double)var3.x,
                              (double)var3.y,
                              (double)(this.西 + 13.0F),
                              (double)var10,
                              (double)this.categoryButtonWidth(),
                              (double)(28.0F * this.sidebarScale())
                           )) {
                           if (var43 == ModuleCategory.RENDER && var1.button() == 0) {
                              this.ж = !this.ж;
                           }

                           this.selectCategory(var43);
                           break;
                        }
                     }

                     if (!this.щ && this.moduleCategory == ModuleCategory.AUTOBUY && this.field_417__rwythvCZ5QWeZTuL_1e63swm.必(var3.x, var3.y, var1.button())) {
                        return true;
                     } else if (!this.щ
                        && this.moduleCategory == ModuleCategory.SCRIPTS
                        && this.field_417__EQgzB6CLiyd1tEIV_rzlgjx.method_36(var3.x, var3.y, var1.button())) {
                        return true;
                     } else if (!this.щ && this.moduleCategory == ModuleCategory.THEMES && this.themeEditor.л(var3.x, var3.y, var1.button())) {
                        return true;
                     } else {
                        boolean var27 = false;
                        if (var17) {
                           for (ModuleCard var39 : this.field_417__ArrayList_3992yf) {
                              if (this.visibleInCurrentView(var39) && var39.handleSettingsClick(var3.x, var3.y, var1.button())) {
                                 var27 = true;
                                 break;
                              }
                           }
                        }

                        if (!var27 && var17) {
                           for (ModuleCard var40 : this.field_417__ArrayList_3992yf) {
                              if (this.visibleInCurrentView(var40)) {
                                 var40.mouseClicked(var3.x, var3.y, var1.button());
                              }
                           }
                        }

                        return true;
                     }
                  }
               }
            }
         }
      }
   }

   private float renderModuleView(List<ModuleCard> var1, boolean var2, float var3) {
      return ClickGuiConfig.getModuleView() == ClickGuiConfig.ModuleViewMode.CARDS
         ? this.renderModuleCards(var1, var2, var3)
         : this.renderModuleGroups(var1, var2, var3);
   }

   private float getAnimatedGuiScale() {
      float var1 = 1.0F - this.getGuiAlpha();
      return this.getInterfaceScale() * (1.0F - 0.09F * var1 * var1);
   }

   private void renderShinyBrand() {
      float var1 = (float)(System.nanoTime() % 2000000000L) / 2.0E9F;
      float var2 = 0.5F - 0.5F * (float)Math.cos(Math.PI * (double)var1);
      int var3 = WindowThemePalette.getColor(ThemeColorRole.MAIN);
      int var4 = ColorUtils.lerpRgbaVector(var3, -1, 0.35F);
      int var5 = WindowThemePalette.getColor(ThemeColorRole.SUR_TEXT);
      float var6 = GuiRenderContext.getTextCenteredY(SdfFonts.medium(), Щ_Т, this.К + 23.5F, 15.0F);
      float var7 = GuiRenderContext.getTextCenteredY(SdfFonts.medium(), Щ_ж, this.К + 24.5F, 10.0F);
      float var8 = 63.0F + GuiRenderContext.getTextWidth(SdfFonts.medium(), Щ_о, 10);
      GuiRenderContext.drawShinyText(SdfFonts.medium(), Щ_Ъ, this.西 + 15.0F, var6, 15.0F, var3, var4, var2, this.西 + 15.0F, var6, var8, 15.0F);
      GuiRenderContext.drawShinyText(
         SdfFonts.medium(), Щ_я, this.西 + 76.0F, var7, 10.0F, var5, ColorUtils.lerpRgbaVector(var5, -1, 0.35F), var2, this.西 + 15.0F, var6, var8, 15.0F
      );
   }

   private String categoryTitle(ModuleCategory var1) {
      return switch (var1) {
         case COMBAT -> Щ_Р;
         case MOVEMENT -> Щ_з;
         case RENDER -> Щ_р;
         case MISC -> Щ_Г;
         case AUTOBUY -> Щ_т;
         case COSMETICS -> Щ_А;
         case THEMES -> Щ_г;
         case SCRIPTS -> Щ_Ж;
      };
   }

   private boolean isSearchDropdownVisible() {
      return (this.щ || this.moduleCategory != ModuleCategory.SCRIPTS) && this.field_422__boolean && !this.т.isBlank();
   }

   public boolean isSearchOverlayVisible() {
      return this.isSearchDropdownVisible() || this.х.getValue() > 0.001F;
   }

   @Override
   public float getModuleViewportX() {
      return this.西 + this.getSidebarWidth() + 2.0F;
   }

   @Override
   public float getGuiAlpha() {
      return Math.clamp(this.smoothAnimation.getEasedValue(), 0.0F, 1.0F);
   }

   private void renderDepartingSearchResults(float var1, float var2, float var3, float var4, float var5) {
      float var6 = Math.clamp(this.必.getValue(), 0.0F, 1.0F);
      float var7 = Math.clamp(var4 * (1.0F - var5), 0.0F, 1.0F);
      if (!(var7 <= 0.001F)) {
         if (this.field_430__ArrayList_3992yf.isEmpty()) {
            if (this.field_4f__boolean) {
               float var11 = var7 * var6;
               GuiRenderContext.drawText(
                  SdfFonts.medium(),
                  Localization.translate(ЩуЬ),
                  var1 + 14.0F - 8.0F * var5,
                  var3 + 13.0F + (1.0F - var6) * 4.0F,
                  12,
                  ColorUtils.withOpacity(
                     WindowThemePalette.getColor(ThemeColorRole.DEACTIVE_TEXT), WindowThemePalette.getAlpha(ThemeColorRole.DEACTIVE_TEXT) / 255.0F * var11
                  )
               );
            }
         } else {
            for (ModuleBrowserScreen.SearchSelection var9 : this.field_430__ArrayList_3992yf) {
               float var10 = var3 + (float)var9.index() * 32.0F - this.у;
               if (!(var10 + 32.0F < var3) && !(var10 > var3 + 224.0F)) {
                  this.drawSearchResultRow(var9.result(), var1 + 10.0F - 8.0F * var5, var10, var2, var7 * var6, false);
               }
            }
         }
      }
   }

   private float getScrollbarThumbHeight() {
      return Math.max(28.0F, this.getModuleViewportHeight() * this.getModuleViewportHeight() / Math.max(1.0F, this.д));
   }

   @Override
   public void resetGuiScroll() {
      this.У = 0.0F;
      this.б = 0.0F;
      this.field_41d__EnumMap_xyhovv.put(this.moduleCategory, 0.0F);
      this.field_41b__boolean = false;
   }

   private void updateCoordinates() {
      this.profilePanel.updateOpenAnimation();
      boolean var1 = this.isExpandedLayout();
      float var2 = this.isSidebarCompact() ? 62.0F : (this.isCosmeticsView() ? 204.0F : 194.0F);
      boolean var3 = ClickGuiConfig.getLayout() == ClickGuiConfig.LayoutMode.CUSTOM && !this.entityEspEditor.isOpen();
      float var4 = 848.0F;
      float var5 = 542.0F;
      if (var3) {
         float var6 = this.guiLeftInset() * (this.moduleCategory == ModuleCategory.COSMETICS ? 2.0F : 1.0F);
         var4 = Math.min(
            ClickGuiConfig.getCustomWidth(),
            (float)Math.floor((double)Math.max(720.0F, ((float)MC.getWindow().getScreenWidth() - 32.0F) / ClickGuiConfig.getScale() - var6))
         );
         var5 = Math.min(
            ClickGuiConfig.getCustomHeight(),
            (float)Math.floor((double)Math.max(504.0F, ((float)MC.getWindow().getScreenHeight() - 32.0F) / ClickGuiConfig.getScale()))
         );
      }

      this.layoutAnimation.update(var4, var5, var2);
      this.弟 = this.layoutAnimation.getWidth();
      this.О = this.layoutAnimation.getHeight();
      this.西 = (float)MC.getWindow().getScreenWidth() / 2.0F - this.totalGuiWidth() / 2.0F + this.guiLeftInset();
      this.К = (float)MC.getWindow().getScreenHeight() / 2.0F - this.О / 2.0F;
   }

   private void renderSearchDropdown(float var1) {
      float var2 = this.getSearchPanelX();
      float var3 = this.getSearchPanelY();
      float var4 = this.getSearchExpandedWidth();
      float var5 = this.getSearchDropdownHeight();
      float var6 = (float)DoubleEasings.CUBIC_OUT.к((double)var1);
      float var7 = 0.9F + 0.1F * var6;
      ScreenProjection.scaleAroundRect(var2, var3, var4, var5, var7);
      float var8 = GuiRenderContext.getOpacity();
      GuiRenderContext.setOpacity(255.0F);
      GuiRenderContext.drawShadow(
         var2,
         var3,
         var4,
         var5,
         24.0F,
         ColorUtils.withOpacity(WindowThemePalette.getColor(ThemeColorRole.SHADOW), WindowThemePalette.getAlpha(ThemeColorRole.SHADOW) / 255.0F * var6)
      );
      int var9 = WindowThemePalette.getColor(ThemeColorRole.BACKGROUND);
      float var10 = this.isSearchDropdownVisible() ? 255.0F : 255.0F * var1;
      GuiRenderContext.drawBlur(var2, var3, var4, var5, 22.0F, 20.0F, ColorUtils.packArgb(255, 255, 255, (double)var10));
      GuiRenderContext.drawRoundedRect(
         var2, var3, var4, var5, 20.0F, ColorUtils.withOpacity(var9, WindowThemePalette.getAlpha(ThemeColorRole.BACKGROUND) / 255.0F * 0.2F * var6)
      );
      GuiRenderContext.drawOutline(
         var2,
         var3,
         var4,
         var5,
         1.0F,
         20.0F,
         ColorUtils.withOpacity(WindowThemePalette.getColor(ThemeColorRole.OUTLINE), WindowThemePalette.getAlpha(ThemeColorRole.OUTLINE) / 255.0F * var6)
      );
      GuiRenderContext.setOpacity(var8);
      GuiRenderContext.drawText(
         SdfFonts.icons(),
         Щуж,
         var2 + 15.0F,
         var3 + 13.0F,
         11,
         ColorUtils.withOpacity(WindowThemePalette.getColor(ThemeColorRole.MAIN), WindowThemePalette.getAlpha(ThemeColorRole.MAIN) / 255.0F * var1)
      );
      float var11 = Math.clamp(this.ф.getValue(), 0.0F, 1.0F);
      float var12 = (float)DoubleEasings.CUBIC_OUT.к((double)var11);
      boolean var13 = !this.field_430__ArrayList_3992yf.isEmpty() || this.field_4f__boolean || !this.field_417__HashSet_rsqvo.isEmpty();
      if (var13 && var12 < 0.999F) {
         this.drawSearchTitle(var2, var3, this.field_422__int, var1 * (1.0F - var12));
         this.drawSearchTitle(var2, var3, this.field_429__ArrayList_3992yf.size(), var1 * var12);
      } else {
         this.drawSearchTitle(var2, var3, this.field_429__ArrayList_3992yf.size(), var1);
      }

      String var14 = "TAB — " + Localization.translate(ЩуЪ);
      float var15 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var14, 10);
      GuiRenderContext.drawText(
         SdfFonts.medium(),
         var14,
         var2 + var4 - var15 - 15.0F,
         var3 + 13.0F,
         10,
         ColorUtils.withOpacity(
            WindowThemePalette.getColor(ThemeColorRole.DEACTIVE_TEXT), WindowThemePalette.getAlpha(ThemeColorRole.DEACTIVE_TEXT) / 255.0F * var1
         )
      );
      GuiRenderContext.drawRoundedRect(
         var2 + 12.0F,
         var3 + 38.0F - 5.0F,
         var4 - 24.0F,
         1.0F,
         0.5F,
         ColorUtils.withOpacity(WindowThemePalette.getColor(ThemeColorRole.LINE), WindowThemePalette.getAlpha(ThemeColorRole.LINE) / 255.0F * var1)
      );
      float var16 = var3 + 38.0F;
      float var17 = var5 - 38.0F - 7.0F;
      GuiRenderContext.setScissor(var2 + 6.0F, var16, var4 - 12.0F, var17);
      if ((!this.field_430__ArrayList_3992yf.isEmpty() || this.field_4f__boolean) && var12 < 0.999F) {
         this.renderDepartingSearchResults(var2, var4, var16, var1, var12);
      }

      this.renderCurrentSearchResults(var2, var4, var16, var1, var11, var13);
      GuiRenderContext.disableScissor();
      float var18 = this.getSearchMaxScroll();
      if (var18 > 0.0F) {
         float var19 = 224.0F;
         float var20 = (float)this.field_429__ArrayList_3992yf.size() * 32.0F;
         float var21 = Math.max(24.0F, var19 * var19 / var20);
         float var22 = var19 - var21;
         float var23 = this.у / var18;
         GuiRenderContext.drawRoundedRect(
            var2 + var4 - 5.0F,
            var16 + var22 * var23,
            2.0F,
            var21,
            1.0F,
            ColorUtils.withOpacity(WindowThemePalette.getColor(ThemeColorRole.SCROLL), WindowThemePalette.getAlpha(ThemeColorRole.SCROLL) / 255.0F * var1)
         );
      }

      ScreenProjection.unscaleAroundRect(var2, var3, var4, var5, var7);
   }

   private float navigationY() {
      return this.К + this.О + 10.0F;
   }

   private boolean isModuleViewportHovered(float var1, float var2) {
      return ScreenProjection.containsPoint(
         (double)var1,
         (double)var2,
         (double)this.getModuleViewportX(),
         (double)(this.К + 54.0F),
         (double)this.getModuleViewportWidth(),
         (double)this.getModuleViewportHeight()
      );
   }

   public EntityEspCategorySettings selectedVisualSettings() {
      return this.visualSettingsFor(this.field_41b__int);
   }

   private void beginScrollbarDragging(float var1) {
      float var2 = this.getScrollbarOverflow();
      if (var2 <= 0.0F) {
         this.field_41b__boolean = false;
      } else {
         float var3 = this.getScrollbarThumbHeight();
         float var4 = this.getModuleViewportHeight() - var3;
         float var5 = -this.У / var2;
         float var6 = this.К + 54.0F + var4 * var5;
         this.field_30 = var1 >= var6 && var1 <= var6 + var3 ? var1 - var6 : var3 / 2.0F;
         this.field_41b__boolean = true;
         this.updateScrollbar(var1);
      }
   }

   private float visualPreviewLeft() {
      return this.getModuleViewportX() + this.playerModulesWidth() + 16.0F;
   }

   private float renderModuleGroups(List<ModuleCard> var1, boolean var2, float var3) {
      List<ModuleBrowserGroups.Group> var4 = ModuleBrowserGroups.groupCards(var1);
      float[] var5 = new float[]{0.0F, 0.0F};
      float[] var6 = new float[]{0.0F, 0.0F};
      float var7 = (this.弟 - this.getSidebarWidth() - 34.0F) * 0.5F;
      float var8 = MC.getDeltaTracker().getGameTimeDeltaPartialTick(true);
      int var9 = 0;
      int var10 = 0;

      for (ModuleBrowserGroups.Group var12 : var4) {
         int var13 = this.isPlayerVisualsView() ? 0 : (var6[0] <= var6[1] ? 0 : 1);
         var6[var13] += (float)(22 + var12.rows().size() * 44 + 24);
         float var14 = this.西 + this.getSidebarWidth() + 9.0F + (float)var13 * (var7 + 16.0F);
         float var15 = this.К + 54.0F + var3 + var5[var13];
         float var16 = var15 + 22.0F;
         float var17 = 0.0F;

         for (ModuleCard var19 : var12.rows()) {
            var19.Жы(true);
            var19.setWidth(var7);
            if (var2) {
               var19.Ч8();
            } else {
               var19.Жж(var8);
            }

            var17 += var19.getHeight();
         }

         boolean var38 = var16 + var17 > this.К + 54.0F && var15 < this.К + 54.0F + this.getModuleViewportHeight();
         float var39 = !var2 && var38 ? this.getModuleEntrancePhase(var9++) : 1.0F;
         float var20 = (float)DoubleEasings.CUBIC_OUT.к((double)var39);
         float var21 = 5.0F * (1.0F - var20);
         var14 += (float)(var13 == 0 ? -4 : 4) * (1.0F - var20);
         var16 += var21;
         float var22 = GuiRenderContext.getOpacity();
         GuiRenderContext.setOpacity(var22 * var20);

         try {
            GuiRenderContext.drawText(
               SdfFonts.medium(),
               var12.title(),
               var14 + 4.0F,
               var15 + var21 + 2.0F,
               13,
               ColorUtils.withOpacity(WindowThemePalette.getColor(ThemeColorRole.SUR_TEXT), 0.75F)
            );
            GuiRenderContext.drawRoundedRect(var14, var16, var7, var17, WindowThemePalette.negativeRadius(40.0F), WindowThemePalette.getTranslucentBackground());
            GuiRenderContext.drawOutline(var14, var16, var7, var17, 1.0F, WindowThemePalette.negativeRadius(40.0F), WindowThemePalette.getOutlineColor());
            float var23 = 0.0F;

            for (int var24 = 0; var24 < var12.rows().size(); var24++) {
               ModuleCard var25 = var12.rows().get(var24);
               var25.setX(var14);
               var25.setY(var16 + var23);
               float var26 = GuiRenderContext.getOpacity();
               boolean var27 = !var2
                  && (
                     var25 == this.field_429__C_5Yi4lGrqLYRfPMu8_15x26ao && this.л.getValue() > 0.001F
                        || !this.field_42e__boolean
                           && this.field_429__C_5Yi4lGrqLYRfPMu8_15x26ao != null
                           && var25 != this.field_429__C_5Yi4lGrqLYRfPMu8_15x26ao
                  );

               try {
                  GuiRenderContext.setOpacity(var27 ? 0.0F : var26 * (var2 ? 1.0F : this.getLayoutContentAlpha(var10)));
                  var25.render(var2 ? -Float.MAX_VALUE : this.В, var2 ? -Float.MAX_VALUE : this.Ь, var8);
               } finally {
                  GuiRenderContext.setOpacity(var26);
               }

               var23 += var25.getHeight();
               if (var24 + 1 < var12.rows().size()) {
                  GuiRenderContext.drawRoundedRect(var14 + 16.0F, var16 + var23 - 0.5F, var7 - 32.0F, 1.0F, 0.5F, WindowThemePalette.getDividerColor());
               }

               var10++;
            }
         } finally {
            GuiRenderContext.setOpacity(var22);
         }

         var5[var13] += 22.0F + var17 + 24.0F;
      }

      return Math.max(0.0F, Math.max(var5[0], var5[1]) - 24.0F);
   }

   private int resizeEdgesAt(float var1, float var2) {
      if (ClickGuiConfig.getLayout() == ClickGuiConfig.LayoutMode.CUSTOM
         && !this.entityEspEditor.isOpen()
         && !(this.profilePanel.getLeftInset() > 1.0F)
         && !(this.getGuiAlpha() < 0.98F)
         && this.field_42e__boolean
         && !(this.layoutAnimation.getProgress() < 1.0F)
         && (this.moduleCategory != ModuleCategory.THEMES || !this.themeEditor.Ук())) {
         if (var1 < this.西 - 6.0F || var1 > this.西 + this.弟 + 6.0F || var2 < this.К - 6.0F || var2 > this.К + this.О + 6.0F) {
            return 0;
         } else if (var1 >= this.西 + this.弟 - 24.0F && var2 >= this.К + this.О - 24.0F) {
            return 10;
         } else {
            byte var3 = 0;
            if (Math.abs(var1 - this.西) <= 6.0F) {
               var3 = (byte)(var3 | 1);
            }

            if (Math.abs(var1 - this.西 - this.弟) <= 6.0F) {
               var3 = (byte)(var3 | 2);
            }

            if (Math.abs(var2 - this.К) <= 6.0F) {
               var3 = (byte)(var3 | 4);
            }

            if (Math.abs(var2 - this.К - this.О) <= 6.0F) {
               var3 = (byte)(var3 | 8);
            }

            return var3;
         }
      } else {
         return 0;
      }
   }

   private int getSearchResultIndex(float var1) {
      float var2 = this.getSearchPanelY() + 38.0F;
      float var3 = var1 - var2 + this.у;
      return var3 < 0.0F ? -1 : (int)(var3 / 32.0F);
   }

   @Override
   public float getGuiHeight() {
      return this.О;
   }

   private void renderAnimatedSearchText(float var1, float var2, int var3) {
      float var4 = Math.clamp(this.П.getValue(), 0.0F, 1.0F);
      if (!(var4 >= 0.999F) && this.field_427__int < this.т.length()) {
         int var5 = Math.min(this.field_427__int, this.т.length());
         String var6 = this.т.substring(0, var5);
         if (!var6.isEmpty()) {
            GuiRenderContext.drawText(SdfFonts.medium(), var6, var1, var2, 12, var3);
         }

         float var7 = var1 + GuiRenderContext.getTextWidth(SdfFonts.medium(), var6, 12);
         int var8 = var5;

         for (int var9 = 0; var8 < this.т.length(); var9++) {
            int var10 = this.т.offsetByCodePoints(var8, 1);
            String var11 = this.т.substring(var8, var10);
            float var12 = Math.min(0.18F, (float)var9 * 0.045F);
            float var13 = Math.clamp((var4 - var12) / Math.max(0.01F, 1.0F - var12), 0.0F, 1.0F);
            float var14 = (float)DoubleEasings.CUBIC_OUT.к((double)var13);
            float var15 = 11.15F + 0.85F * var14;
            float var16 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var11, 12);
            float var17 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var11, var15, 1.0F);
            GuiRenderContext.drawStyledText(
               SdfFonts.medium(),
               var11,
               var7 + (var16 - var17) * 0.5F,
               var2 + (1.0F - var14) * 2.2F,
               var15,
               ColorUtils.withOpacity(var3, (float)ColorUtils.alpha(var3) / 255.0F * var14),
               0.0F,
               0.5F,
               1.0F
            );
            var7 += var16;
            var8 = var10;
         }
      } else {
         GuiRenderContext.drawText(SdfFonts.medium(), this.т, var1, var2, 12, var3);
      }
   }

   @Override
   public float getGuiX() {
      return this.西;
   }

   public void setModuleView(ClickGuiConfig.ModuleViewMode var1) {
      if (var1 != ClickGuiConfig.getModuleView()) {
         this.collapseModules();
         ClickGuiConfig.setModuleView(var1);
         this.field_417__C_5Yi4lGrqLYRfPMu8_15x26ao = null;
         this.field_42e__long = System.nanoTime();
      }
   }

   private boolean isCosmeticsView() {
      return this.moduleCategory == ModuleCategory.COSMETICS && !this.profilePanel.isVisible() && !this.щ;
   }

   private float updateScrollbarVisibility() {
      long var1 = System.nanoTime();
      if (Float.compare(this.И, this.У) != 0 || Float.compare(this.field_39, this.б) != 0 || this.field_41b__boolean || this.isScrollbarHovered(this.В, this.Ь)
         )
       {
         this.Э = var1;
      }

      this.И = this.У;
      this.field_39 = this.б;
      this.Д.update(var1 - this.Э < 900000000L ? 1.0F : 0.0F);
      return Math.clamp(this.Д.getValue(), 0.0F, 1.0F);
   }

   @Override
   public float getModuleViewportWidth() {
      return this.isPlayerVisualsView() ? this.playerModulesWidth() + 8.0F : this.弟 - this.getSidebarWidth() - 2.0F;
   }

   private float getSearchDropdownHeight() {
      return 269.0F;
   }

   protected void extractMenuBackground(GuiGraphics var1, int var2, int var3, int var4, int var5) {
   }

   private static final class ResizeCursors {
      private static final String Нхм = new String("dimasik_resize_nwse");
      private static final String Нхи = new String("dimasik_resize_nesw");
      private static final int Нхю = 221191;
      private static final CursorType З = CursorType.createStandardCursor(221191, Нхм, CursorTypes.RESIZE_ALL);
      private static final int Нхь = 221192;
      private static final CursorType Н = CursorType.createStandardCursor(221192, Нхи, CursorTypes.RESIZE_ALL);
   }

   private static record SearchMatch(ModuleCard component, Setting<?> setting, int score) {
   }

   private static record SearchSelection(ModuleBrowserScreen.SearchMatch result, int index) {
   }

   private static record SettingTarget(ModuleCard component, Setting<?> setting) {
   }
}
