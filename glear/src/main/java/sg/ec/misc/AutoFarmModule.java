package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.IntStream;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class AutoFarmModule extends Module {
   private final ModeSetting farmTargetsSetting;
   private final ModeSetting returnCommandSetting;
   private final KeybindSetting chestMarkerSetting;
   private final BooleanSetting sendMessagesSetting;
   private final List<BlockPos> Нщ;
   private final List<BlockPos> Н7;
   private final Set<BlockPos> Еl;
   private final Map<BlockPos, Integer> Нч;
   private final Map<UUID, Integer> Нп;
   private BlockPos м;
   private BlockPos ь;
   private BlockPos и;
   private UUID Ч;
   private int т衣;
   private int тХ;
   private int т1;
   private int тн;
   private int т_;
   private int т0;
   private int ту;
   private int тI;
   private int ты;
   private int тш;
   private int тц;
   private double хх;
   private int АЕ;
   private int АЗ;
   private ItemStack l;
   private boolean лъ;
   private String ъп;
   private long 必и;
   private BlockPos е;
   private boolean лЛ;
   private int АН;
   private final Map<BlockPos, Integer> НЫ;
   public String ъЫ;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<MovementInputEvent> movementInputEventListener;
   private final EventListener<InputKeyEvent> inputKeyEventListener;
   private static final String ЗБЧ = new String("/");
   private static final String ЗБв = new String("Своя команда");
   private static final String ЗБж = new String("Своя команда");
   private static final String ЗБщ = new String("Картошка");
   private static final String ЗБ7 = new String("Морковь");
   private static final String ЗБl = new String("Свекла");
   private static final String ЗБо = new String("Картошка");
   private static final String ЗБЪ = new String("Морковь");
   private static final String ЗБй = new String("Свекла");
   private static final String MODULE_NAME = new String("AutoFarm");
   private static final String MODULE_DESCRIPTION = new String("Собирает урожай и складывает в сундуки");
   private static final String ЗБ4 = new String("Что фармить");
   private static final String ЗБя = new String("Пшеница");
   private static final String ЗБ5 = new String("Картошка");
   private static final String ЗБэ = new String("Морковь");
   private static final String ЗБ2 = new String("Свекла");
   private static final String ЗБ6 = new String("Команда возврата");
   private static final String ЗБ8 = new String("/home");
   private static final String ЗБю = new String("/clanhome");
   private static final String ЗБм = new String("Своя команда");
   private static final String ЗБь = new String("Пометка сундука");
   private static final String ЗБи = new String("Отправлять сообщения");
   private static final double ЗБе = Double.MAX_VALUE;
   private static final String ЗБМ = new String("home");
   private static final String ЗБч = new String("Сундуки заполнены. Освободите их и включите AutoFarm снова.");
   private static final double ЗБп = Double.MAX_VALUE;
   private static final long ЗБЫ = 5000L;
   private static final double ЗБ诶 = Double.MAX_VALUE;
   private static final double ЗББ = 0.04;
   private static final double ЗБ西 = 4.0;
   private static final String ЗБК = new String("spawn");
   private static final long ЗБ弟 = 5000L;
   private static final double ЗБО = 0.25;
   private static final double ЗБВ = 0.09;
   private static final double ЗБЬ = 0.49;
   private static final double ЗБУ = 0.49;
   private static final double ЗБб = 0.49;
   private static final double ЗБС = 0.1;
   private static final long ЗБд = 2000L;
   private static final String ЗБИ = new String("Оп нада сложится");
   private static final double ЗБ9 = 0.5;
   private static final double ЗБк = 0.5;
   private static final double ЗБ3 = 16.0;
   private static final double ЗБ衣 = 0.5;
   private static final double ЗБХ = 0.01;
   private static final double ЗБ1 = 0.5;
   private static final double ЗБн = 0.5;
   private static final double ЗБ_ = 0.15;
   private static final double ЗБ0 = 0.5;
   private static final double ЗБу = 0.435;
   private static final double ЗБI = 0.5;
   private static final double ЗБы = 0.001;
   private static final double ЗБш = 0.5;
   private static final double ЗБц = 0.5;
   private static final double З西Е = 0.5;
   private static final double З西З = 0.5;
   private static final double З西Н = 0.5;
   private static final double З西Щ = 0.16;
   private static final double З西а = Double.MAX_VALUE;
   private static final long З西с = 2L;
   private static final long З西х = 65536L;
   private static final String З西必 = new String("AutoFarm: выделение больше 65536 блоков");
   private static final String З西П = new String("Картошка");
   private static final String З西ф = new String("Морковь");
   private static final String З西л = new String("Свекла");
   private static final String З西Д = new String("картошку");
   private static final String З西Ш = new String("морковь");
   private static final String З西Р = new String("свёклу");
   private static final String З西з = new String("пшеницу");
   private static final String З西р = new String("Картошка");
   private static final String З西Г = new String("Морковь");
   private static final String З西т = new String("Свекла");
   private static final String З西А = new String("картошки");
   private static final String З西г = new String("моркови");
   private static final String З西Ж = new String("свёклы");
   private static final String З西Э = new String("пшеницы");
   private static final String З西Й = new String("Картошка");
   private static final String З西Ф = new String("Морковь");
   private static final String З西Ю = new String("Свекла");
   private static final String З西ъ = new String("картошечка");
   private static final String З西Л = new String("морковочка");
   private static final String З西O = new String("свёколка");
   private static final String З西Т = new String("пшеничка");
   private static final String З西Ч = new String("Картошка");
   private static final String З西в = new String("Морковь");
   private static final String З西ж = new String("Свекла");
   private static final String З西щ = new String("картошку");
   private static final String З西7 = new String("морковь");
   private static final String З西l = new String("свёклу и семена свёклы");
   private static final String З西о = new String("пшеницу и семена пшеницы");
   private static final String З西Ъ = new String("Пометьте сундуки для выгрузки урожая");

   public String л9() {
      String var1 = this.farmTargetsSetting.getSelectedOption().getName();

      return switch (var1) {
         case "Картошка" -> З西А;
         case "Морковь" -> З西г;
         case "Свекла" -> З西Ж;
         default -> З西Э;
      };
   }

   private void 衣Х() {
      this.е = null;
   }

   private void Ф(BlockPos var1, BlockHitResult var2) {
      int var3 = InventoryInputHelpers.Ч8();
      if (var3 >= 0) {
         InventoryInputHelpers.пТ(var3);
         InteractionResult var4 = MC.gameMode
            .useItemOn(MC.player, InteractionHand.MAIN_HAND, new BlockHitResult(var2.getLocation(), Direction.UP, var1, false));
         MC.player.swing(InteractionHand.MAIN_HAND);
         this.АН = this.т衣 + 3;
         if (!var4.consumesAction()) {
            this.НЫ.put(var1, this.т衣 + 20);
         }
      }
   }

   private static void я(MovementInputEvent var0) {
      var0.setForwardPressed(var0.getForwardImpulse() > 0.0F);
      var0.setBackwardPressed(var0.getForwardImpulse() < 0.0F);
      var0.setLeftPressed(var0.getLeftImpulse() > 0.0F);
      var0.setRightPressed(var0.getLeftImpulse() < 0.0F);
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.Еl.clear();
      this.Нч.clear();
      this.Нп.clear();
      this.衣я();
      this.НЫ.clear();
      this.АН = this.т衣;
      this.е = null;
      this.лЛ = false;
      this.и = null;
      this.лъ = false;
      this.т1 = -1;
      this.тХ = this.тн = this.т衣;
      this.ту = this.тI = 0;
      this.ты = -1;
      this.тш = this.т衣;
      this.тц = this.т衣;
      if (MC.player != null && this.Нщ.isEmpty()) {
         ChatMessages.show(З西Ъ);
      }
   }

   private void С(MovementInputEvent var1) {
      boolean var2 = InventoryInputHelpers.method_427__boolean(MC.options.keyUp);
      boolean var3 = InventoryInputHelpers.method_427__boolean(MC.options.keyDown);
      boolean var4 = InventoryInputHelpers.method_427__boolean(MC.options.keyLeft);
      boolean var5 = InventoryInputHelpers.method_427__boolean(MC.options.keyRight);
      if (!var2 && !var3 && !var4 && !var5) {
         var1.setForwardImpulse(0.0F);
         var1.setLeftImpulse(0.0F);
         var1.setSprinting(false);
         var1.setJumping(false);
         if (this.е != null && MC.gui.screen() == null) {
            double var6 = (double)this.е.getX() + 0.5 - MC.player.getX();
            double var8 = (double)this.е.getZ() + 0.5 - MC.player.getZ();
            AutoFarmMath.MovementInput var10 = AutoFarmMath.movementToward(var6, var8, MC.player.getYRot());
            var1.setForwardImpulse(var10.forward());
            var1.setLeftImpulse(var10.strafe());
         }

         if (this.лЛ || this.АЕ >= 0) {
            var1.setSneaking(true);
         }

         я(var1);
      } else {
         var1.setForwardImpulse((float)((var2 ? 1 : 0) - (var3 ? 1 : 0)));
         var1.setLeftImpulse((float)((var4 ? 1 : 0) - (var5 ? 1 : 0)));
         я(var1);
      }
   }

   private void 衣ъ() {
      this.衣Х();
      AbstractContainerMenu var1 = MC.player.containerMenu;
      int var2 = var1.slots.size() - 36;
      this.ту = 0;
      if (!this.и4()) {
         MC.player.closeContainer();
         this.лъ = false;
         this.и = null;
      } else if (this.т衣 >= this.тн) {
         for (int var3 = var2; var3 < var1.slots.size(); var3++) {
            ItemStack var4 = var1.getSlot(var3).getItem();
            int var5 = AutoFarmMath.toInventoryIndex(var3, var2);
            if (this.ь(var4, var5, this.Ф7())) {
               boolean var6 = false;

               for (int var7 = 0; var7 < var2; var7++) {
                  Slot var8 = var1.getSlot(var7);
                  ItemStack var9 = var8.getItem();
                  if (var8.mayPlace(var4) && (var9.isEmpty() || ItemStack.isSameItemSameComponents(var9, var4) && var9.getCount() < var8.getMaxStackSize(var4))
                     )
                   {
                     var6 = true;
                     break;
                  }
               }

               if (var6) {
                  MC.gameMode.handleContainerInput(var1.containerId, var3, 0, ContainerInput.QUICK_MOVE, MC.player);
                  this.тн = this.т衣 + 5;
                  return;
               }
            }
         }

         this.Еl.add(this.и);
         MC.player.closeContainer();
         this.лъ = false;
         this.и = null;
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
      if (MC.player != null) {
         InventoryInputHelpers.method_427__void(MC.options.keyUp);
         InventoryInputHelpers.method_427__void(MC.options.keyJump);
      }

      this.и = null;
      this.лъ = false;
      this.т1 = -1;
      this.衣я();
      InventoryInputHelpers.чВ();
      this.衣Х();
      this.лЛ = false;
      this.НЫ.clear();
      this.ты = -1;
   }

   private int Ф7() {
      for (int var1 = 0; var1 < 36; var1++) {
         ItemStack var2 = MC.player.getInventory().getItem(var1);
         if (var2.is(this.method_41d__Item_14b9q8u()) && InventoryInputHelpers.method_38(var2) == 0) {
            return var1;
         }
      }

      return -1;
   }

   public AutoFarmModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.farmTargetsSetting = new ModeSetting(ЗБ4, new SettingOption(ЗБя), new SettingOption(ЗБ5), new SettingOption(ЗБэ), new SettingOption(ЗБ2));
      this.returnCommandSetting = new ModeSetting(ЗБ6, new SettingOption(ЗБ8), new SettingOption(ЗБю), new SettingOption(ЗБм));
      this.chestMarkerSetting = new KeybindSetting(ЗБь);
      this.sendMessagesSetting = new BooleanSetting(ЗБи, false);
      this.Нщ = new ArrayList<>();
      this.Н7 = new ArrayList<>();
      this.Еl = new HashSet<>();
      this.Нч = new HashMap<>();
      this.Нп = new HashMap<>();
      this.т1 = -1;
      this.ты = -1;
      this.хх = Double.MAX_VALUE;
      this.АЕ = -1;
      this.АЗ = -1;
      this.l = ItemStack.EMPTY;
      this.ъп = "";
      this.НЫ = new HashMap<>();
      this.ъЫ = ЗБМ;
      this.playerTickEventListener = var1 -> {
         if (MC.player != null && MC.level != null && MC.gameMode != null) {
            this.衣Ъ();
         }
      };
      this.movementInputEventListener = var1 -> {
         if (MC.player != null && MC.level != null) {
            this.С(var1);
         }
      };
      this.inputKeyEventListener = var1 -> {
         if (MC.player != null
            && MC.level != null
            && MC.gui.screen() == null
            && var1.getAction() == 1
            && this.chestMarkerSetting.getValue() != -1
            && var1.getKeyCode() == this.chestMarkerSetting.getValue()) {
            this.衣ш();
         }
      };
      this.addSettings(new Setting[]{this.farmTargetsSetting, this.returnCommandSetting, this.chestMarkerSetting, this.sendMessagesSetting});
   }

   public String лб() {
      String var1 = this.farmTargetsSetting.getSelectedOption().getName();

      return switch (var1) {
         case "Картошка" -> З西ъ;
         case "Морковь" -> З西Л;
         case "Свекла" -> З西O;
         default -> З西Т;
      };
   }

   private void 衣я() {
      if ((this.АЕ >= 0 || this.АЗ >= 0) && MC.player != null && MC.gameMode != null) {
         this.衣ф();
      }

      this.Ч = null;
      this.хх = Double.MAX_VALUE;
   }

   private boolean ид() {
      return InventoryInputHelpers.method_427__boolean(MC.options.keyUp)
         || InventoryInputHelpers.method_427__boolean(MC.options.keyDown)
         || InventoryInputHelpers.method_427__boolean(MC.options.keyLeft)
         || InventoryInputHelpers.method_427__boolean(MC.options.keyRight);
   }

   private BlockHitResult ь(Vec3 var1) {
      for (Direction var5 : Direction.values()) {
         Vec3 var6 = Vec3.atCenterOf(this.и).add((double)var5.getStepX() * 0.49, (double)var5.getStepY() * 0.49, (double)var5.getStepZ() * 0.49);
         if (!(var1.distanceTo(var6) > MC.player.blockInteractionRange() - 0.1)) {
            BlockHitResult var7 = MC.level.clip(new ClipContext(var1, var6, Block.OUTLINE, Fluid.NONE, MC.player));
            if (var7.getType() == Type.BLOCK && var7.getBlockPos().equals(this.и)) {
               return var7;
            }
         }
      }

      return null;
   }

   private void 衣Ъ() {
      this.т衣++;
      this.лЛ = false;
      if (this.ид() && MC.gui.screen() == null) {
         this.衣Х();
      } else {
         MC.player.setSprinting(false);
         this.НЫ.entrySet().removeIf(var1x -> var1x.getValue() <= this.т衣);
         if (this.ты >= 0) {
            this.衣Х();
            if (this.т衣 >= this.ты) {
               MC.player.connection.sendCommand(this.лд());
               this.ты = -1;
               this.тш = this.т衣 + 100;
            }
         } else if (this.т衣 < this.тш) {
            this.衣Х();
         } else if (this.АЕ >= 0) {
            this.衣Г();
         } else {
            this.Нп.entrySet().removeIf(var1x -> var1x.getValue() <= this.т衣);
            this.Нч.entrySet().removeIf(var1x -> var1x.getValue() <= this.т衣);
            if (!this.ъп.equals(this.farmTargetsSetting.getSelectedOption().getName())) {
               this.ъп = this.farmTargetsSetting.getSelectedOption().getName();
               this.衣я();
               this.Нп.clear();
            }

            if (this.Нщ.isEmpty()) {
               this.衣Х();
            } else if (this.и != null && MC.gui.screen() instanceof ContainerScreen) {
               this.лъ = true;
               this.т1 = -1;
               this.衣ъ();
            } else {
               if (this.лъ) {
                  this.лъ = false;
                  this.и = null;
               }

               if (MC.gui.screen() != null) {
                  this.衣Х();
               } else {
                  if (this.т1 >= 0) {
                     this.衣Х();
                     if (this.т衣 - this.т1 < 40) {
                        return;
                     }

                     this.т1 = -1;
                     this.тХ = this.т衣 + 5;
                     if (++this.ту >= 3) {
                        this.Нч.put(this.и, this.т衣 + 200);
                        this.и = null;
                        this.ту = 0;
                     }
                  }

                  if (!this.и4() || InventoryInputHelpers.必(Items.AIR) != -1 && this.и == null) {
                     this.и = null;
                     if (!this.Н7.isEmpty() && this.м != null && this.ь != null) {
                        BlockPos var1 = null;
                        boolean var2 = false;
                        boolean var3 = false;
                        double var4 = Double.MAX_VALUE;
                        int var6 = InventoryInputHelpers.method_30(this.method_41d__Item_14b9q8u());

                        for (BlockPos var8 : this.Н7) {
                           BlockState var9 = MC.level.getBlockState(var8);
                           if (!this.НЫ.containsKey(var8)) {
                              boolean var10 = var9.is(this.ь()) && var9.getBlock() instanceof CropBlock var11 && var11.isMaxAge(var9);
                              boolean var23 = var9.is(Blocks.FARMLAND) && MC.level.getBlockState(var8.above()).isAir() && var6 != -1;
                              boolean var25 = (
                                    var9.is(Blocks.DIRT)
                                       || var9.is(Blocks.GRASS_BLOCK)
                                       || var9.is(Blocks.DIRT_PATH)
                                       || var9.is(Blocks.COARSE_DIRT)
                                       || var9.is(Blocks.ROOTED_DIRT)
                                 )
                                 && MC.level.getBlockState(var8.above()).isAir();
                              if ((var10 || var23 || var25)
                                 && (
                                    !var25
                                       || InventoryInputHelpers.Ч(HoeItem.class) >= 0
                                       || !IntStream.range(9, 36).noneMatch(var0 -> MC.player.getInventory().getItem(var0).getItem() instanceof HoeItem)
                                 )) {
                                 BlockPos var13 = !var10 && !var25 ? var8.above() : var8;
                                 double var14 = MC.player.position().distanceToSqr(Vec3.atCenterOf(var13));
                                 if (var14 < var4) {
                                    var4 = var14;
                                    var1 = var13;
                                    var2 = var10;
                                    var3 = var25;
                                 }
                              }
                           }
                        }

                        if (var1 != null) {
                           this.衣я();
                           if (var2 && InventoryInputHelpers.ЩЮ()) {
                              this.衣Х();
                           } else {
                              BlockPos var18 = !var2 && !var3 ? var1.below() : var1;
                              InventoryInputHelpers.т(var18, 10);
                              BlockHitResult var20 = this.Ф(var18);
                              if (var20 != null) {
                                 this.衣Х();
                                 if (this.т衣 < this.АН) {
                                    return;
                                 }

                                 if (var2) {
                                    MC.gameMode.startDestroyBlock(var1, var20.getDirection());
                                    MC.player.swing(InteractionHand.MAIN_HAND);
                                    this.АН = this.т衣 + 3;
                                    this.ь(
                                       5000L,
                                       "Оп фармим " + this.л_(),
                                       "Оп киберспорт по сбору " + this.л9(),
                                       "Делаю газик, собираю " + this.л_(),
                                       "Оп " + this.лб(),
                                       "Пахаю с рождения: " + this.farmTargetsSetting.getSelectedOption().getName().toLowerCase(Locale.ROOT)
                                    );
                                 } else if (var3) {
                                    this.Ф(var18, var20);
                                 } else {
                                    this.Н(var1, var6);
                                 }
                              } else {
                                 this.х(var1);
                              }
                           }
                        } else {
                           ItemEntity var17 = null;
                           var4 = Double.MAX_VALUE;

                           for (Entity var21 : MC.level.entitiesForRendering()) {
                              if (var21 instanceof ItemEntity) {
                                 ItemEntity var22 = (ItemEntity)var21;
                                 if (var22.isAlive() && this.тШ(var22.getItem()) && !this.Нп.containsKey(var22.getUUID()) && this.тН(var22.blockPosition())) {
                                    double var24 = MC.player.position().distanceToSqr(var22.position());
                                    if (var24 < var4) {
                                       var4 = var24;
                                       var17 = var22;
                                    }
                                 }
                              }
                           }

                           if (var17 == null) {
                              this.衣я();
                              if (this.и4()) {
                                 this.и = this.Нщ.stream().filter(var1x -> !this.Еl.contains(var1x) && !this.Нч.containsKey(var1x)).findFirst().orElse(null);
                                 if (this.и != null) {
                                    this.衣А();
                                    return;
                                 }
                              }

                              this.衣3();
                           } else {
                              if (!var17.getUUID().equals(this.Ч)) {
                                 this.Ч = var17.getUUID();
                                 this.т_ = this.т0 = this.т衣;
                                 this.хх = var4;
                              } else if (var4 < this.хх - 0.04) {
                                 this.т0 = this.т衣;
                                 this.хх = var4;
                              }

                              if (var4 <= 4.0 && this.т衣 - this.т0 >= 40) {
                                 this.АЕ = this.т衣;
                                 if (MC.player.getOffhandItem().is(Items.PLAYER_HEAD) && MC.player.containerMenu == MC.player.inventoryMenu) {
                                    this.АЗ = MC.player.getInventory().getSelectedSlot();
                                    this.l = MC.player.getOffhandItem().copy();
                                    MC.gameMode.handleContainerInput(MC.player.inventoryMenu.containerId, 45, this.АЗ, ContainerInput.SWAP, MC.player);
                                 }
                              } else if (this.т衣 - this.т_ < 120 && this.т衣 - this.т0 < 60) {
                                 this.ь(
                                    5000L,
                                    "Оп собираю " + this.лю(),
                                    "Опачки, газик идёт: собираю " + this.лю(),
                                    "Собираю урожай: " + this.farmTargetsSetting.getSelectedOption().getName().toLowerCase(Locale.ROOT)
                                 );
                                 if (var4 < 0.25) {
                                    this.衣Х();
                                 } else {
                                    this.х(var17.blockPosition());
                                 }
                              } else {
                                 this.Нп.put(this.Ч, this.т衣 + 600);
                                 this.衣я();
                                 this.衣Х();
                                 if (++this.тI >= 3 && this.т衣 >= this.тц && MC.getConnection() != null) {
                                    MC.player.connection.sendCommand(ЗБК);
                                    this.ты = this.т衣 + 20;
                                    this.тц = this.т衣 + 1200;
                                    this.тI = 0;
                                 }
                              }
                           }
                        }
                     } else {
                        this.衣Х();
                     }
                  } else {
                     if (this.и == null || this.Еl.contains(this.и) || !this.Нщ.contains(this.и)) {
                        this.и = this.Нщ
                           .stream()
                           .filter(var1x -> !this.Еl.contains(var1x) && !this.Нч.containsKey(var1x))
                           .min(Comparator.comparingDouble(var0 -> MC.player.position().distanceToSqr(Vec3.atCenterOf(var0))))
                           .orElse(null);
                     }

                     if (this.и == null) {
                        this.衣Х();
                        if (this.Еl.containsAll(this.Нщ)) {
                           ChatMessages.show(ЗБч);
                           this.disable();
                        }
                     } else {
                        this.衣А();
                     }
                  }
               }
            }
         }
      }
   }

   private void 衣Г() {
      ItemEntity var1 = null;

      for (Entity var3 : MC.level.entitiesForRendering()) {
         if (var3 instanceof ItemEntity var4 && var4.isAlive() && var4.getUUID().equals(this.Ч)) {
            var1 = var4;
            break;
         }
      }

      if (var1 != null && this.т衣 - this.АЕ < 40 && MC.gui.screen() == null) {
         if (MC.player.position().distanceToSqr(var1.position()) > 0.09) {
            this.х(var1.blockPosition());
         } else {
            this.衣Х();
         }
      } else {
         if (var1 != null) {
            this.Нп.put(var1.getUUID(), this.т衣 + 600);
         }

         this.衣я();
         this.衣Х();
      }
   }

   private boolean тН(BlockPos var1) {
      return var1.getX() >= Math.min(this.м.getX(), this.ь.getX())
         && var1.getX() <= Math.max(this.м.getX(), this.ь.getX())
         && var1.getZ() >= Math.min(this.м.getZ(), this.ь.getZ())
         && var1.getZ() <= Math.max(this.м.getZ(), this.ь.getZ())
         && var1.getY() >= Math.min(this.м.getY(), this.ь.getY()) - 1
         && var1.getY() <= Math.max(this.м.getY(), this.ь.getY()) + 1;
   }

   public String л_() {
      String var1 = this.farmTargetsSetting.getSelectedOption().getName();

      return switch (var1) {
         case "Картошка" -> З西Д;
         case "Морковь" -> З西Ш;
         case "Свекла" -> З西Р;
         default -> З西з;
      };
   }

   private net.minecraft.world.level.block.Block ь() {
      String var1 = this.farmTargetsSetting.getSelectedOption().getName();

      return switch (var1) {
         case "Картошка" -> Blocks.POTATOES;
         case "Морковь" -> Blocks.CARROTS;
         case "Свекла" -> Blocks.BEETROOTS;
         default -> Blocks.WHEAT;
      };
   }

   private boolean и4() {
      int var1 = this.Ф7();

      for (int var2 = 0; var2 < 36; var2++) {
         if (this.ь(MC.player.getInventory().getItem(var2), var2, var1)) {
            return true;
         }
      }

      return false;
   }

   public String лд() {
      return this.returnCommandSetting.is(ЗБж) ? this.ъЫ : this.returnCommandSetting.getSelectedOption().getName().substring(1);
   }

   public void ью(String var1) {
      var1 = var1.strip();

      while (var1.startsWith(ЗБЧ)) {
         var1 = var1.substring(1);
      }

      if (!var1.isBlank()) {
         this.ъЫ = var1;
         this.returnCommandSetting.selectByName(ЗБв);
      }
   }

   private void х(BlockPos var1) {
      InventoryInputHelpers.т(var1, 10);
      this.е = var1;
   }

   private BlockHitResult Ф(BlockPos var1) {
      VoxelShape var2 = MC.level.getBlockState(var1).getShape(MC.level, var1);
      if (var2.isEmpty()) {
         return null;
      } else {
         Vec3 var3 = new Vec3((double)var1.getX() + 0.5, (double)var1.getY() + var2.bounds().maxY - 0.001, (double)var1.getZ() + 0.5);
         if (MC.player.getEyePosition().distanceTo(var3) > MC.player.blockInteractionRange()) {
            return null;
         } else {
            BlockHitResult var4 = MC.level.clip(new ClipContext(MC.player.getEyePosition(), var3, Block.OUTLINE, Fluid.NONE, MC.player));
            return var4.getType() == Type.BLOCK && var4.getBlockPos().equals(var1) ? var4 : null;
         }
      }
   }

   private void 衣У() {
      this.Н7.clear();
      if (this.м != null && this.ь != null) {
         long var1 = ((long)Math.abs(this.м.getX() - this.ь.getX()) + 1L)
            * ((long)Math.abs(this.м.getY() - this.ь.getY()) + 2L)
            * ((long)Math.abs(this.м.getZ() - this.ь.getZ()) + 1L);
         if (var1 > 65536L) {
            ChatMessages.show(З西必);
         } else {
            BlockPos var3 = new BlockPos(
               Math.min(this.м.getX(), this.ь.getX()), Math.min(this.м.getY(), this.ь.getY()) - 1, Math.min(this.м.getZ(), this.ь.getZ())
            );
            BlockPos var4 = new BlockPos(Math.max(this.м.getX(), this.ь.getX()), Math.max(this.м.getY(), this.ь.getY()), Math.max(this.м.getZ(), this.ь.getZ()));

            for (BlockPos var6 : BlockPos.betweenClosed(var3, var4)) {
               this.Н7.add(var6.immutable());
            }
         }
      }
   }

   private Item method_41d__Item_14b9q8u() {
      String var1 = this.farmTargetsSetting.getSelectedOption().getName();

      return switch (var1) {
         case "Картошка" -> Items.POTATO;
         case "Морковь" -> Items.CARROT;
         case "Свекла" -> Items.BEETROOT_SEEDS;
         default -> Items.WHEAT_SEEDS;
      };
   }

   public String лю() {
      String var1 = this.farmTargetsSetting.getSelectedOption().getName();

      return switch (var1) {
         case "Картошка" -> З西щ;
         case "Морковь" -> З西7;
         case "Свекла" -> З西l;
         default -> З西о;
      };
   }

   private boolean тл(BlockPos var1) {
      AABB var2 = MC.player.getBoundingBox().move((double)var1.getX() + 0.5 - MC.player.getX(), 0.01, (double)var1.getZ() + 0.5 - MC.player.getZ());
      BlockPos var3 = BlockPos.containing((double)var1.getX() + 0.5, MC.player.getY() - 0.15, (double)var1.getZ() + 0.5);
      return MC.level.noCollision(MC.player, var2) && !MC.level.getBlockState(var3).getCollisionShape(MC.level, var3).isEmpty();
   }

   private boolean ь(ItemStack var1, int var2, int var3) {
      return AutoFarmMath.canMoveItem(this.тШ(var1), InventoryInputHelpers.method_38(var1), var2 == var3);
   }

   private void 衣ш() {
      if (MC.hitResult instanceof BlockHitResult var1) {
         BlockPos var4 = var1.getBlockPos().immutable();
         BlockState var3 = MC.level.getBlockState(var4);
         if (var3.is(Blocks.CHEST) || var3.is(Blocks.TRAPPED_CHEST)) {
            this.Еl.remove(var4);
            this.Нч.remove(var4);
            if (this.Нщ.contains(var4)) {
               this.Нщ.remove(var4);
               ChatMessages.show("Сундук удален: " + var4.toShortString());
            } else {
               this.Нщ.add(var4);
               ChatMessages.show("Сундук добавлен: " + var4.toShortString());
            }
         }
      }
   }

   public void р(BlockPos var1) {
      this.ь = var1;
      this.衣У();
   }

   private void ь(long var1, String... var3) {
      if (this.sendMessagesSetting.getValue() && System.currentTimeMillis() - this.必и > var1) {
         int var4 = var3.length == 1 ? 0 : ThreadLocalRandom.current().nextInt(var3.length);
         MC.getConnection().sendChat(var3[var4]);
         this.必и = System.currentTimeMillis();
      }
   }

   private void 衣3() {
      BlockPos var1 = new BlockPos(Math.floorDiv(this.м.getX() + this.ь.getX(), 2), MC.player.getBlockY(), Math.floorDiv(this.м.getZ() + this.ь.getZ(), 2));
      if (!this.тл(var1)) {
         final BlockPos targetPos = var1;
         var1 = this.Н7.stream().filter(this::тл).min(Comparator.comparingDouble(position -> position.distSqr(targetPos))).orElse(targetPos);
      }

      double var2 = (double)var1.getX() + 0.5 - MC.player.getX();
      double var4 = (double)var1.getZ() + 0.5 - MC.player.getZ();
      if (var2 * var2 + var4 * var4 > 0.16) {
         this.х(var1);
      } else {
         this.衣Х();
         this.лЛ = true;
      }
   }

   private void Н(BlockPos var1, int var2) {
      var2 = InventoryInputHelpers.ъ(this.method_41d__Item_14b9q8u());
      if (var2 >= 0) {
         InventoryInputHelpers.пТ(var2);
         InteractionResult var3 = MC.gameMode
            .useItemOn(
               MC.player, InteractionHand.MAIN_HAND, new BlockHitResult(Vec3.atCenterOf(var1.below()).add(0.0, 0.435, 0.0), Direction.UP, var1.below(), false)
            );
         MC.player.swing(InteractionHand.MAIN_HAND);
         this.АН = this.т衣 + 3;
         if (!var3.consumesAction()) {
            this.НЫ.put(var1.below(), this.т衣 + 20);
         }
      }
   }

   private void 衣А() {
      if (!MC.level.getBlockState(this.и).is(Blocks.CHEST) && !MC.level.getBlockState(this.и).is(Blocks.TRAPPED_CHEST)) {
         this.Нщ.remove(this.и);
         this.и = null;
      } else {
         BlockHitResult var1 = this.ь(MC.player.getEyePosition());
         if (var1 != null) {
            this.衣Х();
            InventoryInputHelpers.т(this.и, 10);
            if (this.т衣 >= this.тХ) {
               MC.gameMode.useItemOn(MC.player, InteractionHand.MAIN_HAND, var1);
               MC.player.swing(InteractionHand.MAIN_HAND);
               this.т1 = this.т衣;
               this.тХ = this.т衣 + 10;
            }
         } else {
            this.ь(2000L, ЗБИ);
            BlockPos var2 = MC.player.blockPosition();
            ArrayDeque var3 = new ArrayDeque();
            HashMap var4 = new HashMap();
            var3.add(var2);
            var4.put(var2, var2);
            BlockPos var5 = null;
            BlockPos var6 = var2;
            double var7 = var2.distSqr(this.и);

            while (!var3.isEmpty() && var4.size() < 700) {
               BlockPos var9 = (BlockPos)var3.remove();
               double var10 = var9.distSqr(this.и);
               if (var10 < var7) {
                  var6 = var9;
                  var7 = var10;
               }

               Vec3 var12 = new Vec3((double)var9.getX() + 0.5, MC.player.getEyeY(), (double)var9.getZ() + 0.5);
               if (this.ь(var12) != null) {
                  var5 = var9;
                  break;
               }

               for (Direction var16 : new Direction[]{Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST}) {
                  BlockPos var17 = var9.relative(var16);
                  if (!var4.containsKey(var17) && Math.abs(var17.getX() - var2.getX()) <= 12 && Math.abs(var17.getZ() - var2.getZ()) <= 12 && this.тл(var17)) {
                     var4.put(var17, var9);
                     var3.add(var17);
                  }
               }
            }

            if (var5 == null && var7 > 16.0 && !var6.equals(var2)) {
               var5 = var6;
            }

            if (var5 == null) {
               this.Нч.put(this.и, this.т衣 + 200);
               this.и = null;
               this.衣Х();
            } else {
               while (!((BlockPos)var4.get(var5)).equals(var2) && !var5.equals(var2)) {
                  var5 = (BlockPos)var4.get(var5);
               }

               this.х(var5);
            }
         }
      }
   }

   private void 衣ф() {
      this.АЕ = -1;
      InventoryInputHelpers.method_427__void(MC.options.keyShift);
      if (this.АЗ >= 0 && ItemStack.isSameItemSameComponents(MC.player.getInventory().getItem(this.АЗ), this.l)) {
         if (MC.player.containerMenu != MC.player.inventoryMenu) {
            MC.player.closeContainer();
         }

         MC.gameMode.handleContainerInput(MC.player.inventoryMenu.containerId, 45, this.АЗ, ContainerInput.SWAP, MC.player);
      }

      this.АЗ = -1;
      this.l = ItemStack.EMPTY;
   }

   public void Ь(BlockPos var1) {
      this.м = var1;
      this.衣У();
   }

   private boolean тШ(ItemStack var1) {
      return var1.is(Items.WHEAT)
         || var1.is(Items.WHEAT_SEEDS)
         || var1.is(Items.POTATO)
         || var1.is(Items.POISONOUS_POTATO)
         || var1.is(Items.CARROT)
         || var1.is(Items.BEETROOT)
         || var1.is(Items.BEETROOT_SEEDS);
   }
}
