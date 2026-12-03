package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;
import org.joml.Vector2f;

public final class AutoInventoryScreen extends Screen {
   private static final float Нд = 180.0F;
   private static final float НИ = 0.0F;
   private static final float Н9 = 0.0F;
   private static final float Нк = 0.0F;
   private static final float Н3 = 0.0F;
   private static final float Н衣 = 0.0F;
   private static final float НХ = 0.0F;
   private static final int Щщ = 0;
   private final AutoInventoryModule autoInventoryModule;
   private final TimedAnimation У = new TimedAnimation(0.0F, 6.0F, DoubleEasings.BACK_OUT);
   private final TimedAnimation б = new TimedAnimation(0.0F, 8.0F, DoubleEasings.CUBIC_OUT);
   private final Map<String, TimedAnimation> ч = new HashMap<>();
   private final List<AutoInventoryScreen.EntryHit> Б = new ArrayList<>();
   private final List<AutoInventoryScreen.ItemHit> 西 = new ArrayList<>();
   private final List<AutoInventoryScreen.NameHit> К = new ArrayList<>();
   private AutoInventoryModule.PurchaseState field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k;
   private AutoInventoryModule.PurchaseState field_41d__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k;
   private boolean ЗЧ;
   private boolean Зв;
   private String Зю = "";
   private String Зм = "";
   private float Н1;
   private float Нн;
   private float Н_;
   private float Н0 = 1.0F;
   private float Ну = 40.0F;
   private float НI = 28.0F;
   private float Ны = 8.0F;
   private float Нш;
   private float Нц;
   private float ЩЕ;
   private float ЩЗ;
   private float ЩН;
   private float ЩЩ;
   private float Ща;
   private float Щс;
   private float Щх;
   private long Ем;
   private AutoInventoryScreen.Bounds field_417__wyREtvEYggyp9Rkk_pduXRjrsn4rvZa9y_8ama8k;
   private AutoInventoryScreen.Bounds field_41d__wyREtvEYggyp9Rkk_pduXRjrsn4rvZa9y_8ama8k;
   private AutoInventoryScreen.Bounds Щ;
   private AutoInventoryScreen.Bounds а;
   private AutoInventoryScreen.Bounds с;
   private AutoInventoryScreen.Bounds х;
   private AutoInventoryScreen.Bounds 必;
   private AutoInventoryScreen.Bounds П;
   private AutoInventoryScreen.Bounds ф;
   private AutoInventoryScreen.Bounds л;
   private static final String съэ = new String("AutoInventory");
   private static final float съ2 = 6.0F;
   private static final float съ6 = 8.0F;
   private static final float съ8 = 40.0F;
   private static final float съю = 28.0F;
   private static final float съм = 8.0F;
   private static final float съь = 1016.0F;
   private static final float съи = 32.0F;
   private static final float съе = 32.0F;
   private static final float съМ = 448.0F;
   private static final float съч = 0.94F;
   private static final float съп = 0.06F;
   private static final float съЫ = 12.0F;
   private static final float съ诶 = -12.0F;
   private static final float съБ = 0.5F;
   private static final float съ西 = 180.0F;
   private static final float съК = 14.0F;
   private static final float съ弟 = 40.0F;
   private static final float съО = 28.0F;
   private static final float съВ = 6.0F;
   private static final float съЬ = 448.0F;
   private static final float съУ = 0.5F;
   private static final float съб = 14.0F;
   private static final float съС = 255.0F;
   private static final float съд = 448.0F;
   private static final float съИ = 180.0F;
   private static final float съ9 = 448.0F;
   private static final float сък = 560.0F;
   private static final float съ3 = 448.0F;
   private static final float съ衣 = 560.0F;
   private static final float съХ = 14.0F;
   private static final float съ1 = 248.0F;
   private static final float сън = 448.0F;
   private static final float съ_ = 560.0F;
   private static final float съ0 = 448.0F;
   private static final float съу = 560.0F;
   private static final float съI = 14.0F;
   private static final float съы = 248.0F;
   private static final float съш = 448.0F;
   private static final float съц = 448.0F;
   private static final String сЛЕ = new String("Пресеты");
   private static final float сЛЗ = 16.0F;
   private static final float сЛН = 16.0F;
   private static final float сЛЩ = 12.0F;
   private static final String сЛа = new String("Сохранения");
   private static final float сЛс = 16.0F;
   private static final float сЛх = 34.0F;
   private static final float сЛ必 = 16.0F;
   private static final float сЛП = 16.0F;
   private static final float сЛф = 60.0F;
   private static final float сЛл = 148.0F;
   private static final String сЛД = new String("ПКМ удаляет пресет");
   private static final float сЛШ = 16.0F;
   private static final float сЛР = 68.0F;
   private static final float сЛз = 11.0F;
   private static final float сЛр = 90.0F;
   private static final float сЛГ = 252.0F;
   private static final String сЛт = new String("Нет пресетов");
   private static final float сЛА = 16.0F;
   private static final float сЛг = 8.0F;
   private static final float сЛЖ = 12.0F;
   private static final float сЛЭ = 12.0F;
   private static final float сЛЙ = 156.0F;
   private static final float сЛФ = 34.0F;
   private static final float сЛЮ = 14.0F;
   private static final double сЛъ = 152.0;
   private static final double сЛЛ = 34.0;
   private static final float сЛO = 0.16F;
   private static final float сЛТ = 0.16F;
   private static final float сЛЧ = 14.0F;
   private static final float сЛв = 152.0F;
   private static final float сЛж = 34.0F;
   private static final float сЛщ = 8.0F;
   private static final float сЛ7 = 132.0F;
   private static final float сЛl = 13.0F;
   private static final float сЛо = 26.0F;
   private static final float сЛЪ = 17.0F;
   private static final float сЛй = 13.0F;
   private static final float сЛЯ = 14.0F;
   private static final float сЛЦ = 152.0F;
   private static final float сЛ4 = 34.0F;
   private static final float сЛя = 448.0F;
   private static final float сЛ5 = 92.0F;
   private static final float сЛэ = 14.0F;
   private static final float сЛ2 = 152.0F;
   private static final float сЛ6 = 32.0F;
   private static final String сЛ8 = new String("preset-name");
   private static final float сЛю = 8.0F;
   private static final float сЛм = 0.34F;
   private static final float сЛь = 0.14F;
   private static final float сЛи = 0.1F;
   private static final String сЛе = new String("Имя пресета");
   private static final long сЛМ = 450L;
   private static final long сЛч = 2L;
   private static final float сЛп = 128.0F;
   private static final float сЛЫ = 12.0F;
   private static final float сЛ诶 = 12.0F;
   private static final float сЛБ = 16.0F;
   private static final float сЛ西 = 12.0F;
   private static final float сЛК = 12.0F;
   private static final String сЛ弟 = new String("preset-save");
   private static final float сЛО = 14.0F;
   private static final float сЛВ = 448.0F;
   private static final float сЛЬ = 52.0F;
   private static final float сЛУ = 152.0F;
   private static final float сЛб = 34.0F;
   private static final String сЛС = new String("Сохранить");
   private static final String сЛд = new String("Сбор");
   private static final float сЛИ = 16.0F;
   private static final float сЛ9 = 16.0F;
   private static final float сЛк = 12.0F;
   private static final String сЛ3 = new String("Auto Inventory");
   private static final float сЛ衣 = 16.0F;
   private static final float сЛХ = 32.0F;
   private static final float сЛ1 = 16.0F;
   private static final String сЛн = new String("ЛКМ выбирает, ПКМ включает покупку");
   private static final float сЛ_ = 528.0F;
   private static final float сЛ0 = 12.0F;
   private static final float сЛу = 16.0F;
   private static final float сЛI = 54.0F;
   private static final float сЛы = 12.0F;
   private static final float сЛш = 16.0F;
   private static final float сЛц = 74.0F;
   private static final float сOЕ = 528.0F;
   private static final float сOЗ = 448.0F;
   private static final float сOН = 54.0F;
   private static final float сOЩ = 258.0F;
   private static final String сOа = new String("collect");
   private static final float сOс = 16.0F;
   private static final float сOх = 36.0F;
   private static final String сO必 = new String("Собрать");
   private static final String сOП = new String("layout");
   private static final float сOф = 16.0F;
   private static final float сOл = 12.0F;
   private static final float сOД = 36.0F;
   private static final String сOШ = new String("Куда класть");
   private static final float сOР = 9.0F;
   private static final float сOз = 8.0F;
   private static final float сOр = 560.0F;
   private static final float сOГ = 0.5F;
   private static final double сOт = 9.0;
   private static final float сOА = 560.0F;
   private static final float сOг = 14.0F;
   private static final String сOЖ = new String("В наборе");
   private static final float сOЭ = 18.0F;
   private static final float сOЙ = 16.0F;
   private static final float сOФ = 12.0F;
   private static final String сOЮ = new String("Пусто");
   private static final float сOъ = 208.0F;
   private static final float сOЛ = 16.0F;
   private static final float сOO = 18.0F;
   private static final float сOТ = 36.0F;
   private static final float сOЧ = 16.0F;
   private static final float сOв = 18.0F;
   private static final float сOж = 60.0F;
   private static final float сOщ = 212.0F;
   private static final float сO7 = 22.0F;
   private static final float сOl = 86.0F;
   private static final float сOо = 18.0F;
   private static final float сOЪ = 26.0F;
   private static final float сOй = 0.5F;
   private static final float сOЯ = 58.0F;
   private static final float сOЦ = 128.0F;
   private static final String сO4 = new String("minus");
   private static final String сOя = new String("−");
   private static final float сO5 = 106.0F;
   private static final float сOэ = 14.0F;
   private static final float сO2 = 0.5F;
   private static final float сO6 = 0.5F;
   private static final float сO8 = 14.0F;
   private static final float сOю = 14.0F;
   private static final String сOм = new String("plus");
   private static final String сOь = new String("+");
   private static final String сOи = new String("buy");
   private static final float сOе = 18.0F;
   private static final float сOМ = 116.0F;
   private static final float сOч = 212.0F;
   private static final float сOп = 32.0F;
   private static final String сOЫ = new String("Покупать");
   private static final String сO诶 = new String("Не покупать");
   private static final String сOБ = new String("cheap");
   private static final float сO西 = 18.0F;
   private static final float сOК = 156.0F;
   private static final float сO弟 = 212.0F;
   private static final float сOО = 32.0F;
   private static final String сOВ = new String("Самый дешёвый");
   private static final String сOЬ = new String("Первый лот");
   private static final float сOУ = 202.0F;
   private static final float сOб = 228.0F;
   private static final String сOС = new String("ПКМ по предмету добавит его сюда");
   private static final float сOд = 18.0F;
   private static final float сOИ = 8.0F;
   private static final float сO9 = 12.0F;
   private static final float сOк = 14.0F;
   private static final float сO3 = 220.0F;
   private static final float сO衣 = 32.0F;
   private static final float сOХ = 14.0F;
   private static final double сO1 = 220.0;
   private static final double сOн = 32.0;
   private static final float сO_ = 14.0F;
   private static final float сO0 = 220.0F;
   private static final float сOу = 32.0F;
   private static final float сOI = 20.0F;
   private static final float сOы = 6.0F;
   private static final float сOш = 20.0F;
   private static final float сOц = 20.0F;
   private static final float сТЕ = 138.0F;
   private static final float сТЗ = 12.0F;
   private static final float сТН = 46.0F;
   private static final float сТЩ = 16.0F;
   private static final float сТа = 12.0F;
   private static final float сТс = 248.0F;
   private static final float сТх = 36.0F;
   private static final float сТ必 = 12.0F;
   private static final float сТП = 16.0F;
   private static final float сТф = 12.0F;
   private static final float сТл = 14.0F;
   private static final float сТД = 220.0F;
   private static final float сТШ = 32.0F;
   private static final float сТР = 560.0F;
   private static final float сТз = 14.0F;
   private static final String сТр = new String("Инвентарь");
   private static final float сТГ = 16.0F;
   private static final float сТт = 16.0F;
   private static final float сТА = 12.0F;
   private static final String сТг = new String("Куда ляжет покупка");
   private static final float сТЖ = 16.0F;
   private static final float сТЭ = 34.0F;
   private static final float сТЙ = 16.0F;
   private static final String сТФ = new String("ЛКМ кладёт, ПКМ очищает");
   private static final float сТЮ = 528.0F;
   private static final float сТъ = 12.0F;
   private static final float сТЛ = 16.0F;
   private static final float сТO = 56.0F;
   private static final float сТТ = 12.0F;
   private static final float сТЧ = 16.0F;
   private static final float сТв = 76.0F;
   private static final float сТж = 528.0F;
   private static final float сТщ = 9.0F;
   private static final float сТ7 = 8.0F;
   private static final float сТl = 560.0F;
   private static final float сТо = 0.5F;
   private static final String сТЪ = new String("Хотбар");
   private static final float сТй = 90.0F;
   private static final float сТЯ = 11.0F;
   private static final float сТЦ = 106.0F;
   private static final float сТ4 = 14.0F;
   private static final String сТя = new String("Инвентарь");
   private static final float сТ5 = 11.0F;
   private static final float сТэ = 16.0F;
   private static final String сТ2 = new String("collect-layout");
   private static final float сТ6 = 16.0F;
   private static final float сТ8 = 448.0F;
   private static final float сТю = 54.0F;
   private static final float сТм = 528.0F;
   private static final float сТь = 36.0F;
   private static final String сТи = new String("Собрать");
   private static final String сТе = new String("Раскладка");
   private static final float сТМ = 18.0F;
   private static final float сТч = 16.0F;
   private static final float сТп = 12.0F;
   private static final String сТЫ = new String("Что кладём");
   private static final float сТ诶 = 18.0F;
   private static final float сТБ = 34.0F;
   private static final float сТ西 = 16.0F;
   private static final String сТК = new String("Выбери предмет и нажми слот");
   private static final float сТ弟 = 212.0F;
   private static final float сТО = 12.0F;
   private static final float сТВ = 18.0F;
   private static final float сТЬ = 56.0F;
   private static final float сТУ = 12.0F;
   private static final float сТб = 18.0F;
   private static final float сТС = 76.0F;
   private static final float сТд = 212.0F;
   private static final float сТИ = 90.0F;
   private static final float сТ9 = 288.0F;
   private static final String сТк = new String("Сначала отметь предметы");
   private static final float сТ3 = 18.0F;
   private static final float сТ衣 = 13.0F;
   private static final float сТХ = 14.0F;
   private static final float сТ1 = 220.0F;
   private static final float сТн = 36.0F;
   private static final float сТ_ = 16.0F;
   private static final double сТ0 = 216.0;
   private static final double сТу = 36.0;
   private static final float сТI = 16.0F;
   private static final float сТы = 216.0F;
   private static final float сТш = 36.0F;
   private static final float сТц = 24.0F;
   private static final float сЧЕ = 6.0F;
   private static final float сЧЗ = 24.0F;
   private static final float сЧН = 24.0F;
   private static final float сЧЩ = 158.0F;
   private static final float сЧа = 13.0F;
   private static final float сЧс = 56.0F;
   private static final float сЧх = 18.0F;
   private static final float сЧ必 = 13.0F;
   private static final float сЧП = 16.0F;
   private static final float сЧф = 216.0F;
   private static final float сЧл = 36.0F;
   private static final float сЧД = 100.0F;
   private static final String сЧШ = new String("back");
   private static final float сЧР = 18.0F;
   private static final float сЧз = 448.0F;
   private static final float сЧр = 54.0F;
   private static final float сЧГ = 36.0F;
   private static final String сЧт = new String("Назад");
   private static final String сЧА = new String("remember");
   private static final float сЧг = 30.0F;
   private static final float сЧЖ = 448.0F;
   private static final float сЧЭ = 54.0F;
   private static final float сЧЙ = 36.0F;
   private static final String сЧФ = new String("Запомнить");
   private static final float сЧЮ = 0.1F;
   private static final float сЧъ = 0.12F;
   private static final float сЧЛ = 0.55F;
   private static final float сЧO = 8.0F;
   private static final float сЧТ = 0.5F;
   private static final float сЧЧ = 0.5F;
   private static final float сЧв = 4.0F;
   private static final float сЧж = 10.0F;
   private static final float сЧщ = 12.0F;
   private static final float сЧ7 = 8.0F;
   private static final double сЧl = 110.0;
   private static final float сЧо = 0.12F;
   private static final float сЧЪ = 0.14F;
   private static final float сЧй = 8.0F;
   private static final float сЧЯ = 24.0F;
   private static final float сЧЦ = 22.0F;
   private static final float сЧ4 = 20.0F;
   private static final double сЧя = 255.0;
   private static final float сЧ5 = 20.0F;
   private static final float сЧэ = 20.0F;
   private static final float сЧ2 = 0.85F;
   private static final float сЧ6 = 0.15F;
   private static final float сЧ8 = 0.28F;
   private static final float сЧю = 0.16F;
   private static final float сЧм = 8.0F;
   private static final float сЧь = 13.0F;
   private static final float сЧи = 0.5F;
   private static final float сЧе = 0.5F;
   private static final float сЧМ = 8.0F;
   private static final float сЧч = 0.22F;
   private static final float сЧп = 0.2F;
   private static final float сЧЫ = 14.0F;
   private static final float сЧ诶 = 0.5F;
   private static final float сЧБ = 0.5F;
   private static final float сЧ西 = 508.0F;
   private static final float сЧК = 224.0F;
   private static final float сЧ弟 = 90.0F;
   private static final double сЧО = 180.0;
   private static final double сЧВ = 252.0;
   private static final float сЧЬ = 24.0F;
   private static final float сЧУ = 560.0F;
   private static final float сЧб = 14.0F;
   private static final float сЧС = 50.0F;
   private static final float сЧд = 70.0F;
   private static final double сЧИ = 120.0;
   private static final double сЧ9 = 36.0;
   private static final float сЧк = 560.0F;
   private static final float сЧ3 = 14.0F;
   private static final float сЧ衣 = 90.0F;
   private static final double сЧХ = 248.0;
   private static final double сЧ1 = 288.0;
   private static final float сЧн = 28.0F;
   private static final double сЧ_ = 560.0;
   private static final float сЧ0 = 52.0F;
   private static final float сЧу = 560.0F;
   private static final float сЧI = 14.0F;
   private static final float сЧы = 202.0F;
   private static final double сЧш = 248.0;
   private static final double сЧц = 228.0;
   private static final float свЕ = 24.0F;
   private static final float свЗ = 102.0F;
   private static final float свН = 448.0F;
   private static final float свЩ = 78.0F;
   private static final float сва = 0.016666668F;
   private static final float свс = 1.0E9F;
   private static final float свх = 0.05F;
   private static final float св必 = 8.0F;
   private static final float свП = 508.0F;
   private static final float свф = 224.0F;
   private static final float свл = 11.0F;

   private void card(float var1, float var2, float var3, float var4) {
      GuiRenderContext.drawShadow(var1, var2, var3, var4, 24.0F, ThemeEditor.Я(ThemeColorRole.SHADOW));
      if (ClickGuiConfig.getQuality() > 0) {
         GuiRenderContext.drawBlur(var1, var2, var3, var4, 22.0F, 20.0F, ColorUtils.packArgb(255, 255, 255, 255.0));
      }

      GuiRenderContext.drawRoundedRect(var1, var2, var3, var4, 20.0F, ThemeEditor.Я(ThemeColorRole.BACKGROUND));
      GuiRenderContext.drawOutline(var1, var2, var3, var4, 1.0F, 20.0F, ThemeEditor.Я(ThemeColorRole.OUTLINE));
   }

   private float gridTop() {
      return this.Нн + 102.0F;
   }

   private boolean inside(double var1, double var3, double var5, double var7, double var9, double var11) {
      return var1 >= var5 && var1 <= var5 + var9 && var3 >= var7 && var3 <= var7 + var11;
   }

   private int text() {
      return ThemeEditor.Я(ThemeColorRole.TEXT);
   }

   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      GuiRenderContext.setMatrix(new Matrix4f());
      GuiRenderContext.disableScissor();
      this.У.update(1.0F);
      this.б.update(this.ЗЧ ? 1.0F : 0.0F);
      float var5 = Math.clamp(this.У.getValue(), 0.0F, 1.0F);
      float var6 = (float)DoubleEasings.BACK_OUT.к((double)var5);
      float var7 = (float)this.minecraft.getWindow().getScreenWidth();
      float var8 = (float)this.minecraft.getWindow().getScreenHeight();
      float var9 = 1016.0F;
      float var10 = Math.min(1.0F, Math.min((var7 - 32.0F) / var9, (var8 - 32.0F) / 448.0F));
      this.Н0 = var10 * (0.94F + 0.06F * var6);
      float var11 = this.ЗЧ ? (1.0F - this.б.getValue()) * 12.0F : this.б.getValue() * -12.0F;
      this.Н1 = (var7 - var9) * 0.5F + var11;
      this.Н_ = this.Н1 + 180.0F + 14.0F;
      this.Ну = 40.0F;
      this.НI = 28.0F;
      this.Ны = 6.0F;
      this.Нн = (var8 - 448.0F) * 0.5F + (1.0F - var5) * 14.0F;
      Vector2f var12 = ScreenProjection.transformPixelPosition((float)var2, (float)var3);
      Vector2f var13 = this.logicalMouse(var12.x, var12.y);
      List var14 = this.autoInventoryModule.р5();
      if ((
            this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k == null
               || !var14.contains(this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k)
         )
         && !var14.isEmpty()) {
         this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k = (AutoInventoryModule.PurchaseState)var14.getFirst();
      }

      this.glideScroll();
      GuiRenderContext.setOpacity(255.0F * var5);
      ScreenProjection.scaleAroundRect(this.Н1, this.Нн, var9, 448.0F, this.Н0);
      this.card(this.Н1, this.Нн, 180.0F, 448.0F);
      if (this.ЗЧ) {
         this.card(this.mainX(), this.Нн, 560.0F, 448.0F);
         this.card(this.mainX() + 560.0F + 14.0F, this.Нн, 248.0F, 448.0F);
      } else {
         this.card(this.mainX(), this.Нн, 560.0F, 448.0F);
         this.card(this.mainX() + 560.0F + 14.0F, this.Нн, 248.0F, 448.0F);
      }

      GuiDrawing.beginBatch(SdfFonts.medium(), SdfFonts.regular(), SdfFonts.icons());
      this.drawPresets(var13.x, var13.y);
      if (this.ЗЧ) {
         this.drawLayout(var14, var13.x, var13.y);
      } else {
         this.drawCatalog(var14, var13.x, var13.y);
      }

      ScreenProjection.unscaleAroundRect(this.Н1, this.Нн, var9, 448.0F, this.Н0);
      GuiDrawing.endBatch(SdfFonts.medium(), SdfFonts.regular(), SdfFonts.icons());
      GuiRenderContext.resetOpacity();
   }

   private float width(SdfFont var1, String var2, float var3) {
      return var1.getRenderer().getWidth(var2, var3, 0.0F);
   }

   private void chip(String var1, AutoInventoryScreen.Bounds var2, String var3, float var4, float var5) {
      boolean var6 = var2.contains(var4, var5);
      float var7 = this.anim(var1, var6);
      GuiRenderContext.drawRoundedRect(
         var2.x, var2.y, var2.width, var2.height, 8.0F, ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.MAIN), 0.22F + var7 * 0.2F)
      );
      float var8 = 14.0F;
      float var9 = var2.x + (var2.width - this.width(SdfFonts.medium(), var3, var8)) * 0.5F;
      float var10 = var2.y + var2.height * 0.5F - SdfFonts.medium().getRenderer().getVerticalCenter(var8);
      this.text(SdfFonts.medium(), var3, var9, var10, var8, this.text());
   }

   public boolean charTyped(CharacterEvent var1) {
      if (!this.Зв) {
         return super.charTyped(var1);
      } else if (this.Зю.codePointCount(0, this.Зю.length()) >= 24) {
         return true;
      } else {
         String var2 = var1.codepointAsString();
         if (!var2.isEmpty() && !Character.isISOControl(var2.charAt(0))) {
            this.Зю = this.Зю + var2;
            return true;
         } else {
            return false;
         }
      }
   }

   private float anim(String var1, boolean var2) {
      TimedAnimation var3 = this.ч.computeIfAbsent(var1, var1x -> new TimedAnimation(var2 ? 1.0F : 0.0F, 11.0F, DoubleEasings.CUBIC_OUT));
      var3.update(var2 ? 1.0F : 0.0F);
      return Math.clamp(var3.getValue(), 0.0F, 1.0F);
   }

   private float mainX() {
      return this.Н_;
   }

   protected void extractBlurredBackground(GuiGraphicsExtractor var1) {
   }

   private void drawItemSlot(float var1, float var2, ItemStack var3, int var4, boolean var5, boolean var6, boolean var7, String var8) {
      float var9 = this.anim(var8, var6 && !var5);
      float var10 = this.anim(var8 + "-on", var5);
      int var11 = ColorUtils.lerpRgba(
         ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.MAIN), 0.1F + var9 * 0.12F),
         ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.MAIN), 0.55F),
         var10
      );
      GuiRenderContext.drawRoundedRect(var1, var2, this.Ну, this.Ну, 8.0F, var11);
      if (var3 != null && !var3.isEmpty()) {
         float var12 = var1 + (this.Ну - this.НI) * 0.5F;
         float var13 = var2 + (this.Ну - this.НI) * 0.5F;
         GuiRenderContext.drawFittedItem(var3, var12, var13, this.НI, this.НI);
         if (var4 > 1) {
            String var14 = String.valueOf(var4);
            GuiRenderContext.drawText(
               SdfFonts.regular(),
               var14,
               var1 + this.Ну - 4.0F - this.width(SdfFonts.regular(), var14, 10.0F),
               var2 + this.Ну - 12.0F,
               10,
               var7 ? this.text() : this.muted()
            );
         }

         if (!var7) {
            GuiRenderContext.drawRoundedRect(var1, var2, this.Ну, this.Ну, 8.0F, ColorUtils.packArgb(0, 0, 0, 110.0));
         }
      }
   }

   private void drawLayout(List<AutoInventoryModule.PurchaseState> var1, float var2, float var3) {
      float var4 = this.mainX();
      float var5 = this.mainX() + 560.0F + 14.0F;
      this.text(SdfFonts.regular(), Localization.translate(сТр), var4 + 16.0F, this.Нн + 16.0F, 12.0F, this.muted());
      this.text(SdfFonts.medium(), Localization.translate(сТг), var4 + 16.0F, this.Нн + 34.0F, 16.0F, this.text());
      this.text(SdfFonts.regular(), this.fit(Localization.translate(сТФ), 528.0F, 12.0F), var4 + 16.0F, this.Нн + 56.0F, 12.0F, this.muted());
      this.rule(var4 + 16.0F, this.Нн + 76.0F, 528.0F);
      this.西.clear();
      this.Б.clear();
      AutoInventoryModule.DurabilityEntry[] var6 = this.autoInventoryModule.method_4f__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2kArray1();
      float var7 = this.Ну + this.Ны;
      float var8 = 9.0F * this.Ну + 8.0F * this.Ны;
      float var9 = var4 + (560.0F - var8) * 0.5F;
      float var10 = this.Ны;
      this.text(SdfFonts.regular(), Localization.translate(сТЪ), var9, this.Нн + 90.0F, 11.0F, this.muted());
      float var11 = this.Нн + 106.0F;

      for (int var12 = 0; var12 < 9; var12++) {
         this.drawTemplateSlot(var6, var12, var9 + (float)var12 * var7, var11, var2, var3);
      }

      float var22 = var11 + this.Ну + 14.0F;
      this.text(SdfFonts.regular(), Localization.translate(сТя), var9, var22, 11.0F, this.muted());
      float var13 = var22 + 16.0F;

      for (int var14 = 0; var14 < 27; var14++) {
         this.drawTemplateSlot(var6, var14 + 9, var9 + (float)(var14 % 9) * var7, var13 + (float)(var14 / 9) * (this.Ну + var10), var2, var3);
      }

      this.field_417__wyREtvEYggyp9Rkk_pduXRjrsn4rvZa9y_8ama8k = this.button(
         сТ2, var4 + 16.0F, this.Нн + 448.0F - 54.0F, 528.0F, 36.0F, Localization.translate(сТи), true, var2, var3
      );
      this.text(SdfFonts.regular(), Localization.translate(сТе), var5 + 18.0F, this.Нн + 16.0F, 12.0F, this.muted());
      this.text(SdfFonts.medium(), Localization.translate(сТЫ), var5 + 18.0F, this.Нн + 34.0F, 16.0F, this.text());
      this.text(SdfFonts.regular(), this.fit(Localization.translate(сТК), 212.0F, 12.0F), var5 + 18.0F, this.Нн + 56.0F, 12.0F, this.muted());
      this.rule(var5 + 18.0F, this.Нн + 76.0F, 212.0F);
      float var23 = this.Нн + 90.0F;
      float var15 = 288.0F;
      List var16 = this.enabled(var1);
      float var17 = (float)Math.max(0, var16.size() * 42 - 6);
      this.ЩЩ = Math.min(0.0F, var15 - var17);
      this.ЩН = Math.clamp(this.ЩН, this.ЩЩ, 0.0F);
      this.ЩЗ = Math.clamp(this.ЩЗ, this.ЩЩ, 0.0F);
      if (var16.isEmpty()) {
         this.text(SdfFonts.regular(), Localization.translate(сТк), var5 + 18.0F, var23, 13.0F, this.muted());
      } else {
         this.pushLocalScissor(var5 + 14.0F, var23, 220.0F, var15);

         for (int var18 = 0; var18 < var16.size(); var18++) {
            AutoInventoryModule.PurchaseState var19 = (AutoInventoryModule.PurchaseState)var16.get(var18);
            float var20 = var23 + (float)(var18 * 42) + this.ЩЗ;
            if (!(var20 + 36.0F < var23) && !(var20 > var23 + var15)) {
               boolean var21 = this.inside((double)var2, (double)var3, (double)(var5 + 16.0F), (double)var20, 216.0, 36.0);
               this.paintRow(
                  "lay-" + var19.еН(), var5 + 16.0F, var20, 216.0F, 36.0F, var19 == this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k, var21
               );
               GuiRenderContext.drawFittedItem(var19.у(), var5 + 24.0F, var20 + 6.0F, 24.0F, 24.0F);
               GuiRenderContext.drawText(
                  SdfFonts.regular(),
                  this.fit(var19.еН(), 158.0F, 13.0F),
                  var5 + 56.0F,
                  var20 + 18.0F - SdfFonts.regular().getRenderer().getVerticalCenter(13.0F),
                  13,
                  this.text()
               );
               this.西.add(new AutoInventoryScreen.ItemHit(new AutoInventoryScreen.Bounds(var5 + 16.0F, var20, 216.0F, 36.0F), var19));
            }
         }

         GuiRenderContext.popScissor();
      }

      float var24 = 100.0F;
      this.必 = this.button(сЧШ, var5 + 18.0F, this.Нн + 448.0F - 54.0F, var24, 36.0F, Localization.translate(сЧт), false, var2, var3);
      this.П = this.button(сЧА, var5 + 30.0F + var24, this.Нн + 448.0F - 54.0F, var24, 36.0F, Localization.translate(сЧФ), true, var2, var3);
      this.field_41d__wyREtvEYggyp9Rkk_pduXRjrsn4rvZa9y_8ama8k = null;
      this.Щ = this.а = this.с = this.х = null;
   }

   private void text(SdfFont var1, String var2, float var3, float var4, float var5, int var6) {
      GuiDrawing.drawText(var1, var2, var3, var4, (int)var5, var6);
   }

   private int muted() {
      return ThemeEditor.Я(ThemeColorRole.SUR_TEXT);
   }

   private void drawPresets(float var1, float var2) {
      this.text(SdfFonts.regular(), Localization.translate(сЛЕ), this.Н1 + 16.0F, this.Нн + 16.0F, 12.0F, this.muted());
      this.text(SdfFonts.medium(), Localization.translate(сЛа), this.Н1 + 16.0F, this.Нн + 34.0F, 16.0F, this.text());
      this.rule(this.Н1 + 16.0F, this.Нн + 60.0F, 148.0F);
      this.text(SdfFonts.regular(), Localization.translate(сЛД), this.Н1 + 16.0F, this.Нн + 68.0F, 11.0F, this.muted());
      float var3 = this.Нн + 90.0F;
      float var4 = 252.0F;
      List var5 = this.autoInventoryModule.рЧ();
      float var6 = (float)Math.max(0, var5.size() * 40 - 6);
      this.Щх = Math.min(0.0F, var4 - var6);
      this.Щс = Math.clamp(this.Щс, this.Щх, 0.0F);
      this.Ща = Math.clamp(this.Ща, this.Щх, 0.0F);
      this.К.clear();
      if (var5.isEmpty()) {
         this.text(SdfFonts.regular(), Localization.translate(сЛт), this.Н1 + 16.0F, var3 + 8.0F, 12.0F, this.muted());
      } else {
         this.pushLocalScissor(this.Н1 + 12.0F, var3, 156.0F, var4);

         for (int var7 = 0; var7 < var5.size(); var7++) {
            AutoInventoryModule.ScanGroup var8 = (AutoInventoryModule.ScanGroup)var5.get(var7);
            float var9 = var3 + (float)(var7 * 40) + this.Ща;
            if (!(var9 + 34.0F < var3) && !(var9 > var3 + var4)) {
               boolean var10 = this.inside((double)var1, (double)var2, (double)(this.Н1 + 14.0F), (double)var9, 152.0, 34.0);
               boolean var11 = var8.method_431__String_10kvj7p().equals(this.Зм);
               float var12 = this.anim("preset-h-" + var8.method_431__String_10kvj7p(), var10);
               float var13 = this.anim("preset-s-" + var8.method_431__String_10kvj7p(), var11);
               int var14 = ColorUtils.lerpRgba(
                  ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.MAIN), 0.16F + var12 * 0.16F), ThemeEditor.Я(ThemeColorRole.MAIN), var13
               );
               GuiRenderContext.drawRoundedRect(this.Н1 + 14.0F, var9, 152.0F, 34.0F, 8.0F, var14);
               GuiRenderContext.drawText(
                  SdfFonts.regular(),
                  this.fit(var8.method_431__String_10kvj7p(), 132.0F, 13.0F),
                  this.Н1 + 26.0F,
                  var9 + 17.0F - SdfFonts.regular().getRenderer().getVerticalCenter(13.0F),
                  13,
                  this.text()
               );
               this.К
                  .add(new AutoInventoryScreen.NameHit(new AutoInventoryScreen.Bounds(this.Н1 + 14.0F, var9, 152.0F, 34.0F), var8.method_431__String_10kvj7p()));
            }
         }

         GuiRenderContext.popScissor();
      }

      float var15 = this.Нн + 448.0F - 92.0F;
      this.ф = new AutoInventoryScreen.Bounds(this.Н1 + 14.0F, var15, 152.0F, 32.0F);
      boolean var16 = this.ф.contains(var1, var2);
      float var17 = this.anim(сЛ8, this.Зв || var16);
      GuiRenderContext.drawRoundedRect(
         this.ф.x,
         this.ф.y,
         this.ф.width,
         this.ф.height,
         8.0F,
         ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.MAIN), this.Зв ? 0.34F : 0.14F + var17 * 0.1F)
      );
      String var18 = this.Зю.isEmpty() && !this.Зв ? Localization.translate(сЛе) : this.Зю;
      if (this.Зв && System.currentTimeMillis() / 450L % 2L == 0L) {
         var18 = var18 + "|";
      }

      this.text(
         SdfFonts.regular(),
         this.fit(var18, 128.0F, 12.0F),
         this.ф.x + 12.0F,
         this.ф.y + 16.0F - SdfFonts.regular().getRenderer().getVerticalCenter(12.0F),
         12.0F,
         this.Зю.isEmpty() && !this.Зв ? this.muted() : this.text()
      );
      this.л = this.button(сЛ弟, this.Н1 + 14.0F, this.Нн + 448.0F - 52.0F, 152.0F, 34.0F, Localization.translate(сЛС), true, var1, var2);
   }

   private float gridHeight() {
      return Math.max(0.0F, this.Нн + 448.0F - 78.0F - this.gridTop());
   }

   private void paintRow(String var1, float var2, float var3, float var4, float var5, boolean var6, boolean var7) {
      float var8 = this.anim(var1, var7 && !var6);
      float var9 = this.anim(var1 + "-on", var6);
      int var10 = ColorUtils.lerpRgba(
         ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.MAIN), 0.12F + var8 * 0.14F), ThemeEditor.Я(ThemeColorRole.MAIN), var9
      );
      GuiRenderContext.drawRoundedRect(var2, var3, var4, var5, 8.0F, var10);
   }

   public AutoInventoryScreen(AutoInventoryModule autoInventoryModule) {
      super(Component.literal(съэ));
      this.autoInventoryModule = autoInventoryModule;
   }

   private void glideScroll() {
      long var1 = System.nanoTime();
      float var3 = this.Ем == 0L ? 0.016666668F : Math.clamp((float)(var1 - this.Ем) / 1.0E9F, 0.0F, 0.05F);
      this.Ем = var1;
      float var4 = 1.0F - (float)Math.exp((double)(-var3 * 8.0F));
      this.Нш = this.Нш + (this.Нц - this.Нш) * var4;
      this.ЩЗ = this.ЩЗ + (this.ЩН - this.ЩЗ) * var4;
      this.Ща = this.Ща + (this.Щс - this.Ща) * var4;
   }

   public boolean keyPressed(KeyEvent var1) {
      if (!this.Зв) {
         return super.keyPressed(var1);
      } else if (var1.key() == 256) {
         this.Зв = false;
         return true;
      } else if (var1.key() == 259) {
         if (!this.Зю.isEmpty()) {
            this.Зю = this.Зю.substring(0, this.Зю.offsetByCodePoints(this.Зю.length(), -1));
         }

         return true;
      } else if (var1.key() != 257 && var1.key() != 335) {
         return true;
      } else {
         this.commitPreset();
         return true;
      }
   }

   public void clearFocus() {
   }

   private void pushLocalScissor(float var1, float var2, float var3, float var4) {
      float var5 = this.Н1 + 508.0F;
      float var6 = this.Нн + 224.0F;
      GuiRenderContext.pushScissor(var5 + (var1 - var5) * this.Н0, var6 + (var2 - var6) * this.Н0, var3 * this.Н0, var4 * this.Н0);
   }

   public boolean isPauseScreen() {
      return false;
   }

   public void onClose() {
      if (this.Зв) {
         this.Зв = false;
      } else if (this.ЗЧ) {
         this.ЗЧ = false;
      } else {
         if (this.autoInventoryModule.O9() > 0 && !this.autoInventoryModule.БФ()) {
            this.autoInventoryModule.method_35_429();
         }

         super.onClose();
      }
   }

   private AutoInventoryScreen.Bounds button(String var1, float var2, float var3, float var4, float var5, String var6, boolean var7, float var8, float var9) {
      boolean var10 = this.inside((double)var8, (double)var9, (double)var2, (double)var3, (double)var4, (double)var5);
      float var11 = this.anim(var1, var10);
      int var12 = ThemeEditor.Я(ThemeColorRole.MAIN);
      int var13 = var7 ? ColorUtils.withOpacity(var12, 0.85F + var11 * 0.15F) : ColorUtils.withOpacity(var12, 0.28F + var11 * 0.16F);
      GuiRenderContext.drawRoundedRect(var2, var3, var4, var5, 8.0F, var13);
      float var14 = 13.0F;
      float var15 = this.width(SdfFonts.regular(), var6, var14);
      this.text(
         SdfFonts.regular(),
         var6,
         var2 + (var4 - var15) * 0.5F,
         var3 + var5 * 0.5F - SdfFonts.regular().getRenderer().getVerticalCenter(var14),
         var14,
         var7 ? ThemeEditor.Я(ThemeColorRole.CATEGORY_TEXT) : this.text()
      );
      return new AutoInventoryScreen.Bounds(var2, var3, var4, var5);
   }

   private void drawCatalog(List<AutoInventoryModule.PurchaseState> var1, float var2, float var3) {
      float var4 = this.mainX();
      this.text(SdfFonts.regular(), Localization.translate(сЛд), var4 + 16.0F, this.Нн + 16.0F, 12.0F, this.muted());
      this.text(SdfFonts.medium(), сЛ3, var4 + 16.0F, this.Нн + 32.0F, 16.0F, this.text());
      this.text(SdfFonts.regular(), this.fit(Localization.translate(сЛн), 528.0F, 12.0F), var4 + 16.0F, this.Нн + 54.0F, 12.0F, this.muted());
      this.rule(var4 + 16.0F, this.Нн + 74.0F, 528.0F);
      this.drawGrid(var1, var2, var3);
      float var5 = this.Нн + 448.0F - 54.0F;
      float var6 = 258.0F;
      this.field_417__wyREtvEYggyp9Rkk_pduXRjrsn4rvZa9y_8ama8k = this.button(
         сOа, var4 + 16.0F, var5, var6, 36.0F, Localization.translate(сO必), true, var2, var3
      );
      this.field_41d__wyREtvEYggyp9Rkk_pduXRjrsn4rvZa9y_8ama8k = this.button(
         сOП, var4 + 16.0F + var6 + 12.0F, var5, var6, 36.0F, Localization.translate(сOШ), false, var2, var3
      );
      this.drawSelection(var2, var3);
   }

   private Vector2f logicalMouse(float var1, float var2) {
      float var3 = this.Н1 + 508.0F;
      float var4 = this.Нн + 224.0F;
      return new Vector2f(var3 + (var1 - var3) / this.Н0, var4 + (var2 - var4) / this.Н0);
   }

   private boolean contains(AutoInventoryScreen.Bounds var1, Vector2f var2) {
      return var1 != null && var1.contains(var2.x, var2.y);
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      Vector2f var9 = ScreenProjection.guiToPixels(var1, var3);
      Vector2f var10 = this.logicalMouse(var9.x, var9.y);
      if (this.inside((double)var10.x, (double)var10.y, (double)this.Н1, (double)(this.Нн + 90.0F), 180.0, 252.0)) {
         this.Щс = Math.clamp(this.Щс + (float)var7 * 24.0F, this.Щх, 0.0F);
         return true;
      } else if (!this.ЗЧ
         && this.inside((double)var10.x, (double)var10.y, (double)(this.mainX() + 560.0F + 14.0F + 50.0F), (double)(this.Нн + 70.0F), 120.0, 36.0)
         && this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k != null) {
         this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k
            .Ки(this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k.Гl() + (var7 > 0.0 ? 1 : -1));
         return true;
      } else if (this.ЗЧ && this.inside((double)var10.x, (double)var10.y, (double)(this.mainX() + 560.0F + 14.0F), (double)(this.Нн + 90.0F), 248.0, 288.0)) {
         this.ЩН = Math.clamp(this.ЩН + (float)var7 * 28.0F, this.ЩЩ, 0.0F);
         return true;
      } else {
         if (!this.ЗЧ && this.inside((double)var10.x, (double)var10.y, (double)this.mainX(), (double)this.gridTop(), 560.0, (double)this.gridHeight())) {
            this.Нц = Math.clamp(this.Нц + (float)var7 * 52.0F, this.ЩЕ, 0.0F);
         }

         if (!this.ЗЧ && this.inside((double)var10.x, (double)var10.y, (double)(this.mainX() + 560.0F + 14.0F), (double)(this.Нн + 202.0F), 248.0, 228.0)) {
            this.ЩН = Math.clamp(this.ЩН + (float)var7 * 24.0F, this.ЩЩ, 0.0F);
         }

         return true;
      }
   }

   private void drawGrid(List<AutoInventoryModule.PurchaseState> var1, float var2, float var3) {
      float var4 = 9.0F * this.Ну + 8.0F * this.Ны;
      float var5 = this.mainX() + (560.0F - var4) * 0.5F;
      float var6 = this.gridTop();
      float var7 = this.gridHeight();
      float var8 = (float)Math.ceil((double)var1.size() / 9.0);
      float var9 = Math.max(0.0F, var8 * (this.Ну + this.Ны) - this.Ны);
      this.ЩЕ = Math.min(0.0F, var7 - var9);
      this.Нц = Math.clamp(this.Нц, this.ЩЕ, 0.0F);
      this.Нш = Math.clamp(this.Нш, this.ЩЕ, 0.0F);
      this.field_41d__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k = null;
      this.Б.clear();
      this.pushLocalScissor(var5, var6, var4, var7);

      for (int var10 = 0; var10 < var1.size(); var10++) {
         AutoInventoryModule.PurchaseState var11 = var1.get(var10);
         float var12 = var5 + (float)(var10 % 9) * (this.Ну + this.Ны);
         float var13 = var6 + (float)(var10 / 9) * (this.Ну + this.Ны) + this.Нш;
         if (!(var13 + this.Ну < var6) && !(var13 > var6 + var7)) {
            boolean var14 = this.inside((double)var2, (double)var3, (double)var12, (double)var13, (double)this.Ну, (double)this.Ну);
            if (var14) {
               this.field_41d__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k = var11;
            }

            this.drawItemSlot(
               var12,
               var13,
               var11.у(),
               var11.Гl(),
               var11 == this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k,
               var14,
               var11.Ыя(),
               "item-" + var11.еН()
            );
            this.Б.add(new AutoInventoryScreen.EntryHit(new AutoInventoryScreen.Bounds(var12, var13, this.Ну, this.Ну), var11, -1));
         }
      }

      GuiRenderContext.popScissor();
   }

   private boolean layoutClicked(Vector2f var1, int var2) {
      if (var2 == 0) {
         if (this.contains(this.必, var1)) {
            this.ЗЧ = false;
            return true;
         }

         if (this.contains(this.П, var1)) {
            this.autoInventoryModule.method_35_43a();
            return true;
         }

         if (this.contains(this.field_417__wyREtvEYggyp9Rkk_pduXRjrsn4rvZa9y_8ama8k, var1)) {
            this.onClose();
            return true;
         }

         for (AutoInventoryScreen.ItemHit var4 : this.西) {
            if (var4.bounds.contains(var1.x, var1.y)) {
               this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k = var4.entry;
               return true;
            }
         }

         for (AutoInventoryScreen.EntryHit var7 : this.Б) {
            if (var7.index >= 0
               && var7.bounds.contains(var1.x, var1.y)
               && this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k != null
               && this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k.Ыя()) {
               this.autoInventoryModule
                  .I(
                     var7.index,
                     this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k.у(),
                     this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k.еН()
                  );
               this.autoInventoryModule.с(var7.index, this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k.Гl() - 1);
               return true;
            }
         }
      }

      if (var2 == 1) {
         for (AutoInventoryScreen.EntryHit var8 : this.Б) {
            if (var8.index >= 0 && var8.bounds.contains(var1.x, var1.y)) {
               this.autoInventoryModule.рК(var8.index);
               return true;
            }
         }
      }

      return true;
   }

   private void commitPreset() {
      String var1 = this.Зю.trim();
      if (!var1.isEmpty()) {
         this.autoInventoryModule.рХ(var1);
         this.Зм = var1;
         this.Зю = "";
         this.Зв = false;
      }
   }

   private void drawTemplateSlot(AutoInventoryModule.DurabilityEntry[] var1, int var2, float var3, float var4, float var5, float var6) {
      AutoInventoryModule.DurabilityEntry var7 = var1[var2];
      boolean var8 = this.inside((double)var5, (double)var6, (double)var3, (double)var4, (double)this.Ну, (double)this.Ну);
      if (var7 == null) {
         this.drawItemSlot(var3, var4, ItemStack.EMPTY, 0, false, var8, true, "tpl-" + var2);
      } else {
         this.drawItemSlot(var3, var4, var7.stack(), var7.count(), false, var8, true, "tpl-" + var2);
      }

      this.Б.add(new AutoInventoryScreen.EntryHit(new AutoInventoryScreen.Bounds(var3, var4, this.Ну, this.Ну), null, var2));
   }

   private void rule(float var1, float var2, float var3) {
      GuiRenderContext.drawRoundedRect(var1, var2, Math.max(0.0F, var3), 1.0F, 0.0F, ThemeEditor.Я(ThemeColorRole.LINE));
   }

   private void drawSelection(float var1, float var2) {
      float var3 = this.mainX() + 560.0F + 14.0F;
      this.text(SdfFonts.regular(), Localization.translate(сOЖ), var3 + 18.0F, this.Нн + 16.0F, 12.0F, this.muted());
      String var4 = this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k == null
         ? Localization.translate(сOЮ)
         : this.fit(this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k.еН(), 208.0F, 16.0F);
      this.text(SdfFonts.medium(), var4, var3 + 18.0F, this.Нн + 36.0F, 16.0F, this.text());
      this.rule(var3 + 18.0F, this.Нн + 60.0F, 212.0F);
      this.Щ = this.а = this.с = this.х = null;
      this.西.clear();
      if (this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k != null) {
         float var5 = 22.0F;
         float var6 = this.Нн + 86.0F;
         GuiRenderContext.drawFittedItem(this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k.у(), var3 + 18.0F, var6, var5, var5);
         float var7 = 26.0F;
         float var8 = var6 + (var5 - var7) * 0.5F;
         this.Щ = new AutoInventoryScreen.Bounds(var3 + 58.0F, var8, var7, var7);
         this.а = new AutoInventoryScreen.Bounds(var3 + 128.0F, var8, var7, var7);
         this.chip(сO4, this.Щ, сOя, var1, var2);
         String var9 = String.valueOf(this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k.Гl());
         this.text(
            SdfFonts.medium(),
            var9,
            var3 + 106.0F - this.width(SdfFonts.medium(), var9, 14.0F) * 0.5F,
            var8 + var7 * 0.5F - SdfFonts.medium().getRenderer().getVerticalCenter(14.0F),
            14.0F,
            this.text()
         );
         this.chip(сOм, this.а, сOь, var1, var2);
         this.с = this.button(
            сOи,
            var3 + 18.0F,
            this.Нн + 116.0F,
            212.0F,
            32.0F,
            this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k.Ыя() ? Localization.translate(сOЫ) : Localization.translate(сO诶),
            this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k.Ыя(),
            var1,
            var2
         );
         this.х = this.button(
            сOБ,
            var3 + 18.0F,
            this.Нн + 156.0F,
            212.0F,
            32.0F,
            this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k.Ый() ? Localization.translate(сOВ) : Localization.translate(сOЬ),
            this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k.Ый(),
            var1,
            var2
         );
      }

      float var14 = this.Нн + 202.0F;
      float var15 = 228.0F;
      List var16 = this.enabled(this.autoInventoryModule.р5());
      float var17 = (float)Math.max(0, var16.size() * 40 - 8);
      this.ЩЩ = Math.min(0.0F, var15 - var17);
      this.ЩН = Math.clamp(this.ЩН, this.ЩЩ, 0.0F);
      this.ЩЗ = Math.clamp(this.ЩЗ, this.ЩЩ, 0.0F);
      if (var16.isEmpty()) {
         this.text(SdfFonts.regular(), Localization.translate(сOС), var3 + 18.0F, var14 + 8.0F, 12.0F, this.muted());
      } else {
         this.pushLocalScissor(var3 + 14.0F, var14, 220.0F, var15);

         for (int var18 = 0; var18 < var16.size(); var18++) {
            AutoInventoryModule.PurchaseState var10 = (AutoInventoryModule.PurchaseState)var16.get(var18);
            float var11 = var14 + (float)(var18 * 40) + this.ЩЗ;
            if (!(var11 + 32.0F < var14) && !(var11 > var14 + var15)) {
               boolean var12 = this.inside((double)var1, (double)var2, (double)(var3 + 14.0F), (double)var11, 220.0, 32.0);
               this.paintRow(
                  "set-" + var10.еН(), var3 + 14.0F, var11, 220.0F, 32.0F, var10 == this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k, var12
               );
               GuiRenderContext.drawFittedItem(var10.у(), var3 + 20.0F, var11 + 6.0F, 20.0F, 20.0F);
               GuiRenderContext.drawText(
                  SdfFonts.regular(),
                  this.fit(var10.еН(), 138.0F, 12.0F),
                  var3 + 46.0F,
                  var11 + 16.0F - SdfFonts.regular().getRenderer().getVerticalCenter(12.0F),
                  12,
                  this.text()
               );
               String var13 = "×" + var10.Гl();
               GuiRenderContext.drawText(
                  SdfFonts.regular(),
                  var13,
                  var3 + 248.0F - 36.0F - this.width(SdfFonts.regular(), var13, 12.0F),
                  var11 + 16.0F - SdfFonts.regular().getRenderer().getVerticalCenter(12.0F),
                  12,
                  this.muted()
               );
               this.西.add(new AutoInventoryScreen.ItemHit(new AutoInventoryScreen.Bounds(var3 + 14.0F, var11, 220.0F, 32.0F), var10));
            }
         }

         GuiRenderContext.popScissor();
      }
   }

   private List<AutoInventoryModule.PurchaseState> enabled(List<AutoInventoryModule.PurchaseState> var1) {
      ArrayList var2 = new ArrayList();

      for (AutoInventoryModule.PurchaseState var4 : var1) {
         if (var4.Ыя()) {
            var2.add(var4);
         }
      }

      return var2;
   }

   private String fit(String var1, float var2, float var3) {
      if (var1 == null) {
         return "";
      } else if (this.width(SdfFonts.regular(), var1, var3) <= var2) {
         return var1;
      } else {
         String var4 = var1;

         while (var4.length() > 1 && this.width(SdfFonts.regular(), var4 + "…", var3) > var2) {
            var4 = var4.substring(0, var4.length() - 1);
         }

         return var4 + "…";
      }
   }

   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      Vector2f var3 = ScreenProjection.guiToPixels(var1.x(), var1.y());
      Vector2f var4 = this.logicalMouse(var3.x, var3.y);
      if (var1.button() == 1) {
         for (AutoInventoryScreen.NameHit var6 : this.К) {
            if (var6.bounds.contains(var4.x, var4.y)) {
               this.autoInventoryModule.рД(var6.name);
               if (var6.name.equals(this.Зм)) {
                  this.Зм = "";
               }

               return true;
            }
         }
      }

      if (var1.button() == 0) {
         if (this.contains(this.ф, var4)) {
            this.Зв = true;
            return true;
         }

         this.Зв = false;
         if (this.contains(this.л, var4)) {
            this.commitPreset();
            return true;
         }

         for (AutoInventoryScreen.NameHit var10 : this.К) {
            if (var10.bounds.contains(var4.x, var4.y)) {
               this.autoInventoryModule.рЗ(var10.name);
               this.Зм = var10.name;
               return true;
            }
         }
      }

      if (this.ЗЧ) {
         return this.layoutClicked(var4, var1.button());
      } else {
         if (var1.button() == 0) {
            if (this.contains(this.field_417__wyREtvEYggyp9Rkk_pduXRjrsn4rvZa9y_8ama8k, var4)) {
               this.onClose();
               return true;
            }

            if (this.contains(this.field_41d__wyREtvEYggyp9Rkk_pduXRjrsn4rvZa9y_8ama8k, var4)) {
               this.ЗЧ = true;
               return true;
            }

            if (this.contains(this.Щ, var4) && this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k != null) {
               this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k.Ки(this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k.Гl() - 1);
               return true;
            }

            if (this.contains(this.а, var4) && this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k != null) {
               this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k.Ки(this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k.Гl() + 1);
               return true;
            }

            if (this.contains(this.с, var4) && this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k != null) {
               this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k.К1(!this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k.Ыя());
               return true;
            }

            if (this.contains(this.х, var4) && this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k != null) {
               this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k.КУ(!this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k.Ый());
               return true;
            }

            for (AutoInventoryScreen.ItemHit var11 : this.西) {
               if (var11.bounds.contains(var4.x, var4.y)) {
                  this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k = var11.entry;
                  return true;
               }
            }

            for (AutoInventoryScreen.EntryHit var12 : this.Б) {
               if (var12.bounds.contains(var4.x, var4.y)) {
                  this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k = var12.entry;
                  return true;
               }
            }
         }

         if (var1.button() == 1 && this.field_41d__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k != null) {
            this.field_41d__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k.К1(!this.field_41d__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k.Ыя());
            this.field_417__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k = this.field_41d__AutoInventoryModule_vmRUQ1qslppjOgPO_1iysl1k;
            return true;
         } else {
            return true;
         }
      }
   }

   private static record Bounds(float x, float y, float width, float height) {
      private boolean contains(float var1, float var2) {
         return var1 >= this.x && var1 <= this.x + this.width && var2 >= this.y && var2 <= this.y + this.height;
      }
   }

   private static record EntryHit(AutoInventoryScreen.Bounds bounds, AutoInventoryModule.PurchaseState entry, int index) {
   }

   private static record ItemHit(AutoInventoryScreen.Bounds bounds, AutoInventoryModule.PurchaseState entry) {
   }

   private static record NameHit(AutoInventoryScreen.Bounds bounds, String name) {
   }
}
