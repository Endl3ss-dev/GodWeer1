package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.util.StringUtil;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public class TargetPearlModule extends Module {
   private static final int З8 = 320;
   private static final double I = 0.0;
   private static final double ы = 0.0;
   private static final double ш = 0.0;
   private static final double ц = 0.0;
   private static final double ЕЕ = 0.0;
   private static final float Зl = 0.0F;
   private static final double ЕЗ = 0.0;
   private static final double ЕН = 0.0;
   private static final double ЕЩ = 0.0;
   private static final double field_415_430__double = 0.0;
   private final BooleanSetting onlyBehindTargetSetting;
   private final SliderSetting targetMemorySetting;
   private final SliderSetting minDistanceSetting;
   private final BooleanSetting compensateWithJumpSetting;
   private final BooleanSetting avoidEntitiesSetting;
   private final BooleanSetting considerWaterSetting;
   private final BooleanSetting autoTrapSetting;
   private final ModeSetting trapTypeSetting;
   private final Set<Integer> Р;
   private final Set<Integer> field_437__Set_i9etj6;
   private UUID Н;
   private long field_415_430__long;
   private boolean ЕТ;
   private boolean ЕЧ;
   private int Зю;
   private Vec3 field_437__Vec3_1tpvibv;
   private int Зм;
   private boolean Ев;
   private Vec3 р;
   private UUID Щ;
   private long Ес;
   private final RateLimitedRotationStrategy rateLimitedRotationStrategy;
   private TargetPearlModule.ThrowContext field_417__TargetPearlModule_r0fBt0vkVGQ7h3QJ_8z2v3b;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<PlayerPositionCorrectionEvent> playerPositionCorrectionEventListener;
   private final EventListener<PlayerSyncEvent.Post> postListener;
   private final EventListener<MovementInputEvent> movementInputEventListener;
   private static final String MODULE_NAME = new String("TargetPearl");
   private static final String MODULE_DESCRIPTION = new String("Кидает пёрл в траекторию чужого эндер жемчуга");
   private static final String ЩЦЫ = new String("Только за таргетом");
   private static final String ЩЦ诶 = new String("Память таргета");
   private static final float ЩЦБ = 12.0F;
   private static final float ЩЦ西 = 30.0F;
   private static final String ЩЦК = new String("Минимальная дистанция");
   private static final float ЩЦ弟 = 10.0F;
   private static final float ЩЦО = 8.0F;
   private static final float ЩЦВ = 20.0F;
   private static final String ЩЦЬ = new String("Компенсировать прыжком");
   private static final String ЩЦУ = new String("Не кидать в энтити");
   private static final String ЩЦб = new String("Учитывать воду");
   private static final String ЩЦС = new String("Авто ловушка");
   private static final String ЩЦд = new String("Тип ловушки");
   private static final String ЩЦИ = new String("Эндер Ловушка");
   private static final String ЩЦ9 = new String("Ловушка");
   private static final String ЩЦк = new String("Любая");
   private static final int ЩЦ3 = Integer.MAX_VALUE;
   private static final double ЩЦ衣 = 0.35;
   private static final String ЩЦХ = new String("Легитный");
   private static final double ЩЦ1 = 0.35;
   private static final double ЩЦн = 0.5;
   private static final float ЩЦ_ = 0.5F;
   private static final float ЩЦ0 = 0.5F;
   private static final long ЩЦу = 4000L;
   private static final double ЩЦI = 25.0;
   private static final long ЩЦы = 1500L;
   private static final float ЩЦш = 6.0F;
   private static final String ЩЦц = new String("ender");
   private static final String Щ4Е = new String("trap");
   private static final String Щ4З = new String("Эндер Ловушка");
   private static final String Щ4Н = new String("Ловушка");
   private static final String Щ4Щ = new String("\\s+");
   private static final String Щ4а = new String(" ");
   private static final String Щ4с = new String("эндер ловушка");
   private static final String Щ4х = new String("ender");
   private static final String Щ4必 = new String("ловушка");
   private static final String Щ4П = new String("trap");
   private static final double Щ4ф = 0.25;
   private static final float Щ4л = 25.0F;
   private static final float Щ4Д = 25.0F;
   private static final float Щ4Ш = 0.35F;
   private static final float Щ4Р = 25.0F;
   private static final float Щ4з = 25.0F;
   private static final float Щ4р = 0.35F;
   private static final float Щ4Г = -70.0F;
   private static final float Щ4т = 70.0F;
   private static final float Щ4А = -70.0F;
   private static final float Щ4г = 70.0F;
   private static final float Щ4Ж = -90.0F;
   private static final float Щ4Э = 90.0F;
   private static final float Щ4Й = -90.0F;
   private static final float Щ4Ф = 90.0F;
   private static final float Щ4Ю = -0.6F;
   private static final float Щ4ъ = 0.6F;
   private static final float Щ4Л = 0.1F;
   private static final float Щ4O = 0.05F;
   private static final double Щ4Т = 1.75;
   private static final double Щ4Ч = 3.5;
   private static final float Щ4в = -90.0F;
   private static final float Щ4ж = 90.0F;
   private static final double Щ4щ = 1.0E-4;
   private static final double Щ47 = 3.0;
   private static final double Щ4l = 2.0;
   private static final double Щ4о = 0.8;
   private static final double Щ4Ъ = 0.99;
   private static final double Щ4й = -0.03;
   private static final double Щ4Я = 0.1;
   private static final float Щ4Ц = (float) (Math.PI / 180.0);
   private static final float Щ44 = (float) (Math.PI / 180.0);
   private static final double Щ4я = 1.5;
   private static final double Щ45 = 0.1;
   private static final double Щ4э = 0.8;
   private static final double Щ42 = 0.99;
   private static final double Щ46 = -0.03;
   private static final double Щ48 = 1.3;
   private static final double Щ4ю = Double.MAX_VALUE;
   private static final double Щ4м = 0.3;
   private static final double Щ4ь = 1.0E-4;
   private static final double Щ4и = 3.0;
   private static final double Щ4е = 2.0;
   private static final double Щ4М = 256.0;
   private static final double Щ4ч = 256.0;
   private static final double Щ4п = 1.0E-4;
   private static final double Щ4Ы = 6.0;
   private static final double Щ4诶 = 4.0;
   private static final double Щ4Б = 64.0;
   private static final float Щ4西 = 1000.0F;
   private static final double Щ4К = 0.1;
   private static final double Щ4弟 = 0.42;

   private float method_428__float() {
      ModuleRegistry var1 = DimasikClient.getInstance().getManagers().getModules();
      return var1.getRwHelper() != null ? var1.getRwHelper().шТ() : 6.0F;
   }

   private Vec3 О() {
      return new Vec3(MC.player.getX(), MC.player.getEyeY() - 0.1, MC.player.getZ());
   }

   private void l7() {
      LivingEntity var1 = this.method_41c__LivingEntity_2zo57r();
      if (var1 != null && var1.isAlive()) {
         this.Н = var1.getUUID();
         this.field_415_430__long = System.currentTimeMillis();
      }
   }

   private boolean method_410__boolean(ThrownEnderpearl var1, Vec3 var2) {
      Vec3 var3 = this.method_410__Vec3_1tpvibv(var1);
      double var4 = var2.x - var3.x;
      double var6 = var2.z - var3.z;
      return Math.sqrt(var4 * var4 + var6 * var6) >= (double)this.minDistanceSetting.getValue().floatValue();
   }

   private static String А(ItemStack var0) {
      if (var0 != null && !var0.isEmpty() && var0.is(Items.HEART_OF_THE_SEA)) {
         String var1 = StringUtil.stripColor(var0.getHoverName().getString()).toLowerCase(Locale.ROOT).replace('ё', 'е').replaceAll(Щ4Щ, Щ4а).trim();
         if (var1.equals(Щ4с)) {
            return Щ4х;
         } else {
            return var1.equals(Щ4必) ? Щ4П : null;
         }
      } else {
         return null;
      }
   }

   private LivingEntity method_41c__LivingEntity_2zo57r() {
      AttackAuraModule var1 = DimasikClient.getInstance().getManagers().getModules().getAttackAura();
      return var1 != null && var1.isEnabled() ? var1.method_420__LivingEntity_2zo57r() : null;
   }

   @Override
   public void onEnable() {
      this.l3();
   }

   private void method_410__void(ThrownEnderpearl var1, Vec3 var2) {
      TargetPearlModule.RotationState var3 = this.А(this.О(), this.А(false), var2);
      TargetPearlModule.RotationState var4 = this.compensateWithJumpSetting.getValue() && MC.player.onGround() ? this.А(this.О(), this.А(true), var2) : null;
      TargetPearlModule.RotationState var5 = this.А(var3, var4);
      if (var5 == null) {
         var5 = this.А(var2);
      }

      if (var5 != null) {
         if (this.avoidEntitiesSetting.getValue() && var5.х7 && var5.аР > 0.35) {
            TargetPearlModule.RotationState var6 = this.А(this.О(), this.А(false), var2);
            if (var6 != null && !var6.х7) {
               var5 = var6;
            } else if (var5.х7) {
               return;
            }
         }

         if (var5.хщ && this.compensateWithJumpSetting.getValue() && MC.player.onGround()) {
            this.Р.add(var1.getId());
            this.Зю = var1.getId();
            this.field_437__Vec3_1tpvibv = var2;
            this.ЕТ = true;
            this.Зм = 0;
            this.l诶();
            this.O(true);
         } else if (this.А(var2, (LivingEntity)null)) {
            this.Р.add(var1.getId());
         }
      }
   }

   private Vec3 А(Vec3 var1, Vec3 var2) {
      AABB var3 = new AABB(var1, var2).inflate(1.3);
      List<Entity> var4 = MC.level.getEntities(MC.player, var3, this::l);
      if (var4.isEmpty()) {
         return null;
      } else {
         Vec3 var5 = null;
         double var6 = Double.MAX_VALUE;

         for (Entity var9 : var4) {
            Optional<Vec3> var10 = var9.getBoundingBox().inflate(0.3).clip(var1, var2);
            if (!var10.isEmpty()) {
               double var11 = var1.distanceToSqr(var10.get());
               if (!(var11 >= var6)) {
                  var5 = var10.get();
                  var6 = var11;
               }
            }
         }

         return var5;
      }
   }

   private Entity method_410__Entity_vffyji(ThrownEnderpearl var1) {
      Entity var2 = var1.getOwner();
      if (var2 != null) {
         return var2;
      } else {
         Vec3 var3 = var1.position();
         Vec3 var4 = var1.getDeltaMovement();
         Vec3 var5 = var4.lengthSqr() < 1.0E-4 ? var3 : var3.subtract(var4.normalize().scale(Math.min(3.0, var4.length() * 2.0)));
         Player var6 = null;
         double var7 = 256.0;

         for (Player var10 : MC.level.players()) {
            if (var10 != MC.player && var10.isAlive()) {
               double var11 = var10.distanceToSqr(var5);
               if (var11 < var7) {
                  var7 = var11;
                  var6 = var10;
               }
            }
         }

         return var6;
      }
   }

   private Vec3 А(boolean var1) {
      Vec3 var2 = MC.player.getDeltaMovement();
      if (var1) {
         return new Vec3(var2.x, 0.42, var2.z);
      } else {
         return MC.player.onGround() ? new Vec3(var2.x, 0.0, var2.z) : var2;
      }
   }

   private void 衣(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundAddEntityPacket var2 && var2.getType() == EntityTypes.ENDER_PEARL) {
         this.field_437__Set_i9etj6.add(var2.getId());
      }
   }

   private TargetPearlModule.Destination А(Vec3 var1, Vec3 var2, float var3, float var4, boolean var5) {
      float var6 = var3 * (float) (Math.PI / 180.0);
      float var7 = var4 * (float) (Math.PI / 180.0);
      Vec3 var8 = new Vec3(
            (double)(-Mth.sin((double)var6) * Mth.cos((double)var7)), (double)(-Mth.sin((double)var7)), (double)(Mth.cos((double)var6) * Mth.cos((double)var7))
         )
         .normalize();
      Vec3 var9 = var1;
      Vec3 var10 = var8.scale(1.5).add(var2);

      for (int var11 = 0; var11 < 320; var11++) {
         Vec3 var12 = var9;
         var9 = var9.add(var10);
         if (var5) {
            Vec3 var13 = this.А(var12, var9);
            if (var13 != null) {
               return new TargetPearlModule.Destination(var13, true);
            }
         }

         BlockHitResult var16 = MC.level.clip(new ClipContext(var12.add(0.0, 0.1, 0.0), var9, Block.COLLIDER, Fluid.NONE, MC.player));
         if (var16.getType() != Type.MISS) {
            return new TargetPearlModule.Destination(var16.getLocation(), false);
         }

         double var14 = this.М(var9) ? 0.8 : 0.99;
         var10 = var10.scale(var14).add(0.0, -0.03, 0.0);
      }

      return new TargetPearlModule.Destination(var9, false);
   }

   @Override
   public void onDisable() {
      this.l3();
   }

   private void lщ() {
      this.Зм++;
      if (this.considerWaterSetting.getValue() && this.юЭ()) {
         this.lЫ();
      } else if (MC.player.onGround()) {
         this.l诶();
         if (this.Зм > 6) {
            this.lЫ();
         }
      } else {
         this.lВ();
         Vec3 var1 = this.field_437__Vec3_1tpvibv;
         if (MC.level.getEntity(this.Зю) instanceof ThrownEnderpearl var3) {
            Vec3 var4 = this.l(var3);
            if (var4 != null) {
               var1 = var4;
            }
         }

         TargetPearlModule.RotationState var5 = this.А(this.О(), this.А(false), var1);
         if (var5 == null) {
            var5 = this.А(var1);
         }

         if (var5 == null) {
            this.lЫ();
         } else {
            this.ЕТ = false;
            this.Зю = -1;
            this.field_437__Vec3_1tpvibv = null;
            if (!this.А(var1, (LivingEntity)null)) {
               this.lЫ();
            }
         }
      }
   }

   private void lН() {
      TargetPearlModule.ThrowContext var1 = this.field_417__TargetPearlModule_r0fBt0vkVGQ7h3QJ_8z2v3b;
      if (var1.field_414__LocalPlayer_w4tbgu != MC.player || var1.O != MC.level || !this.ю6() || MC.gui.screen() != null || ++var1.必и > 100) {
         this.lТ();
      } else if (InventoryActionPause.Ц(this)) {
         if (var1.аЙ) {
            DimasikClient.getInstance().getManagers().getModules().getGuiMove().в(this);
         }

         if (var1.必ь > 0) {
            var1.必ь--;
         } else {
            if (var1.З == TargetPearlModule.ThrowPhase.EQUIP) {
               if (var1.аЙ && FlightMovementHelper.method_37_42d()) {
                  return;
               }

               int var2 = var1.field_414__LivingEntity_2zo57r == null ? TrackedInventoryActions.findItemMenuSlot(Items.ENDER_PEARL) : this.method_8bf6__int();
               if (var2 != var1.必8) {
                  this.lТ();
                  return;
               }

               if (TrackedInventoryActions.isHotbarMenuSlot(var2)) {
                  this.к(TrackedInventoryActions.toInventorySlot(var2));
               } else {
                  var1.Ш = MC.player.getInventory().getItem(var1.必ю).copy();
                  var1.Р = MC.player.inventoryMenu.getSlot(var2).getItem().copy();
                  TrackedInventoryActions.swapWithHotbar(var1.必ю, var2);
                  var1.аФ = true;
               }

               var1.З = TargetPearlModule.ThrowPhase.AIM;
               var1.必ь = var1.必м;
            } else {
               if (var1.З == TargetPearlModule.ThrowPhase.RESTORE) {
                  this.А(var1);
                  var1.З = TargetPearlModule.ThrowPhase.FINISH;
                  var1.必ь = var1.必м;
                  return;
               }

               if (var1.З == TargetPearlModule.ThrowPhase.FINISH) {
                  this.lТ();
                  return;
               }
            }

            if (var1.З == TargetPearlModule.ThrowPhase.AIM) {
               TargetPearlModule.RotationState var4;
               if (var1.field_414__LivingEntity_2zo57r == null) {
                  if (this.considerWaterSetting.getValue() && this.юЭ()) {
                     this.lТ();
                     return;
                  }

                  var4 = this.А(this.О(), this.А(false), var1.Ь);
                  if (var4 == null) {
                     var4 = this.А(var1.Ь);
                  }

                  if (var4 == null || this.avoidEntitiesSetting.getValue() && var4.х7 && var4.аР > 0.35) {
                     this.lТ();
                     return;
                  }
               } else {
                  if (!var1.field_414__LivingEntity_2zo57r.isAlive()
                     || var1.field_414__LivingEntity_2zo57r.level() != MC.level
                     || MC.player.distanceTo(var1.field_414__LivingEntity_2zo57r) > this.method_428__float()) {
                     this.lТ();
                     return;
                  }

                  Vec3 var3 = var1.field_414__LivingEntity_2zo57r
                     .position()
                     .add(0.0, (double)var1.field_414__LivingEntity_2zo57r.getBbHeight() * 0.5, 0.0)
                     .subtract(MC.player.getEyePosition());
                  var4 = new TargetPearlModule.RotationState(
                     (float)Math.toDegrees(Math.atan2(-var3.x, var3.z)),
                     (float)(-Math.toDegrees(Math.atan2(var3.y, Math.hypot(var3.x, var3.z)))),
                     0.0,
                     false,
                     false
                  );
               }

               var1.必К = var4.Дч;
               var1.必弟 = var4.Дп;
               this.rateLimitedRotationStrategy.setAngles(var4.Дч, var4.Дп);
               RotationRequestManager var5 = DimasikClient.getInstance().getManagers().getRotationRequests();
               if (var5.request(this.rateLimitedRotationStrategy, 4, 25)) {
                  DimasikClient.getInstance().getServices().getRequestedRotationService().cacheStrategy(this.rateLimitedRotationStrategy);
                  var1.必е = MC.player.tickCount;
               }
            }
         }
      }
   }

   private TargetPearlModule.RotationState А(Vec3 var1) {
      Vec3 var2 = this.О();
      Vec3 var3 = var1.subtract(var2);
      float var4 = (float)Math.toDegrees(Math.atan2(-var3.x, var3.z));
      double var5 = Math.sqrt(var3.x * var3.x + var3.z * var3.z);
      float var7 = (float)(-Math.toDegrees(Math.atan2(var3.y, var5)));
      TargetPearlModule.RotationState var8 = null;

      for (float var9 = var7 - 25.0F; var9 <= var7 + 25.0F; var9 += 0.35F) {
         TargetPearlModule.RotationState var10 = this.А(var2, this.А(false), var1, var4, var9);
         if (var10 != null && (!this.avoidEntitiesSetting.getValue() || !var10.х7) && (var8 == null || var10.аР < var8.аР)) {
            var8 = var10;
         }
      }

      if (var8 != null) {
         return var8.ж(false);
      } else {
         for (float var11 = var7 - 25.0F; var11 <= var7 + 25.0F; var11 += 0.35F) {
            TargetPearlModule.RotationState var12 = this.А(var2, this.А(false), var1, var4, var11);
            if (var12 != null && (var8 == null || var12.аР < var8.аР)) {
               var8 = var12;
            }
         }

         return var8 == null ? null : var8.ж(false);
      }
   }

   private void l(PlayerPositionCorrectionEvent var1) {
      if (this.Ев) {
         this.lЩ();
      }
   }

   private TargetPearlModule.RotationState А(Vec3 var1, Vec3 var2, Vec3 var3, float var4, float var5) {
      TargetPearlModule.Destination var6 = this.А(var1, var2, var4, var5, true);
      return var6 == null ? null : new TargetPearlModule.RotationState(var4, Mth.clamp(var5, -90.0F, 90.0F), var6.Еь.distanceTo(var3), false, var6.фы);
   }

   private int method_8bf6__int() {
      int var1 = -1;
      int var2 = -1;

      for (int var3 = 0; var3 < MC.player.getInventory().getNonEquipmentItems().size(); var3++) {
         ItemStack var4 = (ItemStack)MC.player.getInventory().getNonEquipmentItems().get(var3);
         String var5 = А(var4);
         if (var5 != null) {
            int var6 = var3 < 9 ? var3 + 36 : var3;
            if (var5.equals(ЩЦц)) {
               var2 = var6;
            } else if (var5.equals(Щ4Е)) {
               var1 = var6;
            }
         }
      }

      if (this.trapTypeSetting.is(Щ4З)) {
         return var2;
      } else if (this.trapTypeSetting.is(Щ4Н)) {
         return var1;
      } else {
         return var2 != -1 ? var2 : var1;
      }
   }

   private void М(PlayerSyncEvent.Post var1) {
      TargetPearlModule.ThrowContext var2 = this.field_417__TargetPearlModule_r0fBt0vkVGQ7h3QJ_8z2v3b;
      if (var2 != null
         && var2.З == TargetPearlModule.ThrowPhase.AIM
         && var2.必ь <= 0
         && this.ю6()
         && var2.field_414__LocalPlayer_w4tbgu == MC.player
         && var2.O == MC.level
         && MC.gui.screen() == null
         && !MC.player.isUsingItem()
         && var2.必е == MC.player.tickCount
         && !var1.isCancelled()
         && var1.isConnectionOpen()
         && DimasikClient.getInstance().getManagers().getRotationRequests().getActiveStrategy() == this.rateLimitedRotationStrategy
         && !(Math.abs(Mth.wrapDegrees(var1.getYaw() - var2.必К)) > 0.5F)
         && !(Math.abs(var1.getPitch() - var2.必弟) > 0.5F)) {
         ItemStack var3 = MC.player.getMainHandItem();
         int var4 = TrackedInventoryActions.isHotbarMenuSlot(var2.必8) ? TrackedInventoryActions.toInventorySlot(var2.必8) : var2.必ю;
         if (MC.player.getInventory().selected == var4 && (var2.field_414__LivingEntity_2zo57r == null ? var3.is(Items.ENDER_PEARL) : А(var3) != null)) {
            if (MC.player.getCooldowns().isOnCooldown(var3)) {
               this.lТ();
            } else {
               var2.З = TargetPearlModule.ThrowPhase.RESTORE;
               var2.必ь = var2.必м;

               try {
                  boolean var5 = MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND).consumesAction();
                  if (var5 && var2.field_414__LivingEntity_2zo57r == null && this.autoTrapSetting.getValue()) {
                     this.е(var2.Ь);
                  }
               } finally {
                  DimasikClient.getInstance().getManagers().getRotationRequests().complete(this.rateLimitedRotationStrategy);
                  if (!var2.аЙ) {
                     this.lТ();
                  }
               }
            }
         } else {
            this.lТ();
         }
      }
   }

   private boolean А(ThrownEnderpearl var1, LivingEntity var2) {
      Vec3 var3 = var1.position();
      Vec3 var4 = var1.getDeltaMovement();
      if (var2.distanceToSqr(var3) <= 256.0) {
         return true;
      } else if (var4.lengthSqr() < 1.0E-4) {
         return false;
      } else {
         Vec3 var5 = var3.subtract(var4.normalize().scale(Math.min(6.0, var4.length() * 4.0)));
         return var2.distanceToSqr(var5) <= 64.0;
      }
   }

   private LivingEntity А() {
      if (this.Щ != null) {
         for (Player var2 : MC.level.players()) {
            if (var2.getUUID().equals(this.Щ) && var2.isAlive() && !var2.isSpectator()) {
               return var2;
            }
         }

         if (this.А(this.Щ) instanceof LivingEntity var4 && var4.isAlive() && !var4.isSpectator()) {
            return var4;
         }
      }

      return this.l();
   }

   private boolean method_410__boolean(ThrownEnderpearl var1) {
      Entity var2 = this.method_410__Entity_vffyji(var1);
      if (var2 == MC.player) {
         return false;
      } else if (var2 != null && DimasikClient.getInstance().getManagers().getFriends().containsName(var2.getName().getString())) {
         return false;
      } else if (!this.onlyBehindTargetSetting.getValue()) {
         return true;
      } else {
         LivingEntity var3 = this.l();
         if (var3 == null) {
            return false;
         } else {
            return var2 == null ? this.А(var1, var3) : var2 == var3 || var2.getUUID().equals(var3.getUUID());
         }
      }
   }

   private TargetPearlModule.RotationState А(Vec3 var1, Vec3 var2, Vec3 var3) {
      double var4 = var3.x - var1.x;
      double var6 = var3.z - var1.z;
      float var8 = (float)Math.toDegrees(Math.atan2(-var4, var6));
      TargetPearlModule.RotationState var9 = null;

      for (float var10 = -70.0F; var10 <= 70.0F; var10++) {
         TargetPearlModule.RotationState var11 = this.А(var1, var2, var3, var8, var10);
         if (var11 != null && (!this.avoidEntitiesSetting.getValue() || !var11.х7) && (var9 == null || var11.аР < var9.аР)) {
            var9 = var11;
         }
      }

      if (var9 == null) {
         for (float var15 = -70.0F; var15 <= 70.0F; var15++) {
            TargetPearlModule.RotationState var17 = this.А(var1, var2, var3, var8, var15);
            if (var17 != null && (var9 == null || var17.аР < var9.аР)) {
               var9 = var17;
            }
         }
      }

      if (var9 == null) {
         return null;
      } else {
         float var16 = Mth.clamp(var9.Дп - 1.0F, -90.0F, 90.0F);
         float var18 = Mth.clamp(var9.Дп + 1.0F, -90.0F, 90.0F);

         for (float var12 = var16; var12 <= var18; var12 += 0.05F) {
            for (float var13 = -0.6F; var13 <= 0.6F; var13 += 0.1F) {
               TargetPearlModule.RotationState var14 = this.А(var1, var2, var3, var8 + var13, var12);
               if (var14 != null && (!this.avoidEntitiesSetting.getValue() || !var14.х7) && (var9 == null || var14.аР < var9.аР)) {
                  var9 = var14;
               }
            }
         }

         if (var9 == null) {
            return null;
         } else if (var9.аР > 1.75) {
            return var9.аР < 3.5 ? var9 : null;
         } else {
            return var9;
         }
      }
   }

   private boolean А(Vec3 var1, LivingEntity var2) {
      if (this.field_417__TargetPearlModule_r0fBt0vkVGQ7h3QJ_8z2v3b == null && this.ю6() && MC.gui.screen() == null) {
         int var3 = var2 == null ? TrackedInventoryActions.findItemMenuSlot(Items.ENDER_PEARL) : this.method_8bf6__int();
         if (var3 != -1 && InventoryActionPause.Ц(this)) {
            GuiMoveModule var4 = DimasikClient.getInstance().getManagers().getModules().getGuiMove();
            boolean var5 = !TrackedInventoryActions.isHotbarMenuSlot(var3) && var4.getSwapModeSetting().is(ЩЦХ);
            this.field_417__TargetPearlModule_r0fBt0vkVGQ7h3QJ_8z2v3b = new TargetPearlModule.ThrowContext(
               var1, var2, var3, var5, var5 ? var4.getStopTicksSetting().getValue().intValue() : 0
            );
            if (var5) {
               var4.в(this);
            }

            this.O(true);
            this.lВ();
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void O(boolean var1) {
      AttackAuraModule var2 = DimasikClient.getInstance().getManagers().getModules().getAttackAura();
      if (var2 != null) {
         var2.Пе(var1);
      }
   }

   private boolean l(Entity var1) {
      if (var1 != null && var1 != MC.player && var1.isAlive() && !var1.isSpectator()) {
         return var1 instanceof ThrownEnderpearl ? false : var1.canBeHitByProjectile();
      } else {
         return false;
      }
   }

   private void lЩ() {
      if (this.Ев) {
         if (this.autoTrapSetting.getValue() && ReallyWorldSpecialItems.必().В1()) {
            if (System.currentTimeMillis() > this.Ес) {
               this.lЯ();
            } else if (this.р == null || !(MC.player.distanceToSqr(this.р) > 25.0)) {
               LivingEntity var1 = this.А();
               if (var1 != null && var1.isAlive()) {
                  float var2 = this.method_428__float();
                  if (!(MC.player.distanceTo(var1) > var2) && this.l(var1)) {
                     this.lЯ();
                  }
               } else if (System.currentTimeMillis() + 1500L > this.Ес) {
                  this.lЯ();
               }
            }
         } else {
            this.lЯ();
         }
      }
   }

   private void lЯ() {
      this.Ев = false;
      this.р = null;
      this.Щ = null;
      this.Ес = 0L;
   }

   private Vec3 method_410__Vec3_1tpvibv(ThrownEnderpearl var1) {
      Entity var2 = this.method_410__Entity_vffyji(var1);
      if (var2 != null) {
         return var2.position();
      } else {
         Vec3 var3 = var1.position();
         Vec3 var4 = var1.getDeltaMovement();
         return var4.lengthSqr() < 1.0E-4 ? var3 : var3.subtract(var4.normalize().scale(Math.min(3.0, var4.length() * 2.0)));
      }
   }

   private Entity А(UUID var1) {
      for (Entity var3 : MC.level.entitiesForRendering()) {
         if (var3.getUUID().equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   private void е(Vec3 var1) {
      if (ReallyWorldSpecialItems.必().В1() && this.method_8bf6__int() != -1) {
         LivingEntity var2 = this.l();
         this.Ев = true;
         this.р = var1;
         this.Щ = var2 != null ? var2.getUUID() : this.Н;
         this.Ес = System.currentTimeMillis() + 4000L;
      }
   }

   private void lВ() {
      if (this.ЕЧ) {
         MC.options.keyJump.setDown(false);
         this.ЕЧ = false;
      }
   }

   private boolean А(TargetPearlModule.ThrowContext var1) {
      if (var1.field_414__LocalPlayer_w4tbgu != MC.player || var1.O != MC.level) {
         return true;
      } else if (!this.ю6()) {
         return !var1.аФ;
      } else {
         if (var1.аФ) {
            ItemStack var2 = MC.player.inventoryMenu.getSlot(var1.必8).getItem();
            ItemStack var3 = MC.player.getInventory().getItem(var1.必ю);
            if (ItemStack.matches(var2, var1.Ш) && (var3.isEmpty() || ItemStack.isSameItemSameComponents(var3, var1.Р))) {
               TrackedInventoryActions.swapWithHotbar(var1.必ю, var1.必8);
            }

            var1.аФ = false;
         }

         this.к(var1.必ю);
         return true;
      }
   }

   private boolean l(LivingEntity var1) {
      return this.А((Vec3)null, var1);
   }

   private void l诶() {
      MC.options.keyJump.setDown(true);
      this.ЕЧ = true;
   }

   private boolean М(Vec3 var1) {
      BlockPos var2 = BlockPos.containing(var1);
      FluidState var3 = MC.level.getFluidState(var2);
      return var3.is(FluidTags.WATER) && (double)var3.getHeight(MC.level, var2) > 0.0;
   }

   private void с(PlayerTickEvent var1) {
      if (MC.player != null && MC.level != null) {
         this.l7();
         this.Р.removeIf(var0 -> !(MC.level.getEntity(var0) instanceof ThrownEnderpearl));
         this.field_437__Set_i9etj6.removeIf(var1x -> this.Р.contains(var1x));
         if (this.field_417__TargetPearlModule_r0fBt0vkVGQ7h3QJ_8z2v3b != null) {
            this.lН();
         } else if (this.ЕТ) {
            this.lщ();
         } else {
            this.lИ();
            this.lЩ();
         }
      } else {
         this.l3();
      }
   }

   private void l3() {
      this.lТ();
      this.lЫ();
      this.lЯ();
      this.Р.clear();
      this.field_437__Set_i9etj6.clear();
      this.Н = null;
      this.field_415_430__long = 0L;
   }

   private void lЫ() {
      this.lВ();
      this.O(false);
      this.ЕТ = false;
      this.Зю = -1;
      this.field_437__Vec3_1tpvibv = null;
      this.Зм = 0;
   }

   private TargetPearlModule.RotationState А(TargetPearlModule.RotationState var1, TargetPearlModule.RotationState var2) {
      if (var1 != null && var2 != null) {
         return var2.аР + 0.25 < var1.аР ? var2.ж(true) : var1.ж(false);
      } else if (var2 != null) {
         return var2.ж(true);
      } else {
         return var1 == null ? null : var1.ж(false);
      }
   }

   private Vec3 l(ThrownEnderpearl var1) {
      Vec3 var2 = var1.position();
      Vec3 var3 = var1.getDeltaMovement();

      for (int var4 = 0; var4 < 320; var4++) {
         Vec3 var5 = var2;
         var2 = var2.add(var3);
         var3 = var3.scale(var1.isInWater() ? 0.8 : 0.99).add(0.0, -0.03, 0.0);
         BlockHitResult var6 = MC.level.clip(new ClipContext(var5.add(0.0, 0.1, 0.0), var2, Block.COLLIDER, Fluid.NONE, MC.player));
         if (var6.getType() == Type.BLOCK) {
            return var6.getLocation();
         }
      }

      return var2;
   }

   public TargetPearlModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
      this.onlyBehindTargetSetting = new BooleanSetting(ЩЦЫ, true);
      this.targetMemorySetting = new SliderSetting(ЩЦ诶, 12.0F, 1.0F, 30.0F).withStep(1.0F).visibleWhen(this.onlyBehindTargetSetting::getValue);
      this.minDistanceSetting = new SliderSetting(ЩЦК, 10.0F, 8.0F, 20.0F).withStep(1.0F);
      this.compensateWithJumpSetting = new BooleanSetting(ЩЦЬ, true);
      this.avoidEntitiesSetting = new BooleanSetting(ЩЦУ, true);
      this.considerWaterSetting = new BooleanSetting(ЩЦб, true);
      this.autoTrapSetting = new BooleanSetting(ЩЦС, false);
      this.trapTypeSetting = new ModeSetting(ЩЦд, new SettingOption(ЩЦИ), new SettingOption(ЩЦ9), new SettingOption(ЩЦк))
         .visibleWhen(this.autoTrapSetting::getValue);
      this.Р = new HashSet<>();
      this.field_437__Set_i9etj6 = new HashSet<>();
      this.Зю = -1;
      this.rateLimitedRotationStrategy = new RateLimitedRotationStrategy();
      this.playerTickEventListener = this::с;
      this.packetReceiveEventListener = this::衣;
      this.playerPositionCorrectionEventListener = this::l;
      this.postListener = this::М;
      this.movementInputEventListener = new EventListener<MovementInputEvent>() {
         {
            Objects.requireNonNull(TargetPearlModule.this);
         }

         public void onEvent(MovementInputEvent event) {
            this.handleEvent(event);
         }

         public void handleEvent(MovementInputEvent event) {
            if (TargetPearlModule.this.field_417__TargetPearlModule_r0fBt0vkVGQ7h3QJ_8z2v3b != null
               && TargetPearlModule.this.field_417__TargetPearlModule_r0fBt0vkVGQ7h3QJ_8z2v3b.аЙ) {
               event.setForwardPressed(false);
               event.setBackwardPressed(false);
               event.setLeftPressed(false);
               event.setRightPressed(false);
               event.setJumping(false);
               event.setSprinting(false);
               event.setForwardImpulse(0.0F);
               event.setLeftImpulse(0.0F);
            }
         }

         @Override
         public int getPriority() {
            return -1100;
         }
      };
      this.addSettings(
         new Setting[]{
            this.onlyBehindTargetSetting,
            this.targetMemorySetting,
            this.minDistanceSetting,
            this.compensateWithJumpSetting,
            this.avoidEntitiesSetting,
            this.considerWaterSetting,
            this.autoTrapSetting,
            this.trapTypeSetting
         }
      );
   }

   private void lТ() {
      boolean var1 = false;

      try {
         var1 = this.field_417__TargetPearlModule_r0fBt0vkVGQ7h3QJ_8z2v3b == null || this.А(this.field_417__TargetPearlModule_r0fBt0vkVGQ7h3QJ_8z2v3b);
      } finally {
         if (var1) {
            this.field_417__TargetPearlModule_r0fBt0vkVGQ7h3QJ_8z2v3b = null;
         } else {
            this.field_417__TargetPearlModule_r0fBt0vkVGQ7h3QJ_8z2v3b.З = TargetPearlModule.ThrowPhase.RESTORE;
            this.field_417__TargetPearlModule_r0fBt0vkVGQ7h3QJ_8z2v3b.必ь = 0;
         }

         DimasikClient.getInstance().getManagers().getRotationRequests().cancel(this.rateLimitedRotationStrategy);
         DimasikClient.getInstance().getServices().getRequestedRotationService().releaseStrategy(this.rateLimitedRotationStrategy);
         DimasikClient.getInstance().getManagers().getModules().getGuiMove().method_32(this);
         InventoryActionPause.Н(this);
         this.O(false);
      }
   }

   private void lИ() {
      if (TrackedInventoryActions.findItemMenuSlot(Items.ENDER_PEARL) != -1 && MC.gui.screen() == null && (!this.considerWaterSetting.getValue() || !this.юЭ())
         )
       {
         ThrownEnderpearl var1 = null;
         Vec3 var2 = null;
         int var3 = Integer.MAX_VALUE;

         for (Integer var5 : Set.copyOf(this.field_437__Set_i9etj6)) {
            Entity var12 = MC.level.getEntity(var5);
            if (var12 instanceof ThrownEnderpearl) {
               ThrownEnderpearl var7x = (ThrownEnderpearl)var12;
               this.field_437__Set_i9etj6.remove(var5);
               if (!this.Р.contains(var7x.getId()) && this.method_410__boolean(var7x)) {
                  Vec3 var8 = this.l(var7x);
                  if (var8 != null) {
                     if (this.method_410__boolean(var7x, var8)) {
                        var1 = var7x;
                        var2 = var8;
                        var3 = -1;
                        break;
                     }

                     this.Р.add(var7x.getId());
                  }
               }
            }
         }

         if (var1 == null) {
            for (Entity var10 : MC.level.entitiesForRendering()) {
               if (var10 instanceof ThrownEnderpearl) {
                  ThrownEnderpearl var11 = (ThrownEnderpearl)var10;
                  if (!this.Р.contains(var11.getId()) && this.method_410__boolean(var11)) {
                     Vec3 var12 = this.l(var11);
                     if (var12 != null) {
                        if (!this.method_410__boolean(var11, var12)) {
                           this.Р.add(var11.getId());
                        } else if (var11.tickCount < var3) {
                           var3 = var11.tickCount;
                           var1 = var11;
                           var2 = var12;
                        }
                     }
                  }
               }
            }
         }

         if (var1 != null && var2 != null) {
            this.method_410__void(var1, var2);
         }
      }
   }

   private void к(int var1) {
      MC.player.getInventory().selected = var1;
      TrackedInventoryActions.sendSelectedSlot(var1);
   }

   private boolean юЭ() {
      return MC.player.isUnderWater() || MC.player.isEyeInFluid(FluidTags.WATER);
   }

   private LivingEntity l() {
      LivingEntity var1 = this.method_41c__LivingEntity_2zo57r();
      if (var1 != null && var1.isAlive()) {
         return var1;
      } else if (this.Н == null) {
         return null;
      } else {
         long var2 = (long)Math.round(this.targetMemorySetting.getValue() * 1000.0F);
         if (System.currentTimeMillis() - this.field_415_430__long > var2) {
            this.Н = null;
            return null;
         } else {
            for (Player var5 : MC.level.players()) {
               if (var5.getUUID().equals(this.Н) && var5.isAlive() && !var5.isSpectator()) {
                  return var5;
               }
            }

            if (this.А(this.Н) instanceof LivingEntity var7 && var7.isAlive() && !var7.isSpectator()) {
               return var7;
            }

            return null;
         }
      }
   }

   private boolean ю6() {
      return MC.player != null
         && MC.level != null
         && MC.gameMode != null
         && MC.player.isAlive()
         && !MC.player.isRemoved()
         && !MC.player.isSpectator()
         && MC.player.containerMenu == MC.player.inventoryMenu
         && MC.player.inventoryMenu.getCarried().isEmpty();
   }

   private static final class Destination {
      private final Vec3 Еь;
      private final boolean фы;

      private Destination(Vec3 var1, boolean var2) {
         this.Еь = var1;
         this.фы = var2;
      }
   }

   private static final class RotationState {
      private final float Дч;
      private final float Дп;
      private final double аР;
      private final boolean хщ;
      private final boolean х7;

      private RotationState(float var1, float var2, double var3, boolean var5, boolean var6) {
         this.Дч = var1;
         this.Дп = var2;
         this.аР = var3;
         this.хщ = var5;
         this.х7 = var6;
      }

      private TargetPearlModule.RotationState ж(boolean var1) {
         return new TargetPearlModule.RotationState(this.Дч, this.Дп, this.аР, var1, this.х7);
      }
   }

   private final class ThrowContext {
      private final LocalPlayer field_414__LocalPlayer_w4tbgu;
      private final ClientLevel O;
      private final Vec3 Ь;
      private final LivingEntity field_414__LivingEntity_2zo57r;
      private final int 必8;
      private final int 必ю;
      private final boolean аЙ;
      private final int 必м;
      private TargetPearlModule.ThrowPhase З;
      private boolean аФ;
      private ItemStack Ш;
      private ItemStack Р;
      private int 必ь;
      private int 必и;
      private int 必е;
      private float 必К;
      private float 必弟;

      private ThrowContext(Vec3 var2, LivingEntity var3, int var4, boolean var5, int var6) {
         Objects.requireNonNull(TargetPearlModule.this);
         super();
         this.field_414__LocalPlayer_w4tbgu = MinecraftAccess.MC.player;
         this.O = MinecraftAccess.MC.level;
         this.必ю = MinecraftAccess.MC.player.getInventory().selected;
         this.З = TargetPearlModule.ThrowPhase.EQUIP;
         this.Ш = ItemStack.EMPTY;
         this.Р = ItemStack.EMPTY;
         this.必е = -1;
         this.Ь = var2;
         this.field_414__LivingEntity_2zo57r = var3;
         this.必8 = var4;
         this.аЙ = var5;
         this.必м = var6;
         this.必ь = var6;
      }
   }

   private static enum ThrowPhase {
      EQUIP,
      AIM,
      RESTORE,
      FINISH;
   }
}
