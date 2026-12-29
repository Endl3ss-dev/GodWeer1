package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

public final class BuildSchematic {
   private static final String ЩсБ = new String("Без названия");
   private final String л西;
   private final String лК;
   private final String л弟;
   private final Path т;
   private final boolean Пэ;
   private final String лО;
   private final int зн;
   private final int з_;
   private final int з0;
   private final List<BuildSchematic.WorldBlock> Зк;
   private final Map<Item, Integer> Нз;
   private final Set<Item> Ер;
   private static final String Щс西 = new String(", ");
   private static final String Щсб = new String("lit");
   private static final int ЩсК = Integer.MAX_VALUE;
   private static final int Щс弟 = Integer.MAX_VALUE;
   private static final int ЩсО = Integer.MAX_VALUE;
   private static final int ЩсВ = Integer.MIN_VALUE;
   private static final int ЩсЬ = Integer.MIN_VALUE;
   private static final int ЩсУ = Integer.MIN_VALUE;
   private static final String ЩсС = new String("enabled");
   private static final String Щсд = new String(",");
   private static final String ЩсИ = new String(":");
   private static final String Щс9 = new String("minecraft:air");
   private static final String Щск = new String("power");
   private static final String Щс3 = new String("powered");
   private static final String Щс衣 = new String("lit");
   private static final String ЩсХ = new String("enabled");
   private static final String Щс1 = new String("triggered");
   private static final String Щсн = new String("extended");
   private static final String Щс_ = new String("in_wall");
   private static final String Щс0 = new String("occupied");
   private static final String Щсу = new String("waterlogged");
   private static final String ЩсI = new String("conditional");
   private static final String Щсы = new String("snowy");
   private static final String Щсш = new String("has_bottle_0");
   private static final String Щсц = new String("has_bottle_1");
   private static final String ЩхЕ = new String("has_bottle_2");
   private static final Set<String> Ез = Set.of(Щск, Щс3, Щс衣, ЩсХ, Щс1, Щсн, Щс_, Щс0, Щсу, ЩсI, Щсы, Щсш, Щсц, ЩхЕ);

   public String IЙ() {
      return this.л西;
   }

   public int method_35_415() {
      return this.з_;
   }

   public String Iи() {
      return this.л弟;
   }

   public static BlockState method_418__BlockState_1ju3kjk(String var0) {
      if (var0 != null && !var0.isBlank()) {
         String var1 = var0.trim();
         int var2 = var1.indexOf(91);
         String var3 = var2 >= 0 ? var1.substring(0, var2) : var1;
         LinkedHashMap var4 = new LinkedHashMap();
         if (var2 >= 0) {
            int var5 = var1.lastIndexOf(93);
            String var6 = var5 > var2 ? var1.substring(var2 + 1, var5) : var1.substring(var2 + 1);

            for (String var10 : var6.split(Щсд)) {
               int var11 = var10.indexOf(61);
               if (var11 > 0) {
                  var4.put(var10.substring(0, var11).trim(), var10.substring(var11 + 1).trim());
               }
            }
         }

         return И(var3, var4);
      } else {
         return Blocks.AIR.defaultBlockState();
      }
   }

   public Map<Item, Integer> method_30__Map_i9eozg() {
      return this.Нз;
   }

   public int method_35_42d() {
      return this.Зк.size();
   }

   public BuildSchematic(
      String var1, String var2, String var3, Path var4, boolean var5, String var6, int var7, int var8, int var9, List<BuildSchematic.WorldBlock> var10
   ) {
      this.л西 = var1 != null && !var1.isBlank() ? var1 : ЩсБ;
      this.лК = var2 == null ? "" : var2;
      this.л弟 = var3 == null ? "" : var3;
      this.т = var4;
      this.Пэ = var5;
      this.лО = var6 == null ? "" : var6;
      this.зн = Math.max(1, var7);
      this.з_ = Math.max(1, var8);
      this.з0 = Math.max(1, var9);
      this.Зк = List.copyOf(var10);
      LinkedHashMap<Item, Integer> var11 = new LinkedHashMap<>();
      LinkedHashSet<Item> var12 = new LinkedHashSet<>();

      for (BuildSchematic.WorldBlock var14 : this.Зк) {
         Item var15 = method_418__Item_14b9q8u(var14.state());
         if (var15 == Items.AIR) {
            var12.add(var14.state().getBlock().asItem());
         } else {
            var11.merge(var15, Integer.valueOf(1), Integer::sum);
         }
      }

      var12.remove(Items.AIR);
      this.Нз = Map.copyOf(var11);
      this.Ер = Set.copyOf(var12);
   }

   public static Item method_418__Item_14b9q8u(BlockState var0) {
      if (var0 != null && !var0.isAir()) {
         Block var1 = var0.getBlock();
         if (var1 == Blocks.WATER
            || var1 == Blocks.LAVA
            || var1 == Blocks.FIRE
            || var1 == Blocks.SOUL_FIRE
            || var1 == Blocks.PISTON_HEAD
            || var1 == Blocks.MOVING_PISTON) {
            return Items.AIR;
         } else if (var1 == Blocks.REDSTONE_WIRE) {
            return Items.REDSTONE;
         } else if (var1 == Blocks.REDSTONE_WALL_TORCH) {
            return Items.REDSTONE_TORCH;
         } else if (var1 == Blocks.WALL_TORCH) {
            return Items.TORCH;
         } else if (var1 == Blocks.SOUL_WALL_TORCH) {
            return Items.SOUL_TORCH;
         } else {
            Item var2 = var1.asItem();
            return var2 == null ? Items.AIR : var2;
         }
      } else {
         return Items.AIR;
      }
   }

   public static BlockState method_418__BlockState_1ju3kjk(BlockState var0) {
      if (var0 == null) {
         return Blocks.AIR.defaultBlockState();
      } else {
         BlockState var1 = var0;

         for (Property var3 : List.copyOf(var0.getProperties())) {
            if (Ез.contains(var3.getName())) {
               var1 = И(var1, var3);
            }
         }

         return var1;
      }
   }

   public List<BuildSchematic.WorldBlock> 西я() {
      return this.Зк;
   }

   public Set<Item> method_38() {
      return this.Ер;
   }

   public static boolean И(BlockState var0, BlockState var1) {
      if (var0 != null && var1 != null) {
         if (var0.getBlock() != var1.getBlock()) {
            return false;
         } else {
            for (Property var3 : var1.getProperties()) {
               if (!Ез.contains(var3.getName())) {
                  if (!var0.hasProperty(var3)) {
                     return false;
                  }

                  if (!Objects.equals(var0.getValue(var3), var1.getValue(var3))) {
                     return false;
                  }
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   public int method_35_448() {
      return this.з0;
   }

   public Path О() {
      return this.т;
   }

   public String IД() {
      return this.лО;
   }

   public BuildSchematic.BaritoneSchematic И(Rotation var1, Mirror var2) {
      Rotation var3 = var1 == null ? Rotation.NONE : var1;
      Mirror var4 = var2 == null ? Mirror.NONE : var2;
      ArrayList<BuildSchematic.LocalBlock> var5 = new ArrayList<>(this.Зк.size());
      int var6 = Integer.MAX_VALUE;
      int var7 = Integer.MAX_VALUE;
      int var8 = Integer.MAX_VALUE;
      int var9 = Integer.MIN_VALUE;
      int var10 = Integer.MIN_VALUE;
      int var11 = Integer.MIN_VALUE;

      for (BuildSchematic.WorldBlock var13 : this.Зк) {
         BlockPos var14 = StructureTemplate.transform(var13.pos(), var4, var3, BlockPos.ZERO);
         BlockState var15 = var13.state().mirror(var4).rotate(var3);
         var5.add(new BuildSchematic.LocalBlock(var14, var15));
         var6 = Math.min(var6, var14.getX());
         var7 = Math.min(var7, var14.getY());
         var8 = Math.min(var8, var14.getZ());
         var9 = Math.max(var9, var14.getX());
         var10 = Math.max(var10, var14.getY());
         var11 = Math.max(var11, var14.getZ());
      }

      if (var5.isEmpty()) {
         return new BuildSchematic.BaritoneSchematic(this.л西, 1, 1, 1, Map.of(), List.of());
      } else {
         int var23 = -var6;
         int var24 = -var7;
         int var25 = -var8;
         int var26 = var9 - var6 + 1;
         int var16 = var10 - var7 + 1;
         int var17 = var11 - var8 + 1;
         HashMap var18 = new HashMap(Math.max(16, var5.size() * 2));
         ArrayList var19 = new ArrayList(var5.size());

         for (BuildSchematic.LocalBlock var21 : var5) {
            BlockPos var22 = var21.pos().offset(var23, var24, var25);
            var18.put(var22.asLong(), var21.state());
            var19.add(var22);
         }

         return new BuildSchematic.BaritoneSchematic(this.л西, var26, var16, var17, var18, var19);
      }
   }

   private static BlockState И(BlockState var0, Property var1) {
      List var2 = var1.getPossibleValues();
      if (var2.isEmpty()) {
         return var0;
      } else {
         String var6 = var1.getName();

         Comparable var3 = (Comparable)(switch (var6) {
            case "lit", "enabled" -> var1.getValueClass() == Boolean.class ? Boolean.TRUE : (Comparable)var2.getFirst();
            default -> (Comparable)var2.getFirst();
         });

         try {
            return (BlockState)var0.setValue(var1, var3);
         } catch (Throwable var61) {
            return var0;
         }
      }
   }

   public static BlockState И(String var0, Map<String, String> var1) {
      if (var0 != null && !var0.isBlank()) {
         String var2 = var0.contains(ЩсИ) ? var0 : "minecraft:" + var0;
         ResourceLocation var3 = ResourceLocation.tryParse(var2);
         if (var3 == null) {
            throw new IllegalArgumentException("Некорректный ID блока: " + var0);
         } else {
            Block var4 = (Block)BuiltInRegistries.BLOCK.getValue(var3);
            if (var4 != null && (var4 != Blocks.AIR || var2.equals(Щс9))) {
               BlockState var5 = var4.defaultBlockState();
               if (var1 != null && !var1.isEmpty()) {
                  for (Entry var7 : var1.entrySet()) {
                     Property var8 = var4.getStateDefinition().getProperty((String)var7.getKey());
                     if (var8 != null) {
                        Optional var9 = var8.getValue((String)var7.getValue());
                        if (var9.isPresent()) {
                           var5 = (BlockState)var5.setValue(var8, (Comparable)var9.get());
                        }
                     }
                  }
               }

               return method_418__BlockState_1ju3kjk(var5);
            } else {
               throw new IllegalArgumentException("Неизвестный блок: " + var0);
            }
         }
      } else {
         return Blocks.AIR.defaultBlockState();
      }
   }

   public String IЖ() {
      ArrayList var1 = new ArrayList();
      this.Нз
         .entrySet()
         .stream()
         .sorted(Comparator.comparing(var0 -> var0.getKey().getDefaultInstance().getItemName().getString(), String.CASE_INSENSITIVE_ORDER))
         .forEach(var1xx -> var1.add(var1xx.getKey().getDefaultInstance().getItemName().getString() + " x" + var1xx.getValue()));
      return String.join(Щс西, var1);
   }

   public int method_35_427() {
      return this.зн;
   }

   public boolean ЬO() {
      return this.Пэ;
   }

   public String IБ() {
      return this.лК;
   }

   public static boolean Ъ(BlockState var0) {
      return method_418__Item_14b9q8u(var0) != Items.AIR;
   }

   public static final class BaritoneSchematic implements EmbeddedBaritoneAdapter.Schematic {
      private final String сЧ;
      private final int 必Л;
      private final int 必O;
      private final int 必Т;
      private final Map<Long, BlockState> Еч;
      private final List<BlockPos> ЕЦ;

      @Override
      public String toString() {
         return "BuildSchematic[" + this.сЧ + ", " + this.必Л + "x" + this.必O + "x" + this.必Т + "]";
      }

      public List<BlockPos> С() {
         return this.ЕЦ;
      }

      private BaritoneSchematic(String var1, int var2, int var3, int var4, Map<Long, BlockState> var5, List<BlockPos> var6) {
         this.сЧ = var1;
         this.必Л = var2;
         this.必O = var3;
         this.必Т = var4;
         this.Еч = var5;
         this.ЕЦ = var6;
      }

      public BlockState method_37(int var1, int var2, int var3) {
         return this.Еч.get(BlockPos.asLong(var1, var2, var3));
      }

      public String Oж() {
         return this.сЧ;
      }

      @Override
      public int ЭГ() {
         return this.必O;
      }

      public int Эс() {
         return this.Еч.size();
      }

      @Override
      public boolean н(int var1, int var2, int var3) {
         return this.Еч.containsKey(BlockPos.asLong(var1, var2, var3));
      }

      @Override
      public int Э西() {
         return this.必Т;
      }

      @Override
      public int ЭД() {
         return this.必Л;
      }

      @Override
      public BlockState method_37(int var1, int var2, int var3, BlockState var4, List<BlockState> var5) {
         BlockState var6 = this.method_37(var1, var2, var3);
         if (var6 == null) {
            return var4 != null ? var4 : Blocks.AIR.defaultBlockState();
         } else if (var4 != null && BuildSchematic.И(var4, var6)) {
            return var4;
         } else {
            if (var5 != null && !var5.isEmpty()) {
               BlockState var7 = null;

               for (BlockState var9 : var5) {
                  if (var9 != null && var9.getBlock() == var6.getBlock()) {
                     if (var7 == null) {
                        var7 = var9;
                     }

                     if (BuildSchematic.И(var9, var6)) {
                        return var9;
                     }
                  }
               }

               if (var7 != null) {
                  return var7;
               }
            }

            return var6;
         }
      }
   }

   private static record LocalBlock(BlockPos pos, BlockState state) {
   }

   public static record WorldBlock(BlockPos pos, BlockState state) {
   }
}
