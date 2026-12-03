package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.UUID;
import java.util.function.Predicate;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction.Plane;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResult.Success;
import net.minecraft.world.InteractionResult.SwingSource;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.VoxelShape;

public class AnchorAuraModule extends Module {
   private static final double field_31 = 10.0;
   private static final int ЗЮ = 0;
   private static final int Зъ = 0;
   private static final int ЗЛ = 0;
   private static final int ЗO = 0;
   private static final double н = 0.0;
   private static final String MODULE_NAME = new String("AnchorAura");
   private static final String MODULE_DESCRIPTION = new String("Взрывает якорь возрождения рядом с целью");
   private static final float field_417_449__float = 0.0F;
   private static final float field_417_37__float = 0.0F;
   private static final int Зв = 0;
   private static final int Зж = 0;
   private static final int field_417_449__int = 0;
   private static final int field_417_37__int = 0;
   private static final boolean Еъ = false;
   private static final String Зьч = new String("Радиус цели");
   private static final float Зьп = 6.0F;
   private static final double field_5f = 0.0;
   private static final float ЗьЫ = 3.0F;
   private final SliderSetting targetRadiusSetting = new SliderSetting(Зьч, 6.0F, 3.0F, 12.0F).withStep(0.5F);
   private final SliderSetting placementRangeSetting;
   private final SliderSetting minTargetDamageSetting;
   private final SliderSetting maxSelfDamageSetting;
   private final SliderSetting phaseDelaySetting;
   private final SliderSetting predictionTicksSetting;
   private final BooleanSetting throughWallsSetting;
   private final BooleanSetting preventSuicideSetting;
   private final BooleanSetting legitClickSetting;
   private final BooleanSetting renderSetting;
   private final BooleanSetting logsSetting;
   private final Map<BlockPos, Integer> field_41b__Map_i9eozg;
   private final Deque<BlockPos> field_417__Deque_4djwhs;
   private final ElapsedTimer elapsedTimer;
   private final HotbarSlotLease hotbarSlotLease;
   private final PlacementRotationCoordinator placementRotationCoordinator;
   private final AnchorActionTicks anchorActionTicks;
   private AnchorAuraModule.ActionPhase field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr;
   private Player Н;
   private BlockPos а;
   private BlockPos field_441__BlockPos_8chxhf;
   private AnchorAuraModule.PendingAction field_417__AnchorAuraModule_nhd63yen6RskvR8T_18kgdec;
   private Vec3 Ш;
   private int Зl;
   private Vec3 Р;
   private int Зо;
   private int ЗЪ;
   private boolean ЕЛ;
   private BlockPos field_445__BlockPos_8chxhf;
   private int Зй;
   private String field_415_4f__String_10kvj7p;
   private int ЗЯ;
   private ClientLevel field_429__ClientLevel_1pssm9g;
   private Player field_429__Player_z1vgfo;
   private int ЗЦ;
   private int З4;
   private int Зя;
   private int З5;
   private int Зэ;
   private int З2;
   private boolean field_415_4f__boolean;
   private int З6;
   private UUID field_417__UUID_1wvzyt7;
   private CombatTargetSelector.Candidate field_417__K8ZM572a0y2KUlwg_WmnyAxmMkz3l5I0X_7i1vyo;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<PlayerSyncEvent> playerSyncEventListener;
   private final EventListener<PlayerSyncEvent.Post> postListener;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private static final float Зь诶 = 12.0F;
   private static final float ЗьБ = 0.5F;
   private static final String Зь西 = new String("Дальность постановки");
   private static final float ЗьК = 4.5F;
   private static final float Зь弟 = 3.0F;
   private static final float ЗьО = 6.0F;
   private static final float ЗьВ = 0.1F;
   private static final String ЗьЬ = new String("Мин. урон цели");
   private static final float ЗьУ = 6.0F;
   private static final float Зьб = 20.0F;
   private static final float ЗьС = 0.5F;
   private static final String Зьд = new String("Макс. урон себе");
   private static final float ЗьИ = 8.0F;
   private static final float Зь9 = 20.0F;
   private static final float Зьк = 0.5F;
   private static final String Зь3 = new String("Задержка фаз");
   private static final float Зь衣 = 50.0F;
   private static final float ЗьХ = 300.0F;
   private static final float Зь1 = 10.0F;
   private static final String Зьн = new String("Предикт (тики)");
   private static final float Зь_ = 3.0F;
   private static final float Зь0 = 8.0F;
   private static final String Зьу = new String("Через стены");
   private static final String ЗьI = new String("Анти-суицид");
   private static final String Зьы = new String("Легитный клик");
   private static final String Зьш = new String("Рендер");
   private static final String Зьц = new String("Логи");
   private static final String ЗиЕ = new String("модуль включён");
   private static final String ЗиЗ = new String("модуль выключен");
   private static final int ЗиН = Integer.MAX_VALUE;
   private static final String ЗиЩ = new String("(нет игрока)");
   private static final String Зиа = new String("air");
   private static final String Зис = new String("сменился мир");
   private static final String Зих = new String("сменился объект игрока");
   private static final String Зи必 = new String("нет игрока/мира или игрок мёртв");
   private static final String ЗиП = new String("использование предмета");
   private static final String Зиф = new String("открыт контейнер");
   private static final String Зил = new String("Aimbot отпускает лук");
   private static final float ЗиД = 50.0F;
   private static final String ЗиШ = new String("общая цель изменилась");
   private static final String ЗиР = new String("уступаем CrystalAura: её действие выгоднее");
   private static final String Зиз = new String("CrystalAura выгоднее по DPS");
   private static final String Зир = new String("нет общей цели с CrystalAura");
   private static final String ЗиГ = new String("цель умерла или вышла из радиуса");
   private static final String Зит = new String("расчётный урон по цели упал ниже минимума");
   private static final float ЗиА = 0.6F;
   private static final float Зиг = 50.0F;
   private static final String ЗиЖ = new String("в Незере якоря не взрываются");
   private static final String ЗиЭ = new String("нет подходящей цели в радиусе");
   private static final String ЗиЙ = new String("нет доступной позиции с допустимым уроном");
   private static final String ЗиФ = new String("PLACE_ANCHOR: якорь пропал из хотбара");
   private static final String ЗиЮ = new String("PLACE_GLOW: якорь пропал перед установкой светокамня");
   private static final String Зиъ = new String("PLACE_GLOW: нет валидной glow-позиции → DETONATE без щита");
   private static final String ЗиЛ = new String("якорь исчез перед подрывом");
   private static final String ЗиO = new String("DETONATE анти-суицид: урон=%.1f лимит=%.1f");
   private static final String ЗиТ = new String("DETONATE заблокирован анти-суицидом (%.1f > %.1f)");
   private static final String ЗиЧ = new String("анти-суицид: нет безопасного варианта");
   private static final float Зив = 0.6F;
   private static final String Зиж = new String("урон по цели с лучами=%.1f");
   private static final String Зищ = new String(" (небезопасно, анти-суицид подождёт)");
   private static final String Зи7 = new String(" (урон себе %.1f, щит: %s)");
   private static final String Зиl = new String("свой светокамень");
   private static final String Зио = new String("уже стоит или не нужен");
   private static final double ЗиЪ = 0.18;
   private static final double Зий = 2.0;
   private static final double ЗиЯ = 2.0;
   private static final double ЗиЦ = 2.0;
   private static final double Зи4 = 1.0E-6;
   private static final double Зия = -1.0;
   private static final float Зи5 = 360.0F;
   private static final float Зиэ = 180.0F;
   private static final float Зи2 = 360.0F;
   private static final double Зи6 = 1.0E-6;
   private static final double Зи8 = -1.0;
   private static final String Зию = new String("ожидание ротации: другой модуль держит приоритет");
   private static final String Зим = new String("EventSync отменён другим модулем");
   private static final String Зиь = new String("ротация не наша");
   private static final float Зии = 12.0F;
   private static final float Зие = 12.0F;
   private static final String ЗиМ = new String("legit: ждём ротации yawΔ=%.1f pitchΔ=%.1f");
   private static final String Зич = new String("грань недоступна, ждём пересчёта");
   private static final String Зип = new String("legit: луч не на грани %s (yaw=%.1f pitch=%.1f)");
   private static final String ЗиЫ = new String("луч не попал в грань %s (yaw=%.1f pitch=%.1f)");
   private static final String Зи诶 = new String("луч не попал в якорь (yaw=%.1f pitch=%.1f)");
   private static final String ЗиБ = new String("слот ещё не переключён");
   private static final double Зи西 = 1.0E-6;
   private static final double ЗиК = 0.1;
   private static final double Зи弟 = Double.MAX_VALUE;
   private static final double ЗиО = Double.MAX_VALUE;
   private static final double ЗиВ = Double.MAX_VALUE;
   private static final double ЗиЬ = 1.0E-6;
   private static final double ЗиУ = 0.1;
   private static final double Зиб = 0.5;
   private static final double ЗиС = 0.5;
   private static final double Зид = 20.0;
   private static final double ЗиИ = 0.5;
   private static final double Зи9 = 0.5;
   private static final double Зик = 0.5;
   private static final double Зи3 = 0.05;
   private static final float Зи衣 = -Float.MAX_VALUE;
   private static final float ЗиХ = 3.0F;
   private static final double Зи1 = 0.2;
   private static final float Зин = Float.MAX_VALUE;
   private static final float Зи_ = 3.0F;
   private static final float Зи0 = 8.0F;
   private static final double Зиу = Double.MAX_VALUE;
   private static final double ЗиI = 10.0;
   private static final float Зиы = 0.45F;
   private static final float Зиш = 0.35F;
   private static final double Зиц = 0.5;
   private static final double ЗеЕ = 0.35;
   private static final double ЗеЗ = 0.65;
   private static final double ЗеН = 0.2;
   private static final double ЗеЩ = 0.8;
   private static final double Зеа = 0.5;
   private static final double Зес = 0.35;
   private static final double Зех = 0.65;
   private static final int ЗТ = ColorUtils.opaqueRgb(255, 130, 30);
   private static final int ЗЧ = ColorUtils.opaqueRgb(230, 210, 50);
   private static final double[] field_441__doubleArray1 = new double[]{0.5, 0.35, 0.65, 0.2, 0.8};
   private static final double[] field_445__doubleArray1 = new double[]{0.5, 0.35, 0.65};
   private static final Random field_429__Random_6a59f = new Random();

   private BlockPlacementHit я(BlockPos var1, Vec3 var2, double var3) {
      if (BlockInteractionResolver.hasPendingPrediction(var1)) {
         return null;
      } else {
         double var5 = BlockInteractionResolver.getEffectiveReach(var3);
         BlockPlacementHit sx = null;
         double sxx = Double.MAX_VALUE;

         for (Direction sxxx : Direction.values()) {
            BlockPlacementHit sxxxx = this.я(var1, sxxx, var2, var5);
            if (sxxxx != null) {
               double sxxxxx = this.method_44f__double(var2, sxxxx.hitVec());
               if (sxxxxx < sxx) {
                  sxx = sxxxxx;
                  sx = sxxxx;
               }
            }
         }

         return sx;
      }
   }

   private void Юю() {
      if (!MC.player.isUsingItem()
         && !(MC.gui.screen() instanceof AbstractContainerScreen)
         && !DimasikClient.getInstance().getManagers().getModules().getAimbot().Ив()) {
         if (this.field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr != AnchorAuraModule.ActionPhase.IDLE
            && this.anchorActionTicks
               .hasWaitElapsed(MC.player.tickCount, BlockInteractionResolver.getPredictionTimeoutTicks() + 20 + (int)Math.ceil((double)(this.А() / 50.0F)) * 4)
            )
          {
            this.method_32(
               "нет прогресса: phase="
                  + this.field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr
                  + " pending="
                  + this.ЗЪ
                  + ", освобождаем слот и повторяем поиск"
            );
            this.Юн();
         } else {
            CrystalAuraModule var1 = DimasikClient.getInstance().getManagers().getModules().getCrystalAura();
            if (var1 != null && var1.isEnabled()) {
               List<Player> var2 = this.method_434__List_1wvunsu();
               Player var3 = var2.isEmpty() ? null : var2.getFirst();
               if (this.field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr != AnchorAuraModule.ActionPhase.IDLE && this.Н != null) {
                  if (var3 == null || !this.Н.getUUID().equals(var3.getUUID())) {
                     this.Ю(ЗиШ, false);
                     this.hotbarSlotLease.release(this);
                     this.ЕЛ = false;
                     return;
                  }

                  var3 = this.Н;
               }

               if (var3 != null) {
                  CombatTargetSelector.Candidate var4 = this.method_44f__K8ZM572a0y2KUlwg_WmnyAxmMkz3l5I0X_7i1vyo(var3);
                  CombatTargetSelector.Candidate var5 = var1.method_425__K8ZM572a0y2KUlwg_WmnyAxmMkz3l5I0X_7i1vyo(var3);
                  if (CombatTargetSelector.method_8863__K8ZM572a0y2KUlwg_d2gr2o().衣(var3, MC.player.tickCount, var5, var4)
                     == CombatTargetSelector.AttackKind.CRYSTAL) {
                     this.hotbarSlotLease.transfer(this, var1);
                     this.ы(ЗиР);
                     this.Ю(Зиз, false);
                     this.hotbarSlotLease.release(this);
                     this.ЕЛ = false;
                     return;
                  }
               } else if (this.field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr == AnchorAuraModule.ActionPhase.IDLE) {
                  this.ы(Зир);
                  this.Ю1();
                  return;
               }
            }

            if (this.field_417__AnchorAuraModule_nhd63yen6RskvR8T_18kgdec != null) {
               if (MC.player.tickCount - this.field_417__AnchorAuraModule_nhd63yen6RskvR8T_18kgdec.startTick() > 15) {
                  this.method_440__void("таймаут prepared [" + this.field_417__AnchorAuraModule_nhd63yen6RskvR8T_18kgdec.kind() + "]");
               } else {
                  this.ЮР();
               }
            } else {
               if (this.field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr != AnchorAuraModule.ActionPhase.IDLE) {
                  if (!this.МТ()) {
                     this.method_32(ЗиГ);
                     return;
                  }

                  if (!this.Мж()) {
                     this.method_32(Зит);
                     return;
                  }
               }

               if (!this.МЙ()) {
                  this.ЮЯ();
               } else {
                  this.ЮВ();
                  this.ЮЯ();
               }
            }
         }
      } else {
         this.ы(MC.player.isUsingItem() ? ЗиП : (MC.gui.screen() instanceof AbstractContainerScreen ? Зиф : Зил));
         this.Ю5();
      }
   }

   private double method_44f__double(Vec3 var1, Vec3 var2) {
      if (!this.legitClickSetting.getValue()) {
         return var1.distanceToSqr(var2);
      } else {
         Vec3 var3 = this.Р != null ? this.Р.subtract(var1) : MC.player.getLookAngle();
         Vec3 var4 = var2.subtract(var1);
         double var5 = var3.length() * var4.length();
         return var5 < 1.0E-6 ? 0.0 : Math.toDegrees(Math.acos(Mth.clamp(var3.dot(var4) / var5, -1.0, 1.0)));
      }
   }

   private void ы(String var1) {
      if (this.logsSetting.getValue()) {
         int var2 = MC.player == null ? 0 : MC.player.tickCount;
         if (!var1.equals(this.field_415_4f__String_10kvj7p) || var2 < this.ЗЯ || var2 - this.ЗЯ >= 100) {
            this.П("WAIT [" + this.field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr + "]: " + var1);
            this.field_415_4f__String_10kvj7p = var1;
            this.ЗЯ = var2;
         }
      }
   }

   private void Ю1() {
      this.ЮЫ();
      this.Юн();
   }

   @Override
   public void onEnable() {
      this.В(ЗиЕ);
      this.field_429__ClientLevel_1pssm9g = MC.level;
      this.field_429__Player_z1vgfo = MC.player;
      super.onEnable();
   }

   private float method_426__float() {
      float var1 = MC.player.getHealth() + MC.player.getAbsorptionAmount();
      return Math.min(this.maxSelfDamageSetting.getValue(), var1 - 1.0F);
   }

   private BlockPos method_44f__BlockPos_8chxhf(Player var1, Vec3 var2, BlockPos var3) {
      double var4 = BlockInteractionResolver.getEffectiveReach((double)this.placementRangeSetting.getValue().floatValue());
      double var6 = var4 * var4;
      BlockPos var8 = var1.blockPosition();
      Vec3 var9 = var1.position();
      BlockPos var10 = null;
      float var11 = -Float.MAX_VALUE;
      MutableBlockPos var12 = new MutableBlockPos();

      for (int var13 = -3; var13 <= 2; var13++) {
         for (int var14 = -2; var14 <= 2; var14++) {
            for (int var15 = -2; var15 <= 2; var15++) {
               var12.set(var8.getX() + var14, var8.getY() + var13, var8.getZ() + var15);
               BlockState var16 = MC.level.getBlockState(var12);
               if (var16.is(Blocks.RESPAWN_ANCHOR)
                  && (Integer)var16.getValue(RespawnAnchorBlock.CHARGE) >= 1
                  && !this.т(var12)
                  && !BlockInteractionResolver.hasPendingPrediction(var12)
                  && !(CrystalTargetSelector.distanceToBlockSqr(var2, var12) > var6)) {
                  float var17 = this.я(var12, var1, var9, true, null);
                  if (!(var17 < this.minTargetDamageSetting.getValue())) {
                     BlockPos var18 = this.я(var12, var3, var2);
                     AnchorAuraModule.DetonationAssessment var19 = this.я(var12, var18);
                     if (var19 != null && (!var19.placeGlow() || this.method_44f__boolean(var18, var2))) {
                        float var20 = var17 - var19.selfDamage() * 2.0F - (var19.placeGlow() ? 3.0F : 0.0F);
                        if (!(var20 <= var11)) {
                           var11 = var20;
                           var10 = var12.immutable();
                        }
                     }
                  }
               }
            }
         }
      }

      return var10;
   }

   private static boolean method_44f__boolean(AnchorAuraModule.ActionKind var0) {
      return var0 == AnchorAuraModule.ActionKind.PLACE_ANCHOR || var0 == AnchorAuraModule.ActionKind.PLACE_GLOW;
   }

   private void з(PlayerSyncEvent var1) {
      if (this.field_417__AnchorAuraModule_nhd63yen6RskvR8T_18kgdec != null && !this.Ме()) {
         if (var1.isCancelled()) {
            this.и(Зим);
         } else if (!this.placementRotationCoordinator.isActiveOwner(this)) {
            this.и(Зиь);
         } else {
            AnchorAuraModule.PendingAction var2 = this.field_417__AnchorAuraModule_nhd63yen6RskvR8T_18kgdec;
            AnchorAuraModule.ActionKind var3 = var2.kind();
            boolean var4 = this.legitClickSetting.getValue();
            boolean var5 = method_44f__boolean(var3);
            double var6 = (double)this.placementRangeSetting.getValue().floatValue();
            Vec3 var8 = var1.getPosition().add(0.0, (double)MC.player.getEyeHeight(), 0.0);
            if (var4 && var5) {
               float[] var9 = method_44f__floatArray1(var8, var2.lookTarget());
               float var10 = С(var9[0], var1.getYaw());
               float var11 = Math.abs(var9[1] - var1.getPitch());
               if (var10 > 12.0F || var11 > 12.0F) {
                  this.и(String.format(ЗиМ, var10, var11));
                  return;
               }
            }

            BlockHitResult var18;
            if (var5) {
               BlockPlacementHit var19 = BlockInteractionResolver.refreshHit(var2.hit(), var8, var6);
               if (var19 == null && !var4 && this.throughWallsSetting.getValue()) {
                  var19 = var2.hit();
               }

               if (var19 == null) {
                  this.и(Зич);
                  return;
               }

               if (var4) {
                  Vec3 var21 = var8.add(Vec3.directionFromRotation(var1.getPitch(), var1.getYaw()).scale(BlockInteractionResolver.getEffectiveReach(var6)));
                  BlockHitResult var12 = MC.level.clip(new ClipContext(var8, var21, Block.OUTLINE, Fluid.NONE, MC.player));
                  if (var12.getType() != Type.BLOCK
                     || !var12.getBlockPos().equals(var19.neighbor())
                     || var12.getDirection() != var19.side()
                     || !var12.getBlockPos().relative(var12.getDirection()).equals(var2.pos())) {
                     this.и(String.format(Зип, var19.side(), var1.getYaw(), var1.getPitch()));
                     return;
                  }

                  var18 = var12;
               } else {
                  var18 = BlockInteractionResolver.raycastFromSync(var19, var6, var1);
                  if (var18 == null) {
                     this.и(String.format(ЗиЫ, var19.side(), var1.getYaw(), var1.getPitch()));
                     return;
                  }
               }
            } else {
               if (MC.player.isSecondaryUseActive()) {
                  this.и("ждём: отпусти шифт для " + var3);
                  return;
               }

               var18 = this.я(var2.pos(), var8, var1.getYaw(), var1.getPitch(), var4 || !this.throughWallsSetting.getValue());
               if (var18 == null) {
                  this.и(String.format(Зи诶, var1.getYaw(), var1.getPitch()));
                  return;
               }
            }

            int var20 = this.method_44f__int(var3);
            if (var20 < 0) {
               this.method_32("предмет исчез перед отправкой для " + var3);
            } else {
               this.ЕЛ = false;
               if (!this.hotbarSlotLease.acquire(this, var20, false)) {
                  this.ЕЛ = true;
                  this.и(ЗиБ);
               } else {
                  this.field_417__AnchorAuraModule_nhd63yen6RskvR8T_18kgdec = null;
                  boolean var22 = false;

                  try {
                     InteractionResult var23 = MC.gameMode.useItemOn(MC.player, InteractionHand.MAIN_HAND, var18);
                     this.anchorActionTicks.markTick(MC.player.tickCount);
                     switch (var3) {
                        case PLACE_ANCHOR:
                        case PLACE_GLOW:
                           boolean var10000;
                           label196: {
                              if (var23 instanceof Success var13 && var13.wasItemInteraction()) {
                                 var10000 = true;
                                 break label196;
                              }

                              var10000 = false;
                           }

                           var22 = var10000;
                           if (var22) {
                              this.ЗЪ = MC.player.tickCount;
                           }
                           break;
                        case CHARGE_ANCHOR:
                           var22 = var23 instanceof Success;
                           if (var22) {
                              this.ЗЪ = MC.player.tickCount;
                           }
                           break;
                        case DETONATE:
                           var22 = var23.consumesAction();
                     }

                     if (var23 instanceof Success var24 && var24.swingSource() == SwingSource.CLIENT) {
                        MC.player.swing(InteractionHand.MAIN_HAND);
                     }

                     if (var22) {
                        this.anchorActionTicks.markWait(MC.player.tickCount);
                        this.field_415_4f__String_10kvj7p = "";
                        this.П(var3 + " @ " + var2.pos().toShortString() + " грань=" + var18.getDirection() + " result=" + var23);
                        if (var3 == AnchorAuraModule.ActionKind.DETONATE) {
                           this.field_445__BlockPos_8chxhf = var2.pos();
                           this.Зй = MC.player.tickCount;
                           this.Ю(null, true);
                        }
                     } else {
                        this.П(var3 + " отклонён клиентом @ " + var2.pos().toShortString() + " (result=" + var23 + ")");
                     }
                  } finally {
                     if (!var22) {
                        String var15 = "клиент отклонил: " + var3;
                        if (var3 != AnchorAuraModule.ActionKind.PLACE_ANCHOR || !this.method_35__boolean(var15)) {
                           this.method_32(var15);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private String МЪ() {
      if (MC.player == null) {
         return ЗиЩ;
      } else {
         Inventory var1 = MC.player.getInventory();
         StringBuilder var2 = new StringBuilder(128);

         for (int var3 = 0; var3 < 9; var3++) {
            ItemStack var4 = var1.getItem(var3);
            var2.append(var3).append(':').append(var4.isEmpty() ? Зиа : BuiltInRegistries.ITEM.getKey(var4.getItem()).getPath());
            if (var3 < 8) {
               var2.append(' ');
            }
         }

         return var2.toString();
      }
   }

   private void П(String var1) {
      System.out.println("[AnchorAura] " + var1);
   }

   private boolean Ме() {
      return MC.player == null
         || MC.level == null
         || MC.gameMode == null
         || !MC.player.isAlive()
         || MC.player.isSpectator()
         || this.field_429__ClientLevel_1pssm9g != MC.level
         || this.field_429__Player_z1vgfo != MC.player
         || MC.player.isUsingItem()
         || MC.gui.screen() instanceof AbstractContainerScreen
         || DimasikClient.getInstance().getManagers().getModules().getAimbot().Ив();
   }

   private void ЮЫ() {
      this.ЕЛ = true;
   }

   private void ЮП() {
      if (this.ЗЪ >= 0) {
         switch (this.я(this.а, (Predicate<BlockState>)(var0 -> var0.is(Blocks.RESPAWN_ANCHOR)))) {
            case 0:
               this.field_41b__Map_i9eozg.put(this.а.immutable(), MC.player.tickCount);
               String var2 = "PLACE_ANCHOR: сервер не подтвердил блок @ " + this.а.toShortString();
               if (!this.method_35__boolean(var2)) {
                  this.method_32(var2);
               }
               break;
            case 1:
               this.ЗЪ = -1;
               this.field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr = AnchorAuraModule.ActionPhase.CHARGE_ANCHOR;
               this.elapsedTimer.reset();
               this.П("PLACE_ANCHOR подтверждено → CHARGE_ANCHOR @ " + this.а.toShortString());
               this.ЮO();
         }
      } else if (this.З5 < 0) {
         this.method_32(ЗиФ);
      } else if (!this.诶(this.а)) {
         String var1 = "PLACE_ANCHOR: позиция " + this.а.toShortString() + " заблокирована";
         if (!this.method_35__boolean(var1)) {
            this.method_32(var1);
         }
      } else {
         this.и("PLACE_ANCHOR попытка @ " + this.а.toShortString());
         this.я(AnchorAuraModule.ActionKind.PLACE_ANCHOR, this.а);
      }
   }

   private static boolean я(Vec3 var0, Direction var1, Vec3 var2) {
      double var3 = (var2.x - var0.x) * (double)var1.getStepX() + (var2.y - var0.y) * (double)var1.getStepY() + (var2.z - var0.z) * (double)var1.getStepZ();
      return var3 > 0.05;
   }

   private boolean МЙ() {
      float var1 = this.А();
      return var1 <= 0.0F || this.elapsedTimer.hasElapsedStrict((long)var1);
   }

   private BlockHitResult я(BlockPos var1, Vec3 var2, float var3, float var4, boolean var5) {
      double var6 = BlockInteractionResolver.getEffectiveReach((double)this.placementRangeSetting.getValue().floatValue());
      if (var6 <= 0.0) {
         return null;
      } else {
         Vec3 var8 = var2.add(Vec3.directionFromRotation(var4, var3).scale(var6));
         if (var5) {
            BlockHitResult var11 = MC.level.clip(new ClipContext(var2, var8, Block.OUTLINE, Fluid.NONE, MC.player));
            return var11.getType() == Type.BLOCK && var11.getBlockPos().equals(var1) ? var11 : null;
         } else {
            VoxelShape var9 = MC.level.getBlockState(var1).getShape(MC.level, var1);
            if (var9.isEmpty()) {
               return null;
            } else {
               BlockHitResult var10 = var9.clip(var2, var8, var1);
               return var10 != null && var10.getType() == Type.BLOCK ? var10 : null;
            }
         }
      }
   }

   public AnchorAuraModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
      this.placementRangeSetting = new SliderSetting(Зь西, 4.5F, 3.0F, 6.0F).withStep(0.1F);
      this.minTargetDamageSetting = new SliderSetting(ЗьЬ, 6.0F, 1.0F, 20.0F).withStep(0.5F);
      this.maxSelfDamageSetting = new SliderSetting(Зьд, 8.0F, 0.0F, 20.0F).withStep(0.5F);
      this.phaseDelaySetting = new SliderSetting(Зь3, 50.0F, 0.0F, 300.0F).withStep(10.0F).withValueType(SliderValueType.INTEGER);
      this.predictionTicksSetting = new SliderSetting(Зьн, 3.0F, 0.0F, 8.0F).withStep(1.0F).withValueType(SliderValueType.INTEGER);
      this.throughWallsSetting = new BooleanSetting(Зьу, true);
      this.preventSuicideSetting = new BooleanSetting(ЗьI, true);
      this.legitClickSetting = new BooleanSetting(Зьы, false);
      this.renderSetting = new BooleanSetting(Зьш, true);
      this.logsSetting = new BooleanSetting(Зьц, false);
      this.field_41b__Map_i9eozg = new HashMap<>();
      this.field_417__Deque_4djwhs = new ArrayDeque<>();
      this.elapsedTimer = new ElapsedTimer();
      this.hotbarSlotLease = HotbarSlotLease.getInstance();
      this.placementRotationCoordinator = PlacementRotationCoordinator.getInstance();
      this.anchorActionTicks = new AnchorActionTicks();
      this.field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr = AnchorAuraModule.ActionPhase.IDLE;
      this.Зl = -1;
      this.Зо = -1;
      this.ЗЪ = -1;
      this.Зй = -1;
      this.field_415_4f__String_10kvj7p = "";
      this.ЗЯ = -1;
      this.ЗЦ = -1;
      this.З4 = -1;
      this.Зя = 0;
      this.З5 = -1;
      this.Зэ = -1;
      this.З2 = -1;
      this.field_415_4f__boolean = true;
      this.З6 = -1;
      this.playerTickEventListener = this::ф;
      this.playerSyncEventListener = new EventListener<PlayerSyncEvent>() {
         {
            Objects.requireNonNull(AnchorAuraModule.this);
         }

         @Override
         public int getPriority() {
            return -90;
         }

         public void onEvent(PlayerSyncEvent event) {
            this.handleEvent(event);
         }

         public void handleEvent(PlayerSyncEvent event) {
            if (!(event instanceof PlayerSyncEvent.Post)) {
               AnchorAuraModule.this.з(event);
            }
         }
      };
      this.postListener = new EventListener<PlayerSyncEvent.Post>() {
         {
            Objects.requireNonNull(AnchorAuraModule.this);
         }

         public void onEvent(PlayerSyncEvent.Post event) {
            this.handleEvent(event);
         }

         public void handleEvent(PlayerSyncEvent.Post event) {
         }

         @Override
         public int getPriority() {
            return -90;
         }
      };
      this.worldRenderEventListener = this::й;
      this.addSettings(
         new Setting[]{
            this.targetRadiusSetting,
            this.placementRangeSetting,
            this.minTargetDamageSetting,
            this.maxSelfDamageSetting,
            this.phaseDelaySetting,
            this.predictionTicksSetting,
            this.throughWallsSetting,
            this.preventSuicideSetting,
            this.legitClickSetting,
            this.renderSetting,
            this.logsSetting
         }
      );
   }

   private void ЮВ() {
      switch (this.field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr) {
         case IDLE:
            this.Юр();
            break;
         case PLACE_ANCHOR:
            this.ЮП();
            break;
         case CHARGE_ANCHOR:
            this.Юи();
            break;
         case PLACE_GLOW:
            this.Юс();
            break;
         case DETONATE:
            this.Ю衣();
      }
   }

   private AnchorAuraModule.DetonationAssessment я(BlockPos var1, BlockPos var2) {
      if (!this.preventSuicideSetting.getValue()) {
         return new AnchorAuraModule.DetonationAssessment(false, 0.0F);
      } else {
         float var3 = this.method_426__float();
         float var4 = this.я(var1, (AABB)null);
         if (var4 <= var3) {
            return new AnchorAuraModule.DetonationAssessment(false, var4);
         } else if (this.Зэ >= 0 && this.Зя >= 1) {
            float var5 = this.я(var1, new AABB(var2));
            return var5 <= var3 ? new AnchorAuraModule.DetonationAssessment(true, var5) : null;
         } else {
            return null;
         }
      }
   }

   private void Юн() {
      this.placementRotationCoordinator.unregister(this);
   }

   private void Юс() {
      if (this.ЗЪ >= 0) {
         switch (this.я(this.field_441__BlockPos_8chxhf, (Predicate<BlockState>)(var0 -> var0.is(Blocks.GLOWSTONE)))) {
            case 0:
               this.method_32("PLACE_GLOW: сервер не подтвердил блок @ " + this.field_441__BlockPos_8chxhf.toShortString());
               break;
            case 1:
               this.ЗЪ = -1;
               this.field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr = AnchorAuraModule.ActionPhase.DETONATE;
               this.elapsedTimer.reset();
               this.П("PLACE_GLOW подтверждено → DETONATE @ " + this.field_441__BlockPos_8chxhf.toShortString());
               this.ЮO();
         }
      } else if (!MC.level.getBlockState(this.а).is(Blocks.RESPAWN_ANCHOR)) {
         this.method_32(ЗиЮ);
      } else {
         Vec3 var1 = MC.player.getEyePosition();
         BlockPos var2 = MC.player.blockPosition();
         this.field_441__BlockPos_8chxhf = this.я(this.а, var2, var1);
         AnchorAuraModule.DetonationAssessment var3 = this.я(this.а, this.field_441__BlockPos_8chxhf);
         if (var3 == null || !var3.placeGlow()) {
            this.П("PLACE_GLOW: щит не нужен или небезопасен → DETONATE" + this.я(var3));
            this.field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr = AnchorAuraModule.ActionPhase.DETONATE;
            this.elapsedTimer.reset();
            this.ЮO();
         } else if (!this.method_44f__boolean(this.field_441__BlockPos_8chxhf, var1)) {
            this.П(Зиъ);
            this.field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr = AnchorAuraModule.ActionPhase.DETONATE;
            this.elapsedTimer.reset();
            this.ЮO();
         } else {
            this.и("PLACE_GLOW попытка @ " + this.field_441__BlockPos_8chxhf.toShortString() + " (слот " + this.Зэ + ")");
            this.я(AnchorAuraModule.ActionKind.PLACE_GLOW, this.field_441__BlockPos_8chxhf);
         }
      }
   }

   @Override
   public void onDisable() {
      this.В(ЗиЗ);
      super.onDisable();
   }

   private boolean С(BlockPos var1) {
      for (Direction var5 : Direction.values()) {
         BlockState var6 = MC.level.getBlockState(var1.relative(var5));
         if (!var6.canBeReplaced() && !var6.isAir()) {
            return true;
         }
      }

      return false;
   }

   private void ЮЯ() {
      if (this.field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr != AnchorAuraModule.ActionPhase.IDLE
         && this.field_417__AnchorAuraModule_nhd63yen6RskvR8T_18kgdec == null
         && MC.player != null) {
         int var1 = MC.player.tickCount;
         if (this.Зо != var1) {
            Vec3 var2 = this.Ш;
            if (this.legitClickSetting.getValue()
               && this.field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr == AnchorAuraModule.ActionPhase.PLACE_ANCHOR
               && this.ЗЪ >= 0
               && this.а != null) {
               var2 = Vec3.atCenterOf(this.а);
               this.Р = var2;
               this.Зl = var1;
            }

            if (var2 != null && var1 - this.Зl <= BlockInteractionResolver.getPredictionTimeoutTicks()) {
               this.Ю(var2);
            }
         }
      }
   }

   private void method_32(String var1) {
      this.П("FAIL [" + this.field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr + "]: " + var1);
      this.Ю(null, true);
      this.ЮЫ();
      this.elapsedTimer.reset();
   }

   private List<Player> method_434__List_1wvunsu() {
      ArrayList<Player> var1 = new ArrayList<>();
      if (MC.level != null && MC.player != null) {
         AntiBotModule var2 = DimasikClient.getInstance().getManagers().getModules().getAntiBot();
         FriendRegistry var3 = DimasikClient.getInstance().getManagers().getFriends();
         double var4 = (double)this.targetRadiusSetting.getValue().floatValue() * (double)this.targetRadiusSetting.getValue().floatValue();

         for (Player var7 : MC.level.players()) {
            if (var7 != MC.player
               && var7.isAlive()
               && !var7.isSpectator()
               && !var3.containsName(var7.getGameProfile().name())
               && !var2.Е2.contains(var7)
               && !(MC.player.distanceToSqr(var7) > var4)) {
               var1.add(var7);
            }
         }

         var1.sort(Comparator.comparingDouble(var0 -> MC.player.distanceToSqr(var0)));
         CrystalAuraModule var8 = DimasikClient.getInstance().getManagers().getModules().getCrystalAura();
         if (var8 != null && var8.isEnabled()) {
            Player var9 = CombatTargetSelector.method_8863__K8ZM572a0y2KUlwg_d2gr2o().method_37(var1, MC.player.tickCount);
            return var9 == null ? List.of() : List.of(var9);
         } else {
            return var1;
         }
      } else {
         return var1;
      }
   }

   private void В(String var1) {
      this.Ю(null, false);
      this.hotbarSlotLease.release(this);
      this.anchorActionTicks.reset();
      this.ЕЛ = false;
      this.field_41b__Map_i9eozg.clear();
      this.ЗЦ = -1;
      this.Р = null;
      this.Зl = this.Зо = -1;
      this.field_445__BlockPos_8chxhf = null;
      this.Зй = -1;
      this.З4 = this.З2 = -1;
      this.З5 = this.Зэ = -1;
      this.Зя = 0;
      this.field_415_4f__boolean = true;
      this.field_415_4f__String_10kvj7p = "";
      this.ЗЯ = -1;
      this.elapsedTimer.reset();
      this.П("reset session: " + var1);
   }

   private void ЮР() {
      AnchorAuraModule.PendingAction var1 = this.field_417__AnchorAuraModule_nhd63yen6RskvR8T_18kgdec;
      if (var1 != null) {
         Vec3 var2 = MC.player.getEyePosition();
         double var3 = (double)this.placementRangeSetting.getValue().floatValue();
         boolean var5 = this.legitClickSetting.getValue();
         BlockPlacementHit var6 = var1.hit();
         boolean var7;
         if (method_44f__boolean(var1.kind())) {
            BlockPlacementHit var8 = BlockInteractionResolver.refreshHit(var6, var2, var3);
            var7 = var8 != null && (!var5 || this.я(var2, var1.lookTarget(), var6.neighbor()));
            if (var7) {
               var6 = var8;
            }
         } else {
            double var10 = BlockInteractionResolver.getEffectiveReach(var3);
            var7 = !var5 && this.throughWallsSetting.getValue()
               ? var2.distanceToSqr(var1.lookTarget()) <= var10 * var10
               : this.я(var2, var1.lookTarget(), var1.pos());
         }

         Vec3 var11 = var1.lookTarget();
         if (!var7) {
            BlockPlacementHit var9 = this.я(var1.kind(), var1.pos(), var2);
            if (var9 == null) {
               this.method_440__void("грань пропала для " + var1.kind());
               return;
            }

            var6 = var9;
            var11 = this.Ю(var9);
            this.и("пересчёт грани для " + var1.kind() + " → " + var9.side());
         }

         this.field_417__AnchorAuraModule_nhd63yen6RskvR8T_18kgdec = new AnchorAuraModule.PendingAction(var1.kind(), var1.pos(), var6, var11, var1.startTick());
         this.Ш = var11;
         this.Р = var11;
         this.Зl = MC.player.tickCount;
         if (!this.Ю(var11) && !this.placementRotationCoordinator.isActiveOwner(this)) {
            this.ЮЫ();
         }
      }
   }

   private static Vec3 я(BlockPlacementHit var0) {
      Direction var1 = var0.side();
      Vec3 var2 = var0.hitVec();
      double var3 = 0.18;
      double var5 = var1.getStepX() == 0 ? (field_429__Random_6a59f.nextDouble() * 2.0 - 1.0) * var3 : 0.0;
      double var7 = var1.getStepY() == 0 ? (field_429__Random_6a59f.nextDouble() * 2.0 - 1.0) * var3 : 0.0;
      double var9 = var1.getStepZ() == 0 ? (field_429__Random_6a59f.nextDouble() * 2.0 - 1.0) * var3 : 0.0;
      return new Vec3(var2.x + var5, var2.y + var7, var2.z + var9);
   }

   private void method_440__void(String var1) {
      AnchorAuraModule.PendingAction var2 = this.field_417__AnchorAuraModule_nhd63yen6RskvR8T_18kgdec;
      this.field_417__AnchorAuraModule_nhd63yen6RskvR8T_18kgdec = null;
      if (var2 == null || var2.kind() != AnchorAuraModule.ActionKind.PLACE_ANCHOR || !this.method_35__boolean(var1)) {
         this.method_32(var1);
      }
   }

   private boolean Ю(Vec3 var1) {
      this.Зо = MC.player.tickCount;
      return this.placementRotationCoordinator.request(this, var1);
   }

   private void ЮЭ() {
      if (MC.player != null) {
         int var1 = MC.player.tickCount;
         if (var1 != this.З4) {
            this.З4 = var1;
            Inventory var2 = MC.player.getInventory();
            int var3 = var2.getSelectedSlot();
            this.З5 = -1;
            this.Зэ = -1;
            this.Зя = 0;

            for (int var4 = 0; var4 < 9; var4++) {
               ItemStack var5 = var2.getItem(var4);
               if (var5.is(Items.RESPAWN_ANCHOR)) {
                  if (this.З5 < 0 || var4 == var3) {
                     this.З5 = var4;
                  }
               } else if (var5.is(Items.GLOWSTONE)) {
                  if (this.Зэ < 0 || var4 == var3) {
                     this.Зэ = var4;
                  }

                  this.Зя = this.Зя + var5.getCount();
               }
            }
         }
      }
   }

   private void ф(PlayerTickEvent var1) {
      if (this.field_429__ClientLevel_1pssm9g != MC.level || this.field_429__Player_z1vgfo != MC.player || MC.player != null && MC.player.tickCount < this.ЗЦ) {
         String var2 = this.field_429__ClientLevel_1pssm9g != MC.level
            ? Зис
            : (this.field_429__Player_z1vgfo != MC.player ? Зих : "tickCount откатился (" + this.ЗЦ + " → " + MC.player.tickCount + ")");
         this.В(var2);
         this.field_429__ClientLevel_1pssm9g = MC.level;
         this.field_429__Player_z1vgfo = MC.player;
         this.ЗЦ = -1;
         this.Р = null;
         this.Зо = -1;
      }

      if (MC.player != null && MC.level != null && MC.gameMode != null && MC.player.isAlive() && !MC.player.isSpectator()) {
         this.ЗЦ = MC.player.tickCount;
         this.ЮЭ();
         this.Юю();
         if (this.field_417__AnchorAuraModule_nhd63yen6RskvR8T_18kgdec == null) {
            this.Ю西();
         }
      } else {
         this.ю(Зи必);
      }
   }

   private static Vec3 я(AABB var0, Direction var1, double var2, double var4) {
      return switch (var1) {
         case UP -> new Vec3(Mth.lerp(var2, var0.minX, var0.maxX), var0.maxY, Mth.lerp(var4, var0.minZ, var0.maxZ));
         case DOWN -> new Vec3(Mth.lerp(var2, var0.minX, var0.maxX), var0.minY, Mth.lerp(var4, var0.minZ, var0.maxZ));
         case EAST -> new Vec3(var0.maxX, Mth.lerp(var4, var0.minY, var0.maxY), Mth.lerp(var2, var0.minZ, var0.maxZ));
         case WEST -> new Vec3(var0.minX, Mth.lerp(var4, var0.minY, var0.maxY), Mth.lerp(var2, var0.minZ, var0.maxZ));
         case SOUTH -> new Vec3(Mth.lerp(var2, var0.minX, var0.maxX), Mth.lerp(var4, var0.minY, var0.maxY), var0.maxZ);
         case NORTH -> new Vec3(Mth.lerp(var2, var0.minX, var0.maxX), Mth.lerp(var4, var0.minY, var0.maxY), var0.minZ);
         default -> throw new MatchException(null, null);
      };
   }

   private boolean method_44f__boolean(BlockPos var1, Vec3 var2) {
      return !this.诶(var1) ? false : this.я(AnchorAuraModule.ActionKind.PLACE_GLOW, var1, var2) != null;
   }

   private boolean Мм() {
      return this.З5 >= 0 && this.Зя >= 1;
   }

   private List<BlockPos> method_44f__List_1wvunsu(Player var1, Vec3 var2, BlockPos var3) {
      int var4 = this.predictionTicksSetting.getValue().intValue();
      Vec3 var5 = var1.position();
      Vec3 var6 = var5;
      if (var4 > 0) {
         Vec3 var7 = new Vec3(var1.getX() - var1.xOld, var1.getY() - var1.yOld, var1.getZ() - var1.zOld);
         var6 = var5.add(var7.scale((double)var4));
      }

      AABB var28 = var1.getBoundingBox().inflate(0.2);
      AABB var8 = var28.move(var6.subtract(var5));
      BlockPos var9 = BlockPos.containing(var6);
      double var10 = BlockInteractionResolver.getEffectiveReach((double)this.placementRangeSetting.getValue().floatValue());
      double var12 = var10 * var10;
      MutableBlockPos var15 = new MutableBlockPos();

      record ScoredPosition(BlockPos pos, float score) {
      }

      ArrayList<ScoredPosition> var14 = new ArrayList<>();

      for (int var16 = -3; var16 <= 2; var16++) {
         for (int var17 = -2; var17 <= 2; var17++) {
            for (int var18 = -2; var18 <= 2; var18++) {
               var15.set(var9.getX() + var17, var9.getY() + var16, var9.getZ() + var18);
               if (!(CrystalTargetSelector.distanceToBlockSqr(var2, var15) > var12)) {
                  AABB var19 = new AABB(var15);
                  if (!var19.intersects(var28) && !var19.intersects(var8) && this.诶(var15)) {
                     float var20 = this.я(var15, var1, var6, false, null);
                     if (!(var20 < this.minTargetDamageSetting.getValue())) {
                        var14.add(new ScoredPosition(var15.immutable(), var20));
                     }
                  }
               }
            }
         }
      }

      var14.sort((var0, var1x) -> Float.compare(var1x.score(), var0.score()));
      float var29 = this.preventSuicideSetting.getValue() ? this.method_426__float() : Float.MAX_VALUE;
      Vec3 var30 = MC.player.position();
      float var31 = var1.getHealth() + var1.getAbsorptionAmount();
      ArrayList<ScoredPosition> var32 = new ArrayList<>();
      int var33 = Math.min(8, var14.size());

      for (int var21 = 0; var21 < var33; var21++) {
         BlockPos var22 = var14.get(var21).pos();
         float var23 = this.я(var22, var1, var1.position(), true, null);
         if (!(var23 < this.minTargetDamageSetting.getValue())) {
            float var24 = 0.0F;
            boolean var25 = false;
            if (this.preventSuicideSetting.getValue()) {
               var24 = this.я(var22, MC.player, var30, true, null);
               if (var24 > var29) {
                  BlockPos var26 = this.я(var22, var3, var2);
                  AnchorAuraModule.DetonationAssessment var27 = this.я(var22, var26);
                  if (var27 == null || var27.placeGlow() && !this.method_44f__boolean(var26, var2)) {
                     continue;
                  }

                  var24 = var27.selfDamage();
                  var25 = var27.placeGlow();
               }
            }

            if (this.я(AnchorAuraModule.ActionKind.PLACE_ANCHOR, var22, var2) != null) {
               float var36 = var23 - var24 * 2.0F - (var25 ? 3.0F : 0.0F) + (var23 >= var31 ? 8.0F : 0.0F);
               var32.add(new ScoredPosition(var22, var36));
            }
         }
      }

      var32.sort((var0, var1x) -> Float.compare(var1x.score(), var0.score()));
      ArrayList var34 = new ArrayList(3);

      for (int var35 = 0; var35 < var32.size() && var35 < 3; var35++) {
         var34.add(var32.get(var35).pos());
      }

      return var34;
   }

   private static Vec3 я(BlockPos var0, Direction var1) {
      return Vec3.atCenterOf(var0).add((double)var1.getStepX() * 0.5, (double)var1.getStepY() * 0.5, (double)var1.getStepZ() * 0.5);
   }

   private BlockPlacementHit я(AnchorAuraModule.ActionKind var1, BlockPos var2, Vec3 var3) {
      double var4 = (double)this.placementRangeSetting.getValue().floatValue();
      boolean var6 = this.legitClickSetting.getValue();
      boolean var7 = method_44f__boolean(var1);
      if (var7) {
         ItemStack var9 = (var1 == AnchorAuraModule.ActionKind.PLACE_GLOW ? Items.GLOWSTONE : Items.RESPAWN_ANCHOR).getDefaultInstance();
         BlockPlacementHit var10 = var6 ? this.я(var2, var3, var4, var9) : BlockInteractionResolver.findPlacement(var2, var3, var4, var9);
         return var10 == null && !var6 && this.throughWallsSetting.getValue() ? this.я(var2, var3, var9) : var10;
      } else {
         BlockPlacementHit var8 = var6 ? this.я(var2, var3, var4) : BlockInteractionResolver.findClosestFace(var2, var3, var4);
         return var8 == null && !var6 && this.throughWallsSetting.getValue() ? this.method_44f__BlockPlacementHit_1y4ktxb(var2, var3) : var8;
      }
   }

   private void й(WorldRenderEvent var1) {
      if (this.renderSetting.getValue() && MC.player != null && MC.level != null) {
         Vec3 var2 = var1.getCameraPosition();
         VertexConsumer var3 = var1.getBuffers().getBuffer(XrayRenderTypes.QUADS);
         if (this.а != null) {
            WorldGeometryRenderer.drawBox(
               var1.getPoseStack(),
               var3,
               var2,
               (double)this.а.getX(),
               (double)this.а.getY(),
               (double)this.а.getZ(),
               (double)(this.а.getX() + 1),
               (double)(this.а.getY() + 1),
               (double)(this.а.getZ() + 1),
               ColorUtils.withOpacity(ЗТ, 0.45F),
               true
            );
         }

         if (this.field_441__BlockPos_8chxhf != null && this.field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr == AnchorAuraModule.ActionPhase.PLACE_GLOW) {
            WorldGeometryRenderer.drawBox(
               var1.getPoseStack(),
               var3,
               var2,
               (double)this.field_441__BlockPos_8chxhf.getX(),
               (double)this.field_441__BlockPos_8chxhf.getY(),
               (double)this.field_441__BlockPos_8chxhf.getZ(),
               (double)(this.field_441__BlockPos_8chxhf.getX() + 1),
               (double)(this.field_441__BlockPos_8chxhf.getY() + 1),
               (double)(this.field_441__BlockPos_8chxhf.getZ() + 1),
               ColorUtils.withOpacity(ЗЧ, 0.35F),
               true
            );
         }
      }
   }

   private void Ю5() {
      this.field_417__AnchorAuraModule_nhd63yen6RskvR8T_18kgdec = null;
      this.Ю1();
   }

   private void Юи() {
      if (this.ЗЪ < 0) {
         if (!MC.level.getBlockState(this.а).is(Blocks.RESPAWN_ANCHOR)) {
            this.method_32("CHARGE_ANCHOR: якорь пропал @ " + this.а.toShortString());
         } else if (!BlockInteractionResolver.hasPendingPrediction(this.а)) {
            if (this.Зэ < 0) {
               this.method_32("CHARGE_ANCHOR: светокамень не в хотбаре (total=" + this.Зя + ")");
            } else {
               this.и("CHARGE_ANCHOR попытка @ " + this.а.toShortString() + " | glow=" + this.Зя);
               this.я(AnchorAuraModule.ActionKind.CHARGE_ANCHOR, this.а);
            }
         }
      } else {
         switch (this.я(this.а, (Predicate<BlockState>)(var0 -> var0.is(Blocks.RESPAWN_ANCHOR) && (Integer)var0.getValue(RespawnAnchorBlock.CHARGE) > 0))) {
            case 0:
               this.method_32("CHARGE_ANCHOR: сервер не подтвердил зарядку @ " + this.а.toShortString());
               break;
            case 1:
               this.ЗЪ = -1;
               this.elapsedTimer.reset();
               Vec3 var1 = MC.player.getEyePosition();
               BlockPos var2 = MC.player.blockPosition();
               this.field_441__BlockPos_8chxhf = this.я(this.а, var2, var1);
               AnchorAuraModule.DetonationAssessment var3 = this.я(this.а, this.field_441__BlockPos_8chxhf);
               if (var3 != null && var3.placeGlow() && !this.method_44f__boolean(this.field_441__BlockPos_8chxhf, var1)) {
                  var3 = null;
               }

               this.field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr = var3 != null && var3.placeGlow()
                  ? AnchorAuraModule.ActionPhase.PLACE_GLOW
                  : AnchorAuraModule.ActionPhase.DETONATE;
               this.П("CHARGE_ANCHOR подтверждено → " + this.field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr + this.я(var3));
               this.ЮO();
         }
      }
   }

   private String я(AnchorAuraModule.DetonationAssessment var1) {
      return var1 == null ? Зищ : String.format(Зи7, var1.selfDamage(), var1.placeGlow() ? Зиl : Зио);
   }

   private void я(AnchorAuraModule.ActionKind var1, BlockPos var2) {
      Vec3 var3 = MC.player.getEyePosition();
      BlockPlacementHit var4 = this.я(var1, var2, var3);
      if (var4 == null) {
         String var7 = "нет доступной грани для " + var1 + " @ " + var2.toShortString();
         if (var1 != AnchorAuraModule.ActionKind.PLACE_ANCHOR || !this.method_35__boolean(var7)) {
            this.method_32(var7);
         }
      } else {
         int var5 = this.method_44f__int(var1);
         if (var5 < 0) {
            this.method_32("нет предмета для " + var1);
         } else {
            Vec3 var6 = this.Ю(var4);
            this.и(
               "prepareAction "
                  + var1
                  + " @ "
                  + var2.toShortString()
                  + " грань="
                  + var4.side()
                  + " слот="
                  + var5
                  + " legit="
                  + this.legitClickSetting.getValue()
            );
            this.field_417__AnchorAuraModule_nhd63yen6RskvR8T_18kgdec = new AnchorAuraModule.PendingAction(
               var1, var2.immutable(), var4, var6, MC.player.tickCount
            );
            this.Ш = var6;
            this.Р = var6;
            this.Зl = MC.player.tickCount;
            if (!this.Ю(var6) && !this.placementRotationCoordinator.isActiveOwner(this)) {
               this.ы(Зию);
               this.ЮЫ();
            }
         }
      }
   }

   public CombatTargetSelector.Candidate method_44f__K8ZM572a0y2KUlwg_WmnyAxmMkz3l5I0X_7i1vyo(Player var1) {
      if (this.isEnabled()
         && var1 != null
         && MC.player != null
         && MC.level != null
         && MC.gameMode != null
         && var1.isAlive()
         && !var1.isSpectator()
         && MC.level.dimension() != Level.NETHER) {
         double var2 = (double)this.targetRadiusSetting.getValue().floatValue();
         if (MC.player.distanceToSqr(var1) > var2 * var2) {
            return null;
         } else {
            int var4 = MC.player.tickCount;
            UUID var5 = var1.getUUID();
            if (this.З6 == var4 && var5.equals(this.field_417__UUID_1wvzyt7)) {
               return this.field_417__K8ZM572a0y2KUlwg_WmnyAxmMkz3l5I0X_7i1vyo;
            } else {
               this.ЮЭ();
               CombatTargetSelector.Candidate var6 = null;
               float var7 = var1.getHealth() + var1.getAbsorptionAmount();
               if (this.field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr != AnchorAuraModule.ActionPhase.IDLE
                  && this.Н != null
                  && this.а != null
                  && this.Н.getUUID().equals(var5)) {
                  float var8 = this.я(this.а, var1, var1.position(), true, null);
                  if (var8 >= this.minTargetDamageSetting.getValue() * 0.6F) {
                     boolean var9 = this.field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr == AnchorAuraModule.ActionPhase.PLACE_GLOW
                        && this.field_441__BlockPos_8chxhf != null;
                     boolean var10 = this.field_441__BlockPos_8chxhf != null && MC.level.getBlockState(this.field_441__BlockPos_8chxhf).is(Blocks.GLOWSTONE);
                     AABB var11 = !var9 && !var10 ? null : new AABB(this.field_441__BlockPos_8chxhf);
                     float var12 = this.я(this.а, var11);

                     int var13 = switch (this.field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr) {
                        case IDLE -> 1;
                        case PLACE_ANCHOR -> this.ЗЪ >= 0 ? 2 : 3;
                        case CHARGE_ANCHOR -> this.ЗЪ >= 0 ? 1 : 2;
                        case PLACE_GLOW -> this.ЗЪ >= 0 ? 1 : 2;
                        case DETONATE -> 1;
                     };
                     var6 = new CombatTargetSelector.Candidate(
                        CombatTargetSelector.AttackKind.ANCHOR,
                        this.field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr == AnchorAuraModule.ActionPhase.DETONATE
                           ? CombatTargetSelector.ActionKind.ANCHOR_DETONATE
                           : CombatTargetSelector.ActionKind.ANCHOR_CYCLE,
                        var8,
                        var12,
                        this.я(var13),
                        var8 >= var7,
                        true
                     );
                  }
               }

               if (var6 == null) {
                  Vec3 var19 = MC.player.getEyePosition();
                  BlockPos var20 = MC.player.blockPosition();
                  boolean var21 = this.method_49__int() >= 0;
                  if (var21) {
                     BlockPos var22 = this.method_44f__BlockPos_8chxhf(var1, var19, var20);
                     if (var22 != null) {
                        BlockPos var24 = this.я(var22, var20, var19);
                        AnchorAuraModule.DetonationAssessment var26 = this.я(var22, var24);
                        if (var26 != null && (!var26.placeGlow() || this.method_44f__boolean(var24, var19))) {
                           float var14 = this.я(var22, var1, var1.position(), true, null);
                           AABB var15 = var26.placeGlow() ? new AABB(var24) : null;
                           float var16 = this.я(var22, var15);
                           int var17 = var26.placeGlow() ? 2 : 1;
                           var6 = new CombatTargetSelector.Candidate(
                              CombatTargetSelector.AttackKind.ANCHOR,
                              CombatTargetSelector.ActionKind.ANCHOR_DETONATE,
                              var14,
                              var16,
                              this.я(var17),
                              var14 >= var7,
                              false
                           );
                        }
                     }
                  }

                  if (var6 == null && this.Мм() && var21) {
                     List<BlockPos> var23 = this.method_44f__List_1wvunsu(var1, var19, var20);
                     if (!var23.isEmpty()) {
                        BlockPos var25 = var23.getFirst();
                        BlockPos var27 = this.я(var25, var20, var19);
                        AnchorAuraModule.DetonationAssessment var28 = this.я(var25, var27);
                        if (var28 != null && (!var28.placeGlow() || this.method_44f__boolean(var27, var19))) {
                           float var29 = this.я(var25, var1, var1.position(), true, null);
                           AABB var30 = var28.placeGlow() ? new AABB(var27) : null;
                           float var31 = this.я(var25, var30);
                           int var18 = 3 + (var28.placeGlow() ? 1 : 0);
                           var6 = new CombatTargetSelector.Candidate(
                              CombatTargetSelector.AttackKind.ANCHOR,
                              CombatTargetSelector.ActionKind.ANCHOR_CYCLE,
                              var29,
                              var31,
                              this.я(var18),
                              var29 >= var7,
                              false
                           );
                        }
                     }
                  }
               }

               this.З6 = var4;
               this.field_417__UUID_1wvzyt7 = var5;
               this.field_417__K8ZM572a0y2KUlwg_WmnyAxmMkz3l5I0X_7i1vyo = var6;
               return var6;
            }
         }
      } else {
         return null;
      }
   }

   private int method_44f__int(AnchorAuraModule.ActionKind var1) {
      return switch (var1) {
         case PLACE_ANCHOR -> this.З5;
         case CHARGE_ANCHOR, PLACE_GLOW -> this.Зэ;
         case DETONATE -> this.method_49__int();
      };
   }

   private boolean МТ() {
      if (this.Н == null || this.а == null) {
         return false;
      } else if (!this.Н.isRemoved() && this.Н.isAlive() && !this.Н.isSpectator()) {
         double var1 = (double)this.targetRadiusSetting.getValue().floatValue();
         return MC.player.distanceToSqr(this.Н) <= var1 * var1;
      } else {
         return false;
      }
   }

   private float А() {
      float var1 = this.phaseDelaySetting.getValue();
      return this.legitClickSetting.getValue() ? Math.min(var1, 0.0F) : var1;
   }

   private int method_49__int() {
      if (MC.player == null) {
         return -1;
      } else {
         Inventory var1 = MC.player.getInventory();
         int var2 = var1.getSelectedSlot();
         int var3 = -1;
         int var4 = Integer.MAX_VALUE;

         for (int var5 = 0; var5 < 9; var5++) {
            ItemStack var6 = var1.getItem(var5);
            if (!var6.is(Items.GLOWSTONE)) {
               int var7;
               if (var6.isEmpty()) {
                  var7 = 1;
               } else if (!(var6.getItem() instanceof BlockItem)) {
                  var7 = 0;
               } else if (var6.is(Items.RESPAWN_ANCHOR)) {
                  var7 = 3;
               } else {
                  var7 = 2;
               }

               var7 = var7 * 2 + (var5 == var2 ? 0 : 1);
               if (var7 < var4) {
                  var4 = var7;
                  var3 = var5;
               }
            }
         }

         return var3;
      }
   }

   private void Ю衣() {
      BlockState var1 = MC.level.getBlockState(this.а);
      if (!var1.is(Blocks.RESPAWN_ANCHOR)) {
         this.П("DETONATE: якорь @ " + this.а.toShortString() + " исчез — сброс");
         this.ю(ЗиЛ);
      } else {
         int var2 = (Integer)var1.getValue(RespawnAnchorBlock.CHARGE);
         if (var2 < 1) {
            this.method_32("DETONATE: якорь не заряжен (charge=" + var2 + ")");
         } else if (!BlockInteractionResolver.hasPendingPrediction(this.а)) {
            if (var2 < 4 && MC.player.getOffhandItem().is(Items.GLOWSTONE)) {
               this.и("DETONATE: убери светокамень из оффхенда (charge=" + var2 + ")");
               this.Ю1();
            } else {
               int var3 = this.method_49__int();
               if (var3 < 0) {
                  if (this.logsSetting.getValue()) {
                     this.П("DETONATE: нет слота без светокамня — hotbar: " + this.МЪ());
                  }

                  this.Ю1();
               } else {
                  if (this.preventSuicideSetting.getValue()) {
                     AABB var4 = null;
                     if (this.field_441__BlockPos_8chxhf != null && MC.level.getBlockState(this.field_441__BlockPos_8chxhf).is(Blocks.GLOWSTONE)) {
                        var4 = new AABB(this.field_441__BlockPos_8chxhf);
                     }

                     float var5 = this.я(this.а, var4);
                     float var6 = this.method_426__float();
                     this.и(String.format(ЗиO, var5, var6));
                     if (var5 > var6) {
                        this.П(String.format(ЗиТ, var5, var6));
                        if (this.field_441__BlockPos_8chxhf != null
                           && this.Зэ >= 0
                           && this.method_44f__boolean(this.field_441__BlockPos_8chxhf, MC.player.getEyePosition())) {
                           this.field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr = AnchorAuraModule.ActionPhase.PLACE_GLOW;
                           this.elapsedTimer.reset();
                           this.П("DETONATE небезопасно → PLACE_GLOW @ " + this.field_441__BlockPos_8chxhf.toShortString());
                           return;
                        }

                        this.method_32(ЗиЧ);
                        return;
                     }
                  }

                  this.и("DETONATE готов: anchor=" + this.а.toShortString() + " charge=" + var2 + " слот=" + var3);
                  this.я(AnchorAuraModule.ActionKind.DETONATE, this.а);
               }
            }
         }
      }
   }

   private void Ю西() {
      if (this.ЕЛ && this.anchorActionTicks.isDifferentTick(MC.player.tickCount)) {
         this.hotbarSlotLease.release(this);
         this.ЕЛ = false;
      }
   }

   private void Юр() {
      if (MC.level.dimension() == Level.NETHER) {
         this.ы(ЗиЖ);
         this.Ю1();
      } else {
         int var1 = MC.player.tickCount;
         int var2 = this.legitClickSetting.getValue() ? 1 : 2;
         if (this.anchorActionTicks.tryAction(var1, var2)) {
            List<Player> var3 = this.method_434__List_1wvunsu();
            if (var3.isEmpty()) {
               this.ы(ЗиЭ);
               this.Ю1();
            } else {
               Vec3 var4 = MC.player.getEyePosition();
               BlockPos var5 = MC.player.blockPosition();
               boolean var6 = this.method_49__int() >= 0;
               if (var6) {
                  for (Player var8 : var3) {
                     BlockPos var9 = this.method_44f__BlockPos_8chxhf(var8, var4, var5);
                     if (var9 != null) {
                        BlockPos var10 = this.я(var9, var5, var4);
                        AnchorAuraModule.DetonationAssessment var11 = this.я(var9, var10);
                        if (var11 != null && (!var11.placeGlow() || this.method_44f__boolean(var10, var4))) {
                           this.Н = var8;
                           this.а = var9;
                           this.field_441__BlockPos_8chxhf = var10;
                           this.field_417__Deque_4djwhs.clear();
                           this.field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr = var11.placeGlow()
                              ? AnchorAuraModule.ActionPhase.PLACE_GLOW
                              : AnchorAuraModule.ActionPhase.DETONATE;
                           this.anchorActionTicks.markWait(var1);
                           this.field_415_4f__String_10kvj7p = "";
                           this.elapsedTimer.reset();
                           this.П(
                              "reuse anchor @ "
                                 + var9.toShortString()
                                 + " target="
                                 + var8.getGameProfile().name()
                                 + " → "
                                 + this.field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr
                                 + this.я(var11)
                           );
                           this.ЮO();
                           return;
                        }
                     }
                  }
               }

               if (this.Мм() && var6) {
                  for (Player var13 : var3) {
                     List<BlockPos> var14 = this.method_44f__List_1wvunsu(var13, var4, var5);
                     if (!var14.isEmpty()) {
                        BlockPos var15 = var14.get(0);
                        this.field_417__Deque_4djwhs.clear();

                        for (int var16 = 1; var16 < var14.size(); var16++) {
                           this.field_417__Deque_4djwhs.addLast(var14.get(var16));
                        }

                        BlockPos var17 = this.я(var15, var5, var4);
                        this.Н = var13;
                        this.а = var15;
                        this.field_441__BlockPos_8chxhf = var17;
                        this.field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr = AnchorAuraModule.ActionPhase.PLACE_ANCHOR;
                        this.anchorActionTicks.markWait(var1);
                        this.field_415_4f__String_10kvj7p = "";
                        this.elapsedTimer.reset();
                        this.П(
                           "target="
                              + var13.getGameProfile().name()
                              + " anchor="
                              + var15.toShortString()
                              + " glow="
                              + var17.toShortString()
                              + " glow_total="
                              + this.Зя
                              + " запасных="
                              + this.field_417__Deque_4djwhs.size()
                        );
                        this.ЮO();
                        return;
                     }
                  }

                  this.ы(ЗиЙ);
                  this.Ю1();
               } else {
                  this.ы("не хватает предметов — hotbar: " + this.МЪ());
                  this.Ю1();
               }
            }
         }
      }
   }

   private boolean т(BlockPos var1) {
      return this.field_445__BlockPos_8chxhf != null
         && this.field_445__BlockPos_8chxhf.equals(var1)
         && MC.player.tickCount - this.Зй <= BlockInteractionResolver.getPredictionTimeoutTicks();
   }

   private void и(String var1) {
      if (this.logsSetting.getValue()) {
         this.П(var1);
      }
   }

   private boolean 诶(BlockPos var1) {
      if (MC.level == null) {
         return false;
      } else if (!MC.level.getBlockState(var1).canBeReplaced()) {
         return false;
      } else if (!this.С(var1)) {
         return false;
      } else {
         Integer var2 = this.field_41b__Map_i9eozg.get(var1);
         if (var2 != null) {
            if (MC.player.tickCount - var2 < 20) {
               return false;
            }

            this.field_41b__Map_i9eozg.remove(var1);
         }

         return !CrystalTargetSelector.isObsidianPlacementBlocked(var1);
      }
   }

   private static float С(float var0, float var1) {
      float var2 = Math.abs(var0 - var1) % 360.0F;
      return var2 > 180.0F ? 360.0F - var2 : var2;
   }

   private BlockPlacementHit я(BlockPos var1, Vec3 var2, ItemStack var3) {
      if (!MC.level.getBlockState(var1).canBeReplaced()) {
         return null;
      } else {
         double var4 = BlockInteractionResolver.getEffectiveReach((double)this.placementRangeSetting.getValue().floatValue());
         BlockPlacementHit var6 = null;
         double var7 = var4 * var4;

         for (Direction var12 : Direction.values()) {
            BlockPos var13 = var1.relative(var12.getOpposite());
            BlockState var14 = MC.level.getBlockState(var13);
            if (!var14.canBeReplaced()
               && !var14.isAir()
               && !BlockInteractionResolver.hasPendingPrediction(var13)
               && var14.isCollisionShapeFullBlock(MC.level, var13)
               && !BlockInteractionResolver.wouldActivateBlock(var13)) {
               Vec3 var15 = я(var13, var12);
               if (я(var15, var12, var2)) {
                  double var16 = var2.distanceToSqr(var15);
                  if (!(var16 >= var7)) {
                     BlockPlacementHit var18 = new BlockPlacementHit(var13, var12, var15);
                     if (BlockInteractionResolver.canPlaceAt(var1, var18, var3)) {
                        var7 = var16;
                        var6 = var18;
                     }
                  }
               }
            }
         }

         return var6;
      }
   }

   private float я(BlockPos var1, AABB var2) {
      return this.я(var1, MC.player, MC.player.position(), true, var2);
   }

   private boolean я(Vec3 var1, Vec3 var2, BlockPos var3) {
      Vec3 var4 = var2.subtract(var1);
      double var5 = var4.length();
      if (var5 < 1.0E-6) {
         return false;
      } else {
         Vec3 var7 = var1.add(var4.scale((var5 + 0.1) / var5));
         BlockHitResult var8 = MC.level.clip(new ClipContext(var1, var7, Block.OUTLINE, Fluid.NONE, MC.player));
         return var8.getType() == Type.BLOCK && var8.getBlockPos().equals(var3);
      }
   }

   private Vec3 Ю(BlockPlacementHit var1) {
      return this.legitClickSetting.getValue() ? var1.hitVec() : я(var1);
   }

   private boolean Мж() {
      int var1 = MC.player.tickCount;
      if (var1 == this.З2) {
         return this.field_415_4f__boolean;
      } else {
         float var2 = this.я(this.а, this.Н, this.Н.position(), true, null);
         this.field_415_4f__boolean = var2 >= this.minTargetDamageSetting.getValue() * 0.6F;
         this.З2 = var1;
         if (!this.field_415_4f__boolean) {
            this.и(String.format(Зиж, var2));
         }

         return this.field_415_4f__boolean;
      }
   }

   private int я(BlockPos var1, Predicate<BlockState> var2) {
      int var3 = MC.player.tickCount - this.ЗЪ;
      boolean var4 = BlockInteractionResolver.hasPendingPrediction(var1);
      boolean var5 = var2.test(MC.level.getBlockState(var1));
      if (!var4 && var5) {
         return 1;
      } else {
         return var3 > BlockInteractionResolver.getPredictionTimeoutTicks() || var3 >= 2 && !var4 && !var5 ? 0 : -1;
      }
   }

   private static float[] method_44f__floatArray1(Vec3 var0, Vec3 var1) {
      double var2 = var1.x - var0.x;
      double var4 = var1.y - var0.y;
      double var6 = var1.z - var0.z;
      double var8 = Math.sqrt(var2 * var2 + var4 * var4 + var6 * var6);
      if (var8 < 1.0E-6) {
         return new float[]{0.0F, 0.0F};
      } else {
         float var10 = (float)Math.toDegrees(Math.atan2(-var2, var6));
         float var11 = (float)Math.toDegrees(Math.asin(Mth.clamp(-var4 / var8, -1.0, 1.0)));
         return new float[]{var10, var11};
      }
   }

   private BlockPlacementHit method_44f__BlockPlacementHit_1y4ktxb(BlockPos var1, Vec3 var2) {
      if (BlockInteractionResolver.hasPendingPrediction(var1)) {
         return null;
      } else {
         double var3 = BlockInteractionResolver.getEffectiveReach((double)this.placementRangeSetting.getValue().floatValue());
         BlockPlacementHit var5 = null;
         double var6 = var3 * var3;

         for (Direction var11 : Direction.values()) {
            Vec3 var12 = я(var1, var11);
            if (я(var12, var11, var2)) {
               double var13 = var2.distanceToSqr(var12);
               if (var13 < var6) {
                  var6 = var13;
                  var5 = new BlockPlacementHit(var1, var11, var12);
               }
            }
         }

         return var5;
      }
   }

   private float я(int var1) {
      float var2 = this.А();
      float var3 = var2 <= 0.0F ? 0.0F : (float)Math.ceil((double)(var2 / 50.0F));
      return Math.max(1.0F, (float)var1 + var3 * (float)Math.max(0, var1 - 1));
   }

   private BlockPos я(BlockPos var1, BlockPos var2, Vec3 var3) {
      double var4 = BlockInteractionResolver.getEffectiveReach((double)this.placementRangeSetting.getValue().floatValue());
      double var6 = var4 * var4;
      BlockPos var8 = null;
      double var9 = Double.MAX_VALUE;

      for (Direction var12 : Plane.HORIZONTAL) {
         BlockPos var13 = var1.relative(var12);
         if (!var13.equals(var2) && !var13.equals(var2.above())) {
            double var14 = var13.distSqr(var2);
            if (var14 < var9) {
               var9 = var14;
               var8 = var13;
            }
         }
      }

      if (var8 != null && CrystalTargetSelector.distanceToBlockSqr(var3, var8) <= var6) {
         return var8;
      } else {
         for (Direction var17 : Plane.HORIZONTAL) {
            BlockPos var18 = var1.relative(var17);
            if (!var18.equals(var2) && !var18.equals(var2.above()) && CrystalTargetSelector.distanceToBlockSqr(var3, var18) <= var6) {
               return var18;
            }
         }

         return var8 == null ? var1.relative(Direction.EAST) : var8;
      }
   }

   private float я(BlockPos var1, Player var2, Vec3 var3, boolean var4, AABB var5) {
      AABB var6 = var2.getBoundingBox().move(var3.subtract(var2.position()));
      return CrystalCombatMath.getExplosionDamageWithDifficulty(Vec3.atCenterOf(var1), var2, var6, var5, List.of(var1.immutable()), 10.0, var4);
   }

   private BlockPlacementHit я(BlockPos var1, Direction var2, Vec3 var3, double var4) {
      BlockState var6 = MC.level.getBlockState(var1);
      VoxelShape var7 = var6.getShape(MC.level, var1);
      if (var7.isEmpty()) {
         return null;
      } else {
         double var8 = var4 * var4;
         boolean var10 = this.legitClickSetting.getValue();
         double[] var11 = var10 ? field_445__doubleArray1 : field_441__doubleArray1;
         BlockPlacementHit var12 = null;
         double var13 = Double.MAX_VALUE;

         for (AABB var16 : var7.toAabbs()) {
            AABB var17 = var16.move(var1);
            if (я(var17, var2, var3)) {
               for (double var21 : var11) {
                  for (double var26 : var11) {
                     Vec3 var28 = я(var17, var2, var21, var26);
                     if (!(var3.distanceToSqr(var28) > var8)) {
                        Vec3 var29 = var28.subtract(var3);
                        double var30 = var29.length();
                        if (!(var30 < 1.0E-6)) {
                           Vec3 var32 = var3.add(var29.scale((var30 + 0.1) / var30));
                           BlockHitResult var33 = MC.level.clip(new ClipContext(var3, var32, Block.OUTLINE, Fluid.NONE, MC.player));
                           if (var33.getType() == Type.BLOCK
                              && var33.getBlockPos().equals(var1)
                              && var33.getDirection() == var2
                              && !(var3.distanceToSqr(var33.getLocation()) > var8)) {
                              BlockPlacementHit var34 = new BlockPlacementHit(var1.immutable(), var2, var33.getLocation(), var33.isInside());
                              if (!var10) {
                                 return var34;
                              }

                              double var35 = this.method_44f__double(var3, var33.getLocation()) + (Math.abs(var21 - 0.5) + Math.abs(var26 - 0.5)) * 20.0;
                              if (var35 < var13) {
                                 var13 = var35;
                                 var12 = var34;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         return var12;
      }
   }

   private boolean method_35__boolean(String var1) {
      if (this.field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr == AnchorAuraModule.ActionPhase.PLACE_ANCHOR && this.Н != null) {
         Vec3 var2 = MC.player.getEyePosition();
         BlockPos var3 = MC.player.blockPosition();

         BlockPos var4;
         while ((var4 = this.field_417__Deque_4djwhs.pollFirst()) != null) {
            if (this.诶(var4) && this.я(AnchorAuraModule.ActionKind.PLACE_ANCHOR, var4, var2) != null) {
               this.П("запасной якорь @ " + var4.toShortString() + " (причина: " + var1 + ")");
               this.а = var4;
               this.field_441__BlockPos_8chxhf = this.я(var4, var3, var2);
               this.field_417__AnchorAuraModule_nhd63yen6RskvR8T_18kgdec = null;
               this.ЗЪ = -1;
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static boolean я(AABB var0, Direction var1, Vec3 var2) {
      return switch (var1) {
         case UP -> var2.y > var0.maxY;
         case DOWN -> var2.y < var0.minY;
         case EAST -> var2.x > var0.maxX;
         case WEST -> var2.x < var0.minX;
         case SOUTH -> var2.z > var0.maxZ;
         case NORTH -> var2.z < var0.minZ;
         default -> throw new MatchException(null, null);
      };
   }

   private BlockPlacementHit я(BlockPos var1, Vec3 var2, double var3, ItemStack var5) {
      if (!MC.level.getBlockState(var1).canBeReplaced()) {
         return null;
      } else {
         double var6 = BlockInteractionResolver.getEffectiveReach(var3);
         BlockPlacementHit var8 = null;
         double var9 = Double.MAX_VALUE;

         for (Direction var14 : Direction.values()) {
            BlockPos var15 = var1.relative(var14.getOpposite());
            BlockState var16 = MC.level.getBlockState(var15);
            if (!var16.canBeReplaced()
               && !var16.isAir()
               && !var16.is(Blocks.COBWEB)
               && !BlockInteractionResolver.hasPendingPrediction(var15)
               && !BlockInteractionResolver.wouldActivateBlock(var15)) {
               BlockPlacementHit var17 = this.я(var15, var14, var2, var6);
               if (var17 != null && BlockInteractionResolver.canPlaceAt(var1, var17, var5)) {
                  double var18 = this.method_44f__double(var2, var17.hitVec());
                  if (var18 < var9) {
                     var9 = var18;
                     var8 = var17;
                  }
               }
            }
         }

         return var8;
      }
   }

   private void Ю(String var1, boolean var2) {
      if (var1 != null) {
         this.и("reset: " + var1);
      }

      this.field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr = AnchorAuraModule.ActionPhase.IDLE;
      this.anchorActionTicks.clearWait();
      this.field_41b__Map_i9eozg.entrySet().removeIf(var0 -> MC.player != null && MC.player.tickCount - var0.getValue() >= 20);
      this.Н = null;
      this.а = null;
      this.field_441__BlockPos_8chxhf = null;
      this.field_417__AnchorAuraModule_nhd63yen6RskvR8T_18kgdec = null;
      this.Ш = null;
      this.ЗЪ = -1;
      this.field_417__Deque_4djwhs.clear();
      this.З6 = -1;
      this.field_417__UUID_1wvzyt7 = null;
      this.field_417__K8ZM572a0y2KUlwg_WmnyAxmMkz3l5I0X_7i1vyo = null;
      if (!var2) {
         this.Юн();
      }
   }

   private void ЮO() {
      if (this.field_417__AnchorAuraModule_BMOfG7jtVy4uEc3O_1avc5vr != AnchorAuraModule.ActionPhase.IDLE
         && this.field_417__AnchorAuraModule_nhd63yen6RskvR8T_18kgdec == null
         && this.А() <= 0.0F) {
         this.ЮВ();
      }
   }

   private void ю(String var1) {
      this.Ю(var1, false);
      this.ЮЫ();
   }

   private static enum ActionKind {
      PLACE_ANCHOR,
      CHARGE_ANCHOR,
      PLACE_GLOW,
      DETONATE;
   }

   private static enum ActionPhase {
      IDLE,
      PLACE_ANCHOR,
      CHARGE_ANCHOR,
      PLACE_GLOW,
      DETONATE;
   }

   private static record DetonationAssessment(boolean placeGlow, float selfDamage) {
   }

   private static record PendingAction(AnchorAuraModule.ActionKind kind, BlockPos pos, BlockPlacementHit hit, Vec3 lookTarget, int startTick) {
   }
}
