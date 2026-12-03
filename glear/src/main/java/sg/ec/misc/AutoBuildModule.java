package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.VertexConsumer;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public final class AutoBuildModule extends Module {
   private static final int тю = 32768;
   private final ModeSetting rotationSetting;
   private final ModeSetting reflectionSetting;
   private final ModeSetting anchorSetting;
   private final SliderSetting distanceSetting;
   private final SliderSetting offsetXSetting;
   private final SliderSetting offsetYSetting;
   private final SliderSetting offsetZSetting;
   private final BooleanSetting breakObstructionsSetting;
   private final BooleanSetting replaceGrassAndSnowSetting;
   private final BooleanSetting showGhostSetting;
   private final KeybindSetting cancelKeybindSetting;
   private final TextSetting schematicSetting;
   private final ActionSetting openSchematicLibrarySetting;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<InputKeyEvent> inputKeyEventListener;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private BuildSchematic field_41d__b28mlmw7vZdNZK8r_518kxh;
   private String ъя;
   private BuildSchematic.BaritoneSchematic field_41d__b28mlmw7vZdNZK8r_BINcCy8oBylqjRxE_1cvsjah;
   private String ъ5;
   private BlockPos ю;
   private AutoBuildModule.BuildPhase field_417__AutoBuildModule_C_3W1s9lj96Qexcpl7_cts6pn;
   private List<AutoBuildModule.Placement> Нъ;
   private BitSet field_417__BitSet_1rr62r9;
   private int тм;
   private int ть;
   private int ти;
   private int те;
   private int тМ;
   private String ъэ;
   private boolean фш;
   private static final String MODULE_NAME = new String("AutoBuild");
   private static final String MODULE_DESCRIPTION = new String("Автоматическая стройка по схематикам из папки Dimasik/schematics");
   private static final String а3г = new String("Поворот");
   private static final String а3Ж = new String("0°");
   private static final String а3Э = new String("90°");
   private static final String а3Й = new String("180°");
   private static final String а3Ф = new String("270°");
   private static final String а3Ю = new String("Отражение");
   private static final String а3ъ = new String("Нет");
   private static final String а3Л = new String("По X");
   private static final String а3O = new String("По Z");
   private static final String а3Т = new String("Привязка");
   private static final String а3Ч = new String("Перед игроком");
   private static final String а3в = new String("На игроке");
   private static final String а3ж = new String("Дистанция");
   private static final float а3щ = 24.0F;
   private static final String а37 = new String("Смещение X");
   private static final float а3l = -64.0F;
   private static final float а3о = 64.0F;
   private static final String а3Ъ = new String("Смещение Y");
   private static final float а3й = -32.0F;
   private static final float а3Я = 64.0F;
   private static final String а3Ц = new String("Смещение Z");
   private static final float а34 = -64.0F;
   private static final float а3я = 64.0F;
   private static final String а35 = new String("Ломать мешающие блоки");
   private static final String а3э = new String("Заменять траву/снег");
   private static final String а32 = new String("Показывать призрак");
   private static final String а36 = new String("Клавиша отмены");
   private static final String а38 = new String("Схема");
   private static final String а3ю = new String("Открыть схемотеку");
   private static final String а3м = new String("Стройка отменена биндом");
   private static final String а3ь = new String("Перед игроком");
   private static final String а3и = new String("Некорректный путь схемы");
   private static final String а3е = new String("Не удалось загрузить схему");
   private static final String а3М = new String("90°");
   private static final String а3ч = new String("180°");
   private static final String а3п = new String("270°");
   private static final String а3Ы = new String("По X");
   private static final String а3诶 = new String("По Z");
   private static final String а3Б = new String("0°");
   private static final String а3西 = new String("Нет");
   private static final String а3К = new String("Перед игроком");
   private static final String а3弟 = new String("На игроке");
   private static final String а3О = new String("Стройка уже идёт");
   private static final String а3В = new String("Схема не выбрана");
   private static final String а3Ь = new String("Нет активного мира");
   private static final String а3У = new String("В схеме нет блоков");
   private static final String а3б = new String("В схеме нет блоков, которые можно поставить");
   private static final String а3С = new String("Схема не загружена");
   private static final String а3д = new String("allowPlace");
   private static final String а3И = new String("allowBreak");
   private static final String а39 = new String("allowInventory");
   private static final String а3к = new String("buildInLayers");
   private static final String а33 = new String("layerOrder");
   private static final String а3衣 = new String("distanceTrim");
   private static final String а3Х = new String("rightClickContainerOnArrival");
   private static final String а31 = new String("mapArtMode");
   private static final String а3н = new String("okIfWater");
   private static final String а3_ = new String("AutoBuild");
   private static final String а30 = new String("В схеме нечего строить");
   private static final String а3у = new String("Мир или схема пропали");
   private static final int а3I = 32768;
   private static final int а3ы = 131072;
   private static final String а3ш = new String("?");
   private static final String а3ц = new String("AutoBuild");
   private static final String а衣Е = new String("Нет мира");
   private static final String а衣З = new String(", ");
   private static final int а衣Н = -11549705;
   private static final int а衣Щ = -1593835521;

   public ModeSetting getAnchorSetting() {
      return this.anchorSetting;
   }

   public List<AutoBuildModule.MaterialCount> уГ() {
      BuildSchematic.BaritoneSchematic var1 = this.method_43a__b28mlmw7vZdNZK8r_BINcCy8oBylqjRxE_1cvsjah();
      return var1 == null ? List.of() : this.method_43a__List_1wvunsu(var1, this.к(var1));
   }

   public BooleanSetting getBreakObstructionsSetting() {
      return this.breakObstructionsSetting;
   }

   public SliderSetting getOffsetXSetting() {
      return this.offsetXSetting;
   }

   private void аl() {
      BuildSchematic.BaritoneSchematic var1 = this.method_43a__b28mlmw7vZdNZK8r_BINcCy8oBylqjRxE_1cvsjah();
      BlockPos var2 = this.ю != null ? this.ю : this.к(var1);
      if (var1 == null) {
         this.к衣(а3С);
      } else {
         this.ю = var2;

         try {
            EmbeddedBaritoneAdapter.жл();
            EmbeddedBaritoneAdapter.method_32(а3д, true);
            EmbeddedBaritoneAdapter.method_32(а3И, this.breakObstructionsSetting.getValue());
            EmbeddedBaritoneAdapter.method_32(а39, true);
            EmbeddedBaritoneAdapter.method_32(а3к, true);
            EmbeddedBaritoneAdapter.method_32(а33, false);
            EmbeddedBaritoneAdapter.method_32(а3衣, false);
            EmbeddedBaritoneAdapter.method_32(а3Х, false);
            EmbeddedBaritoneAdapter.method_32(а31, false);
            EmbeddedBaritoneAdapter.method_32(а3н, true);
            EmbeddedBaritoneAdapter.жН();
            EmbeddedBaritoneAdapter.жИ();
            String var3 = EmbeddedBaritoneAdapter.Д(а3_, var1, var2);
            if (var3 != null) {
               this.к衣("Baritone: " + var3);
               return;
            }

            if (EmbeddedBaritoneAdapter.method_32_419()) {
               EmbeddedBaritoneAdapter.жА();
            }
         } catch (Throwable var7) {
            var7.printStackTrace();
            this.к衣("Baritone: " + var7.getMessage());
            return;
         }

         ArrayList var8 = new ArrayList(var1.Эс());

         for (BlockPos var5 : var1.С()) {
            BlockState var6 = var1.method_37(var5.getX(), var5.getY(), var5.getZ());
            if (BuildSchematic.Ъ(var6)) {
               var8.add(new AutoBuildModule.Placement(var5.immutable(), var2.offset(var5), var6));
            }
         }

         if (var8.isEmpty()) {
            this.к衣(а30);
         } else {
            this.Нъ = var8;
            this.field_417__BitSet_1rr62r9 = new BitSet(this.Нъ.size());
            this.field_417__BitSet_1rr62r9.set(0, this.Нъ.size());
            this.тм = 0;
            this.те = 0;
            this.ть = 0;
            this.тМ = 0;
            this.field_417__AutoBuildModule_C_3W1s9lj96Qexcpl7_cts6pn = AutoBuildModule.BuildPhase.BUILD;
            this.кЮ(
               "Стройка началась: "
                  + this.field_41d__b28mlmw7vZdNZK8r_518kxh.IЙ()
                  + " ("
                  + var1.ЭД()
                  + "x"
                  + var1.ЭГ()
                  + "x"
                  + var1.Э西()
                  + ", блоков: "
                  + this.Нъ.size()
                  + ")"
            );
            this.кЮ("Оригинал: " + var2.toShortString() + ". Материалы проверены по инвентарю.");
         }
      }
   }

   private void кц(PlayerTickEvent var1) {
      if (!this.фш) {
         if (MC.player != null && MC.level != null) {
            try {
               switch (this.field_417__AutoBuildModule_C_3W1s9lj96Qexcpl7_cts6pn) {
                  case START_PENDING:
                     this.аl();
                     break;
                  case BUILD:
                     this.аУ();
                     break;
                  case STOP_PENDING:
                     this.аI();
               }
            } catch (Throwable var3) {
               var3.printStackTrace();
               this.к衣("Ошибка: " + var3.getClass().getSimpleName() + (var3.getMessage() == null ? "" : ": " + var3.getMessage()));
            }
         } else if (this.field_417__AutoBuildModule_C_3W1s9lj96Qexcpl7_cts6pn != AutoBuildModule.BuildPhase.IDLE) {
            this.аМ();
            this.field_417__AutoBuildModule_C_3W1s9lj96Qexcpl7_cts6pn = AutoBuildModule.BuildPhase.IDLE;
         }
      }
   }

   private AutoBuildModule.Placement method_43a__AutoBuildModule_yWwm9sumOO3TNd9r_7g6y6b() {
      if (this.Нъ.isEmpty()) {
         return null;
      } else {
         for (int var1 = this.field_417__BitSet_1rr62r9.nextSetBit(0); var1 >= 0; var1 = this.field_417__BitSet_1rr62r9.nextSetBit(var1 + 1)) {
            if (var1 < this.Нъ.size()) {
               return this.Нъ.get(var1);
            }
         }

         return this.Нъ.getFirst();
      }
   }

   private void уО(int var1) {
      if (!this.Нъ.isEmpty() && !this.field_417__BitSet_1rr62r9.isEmpty()) {
         int var2 = this.Нъ.size();
         int var3 = 0;

         while (var3 < var1 && !this.field_417__BitSet_1rr62r9.isEmpty()) {
            if (this.тм >= var2) {
               this.тм = 0;
            }

            int var4 = this.тм++;
            var3++;
            if (this.field_417__BitSet_1rr62r9.get(var4)) {
               AutoBuildModule.Placement var5 = this.Нъ.get(var4);
               if (BuildSchematic.И(MC.level.getBlockState(var5.world()), var5.desired())) {
                  this.field_417__BitSet_1rr62r9.clear(var4);
               }
            }
         }
      }
   }

   private void а2() {
      if (MC.player != null) {
         if (!this.isEnabled()) {
            this.enable();
         } else {
            MC.gui.setScreen(new AutoBuildScreen(this));
         }
      }
   }

   public void у衣(int var1) {
      this.к(this.reflectionSetting, var1);
      this.ъ5 = null;
   }

   private void аУ() {
      if (this.field_41d__b28mlmw7vZdNZK8r_518kxh != null && MC.level != null) {
         boolean var1 = EmbeddedBaritoneAdapter.method_32_441();
         boolean var2 = EmbeddedBaritoneAdapter.method_32_419();
         if (var2) {
            EmbeddedBaritoneAdapter.жА();
            this.ть = 0;
         } else if (var1) {
            this.ть = 0;
         } else {
            this.ть++;
         }

         if (var1) {
            AutoBuildModule.Placement var3 = this.method_417__AutoBuildModule_yWwm9sumOO3TNd9r_7g6y6b();
            if (var3 != null) {
               this.тМ++;
               if (this.тМ > 100) {
                  this.к衣("Игрок стоит в точке постройки " + var3.world().toShortString() + ". Отойди от схемы и запусти стройку снова");
                  return;
               }
            } else {
               this.тМ = 0;
            }
         } else {
            this.тМ = 0;
         }

         if (++this.те % 5 == 0) {
            this.уО(var1 ? '耀' : 131072);
            this.а7();
         }

         if (this.field_417__BitSet_1rr62r9.isEmpty()) {
            this.кЮ("Постройка завершена: " + this.field_41d__b28mlmw7vZdNZK8r_518kxh.IЙ());
            this.к衣(null);
         } else if (this.ть > 100) {
            if (this.ти < 3) {
               this.ти++;
               this.ть = 0;
               this.аЮ();
            } else {
               AutoBuildModule.Placement var5 = this.method_43a__AutoBuildModule_yWwm9sumOO3TNd9r_7g6y6b();
               String var4 = var5 == null ? а3ш : var5.world().toShortString();
               this.к衣("Baritone остановился. Проверь место/материалы около " + var4);
            }
         }
      } else {
         this.к衣(а3у);
      }
   }

   private void Ч(InputKeyEvent var1) {
      int var2 = this.cancelKeybindSetting.getValue();
      if (var2 != -1
         && var2 == var1.getKeyCode()
         && var1.getAction() == 1
         && this.field_417__AutoBuildModule_C_3W1s9lj96Qexcpl7_cts6pn != AutoBuildModule.BuildPhase.IDLE) {
         this.к衣(а3м);
      }
   }

   private void кЮ(String var1) {
      try {
         if (MC.player != null) {
            ChatMessages.show(var1);
         }
      } catch (Throwable var3) {
      }
   }

   private void ар() {
      this.field_417__AutoBuildModule_C_3W1s9lj96Qexcpl7_cts6pn = AutoBuildModule.BuildPhase.IDLE;
      this.Нъ = List.of();
      this.field_417__BitSet_1rr62r9 = new BitSet();
      this.тм = 0;
      this.ть = 0;
      this.ти = 0;
      this.те = 0;
      this.тМ = 0;
      this.ъэ = null;
      this.ю = null;
   }

   private void уХ(WorldRenderEvent var1) {
      if (this.isEnabled() && this.showGhostSetting.getValue() && MC.level != null && MC.player != null) {
         BuildSchematic.BaritoneSchematic var2 = this.method_43a__b28mlmw7vZdNZK8r_BINcCy8oBylqjRxE_1cvsjah();
         if (var2 != null) {
            BlockPos var3 = this.к(var2);

            try {
               VertexConsumer var4 = var1.getBuffers().getBuffer(XrayRenderTypes.LINES);
               Vec3 var5 = var1.getCameraPosition();
               WorldGeometryRenderer.drawBox(
                  var1.getPoseStack(),
                  var4,
                  var5,
                  (double)var3.getX(),
                  (double)var3.getY(),
                  (double)var3.getZ(),
                  (double)(var3.getX() + var2.ЭД()),
                  (double)(var3.getY() + var2.ЭГ()),
                  (double)(var3.getZ() + var2.Э西()),
                  -11549705,
                  false
               );
               int var6 = 0;
               int var7 = 0;

               for (BlockPos var9 : var2.С()) {
                  if (++var6 > 4000 || var7 >= 220) {
                     break;
                  }

                  BlockPos var10 = var3.offset(var9);
                  BlockState var11 = var2.method_37(var9.getX(), var9.getY(), var9.getZ());
                  if (BuildSchematic.Ъ(var11) && !BuildSchematic.И(MC.level.getBlockState(var10), var11)) {
                     WorldGeometryRenderer.drawBox(
                        var1.getPoseStack(),
                        var4,
                        var5,
                        (double)var10.getX(),
                        (double)var10.getY(),
                        (double)var10.getZ(),
                        (double)(var10.getX() + 1),
                        (double)(var10.getY() + 1),
                        (double)(var10.getZ() + 1),
                        -1593835521,
                        false
                     );
                     var7++;
                  }
               }
            } catch (Throwable var12) {
            }
         }
      }
   }

   public void уЮ(int var1) {
      this.к(this.anchorSetting, var1);
      this.ъ5 = null;
   }

   public SliderSetting getOffsetYSetting() {
      return this.offsetYSetting;
   }

   public String ФУ() {
      return this.schematicSetting.getValue() == null ? "" : this.schematicSetting.getValue();
   }

   private void аЮ() {
      BuildSchematic.BaritoneSchematic var1 = this.method_43a__b28mlmw7vZdNZK8r_BINcCy8oBylqjRxE_1cvsjah();
      if (var1 != null) {
         try {
            EmbeddedBaritoneAdapter.жН();
            EmbeddedBaritoneAdapter.жИ();
            String var2 = EmbeddedBaritoneAdapter.Д(а3ц, var1, this.ю);
            if (var2 != null) {
               this.к衣("Не удалось перезапустить Baritone: " + var2);
            } else {
               EmbeddedBaritoneAdapter.жА();
            }
         } catch (Throwable var3) {
         }
      }
   }

   public AutoBuildModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.rotationSetting = new ModeSetting(а3г, 0, new SettingOption(а3Ж), new SettingOption(а3Э), new SettingOption(а3Й), new SettingOption(а3Ф));
      this.reflectionSetting = new ModeSetting(а3Ю, 0, new SettingOption(а3ъ), new SettingOption(а3Л), new SettingOption(а3O));
      this.anchorSetting = new ModeSetting(а3Т, 0, new SettingOption(а3Ч), new SettingOption(а3в));
      this.distanceSetting = new SliderSetting(а3ж, 2.0F, 0.0F, 24.0F).withStep(1.0F).visibleWhen(this::Хт);
      this.offsetXSetting = new SliderSetting(а37, 0.0F, -64.0F, 64.0F).withStep(1.0F);
      this.offsetYSetting = new SliderSetting(а3Ъ, 0.0F, -32.0F, 64.0F).withStep(1.0F);
      this.offsetZSetting = new SliderSetting(а3Ц, 0.0F, -64.0F, 64.0F).withStep(1.0F);
      this.breakObstructionsSetting = new BooleanSetting(а35, false);
      this.replaceGrassAndSnowSetting = new BooleanSetting(а3э, true);
      this.showGhostSetting = new BooleanSetting(а32, true);
      this.cancelKeybindSetting = new KeybindSetting(а36, -1);
      this.schematicSetting = new TextSetting(а38, "").visibleWhen(() -> false);
      this.openSchematicLibrarySetting = new ActionSetting(а3ю).onAction(this::а2).method_418__ActionSetting_1k40qf3();
      this.playerTickEventListener = this::кц;
      this.inputKeyEventListener = this::Ч;
      this.worldRenderEventListener = this::уХ;
      this.field_417__AutoBuildModule_C_3W1s9lj96Qexcpl7_cts6pn = AutoBuildModule.BuildPhase.IDLE;
      this.Нъ = List.of();
      this.field_417__BitSet_1rr62r9 = new BitSet();
      this.addSettings(
         new Setting[]{
            this.rotationSetting,
            this.reflectionSetting,
            this.anchorSetting,
            this.distanceSetting,
            this.offsetXSetting,
            this.offsetYSetting,
            this.offsetZSetting,
            this.breakObstructionsSetting,
            this.replaceGrassAndSnowSetting,
            this.showGhostSetting,
            this.cancelKeybindSetting,
            this.schematicSetting,
            this.openSchematicLibrarySetting
         }
      );
      SchematicRepository.цI();
   }

   public BooleanSetting getReplaceGrassAndSnowSetting() {
      return this.replaceGrassAndSnowSetting;
   }

   public SliderSetting getDistanceSetting() {
      return this.distanceSetting;
   }

   public void ая() {
      this.replaceGrassAndSnowSetting.setValue(Boolean.valueOf(!this.replaceGrassAndSnowSetting.getValue()));
   }

   @Override
   public void onEnable() {
      SchematicRepository.цI();
      this.а2();
   }

   public List<AutoBuildModule.MaterialCount> method_43a__List_1wvunsu(BuildSchematic.BaritoneSchematic var1, BlockPos var2) {
      if (var1 != null && MC.player != null && MC.level != null && var2 != null) {
         HashMap<Item, Integer> var3 = new HashMap<>();

         for (BlockPos var5 : var1.С()) {
            BlockPos var6 = var2.offset(var5);
            BlockState var7 = var1.method_37(var5.getX(), var5.getY(), var5.getZ());
            if (BuildSchematic.Ъ(var7) && !BuildSchematic.И(MC.level.getBlockState(var6), var7)) {
               Item var8 = BuildSchematic.method_418__Item_14b9q8u(var7);
               var3.merge(var8, 1, Integer::sum);
            }
         }

         ArrayList<AutoBuildModule.MaterialCount> var9 = new ArrayList<>(var3.size());

         for (Entry<Item, Integer> var11 : var3.entrySet()) {
            var9.add(new AutoBuildModule.MaterialCount(var11.getKey(), var11.getValue(), this.method_34(var11.getKey())));
         }

         var9.sort(
            Comparator.comparingInt(AutoBuildModule.MaterialCount::missing)
               .reversed()
               .thenComparing(var0 -> var0.item().getDefaultInstance().getItemName().getString(), String.CASE_INSENSITIVE_ORDER)
         );
         return var9;
      } else {
         return List.of();
      }
   }

   public boolean ХН() {
      return this.field_417__AutoBuildModule_C_3W1s9lj96Qexcpl7_cts6pn == AutoBuildModule.BuildPhase.START_PENDING
         || this.field_417__AutoBuildModule_C_3W1s9lj96Qexcpl7_cts6pn == AutoBuildModule.BuildPhase.BUILD;
   }

   private void аМ() {
      try {
         if (this.field_417__AutoBuildModule_C_3W1s9lj96Qexcpl7_cts6pn == AutoBuildModule.BuildPhase.START_PENDING
            || this.field_417__AutoBuildModule_C_3W1s9lj96Qexcpl7_cts6pn == AutoBuildModule.BuildPhase.BUILD
            || this.field_417__AutoBuildModule_C_3W1s9lj96Qexcpl7_cts6pn == AutoBuildModule.BuildPhase.STOP_PENDING) {
            EmbeddedBaritoneAdapter.жИ();
            EmbeddedBaritoneAdapter.жН();
         }
      } catch (Throwable var2) {
      }
   }

   private String З(BuildSchematic.BaritoneSchematic var1, BlockPos var2) {
      List<AutoBuildModule.MaterialCount> var3 = this.method_43a__List_1wvunsu(var1, var2);
      ArrayList var4 = new ArrayList();

      for (AutoBuildModule.MaterialCount var6 : var3) {
         if (var6.missing() > 0) {
            var4.add(var6.item().getDefaultInstance().getItemName().getString() + " x" + var6.missing());
            if (var4.size() >= 8) {
               break;
            }
         }
      }

      return var4.isEmpty() ? null : "Не хватает: " + String.join(а衣З, var4);
   }

   private void аI() {
      if (!this.фш) {
         this.фш = true;

         try {
            this.аМ();
            if (this.ъэ != null && !this.ъэ.isBlank()) {
               this.кЮ(this.ъэ);
            }

            this.field_417__AutoBuildModule_C_3W1s9lj96Qexcpl7_cts6pn = AutoBuildModule.BuildPhase.IDLE;
            this.ар();
         } finally {
            this.фш = false;
         }

         if (this.isEnabled()) {
            this.disable();
         }
      }
   }

   public void к(ScriptFileMetadata var1) {
      if (var1 == null) {
         this.schematicSetting.setValue("");
         this.field_41d__b28mlmw7vZdNZK8r_518kxh = null;
         this.ъя = null;
      } else {
         this.schematicSetting.setValue(var1.relativePath());
         this.ал();
      }
   }

   public Mirror method_43a__Mirror_70m6d9() {
      String var1 = this.Фз();

      return switch (var1) {
         case "По X" -> Mirror.LEFT_RIGHT;
         case "По Z" -> Mirror.FRONT_BACK;
         default -> Mirror.NONE;
      };
   }

   public BuildSchematic method_43a__b28mlmw7vZdNZK8r_518kxh() {
      if (this.field_41d__b28mlmw7vZdNZK8r_518kxh == null && this.ъя == null && !this.ФУ().isBlank()) {
         this.ал();
      }

      return this.field_41d__b28mlmw7vZdNZK8r_518kxh;
   }

   public String к(BuildSchematic var1) {
      if (this.field_417__AutoBuildModule_C_3W1s9lj96Qexcpl7_cts6pn != AutoBuildModule.BuildPhase.IDLE) {
         return а3О;
      } else if (var1 == null) {
         return а3В;
      } else if (MC.player != null && MC.level != null) {
         BuildSchematic.BaritoneSchematic var2 = var1.И(this.method_43a__Rotation_faaigs(), this.method_43a__Mirror_70m6d9());
         if (var2.Эс() == 0) {
            return а3У;
         } else {
            boolean var3 = false;

            for (BlockPos var5 : var2.С()) {
               if (BuildSchematic.Ъ(var2.method_37(var5.getX(), var5.getY(), var5.getZ()))) {
                  var3 = true;
                  break;
               }
            }

            if (!var3) {
               return а3б;
            } else {
               BlockPos var7 = this.к(var2);
               String var8 = this.method_43a__String_10kvj7p(var2, var7);
               if (var8 != null) {
                  return var8;
               } else {
                  String var6 = this.З(var2, var7);
                  if (var6 != null) {
                     return var6;
                  } else {
                     this.field_41d__b28mlmw7vZdNZK8r_518kxh = var1;
                     this.ъя = null;
                     this.field_41d__b28mlmw7vZdNZK8r_BINcCy8oBylqjRxE_1cvsjah = var2;
                     this.ъ5 = System.identityHashCode(var1) + "|" + this.ФУ() + "|" + this.ФВ() + "|" + this.Фз();
                     this.ю = var7;
                     this.ъэ = null;
                     this.ть = 0;
                     this.ти = 0;
                     this.те = 0;
                     this.field_417__AutoBuildModule_C_3W1s9lj96Qexcpl7_cts6pn = AutoBuildModule.BuildPhase.START_PENDING;
                     return null;
                  }
               }
            }
         }
      } else {
         return а3Ь;
      }
   }

   private void к(ModeSetting var1, int var2) {
      List<SettingOption> var3 = var1.getValue();
      if (!var3.isEmpty()) {
         int var4 = Math.max(0, var3.indexOf(var1.getSelectedOption()));
         int var5 = Math.floorMod(var4 + var2, var3.size());
         var1.select(var3.get(var5));
      }
   }

   public boolean Хт() {
      return this.anchorSetting.getSelectedOption() != null && а3ь.equals(this.anchorSetting.getSelectedOption().getName());
   }

   public void уб(int var1) {
      this.к(this.rotationSetting, var1);
      this.ъ5 = null;
   }

   public void П(int var1, int var2) {
      SliderSetting var3 = switch (var1) {
         case 1 -> this.offsetYSetting;
         case 2 -> this.offsetZSetting;
         default -> this.offsetXSetting;
      };
      var3.setValue(var3.getValue() + (float)var2);
   }

   private String method_43a__String_10kvj7p(BuildSchematic.BaritoneSchematic var1, BlockPos var2) {
      if (MC.level == null) {
         return а衣Е;
      } else {
         for (BlockPos var4 : var1.С()) {
            BlockPos var5 = var2.offset(var4);
            BlockState var6 = MC.level.getBlockState(var5);
            BlockState var7 = var1.method_37(var4.getX(), var4.getY(), var4.getZ());
            if (BuildSchematic.Ъ(var7)
               && !var6.isAir()
               && !BuildSchematic.И(var6, var7)
               && (!this.replaceGrassAndSnowSetting.getValue() || !var6.canBeReplaced())
               && !this.breakObstructionsSetting.getValue()) {
               return "Место занято: " + var6.getBlock().getName().getString() + " @ " + var5.toShortString() + ". Включи «Ломать мешающие блоки»";
            }
         }

         return null;
      }
   }

   public String Фз() {
      return this.reflectionSetting.getSelectedOption() == null ? а3西 : this.reflectionSetting.getSelectedOption().getName();
   }

   public Rotation method_43a__Rotation_faaigs() {
      String var1 = this.ФВ();

      return switch (var1) {
         case "90°" -> Rotation.CLOCKWISE_90;
         case "180°" -> Rotation.CLOCKWISE_180;
         case "270°" -> Rotation.COUNTERCLOCKWISE_90;
         default -> Rotation.NONE;
      };
   }

   public String Фщ() {
      return this.anchorSetting.getSelectedOption() == null ? а3К : this.anchorSetting.getSelectedOption().getName();
   }

   private void ал() {
      this.field_41d__b28mlmw7vZdNZK8r_518kxh = null;
      this.ъя = null;
      this.field_41d__b28mlmw7vZdNZK8r_BINcCy8oBylqjRxE_1cvsjah = null;
      this.ъ5 = null;
      String var1 = this.ФУ();
      if (!var1.isBlank()) {
         Path var2 = SchematicRepository.ц(var1);
         if (var2 == null) {
            this.ъя = а3и;
         } else {
            try {
               this.field_41d__b28mlmw7vZdNZK8r_518kxh = SchematicRepository.method_442__b28mlmw7vZdNZK8r_518kxh(var2);
            } catch (Throwable var4) {
               this.ъя = var4.getMessage() == null ? а3е : var4.getMessage();
            }
         }
      }
   }

   private AutoBuildModule.Placement method_417__AutoBuildModule_yWwm9sumOO3TNd9r_7g6y6b() {
      if (MC.player != null && !this.Нъ.isEmpty()) {
         BlockPos var1 = MC.player.blockPosition();
         BlockPos var2 = var1.above();

         for (int var3 = this.field_417__BitSet_1rr62r9.nextSetBit(0);
            var3 >= 0 && var3 < this.Нъ.size();
            var3 = this.field_417__BitSet_1rr62r9.nextSetBit(var3 + 1)
         ) {
            AutoBuildModule.Placement var4 = this.Нъ.get(var3);
            if (var4.world().equals(var1) || var4.world().equals(var2)) {
               return var4;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public String Ф7() {
      return this.ъя;
   }

   private void к衣(String var1) {
      if (this.field_417__AutoBuildModule_C_3W1s9lj96Qexcpl7_cts6pn != AutoBuildModule.BuildPhase.STOP_PENDING) {
         this.ъэ = var1;
         this.field_417__AutoBuildModule_C_3W1s9lj96Qexcpl7_cts6pn = AutoBuildModule.BuildPhase.STOP_PENDING;
      }
   }

   public ModeSetting getReflectionSetting() {
      return this.reflectionSetting;
   }

   public BuildSchematic.BaritoneSchematic method_43a__b28mlmw7vZdNZK8r_BINcCy8oBylqjRxE_1cvsjah() {
      BuildSchematic var1 = this.method_43a__b28mlmw7vZdNZK8r_518kxh();
      if (var1 == null) {
         return null;
      } else {
         String var2 = System.identityHashCode(var1) + "|" + this.ФУ() + "|" + this.ФВ() + "|" + this.Фз();
         if (this.field_41d__b28mlmw7vZdNZK8r_BINcCy8oBylqjRxE_1cvsjah == null || !var2.equals(this.ъ5)) {
            this.field_41d__b28mlmw7vZdNZK8r_BINcCy8oBylqjRxE_1cvsjah = var1.И(this.method_43a__Rotation_faaigs(), this.method_43a__Mirror_70m6d9());
            this.ъ5 = var2;
         }

         return this.field_41d__b28mlmw7vZdNZK8r_BINcCy8oBylqjRxE_1cvsjah;
      }
   }

   public String ФВ() {
      return this.rotationSetting.getSelectedOption() == null ? а3Б : this.rotationSetting.getSelectedOption().getName();
   }

   public SliderSetting getOffsetZSetting() {
      return this.offsetZSetting;
   }

   public void уI(int var1) {
      this.distanceSetting.setValue(this.distanceSetting.getValue() + (float)var1);
   }

   public void ас() {
      this.breakObstructionsSetting.setValue(Boolean.valueOf(!this.breakObstructionsSetting.getValue()));
   }

   public int method_34(Item var1) {
      if (MC.player == null) {
         return 0;
      } else {
         int var2 = 0;

         for (int var3 = 0; var3 < 36; var3++) {
            ItemStack var4 = MC.player.getInventory().getItem(var3);
            if (var4.is(var1)) {
               var2 += var4.getCount();
            }
         }

         ItemStack var5 = MC.player.getOffhandItem();
         if (var5.is(var1)) {
            var2 += var5.getCount();
         }

         return var2;
      }
   }

   public BlockPos к(BuildSchematic.BaritoneSchematic var1) {
      if (var1 != null && MC.player != null) {
         int var2 = var1.ЭД();
         int var3 = var1.Э西();
         BlockPos var4 = MC.player.blockPosition();
         BlockPos var5;
         if (а3弟.equals(this.Фщ())) {
            var5 = var4.offset(-(var2 - 1) / 2, 0, -(var3 - 1) / 2);
         } else {
            Direction var6 = MC.player.getDirection();
            int var7 = var6.getAxis() == Axis.Z ? var3 : var2;
            BlockPos var8 = var4.relative(var6, Math.round(this.distanceSetting.getValue()) + var7 / 2);
            var5 = var8.offset(-(var2 - 1) / 2, 0, -(var3 - 1) / 2);
         }

         return var5.offset(this.offsetXSetting.getValue().intValue(), this.offsetYSetting.getValue().intValue(), this.offsetZSetting.getValue().intValue());
      } else {
         return BlockPos.ZERO;
      }
   }

   public ModeSetting getRotationSetting() {
      return this.rotationSetting;
   }

   private void а7() {
      if (MC.gui.hud != null) {
         int var1 = this.field_417__BitSet_1rr62r9.cardinality();
         String var2 = "AutoBuild: осталось " + var1 + " / " + this.Нъ.size();
         MC.gui.hud.setOverlayMessage(Component.literal(var2), false);
      }
   }

   @Override
   public void onDisable() {
      this.аМ();
      this.ар();
      if (MC.gui.screen() instanceof AutoBuildScreen) {
         MC.gui.setScreen(null);
      }
   }

   public BooleanSetting getShowGhostSetting() {
      return this.showGhostSetting;
   }

   public static enum BuildPhase {
      IDLE,
      START_PENDING,
      BUILD,
      STOP_PENDING;
   }

   public static record MaterialCount(Item item, int need, int have) {
      public String name() {
         return this.item.getDefaultInstance().getItemName().getString();
      }

      public ItemStack stack() {
         return this.item.getDefaultInstance();
      }

      public int missing() {
         return Math.max(0, this.need - this.have);
      }
   }

   private static record Placement(BlockPos local, BlockPos world, BlockState desired) {
   }
}
