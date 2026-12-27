package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResult.Success;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import sg.mx.MultiPlayerGameModeAccessor;

public class CrystalAuraModule extends Module {
   private int По = -1;
   private int ПЪ = -1;
   private static final int Пй = 6;
   private static final int ПЯ = 0;
   private static final int ПЦ = 0;
   private static final int П4 = 0;
   private static final int Пя = 0;
   private static final int П5 = 0;
   private static final long ЩЗ = 0L;
   private static final long ЩН = 0L;
   private static final long ЩЩ = 0L;
   private final SliderSetting targetRadiusSetting;
   private final SliderSetting placementRangeSetting;
   private final SliderSetting explosionRangeSetting;
   private final SliderSetting minEnemyDamageSetting;
   private final SliderSetting maxSelfDamageSetting;
   private final SliderSetting delaySetting;
   private final SliderSetting predictionTicksSetting;
   private final BooleanSetting placeObsidianSetting;
   private final BooleanSetting ЕБ;
   private final BooleanSetting Е西;
   private final BooleanSetting ЕК;
   private final BooleanSetting preventSuicideSetting;
   private final BooleanSetting ЕО;
   private final BooleanSetting renderPositionSetting;
   private final BooleanSetting logsSetting;
   private final BooleanSetting ЕУ;
   private final ActionSetting field_414__ActionSetting_1k40qf3;
   private final ActionSetting Ш;
   private final ElapsedTimer elapsedTimer;
   private final PlacementRotationCoordinator placementRotationCoordinator;
   private final HotbarSlotLease hotbarSlotLease;
   private final EntityExpiryTracker entityExpiryTracker;
   private ClientLevel в;
   private Player field_437__Player_z1vgfo;
   private int Пэ;
   private BlockPos А;
   private UUID л;
   private final TargetBlockHistory targetBlockHistory;
   private BlockPlacementHit blockPlacementHit;
   private float ПЧ;
   private int П2;
   private final Map<BlockPos, Integer> Е_;
   private final Map<BlockPos, Integer> Е0;
   private final Map<BlockPos, Integer> Еу;
   private final Map<BlockPos, Integer> ЕI;
   private BlockPos г;
   private int П6;
   private BlockPos Ж;
   private CrystalAuraModule.PendingAction field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii;
   private int П8;
   private final List<PlacementRenderMarker> placementMarkers;
   private final CrystalGhostRenderer ghostRenderer;
   private Vec3 С;
   private long Ща;
   private BlockPos Э;
   private float Пв;
   private long Щс;
   private String 必0;
   private int Пю;
   private UUID field_414__UUID_1wvzyt7;
   private CombatTargetSelector.Candidate field_41d__K8ZM572a0y2KUlwg_WmnyAxmMkz3l5I0X_7i1vyo;
   private int Пм;
   private boolean а弟;
   private float Пж;
   private int Пь;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<PlayerSyncEvent> playerSyncEventListener;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private static final String MODULE_NAME = new String("CrystalAura");
   private static final String MODULE_DESCRIPTION = new String("Автоматически ставит обсидиан/кристал в выгодных условиях");
   private static final String сНй = new String("Радиус цели");
   private static final float сНЯ = 8.0F;
   private static final float сНЦ = 4.0F;
   private static final float сН4 = 12.0F;
   private static final float сНя = 0.5F;
   private static final String сН5 = new String("Дальность установки");
   private static final float сНэ = 4.5F;
   private static final float сН2 = 3.0F;
   private static final float сН6 = 6.0F;
   private static final float сН8 = 0.1F;
   private static final String сНю = new String("Дальность взрыва");
   private static final float сНм = 3.0F;
   private static final float сНь = 6.0F;
   private static final float сНи = 0.1F;
   private static final String сНе = new String("Мин. урон врагу");
   private static final float сНМ = 6.0F;
   private static final float сНч = 20.0F;
   private static final float сНп = 0.5F;
   private static final String сНЫ = new String("Макс. урон себе");
   private static final float сН诶 = 8.0F;
   private static final float сНБ = 20.0F;
   private static final float сН西 = 0.5F;
   private static final String сНК = new String("Задержка");
   private static final float сН弟 = 500.0F;
   private static final float сНО = 10.0F;
   private static final String сНВ = new String("Предикт тиков");
   private static final float сНЬ = 4.0F;
   private static final String сНУ = new String("Ставить обсидиан");
   private static final String сНб = new String("Обход Matrix");
   private static final String сНС = new String("Не ждать подтверждение сервером");
   private static final String сНд = new String("Легитный");
   private static final String сНИ = new String("Анти-суицид");
   private static final String сН9 = new String("Авто подкоп");
   private static final String сНк = new String("Рендер позиции");
   private static final String сН3 = new String("Логи");
   private static final String сН衣 = new String("Сейвить себя");
   private static final String сНХ = new String("Пресет ReallyWorld");
   private static final String сН1 = new String("Пресет LonyGrief");
   private static final String сНн = new String("Trap sequence is building");
   private static final float сН_ = 8.0F;
   private static final String сН0 = new String("action timeout");
   private static final float сНу = Float.MAX_VALUE;
   private static final float сНI = 8.0F;
   private static final float сНы = 50.0F;
   private static final double сНш = 2.0;
   private static final long сНц = 450L;
   private static final float сЩЕ = 900.0F;
   private static final float сЩЗ = 0.4F;
   private static final float сЩН = 0.6F;
   private static final float сЩЩ = 0.39215687F;
   private static final long сЩа = 300L;
   private static final long сЩс = 140L;
   private static final long сЩх = 140L;
   private static final float сЩ必 = 160.0F;
   private static final float сЩП = 0.55F;
   private static final float сЩф = 0.45F;
   private static final float сЩл = 0.45F;
   private static final float сЩД = 0.4F;
   private static final float сЩШ = 0.5F;
   private static final double сЩР = 0.5;
   private static final double сЩз = 0.5;
   private static final double сЩр = 0.5;
   private static final double сЩГ = 0.5;
   private static final float сЩт = 0.05F;
   private static final double сЩА = 0.1;
   private static final double сЩг = 0.1;
   private static final double сЩЖ = 0.1;
   private static final double сЩЭ = Double.MAX_VALUE;
   private static final double сЩЙ = 1.5;
   private static final String сЩФ = new String("crystal is gone or out of range");
   private static final float сЩЮ = 8.0F;
   private static final String сЩъ = new String("mining no longer allowed");
   private static final String сЩЛ = new String("placement invalidated");
   private static final float сЩO = 1.0E-4F;
   private static final float сЩТ = 1.0E-6F;
   private static final float сЩЧ = 0.15F;
   private static final String сЩв = new String("DuplicateRotPlace nudge yawΔ=%.4f → %.4f");
   private static final long сЩж = 180L;
   private static final double сЩщ = 2.0;
   private static final float сЩ7 = 1.0E-5F;
   private static final double сЩl = 2.0;
   private static final float сЩо = 8.0F;
   private static final float сЩЪ = 4.5F;
   private static final float сЩй = 3.0F;
   private static final float сЩЯ = 6.0F;
   private static final float сЩЦ = 10.0F;
   private static final float сЩ4 = 10.0F;
   private static final float сЩя = 10.5F;
   private static final float сЩ5 = 6.0F;
   private static final float сЩэ = 6.0F;
   private static final float сЩ2 = 6.0F;
   private static final float сЩ6 = 13.5F;

   public CombatTargetSelector.Candidate method_425__K8ZM572a0y2KUlwg_WmnyAxmMkz3l5I0X_7i1vyo(Player var1) {
      if (this.isEnabled() && var1 != null && MC.player != null && MC.level != null && MC.gameMode != null && var1.isAlive() && !var1.isSpectator()) {
         int var2 = MC.player.tickCount;
         UUID sx = var1.getUUID();
         if (this.Пю == var2 && sx.equals(this.field_414__UUID_1wvzyt7)) {
            return this.field_41d__K8ZM572a0y2KUlwg_WmnyAxmMkz3l5I0X_7i1vyo;
         } else {
            CombatTargetSelector.Candidate sxx = null;
            Vec3 sxxx = MC.player.getEyePosition();
            List<Player> sxxxx = List.of(var1);
            List<Player> sxxxxx = this.必(this.targetRadiusSetting.getValue() + 8.0F);
            if (this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii != null) {
               if (this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.kind() == CrystalAuraModule.ActionKind.ATTACK
                  && this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.crystal() != null
                  && this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.crystal().isAlive()) {
                  float sxxxxxx = CrystalCombatMath.getExplosionDamage(this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.crystal().position(), var1);
                  float sxxxxxxx = CrystalCombatMath.getExplosionDamage(
                     this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.crystal().position(), MC.player
                  );
                  sxx = new CombatTargetSelector.Candidate(
                     CombatTargetSelector.AttackKind.CRYSTAL,
                     CombatTargetSelector.ActionKind.CRYSTAL_EXPLODE,
                     sxxxxxx,
                     sxxxxxxx,
                     1.0F,
                     sxxxxxx >= var1.getHealth() + var1.getAbsorptionAmount(),
                     true
                  );
               } else if (this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.planBase() != null) {
                  CrystalPlacementAction sxxxxxx = this.Ж(this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.planBase(), sxxxx, sxxxxx, sxxx);
                  if (sxxxxxx != null) {
                     sxx = this.Ж(sxxxxxx, var1, this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.kind() != CrystalAuraModule.ActionKind.DIG);
                  }
               }

               if (sxx == null && this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.kind() != CrystalAuraModule.ActionKind.DIG) {
                  sxx = this.method_5fc5__K8ZM572a0y2KUlwg_WmnyAxmMkz3l5I0X_7i1vyo(var1);
               }
            }

            if (sxx == null && (!this.ЕI.isEmpty() || !this.Еу.isEmpty() || this.entityExpiryTracker.hasEntries())) {
               sxx = this.method_5fc5__K8ZM572a0y2KUlwg_WmnyAxmMkz3l5I0X_7i1vyo(var1);
            }

            if (sxx == null) {
               float sxxxxxx = this.ХД();
               CrystalBreakTarget sxxxxxxx = CrystalTargetSelector.findBreakTarget(
                  sxxxx,
                  sxxx,
                  this.explosionRangeSetting.getValue(),
                  this.maxSelfDamageSetting.getValue(),
                  this.minEnemyDamageSetting.getValue(),
                  sxxxxxx,
                  sxxxxx
               );
               if (sxxxxxxx != null) {
                  sxx = new CombatTargetSelector.Candidate(
                     CombatTargetSelector.AttackKind.CRYSTAL,
                     CombatTargetSelector.ActionKind.CRYSTAL_EXPLODE,
                     sxxxxxxx.enemyDamage(),
                     sxxxxxxx.selfDamage(),
                     1.0F,
                     sxxxxxxx.enemyDamage() >= var1.getHealth() + var1.getAbsorptionAmount(),
                     false
                  );
               } else {
                  boolean sxxxxxxxx = this.уЧ() && !MC.player.getCooldowns().isOnCooldown(Items.END_CRYSTAL.getDefaultInstance());
                  if (sxxxxxxxx) {
                     boolean sxxxxxxxxx = this.placeObsidianSetting.getValue() && this.е(Items.OBSIDIAN) >= 0;
                     List<CrystalPlayerSnapshot> sxxxxxxxxxx = this.В(sxxxx);
                     float sxxxxxxxxxxx = (float)BlockInteractionResolver.getEffectiveReach((double)this.placementRangeSetting.getValue().floatValue());
                     float sxxxxxxxxxxxx = (float)Math.min((double)this.explosionRangeSetting.getValue().floatValue(), MC.player.entityInteractionRange());
                     BlockPos sxxxxxxxxxxxxx = this.Ж != null ? this.Ж : (this.г != null && var2 - this.П6 <= 80 ? this.г : null);
                     List<BlockPos> sxxxxxxxxxxxxxx = new ArrayList<>(this.Е_.keySet());
                     sxxxxxxxxxxxxxx.addAll(this.Е0.keySet());
                     sxxxxxxxxxxxxxx.addAll(this.Еу.keySet());
                     sxxxxxxxxxxxxxx.addAll(this.ЕI.keySet());
                     CrystalPlacementAction sxxxxxxxxxxxxxxx = CrystalTargetSelector.findPlacement(
                        sxxxxxxxxxx,
                        sxxx,
                        sxxxxxxxxxxx,
                        sxxxxxxxxxxxx,
                        this.maxSelfDamageSetting.getValue(),
                        this.minEnemyDamageSetting.getValue(),
                        sxxxxxxxxx,
                        false,
                        sxxxxxx,
                        sxxxxx,
                        null,
                        0.0F,
                        sxxxxxxxxxxxxx,
                        sxxxxxxxxxxxxxx,
                        this.Е西.getValue()
                     );
                     if (sxxxxxxxxxxxxxxx == null && this.ЕО.getValue()) {
                        sxxxxxxxxxxxxxxx = CrystalTargetSelector.findPlacement(
                           sxxxxxxxxxx,
                           sxxx,
                           sxxxxxxxxxxx,
                           sxxxxxxxxxxxx,
                           this.maxSelfDamageSetting.getValue(),
                           this.minEnemyDamageSetting.getValue(),
                           sxxxxxxxxx,
                           true,
                           sxxxxxx,
                           sxxxxx,
                           this.А,
                           this.ПЧ,
                           sxxxxxxxxxxxxx,
                           sxxxxxxxxxxxxxx,
                           this.Е西.getValue()
                        );
                     }

                     if (sxxxxxxxxxxxxxxx != null) {
                        sxx = this.Ж(sxxxxxxxxxxxxxxx, var1, false);
                     }
                  }
               }
            }

            this.Пю = var2;
            this.field_414__UUID_1wvzyt7 = sx;
            this.field_41d__K8ZM572a0y2KUlwg_WmnyAxmMkz3l5I0X_7i1vyo = sxx;
            return sxx;
         }
      } else {
         return null;
      }
   }

   private void У7() {
      this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii = null;
      this.а弟 = false;
      this.У2();
      this.Ун();
      this.Уа();
   }

   private BlockPos Ж(List<Player> var1) {
      Player var2 = null;
      double var3 = Double.MAX_VALUE;

      for (Player var6 : var1) {
         double var7 = MC.player.distanceToSqr(var6);
         if (var7 < var3) {
            var3 = var7;
            var2 = var6;
         }
      }

      if (var2 == null) {
         return null;
      } else {
         double var11 = var2.getX() - MC.player.getX();
         double var12 = var2.getZ() - MC.player.getZ();
         if (Math.sqrt(var11 * var11 + var12 * var12) > (double)this.placementRangeSetting.getValue().floatValue() + 1.5) {
            return null;
         } else if (Math.abs(var2.getY() - MC.player.getY()) > 1.0) {
            return null;
         } else {
            Direction var9 = Math.abs(var11) > Math.abs(var12)
               ? (var11 > 0.0 ? Direction.EAST : Direction.WEST)
               : (var12 > 0.0 ? Direction.SOUTH : Direction.NORTH);
            BlockPos var10 = MC.player.blockPosition().relative(var9);
            if (!MC.level.getBlockState(var10).canBeReplaced()) {
               return null;
            } else {
               return CrystalTargetSelector.isObsidianPlacementBlocked(var10) ? null : var10;
            }
         }
      }
   }

   private void method_38(WorldRenderEvent var1) {
      if (MC.player != null && MC.level != null) {
         if (!this.renderPositionSetting.getValue()) {
            this.placementMarkers.clear();
            this.Э = null;
            this.ghostRenderer.clear();
         } else {
            long var2 = System.currentTimeMillis();
            Iterator<PlacementRenderMarker> var4 = this.placementMarkers.iterator();

            while (var4.hasNext()) {
               PlacementRenderMarker var5 = var4.next();
               float var6 = (float)(var2 - var5.createdAt()) / 900.0F;
               if (var6 >= 1.0F) {
                  var4.remove();
               } else {
                  float var7 = 0.4F + 0.6F * var6;
                  float var8 = (1.0F - var6) * 0.39215687F;
                  this.Ж(var1, var5.pos(), var7, ColorUtils.withOpacity(ColorUtils.opaqueRgb(45, 125, 255), var8));
               }
            }

            this.ghostRenderer.render(var1);
            this.Ж(var1, var2);
         }
      }
   }

   private void У1() {
      if (this.Е西.getValue()) {
         this.ЕI.clear();
         this.Еу.clear();
      } else {
         int var1 = MC.player.tickCount;
         Iterator<Entry<BlockPos, Integer>> var2 = this.ЕI.entrySet().iterator();

         while (var2.hasNext()) {
            Entry var3 = var2.next();
            BlockPos var4 = (BlockPos)var3.getKey();
            int var5 = var1 - (Integer)var3.getValue();
            if (!BlockInteractionResolver.hasPendingPrediction(var4) && MC.level.getBlockState(var4).is(Blocks.OBSIDIAN)) {
               this.г = var4;
               this.П6 = var1;
               var2.remove();
            } else if (var5 > BlockInteractionResolver.getPredictionTimeoutTicks() || var5 >= 2 && !BlockInteractionResolver.hasPendingPrediction(var4)) {
               this.Е0.put(var4, var1 + 4);
               if (this.logsSetting.getValue()) {
                  this.Шк("obsidian not confirmed: " + var4.toShortString());
               }

               var2.remove();
            }
         }

         Iterator<Entry<BlockPos, Integer>> var6 = this.Еу.entrySet().iterator();

         while (var6.hasNext()) {
            Entry var7 = var6.next();
            BlockPos var8 = (BlockPos)var7.getKey();
            if (this.Ж(var8.above()) != null) {
               var6.remove();
            } else if (var1 - (Integer)var7.getValue() > this.Жх()) {
               this.Е0.put(var8, var1 + 3);
               if (this.logsSetting.getValue()) {
                  this.Шк("crystal spawn not confirmed: " + var8.above().toShortString());
               }

               var6.remove();
            }
         }
      }
   }

   private void Ж(BlockPos var1, UUID var2) {
      if (!this.Е_.containsKey(var1) && CrystalTargetSelector.canMineBlock(MC.level.getBlockState(var1))) {
         BlockPlacementHit var3 = var1.equals(this.А)
            ? BlockInteractionResolver.refreshHit(
               this.blockPlacementHit, MC.player.getEyePosition(), (double)this.placementRangeSetting.getValue().floatValue()
            )
            : null;
         if (var3 == null) {
            var3 = BlockInteractionResolver.findClosestFace(var1, MC.player.getEyePosition(), (double)this.placementRangeSetting.getValue().floatValue());
         }

         if (var3 == null) {
            this.Е_.put(var1.immutable(), MC.player.tickCount + 10);
            this.У2();
            this.УД();
         } else {
            if (!var1.equals(this.А)) {
               this.У2();
               this.А = var1.immutable();
               this.П2 = MC.player.tickCount;
               this.ПЧ = 0.0F;
            }

            this.л = var2;
            this.Ж(CrystalAuraModule.ActionKind.DIG, var1, var3, null, var2 == null ? this.Ж : null);
         }
      } else {
         this.У2();
         this.УД();
      }
   }

   private void Ух() {
      Player var1 = AutoTrapQueries.getTarget();
      if (this.ЕО.getValue() && var1 != null) {
         this.targetBlockHistory.update(var1.getUUID(), var1.blockPosition(), MC.player.tickCount, this.уз());
      } else {
         this.targetBlockHistory.clear();
      }
   }

   private void Ур() {
      this.ghostRenderer.clear();
      this.С = null;
      this.Ща = 0L;
      this.targetBlockHistory.clear();
      this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii = null;
      this.а弟 = false;
      this.Пм = -1;
      this.У2();
      this.Ун();
      this.Уа();
      this.ЕI.clear();
      this.Еу.clear();
      this.entityExpiryTracker.clear();
      this.П8 = -1;
      this.г = null;
      this.Ж = null;
      this.Е_.clear();
      this.Е0.clear();
      this.placementMarkers.clear();
      this.Э = null;
      this.Пж = Float.NaN;
      this.Пь = 1;
      this.Пю = -1;
      this.field_414__UUID_1wvzyt7 = null;
      this.field_41d__K8ZM572a0y2KUlwg_WmnyAxmMkz3l5I0X_7i1vyo = null;
   }

   private boolean method_416__boolean(CrystalAuraModule.PendingAction var1) {
      return this.method_416__InteractionHand_mvgtrk(var1) == InteractionHand.MAIN_HAND
         && (var1.kind() != CrystalAuraModule.ActionKind.ATTACK || this.ЕК.getValue());
   }

   public void УУ() {
      if (MC.player != null) {
         this.По = MC.player.tickCount;
         this.У7();
         this.ПЧ = 0.0F;
         this.П2 = 0;
         this.Пю = -1;
         this.field_41d__K8ZM572a0y2KUlwg_WmnyAxmMkz3l5I0X_7i1vyo = null;
      }
   }

   public boolean Ж(Player var1, BlockPos var2) {
      return this.isEnabled()
         && this.ЕО.getValue()
         && MC.player != null
         && MC.level != null
         && this.в == MC.level
         && this.field_437__Player_z1vgfo == MC.player
         && var1 != null
         && this.targetBlockHistory.contains(var1.getUUID(), var1.blockPosition(), var2, MC.player.tickCount);
   }

   private boolean Ж(PlayerSyncEvent var1, CrystalAuraModule.PendingAction var2) {
      float var3 = DimasikClient.getInstance().getServices().getOutgoingPlayerState().getYaw();
      float var4 = Math.abs(Mth.wrapDegrees(var1.getYaw() - var3));
      if (var4 > 2.0F && !Float.isNaN(this.Пж) && !(Math.abs(var4 - this.Пж) >= 1.0E-4F)) {
         float var5 = MouseSensitivityMath.getRotationStep();
         if (var5 < 1.0E-6F) {
            var5 = 0.15F;
         }

         float var6 = var1.getYaw();
         float var7 = var1.getPitch();

         for (int var8 = 0; var8 < 2; var8++) {
            float var9 = var6 + (float)this.Пь * var5 * (float)(var8 + 1);
            this.Пь = -this.Пь;
            var1.setYaw(var9);
            MC.player.setYRot(var9);
            MC.player.setXRot(var7);
            if (BlockInteractionResolver.raycastFromSync(var2.hit(), (double)this.placementRangeSetting.getValue().floatValue(), var1, this.Е西.getValue())
               != null) {
               if (this.logsSetting.getValue()) {
                  this.Шк(String.format(сЩв, var4, Math.abs(Mth.wrapDegrees(var9 - var3))));
               }

               return true;
            }
         }

         var1.setYaw(var6);
         MC.player.setYRot(var6);
         MC.player.setXRot(var7);
         return false;
      } else {
         return true;
      }
   }

   private boolean уя() {
      ModuleRegistry var1 = DimasikClient.getInstance().getManagers().getModules();
      AutoWebTrapModule var2 = var1.getAutoWebTrap();
      return AutoTrapQueries.hasPlacementWork() || var2 != null && var2.hasPlacementWork();
   }

   private void ШП(PlayerTickEvent var1) {
      if (MC.player == null || this.По != MC.player.tickCount) {
         if (this.в != MC.level || this.field_437__Player_z1vgfo != MC.player || MC.player != null && MC.player.tickCount < this.Пэ) {
            this.Ур();
            this.в = MC.level;
            this.field_437__Player_z1vgfo = MC.player;
         }

         if (MC.player != null && MC.level != null && MC.gameMode != null && MC.player.isAlive() && !MC.player.isSpectator()) {
            this.Пэ = MC.player.tickCount;
            this.Ух();
            if (DimasikClient.getInstance().getManagers().getModules().getAimbot().Ив()) {
               this.У7();
            } else if (this.уя()) {
               this.Шч(сНн);
            } else {
               this.УO();
               this.У1();
               if (this.Е西.getValue()) {
                  this.entityExpiryTracker.clear();
               } else {
                  this.entityExpiryTracker.tick(MC.player.tickCount, var0 -> {
                     if (MC.level.getEntity(var0) instanceof EndCrystal var1x && var1x.isAlive()) {
                        return true;
                     }

                     return false;
                  });
               }

               CrystalTargetSelector.аХ = this.logsSetting.getValue();
               List<Player> var2 = this.ШХ();
               if (!var2.isEmpty() && !MC.player.isUsingItem()) {
                  this.必0 = "";
                  Vec3 var3 = MC.player.getEyePosition();
                  List<Player> var4 = this.必(this.targetRadiusSetting.getValue() + 8.0F);
                  if (this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii != null) {
                     if (MC.player.tickCount - this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.tick() > 6) {
                        this.Ш4(сН0);
                     } else {
                        if (this.Ж(var2, var4, var3)) {
                           Player var17 = var2.getFirst();
                           if (this.Ж(var17, this.method_425__K8ZM572a0y2KUlwg_WmnyAxmMkz3l5I0X_7i1vyo(var17))) {
                              this.У7();
                              return;
                           }

                           this.УС();
                           return;
                        }

                        this.У7();
                     }
                  }

                  if (this.delaySetting.getValue() > 0.0F && !this.elapsedTimer.hasElapsedStrict(this.delaySetting.getValue().longValue())) {
                     if (!this.Ж(var3, var2, var4)) {
                        this.УД();
                     }
                  } else if (this.entityExpiryTracker.hasEntries()) {
                     this.У2();
                     this.УД();
                  } else {
                     float var5 = this.ХД();
                     CrystalBreakTarget var6 = CrystalTargetSelector.findBreakTarget(
                        var2,
                        var3,
                        this.explosionRangeSetting.getValue(),
                        this.maxSelfDamageSetting.getValue(),
                        this.minEnemyDamageSetting.getValue(),
                        var5,
                        var4
                     );
                     if (var6 != null) {
                        Player var7 = var2.getFirst();
                        CombatTargetSelector.Candidate var8 = new CombatTargetSelector.Candidate(
                           CombatTargetSelector.AttackKind.CRYSTAL,
                           CombatTargetSelector.ActionKind.CRYSTAL_EXPLODE,
                           var6.enemyDamage(),
                           var6.selfDamage(),
                           1.0F,
                           var6.enemyDamage() >= var7.getHealth() + var7.getAbsorptionAmount(),
                           false
                        );
                        if (this.Ж(var7, var8)) {
                           this.У7();
                           return;
                        }

                        if (this.Ж(var6.crystal())) {
                           return;
                        }
                     }

                     if (!this.ЕI.isEmpty() || !this.Еу.isEmpty()) {
                        this.У2();
                        this.УД();
                     } else if (!this.р(var2)) {
                        boolean var18 = this.уЧ() && !MC.player.getCooldowns().isOnCooldown(Items.END_CRYSTAL.getDefaultInstance());
                        if (!this.ЕО.getValue() || !var18 || !this.Ж(var2, var3)) {
                           boolean var19 = this.placeObsidianSetting.getValue() && this.е(Items.OBSIDIAN) >= 0;
                           List<CrystalPlayerSnapshot> var9 = this.В(var2);
                           float var10 = (float)BlockInteractionResolver.getEffectiveReach((double)this.placementRangeSetting.getValue().floatValue());
                           float var11 = (float)Math.min((double)this.explosionRangeSetting.getValue().floatValue(), MC.player.entityInteractionRange());
                           BlockPos var12 = this.Ж != null ? this.Ж : (this.г != null && MC.player.tickCount - this.П6 <= 80 ? this.г : null);
                           ArrayList<BlockPos> var13 = new ArrayList<>(this.Е_.keySet());
                           var13.addAll(this.Е0.keySet());
                           var13.addAll(this.Еу.keySet());
                           var13.addAll(this.ЕI.keySet());
                           CrystalPlacementAction var14 = var18
                              ? CrystalTargetSelector.findPlacement(
                                 var9,
                                 var3,
                                 var10,
                                 var11,
                                 this.maxSelfDamageSetting.getValue(),
                                 this.minEnemyDamageSetting.getValue(),
                                 var19,
                                 false,
                                 var5,
                                 var4,
                                 null,
                                 0.0F,
                                 var12,
                                 var13,
                                 this.Е西.getValue()
                              )
                              : null;
                           if (var14 != null) {
                              Player var22 = var2.getFirst();
                              if (this.Ж(var22, this.Ж(var14, var22, false))) {
                                 this.У7();
                              } else {
                                 this.У2();
                                 this.Ж = var14.pos();
                                 if (var14.needsObsidian()) {
                                    this.method_416__boolean(var14.pos(), true);
                                 } else {
                                    this.method_44d__boolean(var14.pos());
                                 }
                              }
                           } else {
                              if (!this.ЕО.getValue() || !var18) {
                                 this.У2();
                              }

                              if (this.А != null) {
                                 Player var15 = var2.getFirst();
                                 CombatTargetSelector.Candidate var16 = this.method_425__K8ZM572a0y2KUlwg_WmnyAxmMkz3l5I0X_7i1vyo(var15);
                                 if (var16 != null && var16.kind() == CombatTargetSelector.ActionKind.CRYSTAL_DIG && this.Ж(var15, var16)) {
                                    this.У2();
                                    this.УД();
                                    return;
                                 }
                              }

                              if (!this.Ж(var3, var2, var4)) {
                                 var14 = var18 && this.ЕО.getValue()
                                    ? CrystalTargetSelector.findPlacement(
                                       var9,
                                       var3,
                                       var10,
                                       var11,
                                       this.maxSelfDamageSetting.getValue(),
                                       this.minEnemyDamageSetting.getValue(),
                                       var19,
                                       true,
                                       var5,
                                       var4,
                                       this.А,
                                       this.ПЧ,
                                       var12,
                                       var13,
                                       this.Е西.getValue()
                                    )
                                    : null;
                                 if (this.logsSetting.getValue()) {
                                    this.Шк(CrystalTargetSelector.debugSummary);
                                 }

                                 if (var14 == null) {
                                    this.УД();
                                 } else {
                                    Player var21 = var2.getFirst();
                                    if (this.Ж(var21, this.Ж(var14, var21, false))) {
                                       this.У2();
                                       this.УД();
                                    } else {
                                       this.Ж = var14.pos();
                                       if (var14.digPos() != null) {
                                          this.Д(var14.digPos());
                                       } else if (var14.needsObsidian()) {
                                          this.method_416__boolean(var14.pos(), true);
                                       } else {
                                          this.method_44d__boolean(var14.pos());
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  this.У7();
                  this.Ж = null;
               }
            }
         } else {
            this.Ур();
         }
      }
   }

   private boolean р(List<Player> var1) {
      if (this.ЕУ.getValue() && this.е(Items.OBSIDIAN) != -1) {
         BlockPos var2 = this.Ж(var1);
         return var2 != null && !this.ЕI.containsKey(var2) && !this.Е0.containsKey(var2) ? this.method_416__boolean(var2, false) : false;
      } else {
         return false;
      }
   }

   private boolean method_44d__boolean(BlockPos var1) {
      if (!this.Еу.containsKey(var1) && CrystalTargetSelector.isClearCrystalBase(var1)) {
         BlockPlacementHit var2 = BlockInteractionResolver.findCrystalPlacement(
            var1, MC.player.getEyePosition(), (double)this.placementRangeSetting.getValue().floatValue(), this.Е西.getValue()
         );
         return this.Ж(CrystalAuraModule.ActionKind.CRYSTAL, var1, var2, null, var1);
      } else {
         return false;
      }
   }

   private boolean Ж(CrystalAuraModule.ActionKind var1, BlockPos var2, BlockPlacementHit var3, EndCrystal var4, BlockPos var5) {
      if (var1 != CrystalAuraModule.ActionKind.ATTACK && var3 == null) {
         this.Е0.put(var2.immutable(), MC.player.tickCount + 6);
         if (this.logsSetting.getValue()) {
            this.Шк("no reachable face at " + var2.toShortString());
         }

         this.УД();
         return false;
      } else {
         if (var1 != CrystalAuraModule.ActionKind.DIG) {
            this.У2();
         }

         this.а弟 = false;
         this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii = new CrystalAuraModule.PendingAction(
            var1, var2.immutable(), var3, var4, MC.player.tickCount, var5
         );
         if (!this.Х(this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii)) {
            this.У7();
            return false;
         } else {
            this.УС();
            return this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii != null;
         }
      }
   }

   private void Шч(String var1) {
      if (this.logsSetting.getValue() && !var1.equals(this.必0)) {
         this.Шк("paused: " + var1);
      }

      this.必0 = var1;
      this.У7();
   }

   private void Уи() {
      this.targetRadiusSetting.setValue(8.0F);
      this.placementRangeSetting.setValue(4.5F);
      this.explosionRangeSetting.setValue(3.0F);
      this.minEnemyDamageSetting.setValue(6.0F);
      this.maxSelfDamageSetting.setValue(10.0F);
      this.delaySetting.setValue(10.0F);
      this.predictionTicksSetting.setValue(2.0F);
      this.placeObsidianSetting.setValue(Boolean.valueOf(true));
      this.ЕБ.setValue(Boolean.valueOf(false));
      this.ЕК.setValue(Boolean.valueOf(true));
      this.preventSuicideSetting.setValue(Boolean.valueOf(true));
      this.ЕО.setValue(Boolean.valueOf(true));
      this.renderPositionSetting.setValue(Boolean.valueOf(true));
      this.logsSetting.setValue(Boolean.valueOf(false));
      this.ЕУ.setValue(Boolean.valueOf(false));
   }

   private void method_416__void(BlockPos position, boolean crystal) {
      if (this.renderPositionSetting.getValue() && position != null) {
         if (crystal) {
            this.ghostRenderer.addPlacement(Vec3.atBottomCenterOf(position));
         } else {
            long nowMillis = System.currentTimeMillis();
            long minimumCreatedAt = nowMillis - 180L;

            for (int index = 0; index < this.placementMarkers.size(); index++) {
               PlacementRenderMarker marker = this.placementMarkers.get(index);
               if (marker.crystal() == crystal && marker.pos().equals(position)) {
                  this.placementMarkers.set(index, new PlacementRenderMarker(marker.pos(), crystal, Math.max(marker.createdAt(), minimumCreatedAt)));
                  return;
               }
            }

            this.placementMarkers.add(new PlacementRenderMarker(position.immutable(), crystal, nowMillis));
         }
      }
   }

   public Vec3 С() {
      if (!this.isEnabled() || !this.renderPositionSetting.getValue() || this.в != MC.level || this.field_437__Player_z1vgfo != MC.player) {
         return null;
      } else if (this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii != null) {
         return this.method_416__Vec3_1tpvibv(this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii);
      } else if (this.А != null) {
         return Vec3.atCenterOf(this.А);
      } else {
         return System.currentTimeMillis() < this.Ща ? this.С : null;
      }
   }

   private CombatTargetSelector.Candidate method_5fc5__K8ZM572a0y2KUlwg_WmnyAxmMkz3l5I0X_7i1vyo(Player var1) {
      float var2 = Math.max(0.0F, this.minEnemyDamageSetting.getValue());
      return new CombatTargetSelector.Candidate(
         CombatTargetSelector.AttackKind.CRYSTAL,
         CombatTargetSelector.ActionKind.CRYSTAL_WAIT,
         var2,
         0.0F,
         Math.max(2.0F, (float)this.Жх()),
         var2 >= var1.getHealth() + var1.getAbsorptionAmount(),
         true
      );
   }

   private boolean Х(CrystalAuraModule.PendingAction var1) {
      int var2 = this.method_416__int(var1);
      if (var2 < 0) {
         return false;
      } else if (var1.kind() != CrystalAuraModule.ActionKind.ATTACK && var1.kind() != CrystalAuraModule.ActionKind.DIG) {
         ItemStack var3 = this.method_416__InteractionHand_mvgtrk(var1) == InteractionHand.OFF_HAND
            ? MC.player.getOffhandItem()
            : MC.player.getInventory().getItem(var2);
         return !var3.isEmpty() && !MC.player.getCooldowns().isOnCooldown(var3);
      } else {
         return true;
      }
   }

   private int е(Item var1) {
      if (MC.player == null) {
         return -1;
      } else {
         int var2 = MC.player.getInventory().getSelectedSlot();
         if (MC.player.getInventory().getItem(var2).is(var1)) {
            return var2;
         } else {
            for (int var3 = 0; var3 < 9; var3++) {
               if (MC.player.getInventory().getItem(var3).is(var1)) {
                  return var3;
               }
            }

            return -1;
         }
      }
   }

   private boolean ъ(BlockPos var1) {
      return var1.equals(this.Ж)
         || this.Еу.containsKey(var1)
         || this.ЕI.containsKey(var1)
         || this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii != null
            && (
               var1.equals(this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.planBase())
                  || (
                        this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.kind() == CrystalAuraModule.ActionKind.CRYSTAL
                           || this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.kind() == CrystalAuraModule.ActionKind.OBSIDIAN
                     )
                     && var1.equals(this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.pos())
            );
   }

   private void У2() {
      if (this.А != null) {
         if (MC.gameMode != null && MC.gameMode.isDestroying()) {
            MC.gameMode.stopDestroyBlock();
         }

         if (this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii != null
            && this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.kind() == CrystalAuraModule.ActionKind.DIG) {
            this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii = null;
         }

         this.А = null;
         this.л = null;
         this.blockPlacementHit = null;
      }
   }

   private boolean Ж(List<Player> var1, List<Player> var2, Vec3 var3) {
      if (this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii != null
         && !var1.isEmpty()
         && this.Х(this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii)) {
         if (this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.kind() == CrystalAuraModule.ActionKind.DIG && this.л != null) {
            return this.ЕО.getValue()
               && var1.stream()
                  .anyMatch(
                     var1x -> var1x.getUUID().equals(this.л)
                           && this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.pos().equals(CrystalTargetSelector.findBurrowBlock(var1x))
                  )
               && CrystalTargetSelector.distanceToBlockSqr(var3, this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.pos())
                  <= Math.pow(BlockInteractionResolver.getEffectiveReach((double)this.placementRangeSetting.getValue().floatValue()), 2.0);
         } else if (this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.kind() == CrystalAuraModule.ActionKind.ATTACK) {
            return !this.entityExpiryTracker.hasEntries()
               && CrystalTargetSelector.getCrystalAimPoint(
                     this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.crystal(), var3, (double)this.explosionRangeSetting.getValue().floatValue()
                  )
                  != null
               && CrystalTargetSelector.isBreakTargetSafe(
                  this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.crystal(),
                  var1,
                  this.maxSelfDamageSetting.getValue(),
                  this.minEnemyDamageSetting.getValue(),
                  this.ХД(),
                  var2
               );
         } else if (this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.planBase() == null) {
            return this.ЕУ.getValue()
               && this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.pos().equals(this.Ж(var1))
               && !this.ЕI.containsKey(this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.pos())
               && !this.Е0.containsKey(this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.pos())
               && !CrystalTargetSelector.isObsidianPlacementBlocked(this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.pos());
         } else {
            CrystalPlacementAction var4 = this.Ж(this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.planBase(), var1, var2, var3);
            if (var4 == null) {
               return false;
            } else {
               return switch (this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.kind()) {
                  case OBSIDIAN -> var4.digPos() == null && var4.needsObsidian();
                  case CRYSTAL -> var4.digPos() == null && !var4.needsObsidian();
                  default -> false;
                  case DIG -> this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.pos().equals(var4.digPos());
               };
            }
         }
      } else {
         return false;
      }
   }

   private boolean Ж(int var1, boolean var2) {
      if (var1 == this.Пм
         && this.hotbarSlotLease.isOwnedBy(this)
         && MC.player.getInventory().getSelectedSlot() == var1
         && DimasikClient.getInstance().getServices().getOutgoingPlayerState().getSelectedSlot() == var1) {
         return true;
      } else {
         boolean var3 = this.hotbarSlotLease.acquire(this, var1, var2);
         if (var3) {
            this.Пм = var1;
         }

         return var3;
      }
   }

   private boolean у4() {
      return MC.player != null && MC.player.tickCount <= this.ПЪ;
   }

   private List<Player> 必(float var1) {
      ArrayList var2 = new ArrayList();
      if (MC.level != null && MC.player != null) {
         FriendRegistry var3 = DimasikClient.getInstance().getManagers().getFriends();

         for (Player var5 : MC.level.players()) {
            if (var5 != MC.player
               && var5.isAlive()
               && !var5.isSpectator()
               && !(CrystalTargetSelector.distanceToBoxSqr(MC.player.getEyePosition(), var5.getBoundingBox()) > (double)(var1 * var1))
               && var3.containsName(var5.getGameProfile().name())) {
               var2.add(var5);
            }
         }

         return var2;
      } else {
         return var2;
      }
   }

   private void method_416__void(CrystalAuraModule.PendingAction var1) {
      Vec3 var2 = this.method_416__Vec3_1tpvibv(var1);
      if (var2 != null) {
         this.С = var2;
         this.Ща = System.currentTimeMillis() + 450L;
      }
   }

   private CombatTargetSelector.Candidate Ж(CrystalPlacementAction var1, Player var2, boolean var3) {
      float var4 = this.delaySetting.getValue() <= 0.0F ? 0.0F : (float)Math.ceil((double)(this.delaySetting.getValue() / 50.0F));
      float var5 = Math.max(0.0F, var1.estimatedBreakTicks());
      int var6 = var1.needsObsidian() ? 3 : 2;
      var5 += (float)var6;
      var5 += var4 * (float)Math.max(0, var6 - 1);
      CombatTargetSelector.ActionKind var7 = var1.digPos() != null
         ? CombatTargetSelector.ActionKind.CRYSTAL_DIG
         : (var1.needsObsidian() ? CombatTargetSelector.ActionKind.CRYSTAL_OBSIDIAN : CombatTargetSelector.ActionKind.CRYSTAL_PLACE);
      float var8 = var2.getHealth() + var2.getAbsorptionAmount();
      return new CombatTargetSelector.Candidate(
         CombatTargetSelector.AttackKind.CRYSTAL, var7, var1.enemyDamage(), var1.selfDamage(), var5, var1.enemyDamage() >= var8, var3
      );
   }

   private void Д(BlockPos var1) {
      this.Ж(var1, (UUID)null);
   }

   private void УД() {
      if (MC.player == null || MC.player.tickCount > this.П8) {
         this.Ун();
      }

      this.Уа();
   }

   private boolean Д(Vec3 var1) {
      CrystalAuraModule.PendingAction var2 = this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii;
      if (var2 == null) {
         return false;
      } else if (var2.kind() == CrystalAuraModule.ActionKind.ATTACK) {
         return true;
      } else {
         BlockPlacementHit var3 = BlockInteractionResolver.refreshHit(
            var2.hit(), var1, (double)this.placementRangeSetting.getValue().floatValue(), this.Е西.getValue()
         );
         if (var3 != null
            && var2.kind() == CrystalAuraModule.ActionKind.OBSIDIAN
            && !BlockInteractionResolver.canPlaceAt(var2.pos(), var3, Items.OBSIDIAN.getDefaultInstance())) {
            var3 = null;
         }

         if (var3 == null) {
            var3 = switch (var2.kind()) {
               case OBSIDIAN -> BlockInteractionResolver.findPlacement(
               var2.pos(), var1, (double)this.placementRangeSetting.getValue().floatValue(), Items.OBSIDIAN.getDefaultInstance(), this.Е西.getValue()
            );
               case CRYSTAL -> BlockInteractionResolver.findCrystalPlacement(
               var2.pos(), var1, (double)this.placementRangeSetting.getValue().floatValue(), this.Е西.getValue()
            );
               default -> BlockInteractionResolver.findClosestFace(
               var2.pos(), var1, (double)this.placementRangeSetting.getValue().floatValue(), this.Е西.getValue()
            );
            };
         }

         if (var3 == null) {
            return false;
         } else {
            this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii = new CrystalAuraModule.PendingAction(
               var2.kind(), var2.pos(), var3, var2.crystal(), var2.tick(), var2.planBase()
            );
            return true;
         }
      }
   }

   private boolean Ж(EndCrystal var1) {
      if (var1 != null && var1.isAlive()) {
         this.У2();
         return this.Ж(CrystalAuraModule.ActionKind.ATTACK, var1.blockPosition(), null, var1, null);
      } else {
         return false;
      }
   }

   private boolean уЦ() {
      return MC.player == null
         || MC.level == null
         || MC.gameMode == null
         || !MC.player.isAlive()
         || this.в != MC.level
         || this.field_437__Player_z1vgfo != MC.player
         || MC.player.isSpectator()
         || MC.player.isUsingItem()
         || DimasikClient.getInstance().getManagers().getModules().getAimbot().Ив();
   }

   @Override
   public void onDisable() {
      this.Ур();
      this.ghostRenderer.clear();
      CombatTargetSelector.method_8863__K8ZM572a0y2KUlwg_d2gr2o().йЯ();
      super.onDisable();
   }

   private void method_31(PlayerSyncEvent var1) {
      float var2 = DimasikClient.getInstance().getServices().getOutgoingPlayerState().getYaw();
      this.Пж = Math.abs(Mth.wrapDegrees(var1.getYaw() - var2));
   }

   public boolean уз() {
      return this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii != null
         || !this.ЕI.isEmpty()
         || !this.Еу.isEmpty()
         || this.entityExpiryTracker.hasEntries()
         || this.А != null;
   }

   private int method_416__int(CrystalAuraModule.PendingAction var1) {
      return switch (var1.kind()) {
         case OBSIDIAN -> this.е(Items.OBSIDIAN);
         case CRYSTAL -> this.method_416__InteractionHand_mvgtrk(var1) == InteractionHand.OFF_HAND
         ? MC.player.getInventory().getSelectedSlot()
         : this.е(Items.END_CRYSTAL);
         case ATTACK -> this.ЕК.getValue() && this.method_416__InteractionHand_mvgtrk(var1) == InteractionHand.MAIN_HAND
         ? this.е(Items.END_CRYSTAL)
         : MC.player.getInventory().getSelectedSlot();
         case DIG -> {
            int var2 = TrackedInventoryActions.findBestHotbarToolSlot(MC.level.getBlockState(var1.pos));
            int var3 = MC.player.getInventory().getSelectedSlot();
            yield var2 >= 0 && !ItemStack.isSameItemSameComponents(MC.player.getInventory().getItem(var2), MC.player.getInventory().getItem(var3))
               ? var2
               : var3;
         }
      };
   }

   private void Ж(BlockPos var1, BlockHitResult var2) {
      boolean var3 = MC.gameMode.continueDestroyBlock(var1, var2.getDirection());
      if (var3) {
         MC.player.swing(InteractionHand.MAIN_HAND);
         Player var4 = AutoTrapQueries.getTarget();
         if (var4 != null) {
            this.targetBlockHistory.remember(var4.getUUID(), var4.blockPosition(), var1, MC.player.tickCount);
         }
      }

      float var5 = Mth.clamp(((MultiPlayerGameModeAccessor)MC.gameMode).getCurrentBreakingProgress(), 0.0F, 1.0F);
      if (var5 > this.ПЧ + 1.0E-5F) {
         this.ПЧ = var5;
         this.П2 = MC.player.tickCount;
      }

      if (this.renderPositionSetting.getValue()) {
         this.Э = var1;
         this.Пв = var5;
         this.Щс = System.currentTimeMillis();
      }

      if (this.logsSetting.getValue()) {
         this.Шк("dig " + var1.toShortString() + " progress=" + var5);
      }
   }

   private List<CrystalPlayerSnapshot> В(List<Player> var1) {
      int var2 = this.predictionTicksSetting.getValue().intValue();
      ArrayList<Player> var3 = new ArrayList<>(var1);
      var3.sort(Comparator.comparingDouble(var0 -> CrystalTargetSelector.distanceToBoxSqr(MC.player.getEyePosition(), var0.getBoundingBox())));
      ArrayList var4 = new ArrayList();
      int var5 = Math.min(var3.size(), 6);

      for (int var6 = 0; var6 < var5; var6++) {
         Player var7 = var3.get(var6);
         AABB var8 = var7.getBoundingBox();
         if (var2 > 0 && !this.В(var8)) {
            AABB var9 = PlayerMotionPredictor.predictBox(var7, var2);
            if (var9 != null && var9.getXsize() >= 0.1 && var9.getYsize() >= 0.1 && var9.getZsize() >= 0.1) {
               var8 = var9;
            }
         }

         var4.add(new CrystalPlayerSnapshot(var7, var8));
      }

      return var4;
   }

   private void Ун() {
      this.hotbarSlotLease.release(this);
      if (MC.player != null) {
         this.Пм = MC.player.getInventory().getSelectedSlot();
      } else {
         this.Пм = -1;
      }
   }

   private void С(PlayerSyncEvent var1) {
      if (MC.player == null || this.По != MC.player.tickCount) {
         if (this.у4()) {
            this.placementRotationCoordinator.unregister(this);
         } else if (this.уЦ()) {
            this.У7();
         } else if (this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii != null) {
            if (this.уя()) {
               this.У7();
            } else if (!var1.isCancelled() && this.placementRotationCoordinator.isActiveOwner(this)) {
               Vec3 var2 = var1.getPosition().add(0.0, (double)MC.player.getEyeHeight(), 0.0);
               if (this.Д(var2)
                  && (
                     this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.kind() != CrystalAuraModule.ActionKind.ATTACK
                        || CrystalTargetSelector.getCrystalAimPoint(
                              this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.crystal(),
                              var2,
                              (double)this.explosionRangeSetting.getValue().floatValue()
                           )
                           != null
                  )) {
                  if (!this.Ж(this.ШХ(), this.必(this.targetRadiusSetting.getValue() + 8.0F), var2)) {
                     this.У7();
                  } else {
                     CrystalAuraModule.PendingAction var3 = this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii;
                     MC.player.setYRot(var1.getYaw());
                     MC.player.setXRot(var1.getPitch());
                     if (var3.kind() == CrystalAuraModule.ActionKind.ATTACK) {
                        EndCrystal var18 = var3.crystal();
                        if (AabbAimMath.intersectsRay(
                              var18.getBoundingBox(),
                              var2,
                              var1.getYaw(),
                              var1.getPitch(),
                              Math.min((double)this.explosionRangeSetting.getValue().floatValue(), MC.player.entityInteractionRange())
                           )
                           && (!this.method_416__boolean(var3) || this.Ж(this.method_416__int(var3), this.уБ()))) {
                           this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii = null;
                           boolean var19 = false;

                           try {
                              MC.gameMode.attack(MC.player, var18);
                              if (!this.Е西.getValue()) {
                                 this.entityExpiryTracker.registerIfAbsent(var18.getId(), MC.player.tickCount, this.Жх());
                              }

                              this.method_416__void(var3);
                              if (this.renderPositionSetting.getValue()) {
                                 this.ghostRenderer.markExplosion(var18.position());
                              }

                              MC.player.swing(InteractionHand.MAIN_HAND);
                              this.elapsedTimer.reset();
                              this.П8 = MC.player.tickCount + 1;
                              var19 = true;
                           } finally {
                              if (!var19) {
                                 this.Ун();
                              }
                           }
                        }
                     } else {
                        BlockHitResult var4 = BlockInteractionResolver.raycastFromSync(
                           var3.hit(), (double)this.placementRangeSetting.getValue().floatValue(), var1, this.Е西.getValue()
                        );
                        if (var4 != null) {
                           if (var3.kind() == CrystalAuraModule.ActionKind.DIG) {
                              if (!this.ЕО.getValue() || !CrystalTargetSelector.canMineBlock(MC.level.getBlockState(var3.pos()))) {
                                 this.Ш4(сЩъ);
                              } else if (this.Ж(this.method_416__int(var3), this.уБ())) {
                                 this.blockPlacementHit = var3.hit();
                                 this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii = null;
                                 this.Ж(var3.pos(), var4);
                                 this.method_416__void(var3);
                              }
                           } else if (this.Ж(var1, var3)) {
                              var4 = BlockInteractionResolver.raycastFromSync(
                                 var3.hit(), (double)this.placementRangeSetting.getValue().floatValue(), var1, this.Е西.getValue()
                              );
                              if (var4 != null) {
                                 boolean var5 = var3.kind() == CrystalAuraModule.ActionKind.CRYSTAL
                                    ? !this.Еу.containsKey(var3.pos()) && CrystalTargetSelector.isClearCrystalBase(var3.pos())
                                    : BlockInteractionResolver.canPlaceAt(var3.pos(), var4, Items.OBSIDIAN.getDefaultInstance())
                                       && !CrystalTargetSelector.isObsidianPlacementBlocked(var3.pos());
                                 if (!var5) {
                                    this.Ш4(сЩЛ);
                                 } else if (!this.method_416__boolean(var3) || this.Ж(this.method_416__int(var3), this.уБ())) {
                                    InteractionHand var6 = this.method_416__InteractionHand_mvgtrk(var3);
                                    this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii = null;
                                    boolean var7 = false;

                                    try {
                                       InteractionResult var8 = MC.gameMode.useItemOn(MC.player, var6, var4);
                                       if (this.logsSetting.getValue()) {
                                          this.Шк(
                                             "place "
                                                + var3.kind()
                                                + " target="
                                                + var3.pos().toShortString()
                                                + " support="
                                                + var4.getBlockPos().toShortString()
                                                + " face="
                                                + var4.getDirection()
                                                + " cursor="
                                                + var4.getLocation().subtract(Vec3.atLowerCornerOf(var4.getBlockPos()))
                                                + " yaw="
                                                + var1.getYaw()
                                                + " pitch="
                                                + var1.getPitch()
                                                + " result="
                                                + var8
                                          );
                                       }

                                       boolean var10000;
                                       label319: {
                                          if (var8 instanceof Success var9
                                             && var9.wasItemInteraction()
                                             && (var3.kind() == CrystalAuraModule.ActionKind.CRYSTAL || MC.level.getBlockState(var3.pos()).is(Blocks.OBSIDIAN))
                                             )
                                           {
                                             var10000 = true;
                                             break label319;
                                          }

                                          var10000 = false;
                                       }

                                       var7 = var10000;
                                       if (var7) {
                                          this.method_416__void(var3);
                                          this.method_31(var1);
                                          MC.player.swing(var6);
                                          this.elapsedTimer.reset();
                                          this.П8 = MC.player.tickCount + 1;
                                          if (var3.kind() == CrystalAuraModule.ActionKind.CRYSTAL) {
                                             if (!this.Е西.getValue()) {
                                                this.Еу.putIfAbsent(var3.pos(), MC.player.tickCount);
                                             }

                                             this.method_416__void(var3.pos().above(), true);
                                          } else {
                                             if (this.Е西.getValue()) {
                                                this.г = var3.pos();
                                                this.П6 = MC.player.tickCount;
                                             } else {
                                                this.ЕI.putIfAbsent(var3.pos(), MC.player.tickCount);
                                             }

                                             this.method_416__void(var3.pos(), false);
                                          }
                                       } else {
                                          this.Е0.put(var3.pos(), MC.player.tickCount + 3);
                                          if (this.logsSetting.getValue()) {
                                             this.Шк("placement rejected locally: " + var3.pos().toShortString());
                                          }
                                       }
                                    } finally {
                                       if (!var7) {
                                          this.Ун();
                                          this.Уа();
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  this.У7();
               }
            }
         }
      }
   }

   public boolean у西() {
      return this.isEnabled() && this.А != null;
   }

   public CrystalAuraModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
      this.targetRadiusSetting = new SliderSetting(сНй, 8.0F, 4.0F, 12.0F).withStep(0.5F);
      this.placementRangeSetting = new SliderSetting(сН5, 4.5F, 3.0F, 6.0F).withStep(0.1F);
      this.explosionRangeSetting = new SliderSetting(сНю, 3.0F, 1.0F, 6.0F).withStep(0.1F);
      this.minEnemyDamageSetting = new SliderSetting(сНе, 6.0F, 1.0F, 20.0F).withStep(0.5F);
      this.maxSelfDamageSetting = new SliderSetting(сНЫ, 8.0F, 0.0F, 20.0F).withStep(0.5F);
      this.delaySetting = new SliderSetting(сНК, 0.0F, 0.0F, 500.0F).withStep(10.0F).withValueType(SliderValueType.INTEGER);
      this.predictionTicksSetting = new SliderSetting(сНВ, 2.0F, 0.0F, 4.0F).withStep(1.0F).withValueType(SliderValueType.INTEGER);
      this.placeObsidianSetting = new BooleanSetting(сНУ, true);
      this.ЕБ = new BooleanSetting(сНб, false);
      this.Е西 = new BooleanSetting(сНС, false);
      this.ЕК = new BooleanSetting(сНд, false);
      this.preventSuicideSetting = new BooleanSetting(сНИ, true);
      this.ЕО = new BooleanSetting(сН9, true);
      this.renderPositionSetting = new BooleanSetting(сНк, true);
      this.logsSetting = new BooleanSetting(сН3, false);
      this.ЕУ = new BooleanSetting(сН衣, false);
      this.field_414__ActionSetting_1k40qf3 = new ActionSetting(сНХ).onAction(this::Уи).method_418__ActionSetting_1k40qf3();
      this.Ш = new ActionSetting(сН1).onAction(this::УП).method_418__ActionSetting_1k40qf3();
      this.elapsedTimer = new ElapsedTimer();
      this.placementRotationCoordinator = PlacementRotationCoordinator.getInstance();
      this.hotbarSlotLease = HotbarSlotLease.getInstance();
      this.entityExpiryTracker = new EntityExpiryTracker();
      this.Пэ = -1;
      this.targetBlockHistory = new TargetBlockHistory();
      this.Е_ = new HashMap<>();
      this.Е0 = new HashMap<>();
      this.Еу = new HashMap<>();
      this.ЕI = new HashMap<>();
      this.П8 = -1;
      this.placementMarkers = new ArrayList<>();
      this.ghostRenderer = new CrystalGhostRenderer();
      this.必0 = "";
      this.Пю = -1;
      this.Пм = -1;
      this.а弟 = false;
      this.Пж = Float.NaN;
      this.Пь = 1;
      this.playerTickEventListener = this::ШП;
      this.playerSyncEventListener = new EventListener<PlayerSyncEvent>() {
         {
            Objects.requireNonNull(CrystalAuraModule.this);
         }

         @Override
         public int getPriority() {
            return -90;
         }

         public void onEvent(PlayerSyncEvent event) {
            this.handleEvent(event);
         }

         public void handleEvent(PlayerSyncEvent event) {
            CrystalAuraModule.this.С(event);
         }
      };
      this.worldRenderEventListener = this::method_38;
      this.addSettings(
         new Setting[]{
            this.targetRadiusSetting,
            this.placementRangeSetting,
            this.explosionRangeSetting,
            this.minEnemyDamageSetting,
            this.maxSelfDamageSetting,
            this.delaySetting,
            this.predictionTicksSetting,
            this.placeObsidianSetting,
            this.ЕК,
            this.ЕБ,
            this.Е西,
            this.preventSuicideSetting,
            this.ЕО,
            this.renderPositionSetting,
            this.logsSetting,
            this.ЕУ,
            this.field_414__ActionSetting_1k40qf3,
            this.Ш
         }
      );
   }

   private boolean Ж(List<Player> var1, Vec3 var2) {
      for (Player var4 : var1) {
         BlockPos var5 = CrystalTargetSelector.findBurrowBlock(var4);
         if (var5 != null
            && !this.Е_.containsKey(var5)
            && !(
               CrystalTargetSelector.distanceToBlockSqr(var2, var5)
                  > Math.pow(BlockInteractionResolver.getEffectiveReach((double)this.placementRangeSetting.getValue().floatValue()), 2.0)
            )
            && BlockInteractionResolver.findClosestFace(var5, var2, (double)this.placementRangeSetting.getValue().floatValue()) != null) {
            if (var5.equals(this.А) && var4.getUUID().equals(this.л)) {
               if (this.Ж(var2, var1, List.of())) {
                  return true;
               }
            } else {
               this.Ж(var5, var4.getUUID());
               if (this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii != null) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private float ХД() {
      return this.preventSuicideSetting.getValue() ? Math.max(0.0F, MC.player.getHealth() + MC.player.getAbsorptionAmount() - 1.0F) : Float.MAX_VALUE;
   }

   private void Ж(WorldRenderEvent var1, BlockPos var2, float var3, int var4) {
      double var5 = (double)var2.getX() + 0.5;
      double var7 = (double)var2.getY() + 0.5;
      double var9 = (double)var2.getZ() + 0.5;
      double var11 = 0.5 * (double)Mth.clamp(var3, 0.05F, 1.0F);
      WorldGeometryRenderer.drawBox(
         var1.getPoseStack(),
         var1.getBuffers().getBuffer(XrayRenderTypes.QUADS),
         var1.getCameraPosition(),
         var5 - var11,
         var7 - var11,
         var9 - var11,
         var5 + var11,
         var7 + var11,
         var9 + var11,
         var4,
         true
      );
   }

   public void Ш必(int var1) {
      this.ПЪ = var1 + 3;
   }

   private void Уа() {
      this.placementRotationCoordinator.unregister(this);
   }

   private boolean В(AABB var1) {
      int var2 = Mth.floor(var1.minX);
      int var3 = Mth.floor(var1.minY);
      int var4 = Mth.floor(var1.minZ);
      int var5 = Mth.floor(var1.maxX);
      int var6 = Mth.floor(var1.maxY);
      int var7 = Mth.floor(var1.maxZ);

      for (BlockPos var9 : BlockPos.betweenClosed(var2, var3, var4, var5, var6, var7)) {
         if (MC.level.getBlockState(var9).is(Blocks.COBWEB)) {
            return true;
         }
      }

      return false;
   }

   private void УO() {
      int var1 = MC.player.tickCount;
      this.Е_.values().removeIf(var1xx -> var1 >= var1xx);
      this.Е0.values().removeIf(var1xx -> var1 >= var1xx);
   }

   private Vec3 method_416__Vec3_1tpvibv(CrystalAuraModule.PendingAction var1) {
      return switch (var1.kind()) {
         case OBSIDIAN, DIG -> Vec3.atCenterOf(var1.pos());
         case CRYSTAL -> Vec3.atBottomCenterOf(var1.pos().above()).add(0.0, 1.0, 0.0);
         case ATTACK -> var1.crystal() != null && var1.crystal().isAlive() ? var1.crystal().position().add(0.0, 1.0, 0.0) : null;
      };
   }

   private CrystalPlacementAction Ж(BlockPos var1, List<Player> var2, List<Player> var3, Vec3 var4) {
      if (!this.уЧ()) {
         return null;
      } else {
         ArrayList<BlockPos> var5 = new ArrayList<>(this.Е_.keySet());
         var5.addAll(this.Е0.keySet());
         var5.addAll(this.ЕI.keySet());
         var5.addAll(this.Еу.keySet());
         return CrystalTargetSelector.evaluatePlacement(
            var1,
            this.В(var2),
            var4,
            (float)BlockInteractionResolver.getEffectiveReach((double)this.placementRangeSetting.getValue().floatValue()),
            (float)Math.min((double)this.explosionRangeSetting.getValue().floatValue(), MC.player.entityInteractionRange()),
            this.maxSelfDamageSetting.getValue(),
            this.minEnemyDamageSetting.getValue(),
            this.placeObsidianSetting.getValue() && this.е(Items.OBSIDIAN) >= 0,
            this.ЕО.getValue(),
            this.ХД(),
            var3,
            this.А,
            this.ПЧ,
            var5,
            this.Е西.getValue()
         );
      }
   }

   private boolean Ж(Vec3 var1, List<Player> var2, List<Player> var3) {
      if (this.А == null) {
         return false;
      } else {
         BlockPos var4 = this.А;
         BlockState var5 = MC.level.getBlockState(var4);
         if (!var5.isAir() && !var5.canBeReplaced()) {
            if (!this.ЕО.getValue()
               || !CrystalTargetSelector.canMineBlock(var5)
               || CrystalTargetSelector.distanceToBlockSqr(var1, var4)
                  > Math.pow(BlockInteractionResolver.getEffectiveReach((double)this.placementRangeSetting.getValue().floatValue()), 2.0)
               || MC.player.tickCount - this.П2 > Math.max(10, this.ЕБ.getValue() ? 16 : 10)) {
               this.Е_.put(var4, MC.player.tickCount + 40);
               this.У2();
               return false;
            } else if (this.л != null) {
               boolean var7 = var2.stream().anyMatch(var2x -> var2x.getUUID().equals(this.л) && var4.equals(CrystalTargetSelector.findBurrowBlock(var2x)));
               if (!var7) {
                  this.У2();
                  return false;
               } else {
                  this.Ж(var4, this.л);
                  return this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii != null;
               }
            } else {
               CrystalPlacementAction var6 = this.Ж(this.Ж, var2, var3, var1);
               if (var6 != null && var4.equals(var6.digPos())) {
                  this.Д(var4);
                  return this.А != null;
               } else {
                  this.У2();
                  if (var6 == null) {
                     this.Ж = null;
                  }

                  return false;
               }
            }
         } else {
            this.У2();
            return false;
         }
      }
   }

   private boolean уЧ() {
      return MC.player.getOffhandItem().is(Items.END_CRYSTAL) || this.е(Items.END_CRYSTAL) >= 0;
   }

   private void УС() {
      if (this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii != null) {
         if (this.Х(this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii) && this.Д(MC.player.getEyePosition())) {
            Vec3 var1 = this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.kind() == CrystalAuraModule.ActionKind.ATTACK
               ? CrystalTargetSelector.getCrystalAimPoint(
                  this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.crystal(),
                  MC.player.getEyePosition(),
                  (double)this.explosionRangeSetting.getValue().floatValue()
               )
               : this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.hit().hitVec();
            if (var1 == null) {
               this.Ш4(сЩФ);
            } else if (!this.placementRotationCoordinator.request(this, var1) && !this.placementRotationCoordinator.isActiveOwner(this)) {
               this.Ун();
            } else if (this.уБ() && this.method_416__boolean(this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii) && !this.а弟) {
               int var2 = this.method_416__int(this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii);
               if (var2 >= 0) {
                  this.Ж(var2, true);
                  this.а弟 = true;
               }
            }
         } else {
            this.У7();
         }
      }
   }

   private InteractionHand method_416__InteractionHand_mvgtrk(CrystalAuraModule.PendingAction var1) {
      return (var1.kind() == CrystalAuraModule.ActionKind.CRYSTAL || var1.kind() == CrystalAuraModule.ActionKind.ATTACK && this.ЕК.getValue())
            && MC.player.getOffhandItem().is(Items.END_CRYSTAL)
         ? InteractionHand.OFF_HAND
         : InteractionHand.MAIN_HAND;
   }

   private int Жх() {
      PlayerInfo var1 = MC.getConnection() == null ? null : MC.getConnection().getPlayerInfo(MC.player.getUUID());
      int var2 = var1 == null ? 0 : Math.max(0, var1.getLatency());
      return Mth.clamp(4 + (var2 * 5 / 4 + 49) / 50, 4, 30);
   }

   private EndCrystal Ж(BlockPos var1) {
      AABB var2 = new AABB(
         (double)var1.getX(), (double)var1.getY(), (double)var1.getZ(), (double)(var1.getX() + 1), (double)(var1.getY() + 2), (double)(var1.getZ() + 1)
      );
      List<EndCrystal> var3 = MC.level.getEntitiesOfClass(EndCrystal.class, var2, var1xx -> var1xx.isAlive() && var1xx.blockPosition().equals(var1));
      return var3.isEmpty() ? null : var3.getFirst();
   }

   private boolean method_416__boolean(BlockPos var1, boolean var2) {
      if (!this.ЕI.containsKey(var1) && !this.Е0.containsKey(var1)) {
         BlockPlacementHit var3 = BlockInteractionResolver.findPlacement(
            var1,
            MC.player.getEyePosition(),
            (double)this.placementRangeSetting.getValue().floatValue(),
            Items.OBSIDIAN.getDefaultInstance(),
            this.Е西.getValue()
         );
         return this.Ж(CrystalAuraModule.ActionKind.OBSIDIAN, var1, var3, null, var2 ? var1 : null);
      } else {
         return false;
      }
   }

   public boolean method_38(BlockPos var1) {
      return this.isEnabled() && (this.ъ(var1.below()) || this.ъ(var1.below(2)));
   }

   private void Ж(WorldRenderEvent var1, long var2) {
      if (this.Э != null) {
         long var4 = var2 - this.Щс;
         if (var4 >= 300L) {
            this.Э = null;
         } else {
            float var6 = var4 <= 140L ? 1.0F : 1.0F - (float)(var4 - 140L) / 160.0F;
            float var7 = 0.55F + 0.45F * this.Пв;
            float var8 = (0.45F + 0.4F * this.Пв) * var6 * 0.5F;
            this.Ж(var1, this.Э, var7, ColorUtils.withOpacity(ColorUtils.opaqueRgb(255, 55, 55), var8));
         }
      }
   }

   private void Ш4(String var1) {
      if (this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii != null) {
         if (this.logsSetting.getValue()) {
            this.Шк(var1 + " at " + this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.pos().toShortString());
         }

         if (this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.kind() == CrystalAuraModule.ActionKind.DIG) {
            this.Е_.put(this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.pos(), MC.player.tickCount + 40);
            this.У2();
         } else if (this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.kind() != CrystalAuraModule.ActionKind.ATTACK) {
            this.Е0.put(this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii.pos(), MC.player.tickCount + 3);
         }

         this.field_417__CrystalAuraModule_NVhzC6GxD8kvgIqL_11r8uii = null;
         this.а弟 = false;
         this.Ун();
         this.Уа();
      }
   }

   private void Шк(String var1) {
      System.out.println("[CrystalAura] " + var1);
   }

   private boolean уБ() {
      return this.ЕБ.getValue();
   }

   private void УП() {
      this.targetRadiusSetting.setValue(10.5F);
      this.placementRangeSetting.setValue(6.0F);
      this.explosionRangeSetting.setValue(6.0F);
      this.minEnemyDamageSetting.setValue(6.0F);
      this.maxSelfDamageSetting.setValue(13.5F);
      this.delaySetting.setValue(0.0F);
      this.predictionTicksSetting.setValue(2.0F);
      this.placeObsidianSetting.setValue(Boolean.valueOf(true));
      this.ЕБ.setValue(Boolean.valueOf(false));
      this.ЕК.setValue(Boolean.valueOf(true));
      this.preventSuicideSetting.setValue(Boolean.valueOf(true));
      this.ЕО.setValue(Boolean.valueOf(true));
      this.renderPositionSetting.setValue(Boolean.valueOf(true));
      this.logsSetting.setValue(Boolean.valueOf(false));
      this.ЕУ.setValue(Boolean.valueOf(false));
   }

   private boolean Ж(Player var1, CombatTargetSelector.Candidate var2) {
      if (var1 == null) {
         return false;
      } else {
         AnchorAuraModule var3 = DimasikClient.getInstance().getManagers().getModules().getAnchorAura();
         if (var3 != null && var3.isEnabled()) {
            CombatTargetSelector.Candidate var4 = var3.method_44f__K8ZM572a0y2KUlwg_WmnyAxmMkz3l5I0X_7i1vyo(var1);
            boolean var5 = CombatTargetSelector.method_8863__K8ZM572a0y2KUlwg_d2gr2o().衣(var1, MC.player.tickCount, var2, var4)
               == CombatTargetSelector.AttackKind.ANCHOR;
            if (var5) {
               this.hotbarSlotLease.transfer(this, var3);
            }

            return var5;
         } else {
            return false;
         }
      }
   }

   public boolean т(double var1, double var3, double var5) {
      return this.isEnabled() && this.renderPositionSetting.getValue() && this.ghostRenderer.containsPosition(var1, var3, var5);
   }

   private List<Player> Х(float var1) {
      ArrayList<Player> var2 = new ArrayList<>();
      if (MC.level != null && MC.player != null) {
         AntiBotModule var3 = DimasikClient.getInstance().getManagers().getModules().getAntiBot();
         FriendRegistry var4 = DimasikClient.getInstance().getManagers().getFriends();

         for (Player var6 : MC.level.players()) {
            if (var6 != MC.player
               && var6.isAlive()
               && !var6.isSpectator()
               && !(CrystalTargetSelector.distanceToBoxSqr(MC.player.getEyePosition(), var6.getBoundingBox()) > (double)(var1 * var1))
               && !var4.containsName(var6.getGameProfile().name())
               && !var3.Е2.contains(var6)) {
               var2.add(var6);
            }
         }

         var2.sort(Comparator.comparingDouble(var0 -> CrystalTargetSelector.distanceToBoxSqr(MC.player.getEyePosition(), var0.getBoundingBox())));
         return var2;
      } else {
         return var2;
      }
   }

   private List<Player> ШХ() {
      List<Player> var1 = this.Х(this.targetRadiusSetting.getValue());
      AutoWebTrapModule var2 = DimasikClient.getInstance().getManagers().getModules().getAutoWebTrap();
      Player var3 = var2 != null && var2.isEnabled() ? var2.getTrappedTarget() : null;
      if (var3 == null) {
         var3 = AutoTrapQueries.getTarget();
      }

      List var4 = var3 == null ? var1 : (var1.contains(var3) ? List.of(var3) : List.of());
      AnchorAuraModule var5 = DimasikClient.getInstance().getManagers().getModules().getAnchorAura();
      if (var5 != null && var5.isEnabled() && MC.player != null) {
         Player var6 = CombatTargetSelector.method_8863__K8ZM572a0y2KUlwg_d2gr2o().衣(var4, MC.player.tickCount);
         return var6 == null ? List.of() : List.of(var6);
      } else {
         return var4;
      }
   }

   private static enum ActionKind {
      OBSIDIAN,
      CRYSTAL,
      ATTACK,
      DIG;
   }

   private static record PendingAction(CrystalAuraModule.ActionKind kind, BlockPos pos, BlockPlacementHit hit, EndCrystal crystal, int tick, BlockPos planBase) {
   }
}
