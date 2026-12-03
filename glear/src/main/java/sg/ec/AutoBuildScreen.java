package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Util;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import org.joml.Vector2f;

public final class AutoBuildScreen extends Screen {
   private static final float Р5 = 1240.0F;
   private static final float Рэ = 0.0F;
   private static final float Р2 = 0.0F;
   private static final float Р6 = 0.0F;
   private static final float Р8 = 0.0F;
   private static final float Рю = 0.0F;
   private static final float Рм = 0.0F;
   private static final float Рь = 0.0F;
   private static final float Ри = 0.0F;
   private static final float Ре = 0.0F;
   private static final float РМ = 0.0F;
   private static final float Рч = 0.0F;
   private static final float Рп = 0.0F;
   private static final float РЫ = 0.0F;
   private static final float Р诶 = 0.0F;
   private static final float РБ = 0.0F;
   private static final float Р西 = 0.0F;
   private static final float РК = 0.0F;
   private static final float Р弟 = 0.0F;
   private static final float РО = 0.0F;
   private static final int зЙ = 0;
   private static final int зФ = 0;
   private static final int зЮ = 0;
   private static final int зъ = 0;
   private static final int зЛ = 0;
   private final AutoBuildModule autoBuildModule;
   private final TimedAnimation timedAnimation = new TimedAnimation(0.0F, 7.0F, DoubleEasings.CUBIC_OUT);
   private List<ScriptFileMetadata> ЗБ = List.of();
   private List<ScriptFileMetadata> З西 = List.of();
   private ScriptFileMetadata scriptFileMetadata;
   private BuildSchematic field_417__b28mlmw7vZdNZK8r_518kxh;
   private BuildSchematic.BaritoneSchematic field_417__b28mlmw7vZdNZK8r_BINcCy8oBylqjRxE_1cvsjah;
   private final List<AutoBuildScreen.ProjectedItem> ЗК = new ArrayList<>();
   private AutoBuildScreen.ProgressValue field_417__cvHADqsjv5AhF5Pt_NYaKdXDdhJvBqUQy_15ira6g;
   private boolean ПЩ = true;
   private boolean Па;
   private int зO;
   private float РВ = 1.0F;
   private boolean Пс;
   private float РЬ;
   private float РУ;
   private float Рб;
   private float РС;
   private int зТ;
   private String лщ = "";
   private boolean Пх;
   private AutoBuildScreen.SchematicTab field_417__cvHADqsjv5AhF5Pt_NvZ87cfnxkHsyHaK_cyiuom = AutoBuildScreen.SchematicTab.ALL;
   private List<AutoBuildModule.MaterialCount> З弟 = List.of();
   private long хр;
   private String л7 = "";
   private boolean П必;
   private String лl;
   private String ло;
   private float Рд;
   private float РИ;
   private float Р9 = 1.0F;
   private int зЧ;
   private static final String аз8 = new String("AutoBuild");
   private static final float азю = 7.0F;
   private static final float азм = 0.1F;
   private static final float азь = 28.0F;
   private static final float ази = 1240.0F;
   private static final float азе = 28.0F;
   private static final float азМ = 740.0F;
   private static final float азч = 1240.0F;
   private static final float азп = 0.5F;
   private static final float азЫ = 740.0F;
   private static final float аз诶 = 0.5F;
   private static final int азБ = -8748402;
   private static final int аз西 = -16777216;
   private static final double азК = 5500.0;
   private static final float аз弟 = Float.MAX_VALUE;
   private static final float азО = -Float.MAX_VALUE;
   private static final float азВ = Float.MAX_VALUE;
   private static final float азЬ = -Float.MAX_VALUE;
   private static final float азУ = 0.5F;
   private static final float азб = 0.25F;
   private static final float азС = 0.5F;
   private static final float азд = 462.0F;
   private static final float азИ = 316.0F;
   private static final float аз9 = 0.75F;
   private static final float азк = 58.0F;
   private static final float аз3 = 640.0F;
   private static final float аз衣 = 0.5F;
   private static final float азХ = 323.0F;
   private static final float аз1 = 0.5F;
   private static final float азн = 0.5F;
   private static final float аз_ = 0.25F;
   private static final float аз0 = 0.5F;
   private static final float азу = 255.0F;
   private static final int азI = -16777216;
   private static final int азы = -5453057;
   private static final float азш = 0.35F;
   private static final float азц = 0.2F;
   private static final int арЕ = 1711671568;
   private static final float арЗ = 1240.0F;
   private static final float арН = 740.0F;
   private static final float арЩ = 28.0F;
   private static final int ара = -1207959552;
   private static final float арс = 1240.0F;
   private static final float арх = 740.0F;
   private static final float ар必 = 18.0F;
   private static final float арП = 20.0F;
   private static final float арф = 1240.0F;
   private static final float арл = 740.0F;
   private static final float арД = 20.0F;
   private static final int арШ = -233629403;
   private static final float арР = 1240.0F;
   private static final float арз = 740.0F;
   private static final float арр = 20.0F;
   private static final int арГ = -12958376;
   private static final float арт = 24.0F;
   private static final float арА = 22.0F;
   private static final float арг = 46.0F;
   private static final float арЖ = 46.0F;
   private static final float арЭ = 13.0F;
   private static final float арЙ = 35.0F;
   private static final float арФ = 33.0F;
   private static final float арЮ = 25.0F;
   private static final String аръ = new String("AutoBuild");
   private static final float арЛ = 84.0F;
   private static final float арO = 20.0F;
   private static final int арТ = -986118;
   private static final String арЧ = new String("Схемотека · авто-стройка через Baritone");
   private static final float арв = 85.0F;
   private static final float арж = 50.0F;
   private static final int арщ = -6576196;
   private static final float ар7 = 1020.0F;
   private static final float арl = 26.0F;
   private static final float аро = 170.0F;
   private static final float арЪ = 34.0F;
   private static final float арй = 10.0F;
   private static final int арЯ = -15722203;
   private static final float арЦ = 1020.0F;
   private static final float ар4 = 26.0F;
   private static final float аря = 170.0F;
   private static final float ар5 = 34.0F;
   private static final float арэ = 10.0F;
   private static final int ар2 = -7944026;
   private static final float ар6 = 1034.0F;
   private static final float ар8 = 39.0F;
   private static final float арю = 8.0F;
   private static final float арм = 8.0F;
   private static final float арь = 4.0F;
   private static final int ари = -7944026;
   private static final String аре = new String("Baritone встроен");
   private static final String арМ = new String("Baritone недоступен");
   private static final float арч = 1049.0F;
   private static final float арп = 33.0F;
   private static final int арЫ = -7944026;
   private static final float ар诶 = 1194.0F;
   private static final float арБ = 26.0F;
   private static final float ар西 = 30.0F;
   private static final float арК = 34.0F;
   private static final String ар弟 = new String("×");
   private static final float арО = 24.0F;
   private static final float арВ = 84.0F;
   private static final float арЬ = 1192.0F;
   private static final int арУ = -13616564;
   private static final float арб = 24.0F;
   private static final float арС = 104.0F;
   private static final float ард = 336.0F;
   private static final float арИ = 548.0F;
   private static final float ар9 = 16.0F;
   private static final int арк = -15130321;
   private static final float ар3 = 24.0F;
   private static final float ар衣 = 104.0F;
   private static final float арХ = 336.0F;
   private static final float ар1 = 548.0F;
   private static final float арн = 16.0F;
   private static final int ар_ = -13616564;
   private static final String ар0 = new String("СХЕМОТЕКА");
   private static final float ару = 38.0F;
   private static final float арI = 116.0F;
   private static final int ары = -6576196;
   private static final float арш = 320.0F;
   private static final float арц = 111.0F;
   private static final float аГЕ = 28.0F;
   private static final float аГЗ = 26.0F;
   private static final String аГН = new String("↻");
   private static final float аГЩ = 38.0F;
   private static final float аГа = 140.0F;
   private static final float аГс = 308.0F;
   private static final float аГх = 34.0F;
   private static final float аГ必 = 9.0F;
   private static final int аГП = -15788252;
   private static final float аГф = 38.0F;
   private static final float аГл = 140.0F;
   private static final float аГД = 308.0F;
   private static final float аГШ = 34.0F;
   private static final float аГР = 9.0F;
   private static final int аГз = -13616564;
   private static final String аГр = new String("Поиск по названию или автору…");
   private static final float аГГ = 258.0F;
   private static final float аГт = 49.0F;
   private static final float аГА = 150.0F;
   private static final int аГг = -6576196;
   private static final int аГЖ = -986118;
   private static final String аГЭ = new String("×");
   private static final float аГЙ = 328.0F;
   private static final float аГФ = 148.0F;
   private static final int аГЮ = -6576196;
   private static final float аГъ = 38.0F;
   private static final float аГЛ = 108.0F;
   private static final float аГO = 94.0F;
   private static final float аГТ = 184.0F;
   private static final float аГЧ = 30.0F;
   private static final float аГв = 184.0F;
   private static final float аГж = 30.0F;
   private static final float аГщ = 8.0F;
   private static final int аГ7 = -14076085;
   private static final float аГl = 193.0F;
   private static final int аГо = -6576196;
   private static final float аГЪ = 8.0F;
   private static final float аГй = 38.0F;
   private static final float аГЯ = 224.0F;
   private static final float аГЦ = 308.0F;
   private static final float аГ4 = 404.0F;
   private static final float аГя = 12.0F;
   private static final int аГ5 = -15656667;
   private static final float аГэ = 38.0F;
   private static final float аГ2 = 224.0F;
   private static final float аГ6 = 308.0F;
   private static final float аГ8 = 404.0F;
   private static final String аГю = new String("Схем пока нет");
   private static final float аГм = 38.0F;
   private static final float аГь = 396.0F;
   private static final float аГи = 308.0F;
   private static final int аГе = -6576196;
   private static final String аГМ = new String("Кинь .json / .schem / .nbt в папку");
   private static final float аГч = 38.0F;
   private static final float аГп = 418.0F;
   private static final float аГЫ = 308.0F;
   private static final int аГ诶 = -6576196;
   private static final float аГБ = 230.0F;
   private static final float аГ西 = 60.0F;
   private static final float аГК = 54.0F;
   private static final float аГ弟 = 224.0F;
   private static final float аГО = 628.0F;
   private static final float аГВ = 38.0F;
   private static final float аГЬ = 224.0F;
   private static final float аГУ = 308.0F;
   private static final float аГб = 404.0F;
   private static final float аГС = 43.0F;
   private static final float аГд = 298.0F;
   private static final float аГИ = 54.0F;
   private static final float аГ9 = 43.0F;
   private static final float аГк = 298.0F;
   private static final float аГ3 = 54.0F;
   private static final float аГ衣 = 10.0F;
   private static final int аГХ = -13813170;
   private static final int аГ1 = -14669255;
   private static final float аГн = 43.0F;
   private static final float аГ_ = 298.0F;
   private static final float аГ0 = 54.0F;
   private static final float аГу = 10.0F;
   private static final float аГI = 52.0F;
   private static final float аГы = 12.0F;
   private static final float аГш = 30.0F;
   private static final float аГц = 30.0F;
   private static final float атЕ = 8.0F;
   private static final int атЗ = -15722203;
   private static final float атН = 59.0F;
   private static final float атЩ = 19.0F;
   private static final float ата = 17.0F;
   private static final float атс = 214.0F;
   private static final float атх = 91.0F;
   private static final float ат必 = 9.0F;
   private static final int атП = -986118;
   private static final float атф = 214.0F;
   private static final float атл = 91.0F;
   private static final float атД = 26.0F;
   private static final int атШ = -7944026;
   private static final int атР = -6576196;
   private static final String атз = new String("PUBLIC");
   private static final float атр = 274.0F;
   private static final float атГ = 9.0F;
   private static final float атт = 52.0F;
   private static final int атА = -7944026;
   private static final float атг = 283.0F;
   private static final float атЖ = 26.0F;
   private static final int атЭ = -6576196;
   private static final String атЙ = new String("Без описания");
   private static final float атФ = 392.0F;
   private static final float атЮ = 24.0F;
   private static final float атъ = 404.0F;
   private static final float атЛ = 404.0F;
   private static final float атO = 342.0F;
   private static final float атТ = 230.0F;
   private static final float атЧ = 3.0F;
   private static final float атв = 1.5F;
   private static final String атж = new String("Колесо — прокрутка · файлы лежат в Dimasik/schematics");
   private static final float атщ = 38.0F;
   private static final float ат7 = 634.0F;
   private static final int атl = -6576196;
   private static final float ато = 372.0F;
   private static final float атЪ = 104.0F;
   private static final float атй = 536.0F;
   private static final float атЯ = 548.0F;
   private static final float атЦ = 16.0F;
   private static final int ат4 = -15130321;
   private static final float атя = 372.0F;
   private static final float ат5 = 104.0F;
   private static final float атэ = 536.0F;
   private static final float ат2 = 548.0F;
   private static final float ат6 = 16.0F;
   private static final int ат8 = -13616564;
   private static final String атю = new String("3D-ПРЕДПРОСМОТР");
   private static final float атм = 386.0F;
   private static final float ать = 116.0F;
   private static final int ати = -6576196;
   private static final float ате = 778.0F;
   private static final float атМ = 111.0F;
   private static final float атч = 30.0F;
   private static final float атп = 26.0F;
   private static final String атЫ = new String("↺");
   private static final float ат诶 = 812.0F;
   private static final float атБ = 111.0F;
   private static final float ат西 = 30.0F;
   private static final float атК = 26.0F;
   private static final String ат弟 = new String("↻");
   private static final float атО = 850.0F;
   private static final float атВ = 111.0F;
   private static final float атЬ = 44.0F;
   private static final float атУ = 26.0F;
   private static final String атб = new String("1:1");
   private static final float атС = 386.0F;
   private static final float атд = 142.0F;
   private static final float атИ = 508.0F;
   private static final float ат9 = 362.0F;
   private static final float атк = 12.0F;
   private static final int ат3 = -15920097;
   private static final float ат衣 = 386.0F;
   private static final float атХ = 142.0F;
   private static final float ат1 = 508.0F;
   private static final float атн = 362.0F;
   private static final float ат_ = 12.0F;
   private static final int ат0 = -14011066;
   private static final float ату = 386.0F;
   private static final float атI = 142.0F;
   private static final float аты = 508.0F;
   private static final float атш = 362.0F;
   private static final float атц = 420.0F;
   private static final String аАЕ = new String("Выбери схему слева");
   private static final float аАЗ = 386.0F;
   private static final float аАН = 302.0F;
   private static final float аАЩ = 508.0F;
   private static final int аАа = -6576196;
   private static final String аАс = new String("Предпросмотр появится после загрузки");
   private static final float аАх = 386.0F;
   private static final float аА必 = 324.0F;
   private static final float аАП = 508.0F;
   private static final int аАф = -6576196;
   private static final String аАл = new String("Загрузка предпросмотра…");
   private static final float аАД = 386.0F;
   private static final float аАШ = 312.0F;
   private static final float аАР = 508.0F;
   private static final int аАз = -6576196;
   private static final float аАр = 20.0F;
   private static final float аАГ = 9.0F;
   private static final float аАт = 0.5F;
   private static final float аАА = 0.5F;
   private static final float аАг = 0.18F;
   private static final float аАЖ = 0.5F;
   private static final float аАЭ = 0.5F;
   private static final String аАЙ = new String(" · упрощённый вид");
   private static final float аАФ = 398.0F;
   private static final float аАЮ = 486.0F;
   private static final int аАъ = -6576196;
   private static final float аАЛ = 398.0F;
   private static final float аАO = 152.0F;
   private static final int аАТ = -2139453544;
   private static final float аАЧ = 386.0F;
   private static final float аАв = 606.0F;
   private static final float аАж = 104.0F;
   private static final float аАщ = 34.0F;
   private static final String аА7 = new String("Повернуть");
   private static final float аАl = 498.0F;
   private static final float аАо = 606.0F;
   private static final float аАЪ = 72.0F;
   private static final float аАй = 34.0F;
   private static final String аАЯ = new String("Сброс");
   private static final String аАЦ = new String("Схема не выбрана");
   private static final float аА4 = 582.0F;
   private static final float аАя = 617.0F;
   private static final int аА5 = -6576196;
   private static final float аАэ = 386.0F;
   private static final float аА2 = 514.0F;
   private static final float аА6 = 508.0F;
   private static final float аА8 = 84.0F;
   private static final float аАю = 12.0F;
   private static final int аАм = -14669255;
   private static final String аАь = new String("Нет выбранной схемы");
   private static final float аАи = 402.0F;
   private static final float аАе = 532.0F;
   private static final int аАМ = -6576196;
   private static final String аАч = new String("Выбери файл в списке слева или закинь новую схематику в папку");
   private static final float аАп = 402.0F;
   private static final float аАЫ = 556.0F;
   private static final int аА诶 = -6576196;
   private static final float аАБ = 300.0F;
   private static final float аА西 = 402.0F;
   private static final float аАК = 526.0F;
   private static final int аА弟 = -986118;
   private static final float аАО = 806.0F;
   private static final float аАВ = 526.0F;
   private static final float аАЬ = 72.0F;
   private static final float аАУ = 21.0F;
   private static final float аАб = 7.0F;
   private static final int аАС = -7944026;
   private static final String аАд = new String("PUBLIC");
   private static final float аАИ = 806.0F;
   private static final float аА9 = 531.0F;
   private static final float аАк = 72.0F;
   private static final int аА3 = -7944026;
   private static final String аА衣 = new String("неизвестен");
   private static final float аАХ = 460.0F;
   private static final float аА1 = 402.0F;
   private static final float аАн = 549.0F;
   private static final int аА_ = -6576196;
   private static final String аА0 = new String("Без описания");
   private static final float аАу = 460.0F;
   private static final float аАI = 402.0F;
   private static final float аАы = 568.0F;
   private static final int аАш = -3879203;
   private static final float аАц = 402.0F;
   private static final float агЕ = 584.0F;
   private static final int агЗ = -6576196;
   private static final float агН = 920.0F;
   private static final float агЩ = 104.0F;
   private static final float ага = 296.0F;
   private static final float агс = 548.0F;
   private static final float агх = 16.0F;
   private static final int аг必 = -15130321;
   private static final float агП = 920.0F;
   private static final float агф = 104.0F;
   private static final float агл = 296.0F;
   private static final float агД = 548.0F;
   private static final float агШ = 16.0F;
   private static final int агР = -13616564;
   private static final String агз = new String("РАЗМЕЩЕНИЕ");
   private static final float агр = 936.0F;
   private static final float агГ = 116.0F;
   private static final int агт = -6576196;
   private static final float агА = 146.0F;
   private static final String агг = new String("Привязка");
   private static final float агЖ = 176.0F;
   private static final String агЭ = new String("Дистанция");
   private static final String агЙ = new String("На игроке");
   private static final float агФ = 936.0F;
   private static final float агЮ = 184.0F;
   private static final int агъ = -9931123;
   private static final float агЛ = 206.0F;
   private static final String агO = new String("Поворот");
   private static final float агТ = 236.0F;
   private static final String агЧ = new String("Отражение");
   private static final float агв = 266.0F;
   private static final String агж = new String("Смещение X");
   private static final float агщ = 296.0F;
   private static final String аг7 = new String("Смещение Y");
   private static final float агl = 326.0F;
   private static final String аго = new String("Смещение Z");
   private static final float агЪ = 358.0F;
   private static final String агй = new String("Ломать мешающие блоки");
   private static final float агЯ = 386.0F;
   private static final String агЦ = new String("Заменять траву/снег");
   private static final float аг4 = 936.0F;
   private static final float агя = 416.0F;
   private static final float аг5 = 264.0F;
   private static final int агэ = -13616564;
   private static final String аг2 = new String("МАТЕРИАЛЫ");
   private static final float аг6 = 936.0F;
   private static final float аг8 = 428.0F;
   private static final int агю = -6576196;
   private static final float агм = 1138.0F;
   private static final float агь = 424.0F;
   private static final float аги = 70.0F;
   private static final float аге = 24.0F;
   private static final String агМ = new String("Проверить");
   private static final String агч = new String("Выбери схему");
   private static final String агп = new String("Всё есть или нечего считать");
   private static final float агЫ = 936.0F;
   private static final float аг诶 = 464.0F;
   private static final int агБ = -6576196;
   private static final float аг西 = 936.0F;
   private static final float агК = 458.0F;
   private static final float аг弟 = 262.0F;
   private static final float агО = 24.0F;
   private static final float агВ = 458.0F;
   private static final float агЬ = 608.0F;
   private static final int агУ = -7944026;
   private static final float агб = 936.0F;
   private static final float агС = 262.0F;
   private static final float агд = 22.0F;
   private static final float агИ = 6.0F;
   private static final int аг9 = -13950936;
   private static final int агк = -14997712;
   private static final float аг3 = 941.0F;
   private static final float аг衣 = 18.0F;
   private static final float агХ = 128.0F;
   private static final float аг1 = 964.0F;
   private static final float агн = 6.0F;
   private static final int аг_ = -986118;
   private static final float аг0 = 1166.0F;
   private static final float агу = 5.0F;
   private static final float агI = 18.0F;
   private static final float агы = 25.0F;
   private static final float агш = 25.0F;
   private static final float агц = 25.0F;
   private static final float аЖЕ = 1210.0F;
   private static final float аЖЗ = 458.0F;
   private static final float аЖН = 3.0F;
   private static final float аЖЩ = 1.5F;
   private static final String аЖа = new String("Зелёное — хватает, красное — не хватает");
   private static final float аЖс = 936.0F;
   private static final float аЖх = 620.0F;
   private static final int аЖ必 = -6576196;
   private static final float аЖП = 936.0F;
   private static final float аЖф = 8.0F;
   private static final int аЖл = -6576196;
   private static final float аЖД = 1084.0F;
   private static final float аЖШ = 124.0F;
   private static final float аЖР = 25.0F;
   private static final float аЖз = 1084.0F;
   private static final float аЖр = 124.0F;
   private static final float аЖГ = 25.0F;
   private static final float аЖт = 7.0F;
   private static final int аЖА = -13286050;
   private static final int аЖг = -14537410;
   private static final float аЖЖ = 1084.0F;
   private static final float аЖЭ = 124.0F;
   private static final float аЖЙ = 25.0F;
   private static final float аЖФ = 7.0F;
   private static final int аЖЮ = -13616564;
   private static final float аЖъ = 112.0F;
   private static final float аЖЛ = 1084.0F;
   private static final float аЖO = 7.0F;
   private static final float аЖТ = 124.0F;
   private static final int аЖЧ = -986118;
   private static final float аЖв = 936.0F;
   private static final float аЖж = 8.0F;
   private static final int аЖщ = -6576196;
   private static final float аЖ7 = 1098.0F;
   private static final float аЖl = 24.0F;
   private static final float аЖо = 25.0F;
   private static final String аЖЪ = new String("−");
   private static final float аЖй = 1124.0F;
   private static final float аЖЯ = 50.0F;
   private static final float аЖЦ = 25.0F;
   private static final float аЖ4 = 7.0F;
   private static final int аЖя = -14537410;
   private static final float аЖ5 = 1124.0F;
   private static final float аЖэ = 7.0F;
   private static final float аЖ2 = 50.0F;
   private static final int аЖ6 = -986118;
   private static final float аЖ8 = 1176.0F;
   private static final float аЖю = 24.0F;
   private static final float аЖм = 25.0F;
   private static final String аЖь = new String("+");
   private static final float аЖи = 936.0F;
   private static final float аЖе = 6.0F;
   private static final int аЖМ = -6576196;
   private static final float аЖч = 1160.0F;
   private static final float аЖп = 48.0F;
   private static final float аЖЫ = 22.0F;
   private static final float аЖ诶 = 1160.0F;
   private static final float аЖБ = 48.0F;
   private static final float аЖ西 = 22.0F;
   private static final float аЖК = 11.0F;
   private static final int аЖ弟 = -14011066;
   private static final float аЖО = 1184.0F;
   private static final float аЖВ = 1163.0F;
   private static final float аЖЬ = 3.0F;
   private static final float аЖУ = 16.0F;
   private static final float аЖб = 16.0F;
   private static final float аЖС = 8.0F;
   private static final int аЖд = -9931123;
   private static final float аЖИ = 1160.0F;
   private static final float аЖ9 = 48.0F;
   private static final float аЖк = 22.0F;
   private static final float аЖ3 = 11.0F;
   private static final float аЖ衣 = 7.0F;
   private static final int аЖХ = -13286050;
   private static final int аЖ1 = -14537410;
   private static final float аЖн = 6.0F;
   private static final int аЖ_ = -986118;
   private static final float аЖ0 = 24.0F;
   private static final float аЖу = 664.0F;
   private static final float аЖI = 1192.0F;
   private static final int аЖы = -13616564;
   private static final String аЖш = new String("Стройка идёт…");
   private static final String аЖц = new String("Выбери схему и нажми «Строить»");
   private static final float аЭЕ = 520.0F;
   private static final float аЭЗ = 26.0F;
   private static final float аЭН = 688.0F;
   private static final int аЭЩ = -6576196;
   private static final float аЭа = 610.0F;
   private static final float аЭс = 674.0F;
   private static final float аЭх = 132.0F;
   private static final float аЭ必 = 42.0F;
   private static final String аЭП = new String("Открыть папку");
   private static final float аЭф = 752.0F;
   private static final float аЭл = 674.0F;
   private static final float аЭД = 140.0F;
   private static final float аЭШ = 42.0F;
   private static final String аЭР = new String("Поделиться");
   private static final float аЭз = 904.0F;
   private static final float аЭр = 674.0F;
   private static final float аЭГ = 90.0F;
   private static final float аЭт = 42.0F;
   private static final String аЭА = new String("Обновить");
   private static final float аЭг = 1004.0F;
   private static final float аЭЖ = 674.0F;
   private static final float аЭЭ = 212.0F;
   private static final float аЭЙ = 42.0F;
   private static final String аЭФ = new String("Стройка идёт…");
   private static final String аЭЮ = new String("Строить");
   private static final float аЭъ = 0.18F;
   private static final int аЭЛ = -13286050;
   private static final int аЭO = -14471874;
   private static final float аЭТ = 10.0F;
   private static final float аЭЧ = 10.0F;
   private static final int аЭв = -13616564;
   private static final float аЭж = 12.0F;
   private static final float аЭщ = 0.5F;
   private static final int аЭ7 = -9931123;
   private static final int аЭl = -15722203;
   private static final int аЭо = -986118;
   private static final float аЭЪ = 360.0F;
   private static final float аЭй = 360.0F;
   private static final float аЭЯ = 24.0F;
   private static final float аЭЦ = 14.0F;
   private static final float аЭ4 = 8.0F;
   private static final float аЭя = 1240.0F;
   private static final float аЭ5 = 8.0F;
   private static final float аЭэ = 18.0F;
   private static final float аЭ2 = 8.0F;
   private static final float аЭ6 = 686.0F;
   private static final float аЭ8 = 46.0F;
   private static final float аЭю = 10.0F;
   private static final int аЭм = -15985888;
   private static final float аЭь = 46.0F;
   private static final float аЭи = 10.0F;
   private static final int аЭе = -11312518;
   private static final float аЭМ = 12.0F;
   private static final float аЭч = 8.0F;
   private static final int аЭп = -986118;
   private static final float аЭЫ = 12.0F;
   private static final float аЭ诶 = 27.0F;
   private static final int аЭБ = -6576196;
   private static final long аЭ西 = 1500L;
   private static final float аЭК = 1194.0F;
   private static final float аЭ弟 = 26.0F;
   private static final float аЭО = 30.0F;
   private static final float аЭВ = 34.0F;
   private static final float аЭЬ = 320.0F;
   private static final float аЭУ = 111.0F;
   private static final float аЭб = 28.0F;
   private static final float аЭС = 26.0F;
   private static final float аЭд = 38.0F;
   private static final float аЭИ = 140.0F;
   private static final float аЭ9 = 308.0F;
   private static final float аЭк = 34.0F;
   private static final float аЭ3 = 328.0F;
   private static final float аЭ衣 = 140.0F;
   private static final float аЭХ = 18.0F;
   private static final float аЭ1 = 34.0F;
   private static final float аЭн = 38.0F;
   private static final float аЭ_ = 108.0F;
   private static final float аЭ0 = 94.0F;
   private static final float аЭу = 184.0F;
   private static final float аЭI = 30.0F;
   private static final float аЭы = 8.0F;
   private static final float аЭш = 38.0F;
   private static final float аЭц = 224.0F;
   private static final float аЙЕ = 308.0F;
   private static final float аЙЗ = 404.0F;
   private static final float аЙН = 224.0F;
   private static final float аЙЩ = 6.0F;
   private static final float аЙа = 60.0F;
   private static final float аЙс = 386.0F;
   private static final float аЙх = 142.0F;
   private static final float аЙ必 = 508.0F;
   private static final float аЙП = 362.0F;
   private static final float аЙф = 778.0F;
   private static final float аЙл = 111.0F;
   private static final float аЙД = 30.0F;
   private static final float аЙШ = 26.0F;
   private static final float аЙР = 812.0F;
   private static final float аЙз = 111.0F;
   private static final float аЙр = 30.0F;
   private static final float аЙГ = 26.0F;
   private static final float аЙт = 850.0F;
   private static final float аЙА = 111.0F;
   private static final float аЙг = 44.0F;
   private static final float аЙЖ = 26.0F;
   private static final float аЙЭ = 386.0F;
   private static final float аЙЙ = 606.0F;
   private static final float аЙФ = 104.0F;
   private static final float аЙЮ = 34.0F;
   private static final float аЙъ = 498.0F;
   private static final float аЙЛ = 606.0F;
   private static final float аЙO = 72.0F;
   private static final float аЙТ = 34.0F;
   private static final float аЙЧ = 1084.0F;
   private static final float аЙв = 146.0F;
   private static final float аЙж = 124.0F;
   private static final float аЙщ = 25.0F;
   private static final float аЙ7 = 1098.0F;
   private static final float аЙl = 176.0F;
   private static final float аЙо = 24.0F;
   private static final float аЙЪ = 25.0F;
   private static final float аЙй = 1176.0F;
   private static final float аЙЯ = 176.0F;
   private static final float аЙЦ = 24.0F;
   private static final float аЙ4 = 25.0F;
   private static final float аЙя = 1084.0F;
   private static final float аЙ5 = 206.0F;
   private static final float аЙэ = 124.0F;
   private static final float аЙ2 = 25.0F;
   private static final float аЙ6 = 1084.0F;
   private static final float аЙ8 = 236.0F;
   private static final float аЙю = 124.0F;
   private static final float аЙм = 25.0F;
   private static final float аЙь = 1098.0F;
   private static final float аЙи = 266.0F;
   private static final float аЙе = 24.0F;
   private static final float аЙМ = 25.0F;
   private static final float аЙч = 1176.0F;
   private static final float аЙп = 266.0F;
   private static final float аЙЫ = 24.0F;
   private static final float аЙ诶 = 25.0F;
   private static final float аЙБ = 1098.0F;
   private static final float аЙ西 = 296.0F;
   private static final float аЙК = 24.0F;
   private static final float аЙ弟 = 25.0F;
   private static final float аЙО = 1176.0F;
   private static final float аЙВ = 296.0F;
   private static final float аЙЬ = 24.0F;
   private static final float аЙУ = 25.0F;
   private static final float аЙб = 1098.0F;
   private static final float аЙС = 326.0F;
   private static final float аЙд = 24.0F;
   private static final float аЙИ = 25.0F;
   private static final float аЙ9 = 1176.0F;
   private static final float аЙк = 326.0F;
   private static final float аЙ3 = 24.0F;
   private static final float аЙ衣 = 25.0F;
   private static final float аЙХ = 1160.0F;
   private static final float аЙ1 = 358.0F;
   private static final float аЙн = 48.0F;
   private static final float аЙ_ = 22.0F;
   private static final float аЙ0 = 1160.0F;
   private static final float аЙу = 386.0F;
   private static final float аЙI = 48.0F;
   private static final float аЙы = 22.0F;
   private static final float аЙш = 1138.0F;
   private static final float аЙц = 424.0F;
   private static final float аФЕ = 70.0F;
   private static final float аФЗ = 24.0F;
   private static final float аФН = 610.0F;
   private static final float аФЩ = 674.0F;
   private static final float аФа = 132.0F;
   private static final float аФс = 42.0F;
   private static final float аФх = 752.0F;
   private static final float аФ必 = 674.0F;
   private static final float аФП = 140.0F;
   private static final float аФф = 42.0F;
   private static final float аФл = 904.0F;
   private static final float аФД = 674.0F;
   private static final float аФШ = 90.0F;
   private static final float аФР = 42.0F;
   private static final float аФз = 1004.0F;
   private static final float аФр = 674.0F;
   private static final float аФГ = 212.0F;
   private static final float аФт = 42.0F;
   private static final String аФА = new String("Ошибка запуска");
   private static final String аФг = new String("Стройка запущена");
   private static final float аФЖ = 42.0F;
   private static final float аФЭ = 38.0F;
   private static final float аФЙ = 224.0F;
   private static final float аФФ = 308.0F;
   private static final float аФЮ = 404.0F;
   private static final float аФъ = 60.0F;
   private static final float аФЛ = 386.0F;
   private static final float аФO = 142.0F;
   private static final float аФТ = 508.0F;
   private static final float аФЧ = 362.0F;
   private static final float аФв = 1.12F;
   private static final float аФж = 0.89F;
   private static final float аФщ = 0.45F;
   private static final float аФ7 = 3.2F;
   private static final float аФl = 920.0F;
   private static final float аФо = 458.0F;
   private static final float аФЪ = 296.0F;
   private static final float аФй = 150.0F;
   private static final float аФЯ = 25.0F;
   private static final float аФЦ = 60.0F;
   private static final float аФ4 = 6.0F;
   private static final float аФя = 404.0F;
   private static final long аФ5 = 1024L;
   private static final long аФэ = 1048576L;
   private static final String аФ2 = new String("%.1f KB");
   private static final double аФ6 = 1024.0;
   private static final String аФ8 = new String("%.1f MB");
   private static final double аФю = 1048576.0;
   private static final int аФм = 16777215;
   private static final float аФь = 16.0F;
   private static final float аФи = 0.5F;
   private static final float аФе = 0.5F;

   private void filterEntries() {
      String var1 = normalize(this.лщ);
      this.З西 = this.ЗБ
         .stream()
         .filter(var1x -> {
            return switch (this.field_417__cvHADqsjv5AhF5Pt_NvZ87cfnxkHsyHaK_cyiuom) {
               case MINE -> !var1x.shared();
               case PUBLIC -> var1x.shared();
               default -> true;
            };
         })
         .filter(
            var1xx -> var1.isEmpty()
                  || normalize(var1xx.displayName()).contains(var1)
                  || normalize(var1xx.displayAuthor()).contains(var1)
                  || normalize(var1xx.description()).contains(var1)
         )
         .toList();
      this.РУ = this.Рб = 0.0F;
   }

   private void refreshEntries() {
      this.ЗБ = SchematicRepository.method_39__List_1wvunsu();
      this.filterEntries();
      if (this.scriptFileMetadata == null) {
         String var1 = this.autoBuildModule.ФУ();
         this.scriptFileMetadata = this.ЗБ
            .stream()
            .filter(var1xx -> var1xx.relativePath().equals(var1))
            .findFirst()
            .orElse(this.ЗБ.isEmpty() ? null : this.ЗБ.getFirst());
      }

      if (this.scriptFileMetadata != null) {
         this.З西
            .stream()
            .filter(var1x -> var1x.relativePath().equals(this.scriptFileMetadata.relativePath()))
            .findFirst()
            .ifPresent(var1x -> this.scriptFileMetadata = var1x);
      }
   }

   private void rect(float var1, float var2, float var3, float var4, float var5, int var6) {
      GuiRenderContext.drawRoundedRect(this.px(var1), this.py(var2), var3 * this.Р9, var4 * this.Р9, var5 * this.Р9, var6);
   }

   private void drawLeftPanel(Vector2f var1) {
      this.rect(24.0F, 104.0F, 336.0F, 548.0F, 16.0F, -15130321);
      this.outline(24.0F, 104.0F, 336.0F, 548.0F, 16.0F, -13616564);
      this.text(SdfFonts.medium(), ар0, 38.0F, 116.0F, 12, -6576196);
      this.button(var1, 320.0F, 111.0F, 28.0F, 26.0F, аГН, false, true);
      this.rect(38.0F, 140.0F, 308.0F, 34.0F, 9.0F, -15788252);
      this.outline(38.0F, 140.0F, 308.0F, 34.0F, 9.0F, this.Пх ? this.зЧ : -13616564);
      this.text(SdfFonts.regular(), this.лщ.isEmpty() ? аГр : fit(this.лщ, 258.0F, 11), 49.0F, 150.0F, 11, this.лщ.isEmpty() ? -6576196 : -986118);
      if (!this.лщ.isEmpty()) {
         this.text(SdfFonts.medium(), аГЭ, 328.0F, 148.0F, 13, -6576196);
      }

      float var2 = 38.0F;

      for (AutoBuildScreen.SchematicTab var6 : AutoBuildScreen.SchematicTab.values()) {
         float var7 = var6 == AutoBuildScreen.SchematicTab.PUBLIC ? 108.0F : 94.0F;
         boolean var8 = this.field_417__cvHADqsjv5AhF5Pt_NvZ87cfnxkHsyHaK_cyiuom == var6;
         if (var8 || hovered(var1, var2, 184.0F, var7, 30.0F)) {
            this.rect(var2, 184.0F, var7, 30.0F, 8.0F, var8 ? tint(this.зЧ, 40) : -14076085);
         }

         this.centered(var6.лв, var2, 193.0F, var7, 12, var8 ? this.зЧ : -6576196);
         var2 += var7 + 8.0F;
      }

      this.rect(38.0F, 224.0F, 308.0F, 404.0F, 12.0F, -15656667);
      GuiRenderContext.pushScissor(this.px(38.0F), this.py(224.0F), 308.0F * this.Р9, 404.0F * this.Р9);

      try {
         if (this.З西.isEmpty()) {
            this.centered(аГю, 38.0F, 396.0F, 308.0F, 13, -6576196);
            this.centered(аГМ, 38.0F, 418.0F, 308.0F, 10, -6576196);
         }

         for (int var12 = 0; var12 < this.З西.size(); var12++) {
            ScriptFileMetadata var14 = this.З西.get(var12);
            float var16 = 230.0F + (float)var12 * 60.0F - this.РУ;
            if (!(var16 + 54.0F < 224.0F) && !(var16 > 628.0F)) {
               boolean var18 = this.scriptFileMetadata != null && this.scriptFileMetadata.relativePath().equals(var14.relativePath());
               boolean var19 = hovered(var1, 38.0F, 224.0F, 308.0F, 404.0F) && hovered(var1, 43.0F, var16, 298.0F, 54.0F);
               this.rect(43.0F, var16, 298.0F, 54.0F, 10.0F, var18 ? tint(this.зЧ, 38) : (var19 ? -13813170 : -14669255));
               if (var18) {
                  this.outline(43.0F, var16, 298.0F, 54.0F, 10.0F, tint(this.зЧ, 150));
               }

               this.rect(52.0F, var16 + 12.0F, 30.0F, 30.0F, 8.0F, -15722203);
               this.stack(var14.shared() ? Items.WRITABLE_BOOK.getDefaultInstance() : Items.PAPER.getDefaultInstance(), 59.0F, var16 + 19.0F, 17.0F);
               this.text(SdfFonts.medium(), fit(var14.displayName(), 214.0F, 12), 91.0F, var16 + 9.0F, 12, var18 ? this.зЧ : -986118);
               String var20 = var14.displayAuthor() + " · " + var14.format();
               this.text(SdfFonts.regular(), fit(var20, 214.0F, 9), 91.0F, var16 + 26.0F, 9, var14.shared() ? tint(-7944026, 210) : -6576196);
               if (var14.shared()) {
                  this.centered(атз, 274.0F, var16 + 9.0F, 52.0F, 8, -7944026);
               } else {
                  this.text(SdfFonts.regular(), sizeText(var14.size()), 283.0F, var16 + 26.0F, 8, -6576196);
               }

               if (var19) {
                  this.лl = var14.displayName();
                  this.ло = var14.description().isBlank() ? атЙ : var14.description();
               }
            }
         }
      } finally {
         GuiRenderContext.popScissor();
      }

      if (this.listMaxScroll() > 0.0F) {
         float var13 = 392.0F;
         float var15 = Math.max(24.0F, var13 * 404.0F / (404.0F + this.listMaxScroll()));
         float var17 = this.РУ / this.listMaxScroll();
         this.rect(342.0F, 230.0F + (var13 - var15) * var17, 3.0F, var15, 1.5F, this.зЧ);
      }

      this.text(SdfFonts.regular(), атж, 38.0F, 634.0F, 9, -6576196);
   }

   private float listMaxScroll() {
      return Math.max(0.0F, (float)this.З西.size() * 60.0F + 6.0F - 404.0F);
   }

   public void clearFocus() {
   }

   private static float textWidth(SdfFont var0, String var1, int var2) {
      return GuiRenderContext.getTextWidth(var0, var1, var2);
   }

   private void drawTooltip(Vector2f var1) {
      String var2 = fit(this.лl, 360.0F, 12);
      String var3 = fit(this.ло == null ? "" : this.ло, 360.0F, 10);
      float var4 = Math.max(textWidth(SdfFonts.medium(), var2, 12), textWidth(SdfFonts.regular(), var3, 10)) + 24.0F;
      float var5 = Math.clamp(var1.x + 14.0F, 8.0F, 1240.0F - var4 - 8.0F);
      float var6 = Math.clamp(var1.y + 18.0F, 8.0F, 686.0F);
      this.rect(var5, var6, var4, 46.0F, 10.0F, -15985888);
      this.outline(var5, var6, var4, 46.0F, 10.0F, -11312518);
      this.text(SdfFonts.medium(), var2, var5 + 12.0F, var6 + 8.0F, 12, -986118);
      this.text(SdfFonts.regular(), var3, var5 + 12.0F, var6 + 27.0F, 10, -6576196);
   }

   private static boolean hovered(Vector2f var0, float var1, float var2, float var3, float var4) {
      return var0.x >= var1 && var0.x < var1 + var3 && var0.y >= var2 && var0.y < var2 + var4;
   }

   private float py(float var1) {
      return this.РИ + var1 * this.Р9;
   }

   private void centered(String var1, float var2, float var3, float var4, int var5, int var6) {
      this.text(SdfFonts.medium(), var1, var2 + (var4 - textWidth(SdfFonts.medium(), var1, var5)) * 0.5F, var3, var5, var6);
   }

   public boolean isPauseScreen() {
      return false;
   }

   private void rebuildPreview() {
      this.ЗК.clear();
      this.field_417__cvHADqsjv5AhF5Pt_NYaKdXDdhJvBqUQy_15ira6g = null;
      this.Па = false;
      this.field_417__b28mlmw7vZdNZK8r_BINcCy8oBylqjRxE_1cvsjah = this.field_417__b28mlmw7vZdNZK8r_518kxh == null
         ? null
         : this.autoBuildModule.method_43a__b28mlmw7vZdNZK8r_BINcCy8oBylqjRxE_1cvsjah();
      if (this.field_417__b28mlmw7vZdNZK8r_BINcCy8oBylqjRxE_1cvsjah == null) {
         this.ПЩ = false;
      } else {
         HashMap<Long, AutoBuildScreen.ProjectedBlock> var1 = new HashMap<>(Math.max(16, this.field_417__b28mlmw7vZdNZK8r_BINcCy8oBylqjRxE_1cvsjah.Эс() * 2));

         for (BlockPos var3 : this.field_417__b28mlmw7vZdNZK8r_BINcCy8oBylqjRxE_1cvsjah.С()) {
            int var4 = var3.getX();
            int var5 = var3.getY();
            int var6 = var3.getZ();
            int var7;
            int var8;
            switch (this.зO & 3) {
               case 1:
                  var7 = var6;
                  var8 = -var4;
                  break;
               case 2:
                  var7 = -var4;
                  var8 = -var6;
                  break;
               case 3:
                  var7 = -var6;
                  var8 = var4;
                  break;
               default:
                  var7 = var4;
                  var8 = var6;
            }

            BlockState var9 = this.field_417__b28mlmw7vZdNZK8r_BINcCy8oBylqjRxE_1cvsjah.method_37(var4, var5, var6);
            if (var9 != null) {
               ItemStack var10 = var9.getBlock().asItem() == Items.AIR ? ItemStack.EMPTY : var9.getBlock().asItem().getDefaultInstance();
               int var11 = -8748402;

               try {
                  MapColor var12 = var9.getMapColor(this.minecraft.level, BlockPos.ZERO);
                  if (var12 != null) {
                     var11 = 0xFF000000 | var12.col;
                  }
               } catch (Throwable var19) {
               }

               var1.put(BlockPos.asLong(var7, var5, var8), new AutoBuildScreen.ProjectedBlock(var7, var5, var8, var10, var11));
            }
         }

         ArrayList<AutoBuildScreen.ProjectedBlock> var20 = new ArrayList<>(var1.size());

         for (AutoBuildScreen.ProjectedBlock var23 : var1.values()) {
            long var25 = BlockPos.asLong(var23.x() + 1, var23.y(), var23.z());
            long var28 = BlockPos.asLong(var23.x(), var23.y() + 1, var23.z());
            long var31 = BlockPos.asLong(var23.x(), var23.y(), var23.z() + 1);
            if (!var1.containsKey(var25) || !var1.containsKey(var28) || !var1.containsKey(var31)) {
               var20.add(var23);
            }
         }

         var20.sort(Comparator.comparingDouble(var0 -> (double)(var0.x() + var0.z() + var0.y())));
         int var22 = var20.size();
         int var24 = Math.max(1, (int)Math.ceil((double)var22 / 5500.0));
         this.Па = var24 > 1;
         float var26 = Float.MAX_VALUE;
         float var27 = -Float.MAX_VALUE;
         float var29 = Float.MAX_VALUE;
         float var30 = -Float.MAX_VALUE;

         for (AutoBuildScreen.ProjectedBlock var34 : var20) {
            float var36 = (float)(var34.x() - var34.z()) * 0.5F;
            float var39 = (float)(var34.x() + var34.z()) * 0.25F - (float)var34.y() * 0.5F;
            var26 = Math.min(var26, var36);
            var27 = Math.max(var27, var36);
            var29 = Math.min(var29, var39);
            var30 = Math.max(var30, var39);
         }

         if (var20.isEmpty()) {
            var30 = 0.0F;
            var29 = 0.0F;
            var27 = 0.0F;
            var26 = 0.0F;
         }

         float var33 = Math.max(1.0F, var27 - var26 + 1.0F);
         float var35 = Math.max(1.0F, var30 - var29 + 1.0F);
         float var37 = Math.min(462.0F / var33, 316.0F / var35) * this.РВ;
         var37 = Math.clamp(var37, 0.75F, 58.0F);
         float var40 = 640.0F - (var26 + var27) * 0.5F * var37;
         float var13 = 323.0F - (var29 + var30) * 0.5F * var37;
         int var14 = 0;

         for (int var15 = 0; var15 < var20.size(); var15 += var24) {
            AutoBuildScreen.ProjectedBlock var16 = var20.get(var15);
            float var17 = var40 + (float)(var16.x() - var16.z()) * 0.5F * var37;
            float var18 = var13 + ((float)(var16.x() + var16.z()) * 0.25F - (float)var16.y() * 0.5F) * var37;
            this.ЗК.add(new AutoBuildScreen.ProjectedItem(var17, var18, (double)(var16.x() + var16.z() + var16.y()), var16.stack(), var16.color()));
            var14++;
         }

         this.field_417__cvHADqsjv5AhF5Pt_NYaKdXDdhJvBqUQy_15ira6g = new AutoBuildScreen.ProgressValue(var37, var14, var22);
         this.ПЩ = false;
      }
   }

   private void numberRow(Vector2f var1, float var2, String var3, int var4) {
      this.text(SdfFonts.regular(), var3, 936.0F, var2 + 8.0F, 11, -6576196);
      this.smallButton(var1, 1098.0F, var2, 24.0F, 25.0F, аЖЪ);
      this.rect(1124.0F, var2, 50.0F, 25.0F, 7.0F, -14537410);
      this.centered(String.valueOf(var4), 1124.0F, var2 + 7.0F, 50.0F, 10, -986118);
      this.smallButton(var1, 1176.0F, var2, 24.0F, 25.0F, аЖь);
   }

   private float px(float var1) {
      return this.Рд + var1 * this.Р9;
   }

   private void toggleRow(Vector2f var1, float var2, String var3, boolean var4) {
      this.text(SdfFonts.regular(), var3, 936.0F, var2 + 6.0F, 10, -6576196);
      boolean var5 = hovered(var1, 1160.0F, var2, 48.0F, 22.0F);
      this.rect(1160.0F, var2, 48.0F, 22.0F, 11.0F, var4 ? tint(this.зЧ, 100) : -14011066);
      this.rect(var4 ? 1184.0F : 1163.0F, var2 + 3.0F, 16.0F, 16.0F, 8.0F, var4 ? this.зЧ : -9931123);
      if (var5) {
         this.outline(1160.0F, var2, 48.0F, 22.0F, 11.0F, tint(this.зЧ, 160));
      }
   }

   public AutoBuildScreen(AutoBuildModule autoBuildModule) {
      super(Component.literal(аз8));
      this.autoBuildModule = autoBuildModule;
   }

   private void drawFooter(Vector2f var1) {
      this.rect(24.0F, 664.0F, 1192.0F, 1.0F, 0.0F, -13616564);
      String var2 = this.л7.isBlank() ? (this.autoBuildModule.ХН() ? аЖш : аЖц) : this.л7;
      this.text(SdfFonts.regular(), fit(var2, 520.0F, 11), 26.0F, 688.0F, 11, this.П必 ? -29299 : (this.autoBuildModule.ХН() ? this.зЧ : -6576196));
      this.button(var1, 610.0F, 674.0F, 132.0F, 42.0F, аЭП, false, true);
      this.button(
         var1, 752.0F, 674.0F, 140.0F, 42.0F, аЭР, false, this.field_417__b28mlmw7vZdNZK8r_518kxh != null && !this.field_417__b28mlmw7vZdNZK8r_518kxh.ЬO()
      );
      this.button(var1, 904.0F, 674.0F, 90.0F, 42.0F, аЭА, false, true);
      this.button(
         var1,
         1004.0F,
         674.0F,
         212.0F,
         42.0F,
         this.autoBuildModule.ХН() ? аЭФ : аЭЮ,
         true,
         this.field_417__b28mlmw7vZdNZK8r_518kxh != null && !this.autoBuildModule.ХН()
      );
   }

   private void drawRightPanel(Vector2f var1) {
      this.rect(920.0F, 104.0F, 296.0F, 548.0F, 16.0F, -15130321);
      this.outline(920.0F, 104.0F, 296.0F, 548.0F, 16.0F, -13616564);
      this.text(SdfFonts.medium(), агз, 936.0F, 116.0F, 12, -6576196);
      this.valueRow(var1, 146.0F, агг, this.autoBuildModule.Фщ());
      if (this.autoBuildModule.Хт()) {
         this.numberRow(var1, 176.0F, агЭ, this.autoBuildModule.getDistanceSetting().getValue().intValue());
      } else {
         this.text(SdfFonts.regular(), агЙ, 936.0F, 184.0F, 11, -9931123);
      }

      this.valueRow(var1, 206.0F, агO, this.autoBuildModule.ФВ());
      this.valueRow(var1, 236.0F, агЧ, this.autoBuildModule.Фз());
      this.numberRow(var1, 266.0F, агж, this.autoBuildModule.getOffsetXSetting().getValue().intValue());
      this.numberRow(var1, 296.0F, аг7, this.autoBuildModule.getOffsetYSetting().getValue().intValue());
      this.numberRow(var1, 326.0F, аго, this.autoBuildModule.getOffsetZSetting().getValue().intValue());
      this.toggleRow(var1, 358.0F, агй, this.autoBuildModule.getBreakObstructionsSetting().getValue());
      this.toggleRow(var1, 386.0F, агЦ, this.autoBuildModule.getReplaceGrassAndSnowSetting().getValue());
      this.rect(936.0F, 416.0F, 264.0F, 1.0F, 0.0F, -13616564);
      this.text(SdfFonts.medium(), аг2, 936.0F, 428.0F, 12, -6576196);
      this.button(var1, 1138.0F, 424.0F, 70.0F, 24.0F, агМ, false, true);
      byte var2 = 6;
      this.зТ = Math.max(0, this.З弟.size() * 25 - var2 * 25);
      this.РС = Math.clamp(this.РС, 0.0F, (float)this.зТ);
      if (this.З弟.isEmpty()) {
         this.text(SdfFonts.regular(), this.field_417__b28mlmw7vZdNZK8r_518kxh == null ? агч : агп, 936.0F, 464.0F, 10, -6576196);
      } else {
         GuiRenderContext.pushScissor(this.px(936.0F), this.py(458.0F), 262.0F * this.Р9, (float)(var2 * 25) * this.Р9);

         try {
            for (int var3 = 0; var3 < this.З弟.size(); var3++) {
               AutoBuildModule.MaterialCount var4 = this.З弟.get(var3);
               float var5 = (float)(458 + var3 * 25) - this.РС;
               if (!(var5 + 24.0F < 458.0F) && !(var5 > 608.0F)) {
                  int var6 = var4.missing() > 0 ? -29299 : -7944026;
                  this.rect(936.0F, var5, 262.0F, 22.0F, 6.0F, var4.missing() > 0 ? -13950936 : -14997712);
                  this.stack(var4.stack(), 941.0F, var5 + 2.0F, 18.0F);
                  this.text(SdfFonts.regular(), fit(var4.name(), 128.0F, 9), 964.0F, var5 + 6.0F, 9, -986118);
                  String var7 = var4.have() + "/" + var4.need();
                  this.text(SdfFonts.medium(), var7, 1166.0F, var5 + 5.0F, 9, var6);
               }
            }
         } finally {
            GuiRenderContext.popScissor();
         }

         if (this.зТ > 0) {
            float var11 = Math.max(18.0F, (float)var2 * 25.0F * (float)var2 * 25.0F / ((float)this.З弟.size() * 25.0F));
            this.rect(1210.0F, 458.0F + this.РС / (float)this.зТ * ((float)(var2 * 25) - var11), 3.0F, var11, 1.5F, this.зЧ);
         }
      }

      this.text(SdfFonts.regular(), аЖа, 936.0F, 620.0F, 9, -6576196);
   }

   protected void extractBlurredBackground(GuiGraphicsExtractor var1) {
   }

   public void onClose() {
      this.Пс = false;
      super.onClose();
   }

   private void openFolder() {
      try {
         Util.getPlatform().openPath(SchematicRepository.с);
      } catch (Throwable var2) {
         this.л7 = "Не удалось открыть папку: " + SchematicRepository.с;
         this.П必 = true;
      }
   }

   private void selectEntry(ScriptFileMetadata scriptFileMetadata) {
      if (scriptFileMetadata != null) {
         this.scriptFileMetadata = scriptFileMetadata;
         this.autoBuildModule.к(scriptFileMetadata);
         this.field_417__b28mlmw7vZdNZK8r_518kxh = this.autoBuildModule.method_43a__b28mlmw7vZdNZK8r_518kxh();
         this.field_417__b28mlmw7vZdNZK8r_BINcCy8oBylqjRxE_1cvsjah = this.field_417__b28mlmw7vZdNZK8r_518kxh == null
            ? null
            : this.autoBuildModule.method_43a__b28mlmw7vZdNZK8r_BINcCy8oBylqjRxE_1cvsjah();
         this.ПЩ = true;
         this.л7 = this.autoBuildModule.Ф7() == null ? "" : this.autoBuildModule.Ф7();
         this.П必 = this.autoBuildModule.Ф7() != null;
         this.З弟 = List.of();
         this.хр = 0L;
      }
   }

   public boolean charTyped(CharacterEvent var1) {
      if (!this.Пх) {
         return super.charTyped(var1);
      } else {
         String var2 = var1.codepointAsString();
         StringBuilder var3 = new StringBuilder(this.лщ);
         var2.codePoints()
            .filter(var0 -> !Character.isISOControl(var0) && var0 != 167)
            .limit((long)Math.max(0, 40 - this.лщ.codePointCount(0, this.лщ.length())))
            .forEach(var3::appendCodePoint);
         this.лщ = var3.toString();
         this.filterEntries();
         return true;
      }
   }

   private void text(SdfFont var1, String var2, float var3, float var4, int var5, int var6) {
      GuiRenderContext.drawStyledText(var1, var2, this.px(var3), this.py(var4), (float)var5 * this.Р9, var6, 0.0F, 0.5F, 1.0F);
   }

   private void stack(ItemStack var1, float var2, float var3, float var4) {
      GuiRenderContext.drawItem(var1, this.px(var2), this.py(var3), var4 / 16.0F * this.Р9, false);
   }

   private void drawCenterPanel(Vector2f var1) {
      this.rect(372.0F, 104.0F, 536.0F, 548.0F, 16.0F, -15130321);
      this.outline(372.0F, 104.0F, 536.0F, 548.0F, 16.0F, -13616564);
      this.text(SdfFonts.medium(), атю, 386.0F, 116.0F, 12, -6576196);
      this.button(var1, 778.0F, 111.0F, 30.0F, 26.0F, атЫ, false, true);
      this.button(var1, 812.0F, 111.0F, 30.0F, 26.0F, ат弟, false, true);
      this.button(var1, 850.0F, 111.0F, 44.0F, 26.0F, атб, false, this.РВ != 1.0F);
      this.rect(386.0F, 142.0F, 508.0F, 362.0F, 12.0F, -15920097);
      this.outline(386.0F, 142.0F, 508.0F, 362.0F, 12.0F, -14011066);
      GuiRenderContext.pushScissor(this.px(386.0F), this.py(142.0F), 508.0F * this.Р9, 362.0F * this.Р9);

      try {
         if (this.field_417__b28mlmw7vZdNZK8r_518kxh == null) {
            this.centered(this.П必 && !this.л7.isBlank() ? fit(this.л7, 420.0F, 12) : аАЕ, 386.0F, 302.0F, 508.0F, 13, this.П必 ? -29299 : -6576196);
            this.centered(this.П必 ? "" : аАс, 386.0F, 324.0F, 508.0F, 10, -6576196);
         } else if (this.ЗК.isEmpty()) {
            this.centered(аАл, 386.0F, 312.0F, 508.0F, 12, -6576196);
         } else {
            float var2 = this.field_417__cvHADqsjv5AhF5Pt_NYaKdXDdhJvBqUQy_15ira6g == null
               ? 20.0F
               : this.field_417__cvHADqsjv5AhF5Pt_NYaKdXDdhJvBqUQy_15ira6g.unit();

            for (AutoBuildScreen.ProjectedItem var4 : this.ЗК) {
               if (!var4.stack().isEmpty() && !(var2 < 9.0F)) {
                  this.stack(var4.stack(), var4.x() - var2 * 0.5F, var4.y() - var2 * 0.5F, var2);
               } else {
                  int var5 = Math.max(1, Math.round(var2));
                  this.rect(
                     var4.x() - (float)var5 * 0.5F, var4.y() - (float)var5 * 0.5F, (float)var5, (float)var5, Math.max(1.0F, (float)var5 * 0.18F), var4.color()
                  );
               }
            }
         }
      } finally {
         GuiRenderContext.popScissor();
      }

      if (this.field_417__cvHADqsjv5AhF5Pt_NYaKdXDdhJvBqUQy_15ira6g != null) {
         String var9 = this.field_417__cvHADqsjv5AhF5Pt_NYaKdXDdhJvBqUQy_15ira6g.total() + " блоков" + (this.Па ? аАЙ : "");
         this.text(SdfFonts.regular(), var9, 398.0F, 486.0F, 9, -6576196);
      }

      this.text(SdfFonts.regular(), "Вид: " + (this.зO & 3) * 90 + "°   ·   колесо — масштаб   ·   ЛКМ + движение — поворот", 398.0F, 152.0F, 9, -2139453544);
      this.drawInfoCard(var1);
      this.button(var1, 386.0F, 606.0F, 104.0F, 34.0F, аА7, false, true);
      this.button(var1, 498.0F, 606.0F, 72.0F, 34.0F, аАЯ, false, this.РВ != 1.0F || (this.зO & 3) != 0);
      this.text(
         SdfFonts.regular(),
         this.field_417__b28mlmw7vZdNZK8r_518kxh == null
            ? аАЦ
            : this.field_417__b28mlmw7vZdNZK8r_518kxh.IД()
               + " · "
               + this.field_417__b28mlmw7vZdNZK8r_518kxh.method_35_427()
               + "x"
               + this.field_417__b28mlmw7vZdNZK8r_518kxh.method_35_415()
               + "x"
               + this.field_417__b28mlmw7vZdNZK8r_518kxh.method_35_448(),
         582.0F,
         617.0F,
         10,
         -6576196
      );
   }

   private void valueRow(Vector2f var1, float var2, String var3, String var4) {
      this.text(SdfFonts.regular(), var3, 936.0F, var2 + 8.0F, 11, -6576196);
      boolean var5 = hovered(var1, 1084.0F, var2, 124.0F, 25.0F);
      this.rect(1084.0F, var2, 124.0F, 25.0F, 7.0F, var5 ? -13286050 : -14537410);
      this.outline(1084.0F, var2, 124.0F, 25.0F, 7.0F, var5 ? tint(this.зЧ, 140) : -13616564);
      this.centered(fit(var4, 112.0F, 10), 1084.0F, var2 + 7.0F, 124.0F, 10, var5 ? this.зЧ : -986118);
   }

   private void refreshMaterials() {
      long var1 = System.currentTimeMillis();
      if (var1 - this.хр >= 1500L) {
         this.хр = var1;
         this.З弟 = this.autoBuildModule.уГ();
      }
   }

   public boolean mouseReleased(MouseButtonEvent var1) {
      this.Пс = false;
      return super.mouseReleased(var1);
   }

   private static String fit(String var0, float var1, int var2) {
      if (var0 == null) {
         return "";
      } else if (textWidth(SdfFonts.medium(), var0, var2) <= var1) {
         return var0;
      } else {
         int var3 = var0.length();

         while (var3 > 0 && textWidth(SdfFonts.medium(), var0.substring(0, var3) + "…", var2) > var1) {
            var3--;
         }

         return var0.substring(0, var3) + "…";
      }
   }

   public boolean mouseDragged(MouseButtonEvent var1, double var2, double var4) {
      if (this.Пс && var1.button() == 0) {
         Vector2f var6 = this.mouse(var1.x(), var1.y());
         float var7 = var6.x - this.РЬ;
         if (Math.abs(var7) > 42.0F) {
            this.зO = Math.floorMod(this.зO + (var7 > 0.0F ? 1 : -1), 4);
            this.РЬ = var6.x;
            this.ПЩ = true;
         }

         return true;
      } else {
         return super.mouseDragged(var1, var2, var4);
      }
   }

   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      this.layout();
      GuiRenderContext.clearTransform();
      GuiRenderContext.disableScissor();
      this.timedAnimation.update(1.0F);
      GuiRenderContext.setOpacity(255.0F * Math.clamp(this.timedAnimation.getValue(), 0.0F, 1.0F));

      try {
         Vector2f var5 = this.mouse((double)var2, (double)var3);
         this.зЧ = ColorUtils.lerpRgba(ThemeEditor.Я(ThemeColorRole.MAIN) | 0xFF000000, -5453057, 0.35F);
         if (this.scriptFileMetadata != null && this.field_417__b28mlmw7vZdNZK8r_518kxh == null && this.autoBuildModule.Ф7() == null) {
            this.selectEntry(this.scriptFileMetadata);
         }

         if (this.ПЩ) {
            this.rebuildPreview();
         }

         this.refreshMaterials();
         this.Рб = Math.clamp(this.Рб, 0.0F, this.listMaxScroll());
         this.РУ = this.РУ + (this.Рб - this.РУ) * 0.2F;
         this.лl = null;
         this.ло = null;
         GuiRenderContext.drawRoundedRect(
            0.0F, 0.0F, (float)this.minecraft.getWindow().getScreenWidth(), (float)this.minecraft.getWindow().getScreenHeight(), 0.0F, 1711671568
         );
         GuiRenderContext.drawShadow(this.Рд, this.РИ, 1240.0F * this.Р9, 740.0F * this.Р9, 28.0F * this.Р9, -1207959552);
         GuiRenderContext.drawBlur(this.Рд, this.РИ, 1240.0F * this.Р9, 740.0F * this.Р9, 18.0F, 20.0F * this.Р9, -1);
         this.rect(0.0F, 0.0F, 1240.0F, 740.0F, 20.0F, -233629403);
         this.outline(0.0F, 0.0F, 1240.0F, 740.0F, 20.0F, -12958376);
         this.drawHeader(var5);
         this.drawLeftPanel(var5);
         this.drawCenterPanel(var5);
         this.drawRightPanel(var5);
         this.drawFooter(var5);
         if (this.лl != null) {
            this.drawTooltip(var5);
         }
      } finally {
         GuiRenderContext.disableScissor();
         GuiRenderContext.resetOpacity();
         GuiRenderContext.clearTransform();
      }
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      Vector2f var9 = this.mouse(var1, var3);
      if (var7 == 0.0) {
         return false;
      } else if (hovered(var9, 38.0F, 224.0F, 308.0F, 404.0F)) {
         this.Рб = Math.clamp(this.Рб - (float)var7 * 60.0F, 0.0F, this.listMaxScroll());
         return true;
      } else if (hovered(var9, 386.0F, 142.0F, 508.0F, 362.0F)) {
         this.РВ = Math.clamp(this.РВ * (var7 > 0.0 ? 1.12F : 0.89F), 0.45F, 3.2F);
         this.ПЩ = true;
         return true;
      } else if (hovered(var9, 920.0F, 458.0F, 296.0F, 150.0F) && this.зТ > 0) {
         this.РС = Math.clamp(this.РС - (float)var7 * 25.0F, 0.0F, (float)this.зТ);
         return true;
      } else {
         return false;
      }
   }

   private void drawInfoCard(Vector2f var1) {
      this.rect(386.0F, 514.0F, 508.0F, 84.0F, 12.0F, -14669255);
      if (this.field_417__b28mlmw7vZdNZK8r_518kxh == null) {
         this.text(SdfFonts.medium(), аАь, 402.0F, 532.0F, 15, -6576196);
         this.text(SdfFonts.regular(), аАч, 402.0F, 556.0F, 10, -6576196);
      } else {
         this.text(SdfFonts.medium(), fit(this.field_417__b28mlmw7vZdNZK8r_518kxh.IЙ(), 300.0F, 16), 402.0F, 526.0F, 16, -986118);
         if (this.field_417__b28mlmw7vZdNZK8r_518kxh.ЬO()) {
            this.rect(806.0F, 526.0F, 72.0F, 21.0F, 7.0F, tint(-7944026, 36));
            this.centered(аАд, 806.0F, 531.0F, 72.0F, 9, -7944026);
         }

         String var2 = "Автор: "
            + (this.field_417__b28mlmw7vZdNZK8r_518kxh.IБ().isBlank() ? аА衣 : this.field_417__b28mlmw7vZdNZK8r_518kxh.IБ())
            + " · "
            + this.field_417__b28mlmw7vZdNZK8r_518kxh.method_35_42d()
            + " блоков · материалов: "
            + this.field_417__b28mlmw7vZdNZK8r_518kxh.method_30__Map_i9eozg().size();
         this.text(SdfFonts.regular(), fit(var2, 460.0F, 10), 402.0F, 549.0F, 10, -6576196);
         String var3 = this.field_417__b28mlmw7vZdNZK8r_518kxh.Iи().isBlank() ? аА0 : this.field_417__b28mlmw7vZdNZK8r_518kxh.Iи();
         this.text(SdfFonts.regular(), fit(var3, 460.0F, 10), 402.0F, 568.0F, 10, -3879203);
         BuildSchematic.BaritoneSchematic var4 = this.field_417__b28mlmw7vZdNZK8r_BINcCy8oBylqjRxE_1cvsjah != null
            ? this.field_417__b28mlmw7vZdNZK8r_BINcCy8oBylqjRxE_1cvsjah
            : this.autoBuildModule.method_43a__b28mlmw7vZdNZK8r_BINcCy8oBylqjRxE_1cvsjah();
         if (var4 != null) {
            BlockPos var5 = this.autoBuildModule.к(var4);
            this.text(
               SdfFonts.regular(),
               "Оригинал: " + var5.toShortString() + " · " + this.autoBuildModule.ФВ() + " · " + this.autoBuildModule.Фз(),
               402.0F,
               584.0F,
               9,
               -6576196
            );
         }
      }
   }

   private static int tint(int var0, int var1) {
      return var0 & 16777215 | var1 << 24;
   }

   private void outline(float var1, float var2, float var3, float var4, float var5, int var6) {
      GuiRenderContext.drawOutline(this.px(var1), this.py(var2), var3 * this.Р9, var4 * this.Р9, this.Р9, var5 * this.Р9, var6);
   }

   private void button(Vector2f var1, float var2, float var3, float var4, float var5, String var6, boolean var7, boolean var8) {
      boolean var9 = var8 && hovered(var1, var2, var3, var4, var5);
      int var10 = var7 && var8 ? (var9 ? ColorUtils.lerpRgba(this.зЧ, -1, 0.18F) : this.зЧ) : (var9 ? -13286050 : -14471874);
      this.rect(var2, var3, var4, var5, 10.0F, var10);
      if (!var7) {
         this.outline(var2, var3, var4, var5, 10.0F, var9 ? tint(this.зЧ, 140) : -13616564);
      }

      this.centered(var6, var2, var3 + (var5 - 12.0F) * 0.5F - 1.0F, var4, 12, !var8 ? -9931123 : (var7 ? -15722203 : -986118));
   }

   public boolean keyPressed(KeyEvent var1) {
      if (!this.Пх) {
         if (var1.key() == 256) {
            this.onClose();
            return true;
         } else {
            return super.keyPressed(var1);
         }
      } else {
         if (var1.key() == 256 || var1.key() == 257) {
            this.Пх = false;
         } else if (var1.key() == 259 && !this.лщ.isEmpty()) {
            this.лщ = this.лщ.substring(0, this.лщ.offsetByCodePoints(this.лщ.length(), -1));
            this.filterEntries();
         } else if ((var1.modifiers() & 2) != 0 && var1.key() == 86) {
            this.лщ = this.minecraft.keyboardHandler.getClipboard();
            if (this.лщ.length() > 40) {
               this.лщ = this.лщ.substring(0, 40);
            }

            this.filterEntries();
         }

         return true;
      }
   }

   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      Vector2f var3 = this.mouse(var1.x(), var1.y());
      if (var1.button() == 0 && hovered(var3, 1194.0F, 26.0F, 30.0F, 34.0F)) {
         this.onClose();
         return true;
      } else if (var1.button() == 0 && hovered(var3, 320.0F, 111.0F, 28.0F, 26.0F)) {
         this.refreshEntries();
         if (this.scriptFileMetadata != null) {
            this.selectEntry(this.scriptFileMetadata);
         }

         return true;
      } else if (hovered(var3, 38.0F, 140.0F, 308.0F, 34.0F)) {
         this.Пх = true;
         if (var1.button() == 0 && hovered(var3, 328.0F, 140.0F, 18.0F, 34.0F)) {
            this.лщ = "";
            this.filterEntries();
         }

         return true;
      } else {
         this.Пх = false;
         float var4 = 38.0F;

         for (AutoBuildScreen.SchematicTab var8 : AutoBuildScreen.SchematicTab.values()) {
            float var9 = var8 == AutoBuildScreen.SchematicTab.PUBLIC ? 108.0F : 94.0F;
            if (hovered(var3, var4, 184.0F, var9, 30.0F)) {
               this.field_417__cvHADqsjv5AhF5Pt_NvZ87cfnxkHsyHaK_cyiuom = var8;
               this.filterEntries();
               if (!this.З西.isEmpty()) {
                  this.selectEntry(this.З西.getFirst());
               }

               return true;
            }

            var4 += var9 + 8.0F;
         }

         if (hovered(var3, 38.0F, 224.0F, 308.0F, 404.0F)) {
            int var11 = (int)((var3.y - 224.0F - 6.0F + this.РУ) / 60.0F);
            if (var11 >= 0 && var11 < this.З西.size()) {
               this.selectEntry(this.З西.get(var11));
               return true;
            }
         }

         if (hovered(var3, 386.0F, 142.0F, 508.0F, 362.0F)) {
            if (var1.button() == 0) {
               this.Пс = true;
               this.РЬ = var3.x;
            }

            return true;
         } else if (hovered(var3, 778.0F, 111.0F, 30.0F, 26.0F)) {
            this.зO = Math.floorMod(this.зO - 1, 4);
            this.ПЩ = true;
            return true;
         } else if (hovered(var3, 812.0F, 111.0F, 30.0F, 26.0F)) {
            this.зO = Math.floorMod(this.зO + 1, 4);
            this.ПЩ = true;
            return true;
         } else if (hovered(var3, 850.0F, 111.0F, 44.0F, 26.0F)) {
            this.РВ = 1.0F;
            this.зO = 0;
            this.ПЩ = true;
            return true;
         } else if (hovered(var3, 386.0F, 606.0F, 104.0F, 34.0F)) {
            this.зO = Math.floorMod(this.зO + 1, 4);
            this.ПЩ = true;
            return true;
         } else if (hovered(var3, 498.0F, 606.0F, 72.0F, 34.0F)) {
            this.РВ = 1.0F;
            this.зO = 0;
            this.ПЩ = true;
            return true;
         } else if (hovered(var3, 1084.0F, 146.0F, 124.0F, 25.0F)) {
            this.autoBuildModule.уЮ(var1.button() == 1 ? -1 : 1);
            return true;
         } else {
            if (this.autoBuildModule.Хт()) {
               if (hovered(var3, 1098.0F, 176.0F, 24.0F, 25.0F)) {
                  this.autoBuildModule.уI(-1);
                  return true;
               }

               if (hovered(var3, 1176.0F, 176.0F, 24.0F, 25.0F)) {
                  this.autoBuildModule.уI(1);
                  return true;
               }
            }

            if (hovered(var3, 1084.0F, 206.0F, 124.0F, 25.0F)) {
               this.autoBuildModule.уб(var1.button() == 1 ? -1 : 1);
               this.ПЩ = true;
               return true;
            } else if (hovered(var3, 1084.0F, 236.0F, 124.0F, 25.0F)) {
               this.autoBuildModule.у衣(var1.button() == 1 ? -1 : 1);
               this.ПЩ = true;
               return true;
            } else if (hovered(var3, 1098.0F, 266.0F, 24.0F, 25.0F)) {
               this.autoBuildModule.П(0, -1);
               return true;
            } else if (hovered(var3, 1176.0F, 266.0F, 24.0F, 25.0F)) {
               this.autoBuildModule.П(0, 1);
               return true;
            } else if (hovered(var3, 1098.0F, 296.0F, 24.0F, 25.0F)) {
               this.autoBuildModule.П(1, -1);
               return true;
            } else if (hovered(var3, 1176.0F, 296.0F, 24.0F, 25.0F)) {
               this.autoBuildModule.П(1, 1);
               return true;
            } else if (hovered(var3, 1098.0F, 326.0F, 24.0F, 25.0F)) {
               this.autoBuildModule.П(2, -1);
               return true;
            } else if (hovered(var3, 1176.0F, 326.0F, 24.0F, 25.0F)) {
               this.autoBuildModule.П(2, 1);
               return true;
            } else if (hovered(var3, 1160.0F, 358.0F, 48.0F, 22.0F)) {
               this.autoBuildModule.ас();
               return true;
            } else if (hovered(var3, 1160.0F, 386.0F, 48.0F, 22.0F)) {
               this.autoBuildModule.ая();
               return true;
            } else if (hovered(var3, 1138.0F, 424.0F, 70.0F, 24.0F)) {
               this.хр = 0L;
               this.refreshMaterials();
               return true;
            } else if (hovered(var3, 610.0F, 674.0F, 132.0F, 42.0F)) {
               this.openFolder();
               return true;
            } else if (hovered(var3, 752.0F, 674.0F, 140.0F, 42.0F)
               && this.field_417__b28mlmw7vZdNZK8r_518kxh != null
               && !this.field_417__b28mlmw7vZdNZK8r_518kxh.ЬO()) {
               this.publish();
               return true;
            } else if (hovered(var3, 904.0F, 674.0F, 90.0F, 42.0F)) {
               this.refreshEntries();
               if (this.scriptFileMetadata != null) {
                  this.selectEntry(this.scriptFileMetadata);
               }

               return true;
            } else if (hovered(var3, 1004.0F, 674.0F, 212.0F, 42.0F) && this.field_417__b28mlmw7vZdNZK8r_518kxh != null && !this.autoBuildModule.ХН()) {
               String var12;
               try {
                  var12 = this.autoBuildModule.к(this.field_417__b28mlmw7vZdNZK8r_518kxh);
               } catch (Throwable var10) {
                  var12 = var10.getMessage() == null ? аФА : var10.getMessage();
               }

               if (var12 != null) {
                  this.л7 = var12;
                  this.П必 = true;
                  return true;
               } else {
                  this.л7 = аФг;
                  this.П必 = false;
                  this.onClose();
                  return true;
               }
            } else {
               return super.mouseClicked(var1, var2);
            }
         }
      }
   }

   protected void init() {
      this.refreshEntries();
      if (this.scriptFileMetadata == null && !this.З西.isEmpty()) {
         this.selectEntry(this.З西.getFirst());
      } else if (this.scriptFileMetadata != null) {
         this.selectEntry(this.scriptFileMetadata);
      }

      this.layout();
   }

   private static String sizeText(long var0) {
      if (var0 < 1024L) {
         return var0 + " B";
      } else {
         return var0 < 1048576L ? String.format(Locale.ROOT, аФ2, (double)var0 / 1024.0) : String.format(Locale.ROOT, аФ8, (double)var0 / 1048576.0);
      }
   }

   private void publish() {
      if (this.field_417__b28mlmw7vZdNZK8r_518kxh != null) {
         String var1 = this.minecraft.player == null ? this.field_417__b28mlmw7vZdNZK8r_518kxh.IБ() : this.minecraft.player.getName().getString();

         try {
            ScriptFileMetadata var2 = SchematicRepository.т(this.field_417__b28mlmw7vZdNZK8r_518kxh, var1);
            this.field_417__cvHADqsjv5AhF5Pt_NvZ87cfnxkHsyHaK_cyiuom = AutoBuildScreen.SchematicTab.ALL;
            this.refreshEntries();
            this.ЗБ.stream().filter(var1x -> var1x.relativePath().equals(var2.relativePath())).findFirst().ifPresent(this::selectEntry);
            this.л7 = "Опубликовано: public/" + var2.file().getFileName();
            this.П必 = false;
         } catch (RuntimeException | IOException var31) {
            this.л7 = "Не удалось опубликовать: " + var31.getMessage();
            this.П必 = true;
         }
      }
   }

   private void drawHeader(Vector2f var1) {
      this.rect(24.0F, 22.0F, 46.0F, 46.0F, 13.0F, tint(this.зЧ, 36));
      this.stack(Items.BRICKS.getDefaultInstance(), 35.0F, 33.0F, 25.0F);
      this.text(SdfFonts.medium(), аръ, 84.0F, 20.0F, 25, -986118);
      this.text(SdfFonts.regular(), арЧ, 85.0F, 50.0F, 12, -6576196);
      boolean var2 = EmbeddedBaritoneAdapter.method_32_41f();
      this.rect(1020.0F, 26.0F, 170.0F, 34.0F, 10.0F, -15722203);
      this.outline(1020.0F, 26.0F, 170.0F, 34.0F, 10.0F, var2 ? tint(-7944026, 100) : tint(-29299, 100));
      this.rect(1034.0F, 39.0F, 8.0F, 8.0F, 4.0F, var2 ? -7944026 : -29299);
      this.text(SdfFonts.medium(), var2 ? аре : арМ, 1049.0F, 33.0F, 11, var2 ? -7944026 : -29299);
      this.button(var1, 1194.0F, 26.0F, 30.0F, 34.0F, ар弟, false, true);
      this.rect(24.0F, 84.0F, 1192.0F, 1.0F, 0.0F, -13616564);
   }

   private void smallButton(Vector2f var1, float var2, float var3, float var4, float var5, String var6) {
      boolean var7 = hovered(var1, var2, var3, var4, var5);
      this.rect(var2, var3, var4, var5, 7.0F, var7 ? -13286050 : -14537410);
      this.centered(var6, var2, var3 + 6.0F, var4, 10, var7 ? this.зЧ : -986118);
   }

   private static String normalize(String var0) {
      return var0 == null ? "" : var0.toLowerCase(Locale.ROOT).replace('ё', 'е').strip();
   }

   private void layout() {
      float var1 = (float)this.minecraft.getWindow().getScreenWidth();
      float var2 = (float)this.minecraft.getWindow().getScreenHeight();
      this.Р9 = Math.max(0.1F, Math.min(1.0F, Math.min((var1 - 28.0F) / 1240.0F, (var2 - 28.0F) / 740.0F)));
      this.Рд = (var1 - 1240.0F * this.Р9) * 0.5F;
      this.РИ = (var2 - 740.0F * this.Р9) * 0.5F;
   }

   private Vector2f mouse(double var1, double var3) {
      Vector2f var5 = ScreenProjection.guiToPixels(var1, var3);
      return new Vector2f((var5.x - this.Рд) / this.Р9, (var5.y - this.РИ) / this.Р9);
   }

   private static record ProgressValue(float unit, int drawn, int total) {
   }

   private static record ProjectedBlock(int x, int y, int z, ItemStack stack, int color) {
   }

   private static record ProjectedItem(float x, float y, double depth, ItemStack stack, int color) {
   }

   private static enum SchematicTab {
      ALL("Все"),
      MINE("Мои"),
      PUBLIC("Публичные");

      private final String лв;

      private SchematicTab(String var3) {
         this.лв = var3;
      }
   }
}
