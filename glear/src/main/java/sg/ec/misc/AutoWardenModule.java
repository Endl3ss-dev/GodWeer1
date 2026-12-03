package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction.Plane;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.ChestType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class AutoWardenModule extends Module {
   private final BooleanSetting useSpeedSetting;
   private final BooleanSetting НА;
   private final ModeSetting lootPrioritiesSetting;
   private final List<Integer> ЗО;
   private final Map<BlockPos, Integer> Зц;
   private final Map<BlockPos, Integer> НЕ;
   private final WardenChestTracker wardenChestTracker;
   private final RateLimitedRotationStrategy 必;
   private final RateLimitedRotationStrategy П;
   private final ElapsedTimer elapsedTimer;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<MovementInputEvent> movementInputEventListener;
   private int зв;
   private int зж;
   private boolean ПП;
   private AABB а;
   private BlockPos Ц;
   private String лЪ;
   private AutoWardenModule.LootPhase З;
   private boolean Пф;
   private static final String MODULE_NAME = new String("Auto Warden");
   private static final String MODULE_DESCRIPTION = new String("Автоматизирует фарм варденов на анархии");
   private static final String сбЮ = new String("Использовать скорость");
   private static final String сбъ = new String("Репортить обидчиков");
   private static final String сбЛ = new String("Приоритеты лута");
   private static final String сбO = new String("Низкий");
   private static final String сбТ = new String("Средний");
   private static final String сбЧ = new String("Высокий");
   private static final String сбв = new String("Shift + Пробел — быстрое выключение функции");
   private static final String сбж = new String("avoidance");
   private static final String сбщ = new String("maxFallHeightNoWater");
   private static final String сб7 = new String("blockFreeLook");
   private static final String сбl = new String("randomLooking");
   private static final String сбо = new String("randomLooking113");
   private static final String сбЪ = new String("allowBreak");
   private static final String сбй = new String("allowPlace");
   private static final String сбЯ = new String("avoidance");
   private static final String сбЦ = new String("maxFallHeightNoWater");
   private static final double сб4 = 32.0;
   private static final String сбя = new String("warden.roar");
   private static final String сб5 = new String("warden.angry");
   private static final String сбэ = new String("warden.sonic");
   private static final String сб2 = new String("Помянем. Вы погибли");
   private static final String сб6 = new String("Вас убил");
   private static final String сб8 = new String("нет");
   private static final double сбю = 2.0;
   private static final String сбм = new String("Вас убил ");
   private static final String сбь = new String(",");
   private static final double сби = 3.0;
   private static final double сбе = 0.05;
   private static final double сбМ = 0.05;
   private static final String сбч = new String("ОШИБКА -> .warden list пустой");
   private static final String сбп = new String("Низкий");
   private static final double сбЫ = 1.5;
   private static final String сб诶 = new String("Высокий");
   private static final double сбБ = 0.8;
   private static final long сб西 = 3L;
   private static final double сбК = 14.0;
   private static final String сб弟 = new String("home");
   private static final double сбО = 900.0;
   private static final double сбВ = 16.0;
   private static final double сбЬ = 0.01;
   private static final double сбУ = 360.0;
   private static final double сбб = 540.0;
   private static final double сбС = 360.0;
   private static final double сбд = 180.0;
   private static final double сбИ = 10.0;
   private static final double сб9 = 16.0;
   private static final double сбк = 2.0;
   private static final double сб3 = -1.0;
   private static final double сб衣 = 25.0;
   private static final double сбХ = 25.0;
   private static final double сб1 = Double.MAX_VALUE;
   private static final long сбн = 25000L;
   private static final long сб_ = 1000L;
   private static final long сб0 = 1000L;
   private static final double сбу = 7.0;
   private static final double сбI = 2.0;
   private static final long сбы = 6000L;
   private static final double сбш = 20.0;
   private static final double сбц = 10.0;
   private static final double сСЕ = 40.0;
   private static final double сСЗ = 2.4;
   private static final double сСН = 10.0;
   private static final double сСЩ = 10.0;
   private static final long сСа = 45000L;
   private static final double сСс = Double.MAX_VALUE;
   private static final double сСх = 16.0;
   private static final double сС必 = 25.0;
   private static final long сСП = 5000L;
   private static final double сСф = 144.0;
   private static final double сСл = 144.0;
   private static final long сСД = 15000L;
   private static final double сСШ = 625.0;
   private static final double сСР = 0.5;
   private static final double сСз = 0.5;
   private static final double сСр = 0.5;
   private static final double сСГ = Double.MAX_VALUE;
   private static final double сСт = -0.4;
   private static final double сСА = 0.41;
   private static final double сСг = -0.4;
   private static final double сСЖ = 0.41;
   private static final double сСЭ = -0.4;
   private static final double сСЙ = 0.41;
   private static final double сСФ = 0.4;
   private static final double сСЮ = 0.4;
   private static final double сСъ = 0.4;
   private static final double сСЛ = 25.0;
   private static final double сСO = 20.0;
   private static final float сСТ = 90.0F;
   private static final float сСЧ = 90.0F;
   private static final double сСв = -1.0;
   private static final float сСж = 0.31F;
   private static final double сСщ = 0.5;
   private static final float сС7 = 0.73F;
   private static final float сСl = 1.1F;
   private static final double сСо = 0.3;
   private static final float сСЪ = 1.7F;
   private static final float сСй = 2.6F;
   private static final double сСЯ = 0.2;
   private static final double сСЦ = 8.0;
   private static final float сС4 = 4.0F;
   private static final float сСя = -90.0F;
   private static final float сС5 = 90.0F;
   private static final double сСэ = 5.0;
   private static final double сС2 = 0.0025;
   private static final String сС6 = new String("Anarchies");
   private static final String сС8 = new String("Anarchies");
   private static final String сСю = new String("Anarchies");

   @Override
   public void loadSettings(JsonObject var1) {
      super.loadSettings(var1);
      this.ЗО.clear();
      if (var1 != null && var1.has(сС8)) {
         for (JsonElement var3 : var1.getAsJsonArray(сСю)) {
            this.ЗО.add(var3.getAsInt());
         }
      }
   }

   private boolean щб() {
      if (MC.player.tickCount >= this.зж) {
         return false;
      } else {
         for (Entity var2 : MC.level.entitiesForRendering()) {
            if (var2 instanceof Warden var3) {
               double var4 = MC.player.distanceToSqr(var3);
               if (var4 < 900.0 && this.Н(var3) && (var4 < 16.0 || this.Ъ(var3))) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   private int Ны() {
      return this.ЗО.isEmpty() ? -1 : this.ЗО.getFirst();
   }

   private boolean Н(BlockPos var1, int var2) {
      if (var1 != null && !(MC.gui.screen() instanceof ContainerScreen)) {
         Vec3 var3 = MC.player.getEyePosition();
         Vec3 var4 = this.Ъ(var3, var1);
         if (var4 == null) {
            return false;
         } else {
            Vec3 var5 = var4.subtract(var3).normalize();
            float var6 = (float)Math.toDegrees(Math.atan2(-var5.x, var5.z));
            float var7 = (float)Math.toDegrees(-Math.asin(Mth.clamp(var5.y, -1.0, 1.0)));
            float var8 = (float)MC.player.tickCount + MC.getDeltaTracker().getGameTimeDeltaPartialTick(false);
            float var9 = (float)(
               (Math.sin((double)(var8 * 0.31F)) * 0.5 + Math.sin((double)(var8 * 0.73F + 1.1F)) * 0.3 + Math.sin((double)(var8 * 1.7F + 2.6F)) * 0.2) * 8.0
            );
            this.必.setAngles(var6 + var9, Mth.clamp(var7 + var9 / 4.0F, -90.0F, 90.0F));
            DimasikClient.getInstance().getManagers().getRotationRequests().request(this.必, 3, 1);
            if (MC.player.tickCount % var2 == 0
               && !(Math.hypot((double)Mth.wrapDegrees(var6 - MC.player.getYRot()), (double)(var7 - MC.player.getXRot())) > 5.0)) {
               BlockHitResult var10 = MC.level.clip(new ClipContext(var3, var4, Block.COLLIDER, Fluid.NONE, MC.player));
               if (var10.getType() == Type.BLOCK && var10.getBlockPos().equals(var1)) {
                  MC.gameMode.useItemOn(MC.player, InteractionHand.MAIN_HAND, var10);
                  MC.player.swing(InteractionHand.MAIN_HAND);
                  return true;
               } else {
                  return false;
               }
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private boolean р(double var1) {
      double var3 = var1 * var1;

      for (Player var6 : MC.level.players()) {
         if (var6 != MC.player && MC.player.distanceToSqr(var6) < var3) {
            return true;
         }
      }

      return false;
   }

   private void уУ(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundSoundPacket var2 && MC.player != null) {
         SoundEvent var10 = (SoundEvent)var2.getSound().value();
         String var11 = var10.location().getPath();
         if (var11.contains(сбя)
            || var11.contains(сб5)
            || var11.contains(сбэ)
            || var10 == SoundEvents.WARDEN_ROAR
            || var10 == SoundEvents.WARDEN_ANGRY
            || var10 == SoundEvents.WARDEN_SONIC_BOOM
            || var10 == SoundEvents.WARDEN_SONIC_CHARGE) {
            this.зж = MC.player.tickCount + 100;
         }

         return;
      }

      if (var1.getPacket() instanceof ClientboundSystemChatPacket var7) {
         String var9 = var7.content().getString();
         if (var9.contains(сб2)) {
            this.ПП = true;
            if (this.НА.getValue() && MC.player != null && var9.contains(сб6)) {
               StringBuilder var4 = new StringBuilder();

               for (MobEffectInstance var6 : MC.player.getActiveEffects()) {
                  var4.append(((MobEffect)var6.getEffect().value()).getDisplayName().getString()).append(' ');
               }

               ChatMessages.show("Эффекты при смерти: " + (var4.isEmpty() ? сб8 : var4.toString().trim()));
               if (!MC.player.hasEffect(MobEffects.GLOWING) && !this.а(2.0)) {
                  this.лЪ = var9.split(сбм)[1].split(сбь)[0].trim();
               }
            }
         }
      }
   }

   @Override
   public void onEnable() {
      int var1 = ServerHudStatus.serverNumber();
      if (var1 >= 0) {
         this.ЗО.remove(Integer.valueOf(var1));
         this.ЗО.add(0, var1);
      }

      this.зв = 1;
      this.З = AutoWardenModule.LootPhase.COLLECTING;
      this.НЕ.clear();
      WardenESPModule var2 = DimasikClient.getInstance().getManagers().getModules().getWardenESP();
      if (var2 != null && !var2.isEnabled()) {
         var2.enable();
      }

      ChatMessages.show(сбв);
      EmbeddedBaritoneAdapter.Д(сбж, Boolean.valueOf(true));
      EmbeddedBaritoneAdapter.Д(сбщ, Integer.valueOf(256));
      EmbeddedBaritoneAdapter.Д(сб7, Boolean.valueOf(true));
      EmbeddedBaritoneAdapter.Д(сбl, 1.0);
      EmbeddedBaritoneAdapter.Д(сбо, 1.0);
      this.уш(true);
      super.onEnable();
   }

   private boolean Ъ(Warden var1) {
      return (MC.player.getX() - var1.getX()) * (var1.getX() - var1.xo) + (MC.player.getZ() - var1.getZ()) * (var1.getZ() - var1.zo) > 0.01;
   }

   private boolean Н(BlockPos var1, double var2) {
      double var4 = var2 * var2;

      for (Player var7 : MC.level.players()) {
         if (var7 != MC.player && var7.distanceToSqr(Vec3.atCenterOf(var1)) < var4) {
            return true;
         }
      }

      return false;
   }

   private BlockPos а(BlockPos var1) {
      double var2 = (double)MC.player.tickCount / 40.0 * 2.4;
      return new BlockPos(
         WardenCityRegion.clampX(var1.getX() + (int)(Math.cos(var2) * 10.0), this.а),
         var1.getY(),
         WardenCityRegion.clampZ(var1.getZ() + (int)(Math.sin(var2) * 10.0), this.а)
      );
   }

   private void Л(BlockPos var1) {
      if (var1 != null && (MC.player.tickCount % 10 == 0 || !this.щю() && MC.player.tickCount % 5 == 0)) {
         EmbeddedBaritoneAdapter.Е(WardenCityRegion.clampX(var1.getX(), this.а), var1.getY(), WardenCityRegion.clampZ(var1.getZ(), this.а));
      }
   }

   private int Нц() {
      int var1 = 0;

      for (ItemStack var3 : MC.player.getInventory().getNonEquipmentItems()) {
         if (!var3.isEmpty()) {
            var1++;
         }
      }

      return var1;
   }

   private void Ъ(boolean var1, boolean var2, AutoWardenModule.LootPhase var3) {
      if (!var1) {
         if (this.щя()) {
            this.З = var3;
         }
      } else if (MC.gui.screen() instanceof ContainerScreen var4) {
         if (var2) {
            this.Н(var4);
         } else {
            this.а(var4);
         }
      } else {
         this.Н(this.Ъ(var2), 2);
      }
   }

   private boolean щП() {
      boolean var1 = this.щб();
      if ((
            var1
               || this.Нц() > this.к(20)
               || MC.player.getFoodData().getFoodLevel() < 8
               || this.Зц.values().stream().filter(var0 -> var0 >= 2).count() >= 3L && MC.player.tickCount % 30 == 0
         )
         && MC.player.tickCount > 100) {
         if (var1) {
            this.ПП = true;
         }

         this.З = AutoWardenModule.LootPhase.ESCAPE;
         return true;
      } else if (!ServerHudStatus.isPvpActive() && this.Нц() > this.к(8)) {
         this.З = AutoWardenModule.LootPhase.ESCAPE;
         return true;
      } else {
         int var2 = ServerHudStatus.pvpSeconds();
         if (var2 >= 0 && var2 < 7 && !this.р(14.0) && this.Нц() > this.к(7)) {
            this.З = AutoWardenModule.LootPhase.ESCAPE;
            return true;
         } else {
            return false;
         }
      }
   }

   private int Ъ(Predicate<ItemStack> var1) {
      for (int var2 = 0; var2 < 36; var2++) {
         if (var1.test(MC.player.getInventory().getItem(var2))) {
            return var2;
         }
      }

      return -1;
   }

   private void и5() {
      if (MC.gui.screen() instanceof ContainerScreen var9) {
         this.Ъ(var9);
      } else {
         BlockPos var1 = this.ц();
         if (var1 == null) {
            var1 = this.method_44b__BlockPos_8chxhf();
         }

         boolean var10 = var1 != null && this.Ц != null && !var1.equals(this.Ц) && this.wardenChestTracker.getRemainingMillis(this.Ц) > 25000L;
         if (!var10) {
            this.elapsedTimer.reset();
         }

         if (!var10 || this.elapsedTimer.hasElapsed(1000L)) {
            this.Ц = var1;
         }

         BlockPos var3 = this.Ц;
         if (var3 == null && MC.player.tickCount % 40 == 0) {
            this.З = AutoWardenModule.LootPhase.ESCAPE;
            this.ПП = true;
         } else if (var3 != null) {
            long var4 = this.wardenChestTracker.getRemainingMillis(var3);
            if (var4 > 1000L && this.Н(var3, 7.0)) {
               BlockPos var11 = this.р(var3);
               if (var11 != null) {
                  if (MC.player.distanceToSqr(Vec3.atCenterOf(var11)) > 2.0) {
                     this.Л(var11);
                  } else {
                     EmbeddedBaritoneAdapter.жН();
                  }
               }
            } else if (var4 > 6000L) {
               this.Л(this.а(var3));
            } else {
               double var6 = MC.player.getEyePosition().distanceToSqr(Vec3.atCenterOf(var3));
               if (var6 <= 20.0) {
                  int var8 = var4 >= 0L ? 1 : 3;
                  if (this.Зц.getOrDefault(var3, 0) < var8 && this.Н(var3, var4 >= 0L ? 6 : 1)) {
                     this.Зц.merge(var3, 1, Integer::sum);
                  }
               } else {
                  if (var6 > 10.0) {
                     this.иЮ();
                  }

                  this.Л(this.р(var3));
               }
            }
         }
      }
   }

   private void О(MovementInputEvent var1) {
      if (MC.player != null && this.щв() && MC.player.getMainHandItem().isEmpty() && !this.а(3.0)) {
         int var2 = MC.player.tickCount % 10 <= ThreadLocalRandom.current().nextInt(3, 9) ? -1 : 1;
         var1.setForwardImpulse((float)var2);
         var1.setLeftImpulse((float)var2);
         var1.setForwardPressed(var2 > 0);
         var1.setBackwardPressed(var2 < 0);
         var1.setLeftPressed(var2 > 0);
         var1.setRightPressed(var2 < 0);
      }
   }

   private boolean щЦ() {
      return this.а != null
         && MC.player.getX() >= this.а.minX
         && MC.player.getX() <= this.а.maxX
         && MC.player.getZ() >= this.а.minZ
         && MC.player.getZ() <= this.а.maxZ;
   }

   private void иЗ() {
      if (this.щл()) {
         this.З = AutoWardenModule.LootPhase.SAVE;
      } else if (this.щб() && ServerHudStatus.isPvpActive()) {
         this.уЖ(true);
      } else {
         BlockPos var1 = this.ц();
         if (!(MC.gui.screen() instanceof ContainerScreen)
            && (
               var1 == null
                  || this.wardenChestTracker.getRemainingMillis(var1) >= 0L
                  || !(MC.player.getEyePosition().distanceToSqr(Vec3.atCenterOf(var1)) <= 16.0)
            )) {
            if (!ServerHudStatus.isPvpActive()) {
               this.З = AutoWardenModule.LootPhase.SAVE;
            } else if (this.Нц() < 23 && !this.р(2.0) && ServerHudStatus.pvpSeconds() > 16 && var1 != null) {
               this.и5();
            } else {
               this.уЖ(true);
            }
         } else {
            this.и5();
         }
      }
   }

   private boolean ур(ItemStack var1) {
      return var1.isEmpty()
         ? false
         : WardenLootFilter.isInvisibilityPotion(var1) && this.Нщ() < 1
            || var1.is(Items.GOLDEN_CARROT) && InventoryActions.countItems(Items.GOLDEN_CARROT) < 3
            || this.useSpeedSetting.getValue() && WardenLootFilter.isDrinkableSpeedPotion(var1) && this.Ъ(WardenLootFilter::isDrinkableSpeedPotion) < 0;
   }

   private void у9(PlayerTickEvent var1) {
      if (MC.gui.screen() instanceof DeathScreen && MC.player != null && MC.player.tickCount >= 5) {
         MC.player.respawn();
      }

      if (MC.player != null && MC.level != null && MC.gameMode != null && MC.player.connection != null) {
         this.wardenChestTracker.update();
         if (MC.options.keyShift.isDown() && MC.options.keyJump.isDown()) {
            this.disable();
         } else {
            for (Entity var3 : MC.level.entitiesForRendering()) {
               if (var3 instanceof Warden var4) {
                  this.НЕ.put(var4.blockPosition().immutable(), MC.player.tickCount + 100);
               }
            }

            this.НЕ.values().removeIf(var0 -> MC.player.tickCount > var0);
            if (this.лЪ != null) {
               if (MC.player.tickCount >= 20 && MC.player.tickCount < 30) {
                  MC.player.connection.sendCommand("report " + this.лЪ + " чит");
                  this.лЪ = null;
               }
            } else if (MC.player.tickCount < 5) {
               this.зж = 0;
               this.Зц.clear();
            } else if (ServerHudStatus.serverNumber() < 0) {
               if (MC.player.tickCount % 100 == 0 && this.Ны() >= 0 && MC.player.tickCount > 300) {
                  MC.player.connection.sendCommand("an" + this.Ны());
               }

               this.З = AutoWardenModule.LootPhase.SAVE;
            } else {
               if (MC.player.tickCount % 100 == 0 && WardenCityRegion.isPlayerInside() && (this.а == null || !this.щЦ())) {
                  this.а = WardenCityRegion.boundsAtY(MC.player.blockPosition().getY());
               }

               if (MC.player.hasEffect(MobEffects.GLOWING) && this.р(32.0)) {
                  this.уЖ(false);
               } else {
                  switch (this.З) {
                     case SAVE:
                        this.иН();
                        break;
                     case TAKE:
                        this.иа();
                        break;
                     case COLLECTING:
                        this.и诶();
                        break;
                     case ESCAPE:
                        this.иЗ();
                  }

                  if (this.щв() && MC.player.tickCount % 15 == 0) {
                     EmbeddedBaritoneAdapter.жН();
                  }
               }
            }
         }
      }
   }

   private boolean щд() {
      return this.Нщ() < 1
         || InventoryActions.countItems(Items.GOLDEN_CARROT) < 3
         || this.useSpeedSetting.getValue() && this.Ъ(WardenLootFilter::isDrinkableSpeedPotion) < 0;
   }

   private void уш(boolean var1) {
      for (net.minecraft.world.level.block.Block var3 : BuiltInRegistries.BLOCK) {
         if (var3.defaultBlockState().is(BlockTags.CANDLES)) {
            EmbeddedBaritoneAdapter.Д(var3, var1);
         }
      }
   }

   private void иН() {
      if (this.Ны() >= 0
         && ServerHudStatus.serverNumber() != this.Ны()
         && !ServerHudStatus.isPvpActive()
         && MC.player.tickCount % 5 == 0
         && MC.player.tickCount > 5) {
         MC.player.connection.sendCommand("an" + this.Ны());
      }

      if (this.щл()) {
         this.иЮ();
         this.Ъ(this.щ8(), true, AutoWardenModule.LootPhase.TAKE);
      }
   }

   private BlockPos method_44b__BlockPos_8chxhf() {
      BlockPos var1 = null;
      long var2 = 45000L;

      for (BlockPos var5 : this.wardenChestTracker.getChestPositions()) {
         long var6 = this.wardenChestTracker.getRemainingMillis(var5);
         if (var6 >= 0L && var6 < var2 && this.method_44e__boolean(var5) && !this.П(var5) && !this.Ц(var5)) {
            var2 = var6;
            var1 = var5;
         }
      }

      return var1;
   }

   private void иц() {
      MobEffectInstance var1 = MC.player.getEffect(MobEffects.INVISIBILITY);
      boolean var2 = MC.player.hasEffect(MobEffects.GLOWING) || var1 != null && var1.getDuration() >= 400;
      if (!var2 && var1 == null && this.Нщ() < 1 && MC.player.tickCount % 5 == 0 && !ServerHudStatus.isPvpActive()) {
         this.З = AutoWardenModule.LootPhase.ESCAPE;
      } else {
         if (!var2) {
            this.иР();
         }

         if (!WardenCityRegion.isPlayerInside()) {
            if (MC.player.tickCount % 50 == 0) {
               MC.player.connection.sendCommand(сб弟);
            }
         } else if (var2) {
            int var3 = this.useSpeedSetting.getValue() && MC.player.getEffect(MobEffects.SPEED) == null ? this.Ъ(WardenLootFilter::isDrinkableSpeedPotion) : -1;
            if (var3 < 0) {
               this.и5();
            } else {
               this.уВ(var3);
            }
         }
      }
   }

   private Slot Ъ(ContainerScreen var1, boolean var2, Predicate<ItemStack> var3) {
      for (Slot var5 : ((ChestMenu)var1.getMenu()).slots) {
         if (var5.container == MC.player.getInventory() == var2 && var3.test(var5.getItem())) {
            return var5;
         }
      }

      return null;
   }

   private void Ъ(ContainerScreen var1, Slot var2, int var3, ContainerInput var4) {
      if (var2 != null) {
         MC.gameMode.handleContainerInput(((ChestMenu)var1.getMenu()).containerId, var2.index, var3, var4, MC.player);
      }
   }

   private boolean method_44e__boolean(BlockPos var1) {
      return this.р(var1) != null;
   }

   private boolean Н(Warden var1) {
      double var2 = Math.toDegrees(Math.atan2(-(MC.player.getX() - var1.getX()), MC.player.getZ() - var1.getZ()));
      return Math.abs((((double)var1.getVisualRotationYInDegrees() - var2) % 360.0 + 540.0) % 360.0 - 180.0) < 10.0;
   }

   private Vec3 Ъ(Vec3 var1, BlockPos var2) {
      Vec3 var3 = Vec3.atCenterOf(var2);
      Vec3 var4 = null;
      double var5 = Double.MAX_VALUE;

      for (double var7 = -0.4; var7 <= 0.41; var7 += 0.4) {
         for (double var9 = -0.4; var9 <= 0.41; var9 += 0.4) {
            for (double var11 = -0.4; var11 <= 0.41; var11 += 0.4) {
               Vec3 var13 = var3.add(var7, var9, var11);
               double var14 = var13.distanceToSqr(var3);
               if (!(var14 >= var5)) {
                  BlockHitResult var16 = MC.level.clip(new ClipContext(var1, var13, Block.COLLIDER, Fluid.NONE, MC.player));
                  if (var16.getType() == Type.BLOCK && var16.getBlockPos().equals(var2)) {
                     var5 = var14;
                     var4 = var13;
                  }
               }
            }
         }
      }

      return var4;
   }

   private void уВ(int var1) {
      this.П.setAngles(MC.player.getYRot(), 90.0F);
      if (DimasikClient.getInstance().getManagers().getRotationRequests().request(this.П, 10, 1)) {
         this.Пф = true;
         if (!(Math.abs(90.0F - MC.player.getXRot()) > 1.0F)) {
            int var2 = MC.player.getInventory().selected;
            if (var1 < 9) {
               InventoryActions.sendSelectedSlot(var1);
               MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND);
            } else {
               MC.gameMode.handleContainerInput(0, var1, var2, ContainerInput.SWAP, MC.player);
               InventoryActions.sendSelectedSlot(var2);
               MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND);
               MC.gameMode.handleContainerInput(0, var1, var2, ContainerInput.SWAP, MC.player);
            }

            InventoryActions.sendSelectedSlot(var2);
            DimasikClient.getInstance().getManagers().getRotationRequests().complete(this.П);
            this.Пф = false;
         }
      }
   }

   private boolean щШ() {
      AABB var1 = MC.player.getBoundingBox().inflate(0.05, 0.0, 0.05);

      for (BlockPos var3 : BlockPos.betweenClosed(BlockPos.containing(var1.minX, var1.minY, var1.minZ), BlockPos.containing(var1.maxX, var1.maxY, var1.maxZ))) {
         if (!MC.level.getBlockState(var3).isAir()) {
            return true;
         }
      }

      return false;
   }

   private int Нщ() {
      int var1 = 0;

      for (ItemStack var3 : MC.player.getInventory().getNonEquipmentItems()) {
         if (WardenLootFilter.isInvisibilityPotion(var3)) {
            var1++;
         }
      }

      return var1;
   }

   public AutoWardenModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.useSpeedSetting = new BooleanSetting(сбЮ, false);
      this.НА = new BooleanSetting(сбъ, false);
      this.lootPrioritiesSetting = new ModeSetting(сбЛ, 1, new SettingOption(сбO), new SettingOption(сбТ), new SettingOption(сбЧ));
      this.ЗО = new ArrayList<>();
      this.Зц = new HashMap<>();
      this.НЕ = new HashMap<>();
      this.wardenChestTracker = new WardenChestTracker();
      this.必 = new RateLimitedRotationStrategy();
      this.П = new RateLimitedRotationStrategy();
      this.elapsedTimer = new ElapsedTimer();
      this.playerTickEventListener = this::у9;
      this.packetReceiveEventListener = this::уУ;
      this.movementInputEventListener = this::О;
      this.зв = 1;
      this.З = AutoWardenModule.LootPhase.SAVE;
      this.addSettings(new Setting[]{this.useSpeedSetting, this.НА, this.lootPrioritiesSetting});
   }

   private int к(int var1) {
      double var2 = this.lootPrioritiesSetting.is(сбп) ? 1.5 : (this.lootPrioritiesSetting.is(сб诶) ? 0.8 : 1.0);
      return (int)((double)var1 * var2);
   }

   private boolean Н(BlockPos var1, BlockPos var2) {
      return this.Ъ(Vec3.atCenterOf(var1).add(0.0, (double)MC.player.getEyeHeight() - 0.5, 0.0), var2) != null;
   }

   private boolean щю() {
      return MC.player.getDeltaMovement().horizontalDistanceSqr() > 0.0025;
   }

   public List<Integer> уА() {
      return this.ЗО;
   }

   private void а(ContainerScreen var1) {
      if (MC.player.tickCount % 2 == 0) {
         ItemStack var2 = ((ChestMenu)var1.getMenu()).getCarried();
         Predicate<ItemStack> var3 = var1x -> var1x.isEmpty() || ItemStack.isSameItemSameComponents(var1x, var2);
         if (!var2.isEmpty()) {
            if (!this.ур(var2)) {
               this.Ъ(var1, this.Ъ(var1, false, var3), 0, ContainerInput.PICKUP);
            } else {
               this.Ъ(var1, this.Ъ(var1, true, var3), 1, ContainerInput.PICKUP);
            }
         } else {
            this.Ъ(var1, this.Ъ(var1, false, this::ур), 0, ContainerInput.PICKUP);
         }
      }
   }

   @Override
   public JsonObject saveSettings() {
      JsonObject var1 = super.saveSettings();
      JsonArray var2 = new JsonArray();

      for (int var4 : this.ЗО) {
         var2.add(var4);
      }

      var1.add(сС6, var2);
      return var1;
   }

   private boolean Е(Player var1) {
      for (EquipmentSlot var5 : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
         ItemStack var6 = var1.getItemBySlot(var5);
         Equippable var7 = (Equippable)var6.get(DataComponents.EQUIPPABLE);
         if (var7 != null && var7.slot().getType() == net.minecraft.world.entity.EquipmentSlot.Type.HUMANOID_ARMOR) {
            return true;
         }
      }

      return false;
   }

   private void иЮ() {
      if (!MC.player.getMainHandItem().isEmpty()) {
         for (int var1 = 0; var1 < 9; var1++) {
            if (MC.player.getInventory().getItem(var1).isEmpty()) {
               MC.player.getInventory().selected = var1;
               return;
            }
         }

         for (int var2 = 9; var2 < 36; var2++) {
            if (MC.player.getInventory().getItem(var2).isEmpty()) {
               if (MC.player.tickCount % 10 >= 2 && this.щю()) {
                  EmbeddedBaritoneAdapter.жН();
               }

               if (MC.player.tickCount % 10 == 4) {
                  MC.gameMode
                     .handleContainerInput(MC.player.inventoryMenu.containerId, var2, MC.player.getInventory().selected, ContainerInput.SWAP, MC.player);
               }

               return;
            }
         }
      }
   }

   private boolean щя() {
      if (MC.gui.screen() instanceof ContainerScreen && MC.player.tickCount % 2 == 0) {
         MC.player.closeContainer();
      }

      return !(MC.gui.screen() instanceof ContainerScreen);
   }

   private BlockPos ц() {
      BlockPos var1 = null;
      byte var2 = 99;
      double var3 = Double.MAX_VALUE;

      for (BlockPos var6 : this.wardenChestTracker.getChestPositions()) {
         if (this.method_44e__boolean(var6) && !this.Ц(var6)) {
            double var7 = MC.player.getEyePosition().distanceToSqr(Vec3.atCenterOf(var6));
            long var9 = this.wardenChestTracker.getRemainingMillis(var6);
            if ((!this.П(var6) || var9 < 0L && var7 <= 16.0) && (var9 >= 0L || this.Зц.getOrDefault(var6, 0) < 3)) {
               byte var11;
               if (var9 < 0L && var7 <= 25.0) {
                  var11 = 0;
               } else if (var9 >= 0L && var9 <= 5000L && var7 <= 144.0) {
                  var11 = 1;
               } else if (var9 < 0L && var7 <= 144.0) {
                  var11 = 2;
               } else if (var9 >= 0L && var9 <= 15000L && var7 <= 625.0) {
                  var11 = 3;
               } else {
                  if (var9 >= 0L) {
                     continue;
                  }

                  var11 = 4;
               }

               double var12 = Vec3.atCenterOf(var6).y - MC.player.getEyeY();
               double var14 = (double)var6.getX() + 0.5 - MC.player.getX();
               double var16 = (double)var6.getZ() + 0.5 - MC.player.getZ();
               double var18 = var14 * var14 + var16 * var16 + (double)(var12 > 0.0 ? 2 : 1) * var12 * var12;
               if (var11 < var2 || var11 == var2 && var18 < var3) {
                  var2 = var11;
                  var3 = var18;
                  var1 = var6;
               }
            }
         }
      }

      return var1;
   }

   private boolean щ8() {
      boolean var1 = false;
      boolean var2 = false;

      for (ItemStack var4 : MC.player.getInventory().getNonEquipmentItems()) {
         if (!var4.isEmpty() && (!this.useSpeedSetting.getValue() || !WardenLootFilter.isDrinkableSpeedPotion(var4))) {
            if (var1 || !WardenLootFilter.isInvisibilityPotion(var4)) {
               if (var2 || !var4.is(Items.GOLDEN_CARROT)) {
                  return true;
               }

               var2 = true;
            } else {
               var1 = true;
            }
         }
      }

      return false;
   }

   private void уЖ(boolean var1) {
      this.щя();
      this.иЮ();
      BlockPos var2 = null;
      double var3 = -1.0;
      int var5 = MC.player.blockPosition().getY();

      for (int var6 = 0; var6 < 360; var6 += 30) {
         int var7 = WardenCityRegion.clampX((int)(MC.player.getX() + Math.cos(Math.toRadians((double)var6)) * 25.0), this.а);
         int var8 = WardenCityRegion.clampZ((int)(MC.player.getZ() + Math.sin(Math.toRadians((double)var6)) * 25.0), this.а);
         double var9 = this.Ъ(var7, var8, var1);
         if (var9 > var3) {
            var3 = var9;
            var2 = new BlockPos(var7, var5, var8);
         }
      }

      this.Л(var2);
   }

   private void иР() {
      int var1 = this.Ъ(WardenLootFilter::isInvisibilityPotion);
      if (var1 >= 0 && MC.player.tickCount > 20) {
         this.уВ(var1);
      }
   }

   private boolean а(double var1) {
      double var3 = var1 * var1;

      for (BlockPos var6 : this.wardenChestTracker.getChestPositions()) {
         if (MC.player.distanceToSqr(Vec3.atCenterOf(var6)) <= var3) {
            return true;
         }
      }

      return false;
   }

   private void и诶() {
      if (!this.щП()) {
         if (this.ЗО.size() <= 1) {
            if (MC.player.tickCount % 20 == 0) {
               ChatMessages.show(сбч);
            }
         } else {
            if (this.зв >= this.ЗО.size()) {
               this.зв = 1;
            }

            int var1 = this.ЗО.get(this.зв);
            if (ServerHudStatus.serverNumber() != var1) {
               if (MC.player.tickCount % 10 == 0 && MC.player.tickCount > 10) {
                  MC.player.connection.sendCommand("an" + var1);
               }
            } else if (MC.player.tickCount > 5) {
               this.иц();
            }
         }
      }
   }

   private boolean щв() {
      BlockState var1 = MC.level.getBlockState(MC.player.blockPosition());
      BlockState var2 = MC.level.getBlockState(MC.player.blockPosition().below());
      return !var1.is(BlockTags.CANDLES) && !var2.is(BlockTags.CANDLES)
         ? !this.щб() && this.З == AutoWardenModule.LootPhase.COLLECTING && WardenCityRegion.isPlayerInside() && MC.gui.screen() == null && this.щШ()
         : true;
   }

   private boolean щЙ() {
      if (MC.gui.screen() instanceof ContainerScreen var1 && !((ChestMenu)var1.getMenu()).getCarried().isEmpty()) {
         return true;
      }

      return false;
   }

   private boolean я(BlockPos var1) {
      if (MC.level.getBlockState(var1.below()).is(Blocks.HOPPER)) {
         return true;
      } else {
         BlockState var2 = MC.level.getBlockState(var1);
         if (var2.hasProperty(BlockStateProperties.CHEST_TYPE) && var2.getValue(BlockStateProperties.CHEST_TYPE) != ChestType.SINGLE) {
            for (Direction var4 : Plane.HORIZONTAL) {
               BlockPos var5 = var1.relative(var4);
               BlockState var6 = MC.level.getBlockState(var5);
               if (var6.is(Blocks.CHEST)
                  && var6.hasProperty(BlockStateProperties.CHEST_TYPE)
                  && var6.getValue(BlockStateProperties.CHEST_TYPE) != ChestType.SINGLE
                  && var6.getValue(BlockStateProperties.CHEST_TYPE) != var2.getValue(BlockStateProperties.CHEST_TYPE)
                  && var6.getValue(BlockStateProperties.HORIZONTAL_FACING) == var2.getValue(BlockStateProperties.HORIZONTAL_FACING)
                  && MC.level.getBlockState(var5.below()).is(Blocks.HOPPER)) {
                  return true;
               }
            }

            return false;
         } else {
            return false;
         }
      }
   }

   private boolean Ц(BlockPos var1) {
      for (Player var3 : MC.level.players()) {
         if (var3 != MC.player && !(var3.distanceToSqr(Vec3.atCenterOf(var1)) >= 20.0) && this.Е(var3)) {
            return true;
         }
      }

      return false;
   }

   private boolean щл() {
      return this.Ны() >= 0 && this.Ны() == ServerHudStatus.serverNumber();
   }

   @Override
   public void onDisable() {
      EmbeddedBaritoneAdapter.Д(сбЪ, Boolean.valueOf(false));
      EmbeddedBaritoneAdapter.Д(сбй, Boolean.valueOf(false));
      EmbeddedBaritoneAdapter.Д(сбЯ, Boolean.valueOf(false));
      EmbeddedBaritoneAdapter.Д(сбЦ, Integer.valueOf(3));
      this.уш(false);
      EmbeddedBaritoneAdapter.жН();
      DimasikClient.getInstance().getManagers().getRotationRequests().cancel(this.必);
      DimasikClient.getInstance().getManagers().getRotationRequests().cancel(this.П);
      this.Пф = false;
      super.onDisable();
   }

   private boolean П(BlockPos var1) {
      for (BlockPos var3 : this.НЕ.keySet()) {
         if (var3.distSqr(var1) < 25.0) {
            return true;
         }
      }

      return false;
   }

   private void Ъ(ContainerScreen var1) {
      if (this.щю()) {
         EmbeddedBaritoneAdapter.жН();
      } else if (MC.player.tickCount % 2 == 0) {
         Slot var2 = this.Ъ(
            var1, false, var1x -> !var1x.isEmpty() && !WardenLootFilter.shouldSkipLoot(var1x, this.lootPrioritiesSetting.getSelectedOption().getName())
         );
         if (var2 == null) {
            this.щя();
         } else {
            this.Ъ(var1, var2, 0, ContainerInput.QUICK_MOVE);
         }
      }
   }

   private void иа() {
      if (this.ПП && this.ЗО.size() > 1) {
         this.зв++;
         if (this.зв >= this.ЗО.size()) {
            this.зв = 1;
         }

         this.ПП = false;
      }

      this.зж = 0;
      this.Зц.clear();
      if (this.щл()) {
         this.Ъ(this.щд() || this.щЙ(), false, AutoWardenModule.LootPhase.COLLECTING);
      }
   }

   private double Ъ(int var1, int var2, boolean var3) {
      double var4 = Double.MAX_VALUE;

      for (Entity var7 : MC.level.entitiesForRendering()) {
         if (var7 != MC.player && (var7 instanceof Player || var3 && var7 instanceof Warden)) {
            var4 = Math.min(var4, Math.hypot(var7.getX() - (double)var1, var7.getZ() - (double)var2));
         }
      }

      return var4;
   }

   private BlockPos р(BlockPos var1) {
      if (var1 == null) {
         return null;
      } else {
         for (int var2 = -1; var2 <= 1; var2++) {
            for (int var3 = -1; var3 <= 1; var3++) {
               if (var2 != 0 || var3 != 0) {
                  BlockPos var4 = var1.offset(var2, 0, var3);
                  if (MC.level.getBlockState(var4).isAir()
                     && MC.level.getBlockState(var4.above()).isAir()
                     && !MC.level.getBlockState(var4.below()).isAir()
                     && this.Н(var4, var1)) {
                     return var4;
                  }
               }
            }
         }

         return MC.level.getBlockState(var1.above()).isAir() && MC.level.getBlockState(var1.above(2)).isAir() && this.Н(var1.above(), var1)
            ? var1.above()
            : null;
      }
   }

   private BlockPos Ъ(boolean var1) {
      BlockPos var2 = MC.player.blockPosition();
      MutableBlockPos var3 = new MutableBlockPos();

      for (int var4 = -4; var4 <= 4; var4++) {
         for (int var5 = -4; var5 <= 4; var5++) {
            for (int var6 = -4; var6 <= 4; var6++) {
               var3.set(var2.getX() + var4, var2.getY() + var5, var2.getZ() + var6);
               if (MC.level.getBlockState(var3).is(Blocks.CHEST) && this.я(var3) == var1 && MC.level.getBlockState(var3.above()).isAir()) {
                  BlockHitResult var7 = MC.level
                     .clip(new ClipContext(MC.player.getEyePosition(), Vec3.atCenterOf(var3), Block.COLLIDER, Fluid.NONE, MC.player));
                  if (var7.getType() == Type.BLOCK && var7.getBlockPos().equals(var3)) {
                     return var3.immutable();
                  }
               }
            }
         }
      }

      return null;
   }

   private void Н(ContainerScreen var1) {
      if (MC.player.tickCount % 2 == 0) {
         boolean var2 = false;
         boolean var3 = false;
         int var4 = 0;

         for (Slot var6 : ((ChestMenu)var1.getMenu()).slots) {
            if (var4 >= 4) {
               return;
            }

            ItemStack var7 = var6.getItem();
            if (var6.container == MC.player.getInventory()
               && !var7.isEmpty()
               && (!this.useSpeedSetting.getValue() || !WardenLootFilter.isDrinkableSpeedPotion(var7))) {
               if (!var2 && WardenLootFilter.isInvisibilityPotion(var7)) {
                  var2 = true;
               } else if (!var3 && var7.is(Items.GOLDEN_CARROT)) {
                  var3 = true;
               } else {
                  this.Ъ(var1, var6, 0, ContainerInput.QUICK_MOVE);
                  var4++;
               }
            }
         }
      }
   }

   private static enum LootPhase {
      SAVE,
      TAKE,
      COLLECTING,
      ESCAPE;
   }
}
