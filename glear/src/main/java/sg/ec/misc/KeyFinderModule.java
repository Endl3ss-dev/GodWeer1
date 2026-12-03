package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.util.Mth;
import net.minecraft.util.StringUtil;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.vehicle.minecart.MinecartChest;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.SpawnerBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public class KeyFinderModule extends Module {
   private final SliderSetting searchRadiusSetting;
   private final BooleanSetting searchChestsSetting;
   private final BooleanSetting searchMinecartsSetting;
   private final BooleanSetting nearSpawnersOnlySetting;
   private final MultiToggleSetting blocksToBreakBehindSetting;
   private final MultiToggleSetting lootTypesSetting;
   private final BooleanSetting useEnderChestSetting;
   private final BooleanSetting discardTrashSetting;
   private final SliderSetting takeDelaySetting;
   private final SliderSetting openDelaySetting;
   private final SliderSetting walkingRadiusSetting;
   private final BooleanSetting teleportSetting;
   private final BooleanSetting chatStatusSetting;
   private final BooleanSetting autoHealSetting;
   private final SliderSetting healFoodThresholdSetting;
   private KeyFinderModule.SearchPhase field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj;
   private BlockPos field_432__BlockPos_8chxhf;
   private MinecartChest field_417__MinecartChest_10i3be8;
   private BlockPos ж;
   private BlockPos щ;
   private BlockPos field_37;
   private final ElapsedTimer т;
   private final ElapsedTimer А;
   private final ElapsedTimer г;
   private final ElapsedTimer Ж;
   private final ElapsedTimer Э;
   private final ElapsedTimer Й;
   private final ElapsedTimer Ф;
   private final ElapsedTimer Ю;
   private final Set<Long> к;
   private final Set<BlockPos> field_33;
   private final Set<Long> 衣;
   private final Set<Long> Х;
   private final Set<Long> field_31;
   private boolean хю;
   private boolean хм;
   private boolean хь;
   private boolean хи;
   private boolean хе;
   private boolean хМ;
   private volatile BlockPos l;
   private long аш;
   private int Дж;
   private long ац;
   private String фl;
   private int Дщ;
   private int Д7;
   private int Дl;
   private int До;
   private int ДЪ;
   private boolean хч;
   private boolean хп;
   private boolean хЫ;
   private long сЕ;
   private int Дй;
   private long сЗ;
   private long сН;
   private int ДЯ;
   private static final long сЩ = 150000000L;
   private static final int ДЦ = 0;
   private static final int Д4 = 0;
   private static final long са = 0L;
   private static final double аг = 0.0;
   private static final int Дя = 0;
   private static final int Д5 = 0;
   private static final long сс = 0L;
   private static final long сх = 0L;
   private static final String фо = null;
   private static final String фЪ = null;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<PacketSendEvent> packetSendEventListener;
   private static final String MODULE_NAME = new String("KeyFinder");
   private static final String MODULE_DESCRIPTION = new String("Автоматически ищет ключ-карты на ReallyWorld");
   private static final String ЗАO = new String("Радиус поиска");
   private static final String ЗАж = new String("Поиск сундуков");
   private static final float ЗАТ = 64.0F;
   private static final float ЗАЧ = 4.0F;
   private static final float ЗАв = 64.0F;
   private static final String ЗАщ = new String("Поиск вагонеток");
   private static final String ЗА7 = new String("Только рядом с спавнером");
   private static final String ЗАl = new String("Что ломать за собой");
   private static final String ЗАо = new String("Сундуки");
   private static final String ЗАЪ = new String("Вагонетки");
   private static final String ЗАй = new String("Что лутать");
   private static final String ЗАЯ = new String("Зачарованные яблоки");
   private static final String ЗАЦ = new String("Золотые яблоки");
   private static final String ЗА4 = new String("Ключ Карты");
   private static final String ЗАя = new String("Зачар книги");
   private static final String ЗА5 = new String("/ec");
   private static final String ЗАэ = new String("Выкидывать мусор");
   private static final String ЗА2 = new String("Задержка взятия");
   private static final String ЗАм = new String("Задержка открытия");
   private static final float ЗА6 = 120.0F;
   private static final float ЗА8 = 1000.0F;
   private static final float ЗАю = 10.0F;
   private static final String ЗАМ = new String("Радиус ходьба");
   private static final float ЗАь = 600.0F;
   private static final float ЗАи = 3000.0F;
   private static final float ЗАе = 50.0F;
   private static final String ЗА诶 = new String("Teleport");
   private static final float ЗАч = 256.0F;
   private static final float ЗАп = 16.0F;
   private static final float ЗАЫ = 256.0F;
   private static final String ЗАБ = new String("Статус в чате");
   private static final String ЗА西 = new String("Авто /heal");
   private static final String ЗАК = new String("Когда /heal(еда)");
   private static final String ЗАб = new String("Встроенный Baritone недоступен");
   private static final float ЗА弟 = 7.0F;
   private static final float ЗАО = 20.0F;
   private static final long ЗАВ = Long.MIN_VALUE;
   private static final long ЗАЬ = Long.MIN_VALUE;
   private static final long ЗАУ = Long.MIN_VALUE;
   private static final String ЗАС = new String("извините, но вы не можете");
   private static final String ЗАд = new String("не можете сломать блок");
   private static final String ЗАИ = new String("access denied, blacklisted 10 blocks around target");
   private static final String ЗА9 = new String("break denied, rerouting");
   private static final String ЗА衣 = new String("void teleport failed");
   private static final long ЗАк = Long.MIN_VALUE;
   private static final long ЗА3 = Long.MIN_VALUE;
   private static final String ЗА_ = new String("need /fly for teleport");
   private static final double ЗАХ = 0.5;
   private static final double ЗА1 = 0.5;
   private static final long ЗАн = 1500L;
   private static final String ЗАI = new String("teleport point failed 3 times, choosing another");
   private static final long ЗА0 = Long.MIN_VALUE;
   private static final long ЗАу = Long.MIN_VALUE;
   private static final String Зга = new String("explore teleport failed, choosing another point");
   private static final double ЗАы = 0.5;
   private static final double ЗАш = 0.5;
   private static final double ЗАц = 0.5;
   private static final double ЗгЕ = 0.5;
   private static final double ЗгЗ = 0.5;
   private static final double ЗгН = 0.5;
   private static final long ЗгЩ = Long.MIN_VALUE;
   private static final String Згс = new String("target too high for void teleport, skipping");
   private static final String Зг必 = new String("found chest minecart");
   private static final long Згх = 400L;
   private static final String ЗгП = new String("found chest");
   private static final String Згф = new String("target lost");
   private static final String Згл = new String("opening target");
   private static final String ЗгГ = new String("dumping junk for loot");
   private static final long ЗгД = 3000L;
   private static final long ЗгШ = Long.MIN_VALUE;
   private static final long ЗгР = 500L;
   private static final long Згз = 1200L;
   private static final long Згр = Long.MIN_VALUE;
   private static final String Згт = new String("taking key card");
   private static final String ЗгА = new String("taking extra loot");
   private static final String Згг = new String("ec f");
   private static final String ЗгЖ = new String("opening /ec");
   private static final String ЗгЮ = new String("depositing farmed loot to /ec");
   private static final long ЗгЭ = 5000L;
   private static final long ЗгЙ = 5000L;
   private static final long ЗгФ = 30000L;
   private static final String Згъ = new String("stored farmed loot in /ec");
   private static final String ЗгЛ = new String("could not store farmed loot in /ec");
   private static final String ЗгO = new String("Сундуки");
   private static final String ЗгТ = new String("breaking chest");
   private static final String ЗгЧ = new String("Вагонетки");
   private static final String Згж = new String("breaking chest minecart");
   private static final long Згв = 6000L;
   private static final String Згщ = new String("resyncing tool slot");
   private static final String Зго = new String("found chest minecart while exploring");
   private static final long Зг7 = 50L;
   private static final long Згl = 250L;
   private static final String ЗгЪ = new String("found chest while exploring");
   private static final String Зг2 = new String("Ключ-Карта");
   private static final long Згй = 10000L;
   private static final double ЗгЯ = Double.MAX_VALUE;
   private static final float ЗгЦ = 16.0F;
   private static final double Зг4 = 81.0;
   private static final double Згя = 6.25;
   private static final double Зг5 = 0.1;
   private static final long Згэ = 150000000L;
   private static final String Зг6 = new String("Ключ Карты");
   private static final String Зг8 = new String("Зачарованные яблоки");
   private static final String Згю = new String("Золотые яблоки");
   private static final String Згм = new String("Зачар книги");
   private static final String ЗгС = new String("teleport target unavailable, skipping");
   private static final double Згь = Double.MAX_VALUE;
   private static final double Зги = Double.MAX_VALUE;
   private static final double Зге = 0.5;
   private static final double ЗгМ = 0.5;
   private static final double Згч = 1000.0;
   private static final double Згп = 6.25;
   private static final double ЗгЫ = 0.5;
   private static final double Зг诶 = 0.5;
   private static final double ЗгБ = 0.5;
   private static final double Зг西 = 0.5;
   private static final double ЗгК = Double.MAX_VALUE;
   private static final double Зг弟 = 1000.0;
   private static final long ЗгО = 1500L;
   private static final long ЗгВ = Long.MIN_VALUE;
   private static final long ЗгЬ = Long.MIN_VALUE;
   private static final long ЗгУ = Long.MIN_VALUE;
   private static final long Згб = Long.MIN_VALUE;
   private static final String Згк = new String("heal");
   private static final long Згд = Long.MIN_VALUE;
   private static final long ЗгИ = 500L;
   private static final long Зг9 = 5000L;
   private static final String Зг3 = new String("low hunger, sent /heal");
   private static final Set<Item> н = Set.of(
      Items.COBBLESTONE,
      Items.COBBLED_DEEPSLATE,
      Items.MOSSY_COBBLESTONE,
      Items.STONE,
      Items.GRANITE,
      Items.POLISHED_GRANITE,
      Items.DIORITE,
      Items.POLISHED_DIORITE,
      Items.ANDESITE,
      Items.POLISHED_ANDESITE,
      Items.DEEPSLATE,
      Items.TUFF,
      Items.CALCITE,
      Items.DIRT,
      Items.COARSE_DIRT,
      Items.ROOTED_DIRT,
      Items.GRAVEL,
      Items.SAND,
      Items.RED_SAND,
      Items.NETHERRACK,
      Items.BASALT,
      Items.BLACKSTONE,
      Items.END_STONE
   );
   private static final float Зг衣 = 90.0F;
   private static final float ЗгХ = -90.0F;
   private static final float Зг1 = 90.0F;
   private static final long Згн = 4294967295L;
   private static final long Зг_ = 4294967295L;
   private static final double Зг0 = 0.5;
   private static final double Згу = 0.5;
   private static final long ЗгI = Long.MIN_VALUE;

   private boolean МЮ() {
      this.field_432__BlockPos_8chxhf = null;
      this.field_417__MinecartChest_10i3be8 = null;
      double var1 = Double.MAX_VALUE;
      double sx = this.teleportSetting.getValue() && ReallyWorldRouteController.method_415__tavcCdpXsDG21BjI_1m0enz9().method_37_440()
         ? ReallyWorldRouteController.method_415__tavcCdpXsDG21BjI_1m0enz9().method_42b__double()
         : MC.player.getY();
      Vec3 sxx = new Vec3(MC.player.getX(), sx, MC.player.getZ());
      if (this.searchMinecartsSetting.getValue()) {
         double sxxx = (double)(this.searchRadiusSetting.getValue() + 16.0F);
         double sxxxx = sxxx * sxxx;

         for (Entity sxxxxx : MC.level.entitiesForRendering()) {
            if (sxxxxx instanceof MinecartChest) {
               MinecartChest sxxxxxx = (MinecartChest)sxxxxx;
               double sxxxxxxx = sxx.distanceToSqr(sxxxxx.position());
               if (!(sxxxxxxx > sxxxx)) {
                  BlockPos sxxxxxxxx = sxxxxxx.blockPosition();
                  if (!this.к.contains(sxxxxxxxx.asLong()) && !this.у(sxxxxxxxx) && sxxxxxxx < var1) {
                     var1 = sxxxxxxx;
                     this.field_417__MinecartChest_10i3be8 = sxxxxxx;
                     this.field_432__BlockPos_8chxhf = null;
                  }
               }
            }
         }
      }

      if (this.searchChestsSetting.getValue()) {
         int sxxx = this.searchRadiusSetting.getValue().intValue() + 16;
         BlockPos sxxxx = BlockPos.containing(sxx);
         List<BlockPos> sxxxxxx = new ArrayList<>();
         List sxxxxxxx = new ArrayList();
         this.Щ(sxxxx, sxxx, this.nearSpawnersOnlySetting.getValue(), sxxxxxx, sxxxxxxx);
         double sxxxxxxxx = 81.0;

         for (BlockPos sxxxxxxxxx : sxxxxxx) {
            if (!this.к.contains(sxxxxxxxxx.asLong())
               && !this.у(sxxxxxxxxx)
               && (!this.nearSpawnersOnlySetting.getValue() || this.Щ(sxxxxxxxxx, sxxxxxxx, sxxxxxxxx))) {
               double sxxxxxxxxxx = sxx.distanceToSqr(Vec3.atCenterOf(sxxxxxxxxx));
               if (sxxxxxxxxxx < var1) {
                  var1 = sxxxxxxxxxx;
                  this.field_432__BlockPos_8chxhf = sxxxxxxxxx;
                  this.field_417__MinecartChest_10i3be8 = null;
               }
            }
         }
      }

      return this.field_432__BlockPos_8chxhf != null || this.field_417__MinecartChest_10i3be8 != null;
   }

   private boolean К(BlockPos var1) {
      BlockState var2 = MC.level.getBlockState(var1);
      BlockState var3 = MC.level.getBlockState(var1.above());
      BlockState var4 = MC.level.getBlockState(var1.below());
      return var2.getCollisionShape(MC.level, var1).isEmpty()
         && var3.getCollisionShape(MC.level, var1.above()).isEmpty()
         && var2.getFluidState().isEmpty()
         && var3.getFluidState().isEmpty()
         && !var4.getCollisionShape(MC.level, var1.below()).isEmpty();
   }

   private void О(BlockPos var1) {
      this.Щ(var1, this.Щ(var1, 1));
   }

   private void аД() {
      this.Д7 = 0;
      this.Дl = 0;
      this.До = -1;
      this.ДЪ = 0;
      this.хч = false;
   }

   private boolean method_5f(ItemStack var1) {
      return this.lootTypesSetting.isSelected(Зг6) && this.method_32__boolean(var1)
         || this.lootTypesSetting.isSelected(Зг8) && var1.is(Items.ENCHANTED_GOLDEN_APPLE)
         || this.lootTypesSetting.isSelected(Згю) && var1.is(Items.GOLDEN_APPLE)
         || this.lootTypesSetting.isSelected(Згм) && var1.is(Items.ENCHANTED_BOOK);
   }

   private Vec3 method_31(BlockPos var1) {
      return new Vec3((double)var1.getX() + 0.5, (double)((float)var1.getY() + MC.player.getEyeHeight(Pose.STANDING)), (double)var1.getZ() + 0.5);
   }

   private void ащ() {
      this.ац = Long.MIN_VALUE;
      this.field_37 = null;
      this.фl = null;
      this.Дщ = 0;
      this.аБ();
      if (this.МЖ()) {
         EmbeddedBaritoneAdapter.жН();
         EmbeddedBaritoneAdapter.жИ();
         this.Э.reset();
      }
   }

   private void Щ(BlockPos var1, BlockPos var2) {
      if (this.teleportSetting.getValue()) {
         this.аБ();
         this.ац = var1.asLong();
         this.field_37 = var2;
         this.Дй = 0;
      } else if (this.МЖ() && this.Щ("goto " + var2.getX() + " " + var2.getY() + " " + var2.getZ(), true)) {
         this.ац = var1.asLong();
         this.field_37 = var2;
      }
   }

   private void а0() {
      this.аБ();
      if (this.т.elapsedAndReset(400L, true)) {
         if (this.МЮ()) {
            this.а3();
            this.ЩЩ(this.field_417__MinecartChest_10i3be8 != null ? Зг必 : ЗгП);
            this.Ж.reset();
            this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj = KeyFinderModule.SearchPhase.GOTO;
         } else {
            this.а6();
            this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj = KeyFinderModule.SearchPhase.EXPLORE;
         }
      }
   }

   private void 必(BlockPos var1, boolean var2) {
      ReallyWorldRouteController var3 = ReallyWorldRouteController.method_415__tavcCdpXsDG21BjI_1m0enz9();
      if (var1 != null && MC.player != null && MC.level != null && (!var3.method_37_438() || var3.method_37_440()) && this.teleportSetting.getValue()) {
         if (var2) {
            if (!this.Т(var1)) {
               this.щ = null;
               return;
            }
         } else if (!this.Мэ() || !this.А(var1)) {
            return;
         }

         if (var2 && var3.method_37_440()) {
            var3.г((double)var1.getX() + 0.5, (double)var1.getZ() + 0.5);
         } else if (var3.method_37_440() || this.Ю.hasElapsed(1500L)) {
            if (!MC.player.getAbilities().mayfly) {
               this.ЩЩ(ЗА_);
               this.Ю.reset();
            } else {
               if (!var2) {
                  long var4 = var1.asLong();
                  if (var4 == this.сН) {
                     this.ДЯ++;
                  } else {
                     this.сН = var4;
                     this.ДЯ = 1;
                  }

                  if (this.ДЯ > 3) {
                     this.field_31.add(var4);
                     this.field_37 = null;
                     this.ац = Long.MIN_VALUE;
                     this.сН = Long.MIN_VALUE;
                     this.ДЯ = 0;
                     this.ЩЩ(ЗАI);
                     return;
                  }
               }

               this.аБ();
               var3.ЖЖ();
               boolean var6;
               if (var2) {
                  var6 = var3.Е(MC.player, MC.level, (double)var1.getX() + 0.5, (double)var1.getZ() + 0.5);
               } else if (var3.method_37_440()) {
                  var6 = var3.г(MC.player, MC.level, (double)var1.getX() + 0.5, (double)var1.getY(), (double)var1.getZ() + 0.5);
               } else {
                  var6 = var3.п(MC.player, MC.level, (double)var1.getX() + 0.5, (double)var1.getY(), (double)var1.getZ() + 0.5);
               }

               if (!var6) {
                  var3.ЖЖ();
                  this.Ю.reset();
                  if (var2) {
                     this.щ = null;
                     this.field_37 = null;
                     this.ац = Long.MIN_VALUE;
                     this.ЩЩ(Зга);
                  } else {
                     this.ЩЩ(Згс);
                     this.ау();
                     this.аЧ();
                     this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj = KeyFinderModule.SearchPhase.SEARCH;
                  }
               }
            }
         }
      }
   }

   private void аг() {
      long var1;
      if (this.field_432__BlockPos_8chxhf != null) {
         var1 = this.field_432__BlockPos_8chxhf.asLong();
      } else if (this.field_417__MinecartChest_10i3be8 != null) {
         var1 = this.field_417__MinecartChest_10i3be8.blockPosition().asLong();
      } else {
         var1 = Long.MIN_VALUE;
      }

      if (var1 != this.сЗ) {
         this.аА();
         this.сЗ = var1;
      }
   }

   private boolean Р(BlockPos var1) {
      BlockState var2 = MC.level.getBlockState(var1);
      BlockState var3 = MC.level.getBlockState(var1.above());
      BlockState var4 = MC.level.getBlockState(var1.below());
      double var5 = (double)var1.getX() + 0.5;
      double var7 = (double)var1.getZ() + 0.5;
      Vec3 var9 = new Vec3(var5, (double)var1.getY(), var7);
      return var2.getFluidState().isEmpty()
         && var3.getFluidState().isEmpty()
         && !var4.getCollisionShape(MC.level, var1.below()).isEmpty()
         && MC.level.noCollision(MC.player, MC.player.getDimensions(Pose.STANDING).makeBoundingBox(var9));
   }

   private void а诶() {
      if (MC.player != null && MC.getConnection() != null) {
         this.аБ();
         MC.gameMode.stopDestroyBlock();
         if (this.ДЪ > 0) {
            this.ДЪ--;
         } else {
            this.вп(this.До);
            this.хч = false;
            this.ДЪ = 0;
            this.Д7 = 0;
            this.Дl = 0;
         }
      } else {
         this.аД();
      }
   }

   private boolean А(BlockPos var1) {
      if (var1 == null || this.field_31.contains(var1.asLong()) || !this.Р(var1)) {
         return false;
      } else if (this.field_432__BlockPos_8chxhf != null && var1.below().equals(this.field_432__BlockPos_8chxhf)) {
         return false;
      } else {
         Vec3 var2 = this.method_30__Vec3_1tpvibv();
         if (var2 == null) {
            return false;
         } else {
            Vec3 var3 = this.method_31(var1);
            return var3.distanceToSqr(var2) <= 6.25 && this.П(var3, var2);
         }
      }
   }

   private boolean Мэ() {
      return this.field_417__MinecartChest_10i3be8 != null
         ? this.field_417__MinecartChest_10i3be8.isAlive()
         : this.field_432__BlockPos_8chxhf != null && MC.level.getBlockState(this.field_432__BlockPos_8chxhf).getBlock() instanceof ChestBlock;
   }

   private boolean Щ(AbstractContainerMenu var1, int var2, ItemStack var3) {
      for (int var4 = var2; var4 < var1.slots.size(); var4++) {
         ItemStack var5 = ((Slot)var1.slots.get(var4)).getItem();
         if (var5.isEmpty()) {
            return true;
         }

         if (ItemStack.isSameItemSameComponents(var5, var3) && var5.getCount() < var5.getMaxStackSize()) {
            return true;
         }
      }

      return false;
   }

   private long method_33__long() {
      return Math.max(0L, this.takeDelaySetting.getValue().longValue());
   }

   private BlockHitResult Щ(Vec3 var1, Vec3 var2) {
      return MC.level.clip(new ClipContext(var1, var2, Block.COLLIDER, Fluid.NONE, MC.player));
   }

   private void вК(PlayerTickEvent var1) {
      this.аО();
      ReallyWorldRouteController.method_415__tavcCdpXsDG21BjI_1m0enz9().Жм();
      this.аю();
      if (ReallyWorldRouteController.method_415__tavcCdpXsDG21BjI_1m0enz9().method_37_438()) {
         if (this.teleportSetting.getValue() && ReallyWorldRouteController.method_415__tavcCdpXsDG21BjI_1m0enz9().method_37_440()) {
            switch (this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj) {
               case SEARCH:
                  this.а0();
                  break;
               case GOTO:
                  this.аж();
                  break;
               case EXPLORE:
                  this.аф();
            }
         }
      } else {
         BlockPos var2 = this.l;
         if (var2 != null) {
            this.l = null;
            this.field_33.add(var2);
            this.ЩЩ(ЗАИ);
            this.аЧ();
            this.ащ();
            this.аБ();
            this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj = KeyFinderModule.SearchPhase.SEARCH;
         } else if (!this.Мо()) {
            if (this.хМ) {
               this.хМ = false;
               this.ЩЩ(ЗА9);
               this.ау();
               this.аЧ();
               this.ащ();
               if (MC.gameMode != null) {
                  MC.gameMode.stopDestroyBlock();
               }

               this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj = KeyFinderModule.SearchPhase.SEARCH;
            } else {
               this.ак();
               if (!this.Ма()) {
                  if (this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj != KeyFinderModule.SearchPhase.EC_OPEN
                     && this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj != KeyFinderModule.SearchPhase.EC_STORE) {
                     this.аФ();
                  }

                  switch (this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj) {
                     case SEARCH:
                        this.а0();
                        break;
                     case GOTO:
                        this.аж();
                        break;
                     case OPEN:
                        this.аЖ();
                        break;
                     case LOOT:
                        this.ап();
                        break;
                     case EC_OPEN:
                        this.аХ();
                        break;
                     case EC_STORE:
                        this.аЛ();
                        break;
                     case BREAK:
                        this.аь();
                        break;
                     case BREAK_CART:
                        this.ач();
                        break;
                     case EXPLORE:
                        this.аф();
                  }
               }
            }
         }
      }
   }

   private void аЭ() {
      this.хи = false;
   }

   private boolean method_32__boolean(ItemStack var1) {
      String var2 = Зг2;
      if (var2 != null && !var2.trim().isEmpty()) {
         String var3 = var1.getHoverName().getString();
         String var4 = StringUtil.stripColor(var3);
         if (var4 == null) {
            var4 = var3;
         }

         return var4.toLowerCase(Locale.ROOT).contains(var2.trim().toLowerCase(Locale.ROOT));
      } else {
         return false;
      }
   }

   private void а3() {
      if (this.field_417__MinecartChest_10i3be8 != null) {
         this.I(this.field_417__MinecartChest_10i3be8.blockPosition(), 1);
      } else if (this.field_432__BlockPos_8chxhf != null) {
         this.О(this.field_432__BlockPos_8chxhf);
      }
   }

   private boolean Щ(BlockPos var1, List<BlockPos> var2, double var3) {
      for (BlockPos var6 : var2) {
         if (var1.distSqr(var6) <= var3) {
            return true;
         }
      }

      return false;
   }

   private void аР() {
      this.Дй++;
      if (this.Дй >= 100) {
         this.Дй = 0;
         this.ЩЩ(ЗгС);
         this.ау();
         this.аЧ();
         this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj = KeyFinderModule.SearchPhase.SEARCH;
      }
   }

   private BlockPos Щ(BlockPos var1, int var2, int var3) {
      return this.Щ(var1, var2, var3, false);
   }

   private void аО() {
      boolean var1 = this.teleportSetting.getValue();
      if (var1 != this.хп) {
         this.хп = var1;
         ReallyWorldRouteController.method_415__tavcCdpXsDG21BjI_1m0enz9().Ж弟();
         this.фl = null;
         this.Дщ = 0;
         this.ац = Long.MIN_VALUE;
         this.field_37 = null;
         this.хЫ = false;
         this.сЕ = 0L;
         this.Дй = 0;
         this.аА();
         this.аБ();
         if (var1 && this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj == KeyFinderModule.SearchPhase.EXPLORE) {
            this.щ = null;
            this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj = KeyFinderModule.SearchPhase.SEARCH;
         }

         if (var1 && this.Мп()) {
            EmbeddedBaritoneAdapter.жН();
            EmbeddedBaritoneAdapter.жИ();
         }

         if (!var1) {
            if (this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj != KeyFinderModule.SearchPhase.GOTO
               || this.field_417__MinecartChest_10i3be8 == null && this.field_432__BlockPos_8chxhf == null) {
               if (this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj == KeyFinderModule.SearchPhase.EXPLORE && this.щ != null) {
                  this.ах();
               }
            } else {
               this.а3();
            }
         }
      }
   }

   private void к(Vec3 var1) {
      Vec3 var2 = MC.player.getEyePosition();
      Vec3 var3 = var1.subtract(var2);
      double var4 = Math.sqrt(var3.x * var3.x + var3.z * var3.z);
      float var6 = (float)Math.toDegrees(Math.atan2(var3.z, var3.x)) - 90.0F;
      float var7 = (float)(-Math.toDegrees(Math.atan2(var3.y, var4)));
      MC.player.setYRot(Mth.wrapDegrees(var6));
      MC.player.setXRot(Mth.clamp(var7, -90.0F, 90.0F));
   }

   private void аю() {
      ReallyWorldRouteController var1 = ReallyWorldRouteController.method_415__tavcCdpXsDG21BjI_1m0enz9();
      switch (var1.method_415__tavcCdpXsDG21BjI_QMKTbT4cVnNkmOQt_1aentmn()) {
         case ARRIVED:
            var1.ЖЖ();
            this.хЫ = true;
            this.сЕ = System.nanoTime();
            this.Ю.reset();
            break;
         case FAILED:
            var1.ЖЖ();
            this.Ю.reset();
            if (this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj == KeyFinderModule.SearchPhase.EXPLORE) {
               this.щ = null;
               this.field_37 = null;
               this.ац = Long.MIN_VALUE;
            }

            this.ЩЩ(ЗА衣);
      }
   }

   private void вЛ(boolean var1) {
      this.ЩЩ(var1 ? Згъ : ЗгЛ);
      this.Ф.reset();
      this.аЧ();
      this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj = KeyFinderModule.SearchPhase.SEARCH;
   }

   private boolean МЖ() {
      return !this.teleportSetting.getValue() && this.Мп();
   }

   private void а6() {
      if (!this.teleportSetting.getValue() || ReallyWorldRouteController.method_415__tavcCdpXsDG21BjI_1m0enz9().method_37_440() || this.Ю.hasElapsed(1500L)) {
         int var1 = Math.max(1, this.walkingRadiusSetting.getValue().intValue());
         int var2 = Mth.floor(MC.player.getX());
         int var3 = Mth.floor(MC.player.getY());
         int var4 = Mth.floor(MC.player.getZ());
         if (this.teleportSetting.getValue()) {
            double var7 = ReallyWorldRouteController.method_415__tavcCdpXsDG21BjI_1m0enz9().method_37_440()
               ? ReallyWorldRouteController.method_415__tavcCdpXsDG21BjI_1m0enz9().method_42b__double()
               : MC.player.getY();
            this.щ = this.Щ(var2, Mth.ceil(var7), var4, var1);
            this.field_37 = this.щ;
            this.ац = this.щ == null ? Long.MIN_VALUE : this.щ.asLong();
            if (this.щ != null) {
               this.Х.add(this.必(this.щ));
            }
         } else {
            BlockPos var5 = this.Щ(var2, var3, var4, var1, 80, 8, 6);
            if (var5 == null) {
               var5 = this.Щ(var2, var3, var4, var1 * 2, 120, 10, 6);
            }

            if (var5 == null) {
               var5 = this.Щ(new BlockPos(var2 + var1, var3, var4), 10, 6, false);
            }

            if (var5 == null) {
               var5 = new BlockPos(var2 + var1, var3, var4);
            }

            this.щ = var5;
            this.ах();
            this.Х.add(this.必(this.щ));
         }
      }
   }

   @Override
   public void onEnable() {
      super.onEnable();
      if (!this.teleportSetting.getValue() && !this.Мп()) {
         this.ЩЩ(ЗАб);
      }

      this.а衣();
   }

   private boolean method_36(BlockPos var1) {
      if (var1 == null) {
         return false;
      } else {
         return this.field_432__BlockPos_8chxhf != null
            ? this.field_432__BlockPos_8chxhf.equals(var1)
            : this.field_417__MinecartChest_10i3be8 != null && this.field_417__MinecartChest_10i3be8.blockPosition().equals(var1);
      }
   }

   private void Щ(BlockPos var1, int var2, boolean var3, List<BlockPos> var4, List<BlockPos> var5) {
      int var6 = var1.getX() - var2;
      int var7 = var1.getX() + var2;
      int var8 = var1.getZ() - var2;
      int var9 = var1.getZ() + var2;
      int var10 = Math.max(MC.level.getMinY(), var1.getY() - var2);
      int var11 = Math.min(MC.level.getMaxY(), var1.getY() + var2);
      int var12 = var6 >> 4;
      int var13 = var7 >> 4;
      int var14 = var8 >> 4;
      int var15 = var9 >> 4;

      for (int var16 = var12; var16 <= var13; var16++) {
         for (int var17 = var14; var17 <= var15; var17++) {
            if (MC.level.hasChunk(var16, var17)) {
               LevelChunk var18 = (LevelChunk)MC.level.getChunk(var16, var17, ChunkStatus.FULL, false);
               if (var18 != null) {
                  int var19 = var16 << 4;
                  int var20 = var17 << 4;
                  LevelChunkSection[] var21 = var18.getSections();

                  for (int var22 = 0; var22 < var21.length; var22++) {
                     LevelChunkSection var23 = var21[var22];
                     if (var23 != null && !var23.hasOnlyAir()) {
                        int var24 = MC.level.getSectionYFromSectionIndex(var22) << 4;
                        if (var24 <= var11 && var24 + 15 >= var10) {
                           for (int var25 = 0; var25 < 16; var25++) {
                              int var26 = var24 + var25;
                              if (var26 >= var10 && var26 <= var11) {
                                 for (int var27 = 0; var27 < 16; var27++) {
                                    int var28 = var19 + var27;
                                    if (var28 >= var6 && var28 <= var7) {
                                       for (int var29 = 0; var29 < 16; var29++) {
                                          int var30 = var20 + var29;
                                          if (var30 >= var8 && var30 <= var9) {
                                             BlockState var31 = var23.getBlockState(var27, var25, var29);
                                             net.minecraft.world.level.block.Block var32 = var31.getBlock();
                                             if (var32 instanceof ChestBlock) {
                                                var4.add(new BlockPos(var28, var26, var30));
                                             } else if (var3 && var32 instanceof SpawnerBlock) {
                                                var5.add(new BlockPos(var28, var26, var30));
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private BlockPos Щ(BlockPos var1, int var2) {
      if (this.teleportSetting.getValue() && this.method_36(var1)) {
         BlockPos var3 = this.method_415__BlockPos_8chxhf();
         if (var3 != null) {
            return var3;
         }
      }

      BlockPos var13 = null;
      double var4 = Double.MAX_VALUE;
      int var6 = Math.max(1, var2);

      for (int var7 = -1; var7 <= 1; var7++) {
         for (int var8 = -var6; var8 <= var6; var8++) {
            for (int var9 = -var6; var9 <= var6; var9++) {
               if (var8 != 0 || var7 != 0 || var9 != 0) {
                  BlockPos var10 = var1.offset(var8, var7, var9);
                  if (this.К(var10)) {
                     double var11 = MC.player.distanceToSqr(Vec3.atCenterOf(var10));
                     if (var11 < var4) {
                        var4 = var11;
                        var13 = var10;
                     }
                  }
               }
            }
         }
      }

      if (var13 != null) {
         return var13;
      } else {
         BlockPos var14 = this.Щ(var1, Math.max(4, var2 + 3), 4);
         return var14 != null ? var14 : var1;
      }
   }

   private Vec3 method_30__Vec3_1tpvibv() {
      if (this.field_417__MinecartChest_10i3be8 != null) {
         return this.field_417__MinecartChest_10i3be8.getBoundingBox().getCenter();
      } else {
         return this.field_432__BlockPos_8chxhf != null ? Vec3.atCenterOf(this.field_432__BlockPos_8chxhf) : null;
      }
   }

   private boolean Мо() {
      if (this.фl == null) {
         return false;
      } else {
         this.аБ();
         MC.options.keyLeft.setDown(false);
         MC.options.keyRight.setDown(false);
         MC.options.keyDown.setDown(false);
         if (MC.gameMode != null) {
            MC.gameMode.stopDestroyBlock();
         }

         if (this.Дщ > 0) {
            this.Дщ--;
            return true;
         } else {
            String var1 = this.фl;
            this.фl = null;
            if (this.МЖ() && !EmbeddedBaritoneAdapter.оК(var1)) {
               this.ЩЩ("Не удалось выполнить команду встроенного Baritone: " + var1);
            }

            this.Э.reset();
            return true;
         }
      }
   }

   private void аф() {
      this.ат();
      if (this.т.elapsedAndReset(250L, true) && this.МЮ()) {
         this.ащ();
         this.аБ();
         this.а3();
         this.ЩЩ(this.field_417__MinecartChest_10i3be8 != null ? Зго : ЗгЪ);
         this.Ж.reset();
         this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj = KeyFinderModule.SearchPhase.GOTO;
      } else if (this.щ != null
         && !this.Щ(this.щ, 1.0)
         && (!this.teleportSetting.getValue() || !ReallyWorldRouteController.method_415__tavcCdpXsDG21BjI_1m0enz9().method_37_430())) {
         if (this.teleportSetting.getValue()) {
            this.必(this.щ, true);
         } else if (this.Ж.hasElapsed(10000L)) {
            this.ах();
         }
      } else {
         this.а6();
      }
   }

   private void аЧ() {
      this.field_432__BlockPos_8chxhf = null;
      this.field_417__MinecartChest_10i3be8 = null;
      this.ж = null;
      this.хю = false;
      this.хм = false;
      this.хь = false;
      this.аЭ();
      this.Дж = 0;
      this.field_37 = null;
      this.аА();
   }

   private void аБ() {
      MC.options.keyUp.setDown(false);
      MC.options.keyDown.setDown(false);
      MC.options.keyLeft.setDown(false);
      MC.options.keyRight.setDown(false);
      MC.options.keySprint.setDown(false);
      MC.options.keyJump.setDown(false);
   }

   private void Ц(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundPlayerPositionPacket
         && this.teleportSetting.getValue()
         && ReallyWorldRouteController.method_415__tavcCdpXsDG21BjI_1m0enz9().method_37_438()) {
         ReallyWorldRouteController.method_415__tavcCdpXsDG21BjI_1m0enz9().ЖД();
      }

      if (var1.getPacket() instanceof ClientboundSystemChatPacket var2) {
         String var5 = var2.content().getString().toLowerCase(Locale.ROOT);
         if (var5.contains(ЗАС) && this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj == KeyFinderModule.SearchPhase.OPEN && this.хю) {
            BlockPos var4 = this.field_417__MinecartChest_10i3be8 != null
               ? this.field_417__MinecartChest_10i3be8.blockPosition()
               : this.field_432__BlockPos_8chxhf;
            if (var4 != null) {
               this.l = var4.immutable();
            }

            return;
         }

         if (var5.contains(ЗАд)) {
            this.хМ = true;
         }
      }
   }

   private boolean МИ() {
      Vec3 var1 = this.method_30__Vec3_1tpvibv();
      if (var1 == null) {
         return false;
      } else {
         Vec3 var2 = MC.player.getEyePosition();
         return var2.distanceToSqr(var1) > 6.25 ? false : this.П(var2, var1);
      }
   }

   private void а衣() {
      this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj = KeyFinderModule.SearchPhase.SEARCH;
      this.аЧ();
      this.к.clear();
      this.field_33.clear();
      this.l = null;
      this.衣.clear();
      this.Х.clear();
      this.щ = null;
      this.field_37 = null;
      this.ац = Long.MIN_VALUE;
      this.хМ = false;
      this.аш = 0L;
      this.Дж = 0;
      this.т.reset();
      this.А.reset();
      this.г.reset();
      this.Ж.reset();
      this.Э.reset();
      this.Й.reset();
      this.Ф.reset();
      this.Ю.reset();
      this.хе = false;
      this.фl = null;
      this.Дщ = 0;
      this.хп = false;
      this.хЫ = false;
      this.сЕ = 0L;
      this.Дй = 0;
      this.аД();
   }

   public KeyFinderModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.searchRadiusSetting = new SliderSetting(ЗАO, 64.0F, 4.0F, 64.0F).withStep(1.0F);
      this.searchChestsSetting = new BooleanSetting(ЗАж, true);
      this.searchMinecartsSetting = new BooleanSetting(ЗАщ, true);
      this.nearSpawnersOnlySetting = new BooleanSetting(ЗА7, true);
      this.blocksToBreakBehindSetting = new MultiToggleSetting(ЗАl, new SettingOption(ЗАо, false), new SettingOption(ЗАЪ, false));
      this.lootTypesSetting = new MultiToggleSetting(
         ЗАй, new SettingOption(ЗАЯ, true), new SettingOption(ЗАЦ, true), new SettingOption(ЗА4, true), new SettingOption(ЗАя, true)
      );
      this.useEnderChestSetting = new BooleanSetting(ЗА5, false);
      this.discardTrashSetting = new BooleanSetting(ЗАэ, true);
      this.takeDelaySetting = new SliderSetting(ЗА2, 120.0F, 0.0F, 1000.0F).withStep(10.0F);
      this.openDelaySetting = new SliderSetting(ЗАм, 600.0F, 0.0F, 3000.0F).withStep(50.0F);
      this.walkingRadiusSetting = new SliderSetting(ЗАМ, 256.0F, 16.0F, 256.0F).withStep(1.0F);
      this.teleportSetting = new BooleanSetting(ЗА诶, false);
      this.chatStatusSetting = new BooleanSetting(ЗАБ, false);
      this.autoHealSetting = new BooleanSetting(ЗА西, false);
      this.healFoodThresholdSetting = new SliderSetting(ЗАК, 7.0F, 0.0F, 20.0F).withStep(1.0F).visibleWhen(this.autoHealSetting::getValue);
      this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj = KeyFinderModule.SearchPhase.SEARCH;
      this.т = new ElapsedTimer();
      this.А = new ElapsedTimer();
      this.г = new ElapsedTimer();
      this.Ж = new ElapsedTimer();
      this.Э = new ElapsedTimer();
      this.Й = new ElapsedTimer();
      this.Ф = new ElapsedTimer();
      this.Ю = new ElapsedTimer();
      this.к = new HashSet<>();
      this.field_33 = new HashSet<>();
      this.衣 = new HashSet<>();
      this.Х = new HashSet<>();
      this.field_31 = new HashSet<>();
      this.ац = Long.MIN_VALUE;
      this.До = -1;
      this.сЗ = Long.MIN_VALUE;
      this.сН = Long.MIN_VALUE;
      this.packetReceiveEventListener = this::Ц;
      this.playerTickEventListener = this::вК;
      this.packetSendEventListener = var0 -> {
         if (ReallyWorldRouteController.method_415__tavcCdpXsDG21BjI_1m0enz9().O(var0.getPacket())) {
            var0.setCancelled(true);
         }
      };
      this.addSettings(
         new Setting[]{
            this.searchRadiusSetting,
            this.searchChestsSetting,
            this.searchMinecartsSetting,
            this.nearSpawnersOnlySetting,
            this.blocksToBreakBehindSetting,
            this.lootTypesSetting,
            this.useEnderChestSetting,
            this.discardTrashSetting,
            this.takeDelaySetting,
            this.openDelaySetting,
            this.walkingRadiusSetting,
            this.teleportSetting,
            this.chatStatusSetting,
            this.autoHealSetting,
            this.healFoodThresholdSetting
         }
      );
   }

   private void аН() {
      if (this.field_432__BlockPos_8chxhf != null && this.blocksToBreakBehindSetting.isSelected(ЗгO)) {
         this.ж = this.field_432__BlockPos_8chxhf;
         this.аД();
         this.До = MC.player.getInventory().selected;
         this.А.reset();
         this.ЩЩ(ЗгТ);
         this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj = KeyFinderModule.SearchPhase.BREAK;
      } else if (this.field_417__MinecartChest_10i3be8 != null && this.blocksToBreakBehindSetting.isSelected(ЗгЧ)) {
         this.А.reset();
         this.аш = System.currentTimeMillis() + 6000L;
         this.ЩЩ(Згж);
         this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj = KeyFinderModule.SearchPhase.BREAK_CART;
      } else {
         this.ау();
         this.аЧ();
         this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj = KeyFinderModule.SearchPhase.SEARCH;
      }
   }

   private void ач() {
      if (this.field_417__MinecartChest_10i3be8 != null && this.field_417__MinecartChest_10i3be8.isAlive()) {
         if (System.currentTimeMillis() >= this.аш) {
            this.к.add(this.field_417__MinecartChest_10i3be8.blockPosition().asLong());
            this.аЧ();
            this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj = KeyFinderModule.SearchPhase.SEARCH;
         } else {
            this.к(this.field_417__MinecartChest_10i3be8.getEyePosition());
            if (this.А.elapsedAndReset(Math.max(50L, this.method_33__long()), true) && MC.gameMode != null) {
               MC.gameMode.attack(MC.player, this.field_417__MinecartChest_10i3be8);
               MC.player.swing(InteractionHand.MAIN_HAND);
            }
         }
      } else {
         if (this.field_417__MinecartChest_10i3be8 != null) {
            this.к.add(this.field_417__MinecartChest_10i3be8.blockPosition().asLong());
         }

         this.аЧ();
         this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj = KeyFinderModule.SearchPhase.SEARCH;
      }
   }

   private long 必(BlockPos var1) {
      return this.必(var1.getX(), var1.getZ());
   }

   private BlockPos Щ(BlockPos var1, int var2, int var3, boolean var4) {
      if (var1 == null) {
         return null;
      } else {
         BlockPos var5 = null;
         double var6 = Double.MAX_VALUE;
         int var8 = Math.max(1, var2);
         int var9 = Math.max(1, var3);

         for (int var10 = -var9; var10 <= var9; var10++) {
            for (int var11 = -var8; var11 <= var8; var11++) {
               for (int var12 = -var8; var12 <= var8; var12++) {
                  BlockPos var13 = var1.offset(var11, var10, var12);
                  if (this.К(var13) && (!var4 || !this.Ф(var13))) {
                     double var14 = (double)(var11 * var11 + var10 * var10 + var12 * var12);
                     double var16 = MC.player.distanceToSqr(Vec3.atCenterOf(var13));
                     double var18 = var14 * 1000.0 + var16;
                     if (var18 < var6) {
                        var6 = var18;
                        var5 = var13;
                     }
                  }
               }
            }
         }

         return var5;
      }
   }

   private void вк(boolean var1) {
      if (!this.teleportSetting.getValue() && this.щ != null) {
         BlockPos var2 = this.Щ(this.щ, 8, 6, !var1);
         if (var2 != null) {
            this.щ = var2;
         }

         if (this.МЖ() && this.Щ("goto " + this.щ.getX() + " " + this.щ.getZ(), true)) {
            this.ац = this.щ.asLong();
            this.field_37 = this.щ;
         }

         this.Ж.reset();
      }
   }

   private void ак() {
      boolean var1 = this.useEnderChestSetting.getValue();
      if (var1 != this.хе) {
         this.хе = var1;
         this.Ф.reset();
         if (!var1
            && (
               this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj == KeyFinderModule.SearchPhase.EC_OPEN
                  || this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj == KeyFinderModule.SearchPhase.EC_STORE
            )) {
            AbstractContainerMenu var2 = MC.player.containerMenu;
            if (var2 instanceof ChestMenu) {
               this.Щ(var2);
            }

            this.хи = false;
            this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj = KeyFinderModule.SearchPhase.SEARCH;
         }
      }
   }

   private boolean Т(BlockPos var1) {
      return var1 != null && MC.level.hasChunk(var1.getX() >> 4, var1.getZ() >> 4);
   }

   private void аЛ() {
      AbstractContainerMenu var1 = MC.player.containerMenu;
      if (!(var1 instanceof ChestMenu)) {
         this.вЛ(false);
      } else {
         int var2 = Math.max(0, var1.slots.size() - 36);
         Slot var3 = this.Щ(var1, var2);
         if (var3 == null) {
            this.Щ(var1);
            this.вЛ(true);
         } else if (this.г.hasElapsed(5000L)) {
            this.Щ(var1);
            this.вЛ(false);
         } else if (this.А.elapsedAndReset(this.method_33__long(), true) && MC.gameMode != null) {
            MC.gameMode.handleContainerInput(var1.containerId, var3.index, 0, ContainerInput.QUICK_MOVE, MC.player);
         }
      }
   }

   private long method_31(int var1, int var2) {
      return ((long)var1 & 4294967295L) << 32 | (long)var2 & 4294967295L;
   }

   private boolean Щ(String var1, boolean var2) {
      if (MC.getConnection() == null) {
         return false;
      } else if (this.фl != null) {
         return false;
      } else if (!var2 && !this.Э.elapsedAndReset(500L, true)) {
         return false;
      } else {
         this.аБ();
         MC.options.keyLeft.setDown(false);
         MC.options.keyRight.setDown(false);
         MC.options.keyDown.setDown(false);
         this.фl = var1;
         this.Дщ = 5;
         this.Э.reset();
         return true;
      }
   }

   private void Щ(AbstractContainerMenu var1) {
      MC.player.closeContainer();
   }

   private boolean МО() {
      return this.МИ();
   }

   private boolean у(BlockPos var1) {
      for (BlockPos var3 : this.field_33) {
         if (Math.abs(var1.getX() - var3.getX()) <= 10 && Math.abs(var1.getZ() - var3.getZ()) <= 10) {
            return true;
         }
      }

      return false;
   }

   private void I(BlockPos var1, int var2) {
      this.Щ(var1, this.Щ(var1, var2));
   }

   private void аА() {
      this.сЗ = Long.MIN_VALUE;
      this.сН = Long.MIN_VALUE;
      this.ДЯ = 0;
      this.field_31.clear();
   }

   private void вп(int var1) {
      if (MC.player != null && MC.getConnection() != null && var1 >= 0 && var1 <= 8) {
         MC.player.getInventory().selected = var1;
         MC.getConnection().send(new ServerboundSetCarriedItemPacket(var1));
      }
   }

   private boolean П(Vec3 var1, Vec3 var2) {
      BlockHitResult var3 = this.Щ(var1, var2);
      if (this.field_432__BlockPos_8chxhf == null) {
         return var3.getType() == Type.MISS ? true : var1.distanceTo(var3.getLocation()) + 0.1 >= var1.distanceTo(var2);
      } else {
         return var3.getType() == Type.BLOCK && var3.getBlockPos().equals(this.field_432__BlockPos_8chxhf);
      }
   }

   private void аж() {
      if (!this.Мэ()) {
         this.ЩЩ(Згф);
         this.ау();
         this.аЧ();
         this.ащ();
         this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj = KeyFinderModule.SearchPhase.SEARCH;
      } else {
         this.ат();
         if (MC.player.isInWater()) {
            MC.options.keyJump.setDown(true);
         }

         if (this.МО()) {
            this.ащ();
            this.аБ();
            this.хю = false;
            this.хм = false;
            this.хь = false;
            this.Дж = 0;
            this.г.reset();
            this.ЩЩ(Згл);
            this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj = KeyFinderModule.SearchPhase.OPEN;
         } else {
            BlockPos var1 = this.field_417__MinecartChest_10i3be8 != null
               ? this.field_417__MinecartChest_10i3be8.blockPosition()
               : this.field_432__BlockPos_8chxhf;
            if (var1 != null) {
               if (this.teleportSetting.getValue()) {
                  BlockPos var2 = this.field_37;
                  if (!this.А(var2)) {
                     var2 = this.method_415__BlockPos_8chxhf();
                  }

                  if (var2 == null) {
                     this.аР();
                     return;
                  }

                  this.ац = var1.asLong();
                  this.field_37 = var2;
                  this.必(var2, false);
               } else if (this.МЖ() && (this.Ж.hasElapsed(3000L) || this.ац != var1.asLong() || this.field_37 == null)) {
                  this.а3();
                  this.Ж.reset();
               }
            }
         }
      }
   }

   private void аХ() {
      this.аБ();
      if (!this.хи) {
         if (MC.getConnection() == null) {
            this.вЛ(false);
         } else {
            MC.getConnection().sendCommand(Згг);
            this.хи = true;
            this.г.reset();
            this.ЩЩ(ЗгЖ);
         }
      } else if (MC.player.containerMenu instanceof ChestMenu) {
         this.А.reset();
         this.г.reset();
         this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj = KeyFinderModule.SearchPhase.EC_STORE;
      } else if (this.г.hasElapsed(5000L)) {
         this.вЛ(false);
      }
   }

   private boolean Ф(BlockPos var1) {
      long var2 = this.必(var1);
      if (!this.衣.contains(var2) && !this.Х.contains(var2)) {
         int var4 = var1.getX() >> 3;
         int var5 = var1.getZ() >> 3;

         for (int var6 = -1; var6 <= 1; var6++) {
            for (int var7 = -1; var7 <= 1; var7++) {
               long var8 = this.method_31(var4 + var6, var5 + var7);
               if (this.衣.contains(var8) || this.Х.contains(var8)) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return true;
      }
   }

   @Override
   public void onDisable() {
      ReallyWorldRouteController.method_415__tavcCdpXsDG21BjI_1m0enz9().Ж弟();
      this.ащ();
      this.аБ();
      this.а衣();
      super.onDisable();
   }

   private long method_445__long() {
      return Math.max(0L, this.openDelaySetting.getValue().longValue());
   }

   private void аФ() {
      if (this.autoHealSetting.getValue()
         && MC.player.getFoodData().getFoodLevel() < this.healFoodThresholdSetting.getValue().intValue()
         && this.Й.elapsedAndReset(5000L, true)) {
         if (MC.getConnection() != null) {
            MC.getConnection().sendCommand(Згк);
         }

         this.ЩЩ(Зг3);
      }
   }

   private Slot Щ(AbstractContainerMenu var1, int var2) {
      for (int var3 = var2; var3 < var1.slots.size(); var3++) {
         Slot var4 = (Slot)var1.slots.get(var3);
         ItemStack var5 = var4.getItem();
         if (!var5.isEmpty() && this.method_5f(var5)) {
            return var4;
         }
      }

      return null;
   }

   private boolean Ма() {
      if (!this.useEnderChestSetting.getValue()
         || this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj == KeyFinderModule.SearchPhase.EC_OPEN
         || this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj == KeyFinderModule.SearchPhase.EC_STORE
         || !this.Ф.hasElapsed(30000L)) {
         return false;
      } else if (this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj == KeyFinderModule.SearchPhase.OPEN
         || this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj == KeyFinderModule.SearchPhase.LOOT
         || this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj == KeyFinderModule.SearchPhase.BREAK
         || this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj == KeyFinderModule.SearchPhase.BREAK_CART) {
         return false;
      } else if (!this.Мд()) {
         this.Ф.reset();
         return false;
      } else {
         this.ащ();
         this.аБ();
         this.аЧ();
         this.хи = false;
         this.г.reset();
         this.А.reset();
         this.ЩЩ(ЗгЮ);
         this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj = KeyFinderModule.SearchPhase.EC_OPEN;
         return true;
      }
   }

   private void ап() {
      AbstractContainerMenu var1 = MC.player.containerMenu;
      if (!(var1 instanceof ChestMenu)) {
         this.аН();
      } else {
         int var2 = Math.max(0, var1.slots.size() - 36);
         Slot var3 = null;

         for (int var4 = 0; var4 < var2; var4++) {
            Slot var5 = (Slot)var1.slots.get(var4);
            ItemStack var6 = var5.getItem();
            if (!var6.isEmpty() && this.method_5f(var6)) {
               var3 = var5;
               break;
            }
         }

         if (var3 == null) {
            this.Щ(var1);
            this.аН();
         } else {
            if (this.discardTrashSetting.getValue() && !this.Щ(var1, var2, var3.getItem()) && this.method_5fc5__boolean(var1, var2)) {
               Slot var7 = this.method_5fc5__Slot_1cnk82q(var1, var2);
               if (var7 != null) {
                  if (this.А.elapsedAndReset(this.method_33__long(), true)) {
                     if (MC.gameMode != null) {
                        MC.gameMode.handleContainerInput(var1.containerId, var7.index, 0, ContainerInput.QUICK_MOVE, MC.player);
                     }

                     if (!this.хь) {
                        this.ЩЩ(ЗгГ);
                     }

                     this.хь = true;
                  }

                  return;
               }
            }

            if (this.А.elapsedAndReset(this.method_33__long(), true)) {
               ItemStack var8 = var3.getItem();
               boolean var9 = this.method_32__boolean(var8);
               if (MC.gameMode != null) {
                  MC.gameMode.handleContainerInput(var1.containerId, var3.index, 0, ContainerInput.QUICK_MOVE, MC.player);
               }

               if (!this.хм) {
                  this.ЩЩ(var9 ? Згт : ЗгА);
               }

               this.хм = true;
            }
         }
      }
   }

   private void ЩЩ(String var1) {
      if (this.chatStatusSetting.getValue()) {
         ChatMessages.show("[KeyFinder] " + var1);
      }
   }

   private void а8() {
      Vec3 var1 = this.method_30__Vec3_1tpvibv();
      if (var1 != null) {
         this.к(var1);
      }
   }

   private void аб() {
      if (MC.gameMode != null) {
         if (this.field_417__MinecartChest_10i3be8 != null) {
            this.а8();
            Vec3 var3 = this.field_417__MinecartChest_10i3be8.getBoundingBox().getCenter();
            EntityHitResult var4 = new EntityHitResult(this.field_417__MinecartChest_10i3be8, var3);
            MC.gameMode.interact(MC.player, this.field_417__MinecartChest_10i3be8, var4, InteractionHand.MAIN_HAND);
            MC.player.swing(InteractionHand.MAIN_HAND);
         } else if (this.field_432__BlockPos_8chxhf != null) {
            Vec3 var1 = this.method_30__Vec3_1tpvibv();
            if (var1 == null) {
               return;
            }

            this.а8();
            BlockHitResult var2 = this.Щ(MC.player.getEyePosition(), var1);
            if (var2.getType() != Type.BLOCK || !var2.getBlockPos().equals(this.field_432__BlockPos_8chxhf)) {
               return;
            }

            MC.gameMode.useItemOn(MC.player, InteractionHand.MAIN_HAND, var2);
            MC.player.swing(InteractionHand.MAIN_HAND);
         }
      }
   }

   private boolean Мд() {
      for (int var1 = 0; var1 < 36; var1++) {
         ItemStack var2 = MC.player.getInventory().getItem(var1);
         if (!var2.isEmpty() && this.method_5f(var2)) {
            return true;
         }
      }

      return false;
   }

   private void аь() {
      if (this.ж != null && MC.gameMode != null && MC.player != null) {
         BlockState var1 = MC.level.getBlockState(this.ж);
         net.minecraft.world.level.block.Block var2 = var1.getBlock();
         if (var1.isAir() || !(var2 instanceof ChestBlock)) {
            this.к.add(this.ж.asLong());
            this.ж = null;
            this.аЧ();
            MC.gameMode.stopDestroyBlock();
            this.аД();
            this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj = KeyFinderModule.SearchPhase.SEARCH;
         } else if (this.хч) {
            this.а诶();
         } else {
            this.к(Vec3.atCenterOf(this.ж));
            MC.gameMode.continueDestroyBlock(this.ж, Direction.UP);
            MC.player.swing(InteractionHand.MAIN_HAND);
            this.Д7++;
            if (this.Д7 >= 20) {
               this.Д7 = 0;
               this.Дl++;
               MC.gameMode.stopDestroyBlock();
               if (this.Дl >= 2) {
                  this.Дl = 0;
                  this.аВ();
               }
            }
         }
      } else {
         this.аД();
         this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj = KeyFinderModule.SearchPhase.SEARCH;
      }
   }

   private boolean М0() {
      return !this.teleportSetting.getValue() || !this.хЫ || System.nanoTime() - this.сЕ >= 150000000L;
   }

   private BlockPos Щ(int var1, int var2, int var3, int var4) {
      BlockPos var5 = null;

      for (int var6 = Math.max(16, var4); var6 >= 16; var6 /= 2) {
         for (int var7 = 0; var7 < 120; var7++) {
            int var8 = ThreadLocalRandom.current().nextInt(-var6, var6 + 1);
            int var9 = ThreadLocalRandom.current().nextInt(-var6, var6 + 1);
            if (Math.abs(var8) >= 8 || Math.abs(var9) >= 8) {
               BlockPos var10 = new BlockPos(var1 + var8, var2, var3 + var9);
               if (this.Т(var10)) {
                  if (!this.Ф(var10)) {
                     return var10;
                  }

                  if (var5 == null) {
                     var5 = var10;
                  }
               }
            }
         }
      }

      return var5;
   }

   private boolean с(ItemStack var1) {
      return н.contains(var1.getItem());
   }

   private void ах() {
      this.вк(true);
   }

   private BlockPos method_415__BlockPos_8chxhf() {
      this.аг();
      Vec3 var1 = this.method_30__Vec3_1tpvibv();
      BlockPos var2 = this.field_432__BlockPos_8chxhf != null
         ? this.field_432__BlockPos_8chxhf
         : (this.field_417__MinecartChest_10i3be8 != null ? this.field_417__MinecartChest_10i3be8.blockPosition() : null);
      if (var1 != null && var2 != null) {
         BlockPos var3 = null;
         double var4 = Double.MAX_VALUE;

         for (int var6 = -2; var6 <= 2; var6++) {
            for (int var7 = -3; var7 <= 3; var7++) {
               for (int var8 = -3; var8 <= 3; var8++) {
                  BlockPos var9 = var2.offset(var7, var6, var8);
                  if (this.А(var9)) {
                     Vec3 var10 = new Vec3((double)var9.getX() + 0.5, (double)var9.getY(), (double)var9.getZ() + 0.5);
                     Vec3 var11 = this.method_31(var9);
                     double var12 = var11.distanceToSqr(var1) * 1000.0 + MC.player.distanceToSqr(var10);
                     if (var12 < var4) {
                        var4 = var12;
                        var3 = var9;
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

   private void ау() {
      if (this.field_417__MinecartChest_10i3be8 != null) {
         this.к.add(this.field_417__MinecartChest_10i3be8.blockPosition().asLong());
      } else if (this.field_432__BlockPos_8chxhf != null) {
         this.к.add(this.field_432__BlockPos_8chxhf.asLong());
      }
   }

   private long 必(int var1, int var2) {
      return this.method_31(var1 >> 3, var2 >> 3);
   }

   private boolean Мп() {
      return EmbeddedBaritoneAdapter.method_32_41f();
   }

   private BlockPos Щ(int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int var8 = Math.max(1, var4);

      for (int var9 = 0; var9 < var5; var9++) {
         int var10 = ThreadLocalRandom.current().nextInt(-var8, var8 + 1);
         int var11 = ThreadLocalRandom.current().nextInt(-var8, var8 + 1);
         if (Math.abs(var10) >= 8 || Math.abs(var11) >= 8) {
            BlockPos var12 = new BlockPos(var1 + var10, var2, var3 + var11);
            if (!this.Ф(var12)) {
               BlockPos var13 = this.Щ(var12, var6, var7, true);
               if (var13 != null && !this.Ф(var13)) {
                  return var13;
               }
            }
         }
      }

      return null;
   }

   private Slot method_5fc5__Slot_1cnk82q(AbstractContainerMenu var1, int var2) {
      for (int var3 = var2; var3 < var1.slots.size(); var3++) {
         Slot var4 = (Slot)var1.slots.get(var3);
         ItemStack var5 = var4.getItem();
         if (!var5.isEmpty() && this.с(var5)) {
            return var4;
         }
      }

      return null;
   }

   private boolean method_5fc5__boolean(AbstractContainerMenu var1, int var2) {
      for (int var3 = 0; var3 < var2; var3++) {
         if (((Slot)var1.slots.get(var3)).getItem().isEmpty()) {
            return true;
         }
      }

      return false;
   }

   private void аЖ() {
      AbstractContainerMenu var1 = MC.player.containerMenu;
      if (var1 instanceof ChestMenu) {
         this.А.reset();
         this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj = KeyFinderModule.SearchPhase.LOOT;
      } else if (this.М0()) {
         if (!this.МИ()) {
            this.хю = false;
            this.ац = Long.MIN_VALUE;
            this.field_37 = null;
            this.а3();
            this.Ж.reset();
            this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj = KeyFinderModule.SearchPhase.GOTO;
         } else if (!this.хю) {
            this.а8();
            if (this.г.hasElapsed(this.method_445__long())) {
               this.аб();
               this.хю = true;
               this.Дж++;
               this.г.reset();
            }
         } else if (this.г.hasElapsed(this.field_417__MinecartChest_10i3be8 != null ? 500L : 1200L)) {
            int var2 = this.field_417__MinecartChest_10i3be8 != null ? 2 : 3;
            if (this.Дж < var2 && this.Мэ()) {
               if (this.field_417__MinecartChest_10i3be8 != null) {
                  this.аБ();
                  this.а8();
                  this.аб();
                  this.Дж++;
                  this.г.reset();
                  return;
               }

               this.хю = false;
               this.ац = Long.MIN_VALUE;
               this.field_37 = null;
               this.а3();
               this.Ж.reset();
               this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj = KeyFinderModule.SearchPhase.GOTO;
               return;
            }

            this.ау();
            this.аЧ();
            this.field_417__KeyFinderModule_xslIWagLTup9q9fk_pnnyyj = KeyFinderModule.SearchPhase.SEARCH;
         }
      }
   }

   private void аВ() {
      if (MC.player != null && MC.getConnection() != null) {
         this.До = MC.player.getInventory().selected;
         int var1 = this.До == 0 ? 1 : 0;
         MC.gameMode.stopDestroyBlock();
         this.вп(var1);
         this.хч = true;
         this.ДЪ = 1;
         this.ЩЩ(Згщ);
      }
   }

   private boolean Щ(BlockPos var1, double var2) {
      double var4 = MC.player.getX() - ((double)var1.getX() + 0.5);
      double var6 = MC.player.getZ() - ((double)var1.getZ() + 0.5);
      return var4 * var4 + var6 * var6 <= var2 * var2;
   }

   private void ат() {
      this.衣.add(this.必(Mth.floor(MC.player.getX()), Mth.floor(MC.player.getZ())));
   }

   private static enum SearchPhase {
      SEARCH,
      GOTO,
      OPEN,
      LOOT,
      EC_OPEN,
      EC_STORE,
      BREAK,
      BREAK_CART,
      EXPLORE;
   }
}
