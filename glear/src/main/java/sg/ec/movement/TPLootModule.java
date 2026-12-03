package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.HashSet;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class TPLootModule extends Module {
   private static final Set<Item> field_414__Set_i9etj6 = Set.of(
      Items.TOTEM_OF_UNDYING,
      Items.CRYING_OBSIDIAN,
      Items.ENCHANTED_GOLDEN_APPLE,
      Items.GOLDEN_APPLE,
      Items.ELYTRA,
      Items.NAME_TAG,
      Items.NETHERITE_INGOT,
      Items.NETHERITE_CHESTPLATE,
      Items.NETHERITE_HELMET,
      Items.NETHERITE_BOOTS,
      Items.NETHERITE_LEGGINGS,
      Items.NETHERITE_SWORD,
      Items.PLAYER_HEAD
   );
   private static final double field_39 = 65.0;
   private static final double к = Double.valueOf(0.0);
   private static final double field_33 = Double.valueOf(0.0);
   private static final double 衣 = Double.valueOf(0.0);
   private static final double Х = Double.valueOf(0.0);
   private static final long ы = Long.valueOf(0L);
   private static final long ш = Long.valueOf(0L);
   private static final long ц = Long.valueOf(0L);
   private static final int Зл = Integer.valueOf(0);
   private static final int ЗД = Integer.valueOf(0);
   private static final int ЗШ = Integer.valueOf(0);
   private static final int ЗР = Integer.valueOf(0);
   private static final int Зз = Integer.valueOf(0);
   private static final int Зр = Integer.valueOf(0);
   private static final int ЗГ = Integer.valueOf(0);
   private static final int Зт = Integer.valueOf(0);
   private final ModeSetting field_414__ModeSetting_auoqtu;
   private final SliderSetting field_35;
   private final SliderSetting э;
   private final EventListener<PlayerTickEvent> К;
   private final ElapsedTimer а;
   private final Set<Integer> Ш;
   private TPLootModule.RouteKind З;
   private Vec3 л;
   private Vec3 field_414__Vec3_1tpvibv;
   private boolean ЕЖ;
   private boolean ЕЭ;
   private int ЗА;
   private int Зг;
   private int ЗЖ;
   private long ЕЕ;
   private long ЕЗ;
   private static final String MODULE_NAME = new String("TPLoot");
   private static final String MODULE_DESCRIPTION = new String("Телепортируется к ценным предметам");
   private static final String сЯе = new String("Возврат");
   private static final String сЯМ = new String("Назад");
   private static final String сЯч = new String("/home");
   private static final String сЯп = new String("Никуда");
   private static final String сЯЫ = new String("Задержка /home");
   private static final float сЯ诶 = 100.0F;
   private static final float сЯБ = 50.0F;
   private static final float сЯ西 = 200.0F;
   private static final float сЯК = 10.0F;
   private static final String сЯ弟 = new String("Радиус");
   private static final float сЯО = 100.0F;
   private static final float сЯВ = 10.0F;
   private static final float сЯЬ = 150.0F;
   private static final float сЯУ = 5.0F;
   private static final String сЯб = new String("Назад");
   private static final long сЯС = 900000000L;
   private static final String сЯд = new String("/home");
   private static final long сЯИ = 450000000L;
   private static final String сЯ9 = new String("/home");
   private static final String сЯк = new String("home home");
   private static final long сЯ3 = 450000000L;
   private static final double сЯ衣 = -Double.MAX_VALUE;
   private static final double сЯХ = 10000.0;
   private static final double сЯ1 = 0.5;
   private static final double сЯн = 0.5;
   private static final double сЯ_ = 65.0;
   private static final long сЯ0 = 250000000L;
   private static final long сЯу = 250000000L;
   private static final double сЯI = 65.0;
   private static final double сЯы = Double.MAX_VALUE;
   private static final double сЯш = 0.5;
   private static final double сЯц = 0.5;
   private static final double сЦЕ = 0.5;
   private static final double сЦЗ = 0.5;
   private static final double сЦН = 0.001;
   private static final double сЦЩ = 65.0;
   private static final double сЦа = 0.001;
   private static final double сЦс = Double.MAX_VALUE;
   private static final double сЦх = 0.5;
   private static final double сЦ必 = 0.5;
   private static final double сЦП = 65.001;
   private static final double сЦф = 0.25;
   private static final double сЦл = 0.29;
   private static final double сЦД = 0.29;
   private static final double сЦШ = 0.29;
   private static final double сЦР = 1.8;
   private static final double сЦз = 0.29;
   private static final double сЦр = 0.16;
   private static final String сЦГ = new String("/home");

   private int Х(Item var1) {
      if (var1 == Items.PLAYER_HEAD) {
         return 10;
      } else if (var1 == Items.ENCHANTED_GOLDEN_APPLE) {
         return 8;
      } else if (var1 != Items.TOTEM_OF_UNDYING && var1 != Items.ELYTRA) {
         return var1 == Items.NETHERITE_INGOT ? 4 : 1;
      } else {
         return 5;
      }
   }

   private TPLootModule.LandingPosition method_449__TPLootModule_M3qvXqmPh64qWxoI_16suna6(double var1, double var3) {
      double var5 = MC.player.getX();
      double var7 = MC.player.getZ();
      double var9 = var1 - var5;
      double var11 = var3 - var7;
      double var13 = Math.hypot(var9, var11);
      if (var13 <= 0.001) {
         return null;
      } else {
         for (double var15 = Math.min(var13, 65.0); var15 > 0.001; var15 -= Math.min(1.0, var15)) {
            double var17 = var15 / var13;
            double var19 = var5 + var9 * var17;
            double var21 = var7 + var11 * var17;
            TPLootModule.LandingPosition var23 = this.щ(var5, var7, var19, var21, var1, var3);
            if (var23 != null) {
               return var23;
            }
         }

         return null;
      }
   }

   private void method_449__void(ItemEntity var1) {
      if (this.ЗА != var1.getId()) {
         this.ЗА = var1.getId();
         this.Зг = 0;
         this.ЗЖ = 0;
      }
   }

   private void method_449__void(TPLootModule.LandingPosition var1) {
      if (MC.player != null && MC.player.connection != null) {
         Vec3 var2 = MC.player.position();
         this.щ(var2.x, var2.y, var2.z, 10);
         MC.player.setDeltaMovement(Vec3.ZERO);
         this.щ(var1.x(), var1.feetY(), var1.z(), 10);
         MC.player.setPos(var1.x(), var1.feetY(), var1.z());
         this.ЕЭ = true;
         this.ЕЕ = System.nanoTime();
      }
   }

   private boolean method_449__boolean(TPLootModule.LandingPosition var1) {
      double var2 = MC.player.getX() - var1.x();
      double var4 = MC.player.getY() - var1.feetY();
      double var6 = MC.player.getZ() - var1.z();
      return var2 * var2 + var4 * var4 + var6 * var6 <= 0.16;
   }

   private void щ诶() {
      if (this.л != null) {
         TPLootModule.MoveResult var1 = this.щ(this.л, 450000000L);
         if (var1 == TPLootModule.MoveResult.REACHED) {
            this.л = null;
            this.щС();
         } else if (var1 == TPLootModule.MoveResult.MOVED) {
            this.ЗЖ = 0;
         } else if (var1 == TPLootModule.MoveResult.BLOCKED && ++this.ЗЖ >= 100) {
            this.л = null;
            this.щС();
         }
      }
   }

   private TPLootModule.LandingPosition щ(Vec3 var1) {
      return this.method_449__boolean(var1.x, var1.z) && this.Ч(var1.x, var1.y, var1.z)
         ? new TPLootModule.LandingPosition(var1.x, var1.y, var1.z)
         : this.щ(var1.x, var1.y, var1.z);
   }

   @Override
   public void onDisable() {
      this.щю();
      super.onDisable();
   }

   private TPLootModule.LandingPosition щ(double var1, double var3, double var5, double var7, double var9, double var11) {
      int var13 = Mth.floor(var5);
      int var14 = Mth.floor(var7);
      TPLootModule.LandingPosition var15 = null;
      double var16 = Double.MAX_VALUE;
      double var18 = Math.hypot(var9 - var1, var11 - var3);

      for (int var20 = -1; var20 <= 1; var20++) {
         for (int var21 = -1; var21 <= 1; var21++) {
            int var22 = var13 + var20;
            int var23 = var14 + var21;
            double var24 = (double)var22 + 0.5;
            double var26 = (double)var23 + 0.5;
            if (!(Math.hypot(var24 - var1, var26 - var3) > 65.001)
               && !(Math.hypot(var9 - var24, var11 - var26) > var18 - 0.25)
               && this.method_449__boolean(var24, var26)) {
               Integer var28 = this.щ(var22, var23);
               if (var28 != null) {
                  double var29 = (double)var28.intValue() + 1.0;
                  if (this.Ч(var24, var29, var26)) {
                     double var31 = var24 - var5;
                     double var33 = var26 - var7;
                     double var35 = var31 * var31 + var33 * var33;
                     if (!(var35 >= var16)) {
                        var16 = var35;
                        var15 = new TPLootModule.LandingPosition(var24, var29, var26);
                     }
                  }
               }
            }
         }
      }

      return var15;
   }

   private void щР() {
      if (this.field_414__Vec3_1tpvibv == null) {
         this.щС();
      } else if (System.nanoTime() >= this.ЕЗ) {
         TPLootModule.MoveResult var1 = this.щ(this.field_414__Vec3_1tpvibv, 450000000L);
         if (var1 == TPLootModule.MoveResult.REACHED) {
            this.щС();
         } else if (var1 == TPLootModule.MoveResult.MOVED) {
            this.ЗЖ = 0;
         } else if (var1 == TPLootModule.MoveResult.BLOCKED && ++this.ЗЖ >= 100) {
            this.щС();
         }
      }
   }

   private boolean method_449__boolean(ItemEntity var1) {
      return var1.isAlive() && !var1.getItem().isEmpty() && !this.Ш.contains(var1.getId()) && field_414__Set_i9etj6.contains(var1.getItem().getItem());
   }

   private boolean method_449__boolean(double var1, double var3) {
      int var5 = Mth.floor(var1) >> 4;
      int var6 = Mth.floor(var3) >> 4;
      return MC.level.getChunkSource().getChunk(var5, var6, ChunkStatus.FULL, false) != null;
   }

   private boolean method_32(long var1) {
      return this.ЕЭ && System.nanoTime() - this.ЕЕ < var1;
   }

   private void щ(double var1, double var3, double var5, int var7) {
      boolean var8 = MC.player.onGround();
      boolean var9 = MC.player.horizontalCollision;

      for (int var10 = 0; var10 < var7; var10++) {
         MC.player.connection.send(new Pos(var1, var3, var5, var8, var9));
      }
   }

   private boolean щ(int var1, int var2, int var3) {
      BlockPos var4 = new BlockPos(var1, var2, var3);
      BlockState var5 = MC.level.getBlockState(var4);
      return var5.getCollisionShape(MC.level, var4).isEmpty() ? false : this.Ч((double)var1 + 0.5, (double)var2 + 1.0, (double)var3 + 0.5);
   }

   private Integer щ(int var1, int var2) {
      int var3 = Math.min(MC.level.getHeight(Types.WORLD_SURFACE, var1, var2) - 1, MC.level.getMaxY());

      for (int var4 = var3; var4 >= MC.level.getMinY(); var4--) {
         BlockPos var5 = new BlockPos(var1, var4, var2);
         if (!MC.level.getBlockState(var5).getCollisionShape(MC.level, var5).isEmpty()) {
            return var4;
         }
      }

      return null;
   }

   private void щИ() {
      if (!this.field_414__ModeSetting_auoqtu.is(сЯ9)) {
         this.щl();
      } else if (this.а.hasElapsed(this.field_35.getValue().longValue())) {
         if (MC.getConnection() != null) {
            MC.getConnection().sendCommand(сЯк);
         }

         this.щС();
      }
   }

   private double к(double var1, double var3) {
      return Math.hypot(var1 - MC.player.getX(), var3 - MC.player.getZ());
   }

   private void щю() {
      this.л = null;
      this.щС();
   }

   public TPLootModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.field_414__ModeSetting_auoqtu = new ModeSetting(сЯе, new SettingOption(сЯМ), new SettingOption(сЯч), new SettingOption(сЯп));
      this.field_35 = new SliderSetting(сЯЫ, 100.0F, 50.0F, 200.0F).withStep(10.0F).visibleWhen(() -> this.field_414__ModeSetting_auoqtu.is(сЦГ));
      this.э = new SliderSetting(сЯ弟, 100.0F, 10.0F, 150.0F).withStep(5.0F);
      this.К = this::Й;
      this.а = new ElapsedTimer();
      this.Ш = new HashSet<>();
      this.З = TPLootModule.RouteKind.SEARCH;
      this.ЗА = -1;
      this.addSettings(new Setting[]{this.field_414__ModeSetting_auoqtu, this.field_35, this.э});
   }

   private void ща() {
      this.ЗА = -1;
      this.Зг = 0;
      this.ЗЖ = 0;
   }

   private ItemEntity method_449__ItemEntity_byjupj() {
      double var1 = (double)this.э.getValue().floatValue();
      double var3 = var1 * var1;
      ItemEntity var5 = null;
      double var6 = -Double.MAX_VALUE;

      for (Entity var9 : MC.level.entitiesForRendering()) {
         if (var9 instanceof ItemEntity) {
            ItemEntity var10 = (ItemEntity)var9;
            if (this.method_449__boolean(var10)) {
               double var11 = MC.player.distanceToSqr(var10);
               if (!(var11 > var3)) {
                  double var13 = (double)this.Х(var10.getItem().getItem()) * 10000.0 - var11;
                  if (!(var13 <= var6)) {
                     var6 = var13;
                     var5 = var10;
                  }
               }
            }
         }
      }

      return var5;
   }

   private void щО() {
      ItemEntity var1 = this.method_449__ItemEntity_byjupj();
      if (var1 == null) {
         this.ща();
         if (this.ЕЖ) {
            this.щl();
         } else {
            this.field_414__Vec3_1tpvibv = null;
         }
      } else {
         if (this.field_414__Vec3_1tpvibv == null) {
            this.field_414__Vec3_1tpvibv = MC.player.position();
         }

         this.ЕЖ = true;
         this.method_449__void(var1);
         switch (this.method_449__TPLootModule_HKdMX8nUldzHZFCW_gsica2(var1)) {
            case WAITING:
            default:
               break;
            case MOVED:
               this.ЗЖ = 0;
               this.Зг = 0;
               break;
            case REACHED:
               this.ЗЖ = 0;
               this.Зг++;
               if (this.Зг >= 40) {
                  this.Ч(var1);
               }
               break;
            case BLOCKED:
               this.ЗЖ++;
               this.Зг = 0;
               if (this.ЗЖ >= 100) {
                  this.Ч(var1);
               }
         }
      }
   }

   private void щl() {
      this.ща();
      if (this.field_414__ModeSetting_auoqtu.is(сЯб) && this.field_414__Vec3_1tpvibv != null) {
         this.З = TPLootModule.RouteKind.RETURN;
         this.ЗЖ = 0;
         this.ЕЗ = System.nanoTime() + 900000000L;
      } else if (this.field_414__ModeSetting_auoqtu.is(сЯд)) {
         this.З = TPLootModule.RouteKind.HOME;
         this.а.reset();
      } else {
         this.щС();
      }
   }

   private TPLootModule.MoveResult щ(Vec3 var1, long var2) {
      double var4 = var1.x;
      double var6 = var1.z;
      double var8 = this.к(var4, var6);
      if (var8 > 65.0) {
         if (this.method_32(var2)) {
            return TPLootModule.MoveResult.WAITING;
         } else {
            TPLootModule.LandingPosition var11 = this.method_449__TPLootModule_M3qvXqmPh64qWxoI_16suna6(var4, var6);
            if (var11 == null) {
               return TPLootModule.MoveResult.BLOCKED;
            } else {
               this.method_449__void(var11);
               return TPLootModule.MoveResult.MOVED;
            }
         }
      } else if (!this.method_449__boolean(var4, var6)) {
         return TPLootModule.MoveResult.BLOCKED;
      } else {
         TPLootModule.LandingPosition var10 = this.щ(var1);
         if (var10 == null) {
            return TPLootModule.MoveResult.BLOCKED;
         } else if (this.method_449__boolean(var10)) {
            return TPLootModule.MoveResult.REACHED;
         } else if (this.method_32(var2)) {
            return TPLootModule.MoveResult.WAITING;
         } else {
            this.method_449__void(var10);
            return TPLootModule.MoveResult.MOVED;
         }
      }
   }

   private void Ч(ItemEntity var1) {
      this.Ш.add(var1.getId());
      this.ща();
   }

   @Override
   public void onEnable() {
      this.щю();
   }

   private boolean Ч(double var1, double var3, double var5) {
      AABB var7 = new AABB(var1 - 0.29, var3, var5 - 0.29, var1 + 0.29, var3 + 1.8, var5 + 0.29);
      return MC.level.noCollision(MC.player, var7);
   }

   private TPLootModule.MoveResult method_449__TPLootModule_HKdMX8nUldzHZFCW_gsica2(ItemEntity var1) {
      double var2 = Math.floor(var1.getX()) + 0.5;
      double var4 = Math.floor(var1.getZ()) + 0.5;
      double var6 = this.к(var2, var4);
      if (var6 > 65.0) {
         if (this.method_32(250000000L)) {
            return TPLootModule.MoveResult.WAITING;
         } else {
            TPLootModule.LandingPosition var9 = this.method_449__TPLootModule_M3qvXqmPh64qWxoI_16suna6(var2, var4);
            if (var9 == null) {
               return TPLootModule.MoveResult.BLOCKED;
            } else {
               this.method_449__void(var9);
               return TPLootModule.MoveResult.MOVED;
            }
         }
      } else {
         TPLootModule.LandingPosition var8 = this.щ(var1.getX(), var1.getY(), var1.getZ());
         if (var8 == null) {
            return TPLootModule.MoveResult.BLOCKED;
         } else if (this.method_449__boolean(var8)) {
            return TPLootModule.MoveResult.REACHED;
         } else if (this.method_32(250000000L)) {
            return TPLootModule.MoveResult.WAITING;
         } else {
            this.method_449__void(var8);
            return TPLootModule.MoveResult.MOVED;
         }
      }
   }

   private TPLootModule.LandingPosition щ(double var1, double var3, double var5) {
      int var7 = Mth.floor(var1);
      int var8 = Mth.floor(var3) - 1;
      int var9 = Mth.floor(var5);
      TPLootModule.LandingPosition var10 = null;
      double var11 = Double.MAX_VALUE;

      for (int var13 = -1; var13 <= 1; var13++) {
         for (int var14 = -1; var14 <= 1; var14++) {
            int var15 = var7 + var13;
            int var16 = var9 + var14;
            double var17 = (double)var15 + 0.5;
            double var19 = (double)var16 + 0.5;
            if (this.method_449__boolean(var17, var19)) {
               for (int var21 = 2; var21 >= -8; var21--) {
                  int var22 = var8 + var21;
                  double var23 = (double)var22 + 1.0;
                  if (this.щ(var15, var22, var16)) {
                     double var25 = var17 - var1;
                     double var27 = var23 - var3;
                     double var29 = var19 - var5;
                     double var31 = var25 * var25 + var27 * var27 + var29 * var29;
                     if (!(var31 >= var11)) {
                        var11 = var31;
                        var10 = new TPLootModule.LandingPosition(var17, var23, var19);
                     }
                  }
               }
            }
         }
      }

      return var10;
   }

   private void Й(PlayerTickEvent var1) {
      if (MC.player != null && MC.level != null) {
         if (MC.player.getHealth() <= 0.0F) {
            if (this.л == null) {
               this.л = MC.player.position();
            }

            this.щС();
         } else if (this.л != null) {
            this.щ诶();
         } else {
            switch (this.З) {
               case SEARCH:
                  this.щО();
                  break;
               case RETURN:
                  this.щР();
                  break;
               case HOME:
                  this.щИ();
            }
         }
      }
   }

   private void щС() {
      this.З = TPLootModule.RouteKind.SEARCH;
      this.field_414__Vec3_1tpvibv = null;
      this.ЕЖ = false;
      this.Ш.clear();
      this.ща();
      this.ЕЭ = false;
      this.ЕЕ = 0L;
      this.ЕЗ = 0L;
      this.а.reset();
   }

   private static record LandingPosition(double x, double feetY, double z) {
   }

   private static enum MoveResult {
      WAITING,
      MOVED,
      REACHED,
      BLOCKED;
   }

   private static enum RouteKind {
      SEARCH,
      RETURN,
      HOME;
   }
}
