package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.ChatFormatting;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundBundlePacket;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ClientboundLevelEventPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.phys.Vec3;

public final class UseTrackerModule extends Module {
   private static final long Щю = 2000000000L;
   private BooleanSetting trackPoppedTotemsSetting;
   private final IntSet З;
   private final Map<Integer, UseTrackerModule.UseRecord> Зр;
   private final Map<Integer, UseTrackerModule.UseState> ЗГ;
   private ClientLevel Ъ;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private static final String MODULE_NAME = new String("UseTracker");
   private static final String MODULE_DESCRIPTION = new String("Уведомления об использовании предметов игроками");
   private static final String ео = new String("Отслеживать снесенные тотемы");
   private static final String еЪ = new String("●");
   private static final String ей = new String(" потерял ");
   private static final String еЯ = new String(" зачарован: ");
   private static final double еЦ = 0.5;
   private static final double е4 = 0.5;
   private static final double ея = 0.5;
   private static final String е5 = new String(" использовал ");
   private static final double еэ = 0.7;
   private static final double е2 = 0.3;
   private static final double е6 = 0.35;
   private static final double е8 = 0.35;
   private static final long ею = 2000000000L;
   private static final String ем = new String(" использовал ");
   private static final int еь = 16777215;
   private static final long еи = 2000000000L;

   private void зТ() {
      this.З.clear();

      for (AbstractClientPlayer var2 : MC.level.players()) {
         if (var2.isAlive() && !var2.isRemoved()) {
            this.З.add(var2.getId());
            this.ЗГ.computeIfAbsent(var2.getId(), var1 -> new UseTrackerModule.UseState()).х(var2, var2 == MC.player);
         }
      }

      this.ЗГ.keySet().removeIf(var1 -> !this.З.contains(var1));
   }

   public UseTrackerModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.trackPoppedTotemsSetting = new BooleanSetting(ео, true);
      this.З = new IntOpenHashSet();
      this.Зр = new HashMap<>();
      this.ЗГ = new HashMap<>();
      this.playerTickEventListener = var1 -> this.зФ();
      this.packetReceiveEventListener = this::ц;
      this.addSettings(new Setting[]{this.trackPoppedTotemsSetting});
   }

   @Override
   public void onDisable() {
      this.з8();
      super.onDisable();
   }

   private ItemStack ь(Player var1) {
      ItemStack var2 = var1.getMainHandItem();
      if (п(var2)) {
         return var2;
      } else {
         UseTrackerModule.UseRecord var3 = this.Зр.get(var1.getId());
         return var3 != null && System.nanoTime() - var3.timeNs <= 2000000000L ? var3.stack : ItemStack.EMPTY;
      }
   }

   private void ю(Packet<?> var1) {
      if (this.isEnabled() && MC.level != null) {
         if (var1 instanceof ClientboundBundlePacket var2) {
            for (Packet var5 : var2.subPackets()) {
               this.ю(var5);
            }
         } else if (var1 instanceof ClientboundLevelEventPacket var3) {
            this.ь(var3);
         }
      }
   }

   private void зФ() {
      if (MC.player != null && MC.level != null) {
         if (this.Ъ != MC.level) {
            this.з8();
            this.Ъ = MC.level;
         }

         this.зТ();
         this.зЮ();
      } else {
         this.з8();
      }
   }

   private void з8() {
      this.З.clear();
      this.Зр.clear();
      this.ЗГ.clear();
      this.Ъ = null;
   }

   private void ц(PacketReceiveEvent var1) {
      Packet var2 = var1.getPacket();
      if (this.trackPoppedTotemsSetting.getValue() && var1.getPacket() instanceof ClientboundEntityEventPacket var3) {
         Entity var9 = var3.getEntity(MC.level);
         if (var9 != null && var9 != MC.player && var9 instanceof LivingEntity var5 && var3.getEventId() == 35) {
            ItemStack var6 = var5.getMainHandItem().getItem() == Items.TOTEM_OF_UNDYING
               ? var5.getMainHandItem()
               : (var5.getOffhandItem().getItem() == Items.TOTEM_OF_UNDYING ? var5.getOffhandItem() : null);
            if (var6 != null) {
               MutableComponent var7 = Component.literal(еЪ)
                  .copy()
                  .setStyle(Style.EMPTY.withColor(var6.isEnchanted() ? ColorUtils.opaqueRgb(100, 255, 100) : ColorUtils.opaqueRgb(255, 100, 100)));
               MutableComponent var8 = ClientDisplayInfo.getDisplayName(var5)
                  .copy()
                  .append(Component.literal(ей).setStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)))
                  .append(var6.getStyledHoverName())
                  .append(Component.literal(еЯ).setStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)))
                  .append(var7);
               ChatMessages.show(var8);
               NotificationOverlay.З(var8, var6, ColorUtils.animatedAccent(0));
            }
         }
      }

      this.ю(var2);
   }

   private static String х(ItemStack var0) {
      PotionContents var1 = (PotionContents)var0.get(DataComponents.POTION_CONTENTS);
      return var1 == null ? null : var0.getHoverName().getString();
   }

   private static MutableComponent method_41d__MutableComponent_19lzw9(String var0) {
      return Component.literal(var0).setStyle(Style.EMPTY.withColor(ColorUtils.animatedAccent(0) & 16777215));
   }

   private void ь(ClientboundLevelEventPacket var1) {
      int var2 = var1.getType();
      if (var2 == 2002 || var2 == 2007) {
         BlockPos var3 = var1.getPos();
         Player var4 = this.ь((double)var3.getX() + 0.5, (double)var3.getY() + 0.5, (double)var3.getZ() + 0.5);
         if (var4 != null) {
            ItemStack var5 = this.ь(var4);
            if (!var5.isEmpty()) {
               MutableComponent var6 = ClientDisplayInfo.getDisplayName(var4)
                  .copy()
                  .append(Component.literal(е5).setStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)))
                  .append(var5.getStyledHoverName());
               ChatMessages.show(var6);
               NotificationOverlay.З(var6, var5, ColorUtils.animatedAccent(0));
            }
         }
      }
   }

   private Player ь(double var1, double var3, double var5) {
      AbstractClientPlayer var7 = null;
      double var8 = 0.7;

      for (AbstractClientPlayer var11 : MC.level.players()) {
         Vec3 var12 = var11.getViewVector(1.0F);
         Vec3 var13 = var11.getEyePosition().add(var12.scale(0.3)).add(-var12.x * 0.35, 0.0, var12.z * 0.35);
         double var14 = var13.distanceToSqr(var1, var3, var5);
         if (!(var14 >= var8)) {
            var8 = var14;
            var7 = var11;
         }
      }

      return var7;
   }

   private void зЮ() {
      long var1 = System.nanoTime();
      this.З.clear();

      for (AbstractClientPlayer var4 : MC.level.players()) {
         this.З.add(var4.getId());
         ItemStack var5 = var4.getMainHandItem();
         if (п(var5)) {
            this.Зр.put(var4.getId(), new UseTrackerModule.UseRecord(var5.copy(), var1));
         }
      }

      this.Зр.entrySet().removeIf(var3 -> !this.З.contains(var3.getKey()) || var1 - var3.getValue().timeNs > 2000000000L);
   }

   private static boolean п(ItemStack var0) {
      return var0 != null && (var0.is(Items.SPLASH_POTION) || var0.is(Items.LINGERING_POTION));
   }

   private void ь(Player var1, boolean var2, ItemStack var3, ItemUseAnimation var4) {
      if (var4 == ItemUseAnimation.EAT || var4 == ItemUseAnimation.DRINK) {
         MutableComponent var5 = ClientDisplayInfo.getDisplayName(var1)
            .copy()
            .append(Component.literal(ем).setStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)))
            .append(var3.getStyledHoverName());
         ChatMessages.show(var5);
         NotificationOverlay.З(var5, var3, ColorUtils.animatedAccent(0));
      }
   }

   private static record UseRecord(ItemStack stack, long timeNs) {
   }

   private final class UseState {
      private int Н4;
      private int Ня;
      private ItemStack х;

      private UseState() {
         Objects.requireNonNull(UseTrackerModule.this);
         super();
         this.х = ItemStack.EMPTY;
      }

      private void ЕЧ() {
         this.Н4 = 0;
         this.Ня = 0;
         this.х = ItemStack.EMPTY;
      }

      private void х(Player var1, boolean var2) {
         if (var1.isUsingItem()) {
            ItemStack var3 = var1.getUseItem();
            ItemUseAnimation var4 = var3.getUseAnimation();
            if (var4 != ItemUseAnimation.EAT && var4 != ItemUseAnimation.DRINK) {
               this.ЕЧ();
            } else {
               int var5 = var1.getTicksUsingItem();
               if (this.х.isEmpty() || var5 < this.Н4 || !ItemStack.isSameItemSameComponents(this.х, var3)) {
                  this.х = var3.copyWithCount(1);
               }

               this.Н4 = var5;
               this.Ня = this.х.getUseDuration(var1);
            }
         } else {
            if (this.Н4 > 0 && this.Ня > 0 && this.Н4 >= this.Ня - 1 && !this.х.isEmpty()) {
               UseTrackerModule.this.ь(var1, var2, this.х, this.х.getUseAnimation());
            }

            this.ЕЧ();
         }
      }
   }
}
