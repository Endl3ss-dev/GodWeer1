package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.Camera;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.util.Mth;
import net.minecraft.util.StringUtil;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class GroundLootModule extends Module {
   private static final long 必Х = 8000L;
   private final MultiToggleSetting itemsSetting;
   private final SliderSetting radiusSetting;
   private final BooleanSetting notificationSetting;
   private final Map<Integer, Long> Нц;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private static final String MODULE_NAME = new String("GroundLoot");
   private static final String MODULE_DESCRIPTION = new String("Подсветка и тост, если рядом на земле донат, осколки, элитры, тотем или голова");
   private static final String хРъ = new String("Предметы");
   private static final String хРЛ = new String("Донат");
   private static final String хРO = new String("Осколки");
   private static final String хРТ = new String("Элитры");
   private static final String хРЧ = new String("Тотем");
   private static final String хРв = new String("Голова");
   private static final String хРж = new String("Радиус");
   private static final float хРщ = 24.0F;
   private static final float хР7 = 8.0F;
   private static final float хРl = 48.0F;
   private static final String хРо = new String("Уведомление");
   private static final long хРЪ = 8000L;
   private static final double хРй = 150.0;
   private static final double хРЯ = 70.0;
   private static final double хРЦ = 255.0;
   private static final double хР4 = 0.18;
   private static final double хРя = 220.0;
   private static final String хР5 = new String("Донат");
   private static final String хРэ = new String("донат");
   private static final String хР2 = new String("Осколки");
   private static final String хР6 = new String("осколок");
   private static final String хР8 = new String("Тотем");
   private static final String хРю = new String("тотем");
   private static final String хРм = new String("Элитры");
   private static final String хРь = new String("элитры");
   private static final String хРи = new String("Голова");
   private static final String хРе = new String("голова");
   private static final String хРМ = new String("лут");
   private static final String хРч = new String("осколок");

   private String Й(ItemStack var1) {
      if (var1 != null && !var1.isEmpty()) {
         Item var2 = var1.getItem();
         if (this.itemsSetting.isSelected(хР5) && CustomNamedItemDetector.isCustomNamed(var1)) {
            return хРэ;
         } else if (this.itemsSetting.isSelected(хР2) && ЛТ(var1)) {
            return хР6;
         } else if (this.itemsSetting.isSelected(хР8) && ЛХ(var1)) {
            return хРю;
         } else if (this.itemsSetting.isSelected(хРм) && var2 == Items.ELYTRA) {
            return хРь;
         } else {
            return this.itemsSetting.isSelected(хРи) && Я(var2) ? хРе : null;
         }
      } else {
         return null;
      }
   }

   private static boolean Я(Item var0) {
      return var0 == Items.PLAYER_HEAD
         || var0 == Items.ZOMBIE_HEAD
         || var0 == Items.CREEPER_HEAD
         || var0 == Items.SKELETON_SKULL
         || var0 == Items.WITHER_SKELETON_SKULL
         || var0 == Items.DRAGON_HEAD
         || var0 == Items.PIGLIN_HEAD;
   }

   private static boolean ЛТ(ItemStack var0) {
      String var1 = StringUtil.stripColor(var0.getHoverName().getString()).trim();
      String var2 = var1.toLowerCase(Locale.ROOT).replace('ё', 'е');
      if (!var2.contains(хРч)) {
         return false;
      } else {
         String var3 = StringUtil.stripColor(Component.translatable(var0.getItem().getDescriptionId()).getString()).trim();
         return !var1.equalsIgnoreCase(var3);
      }
   }

   private void ча(PlayerTickEvent var1) {
      if (MC.player != null && MC.level != null) {
         long var2 = System.currentTimeMillis();
         double var4 = (double)this.radiusSetting.getValue().floatValue();

         for (ItemEntity var7 : MC.level.getEntitiesOfClass(ItemEntity.class, MC.player.getBoundingBox().inflate(var4), this::Ъ)) {
            if (this.notificationSetting.getValue()) {
               Long var8 = this.Нц.get(var7.getId());
               if (var8 == null || var2 - var8 >= 8000L) {
                  this.Нц.put(var7.getId(), var2);
                  ItemStack var9 = var7.getItem();
                  String var10 = this.O(var9);
                  NotificationOverlay.З("", Component.literal("Рядом на земле: " + var10), "", -1, var9.copy());
               }
            }
         }

         Iterator var11 = this.Нц.entrySet().iterator();

         while (var11.hasNext()) {
            int var12 = (Integer)((Entry)var11.next()).getKey();
            if (MC.level.getEntity(var12) == null) {
               var11.remove();
            }
         }
      } else {
         this.Нц.clear();
      }
   }

   private void ЛO(WorldRenderEvent var1) {
      if (MC.player != null && MC.level != null) {
         PoseStack var2 = var1.getPoseStack();
         Vec3 var3 = var1.getCameraPosition();
         float var4 = var1.getPartialTick();
         Camera var5 = MC.gameRenderer.mainCamera();
         Vec3 var6 = new Vec3(0.0, 0.0, 150.0).xRot((float)(-Math.toRadians((double)var5.xRot()))).yRot((float)(-Math.toRadians((double)var5.yRot())));
         VertexConsumer var7 = var1.getBuffers().getBuffer(XrayRenderTypes.LINES);
         VertexConsumer var8 = var1.getBuffers().getBuffer(XrayRenderTypes.QUADS);

         for (ItemEntity var10 : MC.level
            .getEntitiesOfClass(ItemEntity.class, MC.player.getBoundingBox().inflate((double)this.radiusSetting.getValue().floatValue()), this::Ъ)) {
            int var11 = l(var10.getItem());
            int var12 = ColorUtils.packArgb(var11 >> 16 & 0xFF, var11 >> 8 & 0xFF, var11 & 0xFF, 70.0);
            int var13 = ColorUtils.packArgb(var11 >> 16 & 0xFF, var11 >> 8 & 0xFF, var11 & 0xFF, 255.0);
            AABB var14 = var10.getBoundingBox().inflate(0.18);
            WorldGeometryRenderer.drawBox(var2, var8, var3, var14.minX, var14.minY, var14.minZ, var14.maxX, var14.maxY, var14.maxZ, var12, true);
            WorldGeometryRenderer.drawBoxOutlineWithNormals(var2, var7, var3, var14.minX, var14.minY, var14.minZ, var14.maxX, var14.maxY, var14.maxZ, var13);
            Vec3 var15 = new Vec3(
                  Mth.lerp((double)var4, var10.xo, var10.getX()),
                  Mth.lerp((double)var4, var10.yo, var10.getY()),
                  Mth.lerp((double)var4, var10.zo, var10.getZ())
               )
               .subtract(var3);
            WorldGeometryRenderer.drawLine(
               var2.last(),
               var7,
               (float)var6.x,
               (float)var6.y,
               (float)var6.z,
               (float)var15.x,
               (float)var15.y,
               (float)var15.z,
               ColorUtils.packArgb(var11 >> 16 & 0xFF, var11 >> 8 & 0xFF, var11 & 0xFF, 220.0)
            );
         }
      }
   }

   @Override
   public void onDisable() {
      this.Нц.clear();
   }

   private static int l(ItemStack var0) {
      int var1 = А(var0);
      if (var1 != 0) {
         return var1;
      } else {
         Item var2 = var0.getItem();
         if (ЛТ(var0)) {
            return ColorUtils.opaqueRgb(255, 230, 90);
         } else if (ЛХ(var0)) {
            return ColorUtils.opaqueRgb(255, 210, 70);
         } else if (var2 == Items.ELYTRA) {
            return ColorUtils.opaqueRgb(90, 210, 255);
         } else {
            return Я(var2) ? ColorUtils.opaqueRgb(255, 170, 210) : ColorUtils.opaqueRgb(255, 40, 200);
         }
      }
   }

   private static boolean ЛХ(ItemStack var0) {
      if (var0 != null && !var0.isEmpty() && var0.is(Items.TOTEM_OF_UNDYING)) {
         String var1 = StringUtil.stripColor(var0.getHoverName().getString()).trim();
         String var2 = StringUtil.stripColor(Component.translatable(Items.TOTEM_OF_UNDYING.getDescriptionId()).getString()).trim();
         return !var1.equalsIgnoreCase(var2);
      } else {
         return false;
      }
   }

   private static int А(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         AtomicInteger var1 = new AtomicInteger(0);
         var0.getHoverName().visit((var1xx, var2) -> {
            if (var1.get() == 0 && var2 != null && !var2.isBlank()) {
               TextColor var3 = var1xx.getColor();
               if (var3 == null) {
                  return Optional.empty();
               } else {
                  var1.set(var3.getValue());
                  return Optional.of(Boolean.TRUE);
               }
            } else {
               return Optional.empty();
            }
         }, Style.EMPTY);
         return var1.get();
      } else {
         return 0;
      }
   }

   private boolean Ъ(Entity var1) {
      if (var1 instanceof ItemEntity var2 && var2.isAlive() && !var2.isRemoved()) {
         return MC.player.distanceToSqr(var2) > (double)(this.radiusSetting.getValue() * this.radiusSetting.getValue())
            ? false
            : this.Й(var2.getItem()) != null;
      }

      return false;
   }

   private String O(ItemStack var1) {
      String var2 = this.Й(var1);
      if (var2 == null) {
         return хРМ;
      } else {
         String var3 = StringUtil.stripColor(var1.getHoverName().getString()).trim();
         return var3.isEmpty() ? var2 : var3;
      }
   }

   public GroundLootModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.itemsSetting = new MultiToggleSetting(
         хРъ,
         new SettingOption(хРЛ, true),
         new SettingOption(хРO, true),
         new SettingOption(хРТ, true),
         new SettingOption(хРЧ, true),
         new SettingOption(хРв, true)
      );
      this.radiusSetting = new SliderSetting(хРж, 24.0F, 8.0F, 48.0F).withStep(1.0F);
      this.notificationSetting = new BooleanSetting(хРо, true);
      this.Нц = new HashMap<>();
      this.playerTickEventListener = this::ча;
      this.worldRenderEventListener = this::ЛO;
      this.addSettings(new Setting[]{this.itemsSetting, this.radiusSetting, this.notificationSetting});
   }
}
