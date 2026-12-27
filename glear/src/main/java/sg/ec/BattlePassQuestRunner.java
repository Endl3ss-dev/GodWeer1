package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.ChatFormatting;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.LeverBlock;
import net.minecraft.world.level.block.NoteBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public class BattlePassQuestRunner implements MinecraftAccess {
   private static final String field_443__String_10kvj7p = "/bp";
   private static final String field_49__String_10kvj7p = null;
   private static final String field_44b__String_10kvj7p = null;
   private static final String field_448__String_10kvj7p = null;
   private static final String field_446__String_10kvj7p = null;
   private static final String field_415_415__String_10kvj7p = null;
   private static final String field_415_417__String_10kvj7p = null;
   private static final String field_415_41d__String_10kvj7p = null;
   private static final String field_415_429__String_10kvj7p = null;
   private static final String field_415_430__String_10kvj7p = null;
   private static final String Ес = null;
   private static final String Ех = null;
   private static final String Е必 = null;
   private static final String аУК = new String("break");
   private static final int Е7 = 0;
   private static final int Еl = 0;
   private static final int Ео = 0;
   private static final int ЕЪ = 0;
   private static final int Ей = 0;
   private static final int ЕЯ = 0;
   private static final int ЕЦ = 0;
   private static final int Е4 = 0;
   private static final int Ея = 0;
   private static final int Е5 = 0;
   private static final int Еэ = 0;
   private static final int Е2 = 0;
   private static final int Е6 = 0;
   private static final int Е8 = 0;
   private static final int Ею = 0;
   private static final double У = 0.0;
   private static final String ЕП = null;
   private static final String Еф = null;
   private static final int Ем = 0;
   private static final int Еь = 0;
   private static final String аУ弟 = new String("golden");
   private String Ел;
   private final ArrayDeque<BattlePassQuestRunner.SlotClick> field_429__ArrayDeque_tt8jl3;
   private final InventoryClickTracker inventoryClickTracker;
   private BattlePassQuestRunner.CraftPhase field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig;
   private boolean н;
   private boolean field_5f;
   private int Еи;
   private int Ее;
   private int ЕМ;
   private int Еч;
   private int Еп;
   private boolean field_30;
   private boolean field_443__boolean;
   private boolean field_49__boolean;
   private boolean field_44b__boolean;
   private boolean field_448__boolean;
   private boolean field_446__boolean;
   private final GoldenAppleQuestRunner field_417__C_2wMHyCqutNfhqyHJ_1tq46kq;
   private final ShieldQuestRunner field_417__FIjqYenuP9BSdxfH_1v6arur;
   private final BreadQuestRunner field_417__jYzIIvLyXq7oEvne_bfuzuv;
   private final BrewingStandQuestRunner field_417__C_2VMwDXk1quXDkZUp_r9qnh4;
   private int ЕЫ;
   private int Е诶;
   private int ЕБ;
   private int Е西;
   private Vec2 field_417__Vec2_1tpvibu;
   private BlockPos Н;
   private boolean field_415_415__boolean;
   private int ЕК;
   private BotNavigationFacade botNavigationFacade;
   private BlockPos field_429__BlockPos_8chxhf;
   private int Е弟;
   private boolean field_415_417__boolean;
   private boolean field_415_41d__boolean;
   private BattlePassQuestRunner.RunState field_417__EK6giJ5uZyRDjjNd_oAaS896r5r8E933o_491l2o;
   private boolean field_415_429__boolean;
   private String ЕД;
   private boolean field_415_430__boolean;
   private final BotPathingAdapter botPathingAdapter;
   private int ЕО;
   private final Set<String> л;
   private static final String аУО = new String("shield");
   private static final String аУВ = new String("bread");
   private static final String аУЬ = new String("brewing");
   private static final String аУУ = new String("mass");
   private static final String аУб = new String("149E");
   private static final String аУС = new String("§cСначала возьмите кит старт");
   private static final String аУд = new String("§aБП §7— проверка заданий...");
   private static final String аУИ = new String("сломать 200 предметов выполнено");
   private static final String аУ9 = new String("сломать 200");
   private static final String аУк = new String("предмет");
   private static final String аУ3 = new String("выполнено");
   private static final String аУ衣 = new String("не выполнено");
   private static final String аУХ = new String("§aКвест выполнен §7— Сломать 200");
   private static final String аУ1 = new String("break");
   private static final String аУн = new String("не выполнено");
   private static final String аУ_ = new String("выполнено");
   private static final String аУ0 = new String("скрафтить 30000");
   private static final String аУу = new String("скрафтить");
   private static final String аУI = new String("30000");
   private static final String аУы = new String("что угодно");
   private static final String аУш = new String("квест выполнен");
   private static final String аУц = new String("квест выпалнен");
   private static final String абЕ = new String("§aКвест выполнен §7— Скрафтить 30000");
   private static final String абЗ = new String("§cМеню БП не открылось");
   private static final String абН = new String("\\D");
   private static final String абЩ = new String("§7Скрафтить 30000 уже выполнен — дальше");
   private static final String аба = new String("§aСтарт §7— Скрафтить 30000");
   private static final String абс = new String("§7Квест на 30000 не найден — дальше");
   private static final String абх = new String("§cНет подходящих заданий в БП");
   private static final String аб必 = new String("§aКвест выполнен §7— Скрафтить 30000");
   private static final String абП = new String("§cНет брёвен для крафта");
   private static final String абф = new String("§cНечем заполнить инвентарь");
   private static final String абл = new String("§cНет места для остатка на курсоре — крафт остановлен");
   private static final String абД = new String("§cЗакончились брёвна");
   private static final String абШ = new String("§cСервер не подтвердил сбор стрел за 10 секунд");
   private static final String абР = new String("§cНе удалось убрать остаток с курсора после крафта");
   private static final String абз = new String("mass");
   private static final String абр = new String("§aДва задания БП выполнены — забираем награду");
   private static final String абГ = new String("/bp");
   private static final String абт = new String("§aВсе задания БП выполнены");
   private static final String абА = new String("§aСтарт §7— Щиты");
   private static final String абг = new String("§aСтарт §7— Хлеб");
   private static final String абЖ = new String("§aСтарт §7— Зельеварки");
   private static final String абЭ = new String("§aСтарт §7— Золотые яблоки");
   private static final String абЙ = new String("§aВсе доступные задания БП выполнены");
   private static final String абФ = new String("§aСтарт §7— Сломать 200");
   private static final String абЮ = new String("/rtpdefault");
   private static final String абъ = new String("/warp farm");
   private static final String абЛ = new String("§7Огниво на 1 — телепорт на farm");
   private static final double абO = 0.5;
   private static final double абТ = 0.5;
   private static final double абЧ = 0.5;
   private static final double абв = 0.5;
   private static final double абж = 0.5;
   private static final double абщ = 3.0;
   private static final String аб7 = new String("§cBaritone не найден");
   private static final double абl = Double.MAX_VALUE;
   private static final double або = 0.5;
   private static final double абЪ = 0.5;
   private static final double абй = 0.5;
   private static final double абЯ = Double.MAX_VALUE;
   private static final double абЦ = 0.5;
   private static final double аб4 = 0.5;
   private static final double абя = 0.5;
   private static final double аб5 = 0.5;
   private static final double абэ = 0.5;
   private static final double аб2 = 0.5;
   private static final double аб6 = 20.25;
   private static final double аб8 = 0.5;
   private static final double абю = 0.99;
   private static final double абм = 0.5;
   private static final double абь = 20.25;
   private static final double аби = 0.99;
   private static final double абе = 0.15;
   private static final double абМ = 0.4;
   private static final double абч = 0.15;
   private static final double абп = 0.4;
   private static final double абЫ = 0.5;
   private static final double аб诶 = 0.5;
   private static final String абБ = new String("§cСервер не подтвердил перекладку стрел за 10 секунд");
   private static final String аб西 = new String("_planks");
   private static final String абК = new String("_log");
   private static final String аб弟 = new String("_stem");
   private static final String абО = new String("_wood");
   private static final String абВ = new String("_hyphae");
   private static final String абЬ = new String("mass");
   private static final String абУ = new String("shield");
   private static final String абб = new String("bread");
   private static final String абС = new String("brewing");
   private static final String абд = new String("golden");
   private static final String абИ = new String("break");
   private static final String аб9 = new String("скрафтить");
   private static final String абк = new String("сломать");
   private static final String аб3 = new String("200");
   private static final String аб衣 = new String("предмет");
   private static final String абХ = new String("скрафтить");
   private static final String аб1 = new String("30000");
   private static final String абн = new String("что угодно");
   private static final String аб_ = new String("око");
   private static final String аб0 = new String("крафт");
   private static final String абу = new String("не выполнено");
   private static final String абI = new String("статус");
   private static final String абы = new String("выполнено");
   private static final String абш = new String("не выполнено");
   private static final String абц = new String("выполнено");
   private static final String аСЕ = new String("статус: выполнено");
   private static final String аСЗ = new String("награда");
   private static final String аСН = new String("прогресс");
   private static final String аСЩ = new String("статус");
   private static final String аСа = new String("ежедневн");
   private static final String аСс = new String("еженедельн");
   private static final String аСх = new String("обновляется");
   private static final String аС必 = new String("§[0-9a-fk-or]");
   private static final String аСП = new String("golden");
   private static final String аСф = new String("brewing");
   private static final String аСл = new String("bread");
   private static final String аСД = new String("shield");
   private static final String аСШ = new String("(\\d+)");
   private static final String аСР = new String("mass");
   private static final String аСз = new String("shield");
   private static final String аСр = new String("bread");
   private static final String аСГ = new String("brewing");
   private static final String аСт = new String("golden");
   private static final String аСА = new String("break");
   private static final Pattern Ф = Pattern.compile(аСШ);
   private static final List<String> Ж = List.of(аСР, аСз, аСр, аСГ, аСт, аСА);

   private boolean method_419__boolean(AbstractContainerMenu var1, int var2) {
      if (!MC.player.containerMenu.getCarried().isEmpty()) {
         int var3 = this.method_419__int(var1);
         if (var3 == -1) {
            return false;
         } else {
            this.method_33(var1, var3, 1, ContainerInput.PICKUP);
            this.ЕМ = 1;
            return true;
         }
      } else if (var1.getSlot(var2).getItem().isEmpty()) {
         return false;
      } else {
         this.method_33(var1, var2, 0, ContainerInput.PICKUP);
         this.ЕМ = 1;
         return true;
      }
   }

   private int method_419__int(List<Component> var1) {
      boolean var2 = false;
      int var3 = 0;

      for (Component var5 : var1) {
         String var6 = this.衣(var5.getString()).trim();
         String var7 = var6.toLowerCase();
         if (var7.contains(аСЗ)) {
            var2 = true;
            var3 = 0;
         } else if (var2 && !var6.isEmpty()) {
            if (var7.contains(аСН) || var7.contains(аСЩ) || var7.contains(аСа) || var7.contains(аСс) || var7.contains(аСх)) {
               break;
            }

            Matcher var8 = Ф.matcher(var6);
            if (var8.find()) {
               if (++var3 == 2) {
                  try {
                     return Integer.parseInt(var8.group(1));
                  } catch (NumberFormatException var10) {
                     return 0;
                  }
               }
            }
         }
      }

      return 0;
   }

   private boolean г(Item var1) {
      Identifier var2 = BuiltInRegistries.ITEM.getKey(var1);
      if (var2 == null) {
         return false;
      } else {
         String var3 = var2.getPath();
         return var3.endsWith(абК) || var3.endsWith(аб弟) || var3.endsWith(абО) || var3.endsWith(абВ);
      }
   }

   private void Я(String var1) {
      if (this.л.add(var1)) {
         this.ЕО++;
         if (this.field_415_429__boolean && this.ЕО >= 2) {
            BotTaskContext.log(абр);
            this.Ю0();
         } else {
            this.Йl();
         }
      }
   }

   private BlockPos Й(int var1) {
      if (MC.player != null && MC.level != null) {
         BlockPos var2 = MC.player.blockPosition();
         BlockPos var3 = null;
         double var4 = Double.MAX_VALUE;
         int var6 = var1;

         for (int var7 = -var1; var7 <= var6; var7++) {
            for (int var8 = -8; var8 <= 8; var8++) {
               for (int var9 = -var6; var9 <= var6; var9++) {
                  BlockPos var10 = var2.offset(var7, var8, var9);
                  if (this.method_419__boolean(var10)) {
                     double var11 = MC.player.distanceToSqr((double)var10.getX() + 0.5, (double)var10.getY() + 0.5, (double)var10.getZ() + 0.5);
                     if (var11 < var4) {
                        var4 = var11;
                        var3 = var10;
                     }
                  }
               }
            }
         }

         return var3;
      } else {
         return null;
      }
   }

   private BlockPos method_41d__BlockPos_8chxhf() {
      if (MC.player != null && MC.level != null) {
         BlockPos var1 = MC.player.blockPosition();
         BlockPos var2 = null;
         double var3 = Double.MAX_VALUE;

         for (int var5 = -3; var5 <= 3; var5++) {
            for (int var6 = -1; var6 <= 3; var6++) {
               for (int var7 = -3; var7 <= 3; var7++) {
                  BlockPos var8 = var1.offset(var5, var6, var7);
                  if (MC.level.getBlockState(var8).getBlock() == Blocks.FIRE && this.method_41d__boolean(var8)) {
                     double var9 = MC.player.distanceToSqr((double)var8.getX() + 0.5, (double)var8.getY() + 0.5, (double)var8.getZ() + 0.5);
                     if (var9 < var3) {
                        var3 = var9;
                        var2 = var8;
                     }
                  }
               }
            }
         }

         return var2;
      } else {
         return null;
      }
   }

   private boolean ЮП() {
      if (this.Ю8()) {
         return false;
      } else if (this.Еп > 0) {
         this.Еп--;
         return false;
      } else if (this.field_429__ArrayDeque_tt8jl3.isEmpty()) {
         return true;
      } else if (MC.player != null && MC.player.containerMenu != null) {
         BattlePassQuestRunner.SlotClick var2 = this.field_429__ArrayDeque_tt8jl3.peekFirst();
         if (var2 == null) {
            return true;
         } else {
            InventoryMenuActions.pauseNavigation();
            AbstractContainerMenu var3 = MC.player.containerMenu;
            ContainerInput var4 = var2.З;
            int var5 = var4 == ContainerInput.PICKUP ? 1 : 12;

            BattlePassQuestRunner.SlotClick var1;
            for (int var6 = 0;
               var6 < var5 && (var1 = this.field_429__ArrayDeque_tt8jl3.peekFirst()) != null && InventoryMenuActions.canBatch(var4, var1.З);
               var6++
            ) {
               this.field_429__ArrayDeque_tt8jl3.pollFirst();
               this.method_33(var3, var1.Щр, var1.ЩГ, var1.З);
            }

            if (var4 == ContainerInput.PICKUP) {
               return false;
            } else if (!this.field_429__ArrayDeque_tt8jl3.isEmpty()) {
               BattlePassQuestRunner.SlotClick var7 = this.field_429__ArrayDeque_tt8jl3.peekFirst();
               if (var7 != null && !InventoryMenuActions.canBatch(var4, var7.З)) {
                  this.Еп = 1;
               }

               return false;
            } else {
               return true;
            }
         }
      } else {
         this.field_429__ArrayDeque_tt8jl3.clear();
         return true;
      }
   }

   private BlockPos method_419__BlockPos_8chxhf() {
      BlockPos var1 = MC.player.blockPosition();
      byte var2 = 7;
      int var3 = var2 * var2 * var2;

      for (int var4 = 0; var4 < var3; var4++) {
         int var5 = (this.Е诶 + var4) % var3;
         int var6 = var5 % var2 - 3;
         int var7 = var5 / var2 % var2 - 3;
         int var8 = var5 / (var2 * var2) - 3;
         BlockPos var9 = var1.offset(var6, var7, var8);
         if (this.method_33__boolean(var9)) {
            this.Е诶 = (var5 + 1) % var3;
            return var9;
         }
      }

      this.Е诶 = (this.Е诶 + 1) % Math.max(1, var3);
      return null;
   }

   private void ЙГ() {
      this.Н = null;
      this.field_415_415__boolean = false;
      this.ЕК = 0;
      this.field_417__Vec2_1tpvibu = null;
   }

   private void Йк() {
      this.inventoryClickTracker.reset();
      this.ЕО = 0;
      this.л.clear();
      CraftingInventoryHelper.resetClickTracker();
      this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig = BattlePassQuestRunner.CraftPhase.WAITING_BP;
      this.н = false;
      this.field_5f = false;
      this.Еи = 0;
      this.Ее = 0;
      this.ЕМ = 0;
      this.Еч = 0;
      this.Еп = 0;
      this.field_429__ArrayDeque_tt8jl3.clear();
      this.field_30 = false;
      this.field_443__boolean = false;
      this.field_49__boolean = false;
      this.field_44b__boolean = false;
      this.field_448__boolean = false;
      this.field_446__boolean = false;
      this.field_417__C_2wMHyCqutNfhqyHJ_1tq46kq.ШП();
      this.field_417__FIjqYenuP9BSdxfH_1v6arur.ф衣();
      this.field_417__jYzIIvLyXq7oEvne_bfuzuv.щЯ();
      this.field_417__C_2VMwDXk1quXDkZUp_r9qnh4.ч0();
      this.ЕЫ = -1;
      this.Е诶 = 0;
      this.ЕБ = 0;
      this.Е西 = 0;
      this.field_417__Vec2_1tpvibu = null;
      this.Н = null;
      this.field_415_415__boolean = false;
      this.ЕК = 0;
      this.botNavigationFacade = null;
      this.field_429__BlockPos_8chxhf = null;
      this.Е弟 = 0;
      this.field_415_417__boolean = false;
      this.field_415_41d__boolean = false;
   }

   private boolean Й(BattlePassQuestRunner.QuestProgress var1) {
      return var1.ли || var1.лп || var1.лЫ || var1.л诶 || var1.лч || var1.лМ;
   }

   public boolean method_42e_445__boolean() {
      return this.field_415_430__boolean;
   }

   private boolean l(List<Component> var1) {
      return ShieldQuestRunner.Кн(this.method_419__String_10kvj7p(var1));
   }

   private boolean method_6c__boolean(BlockPos var1) {
      BlockPos var2 = MC.player.blockPosition();
      int var3 = Math.abs(var1.getX() - var2.getX());
      int var4 = Math.abs(var1.getZ() - var2.getZ());
      int var5 = var1.getY() - var2.getY();
      if (var3 <= 1 && var4 <= 1 && var5 >= -1 && var5 <= 2) {
         return true;
      } else {
         AABB var6 = new AABB(var1).inflate(0.15);
         return MC.player.getBoundingBox().inflate(0.4, 0.15, 0.4).intersects(var6);
      }
   }

   private int method_33(AbstractContainerMenu var1) {
      int var2 = -1;
      int var3 = 0;

      for (int var4 = 9; var4 <= 44; var4++) {
         ItemStack var5 = var1.getSlot(var4).getItem();
         if (!var5.isEmpty() && this.г(var5.getItem()) && var5.getCount() > var3) {
            var3 = var5.getCount();
            var2 = var4;
         }
      }

      return var2;
   }

   private boolean method_419__boolean(AbstractContainerMenu var1) {
      boolean var2 = false;

      for (int var3 = 1; var3 <= 4; var3++) {
         if (!var1.getSlot(var3).getItem().isEmpty()) {
            this.Н(var3, 0, ContainerInput.QUICK_MOVE);
            var2 = true;
         }
      }

      return var2;
   }

   public void ЮЕ() {
      if (this.field_417__EK6giJ5uZyRDjjNd_oAaS896r5r8E933o_491l2o == BattlePassQuestRunner.RunState.RUNNING) {
         this.field_417__EK6giJ5uZyRDjjNd_oAaS896r5r8E933o_491l2o = BattlePassQuestRunner.RunState.FAILED;
      }

      this.field_417__C_2wMHyCqutNfhqyHJ_1tq46kq.Ш4();
      this.field_417__FIjqYenuP9BSdxfH_1v6arur.фс();
      this.field_417__jYzIIvLyXq7oEvne_bfuzuv.щж();
      this.field_417__C_2VMwDXk1quXDkZUp_r9qnh4.ч3();
      this.Йя();
      this.Йк();
   }

   private int Ф(ItemStack var1) {
      return !var1.isEmpty() && var1.isDamageableItem() ? var1.getMaxDamage() - var1.getDamageValue() : 0;
   }

   public void Юц() {
      this.Я(false);
   }

   public BattlePassQuestRunner.QuestAvailability method_419__EK6giJ5uZyRDjjNd_rqfer9NZoLSIauXg_obg06u(AbstractContainerMenu var1, int var2) {
      BattlePassQuestRunner.QuestProgress var3 = this.method_419__EK6giJ5uZyRDjjNd_omCQtRL78MSTMnjU_6m13ba(var1);
      BattlePassQuestRunner.QuestMenu var4 = this.method_419__EK6giJ5uZyRDjjNd_MaLwv7oZonv0GUdb_1aksx6n(var3, var2);
      return new BattlePassQuestRunner.QuestAvailability(var4.quests().size() == 2, this.Й(var3), var4.reward(), var3.А弟);
   }

   public String method_42e_445__String_10kvj7p() {
      return this.Ел;
   }

   private int у() {
      for (int var1 = 0; var1 < 9; var1++) {
         if (MC.player.getInventory().getItem(var1).isEmpty()) {
            return var1;
         }
      }

      return MC.player.getInventory().selected;
   }

   private void method_41d__void(BlockPos var1) {
      this.Н = var1.immutable();
      this.field_415_415__boolean = false;
      this.ЕК = 0;
      this.г((double)var1.getX() + 0.5, (double)var1.getY() + 0.5, (double)var1.getZ() + 0.5);
   }

   private void method_433__void(BlockPos var1) {
      Vec3 var2 = new Vec3((double)var1.getX() + 0.5, (double)var1.getY() + 1.0, (double)var1.getZ() + 0.5);
      BlockHitResult var3 = new BlockHitResult(var2, Direction.UP, var1, false);
      if (MC.gameMode.useItemOn(MC.player, InteractionHand.MAIN_HAND, var3).consumesAction()) {
         MC.player.swing(InteractionHand.MAIN_HAND);
      }
   }

   public void Юш() {
      if (this.method_42e_445__boolean() && MC.player != null) {
         if (this.field_417__Vec2_1tpvibu != null) {
            BotTaskContext.setRotation(this.field_417__Vec2_1tpvibu);
         }

         this.Еи++;
         if (this.field_417__C_2wMHyCqutNfhqyHJ_1tq46kq.е4()) {
            this.field_417__C_2wMHyCqutNfhqyHJ_1tq46kq.Шш();
         } else if (this.field_417__FIjqYenuP9BSdxfH_1v6arur.诶т()) {
            this.field_417__FIjqYenuP9BSdxfH_1v6arur.фИ();
         } else if (this.field_417__jYzIIvLyXq7oEvne_bfuzuv.йА()) {
            this.field_417__jYzIIvLyXq7oEvne_bfuzuv.щ4();
         } else if (this.field_417__C_2VMwDXk1quXDkZUp_r9qnh4.к0()) {
            this.field_417__C_2VMwDXk1quXDkZUp_r9qnh4.чя();
         } else {
            switch (this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig) {
               case WAITING_BP:
                  this.Ю2();
                  break;
               case OPEN_INVENTORY:
                  this.ЮЗ();
                  break;
               case SETUP_DROP_PLANKS:
                  this.ЮЦ();
                  break;
               case SETUP_CRAFT:
                  this.Юы();
                  break;
               case SETUP_FILL:
                  this.Юь();
                  break;
               case SPAMMING:
                  this.ЮЩ();
                  break;
               case RECHECK_BP:
                  this.Юд();
                  break;
               case BREAK_EQUIP:
                  this.ЙХ();
                  break;
               case BREAK_RTP:
                  this.Й衣();
                  break;
               case BREAK_WORK:
                  this.Йе();
                  break;
               case BREAK_WAIT_FLINT:
                  this.Йн();
                  break;
               case MASS_CLEANUP:
                  this.ЙЙ();
            }
         }
      }
   }

   private boolean method_419__boolean(List<Component> var1) {
      return this.Й(var1, аб9);
   }

   private void ЙН() {
      this.field_429__ArrayDeque_tt8jl3.clear();
      this.Еп = 0;
      if (MC.player != null && MC.player.containerMenu != MC.player.inventoryMenu) {
         MC.player.closeContainer();
      }

      this.field_5f = false;
      this.Ее = 0;
      this.н = false;
      this.Й3();
      this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig = BattlePassQuestRunner.CraftPhase.RECHECK_BP;
      this.Еч = 0;
   }

   private String 衣(String var1) {
      String var2 = ChatFormatting.stripFormatting(var1);
      return var2 == null ? "" : var2.replaceAll(аС必, "");
   }

   public boolean Ю5() {
      return MC.player != null && this.ЮА();
   }

   private void ЙХ() {
      if (this.Е西 > 0) {
         this.Е西--;
      } else if (this.ЕМ > 0) {
         this.ЕМ--;
      } else if (MC.player.containerMenu == MC.player.inventoryMenu) {
         ItemStack var1 = MC.player.getMainHandItem();
         if (var1.getItem() == Items.FLINT_AND_STEEL && this.Ф(var1) > 1) {
            this.ЕЫ = MC.player.getInventory().selected;
            this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig = BattlePassQuestRunner.CraftPhase.BREAK_RTP;
            this.ЕМ = 1;
         } else {
            int var2 = this.П();
            if (var2 == -1) {
               if (this.г(1)) {
                  this.ЙО();
               } else {
                  this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig = BattlePassQuestRunner.CraftPhase.BREAK_WAIT_FLINT;
                  this.ЕМ = 10;
               }
            } else if (var2 < 9) {
               this.Ж(var2);
               this.ЕЫ = var2;
               this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig = BattlePassQuestRunner.CraftPhase.BREAK_RTP;
               this.ЕМ = 1;
            } else {
               int var3 = this.у();
               int var5 = BotTaskContext.stopAndReturnStatus();
               Runnable var6 = () -> {
                  InventoryMenuActions.clickInventorySlot(var2, var3, ContainerInput.SWAP);
                  this.Ж(var3);
                  this.ЕЫ = var3;
                  this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig = BattlePassQuestRunner.CraftPhase.BREAK_RTP;
                  this.ЕМ = 1;
               };
               if (var5 <= 0) {
                  var6.run();
               } else {
                  BotTaskContext.schedule(var5, var6);
                  this.Е西 = var5 + 1;
               }
            }
         }
      }
   }

   private void ЮЩ() {
      if (MC.player.containerMenu != MC.player.inventoryMenu || MC.player.containerMenu == null) {
         this.field_429__ArrayDeque_tt8jl3.clear();
         this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig = BattlePassQuestRunner.CraftPhase.OPEN_INVENTORY;
         this.ЕМ = 1;
      } else if (this.ЮП()) {
         this.Еч++;
         if (this.Еч >= 200) {
            this.ЙН();
         } else {
            AbstractContainerMenu var1 = MC.player.containerMenu;
            if (var1.getSlot(2).getItem().isEmpty()) {
               int var3 = this.method_33(var1);
               if (var3 == -1) {
                  BotTaskContext.log(абД);
                  this.Юц();
               } else {
                  this.Н(var3, 0, ContainerInput.PICKUP);
                  this.Н(2, 0, ContainerInput.PICKUP);
                  this.Н(var3, 0, ContainerInput.PICKUP);
               }
            } else if (!this.method_41d__boolean(var1)) {
               this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig = BattlePassQuestRunner.CraftPhase.SETUP_FILL;
               this.ЕМ = 1;
            } else if (!var1.getSlot(0).getItem().isEmpty()) {
               InventoryMenuActions.pauseNavigation();

               for (int var2 = 0; var2 < 12; var2++) {
                  this.method_33(var1, 0, 0, ContainerInput.QUICK_MOVE);
               }
            }
         }
      }
   }

   private BattlePassQuestRunner.QuestMenu method_419__EK6giJ5uZyRDjjNd_MaLwv7oZonv0GUdb_1aksx6n(BattlePassQuestRunner.QuestProgress var1, int var2) {
      int var3 = 0;

      for (int var4 = 0; var4 < Ж.size(); var4++) {
         String var5 = Ж.get(var4);
         int var6 = var1.Нн.getOrDefault(var5, 0);
         if (var6 > 0) {
            for (int var7 = var4 + 1; var7 < Ж.size(); var7++) {
               String var8 = Ж.get(var7);
               int var9 = var1.Нн.getOrDefault(var8, 0);
               if (var9 > 0) {
                  int var10 = var6 + var9;
                  var3 = Math.max(var3, var10);
                  if (ReallyWorldText.passedSlotBoundary(var10, var2)) {
                     return new BattlePassQuestRunner.QuestMenu(List.of(var5, var8), var10);
                  }
               }
            }
         }
      }

      return new BattlePassQuestRunner.QuestMenu(List.of(), var3);
   }

   public void Ю9() {
      this.botPathingAdapter.stop();
   }

   private boolean Н(boolean var1) {
      ItemStack var3 = MC.player.getMainHandItem();
      if (var3.getItem() == Items.FLINT_AND_STEEL) {
         int var4 = this.Ф(var3);
         if (var1 || var4 > 1) {
            return true;
         }
      }

      int var2 = var1 ? this.method_38() : this.П();
      if (var2 == -1) {
         return false;
      } else if (var2 < 9) {
         this.Ж(var2);
         this.ЕЫ = var2;
         return true;
      } else {
         int var5 = this.ЕЫ >= 0 ? this.ЕЫ : this.у();
         InventoryMenuActions.clickInventorySlot(var2, var5, ContainerInput.SWAP);
         this.Ж(var5);
         this.ЕЫ = var5;
         return MC.player.getMainHandItem().getItem() == Items.FLINT_AND_STEEL;
      }
   }

   private void Ю2() {
      if (MC.player.containerMenu != MC.player.inventoryMenu && MC.player.containerMenu != null) {
         if (MC.player.containerMenu != MC.player.inventoryMenu) {
            this.Ее++;
            if (!this.field_5f && this.Ее >= 5) {
               this.field_5f = true;
               BattlePassQuestRunner.QuestProgress var1 = this.method_419__EK6giJ5uZyRDjjNd_omCQtRL78MSTMnjU_6m13ba(MC.player.containerMenu);
               this.field_30 = var1.лМ;
               this.field_443__boolean = var1.лч;
               this.field_49__boolean = var1.лп;
               this.field_44b__boolean = var1.лЫ;
               this.field_448__boolean = var1.л诶;
               this.ЕО = var1.АО;
               int var2 = Integer.parseInt(this.Ел.replaceAll(абН, ""));
               int var3 = var1.АК + var1.А弟;
               MC.player.closeContainer();
               if (this.field_415_429__boolean) {
                  this.method_419__void(var1, var2);
               } else if (var1.А弟 >= var2) {
                  this.Ю0();
               } else if (var1.ле && !var1.ли) {
                  BotTaskContext.log(абЩ);
                  this.Йг();
               } else if (var3 >= var2) {
                  if (var1.А弟 > 0 && var1.АК > 0) {
                     BotTaskContext.log("§7Уже §f" + var1.А弟 + "§7, добиваем §f" + var1.АК + "§7 до §f" + var2);
                  }

                  if (var1.ли) {
                     BotTaskContext.log(аба);
                     this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig = BattlePassQuestRunner.CraftPhase.OPEN_INVENTORY;
                     this.ЕМ = 1;
                  } else if (this.Й(var1)) {
                     BotTaskContext.log(абс);
                     this.Йг();
                  } else {
                     BotTaskContext.log("§aУже набрано §7(" + var1.А弟 + "/" + var2 + ")");
                     this.Ю0();
                  }
               } else if (var3 > 0) {
                  BotTaskContext.log("§cМало ромашек §7(" + var3 + "/" + var2 + ")");
                  this.Юц();
               } else {
                  BotTaskContext.log(абх);
                  this.Юц();
               }
            }
         }
      } else if (this.н && this.Еи >= 60) {
         BotTaskContext.log(абЗ);
         this.Юц();
      }
   }

   private int г(AbstractContainerMenu var1) {
      Item var4 = var1.getSlot(2).getItem().getItem();
      int var5 = -1;
      int var6 = 0;

      for (int var3 = 9; var3 <= 44; var3++) {
         ItemStack var2 = var1.getSlot(var3).getItem();
         if (var2.is(Items.ARROW) && var2.getCount() > 1 && var2.getCount() > var6) {
            var5 = var3;
            var6 = var2.getCount();
         }
      }

      if (var5 >= 0) {
         return var5;
      } else {
         for (int var9 = 9; var9 <= 44; var9++) {
            ItemStack var7 = var1.getSlot(var9).getItem();
            if (!var7.isEmpty() && var7.getItem() != var4 && var7.isStackable() && var7.getCount() > 1 && var7.getCount() > var6) {
               var6 = var7.getCount();
               var5 = var9;
            }
         }

         if (var5 == -1) {
            for (int var10 = 9; var10 <= 44; var10++) {
               ItemStack var8 = var1.getSlot(var10).getItem();
               if (!var8.isEmpty() && var8.getItem() == var4 && var8.getCount() > var6) {
                  var6 = var8.getCount();
                  var5 = var10;
               }
            }
         }

         return var5;
      }
   }

   private void ЙЙ() {
      if (this.ЕМ > 0) {
         this.ЕМ--;
      } else if (MC.player.containerMenu != MC.player.inventoryMenu) {
         MC.player.closeContainer();
         this.ЕМ = 1;
      } else if (MC.player.containerMenu != MC.player.inventoryMenu) {
         MC.player.closeContainer();
         this.ЕМ = 1;
      } else if (CraftingInventoryHelper.consolidatePlayerInventory()) {
         this.ЕМ = 1;
      } else if (CraftingInventoryHelper.hasClickFailed()) {
         BotTaskContext.log(абШ);
         this.Юц();
      } else if (!MC.player.containerMenu.getCarried().isEmpty()) {
         BotTaskContext.log(абР);
         this.Юц();
      } else {
         CraftingInventoryHelper.resetClickTracker();
         MC.player.closeContainer();
         this.Я(абз);
      }
   }

   private int method_419__int(AbstractContainerMenu var1) {
      for (int var2 = 9; var2 <= 44; var2++) {
         if (var1.getSlot(var2).getItem().isEmpty()) {
            return var2;
         }
      }

      return -1;
   }

   private void г(double var1, double var3, double var5) {
      this.field_417__Vec2_1tpvibu = BotTaskContext.rotationsTo(new Vec3(var1, var3, var5));
   }

   private String method_419__String_10kvj7p(List<Component> var1) {
      StringBuilder var2 = new StringBuilder();

      for (Component var4 : var1) {
         var2.append(this.衣(var4.getString()).toLowerCase()).append(' ');
      }

      return var2.toString();
   }

   public void О(String var1) {
      this.Ел = var1;
   }

   private void Йг() {
      this.field_429__ArrayDeque_tt8jl3.clear();
      this.Еп = 0;
      if (this.field_49__boolean) {
         this.ЙФ();
      } else if (this.field_44b__boolean) {
         this.Йб();
      } else if (this.field_448__boolean) {
         this.Йй();
      } else if (this.field_443__boolean) {
         this.Йф();
      } else {
         this.Йт();
      }
   }

   private void ЙЯ() {
      BlockPos var1 = this.Н;
      this.Н = null;
      if (var1 != null && MC.level != null) {
         if (MC.level.getBlockState(var1).getBlock() == Blocks.FIRE && this.method_41d__boolean(var1)) {
            this.method_6c__void(var1);
            this.ЕБ = 1;
         } else {
            this.ЕБ = 1;
         }
      }
   }

   private boolean ЮВ() {
      return this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig == BattlePassQuestRunner.CraftPhase.BREAK_WORK
         || this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig == BattlePassQuestRunner.CraftPhase.BREAK_WAIT_FLINT
         || this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig == BattlePassQuestRunner.CraftPhase.BREAK_EQUIP
         || this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig == BattlePassQuestRunner.CraftPhase.BREAK_RTP;
   }

   private boolean Юу() {
      return this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig == BattlePassQuestRunner.CraftPhase.SPAMMING
         || this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig == BattlePassQuestRunner.CraftPhase.SETUP_FILL
         || this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig == BattlePassQuestRunner.CraftPhase.SETUP_CRAFT
         || this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig == BattlePassQuestRunner.CraftPhase.OPEN_INVENTORY
         || this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig == BattlePassQuestRunner.CraftPhase.RECHECK_BP;
   }

   private void ЙО() {
      this.ЙГ();
      this.Йя();
      if (!this.field_415_417__boolean) {
         BotTaskContext.sendCommand(абъ);
         BotTaskContext.log(абЛ);
         this.field_415_417__boolean = true;
      }

      this.field_415_41d__boolean = true;
      this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig = BattlePassQuestRunner.CraftPhase.BREAK_WAIT_FLINT;
      this.ЕМ = 40;
   }

   private void Ю0() {
      this.field_417__EK6giJ5uZyRDjjNd_oAaS896r5r8E933o_491l2o = BattlePassQuestRunner.RunState.COMPLETED;
      this.Юц();
   }

   private void Юь() {
      if (!this.Ю8()) {
         if (MC.player.containerMenu != MC.player.inventoryMenu || MC.player.containerMenu == null) {
            this.field_429__ArrayDeque_tt8jl3.clear();
            this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig = BattlePassQuestRunner.CraftPhase.OPEN_INVENTORY;
            this.ЕМ = 1;
         } else if (this.ЕМ > 0) {
            this.ЕМ--;
         } else {
            AbstractContainerMenu var1 = MC.player.containerMenu;
            if (var1.getSlot(0).getItem().isEmpty()) {
               this.ЕМ = 1;
            } else if (!this.method_41d__boolean(var1)) {
               int var3 = var1.getCarried().isEmpty() ? this.г(var1) : -1;
               if (var1.getCarried().isEmpty() && var3 == -1) {
                  BotTaskContext.log(абф);
                  this.Юц();
               } else if (!this.method_419__boolean(var1, var3)) {
                  this.ЕМ = 1;
               }
            } else if (!MC.player.containerMenu.getCarried().isEmpty()) {
               int var2 = CarriedStackSlotFinder.find(var1);
               if (var2 == -1) {
                  BotTaskContext.log(абл);
                  this.Юц();
               } else {
                  this.method_33(var1, var2, 0, ContainerInput.PICKUP);
                  this.ЕМ = 1;
               }
            } else {
               this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig = BattlePassQuestRunner.CraftPhase.SPAMMING;
            }
         }
      }
   }

   private int l(int var1) {
      if (this.field_415_41d__boolean) {
         return 1;
      } else if (var1 <= 2) {
         return 12;
      } else if (var1 <= 4) {
         return 7;
      } else {
         return var1 <= 10 ? 4 : 1;
      }
   }

   private boolean ЮА() {
      for (int var1 = 0; var1 < 36; var1++) {
         ItemStack var2 = MC.player.getInventory().getItem(var1);
         if (!var2.isEmpty() && Н(var2.getItem())) {
            return true;
         }
      }

      ItemStack var4 = MC.player.getOffhandItem();
      if (!var4.isEmpty() && Н(var4.getItem())) {
         return true;
      } else {
         for (ItemStack var3 : List.of(
            MC.player.getItemBySlot(EquipmentSlot.HEAD),
            MC.player.getItemBySlot(EquipmentSlot.CHEST),
            MC.player.getItemBySlot(EquipmentSlot.LEGS),
            MC.player.getItemBySlot(EquipmentSlot.FEET)
         )) {
            if (var3 != null && !var3.isEmpty() && Н(var3.getItem())) {
               return true;
            }
         }

         return false;
      }
   }

   private void Йт() {
      if (!this.field_30) {
         BotTaskContext.log(абЙ);
         this.Ю0();
      } else {
         BotTaskContext.log(абФ);
         this.ЕЫ = -1;
         this.Е诶 = 0;
         this.field_415_41d__boolean = false;
         this.field_415_417__boolean = false;
         this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig = BattlePassQuestRunner.CraftPhase.BREAK_EQUIP;
         this.ЕМ = 2;
      }
   }

   private void ЙФ() {
      BotTaskContext.log(абА);
      this.field_417__FIjqYenuP9BSdxfH_1v6arur.Г(() -> {
         this.field_49__boolean = false;
         this.Я(аСД);
      }, () -> this.Юц());
   }

   private boolean й(List<Component> var1) {
      return this.method_419__String_10kvj7p(var1).contains(аб_) && this.method_419__String_10kvj7p(var1).contains(аб0);
   }

   private boolean method_41d__boolean(BlockPos var1) {
      Vec3 var3 = MC.player.getEyePosition();
      Vec3 var2;
      if (var3.distanceToSqr(var2 = new Vec3((double)var1.getX() + 0.5, (double)var1.getY() + 0.5, (double)var1.getZ() + 0.5)) > 20.25) {
         return false;
      } else {
         BlockHitResult var4 = MC.level.clip(new ClipContext(var3, var2, Block.COLLIDER, Fluid.NONE, MC.player));
         if (var4.getType() == Type.MISS) {
            return true;
         } else {
            return var4 instanceof BlockHitResult ? var4.getBlockPos().equals(var1) || var4.getBlockPos().equals(var1.below()) : false;
         }
      }
   }

   private boolean method_33(List<Component> var1) {
      String var2 = this.method_419__String_10kvj7p(var1);
      return var2.contains(абХ) && var2.contains(аб1) && var2.contains(абн);
   }

   private void Й3() {
      if (MC.player != null) {
         BotTaskContext.sendCommand(абГ);
         this.н = true;
         this.Ее = 0;
         this.field_5f = false;
      }
   }

   private boolean method_41d__boolean(AbstractContainerMenu var1) {
      for (int var2 = 9; var2 <= 44; var2++) {
         if (var1.getSlot(var2).getItem().isEmpty()) {
            return false;
         }
      }

      return true;
   }

   private boolean method_433__boolean(BlockPos var1) {
      Vec3 var3 = MC.player.getEyePosition();
      Vec3 var2;
      if (var3.distanceToSqr(var2 = new Vec3((double)var1.getX() + 0.5, (double)var1.getY() + 0.99, (double)var1.getZ() + 0.5)) > 20.25) {
         return false;
      } else if (var3.y < (double)var1.getY() + 0.99) {
         return false;
      } else {
         BlockHitResult var4 = MC.level.clip(new ClipContext(var3, var2, Block.COLLIDER, Fluid.NONE, MC.player));
         if (var4.getType() == Type.MISS) {
            return true;
         } else {
            return var4 instanceof BlockHitResult ? var4.getBlockPos().equals(var1) && var4.getDirection() == Direction.UP : false;
         }
      }
   }

   private void Йф() {
      BotTaskContext.log(абЭ);
      this.field_417__C_2wMHyCqutNfhqyHJ_1tq46kq.а(() -> {
         this.field_443__boolean = false;
         this.field_446__boolean = true;
         this.Я(аСП);
      }, () -> this.Юц(), this.field_446__boolean);
   }

   private void Йй() {
      BotTaskContext.log(абЖ);
      this.field_417__C_2VMwDXk1quXDkZUp_r9qnh4.П(() -> {
         this.field_448__boolean = false;
         this.field_446__boolean = true;
         this.Я(аСф);
      }, () -> this.Юц(), this.field_446__boolean);
   }

   private void Йб() {
      BotTaskContext.log(абг);
      this.field_417__jYzIIvLyXq7oEvne_bfuzuv.西(() -> {
         this.field_44b__boolean = false;
         this.field_446__boolean = true;
         this.Я(аСл);
      }, () -> this.Юц(), this.field_446__boolean);
   }

   private void Юы() {
      if (MC.player.containerMenu != MC.player.inventoryMenu || MC.player.containerMenu == null) {
         this.field_429__ArrayDeque_tt8jl3.clear();
         this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig = BattlePassQuestRunner.CraftPhase.OPEN_INVENTORY;
         this.ЕМ = 1;
      } else if (this.ЕМ > 0) {
         this.ЕМ--;
      } else if (this.ЮП()) {
         AbstractContainerMenu var1 = MC.player.containerMenu;
         if (!var1.getSlot(2).getItem().isEmpty()) {
            this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig = BattlePassQuestRunner.CraftPhase.SETUP_FILL;
            this.ЕМ = 1;
         } else if (this.method_419__boolean(var1)) {
            this.ЕМ = 1;
         } else {
            int var2 = this.method_33(var1);
            if (var2 == -1) {
               BotTaskContext.log(абП);
               this.Юц();
            } else {
               this.Н(var2, 0, ContainerInput.PICKUP);
               this.Н(2, 0, ContainerInput.PICKUP);
               this.Н(var2, 0, ContainerInput.PICKUP);
            }
         }
      }
   }

   private static boolean Н(Item var0) {
      return var0 == Items.LEATHER_HELMET || var0 == Items.LEATHER_CHESTPLATE || var0 == Items.LEATHER_LEGGINGS || var0 == Items.LEATHER_BOOTS;
   }

   public BattlePassQuestRunner.RunState method_419__EK6giJ5uZyRDjjNd_oAaS896r5r8E933o_491l2o() {
      return this.field_417__EK6giJ5uZyRDjjNd_oAaS896r5r8E933o_491l2o;
   }

   private boolean Ю8() {
      if (MC.player == null) {
         return true;
      } else if (this.inventoryClickTracker.isPending(MC.player.containerMenu)) {
         return true;
      } else if (this.inventoryClickTracker.hasFailed()) {
         BotTaskContext.log(абБ);
         this.Юц();
         return true;
      } else {
         return false;
      }
   }

   private void Й衣() {
      if (this.ЕМ > 0) {
         this.ЕМ--;
      } else if (MC.player.containerMenu == MC.player.inventoryMenu) {
         this.Н(false);
         BotTaskContext.sendCommand(абЮ);
         this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig = BattlePassQuestRunner.CraftPhase.BREAK_WORK;
         this.ЕМ = 40;
         this.Е诶 = 0;
      }
   }

   private boolean method_419__boolean(BlockPos var1) {
      if (MC.level == null || MC.player == null) {
         return false;
      } else if (Й(MC.level.getBlockState(var1).getBlock())) {
         return false;
      } else if (!MC.level.getBlockState(var1).isRedstoneConductor(MC.level, var1)) {
         return false;
      } else {
         BlockPos var2 = var1.above();
         return !MC.level.getBlockState(var2).isAir() ? false : !this.method_6c__boolean(var2);
      }
   }

   private int П() {
      int var1 = -1;
      int var2 = 1;

      for (int var3 = 0; var3 < 36; var3++) {
         ItemStack var5 = MC.player.getInventory().getItem(var3);
         int var4;
         if (!var5.isEmpty() && var5.getItem() == Items.FLINT_AND_STEEL && (var4 = this.Ф(var5)) > var2) {
            var2 = var4;
            var1 = var3;
         }
      }

      return var1;
   }

   private void Ъ(int var1) {
      BlockPos var2 = this.Н;
      this.Н = null;
      if (var2 != null && MC.level != null) {
         if (this.method_33__boolean(var2) && this.method_433__boolean(var2)) {
            this.method_433__void(var2);
            this.ЕБ = this.l(Math.max(var1, 1));
         } else {
            this.ЕБ = 1;
         }
      }
   }

   private boolean г(int var1) {
      for (int var2 = 0; var2 < 36; var2++) {
         ItemStack var3 = MC.player.getInventory().getItem(var2);
         if (!var3.isEmpty() && var3.getItem() == Items.FLINT_AND_STEEL && this.Ф(var3) == var1) {
            return true;
         }
      }

      return false;
   }

   private void Йе() {
      if (this.ЕМ > 0) {
         this.ЕМ--;
      } else if (this.ЕБ > 0) {
         this.ЕБ--;
      } else if (MC.player.containerMenu == MC.player.inventoryMenu) {
         if (!this.field_415_41d__boolean) {
            ItemStack var2 = MC.player.getMainHandItem();
            if (var2.getItem() == Items.FLINT_AND_STEEL && this.Ф(var2) <= 1) {
               this.ЙО();
               return;
            }
         }

         if (!this.Н(this.field_415_41d__boolean)) {
            this.ЙГ();
            this.Йя();
            this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig = BattlePassQuestRunner.CraftPhase.BREAK_WAIT_FLINT;
         } else {
            ItemStack var9 = MC.player.getMainHandItem();
            int var3 = this.Ф(var9);
            if (!this.field_415_41d__boolean && var3 <= 1) {
               this.ЙО();
            } else if (this.Н != null) {
               if (this.ЕК > 0) {
                  this.ЕК--;
               } else if (this.field_415_415__boolean) {
                  this.Ъ(var3);
               } else {
                  this.ЙЯ();
               }
            } else {
               BlockPos var4 = this.method_419__BlockPos_8chxhf();
               if (var4 != null) {
                  if (this.field_429__BlockPos_8chxhf != null) {
                     this.Йя();
                  }

                  this.method_419__void(var4);
               } else {
                  BlockPos var5 = this.method_41d__BlockPos_8chxhf();
                  if (var5 != null) {
                     if (this.field_429__BlockPos_8chxhf != null) {
                        this.Йя();
                     }

                     this.method_41d__void(var5);
                  } else {
                     if (this.field_429__BlockPos_8chxhf != null) {
                        this.Е弟++;
                        BotNavigationFacade var7 = this.method_419__x9Q0Kd2hVnY8zBNv_10qgqdo();
                        boolean var6 = this.ЕД.isBlank() ? var7 != null && var7.getPathing().isNavigating() : this.botPathingAdapter.isNavigating();
                        if (var6 || this.Е弟 <= 40) {
                           this.ЙГ();
                           return;
                        }

                        this.field_429__BlockPos_8chxhf = null;
                        this.Е弟 = 0;
                     }

                     BlockPos var1;
                     if ((var1 = this.Й(48)) != null) {
                        this.method_33__void(var1);
                     } else {
                        this.ЙГ();
                     }
                  }
               }
            }
         }
      }
   }

   private boolean г(List<Component> var1) {
      return GoldenAppleQuestRunner.Ы7(this.method_419__String_10kvj7p(var1));
   }

   public void н(String var1) {
      this.ЕД = var1;
   }

   private boolean method_33__boolean(BlockPos var1) {
      if (MC.level != null && MC.player != null) {
         net.minecraft.world.level.block.Block var2 = MC.level.getBlockState(var1).getBlock();
         if (Й(var2)) {
            return false;
         } else if (!MC.level.getBlockState(var1).isRedstoneConductor(MC.level, var1)) {
            return false;
         } else {
            BlockPos var3 = var1.above();
            if (!MC.level.getBlockState(var3).isAir()) {
               return false;
            } else {
               return this.method_6c__boolean(var3) ? false : this.method_433__boolean(var1);
            }
         }
      } else {
         return false;
      }
   }

   private static boolean Й(net.minecraft.world.level.block.Block var0) {
      return !(var0 instanceof TrapDoorBlock)
            && !(var0 instanceof NoteBlock)
            && !(var0 instanceof DoorBlock)
            && !(var0 instanceof FenceGateBlock)
            && !(var0 instanceof ButtonBlock)
            && !(var0 instanceof LeverBlock)
         ? var0.defaultBlockState().is(BlockTags.TRAPDOORS)
            || var0.defaultBlockState().is(BlockTags.DOORS)
            || var0.defaultBlockState().is(BlockTags.BUTTONS)
            || var0.defaultBlockState().is(BlockTags.FENCE_GATES)
            || var0.defaultBlockState().is(BlockTags.BEDS)
         : true;
   }

   private boolean ф(List<Component> var1) {
      String var2 = this.method_419__String_10kvj7p(var1);
      if (var2.contains(абу)) {
         return false;
      } else if (var2.contains(абI) && var2.contains(абы)) {
         return true;
      } else {
         for (Component var4 : var1) {
            String var5 = this.衣(var4.getString()).toLowerCase().trim();
            if (var5.contains(абш)) {
               return false;
            }

            if (var5.equals(абц) || var5.contains(аСЕ)) {
               return true;
            }
         }

         return false;
      }
   }

   private void method_6c__void(BlockPos var1) {
      if (MC.gameMode.startDestroyBlock(var1, Direction.UP)) {
         MC.player.swing(InteractionHand.MAIN_HAND);
      }
   }

   public void Н(Component var1) {
      if (this.method_42e_445__boolean() && MC.player != null) {
         String var4 = ChatFormatting.stripFormatting(var1.getString());
         if (var4 != null) {
            String var5 = var4.replace(' ', ' ').toLowerCase(Locale.ROOT);
            this.field_417__C_2wMHyCqutNfhqyHJ_1tq46kq.Ць(var5);
            this.field_417__FIjqYenuP9BSdxfH_1v6arur.method_36_42c(var5);
            this.field_417__jYzIIvLyXq7oEvne_bfuzuv.ЮА(var5);
            this.field_417__C_2VMwDXk1quXDkZUp_r9qnh4.еЯ(var5);
            boolean var3 = var5.contains(аУИ) || var5.contains(аУ9) && var5.contains(аУк) && var5.contains(аУ3) && !var5.contains(аУ衣);
            if (var3 && this.ЮВ()) {
               BotTaskContext.log(аУХ);
               this.ЙГ();
               this.Йя();
               this.field_30 = false;
               this.Я(аУ1);
            } else {
               boolean var2 = !var5.contains(аУн)
                  && var5.contains(аУ_)
                  && (var5.contains(аУ0) || var5.contains(аУу) && var5.contains(аУI) && var5.contains(аУы) || var5.contains(аУш) || var5.contains(аУц));
               if (var2 && this.Юу()) {
                  BotTaskContext.log(абЕ);
                  this.ЙЮ();
               }
            }
         }
      }
   }

   private boolean method_33(Item var1) {
      Identifier var2 = BuiltInRegistries.ITEM.getKey(var1);
      return var2 == null ? false : var2.getPath().endsWith(аб西);
   }

   public void Й(LocalPlayer var1) {
      this.botPathingAdapter.stop();
      CraftingInventoryHelper.forgetPlayer(var1);
      InventoryItemReplenisher.А(var1);
   }

   private void method_33__void(BlockPos var1) {
      if (!this.ЕД.isBlank()) {
         this.ЙГ();
         this.field_429__BlockPos_8chxhf = var1.immutable();
         this.Е弟 = 0;
         this.botPathingAdapter.comeWithin(var1, 3.0);
      } else {
         BotNavigationFacade var2 = this.method_419__x9Q0Kd2hVnY8zBNv_10qgqdo();
         if (var2 == null) {
            BotTaskContext.log(аб7);
         } else {
            this.ЙГ();
            if (this.field_429__BlockPos_8chxhf == null || !this.field_429__BlockPos_8chxhf.equals(var1)) {
               this.field_429__BlockPos_8chxhf = var1.immutable();
               this.Е弟 = 0;
               var2.getGoals().comeWithin(new BotNavigationFacade.GoalWithin(var1, 3));
            }
         }
      }
   }

   private void method_33(AbstractContainerMenu var1, int var2, int var3, ContainerInput var4) {
      if (var4 == ContainerInput.PICKUP) {
         this.inventoryClickTracker.tryPickup(var1, var2, var3);
      } else {
         InventoryMenuActions.clickSlot(var1, var2, var3, var4);
      }
   }

   private BotNavigationFacade method_419__x9Q0Kd2hVnY8zBNv_10qgqdo() {
      if (!this.ЕД.isBlank()) {
         return null;
      } else {
         if (this.botNavigationFacade == null && MC.player != null) {
            this.botNavigationFacade = BotNavigationFacade.create().forPlayer(MC.player);
         }

         return this.botNavigationFacade;
      }
   }

   private void Ж(int var1) {
      if (var1 >= 0 && var1 <= 8) {
         MC.player.getInventory().selected = var1;
         if (MC.player.connection != null) {
            MC.player.connection.send(new ServerboundSetCarriedItemPacket(var1));
         }
      }
   }

   private boolean Н(List<Component> var1) {
      String var2 = this.method_419__String_10kvj7p(var1);
      return var2.contains(абк) && var2.contains(аб3) && var2.contains(аб衣);
   }

   public BattlePassQuestRunner() {
      this.Ел = аУб;
      this.field_429__ArrayDeque_tt8jl3 = new ArrayDeque<>();
      this.inventoryClickTracker = new InventoryClickTracker();
      this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig = BattlePassQuestRunner.CraftPhase.WAITING_BP;
      this.field_417__C_2wMHyCqutNfhqyHJ_1tq46kq = new GoldenAppleQuestRunner();
      this.field_417__FIjqYenuP9BSdxfH_1v6arur = new ShieldQuestRunner();
      this.field_417__jYzIIvLyXq7oEvne_bfuzuv = new BreadQuestRunner();
      this.field_417__C_2VMwDXk1quXDkZUp_r9qnh4 = new BrewingStandQuestRunner();
      this.ЕЫ = -1;
      this.field_417__EK6giJ5uZyRDjjNd_oAaS896r5r8E933o_491l2o = BattlePassQuestRunner.RunState.IDLE;
      this.ЕД = "";
      this.botPathingAdapter = new BotPathingAdapter();
      this.л = new HashSet<>();
   }

   public void Й(BlockPos var1, double var2) {
      this.botPathingAdapter.comeWithin(var1, var2);
   }

   private void ЮЦ() {
      if (MC.player.containerMenu != MC.player.inventoryMenu || MC.player.containerMenu == null) {
         this.field_429__ArrayDeque_tt8jl3.clear();
         this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig = BattlePassQuestRunner.CraftPhase.OPEN_INVENTORY;
         this.ЕМ = 1;
      } else if (this.ЕМ > 0) {
         this.ЕМ--;
      } else if (this.ЮП()) {
         AbstractContainerMenu var1 = MC.player.containerMenu;
         int var2 = this.method_41d__int(var1);
         if (var2 != -1) {
            this.Н(var2, 1, ContainerInput.THROW);
         } else {
            this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig = BattlePassQuestRunner.CraftPhase.SETUP_CRAFT;
            this.ЕМ = 1;
         }
      }
   }

   private boolean Й(List<Component> var1, String var2) {
      for (Component var4 : var1) {
         if (this.衣(var4.getString()).toLowerCase().contains(var2)) {
            return true;
         }
      }

      return false;
   }

   private void Йн() {
      if (this.Е西 > 0) {
         this.Е西--;
      } else if (this.ЕМ > 0) {
         this.ЕМ--;
      } else if (MC.player.containerMenu == MC.player.inventoryMenu) {
         int var1 = this.field_415_41d__boolean ? this.method_38() : this.П();
         if (var1 != -1) {
            this.field_415_417__boolean = false;
            if (var1 < 9) {
               this.Ж(var1);
               this.ЕЫ = var1;
               this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig = BattlePassQuestRunner.CraftPhase.BREAK_WORK;
               this.ЕМ = 2;
               this.Е诶 = 0;
            } else {
               int var3 = this.ЕЫ >= 0 ? this.ЕЫ : this.у();
               int var4 = BotTaskContext.stopAndReturnStatus();
               Runnable var5 = () -> {
                  InventoryMenuActions.clickInventorySlot(var1, var3, ContainerInput.SWAP);
                  this.Ж(var3);
                  this.ЕЫ = var3;
                  this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig = BattlePassQuestRunner.CraftPhase.BREAK_WORK;
                  this.ЕМ = 2;
                  this.Е诶 = 0;
               };
               if (var4 <= 0) {
                  var5.run();
               } else {
                  BotTaskContext.schedule(var4, var5);
                  this.Е西 = var4 + 1;
               }
            }
         }
      }
   }

   public void Юа() {
      this.field_417__EK6giJ5uZyRDjjNd_oAaS896r5r8E933o_491l2o = BattlePassQuestRunner.RunState.RUNNING;
      this.Йк();
      if (MC.player == null) {
         this.Юц();
      } else if (!this.ЮА()) {
         BotTaskContext.log(аУС);
         this.Юц();
      } else {
         if (MC.player.containerMenu != MC.player.inventoryMenu) {
            MC.player.closeContainer();
         }

         BotTaskContext.log(аУд);
         this.Й3();
         this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig = BattlePassQuestRunner.CraftPhase.WAITING_BP;
      }
   }

   private int method_38() {
      int var1 = -1;
      int var2 = -1;

      for (int var3 = 0; var3 < 36; var3++) {
         ItemStack var5 = MC.player.getInventory().getItem(var3);
         int var4;
         if (!var5.isEmpty() && var5.getItem() == Items.FLINT_AND_STEEL && (var4 = this.Ф(var5)) > var2) {
            var2 = var4;
            var1 = var3;
         }
      }

      return var1;
   }

   public void Г(boolean var1) {
      this.field_415_429__boolean = var1;
   }

   private BattlePassQuestRunner.QuestProgress method_419__EK6giJ5uZyRDjjNd_omCQtRL78MSTMnjU_6m13ba(AbstractContainerMenu var1) {
      BattlePassQuestRunner.QuestProgress var2 = new BattlePassQuestRunner.QuestProgress();
      int var3 = Math.max(0, var1.slots.size() - 36);

      for (int var4 = 0; var4 < var3; var4++) {
         Slot var7 = (Slot)var1.slots.get(var4);
         ItemStack var6;
         if (var7 != null && !(var6 = var7.getItem()).isEmpty() && var6.getItem() == Items.SUNFLOWER) {
            List var8 = BotTaskContext.getTooltip(var6);
            boolean var9 = this.method_419__boolean(var8);
            boolean var10 = this.Н(var8);
            if ((var9 || var10) && (!var9 || !this.й(var8))) {
               boolean var11 = this.ф(var8);
               if (var11 || !var9 || this.method_33(var8) || this.г(var8) || this.l(var8) || this.Ф(var8) || this.б(var8)) {
                  if (var9) {
                     boolean var12 = this.method_33(var8);
                     if (var12) {
                        if (var11) {
                           var2.ле = true;
                        } else {
                           var2.ли = true;
                        }
                     }

                     if (!var11 && this.г(var8)) {
                        var2.лч = true;
                     }

                     if (!var11 && this.l(var8)) {
                        var2.лп = true;
                     }

                     if (!var11 && this.Ф(var8)) {
                        var2.лЫ = true;
                     }

                     if (!var11 && this.б(var8)) {
                        var2.л诶 = true;
                     }
                  }

                  if (var10 && !var11) {
                     var2.лМ = true;
                  }

                  int var5;
                  if ((var5 = this.method_419__int(var8)) > 0) {
                     if (var11) {
                        var2.А弟 += var5;
                        var2.АО++;
                     } else {
                        var2.АК += var5;
                        String var13 = this.method_33(var8)
                           ? абЬ
                           : (this.l(var8) ? абУ : (this.Ф(var8) ? абб : (this.б(var8) ? абС : (this.г(var8) ? абд : (var10 ? абИ : null)))));
                        if (var13 != null) {
                           var2.Нн.putIfAbsent(var13, var5);
                        }
                     }
                  }
               }
            }
         }
      }

      return var2;
   }

   private void Йя() {
      this.botPathingAdapter.stop();
      this.field_429__BlockPos_8chxhf = null;
      this.Е弟 = 0;
      BotNavigationFacade var1 = this.method_419__x9Q0Kd2hVnY8zBNv_10qgqdo();
      if (var1 != null) {
         try {
            var1.getGoals().setGoal(null);
            var1.getPathing().stop();
         } catch (Exception var3) {
         }
      }
   }

   public void Я(boolean var1) {
      if (this.field_415_430__boolean != var1) {
         this.field_415_430__boolean = var1;
         if (var1) {
            this.Юа();
         } else {
            this.ЮЕ();
         }
      }
   }

   private boolean Ф(List<Component> var1) {
      return BreadQuestRunner.иГ(this.method_419__String_10kvj7p(var1));
   }

   private void ЮЗ() {
      if (this.ЕМ > 0) {
         this.ЕМ--;
      } else {
         InventoryMenuActions.pauseNavigation();
         if (MC.player.containerMenu != MC.player.inventoryMenu) {
            MC.player.closeContainer();
            this.ЕМ = 1;
         } else {
            this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig = BattlePassQuestRunner.CraftPhase.SETUP_DROP_PLANKS;
            this.ЕМ = 1;
         }
      }
   }

   public ClientInput method_419__ClientInput_71b6qp() {
      return this.botPathingAdapter.getInput(MC.player);
   }

   private void Юд() {
      if (MC.player.containerMenu != MC.player.inventoryMenu && MC.player.containerMenu != null) {
         if (MC.player.containerMenu != MC.player.inventoryMenu) {
            this.Ее++;
            if (this.Ее >= 5) {
               BattlePassQuestRunner.QuestProgress var1 = this.method_419__EK6giJ5uZyRDjjNd_omCQtRL78MSTMnjU_6m13ba(MC.player.containerMenu);
               MC.player.closeContainer();
               if (!var1.ле && var1.ли) {
                  this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig = BattlePassQuestRunner.CraftPhase.OPEN_INVENTORY;
                  this.ЕМ = 2;
                  this.Еч = 0;
               } else {
                  BotTaskContext.log(аб必);
                  this.ЙЮ();
               }
            }
         }
      } else {
         if (this.н && this.Ее >= 60) {
            this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig = BattlePassQuestRunner.CraftPhase.OPEN_INVENTORY;
            this.ЕМ = 2;
         }

         this.Ее++;
      }
   }

   private void Йl() {
      if (this.field_49__boolean) {
         this.ЙФ();
      } else if (this.field_44b__boolean) {
         this.Йб();
      } else if (this.field_448__boolean) {
         this.Йй();
      } else if (this.field_443__boolean) {
         this.Йф();
      } else if (this.field_30) {
         this.Йт();
      } else {
         BotTaskContext.log(абт);
         this.Ю0();
      }
   }

   private int method_41d__int(AbstractContainerMenu var1) {
      for (int var3 = 0; var3 <= 4; var3++) {
         ItemStack var2 = var1.getSlot(var3).getItem();
         if (!var2.isEmpty() && this.method_33(var2.getItem())) {
            return var3;
         }
      }

      for (int var5 = 9; var5 <= 44; var5++) {
         ItemStack var4 = var1.getSlot(var5).getItem();
         if (!var4.isEmpty() && this.method_33(var4.getItem())) {
            return var5;
         }
      }

      return -1;
   }

   public void Ю必() {
      this.field_415_430__boolean = false;
      this.botPathingAdapter.stop();
      if (this.field_417__EK6giJ5uZyRDjjNd_oAaS896r5r8E933o_491l2o == BattlePassQuestRunner.RunState.RUNNING) {
         this.field_417__EK6giJ5uZyRDjjNd_oAaS896r5r8E933o_491l2o = BattlePassQuestRunner.RunState.FAILED;
      }
   }

   private boolean б(List<Component> var1) {
      return BrewingStandQuestRunner.еб(this.method_419__String_10kvj7p(var1));
   }

   private void method_419__void(BlockPos var1) {
      this.Н = var1.immutable();
      this.field_415_415__boolean = true;
      this.ЕК = 0;
      this.г((double)var1.getX() + 0.5, (double)var1.getY() + 1.0, (double)var1.getZ() + 0.5);
   }

   private void method_419__void(BattlePassQuestRunner.QuestProgress var1, int var2) {
      BattlePassQuestRunner.QuestMenu var3 = this.method_419__EK6giJ5uZyRDjjNd_MaLwv7oZonv0GUdb_1aksx6n(var1, var2);
      this.ЕО = 0;
      this.л.clear();
      this.field_30 = var3.quests().contains(аУК);
      this.field_443__boolean = var3.quests().contains(аУ弟);
      this.field_49__boolean = var3.quests().contains(аУО);
      this.field_44b__boolean = var3.quests().contains(аУВ);
      this.field_448__boolean = var3.quests().contains(аУЬ);
      if (var3.quests().size() != 2) {
         BotTaskContext.log("§cНет двух доступных заданий с общей наградой больше " + var2 + " ромашек");
         this.Юц();
      } else {
         BotTaskContext.log("§aВыбрано два задания БП §7— общая награда §f" + var3.reward() + " ромашек");
         if (var3.quests().contains(аУУ)) {
            this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig = BattlePassQuestRunner.CraftPhase.OPEN_INVENTORY;
            this.ЕМ = 1;
         } else {
            this.Йг();
         }
      }
   }

   private void ЙЮ() {
      this.field_429__ArrayDeque_tt8jl3.clear();
      this.Еп = 0;
      CraftingInventoryHelper.resetClickTracker();
      this.field_417__EK6giJ5uZyRDjjNd_lxOiIy3LAKoZ5H2T_r5g1ig = BattlePassQuestRunner.CraftPhase.MASS_CLEANUP;
      this.ЕМ = 1;
   }

   private void Н(int var1, int var2, ContainerInput var3) {
      this.field_429__ArrayDeque_tt8jl3.addLast(new BattlePassQuestRunner.SlotClick(var1, var2, var3));
   }

   private static enum CraftPhase {
      WAITING_BP,
      OPEN_INVENTORY,
      SETUP_DROP_PLANKS,
      SETUP_CRAFT,
      SETUP_FILL,
      SPAMMING,
      RECHECK_BP,
      BREAK_EQUIP,
      BREAK_RTP,
      BREAK_WORK,
      BREAK_WAIT_FLINT,
      MASS_CLEANUP;
   }

   public static record QuestAvailability(boolean suitable, boolean incomplete, int available, int completed) {
   }

   private static record QuestMenu(List<String> quests, int reward) {
   }

   private static class QuestProgress {
      final Map<String, Integer> Нн = new HashMap<>();
      int АК;
      int А弟;
      int АО;
      boolean ли;
      boolean ле;
      boolean лМ;
      boolean лч;
      boolean лп;
      boolean лЫ;
      boolean л诶;
   }

   public static enum RunState {
      IDLE,
      RUNNING,
      COMPLETED,
      FAILED;
   }

   private static class SlotClick {
      final int Щр;
      final int ЩГ;
      final ContainerInput З;

      SlotClick(int var1, int var2, ContainerInput var3) {
         this.Щр = var1;
         this.ЩГ = var2;
         this.З = var3;
      }
   }
}
