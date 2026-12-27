package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.Settings;
import baritone.api.pathing.goals.GoalBlock;
import baritone.api.pathing.goals.GoalNear;
import baritone.api.process.IBuilderProcess;
import baritone.api.schematic.ISchematic;
import baritone.api.utils.input.Input;
import java.util.List;
import java.util.Locale;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public final class EmbeddedBaritoneAdapter {
   private static final String ау9 = new String("Нечего добывать");

   public static boolean method_32_419() {
      return Д().getBuilderProcess().isPaused();
   }

   public static void жл() {
      Settings var0 = BaritoneAPI.getSettings();
      var0.allowPlace.value = true;
      var0.allowBreak.value = true;
      var0.allowInventory.value = true;
      var0.buildInLayers.value = true;
      var0.layerOrder.value = false;
      var0.mapArtMode.value = false;
      var0.okIfWater.value = true;
      var0.distanceTrim.value = false;
      var0.rightClickContainerOnArrival.value = false;
   }

   public static String Д(String var0, final EmbeddedBaritoneAdapter.Schematic var1, BlockPos var2) {
      try {
         IBuilderProcess var3 = Д().getBuilderProcess();
         var3.build(var0, new ISchematic() {
            @Override
            public int widthX() {
               return var1.ЭД();
            }

            @Override
            public void reset() {
               var1.н1();
            }

            @Override
            public int lengthZ() {
               return var1.Э西();
            }

            @Override
            public int heightY() {
               return var1.ЭГ();
            }

            @Override
            public BlockState desiredState(int var1x, int var2x, int var3x, BlockState var4, List<BlockState> var5) {
               BlockState var6 = var1.method_37(var1x, var2x, var3x, var4, var5);
               return var6 == null ? Blocks.AIR.defaultBlockState() : var6;
            }

            @Override
            public boolean inSchematic(int var1x, int var2x, int var3x, BlockState var4) {
               return var1.н(var1x, var2x, var3x);
            }
         }, var2);
         var3.resume();
         return null;
      } catch (RuntimeException var41) {
         return "Ошибка встроенного Baritone: " + var41.getMessage();
      }
   }

   public static String Д(int var0, String... var1) {
      if (var1 != null && var1.length != 0) {
         try {
            жГ();
            Д().getMineProcess().mineByName(var0, var1);
            return null;
         } catch (RuntimeException var3) {
            return "Не удалось запустить добычу: " + var3.getMessage();
         }
      } else {
         return ау9;
      }
   }

   public static boolean method_32_429() {
      return Д().getPathingBehavior().isPathing();
   }

   public static void жИ() {
      Д().getInputOverrideHandler().clearAllKeys();
   }

   public static boolean method_32_43a() {
      return Д().getMineProcess().isActive();
   }

   public static boolean method_32_41f() {
      return true;
   }

   public static void жГ() {
      Settings var0 = BaritoneAPI.getSettings();
      var0.allowBreak.value = true;
      var0.allowPlace.value = true;
      var0.allowInventory.value = true;
      var0.exploreForBlocks.value = true;
   }

   public static void жА() {
      Д().getBuilderProcess().resume();
   }

   private static <T> void Д(Settings.Setting<T> var0, Object var1) {
      Class var2 = var0.getValueClass();
      if (var1 instanceof Number var3) {
         if (var2 == Integer.class) {
            var1 = var3.intValue();
         } else if (var2 == Float.class) {
            var1 = var3.floatValue();
         } else if (var2 == Double.class) {
            var1 = var3.doubleValue();
         } else if (var2 == Long.class) {
            var1 = var3.longValue();
         }
      }

      if (!var2.isInstance(var1)) {
         throw new IllegalArgumentException("Неверный тип настройки Baritone: " + var0.getName());
      } else {
         var0.value = (T)var2.cast(var1);
      }
   }

   public static List<String> method_43b__List_1wvunsu() {
      return Д()
         .getMineProcess()
         .getMiningBlocks()
         .stream()
         .filter(var0 -> var0 != Blocks.AIR)
         .map(var0 -> BuiltInRegistries.BLOCK.getKey(var0).getPath())
         .distinct()
         .toList();
   }

   public static void Д(Block var0, boolean var1) {
      List var2 = BaritoneAPI.getSettings().blocksToAvoid.value;
      if (var1) {
         if (!var2.contains(var0)) {
            var2.add(var0);
         }
      } else {
         var2.remove(var0);
      }
   }

   public static void Д(String var0, Object var1) {
      Settings.Setting var2 = BaritoneAPI.getSettings().byLowerName.get(var0.toLowerCase(Locale.ROOT));
      if (var2 == null) {
         throw new IllegalArgumentException("Нет настройки встроенного Baritone: " + var0);
      } else {
         Д(var2, var1);
      }
   }

   public static void жН() {
      Д().getPathingBehavior().cancelEverything();
   }

   public static void ж8() {
      Д().getBuilderProcess().pause();
   }

   public static void method_32(String var0, boolean var1) {
      Д(var0, Boolean.valueOf(var1));
   }

   public static String Д(BlockPos var0, int var1) {
      try {
         Д().getCustomGoalProcess().setGoalAndPath(new GoalNear(var0, var1));
         return null;
      } catch (RuntimeException var3) {
         return "Не удалось запустить движение: " + var3.getMessage();
      }
   }

   public static IBaritone Д() {
      return BaritoneAPI.getProvider().getPrimaryBaritone();
   }

   public static void оЭ(boolean var0) {
      Д().getInputOverrideHandler().setInputForceState(Input.SNEAK, var0);
   }

   public static boolean оК(String var0) {
      if (UnhookState.诶Б()) {
         return false;
      } else {
         BaritoneClientControls.applySettings();
         String var1 = var0 == null ? "" : var0.strip();
         return !var1.isEmpty() && Д().getCommandManager().execute(var1);
      }
   }

   public static void Е(int var0, int var1, int var2) {
      Д().getCustomGoalProcess().setGoalAndPath(new GoalBlock(var0, var1, var2));
   }

   public static boolean method_32_441() {
      return Д().getBuilderProcess().isActive();
   }

   private EmbeddedBaritoneAdapter() {
   }

   public interface Schematic {
      default void н1() {
      }

      int Э西();

      int ЭД();

      boolean н(int var1, int var2, int var3);

      int ЭГ();

      BlockState method_37(int var1, int var2, int var3, BlockState var4, List<BlockState> var5);
   }
}
