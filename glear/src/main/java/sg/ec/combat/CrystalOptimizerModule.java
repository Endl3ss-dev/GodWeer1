package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public class CrystalOptimizerModule extends Module {
   private final ModeSetting modeSetting;
   private final SliderSetting distanceSetting;
   private final SliderSetting attackDelayMillisSetting;
   private final BooleanSetting placeOnUseSetting;
   private final List<BlockPos> Нф;
   private long 必А;
   private int ГБ;
   private final EventListener<AttackEntityEvent> attackEntityEventListener;
   private Object field_5f;
   private String ъШ;
   private boolean ф5;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<UseItemOnBlockEvent> useItemOnBlockEventListener;
   private static final String MODULE_NAME = new String("CrystalOptimizer");
   private static final String MODULE_DESCRIPTION = new String("Ускоряет исчезновение кристаллов после удара");
   private static final String хА_ = new String("Режим");
   private static final String хА0 = new String("Для CrystalAura");
   private static final String хАу = new String("Кастомный");
   private static final String хАI = new String("Дистанция");
   private static final float хАы = 4.5F;
   private static final float хАш = 3.0F;
   private static final float хАц = 6.0F;
   private static final float хгЕ = 0.1F;
   private static final String хгЗ = new String("Задержка атаки (мс)");
   private static final float хгН = 45.0F;
   private static final float хгЩ = 20.0F;
   private static final float хга = 200.0F;
   private static final float хгс = 5.0F;
   private static final String хгх = new String("Ставить по ПКМ");
   private static final String хг必 = new String("Settings");
   private static final String хгП = new String("Settings");
   private static final String хгф = new String("Settings");
   private static final String хгл = new String("Дефолтный");
   private static final String хгД = new String("Для CrystalAura");
   private static final String хгШ = new String("Режим Binds");
   private static final String хгР = new String("Режим Binds");
   private static final String хгз = new String("Режим Binds");
   private static final String хгр = new String("Дефолтный");
   private static final String хгГ = new String("Для CrystalAura");
   private static final String хгт = new String("Для CrystalAura");
   private static final String хгА = new String("Дефолтный");
   private static final String хгг = new String("Для CrystalAura");
   private static final double хгЖ = 3.0;
   private static final double хгЭ = 4.0;
   private static final double хгЙ = 0.2;
   private static final double хгФ = 0.01;
   private static final double хгЮ = 2.0;
   private static final double хгъ = 2.0;
   private static final double хгЛ = 2.0;
   private static final double хгO = 2.0;
   private static final String хгТ = new String("Кастомный");
   private static final double хгЧ = 0.5;
   private static final double хгв = 0.5;
   private static final String хгж = new String("Кастомный");
   private static final String хгщ = new String("Кастомный");
   private static final String хг7 = new String("Кастомный");
   private static final String хгl = new String("Кастомный");

   private double ц() {
      double var1 = MC.player.getAttributeValue(Attributes.ATTACK_DAMAGE);
      double[] sx = new double[]{0.0};
      MC.player.getMainHandItem().forEachModifier(EquipmentSlot.MAINHAND, (var1x, var2) -> {
         if (Attributes.ATTACK_DAMAGE.equals(var1x)) {
            sx[0] += var2.amount();
         }
      });
      MobEffectInstance sxx = MC.player.getEffect(MobEffects.STRENGTH);
      MobEffectInstance sxxx = MC.player.getEffect(MobEffects.WEAKNESS);
      double sxxxx = sxx == null ? 0.0 : 3.0 * (double)(sxx.getAmplifier() + 1);
      double sxxxxx = sxxx == null ? 0.0 : 4.0 * (double)(sxxx.getAmplifier() + 1);
      return Math.max(0.0, var1 + sx[0] + sxxxx - sxxxxx);
   }

   private boolean Д(BlockPos var1) {
      if (var1 != null && MC.player != null) {
         double var2 = this.distanceSetting.getValue().doubleValue();
         return MC.player.distanceToSqr(Vec3.atCenterOf(var1).add(0.0, 1.0, 0.0)) <= var2 * var2;
      } else {
         return false;
      }
   }

   @Override
   public void loadSettings(JsonObject var1) {
      if (var1 != null && var1.has(хг必) && var1.get(хгП).isJsonObject()) {
         var1 = var1.deepCopy();
         JsonObject var2 = var1.getAsJsonObject(хгф);
         if (var2.has(this.modeSetting.getName())
            && var2.get(this.modeSetting.getName()).isJsonPrimitive()
            && хгл.equals(var2.get(this.modeSetting.getName()).getAsString())) {
            var2.addProperty(this.modeSetting.getName(), хгД);
         }

         if (var2.has(хгШ) && var2.get(хгР).isJsonObject()) {
            JsonObject var3 = var2.getAsJsonObject(хгз);
            if (var3.has(хгр) && !var3.has(хгГ)) {
               var3.add(хгт, var3.get(хгА));
            }
         }
      }

      super.loadSettings(var1);
   }

   private void хФ() {
      boolean var1 = MC.player.getMainHandItem().getItem() == Items.END_CRYSTAL || MC.player.getOffhandItem().getItem() == Items.END_CRYSTAL;
      boolean var2 = var1 || this.placeOnUseSetting.getValue();
      if (var2 && System.currentTimeMillis() - this.必А >= this.attackDelayMillisSetting.getValue().longValue()) {
         boolean var3 = !var1 && this.placeOnUseSetting.getValue();
         if (var3 && this.ГБ > 0) {
            this.ГБ--;
         } else {
            double var4 = this.distanceSetting.getValue().doubleValue();
            AABB var6 = MC.player.getBoundingBox().inflate(var4);
            List<EndCrystal> var7 = MC.level.getEntitiesOfClass(EndCrystal.class, var6, var0 -> var0 != null && var0.isAlive());
            EndCrystal var8 = var7.stream()
               .filter(var2x -> !var3 || this.О(var2x))
               .filter(this::弟)
               .min(Comparator.comparingDouble(var0 -> MC.player.distanceToSqr(var0)))
               .orElse(null);
            if (var8 != null) {
               MC.gameMode.attack(MC.player, var8);
               MC.player.swing(InteractionHand.MAIN_HAND);
               this.必А = System.currentTimeMillis();
            }
         }
      }
   }

   private boolean О(EndCrystal var1) {
      BlockPos var2 = BlockPos.containing(var1.getX(), var1.getY() - 1.0, var1.getZ());
      return this.Нф.contains(var2);
   }

   public void хс() {
      if (MC.hitResult instanceof EntityHitResult var1) {
         this.П(var1.getEntity());
      }
   }

   private boolean 弟(Entity var1) {
      if (MC.player != null && MC.level != null && var1 != null) {
         double var2 = this.distanceSetting.getValue().doubleValue();
         Vec3 var4 = MC.player.getEyePosition();
         Vec3 var5 = MC.player.getViewVector(1.0F);
         Vec3 var6 = var4.add(var5.scale(var2));
         AABB var7 = var1.getBoundingBox().deflate(0.2);
         Optional<Vec3> var8 = var7.clip(var4, var6);
         if (var8.isPresent()) {
            Vec3 var9 = var8.get();
            double var10 = var4.distanceToSqr(var9);
            ClipContext var12 = new ClipContext(var4, var9, Block.COLLIDER, Fluid.NONE, MC.player);
            BlockHitResult var13 = MC.level.clip(var12);
            if (var13.getType() == Type.MISS) {
               return true;
            }

            if (var13.getType() == Type.BLOCK) {
               double var14 = var4.distanceToSqr(var13.getLocation());
               if (var10 < var14 + 0.01) {
                  return true;
               }
            }
         }

         Vec3 var25 = var1.position().add(0.0, (double)(var1.getBbHeight() / 2.0F), 0.0);
         double var26 = (var7.maxX - var7.minX) / 2.0;
         double var27 = (var7.maxY - var7.minY) / 2.0;
         double var28 = (var7.maxZ - var7.minZ) / 2.0;
         Vec3[] var16 = new Vec3[]{
            var25,
            new Vec3(var7.minX + var26, var7.minY, var7.minZ + var28),
            new Vec3(var7.minX + var26, var7.maxY, var7.minZ + var28),
            new Vec3(var7.minX, var7.minY + var27, var7.minZ + var28),
            new Vec3(var7.maxX, var7.minY + var27, var7.minZ + var28),
            new Vec3(var7.minX + var26, var7.minY + var27, var7.minZ),
            new Vec3(var7.minX + var26, var7.minY + var27, var7.maxZ),
            new Vec3(var7.minX, var7.minY, var7.minZ),
            new Vec3(var7.maxX, var7.minY, var7.minZ),
            new Vec3(var7.minX, var7.maxY, var7.minZ),
            new Vec3(var7.maxX, var7.maxY, var7.minZ),
            new Vec3(var7.minX, var7.minY, var7.maxZ),
            new Vec3(var7.maxX, var7.minY, var7.maxZ),
            new Vec3(var7.minX, var7.maxY, var7.maxZ),
            new Vec3(var7.maxX, var7.maxY, var7.maxZ)
         };

         for (Vec3 var20 : var16) {
            double var21 = var4.distanceToSqr(var20);
            if (var21 <= var2 * var2) {
               ClipContext var23 = new ClipContext(var4, var20, Block.COLLIDER, Fluid.NONE, MC.player);
               BlockHitResult var24 = MC.level.clip(var23);
               if (var24.getType() == Type.MISS) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public boolean Ц(BlockHitResult var1) {
      if (!this.modeSetting.is(хгТ) || this.ф5 || !this.placeOnUseSetting.getValue() || MC.player == null || MC.level == null || MC.gameMode == null) {
         return false;
      } else if (MC.player.isUsingItem()) {
         return false;
      } else if (MC.player.getMainHandItem().getItem() != Items.END_CRYSTAL && MC.player.getOffhandItem().getItem() != Items.END_CRYSTAL) {
         int var2 = this.Ом();
         if (var2 == -1) {
            return false;
         } else {
            BlockPos var3 = var1.getBlockPos();
            BlockState var4 = MC.level.getBlockState(var3);
            if (var4.getBlock() != Blocks.OBSIDIAN && var4.getBlock() != Blocks.BEDROCK) {
               return false;
            } else if (!this.method_31(var3)) {
               return false;
            } else if (!this.Д(var3)) {
               return false;
            } else {
               int var5 = MC.player.getInventory().getSelectedSlot();
               MC.player.getInventory().setSelectedSlot(var2);
               if (MC.player.getInventory().getSelectedSlot() != var2) {
                  return false;
               } else {
                  this.ф5 = true;

                  boolean var9;
                  try {
                     MC.gameMode.ensureHasSentCarriedItem();
                     Vec3 var6 = Vec3.atLowerCornerOf(var3).add(0.5, 1.0, 0.5);
                     BlockHitResult var7 = new BlockHitResult(var6, Direction.UP, var3, false);
                     InteractionResult var8 = MC.gameMode.useItemOn(MC.player, InteractionHand.MAIN_HAND, var7);
                     if (var8.consumesAction()) {
                        MC.player.swing(InteractionHand.MAIN_HAND);
                        this.Нф.add(var3);
                        if (this.Нф.size() > 15) {
                           this.Нф.remove(0);
                        }

                        this.ГБ = 1;
                     }

                     var9 = var8.consumesAction();
                  } finally {
                     MC.player.getInventory().setSelectedSlot(var5);
                     MC.gameMode.ensureHasSentCarriedItem();
                     this.ф5 = false;
                  }

                  return var9;
               }
            }
         }
      } else {
         return false;
      }
   }

   public void П(Entity var1) {
      if (MC.player != null && var1 instanceof EndCrystal && !var1.isRemoved() && this.ц() > 0.0) {
         var1.remove(RemovalReason.KILLED);
         var1.gameEvent(GameEvent.ENTITY_DIE);
      }
   }

   public CrystalOptimizerModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
      this.modeSetting = new ModeSetting(хА_, new SettingOption(хА0), new SettingOption(хАу));
      this.distanceSetting = new SliderSetting(хАI, 4.5F, 3.0F, 6.0F).withStep(0.1F).visibleWhen(() -> this.modeSetting.is(хгl));
      this.attackDelayMillisSetting = new SliderSetting(хгЗ, 45.0F, 20.0F, 200.0F).withStep(5.0F).visibleWhen(() -> this.modeSetting.is(хг7));
      this.placeOnUseSetting = new BooleanSetting(хгх, false).visibleWhen(() -> this.modeSetting.is(хгщ));
      this.Нф = new ArrayList<>();
      this.必А = 0L;
      this.ГБ = 0;
      this.attackEntityEventListener = this::х;
      this.playerTickEventListener = var1 -> {
         if (!BotWorldContexts.isBackgroundContext()) {
            String var2 = this.modeSetting.getSelectedOption().getName();
            if (this.field_5f != MC.level || !var2.equals(this.ъШ)) {
               this.Нф.clear();
               this.必А = 0L;
               this.ГБ = 0;
               this.field_5f = MC.level;
               this.ъШ = var2;
            }

            if (this.modeSetting.is(хгж) && MC.player != null && MC.level != null && MC.gameMode != null) {
               this.хФ();
            }
         }
      };
      this.useItemOnBlockEventListener = var1 -> {
         if (!BotWorldContexts.isBackgroundContext()
            && !var1.isCancelled()
            && !this.ф5
            && var1.getPlayer() == MC.player
            && var1.getHand() == InteractionHand.MAIN_HAND
            && this.Ц(var1.getHitResult())) {
            var1.setCancelled(true);
         }
      };
      this.addSettings(new Setting[]{this.modeSetting, this.distanceSetting, this.attackDelayMillisSetting, this.placeOnUseSetting});
   }

   private boolean method_31(BlockPos var1) {
      if (MC.level == null) {
         return false;
      } else {
         BlockPos var2 = var1.above();
         if (!MC.level.getBlockState(var2).isAir()) {
            return false;
         } else {
            double var3 = (double)var2.getX();
            double var5 = (double)var2.getY();
            double var7 = (double)var2.getZ();
            AABB var9 = new AABB(var3, var5, var7, var3 + 1.0, var5 + 2.0, var7 + 1.0);
            return MC.level.getEntities((Entity)null, var9).isEmpty();
         }
      }
   }

   private int Ом() {
      if (MC.player != null && MC.player.getInventory() != null) {
         for (int var1 = 0; var1 < 9; var1++) {
            ItemStack var2 = MC.player.getInventory().getItem(var1);
            if (var2 != null && !var2.isEmpty() && var2.getItem() == Items.END_CRYSTAL) {
               return var1;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   @Override
   public void onDisable() {
      this.必А = 0L;
      this.ГБ = 0;
      this.Нф.clear();
      this.field_5f = null;
      this.ф5 = false;
      super.onDisable();
   }

   private void х(AttackEntityEvent var1) {
      if (!BotWorldContexts.isBackgroundContext()
         && this.modeSetting.is(хгг)
         && var1.getStage() == AttackEntityEvent.Stage.POST
         && var1.getPlayer() == MC.player) {
         this.П(var1.getTarget());
      }
   }
}
