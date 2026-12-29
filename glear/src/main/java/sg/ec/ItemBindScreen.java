package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.EnumMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import sg.ec.compat.CharacterEvent;
import sg.ec.compat.KeyEvent;
import sg.ec.compat.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.joml.Vector2f;

public final class ItemBindScreen extends Screen {
   private static final float ПБ = 820.0F;
   private static final float П西 = 0.0F;
   private static final float ПК = 0.0F;
   private static final float П弟 = 0.0F;
   private static final float ПО = 0.0F;
   private static final float ПВ = 0.0F;
   private static final float ПЬ = 0.0F;
   private static final float ПУ = 0.0F;
   private static final float Пб = 0.0F;
   private static final float ПС = 0.0F;
   private static final float Пд = 0.0F;
   private static final float ПИ = 0.0F;
   private static final float П9 = 0.0F;
   private static final float Пк = 0.0F;
   private static final float П3 = 0.0F;
   private static final float П衣 = 0.0F;
   private static final float ПХ = 0.0F;
   private static final float П1 = 0.0F;
   private static final float Пн = 0.0F;
   private static final float П_ = 0.0F;
   private static final float П0 = 0.0F;
   private static final float Пу = 0.0F;
   private final Screen с;
   private final String ПД;
   private final List<ItemBindScreen.BindEntry> Е弟;
   private final List<ItemBindScreen.BindEntry> ЕО = new ArrayList<>();
   private final Map<ItemBindScreen.BindCategory, ItemStack> Зх = new EnumMap<>(ItemBindScreen.BindCategory.class);
   private final Map<KeybindSetting, Float> З必 = new IdentityHashMap<>();
   private final Map<KeybindSetting, ItemBindScreen.BindAnimation> ЗП = new IdentityHashMap<>();
   private final float[] ч = new float[ItemBindScreen.BindCategory.values().length];
   private final TimedAnimation ЕП = new TimedAnimation(0.0F, 10.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation Еф = new TimedAnimation(0.0F, 10.0F, DoubleEasings.CUBIC_OUT);
   private ItemBindScreen.BindCategory bindCategory = ItemBindScreen.BindCategory.ALL;
   private ItemBindScreen.BindEntry field_417__ItemBindScreen_BindEntry_1eayety;
   private ItemBindScreen.BindEntry Н;
   private String ПШ = "";
   private boolean а1;
   private boolean ан;
   private boolean а_;
   private boolean а0;
   private float ПI;
   private float Пы;
   private float Пш = 1.0F;
   private float Пц;
   private float фЕ;
   private float фЗ;
   private float фН;
   private float фЩ;
   private float фа = 1.0F;
   private float фс;
   private float фх;
   private long Щъ;
   private static final float ЕФщ = 10.0F;
   private static final float ЕФ7 = 10.0F;
   private static final float ЕФl = 0.1F;
   private static final float ЕФо = 24.0F;
   private static final float ЕФЪ = 820.0F;
   private static final float ЕФй = 24.0F;
   private static final float ЕФЯ = 500.0F;
   private static final float ЕФЦ = 820.0F;
   private static final float ЕФ4 = 0.5F;
   private static final float ЕФя = 500.0F;
   private static final float ЕФ5 = 0.5F;
   private static final float ЕФэ = 10.0F;
   private static final float ЕФ2 = 0.016666668F;
   private static final float ЕФ6 = 1.0E9F;
   private static final float ЕФ8 = 0.1F;
   private static final float ЕФю = -16.0F;
   private static final float ЕФм = 0.22F;
   private static final double ЕФь = 3.0;
   private static final float ЕФи = 0.16F;
   private static final float ЕФе = 16.0F;
   private static final float ЕФМ = 450.0F;
   private static final float ЕФч = 136.0F;
   private static final float ЕФп = 32.0F;
   private static final float ЕФЫ = 255.0F;
   private static final float ЕФ诶 = 820.0F;
   private static final float ЕФБ = 500.0F;
   private static final float ЕФ西 = 24.0F;
   private static final float ЕФК = 820.0F;
   private static final float ЕФ弟 = 500.0F;
   private static final float ЕФО = 22.0F;
   private static final float ЕФВ = 20.0F;
   private static final float ЕФЬ = 820.0F;
   private static final float ЕФУ = 500.0F;
   private static final float ЕФб = 20.0F;
   private static final float ЕФС = 820.0F;
   private static final float ЕФд = 500.0F;
   private static final float ЕФИ = 20.0F;
   private static final float ЕФ9 = 168.0F;
   private static final float ЕФк = 16.0F;
   private static final float ЕФ3 = 468.0F;
   private static final float ЕФ衣 = 180.0F;
   private static final float ЕФХ = 66.0F;
   private static final float ЕФ1 = 628.0F;
   private static final String ЕФн = new String("P");
   private static final float ЕФ_ = 72.0F;
   private static final float ЕФ0 = 22.0F;
   private static final float ЕФу = 29.0F;
   private static final float ЕФI = 16.0F;
   private static final float ЕФы = 66.0F;
   private static final float ЕФш = 136.0F;
   private static final String ЕФц = new String("КАТЕГОРИИ");
   private static final String ЕЮЕ = new String("CATEGORIES");
   private static final float ЕЮЗ = 22.0F;
   private static final float ЕЮН = 88.0F;
   private static final float ЕЮЩ = 10.0F;
   private static final float ЕЮа = 16.0F;
   private static final float ЕЮс = 136.0F;
   private static final float ЕЮх = 32.0F;
   private static final float ЕЮ必 = 8.0F;
   private static final String ЕЮП = new String("@");
   private static final float ЕЮф = 26.0F;
   private static final float ЕЮл = 9.0F;
   private static final float ЕЮД = 13.0F;
   private static final float ЕЮШ = 25.0F;
   private static final float ЕЮР = 8.0F;
   private static final float ЕЮз = 48.0F;
   private static final float ЕЮр = 9.0F;
   private static final float ЕЮГ = 12.0F;
   private static final float ЕЮт = 143.0F;
   private static final float ЕЮА = 10.0F;
   private static final float ЕЮг = 10.0F;
   private static final float ЕЮЖ = 0.65F;
   private static final float ЕЮЭ = 22.0F;
   private static final float ЕЮЙ = 296.0F;
   private static final float ЕЮФ = 124.0F;
   private static final String ЕЮЮ = new String("НАЗНАЧЕНО");
   private static final String ЕЮъ = new String("ASSIGNED");
   private static final float ЕЮЛ = 22.0F;
   private static final float ЕЮO = 315.0F;
   private static final float ЕЮТ = 10.0F;
   private static final float ЕЮЧ = 22.0F;
   private static final float ЕЮв = 337.0F;
   private static final float ЕЮж = 28.0F;
   private static final float ЕЮщ = 24.0F;
   private static final float ЕЮ7 = 28.0F;
   private static final float ЕЮl = 349.0F;
   private static final float ЕЮо = 12.0F;
   private static final float ЕЮЪ = 22.0F;
   private static final float ЕЮй = 382.0F;
   private static final float ЕЮЯ = 124.0F;
   private static final float ЕЮЦ = 3.0F;
   private static final float ЕЮ4 = 1.5F;
   private static final float ЕЮя = 22.0F;
   private static final float ЕЮ5 = 382.0F;
   private static final float ЕЮэ = 124.0F;
   private static final float ЕЮ2 = 3.0F;
   private static final float ЕЮ6 = 1.5F;
   private static final float ЕЮ8 = 22.0F;
   private static final float ЕЮю = 401.0F;
   private static final float ЕЮм = 12.0F;
   private static final String ЕЮь = new String("Предметы и макросы");
   private static final String ЕЮи = new String("Items and macros");
   private static final float ЕЮе = 22.0F;
   private static final float ЕЮМ = 419.0F;
   private static final float ЕЮч = 10.0F;
   private static final float ЕЮп = 16.0F;
   private static final float ЕЮЫ = 450.0F;
   private static final float ЕЮ诶 = 136.0F;
   private static final float ЕЮБ = 32.0F;
   private static final float ЕЮ西 = 8.0F;
   private static final float ЕЮК = 0.55F;
   private static final String ЕЮ弟 = new String("‹");
   private static final float ЕЮО = 28.0F;
   private static final float ЕЮВ = 455.0F;
   private static final float ЕЮЬ = 18.0F;
   private static final String ЕЮУ = new String("Назад");
   private static final String ЕЮб = new String("Back");
   private static final float ЕЮС = 48.0F;
   private static final float ЕЮд = 459.0F;
   private static final float ЕЮИ = 12.0F;
   private static final String ЕЮ9 = new String("ESC");
   private static final float ЕЮк = 139.0F;
   private static final float ЕЮ3 = 461.0F;
   private static final float ЕЮ衣 = 9.0F;
   private static final String ЕЮХ = new String("@");
   private static final float ЕЮ1 = 190.0F;
   private static final float ЕЮн = 27.0F;
   private static final float ЕЮ_ = 17.0F;
   private static final String ЕЮ0 = new String("Bind Menu");
   private static final float ЕЮу = 218.0F;
   private static final float ЕЮI = 20.0F;
   private static final float ЕЮы = 17.0F;
   private static final float ЕЮш = 218.0F;
   private static final float ЕЮц = 42.0F;
   private static final float ЕъЕ = 10.0F;
   private static final float ЕъЗ = 552.0F;
   private static final float ЕъН = 20.0F;
   private static final float ЕъЩ = 248.0F;
   private static final float Еъа = 30.0F;
   private static final float Еъс = 9.0F;
   private static final float Еъх = 0.55F;
   private static final float Еъ必 = 552.0F;
   private static final float ЕъП = 20.0F;
   private static final float Еъф = 248.0F;
   private static final float Еъл = 30.0F;
   private static final float ЕъД = 9.0F;
   private static final float ЕъШ = 0.55F;
   private static final String ЕъР = new String("t");
   private static final float Еъз = 563.0F;
   private static final float Еър = 29.0F;
   private static final float ЕъГ = 12.0F;
   private static final String Еът = new String("CTRL F");
   private static final float ЕъА = 788.0F;
   private static final float Еъг = 31.0F;
   private static final float ЕъЖ = 9.0F;
   private static final float ЕъЭ = 582.0F;
   private static final float ЕъЙ = 23.0F;
   private static final float ЕъФ = 159.0F;
   private static final float ЕъЮ = 24.0F;
   private static final float Еъъ = 12.0F;
   private static final float ЕъЛ = 151.0F;
   private static final float ЕъO = 582.0F;
   private static final float ЕъТ = 26.0F;
   private static final float ЕъЧ = 12.0F;
   private static final float Еъв = 3.0F;
   private static final float Еъж = 18.0F;
   private static final float Еъщ = 0.22F;
   private static final String Еъ7 = new String("Поиск предмета...");
   private static final String Еъl = new String("Search items...");
   private static final float Еъо = 584.0F;
   private static final float ЕъЪ = 29.0F;
   private static final float Еъй = 12.0F;
   private static final long ЕъЯ = 1000L;
   private static final long ЕъЦ = 600L;
   private static final float Еъ4 = 584.0F;
   private static final float Еъя = 12.0F;
   private static final float Еъ5 = 27.0F;
   private static final float Еъэ = 16.0F;
   private static final float Еъ2 = 0.5F;
   private static final float Еъ6 = 188.0F;
   private static final float Еъ8 = 88.0F;
   private static final float Еъю = 28.0F;
   private static final float Еъм = 199.0F;
   private static final float Еъь = 87.0F;
   private static final float Еъи = 15.0F;
   private static final String Еъе = new String("Выберите предмет и назначьте клавишу");
   private static final String ЕъМ = new String("Choose an item and assign a key");
   private static final float Еъч = 199.0F;
   private static final float Еъп = 107.0F;
   private static final float ЕъЫ = 10.0F;
   private static final float Еъ诶 = 654.0F;
   private static final float ЕъБ = 88.0F;
   private static final float Еъ西 = 146.0F;
   private static final float ЕъК = 28.0F;
   private static final float Еъ弟 = 654.0F;
   private static final float ЕъО = 88.0F;
   private static final float ЕъВ = 146.0F;
   private static final float ЕъЬ = 28.0F;
   private static final float ЕъУ = 7.0F;
   private static final float Еъб = 0.2F;
   private static final float ЕъС = 0.4F;
   private static final float Еъд = 654.0F;
   private static final float ЕъИ = 88.0F;
   private static final float Еъ9 = 146.0F;
   private static final float Еък = 28.0F;
   private static final float Еъ3 = 7.0F;
   private static final float Еъ衣 = 663.0F;
   private static final float ЕъХ = 96.0F;
   private static final float Еъ1 = 13.0F;
   private static final float Еън = 13.0F;
   private static final float Еъ_ = 3.0F;
   private static final float Еъ0 = 13.0F;
   private static final float Еъу = 13.0F;
   private static final float ЕъI = 3.0F;
   private static final float Еъы = 0.01F;
   private static final String Еъш = new String("8");
   private static final String Еъц = new String("8");
   private static final float ЕЛЕ = 6.5F;
   private static final float ЕЛЗ = 8.0F;
   private static final String ЕЛН = new String("8");
   private static final float ЕЛЩ = 0.5F;
   private static final float ЕЛа = 11.0F;
   private static final float ЕЛс = 0.5F;
   private static final float ЕЛх = 8.0F;
   private static final String ЕЛ必 = new String("Только с биндом");
   private static final String ЕЛП = new String("Assigned only");
   private static final float ЕЛф = 685.0F;
   private static final float ЕЛл = 95.0F;
   private static final float ЕЛД = 11.0F;
   private static final float ЕЛШ = 0.45F;
   private static final float ЕЛР = 188.0F;
   private static final float ЕЛз = 132.0F;
   private static final float ЕЛр = 612.0F;
   private static final float ЕЛГ = 304.0F;
   private static final float ЕЛт = 255.0F;
   private static final String ЕЛА = new String("t");
   private static final float ЕЛг = 484.0F;
   private static final float ЕЛЖ = 239.0F;
   private static final float ЕЛЭ = 20.0F;
   private static final String ЕЛЙ = new String("Предметы не найдены");
   private static final String ЕЛФ = new String("No items found");
   private static final float ЕЛЮ = 494.0F;
   private static final float ЕЛъ = 275.0F;
   private static final float ЕЛЛ = 15.0F;
   private static final String ЕЛO = new String("Измените поиск или выберите другую категорию");
   private static final String ЕЛТ = new String("Change the search or choose another category");
   private static final float ЕЛЧ = 494.0F;
   private static final float ЕЛв = 299.0F;
   private static final float ЕЛж = 11.0F;
   private static final float ЕЛщ = 72.0F;
   private static final float ЕЛ7 = 132.0F;
   private static final float ЕЛl = 436.0F;
   private static final float ЕЛо = 188.0F;
   private static final float ЕЛЪ = 132.0F;
   private static final float ЕЛй = 612.0F;
   private static final float ЕЛЯ = 304.0F;
   private static final float ЕЛЦ = 300.0F;
   private static final float ЕЛ4 = 72.0F;
   private static final float ЕЛя = 300.0F;
   private static final float ЕЛ5 = 72.0F;
   private static final float ЕЛэ = 12.0F;
   private static final float ЕЛ2 = 0.28F;
   private static final float ЕЛ6 = 0.8F;
   private static final float ЕЛ8 = 300.0F;
   private static final float ЕЛю = 72.0F;
   private static final float ЕЛм = 12.0F;
   private static final float ЕЛь = 0.85F;
   private static final float ЕЛи = 0.4F;
   private static final float ЕЛе = 19.0F;
   private static final float ЕЛМ = 24.0F;
   private static final float ЕЛч = 1.5F;
   private static final float ЕЛп = 224.0F;
   private static final float ЕЛЫ = 13.0F;
   private static final float ЕЛ诶 = 64.0F;
   private static final float ЕЛБ = 13.0F;
   private static final float ЕЛ西 = 13.0F;
   private static final double ЕЛК = 255.0;
   private static final String ЕЛ弟 = new String("Нажмите клавишу");
   private static final String ЕЛО = new String("Press a key");
   private static final String ЕЛВ = new String("Совпадение");
   private static final String ЕЛЬ = new String("Shared key");
   private static final String ЕЛУ = new String("Не назначен");
   private static final String ЕЛб = new String("Unassigned");
   private static final String ЕЛС = new String("Назначен");
   private static final String ЕЛд = new String("Assigned");
   private static final float ЕЛИ = 255.0F;
   private static final float ЕЛ9 = 255.0F;
   private static final float ЕЛк = 809.0F;
   private static final float ЕЛ3 = 132.0F;
   private static final float ЕЛ衣 = 304.0F;
   private static final float ЕЛХ = 809.0F;
   private static final float ЕЛ1 = 132.0F;
   private static final float ЕЛн = 304.0F;
   private static final double ЕЛ_ = 240.0;
   private static final double ЕЛ0 = 0.5;
   private static final double ЕЛу = 0.5;
   private static final String ЕЛI = new String(".");
   private static final long ЕЛы = 280L;
   private static final long ЕЛш = 3L;
   private static final String ЕЛц = new String("...");
   private static final float ЕOЕ = 11.0F;
   private static final float ЕOЗ = 114.0F;
   private static final float ЕOН = 36.0F;
   private static final float ЕOЩ = 18.0F;
   private static final float ЕOа = 10.0F;
   private static final float ЕOс = 300.0F;
   private static final float ЕOх = 12.0F;
   private static final float ЕO必 = 6.0F;
   private static final float ЕOП = 0.5F;
   private static final float ЕOф = 37.0F;
   private static final float ЕOл = 0.6F;
   private static final float ЕOД = 24.0F;
   private static final float ЕOШ = 1.2F;
   private static final float ЕOР = 6.0F;
   private static final float ЕOз = 0.4F;
   private static final float ЕOр = 0.35F;
   private static final float ЕOГ = 0.4F;
   private static final float ЕOт = 0.7F;
   private static final float ЕOА = 0.01F;
   private static final float ЕOг = 10.0F;
   private static final double ЕOЖ = 255.0;
   private static final float ЕOЭ = 0.45F;
   private static final float ЕOЙ = 0.01F;
   private static final float ЕOФ = 0.25F;
   private static final float ЕOЮ = 0.45F;
   private static final float ЕOъ = 5.0F;
   private static final float ЕOЛ = 1.5F;
   private static final float ЕOO = 0.7F;
   private static final float ЕOТ = 0.01F;
   private static final float ЕOЧ = 0.6F;
   private static final float ЕOв = 10.0F;
   private static final float ЕOж = 180.0F;
   private static final float ЕOщ = 75.0F;
   private static final float ЕO7 = 0.5F;
   private static final float ЕOl = 43.0F;
   private static final float ЕOо = 11.0F;
   private static final float ЕOЪ = 74.0F;
   private static final float ЕOй = 10.0F;
   private static final float ЕOЯ = 64.0F;
   private static final float ЕOЦ = 45.0F;
   private static final float ЕO4 = 10.0F;
   private static final float ЕOя = 188.0F;
   private static final float ЕO5 = 449.0F;
   private static final float ЕOэ = 612.0F;
   private static final String ЕO2 = new String("@");
   private static final float ЕO6 = 189.0F;
   private static final float ЕO8 = 465.0F;
   private static final float ЕOю = 13.0F;
   private static final String ЕOм = new String("Клик по предмету — назначить бинд");
   private static final String ЕOь = new String("Click an item to assign a bind");
   private static final float ЕOи = 355.0F;
   private static final float ЕOе = 11.0F;
   private static final float ЕOМ = 211.0F;
   private static final float ЕOч = 459.0F;
   private static final float ЕOп = 11.0F;
   private static final String ЕOЫ = new String("Клавиатура и кнопки мыши");
   private static final String ЕO诶 = new String("Keyboard and mouse buttons");
   private static final String ЕOБ = new String("Нажмите клавишу или кнопку мыши");
   private static final String ЕO西 = new String("Press a key or mouse button");
   private static final float ЕOК = 211.0F;
   private static final float ЕO弟 = 476.0F;
   private static final float ЕOО = 10.0F;
   private static final String ЕOВ = new String("DEL  Сбросить    ESC  Отмена");
   private static final String ЕOЬ = new String("DEL  Clear    ESC  Cancel");
   private static final float ЕOУ = 800.0F;
   private static final float ЕOб = 467.0F;
   private static final float ЕOС = 10.0F;
   private static final float ЕOд = 16.0F;
   private static final float ЕOИ = 450.0F;
   private static final float ЕO9 = 136.0F;
   private static final float ЕOк = 32.0F;
   private static final float ЕO3 = 552.0F;
   private static final float ЕO衣 = 20.0F;
   private static final float ЕOХ = 248.0F;
   private static final float ЕO1 = 30.0F;
   private static final float ЕOн = 16.0F;
   private static final float ЕO_ = 136.0F;
   private static final float ЕO0 = 32.0F;
   private static final float ЕOу = 654.0F;
   private static final float ЕOI = 88.0F;
   private static final float ЕOы = 146.0F;
   private static final float ЕOш = 28.0F;
   private static final float ЕOц = 804.0F;
   private static final float ЕТЕ = 132.0F;
   private static final float ЕТЗ = 12.0F;
   private static final float ЕТН = 304.0F;
   private static final float ЕТЩ = 132.0F;
   private static final float ЕТа = 304.0F;
   private static final float ЕТс = 0.5F;
   private static final float ЕТх = 188.0F;
   private static final float ЕТ必 = 132.0F;
   private static final float ЕТП = 612.0F;
   private static final float ЕТф = 304.0F;
   private static final float ЕТл = 300.0F;
   private static final float ЕТД = 72.0F;
   private static final float ЕТШ = 0.72F;
   private static final float ЕТР = 0.9F;
   private static final float ЕТз = 188.0F;
   private static final float ЕТр = 132.0F;
   private static final float ЕТГ = 632.0F;
   private static final float ЕТт = 304.0F;
   private static final float ЕТА = 42.0F;
   private static final float ЕТг = 304.0F;
   private static final float ЕТЖ = 132.0F;
   private static final float ЕТЭ = 188.0F;
   private static final float ЕТЙ = 312.0F;
   private static final float ЕТФ = 132.0F;
   private static final float ЕТЮ = 84.0F;
   private static final float ЕТъ = 84.0F;
   private static final float ЕТЛ = 12.0F;
   private static final float ЕТO = 304.0F;
   private static final float ЕТТ = 30.0F;
   private static final float ЕТЧ = 92416.0F;
   private static final String ЕТв = new String("—");
   private static final float ЕТж = 0.5F;
   private static final float ЕТщ = 0.5F;
   private static final float ЕТ7 = 0.5F;

   private static int opacity(int var0, float var1) {
      return ColorUtils.withOpacity(var0, var1);
   }

   private void renderSidebar(float var1) {
      this.icon(ЕФн, 72.0F, 22.0F, 29.0F, color(ThemeColorRole.MAIN));
      this.rect(16.0F, 66.0F, 136.0F, 1.0F, 0.0F, color(ThemeColorRole.LINE));
      this.text(Localization.choose(ЕФц, ЕЮЕ), 22.0F, 88.0F, 10.0F, color(ThemeColorRole.CATEGORY_SURTEST));

      for (ItemBindScreen.BindCategory var5 : ItemBindScreen.BindCategory.values()) {
         int var6 = var5.ordinal();
         float var7 = (float)(112 + var6 * 40);
         this.ч[var6] = this.ч[var6] + ((float)(this.bindCategory == var5 ? 1 : 0) - this.ч[var6]) * var1;
         float var8 = this.ч[var6];
         this.rect(16.0F, var7, 136.0F, 32.0F, 8.0F, opacity(color(ThemeColorRole.SELECTED), var8));
         int var9 = ColorUtils.lerpRgba(color(ThemeColorRole.DEACTIVE_TEXT), color(ThemeColorRole.ACTIVE_TEXT), var8);
         if (var5 == ItemBindScreen.BindCategory.ALL) {
            this.icon(ЕЮП, 26.0F, var7 + 9.0F, 13.0F, ColorUtils.lerpRgba(var9, color(ThemeColorRole.MAIN), var8));
         } else {
            GuiRenderContext.drawItem(this.Зх.get(var5), this.px(25.0F), this.py(var7 + 8.0F), this.Пш, false);
         }

         this.text(var5.method_34_897f(), 48.0F, var7 + 9.0F, 12.0F, var9);
         long var10 = var5 == ItemBindScreen.BindCategory.ALL ? (long)this.Е弟.size() : this.Е弟.stream().filter(var1x -> var1x.group() == var5).count();
         this.rightText(Long.toString(var10), 143.0F, var7 + 10.0F, 10.0F, opacity(var9, 0.65F));
      }

      this.rect(22.0F, 296.0F, 124.0F, 1.0F, 0.0F, color(ThemeColorRole.LINE));
      long var12 = this.Е弟.stream().filter(var0 -> var0.bind().getValue() >= 0).count();
      this.text(Localization.choose(ЕЮЮ, ЕЮъ), 22.0F, 315.0F, 10.0F, color(ThemeColorRole.CATEGORY_SURTEST));
      this.text(Long.toString(var12), 22.0F, 337.0F, 28.0F, color(ThemeColorRole.MAIN));
      this.text("/ " + this.Е弟.size(), 24.0F + textWidth(Long.toString(var12), 28.0F), 349.0F, 12.0F, color(ThemeColorRole.SUR_TEXT));
      this.rect(22.0F, 382.0F, 124.0F, 3.0F, 1.5F, color(ThemeColorRole.LINE));
      if (var12 > 0L) {
         this.rect(22.0F, 382.0F, 124.0F * (float)var12 / (float)this.Е弟.size(), 3.0F, 1.5F, color(ThemeColorRole.MAIN));
      }

      this.text(this.ПД, 22.0F, 401.0F, 12.0F, color(ThemeColorRole.TEXT));
      this.text(Localization.choose(ЕЮь, ЕЮи), 22.0F, 419.0F, 10.0F, color(ThemeColorRole.SUR_TEXT));
      this.rect(
         16.0F, 450.0F, 136.0F, 32.0F, 8.0F, ColorUtils.lerpRgba(opacity(color(ThemeColorRole.SELECTED), 0.55F), color(ThemeColorRole.SELECTED), this.фх)
      );
      this.text(ЕЮ弟, 28.0F, 455.0F, 18.0F, color(ThemeColorRole.MAIN));
      this.text(Localization.choose(ЕЮУ, ЕЮб), 48.0F, 459.0F, 12.0F, color(ThemeColorRole.ACTIVE_TEXT));
      this.rightText(ЕЮ9, 139.0F, 461.0F, 9.0F, color(ThemeColorRole.SUR_TEXT));
   }

   public void extractBackground(GuiGraphics var1, int var2, int var3, float var4) {
      this.minecraft.gui.hud.extractDeferredSubtitles();
   }

   private static boolean inside(Vector2f var0, float var1, float var2, float var3, float var4) {
      return var0.x >= var1 && var0.x < var1 + var3 && var0.y >= var2 && var0.y < var2 + var4;
   }

   private Vector2f mouse(double var1, double var3) {
      Vector2f var5 = ScreenProjection.guiToPixels(var1, var3);
      return new Vector2f((var5.x - this.ПI) / this.Пш, (var5.y - this.Пы) / this.Пш);
   }

   private void renderFooter() {
      this.rect(188.0F, 449.0F, 612.0F, 1.0F, 0.0F, color(ThemeColorRole.LINE));
      ItemBindScreen.BindEntry var1 = this.field_417__ItemBindScreen_BindEntry_1eayety != null ? this.field_417__ItemBindScreen_BindEntry_1eayety : this.Н;
      this.icon(ЕO2, 189.0F, 465.0F, 13.0F, color(ThemeColorRole.MAIN));
      String var2 = var1 == null ? Localization.choose(ЕOм, ЕOь) : Localization.translate(var1.label());
      this.text(fit(var2, 355.0F, 11.0F), 211.0F, 459.0F, 11.0F, color(ThemeColorRole.TEXT));
      this.text(
         this.field_417__ItemBindScreen_BindEntry_1eayety == null ? Localization.choose(ЕOЫ, ЕO诶) : Localization.choose(ЕOБ, ЕO西),
         211.0F,
         476.0F,
         10.0F,
         color(ThemeColorRole.SUR_TEXT)
      );
      this.rightText(
         this.field_417__ItemBindScreen_BindEntry_1eayety == null ? this.ЕО.size() + " / " + this.Е弟.size() : Localization.choose(ЕOВ, ЕOЬ),
         800.0F,
         467.0F,
         10.0F,
         color(ThemeColorRole.SUR_TEXT)
      );
   }

   private void layout() {
      float var1 = (float)this.minecraft.getWindow().getScreenWidth();
      float var2 = (float)this.minecraft.getWindow().getScreenHeight();
      this.Пш = Math.max(0.1F, Math.min(ClickGuiConfig.getScale(), Math.min((var1 - 24.0F) / 820.0F, (var2 - 24.0F) / 500.0F)));
      this.ПI = (var1 - 820.0F * this.Пш) * 0.5F;
      this.Пы = (var2 - 500.0F * this.Пш) * 0.5F + (1.0F - this.фЩ) * 10.0F * this.Пш;
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (this.field_417__ItemBindScreen_BindEntry_1eayety != null) {
         return true;
      } else if (!inside(this.mouse(var1, var3), 188.0F, 132.0F, 632.0F, 304.0F)) {
         return false;
      } else {
         float var9 = this.фЕ;
         this.фЕ = Math.clamp(this.фЕ - (float)var7 * 42.0F, 0.0F, this.maxScroll());
         if (var9 != this.фЕ) {
            ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.SCROLL);
         }

         return true;
      }
   }

   public void render(GuiGraphics var1, int var2, int var3, float var4) {
      long var5 = System.nanoTime();
      float var7 = this.Щъ == 0L ? 0.016666668F : Math.clamp((float)(var5 - this.Щъ) / 1.0E9F, 0.0F, 0.1F);
      this.Щъ = var5;
      float var8 = 1.0F - (float)Math.exp((double)(-16.0F * var7));
      this.фН = Math.min(1.0F, this.фН + var7 / 0.22F);
      this.фЩ = 1.0F - (float)Math.pow((double)(1.0F - this.фН), 3.0);
      this.фа = Math.min(1.0F, this.фа + var7 / 0.16F);
      this.layout();
      this.Пц = this.Пц + (this.фЕ - this.Пц) * var8;
      Vector2f var9 = this.mouse((double)var2, (double)var3);
      this.Н = null;
      this.фс = this.фс + ((float)(this.а1 ? 1 : 0) - this.фс) * var8;
      this.фх = this.фх + ((float)(inside(var9, 16.0F, 450.0F, 136.0F, 32.0F) ? 1 : 0) - this.фх) * var8;
      GuiRenderContext.clearTransform();
      GuiRenderContext.disableScissor();
      GuiRenderContext.setOpacity(this.фЩ * 255.0F);

      try {
         GuiRenderContext.drawShadow(this.px(0.0F), this.py(0.0F), 820.0F * this.Пш, 500.0F * this.Пш, 24.0F * this.Пш, color(ThemeColorRole.SHADOW));
         if (ClickGuiConfig.getQuality() > 0) {
            GuiRenderContext.drawBlur(this.px(0.0F), this.py(0.0F), 820.0F * this.Пш, 500.0F * this.Пш, 22.0F, 20.0F * this.Пш, -1);
         }

         this.rect(0.0F, 0.0F, 820.0F, 500.0F, 20.0F, color(ThemeColorRole.BACKGROUND));
         this.outline(0.0F, 0.0F, 820.0F, 500.0F, 20.0F, color(ThemeColorRole.OUTLINE));
         this.rect(168.0F, 16.0F, 1.0F, 468.0F, 0.0F, color(ThemeColorRole.LINE));
         this.rect(180.0F, 66.0F, 628.0F, 1.0F, 0.0F, color(ThemeColorRole.LINE));
         this.renderSidebar(var8);
         this.renderHeader(var9);
         this.renderCards(var9, var8);
         this.renderFooter();
      } finally {
         GuiRenderContext.disableScissor();
         GuiRenderContext.resetOpacity();
         GuiRenderContext.clearTransform();
      }
   }

   private float cardX(int var1) {
      return 188.0F + (float)(var1 % 2) * 312.0F;
   }

   private void filter() {
      this.ЕО.clear();

      for (ItemBindScreen.BindEntry var2 : this.Е弟) {
         if ((this.bindCategory == ItemBindScreen.BindCategory.ALL || var2.group() == this.bindCategory)
            && (!this.а_ || var2.bind().getValue() >= 0)
            && (this.ПШ.isBlank() || Localization.matches(this.ПШ.strip(), var2.label()) || Localization.matches(this.ПШ.strip(), var2.bind().getName()))) {
            this.ЕО.add(var2);
         }
      }

      this.Пц = this.фЕ = 0.0F;
      this.а0 = false;
      this.Н = null;
      this.фа = 0.0F;
   }

   private void outline(float var1, float var2, float var3, float var4, float var5, int var6) {
      GuiRenderContext.drawOutline(this.px(var1), this.py(var2), var3 * this.Пш, var4 * this.Пш, this.Пш, var5 * this.Пш, var6);
   }

   public boolean isPauseScreen() {
      return false;
   }

   private float px(float var1) {
      return this.ПI + var1 * this.Пш;
   }

   @Override
   public boolean keyPressed(int keyCode, int scancode, int modifiers) {
      return this.keyPressedOriginalCompat(new sg.ec.compat.KeyEvent(keyCode, scancode, 1, modifiers));
   }

   public boolean keyPressedOriginalCompat(KeyEvent var1) {
      int var2 = var1.key();
      if (this.field_417__ItemBindScreen_BindEntry_1eayety != null) {
         if (var2 == 256) {
            this.bindAnimation(this.field_417__ItemBindScreen_BindEntry_1eayety).ЕЧ.reset(0.9F);
            this.field_417__ItemBindScreen_BindEntry_1eayety = null;
         } else if (var2 >= 0) {
            this.assign(var2 != 261 && var2 != 259 ? var2 : -1);
         }

         return true;
      } else if (var2 == 70 && (var1.modifiers() & 2) != 0) {
         this.а1 = true;
         this.ан = !this.ПШ.isEmpty();
         return true;
      } else if (!this.а1) {
         if (var2 == 256) {
            this.onClose();
            return true;
         } else {
            return super.keyPressed(var1.key(), var1.scancode(), var1.modifiers());
         }
      } else {
         if (var2 != 256 && var2 != 257) {
            if (var2 == 65 && (var1.modifiers() & 2) != 0) {
               this.ан = !this.ПШ.isEmpty();
            } else if (var2 == 259 || var2 == 261) {
               this.ПШ = !this.ан && var2 != 261 && !this.ПШ.isEmpty() ? this.ПШ.substring(0, this.ПШ.offsetByCodePoints(this.ПШ.length(), -1)) : "";
               this.ан = false;
               this.filter();
            }
         } else {
            this.а1 = this.ан = false;
         }

         return true;
      }
   }

   @Override
   public boolean charTyped(char codePoint, int modifiers) {
      return this.charTypedOriginalCompat(new sg.ec.compat.CharacterEvent(codePoint, modifiers));
   }

   public boolean charTypedOriginalCompat(CharacterEvent var1) {
      if (this.field_417__ItemBindScreen_BindEntry_1eayety != null) {
         return true;
      } else if (!this.а1) {
         return super.charTyped((char) var1.codepoint(), var1.modifiers());
      } else if (Character.isISOControl(var1.codepoint())) {
         return true;
      } else {
         if (this.ан) {
            this.ПШ = "";
         }

         this.ан = false;
         if (this.ПШ.codePointCount(0, this.ПШ.length()) < 64) {
            this.ПШ = this.ПШ + var1.codepointAsString();
            this.filter();
         }

         return true;
      }
   }

   private float contentHeight() {
      return Math.max(0.0F, (float)((this.ЕО.size() + 1) / 2) * 84.0F - 12.0F);
   }

   private void renderBindKey(ItemBindScreen.BindEntry var1, float var2, float var3, String var4, int var5, boolean var6) {
      boolean var7 = this.field_417__ItemBindScreen_BindEntry_1eayety == var1;
      ItemBindScreen.BindAnimation var8 = this.bindAnimation(var1);
      var8.ЕO.update(var7 ? 1.0F : 0.0F);
      var8.ЕЧ.update(1.0F);
      var8.Ев.update(0.0F);
      var8.Еж.update(1.0F);
      float var9 = var8.ЕO.getValue();
      float var10 = (float)(Math.sin((double)System.currentTimeMillis() / 240.0) * 0.5 + 0.5);
      String var11 = var7 ? ЕЛI.repeat((int)(System.currentTimeMillis() / 280L % 3L) + 1) : keyName(var1.bind().getValue());
      float var12 = textWidth(var7 ? ЕЛц : var11, 11.0F);
      float var13 = Math.min(114.0F, Math.max(36.0F, var12 + 18.0F) + var9 * 10.0F);
      if (var8.ЕТ.getValue() <= 0.0F) {
         var8.ЕТ.reset(var13);
      }

      var8.ЕТ.update(var13);
      float var14 = var8.ЕТ.getValue();
      float var15 = var2 + 300.0F - 12.0F - var14;
      float var16 = (var8.ЕЧ.getValue() - 1.0F) * 6.0F + var9 * (0.5F + var10);
      float var17 = var15 - var16 * 2.0F;
      float var18 = var3 + 37.0F - var16 * 0.6F;
      float var19 = var14 + var16 * 2.0F;
      float var20 = 24.0F + var16 * 1.2F;
      float var21 = 6.0F + var16 * 0.4F;
      int var22 = color(ThemeColorRole.MAIN);
      int var23 = color(ThemeColorRole.ACTIVE_TEXT);
      float var24 = Math.max(var9 * (0.35F + 0.4F * var10), var8.Ев.getValue() * 0.7F);
      if (var24 > 0.01F) {
         GuiRenderContext.drawShadow(this.px(var17), this.py(var18), var19 * this.Пш, var20 * this.Пш, 10.0F * this.Пш, opacity(var22, var24));
      }

      int var25 = ColorUtils.lerpRgbaVector(color(ThemeColorRole.DEACTIVE_STATE), var22, var9);
      if (var6) {
         var25 = ColorUtils.lerpRgbaVector(var25, ColorUtils.packArgb(255, 78, 78, 255.0), 0.45F);
      }

      if (var9 > 0.01F) {
         this.outline(var17, var18, var19, var20, var21, opacity(var23, (0.25F + 0.45F * var10) * var9));
      }

      float var26 = var8.Еж.getValue();
      if (var26 < 1.0F) {
         float var27 = 2.0F + var26 * 5.0F;
         GuiRenderContext.drawOutline(
            this.px(var17 - var27),
            this.py(var18 - var27),
            (var19 + var27 * 2.0F) * this.Пш,
            (var20 + var27 * 2.0F) * this.Пш,
            1.5F * this.Пш,
            (var21 + var27) * this.Пш,
            opacity(var22, (1.0F - var26) * 0.7F)
         );
      }

      float var31 = var8.Ев.getValue();
      if (var31 > 0.01F) {
         this.rect(var17, var18, var19, var20, var21, opacity(-1, var31 * 0.6F));
      }

      float var28 = Math.clamp((var14 - var12) / 10.0F, 0.0F, 1.0F);
      int var29 = var7
         ? ColorUtils.packArgb(255, 255, 255, (double)((int)((180.0F + 75.0F * var10) * var28)))
         : opacity(var1.bind().getValue() >= 0 ? var5 : color(ThemeColorRole.DEACTIVE_TEXT), var28);
      this.text(var11, var15 + (var14 - var12) * 0.5F, var3 + 43.0F, 11.0F, var29);
      this.text(
         fit(var4, var15 - var2 - 74.0F - Math.max(0.0F, var16 * 2.0F), 10.0F),
         var2 + 64.0F,
         var3 + 45.0F,
         10.0F,
         !var7 && !var6 ? color(ThemeColorRole.SUR_TEXT) : var5
      );
   }

   private static String keyName(int var0) {
      if (var0 < 0) {
         return ЕТв;
      } else if (var0 <= 7) {
         return "M" + (var0 + 1);
      } else {
         String var1 = KeyDisplayNames.getLabel(var0);
         return var1 != null && !var1.isBlank() ? var1 : Integer.toString(var0);
      }
   }

   private static String fit(String var0, float var1, float var2) {
      if (textWidth(var0, var2) <= var1) {
         return var0;
      } else {
         int var3 = var0.length();

         while (var3 > 0) {
            var3 = var0.offsetByCodePoints(var3, -1);
            if (textWidth(var0.substring(0, var3) + "…", var2) <= var1) {
               break;
            }
         }

         return var0.substring(0, var3) + "…";
      }
   }

   public ItemBindScreen(Screen var1, String var2, List<ItemBindScreen.BindEntry> var3) {
      super(Component.literal(var2 + " · Bind Menu"));
      this.с = var1;
      this.ПД = var2;
      this.Е弟 = List.copyOf(var3);
      this.Зх.put(ItemBindScreen.BindCategory.ITEMS, Items.ENDER_EYE.getDefaultInstance());
      this.Зх.put(ItemBindScreen.BindCategory.POTIONS, Items.SPLASH_POTION.getDefaultInstance());
      this.Зх.put(ItemBindScreen.BindCategory.OTHER, Items.COMPASS.getDefaultInstance());

      for (ItemBindScreen.BindCategory var5 : this.Зх.keySet()) {
         var3.stream().filter(var1x -> var1x.group() == var5).findFirst().ifPresent(var2x -> this.Зх.put(var5, var2x.icon()));
      }

      this.ч[0] = 1.0F;
      this.filter();
   }

   private void renderCards(Vector2f var1, float var2) {
      GuiRenderContext.pushScissor(this.px(188.0F), this.py(132.0F), 612.0F * this.Пш, 304.0F * this.Пш);
      GuiRenderContext.setOpacity(this.фЩ * this.фа * 255.0F);

      try {
         if (this.ЕО.isEmpty()) {
            this.icon(ЕЛА, 484.0F, 239.0F, 20.0F, color(ThemeColorRole.MAIN));
            this.centeredText(Localization.choose(ЕЛЙ, ЕЛФ), 494.0F, 275.0F, 15.0F, color(ThemeColorRole.TEXT));
            this.centeredText(Localization.choose(ЕЛO, ЕЛТ), 494.0F, 299.0F, 11.0F, color(ThemeColorRole.SUR_TEXT));
         }

         for (int var3 = 0; var3 < this.ЕО.size(); var3++) {
            float var4 = this.cardX(var3);
            float var5 = this.cardY(var3);
            if (!(var5 + 72.0F < 132.0F) && !(var5 > 436.0F)) {
               ItemBindScreen.BindEntry var6 = this.ЕО.get(var3);
               boolean var7 = inside(var1, 188.0F, 132.0F, 612.0F, 304.0F) && inside(var1, var4, var5, 300.0F, 72.0F);
               if (var7) {
                  this.Н = var6;
               }

               boolean var8 = this.field_417__ItemBindScreen_BindEntry_1eayety == var6;
               float var9 = this.З必.getOrDefault(var6.bind(), 0.0F);
               var9 += ((float)(!var7 && !var8 ? 0 : 1) - var9) * var2;
               this.З必.put(var6.bind(), var9);
               this.rect(
                  var4,
                  var5,
                  300.0F,
                  72.0F,
                  12.0F,
                  ColorUtils.lerpRgba(opacity(color(ThemeColorRole.BACKGROUND), 0.28F), color(ThemeColorRole.SELECTED), var9 * 0.8F)
               );
               this.outline(
                  var4,
                  var5,
                  300.0F,
                  72.0F,
                  12.0F,
                  ColorUtils.lerpRgba(color(ThemeColorRole.OUTLINE), opacity(color(ThemeColorRole.MAIN), var8 ? 0.85F : 0.4F), var9)
               );
               GuiRenderContext.drawItem(var6.icon(), this.px(var4 + 19.0F), this.py(var5 + 24.0F), 1.5F * this.Пш, false);
               this.text(fit(Localization.translate(var6.label()), 224.0F, 13.0F), var4 + 64.0F, var5 + 13.0F, 13.0F, color(ThemeColorRole.ACTIVE_TEXT));
               int var10 = var6.bind().getValue();
               boolean var11 = !var8 && KeybindConflicts.hasConflictForSetting(var10, var6.bind());
               int var12 = var11 ? ColorUtils.packArgb(255, 132, 112, 255.0) : color(ThemeColorRole.MAIN);
               String var13 = var8
                  ? Localization.choose(ЕЛ弟, ЕЛО)
                  : (var11 ? Localization.choose(ЕЛВ, ЕЛЬ) : (var10 < 0 ? Localization.choose(ЕЛУ, ЕЛб) : Localization.choose(ЕЛС, ЕЛд)));
               this.renderBindKey(var6, var4, var5, var13, var12, var11);
            }
         }
      } finally {
         GuiRenderContext.popScissor();
         GuiRenderContext.setOpacity(this.фЩ * 255.0F);
      }

      if (this.maxScroll() > 0.0F) {
         float var18 = this.thumbHeight();
         this.rect(809.0F, 132.0F, 2.0F, 304.0F, 1.0F, color(ThemeColorRole.LINE));
         this.rect(809.0F, 132.0F + (304.0F - var18) * this.Пц / this.maxScroll(), 2.0F, var18, 1.0F, color(ThemeColorRole.SCROLL));
      }
   }

   private void centeredText(String var1, float var2, float var3, float var4, int var5) {
      this.text(var1, var2 - textWidth(var1, var4) * 0.5F, var3, var4, var5);
   }

   private void assign(int var1) {
      this.field_417__ItemBindScreen_BindEntry_1eayety.bind().setValue(Integer.valueOf(var1));
      this.bindAnimation(this.field_417__ItemBindScreen_BindEntry_1eayety).ЯO();
      this.field_417__ItemBindScreen_BindEntry_1eayety = null;
      ClientSoundsModule.playUiSound(var1 < 0 ? ClientSoundsModule.UiSound.BIND_RESET : ClientSoundsModule.UiSound.BIND_SET);
      if (var1 >= 0) {
         KeybindConflicts.notifyConflict(var1);
      }

      DimasikClient.getInstance().getManagers().getConfigs().getModules().save();
      if (this.а_ && var1 < 0) {
         this.filter();
      }
   }

   private float thumbHeight() {
      return Math.max(30.0F, 92416.0F / Math.max(1.0F, this.contentHeight()));
   }

   private static int color(ThemeColorRole var0) {
      return ThemeEditor.Я(var0);
   }

   private float cardY(int var1) {
      return 132.0F + (float)(var1 / 2) * 84.0F - this.Пц;
   }

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      return this.mouseClickedOriginalCompat(new sg.ec.compat.MouseButtonEvent(mouseX, mouseY, new sg.ec.compat.MouseButtonInfo(button, 0), 1, 0), false);
   }

   public boolean mouseClickedOriginalCompat(MouseButtonEvent var1, boolean var2) {
      this.layout();
      Vector2f var3 = this.mouse(var1.x(), var1.y());
      if (var1.button() == 0 && inside(var3, 16.0F, 450.0F, 136.0F, 32.0F)) {
         this.onClose();
         return true;
      } else if (this.field_417__ItemBindScreen_BindEntry_1eayety != null) {
         this.assign(var1.button());
         return true;
      } else if (var1.button() != 0) {
         return false;
      } else {
         this.а1 = inside(var3, 552.0F, 20.0F, 248.0F, 30.0F);
         this.ан = false;
         if (this.а1) {
            return true;
         } else {
            for (ItemBindScreen.BindCategory var7 : ItemBindScreen.BindCategory.values()) {
               if (inside(var3, 16.0F, (float)(112 + var7.ordinal() * 40), 136.0F, 32.0F)) {
                  if (this.bindCategory != var7) {
                     this.bindCategory = var7;
                     this.filter();
                     ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.TAB);
                  }

                  return true;
               }
            }

            if (inside(var3, 654.0F, 88.0F, 146.0F, 28.0F)) {
               this.а_ = !this.а_;
               this.filter();
               ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.BUTTON);
               return true;
            } else if (this.maxScroll() > 0.0F && inside(var3, 804.0F, 132.0F, 12.0F, 304.0F)) {
               float var9 = 132.0F + (304.0F - this.thumbHeight()) * this.Пц / this.maxScroll();
               this.фЗ = var3.y >= var9 && var3.y <= var9 + this.thumbHeight() ? var3.y - var9 : this.thumbHeight() * 0.5F;
               this.а0 = true;
               this.dragScrollbar(var3.y);
               return true;
            } else {
               if (inside(var3, 188.0F, 132.0F, 612.0F, 304.0F)) {
                  for (int var8 = 0; var8 < this.ЕО.size(); var8++) {
                     if (inside(var3, this.cardX(var8), this.cardY(var8), 300.0F, 72.0F)) {
                        this.field_417__ItemBindScreen_BindEntry_1eayety = this.ЕО.get(var8);
                        this.bindAnimation(this.field_417__ItemBindScreen_BindEntry_1eayety).ЕЧ.reset(0.72F);
                        ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.BIND_START);
                        return true;
                     }
                  }
               }

               return false;
            }
         }
      }
   }

   private float maxScroll() {
      return Math.max(0.0F, this.contentHeight() - 304.0F);
   }

   private void rightText(String var1, float var2, float var3, float var4, int var5) {
      this.text(var1, var2 - textWidth(var1, var4), var3, var4, var5);
   }

   private ItemBindScreen.BindAnimation bindAnimation(ItemBindScreen.BindEntry var1) {
      return this.ЗП.computeIfAbsent(var1.bind(), var0 -> new ItemBindScreen.BindAnimation());
   }

   private void text(String var1, float var2, float var3, float var4, int var5) {
      GuiRenderContext.drawStyledText(SdfFonts.medium(), var1, this.px(var2), this.py(var3), var4 * this.Пш, var5, 0.0F, 0.5F, 1.0F);
   }

   private void renderHeader(Vector2f var1) {
      this.icon(ЕЮХ, 190.0F, 27.0F, 17.0F, color(ThemeColorRole.MAIN));
      this.text(ЕЮ0, 218.0F, 20.0F, 17.0F, color(ThemeColorRole.ACTIVE_TEXT));
      this.text("Client / " + this.ПД, 218.0F, 42.0F, 10.0F, color(ThemeColorRole.SUR_TEXT));
      this.rect(552.0F, 20.0F, 248.0F, 30.0F, 9.0F, opacity(color(ThemeColorRole.BACKGROUND), 0.55F));
      this.outline(552.0F, 20.0F, 248.0F, 30.0F, 9.0F, ColorUtils.lerpRgba(color(ThemeColorRole.OUTLINE), opacity(color(ThemeColorRole.MAIN), 0.55F), this.фс));
      this.icon(ЕъР, 563.0F, 29.0F, 12.0F, color(ThemeColorRole.DEACTIVE_TEXT));
      this.rightText(Еът, 788.0F, 31.0F, 9.0F, color(ThemeColorRole.SUR_TEXT));
      GuiRenderContext.pushScissor(this.px(582.0F), this.py(23.0F), 159.0F * this.Пш, 24.0F * this.Пш);

      try {
         float var2 = Math.max(0.0F, textWidth(this.ПШ, 12.0F) - 151.0F);
         if (this.ан && !this.ПШ.isEmpty()) {
            this.rect(582.0F - var2, 26.0F, textWidth(this.ПШ, 12.0F) + 3.0F, 18.0F, 2.0F, opacity(color(ThemeColorRole.MAIN), 0.22F));
         }

         this.text(
            this.ПШ.isEmpty() ? Localization.choose(Еъ7, Еъl) : this.ПШ,
            584.0F - var2,
            29.0F,
            12.0F,
            color(this.ПШ.isEmpty() ? ThemeColorRole.DEACTIVE_TEXT : ThemeColorRole.ACTIVE_TEXT)
         );
         if (this.а1 && !this.ан && System.currentTimeMillis() % 1000L < 600L) {
            this.rect(584.0F + textWidth(this.ПШ, 12.0F) - var2, 27.0F, 1.0F, 16.0F, 0.5F, color(ThemeColorRole.MAIN));
         }
      } finally {
         GuiRenderContext.popScissor();
      }

      this.rect(188.0F, 88.0F, 2.0F, 28.0F, 1.0F, color(ThemeColorRole.MAIN));
      this.text(this.bindCategory.method_34_897f(), 199.0F, 87.0F, 15.0F, color(ThemeColorRole.ACTIVE_TEXT));
      this.text(Localization.choose(Еъе, ЕъМ), 199.0F, 107.0F, 10.0F, color(ThemeColorRole.SUR_TEXT));
      this.renderAssignedFilter(var1);
   }

   @Override
   public boolean mouseReleased(double mouseX, double mouseY, int button) {
      return this.mouseReleasedOriginalCompat(new sg.ec.compat.MouseButtonEvent(mouseX, mouseY, new sg.ec.compat.MouseButtonInfo(button, 0), 0, 0));
   }

   public boolean mouseReleasedOriginalCompat(MouseButtonEvent var1) {
      if (var1.button() == 0 && this.а0) {
         this.а0 = false;
         return true;
      } else {
         return false;
      }
   }

   private static float textWidth(String var0, float var1) {
      return GuiRenderContext.getTextWidth(SdfFonts.medium(), var0, var1, 1.0F);
   }

   private void icon(String var1, float var2, float var3, float var4, int var5) {
      GuiRenderContext.drawStyledText(SdfFonts.icons(), var1, this.px(var2), this.py(var3), var4 * this.Пш, var5, 0.0F, 0.5F, 1.0F);
   }

   private void dragScrollbar(float var1) {
      float var2 = 304.0F - this.thumbHeight();
      if (!(var2 <= 0.0F)) {
         this.Пц = this.фЕ = Math.clamp((var1 - 132.0F - this.фЗ) / var2, 0.0F, 1.0F) * this.maxScroll();
      }
   }

   public void onClose() {
      this.field_417__ItemBindScreen_BindEntry_1eayety = null;
      this.а0 = false;
      this.minecraft.setScreen(this.с);
   }

   private void rect(float var1, float var2, float var3, float var4, float var5, int var6) {
      GuiRenderContext.drawRoundedRect(this.px(var1), this.py(var2), var3 * this.Пш, var4 * this.Пш, var5 * this.Пш, var6);
   }

   private void renderAssignedFilter(Vector2f var1) {
      this.ЕП.update(this.а_ ? 1.0F : 0.0F);
      this.Еф.update(this.field_417__ItemBindScreen_BindEntry_1eayety == null && inside(var1, 654.0F, 88.0F, 146.0F, 28.0F) ? 1.0F : 0.0F);
      float var2 = Math.clamp(this.ЕП.getValue(), 0.0F, 1.0F);
      float var3 = Math.clamp(this.Еф.getValue(), 0.0F, 1.0F);
      this.rect(
         654.0F,
         88.0F,
         146.0F,
         28.0F,
         7.0F,
         ColorUtils.lerpRgbaVector(opacity(color(ThemeColorRole.BACKGROUND), 0.2F), color(ThemeColorRole.SELECTED), var3 * 0.4F)
      );
      this.outline(654.0F, 88.0F, 146.0F, 28.0F, 7.0F, color(ThemeColorRole.OUTLINE));
      float var4 = 663.0F;
      float var5 = 96.0F;
      this.rect(var4, var5, 13.0F, 13.0F, 3.0F, ColorUtils.lerpRgbaVector(color(ThemeColorRole.DEACTIVE_STATE), color(ThemeColorRole.ACTIVE_STATE), var2));
      this.outline(var4, var5, 13.0F, 13.0F, 3.0F, color(ThemeColorRole.OUTLINE));
      if (var2 > 0.01F) {
         float var6 = GuiRenderContext.getTextWidth(SdfFonts.icons(), Еъш, 8);
         float var7 = GuiRenderContext.getTextCenteredY(SdfFonts.icons(), Еъц, var5 + 6.5F, 8.0F);
         this.icon(ЕЛН, var4 + 0.5F + (11.0F - var6) * 0.5F, var7, 8.0F, opacity(color(ThemeColorRole.ACTIVE_TEXT), var2));
      }

      this.text(
         Localization.choose(ЕЛ必, ЕЛП),
         685.0F,
         95.0F,
         11.0F,
         ColorUtils.lerpRgbaVector(color(ThemeColorRole.DEACTIVE_TEXT), color(ThemeColorRole.ACTIVE_TEXT), Math.max(var2, var3 * 0.45F))
      );
   }

   @Override
   public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
      return this.mouseDraggedOriginalCompat(new sg.ec.compat.MouseButtonEvent(mouseX, mouseY, new sg.ec.compat.MouseButtonInfo(button, 0), 1, 0), dragX, dragY);
   }

   public boolean mouseDraggedOriginalCompat(MouseButtonEvent var1, double var2, double var4) {
      if (this.а0 && var1.button() == 0) {
         this.dragScrollbar(this.mouse(var1.x(), var1.y()).y);
         return true;
      } else {
         return false;
      }
   }

   private float py(float var1) {
      return this.Пы + var1 * this.Пш;
   }

   private static final class BindAnimation {
      private final TimedAnimation ЕO = new TimedAnimation(0.0F, 6.0F, DoubleEasings.CUBIC_OUT);
      private final TimedAnimation ЕТ = new TimedAnimation(0.0F, 10.0F, DoubleEasings.CUBIC_OUT);
      private final TimedAnimation ЕЧ = new TimedAnimation(1.0F, 4.0F, DoubleEasings.ELASTIC_OUT);
      private final TimedAnimation Ев = new TimedAnimation(0.0F, 3.0F, DoubleEasings.CUBIC_OUT);
      private final TimedAnimation Еж = new TimedAnimation(1.0F, 2.5F, DoubleEasings.CUBIC_OUT);
      private static final float сдЫ = 6.0F;
      private static final float сд诶 = 10.0F;
      private static final float сдБ = 4.0F;
      private static final float сд西 = 3.0F;
      private static final float сдК = 2.5F;
      private static final float сд弟 = 0.7F;

      private void ЯO() {
         this.Ев.reset(1.0F);
         this.Еж.reset(0.0F);
         this.ЕЧ.reset(0.7F);
      }
   }

   public static enum BindCategory {
      ALL("Все бинды", "All binds"),
      ITEMS("Расходники", "Consumables"),
      POTIONS("Зелья", "Potions"),
      OTHER("Другое", "Other");

      private final String фЕ;
      private final String фЗ;

      private BindCategory(String var3, String var4) {
         this.фЕ = var3;
         this.фЗ = var4;
      }

      public String method_34_897f() {
         return Localization.choose(this.фЕ, this.фЗ);
      }
   }

   public static record BindEntry(String label, ItemBindScreen.BindCategory group, ItemStack icon, KeybindSetting bind) {
   }
}
