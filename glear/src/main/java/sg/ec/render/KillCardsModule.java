package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.textures.FilterMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class KillCardsModule extends Module {
   private static final String MODULE_NAME = new String("KillCards");
   private static final String MODULE_DESCRIPTION = new String("Карточки последних убийств в стиле CS2");
   private static final String Ну6 = new String("Работать на мобов");
   private static final String Ну8 = new String("Свечение");
   private static final String Ных = new String("hud/killcards/logo");
   private static final int 必l = 5;
   private static final long НК = 0L;
   private static final long Н弟 = 0L;
   private static final float 必и = 0.0F;
   private static final float 必е = 0.0F;
   private static final float 必М = 0.0F;
   private static final float 必ч = 0.0F;
   private final BooleanSetting affectMobsSetting = new BooleanSetting(Ну6, false);
   private final BooleanSetting glowSetting = new BooleanSetting(Ну8, true);
   private final List<KillCardsModule.KillCard> Ея = new ArrayList<>();
   private final List<KillCardsModule.CardAnimation> Е5 = new ArrayList<>();
   private final TimedAnimation timedAnimation = new TimedAnimation(0.0F, 12.0F, DoubleEasings.CUBIC_OUT);
   private final EventListener<AttackEntityEvent> attackEntityEventListener = this::о;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener = this::О;
   private final EventListener<PlayerTickEvent> playerTickEventListener = this::аИ;
   private final EventListener<HudRenderEvent> hudRenderEventListener = this::Щ;
   private static final String Ны必 = new String("hud/killcards/skull");
   private static final String НыП = new String("hud/killcards/glow");
   private static final String Ныф = new String("hud/killcards/beam");
   private static final Identifier field_38 = ResourceIdentifiers.image(Ных);
   private static final float Ную = 12.0F;
   private static final long Нум = 300L;
   private static final float Нуь = 0.26F;
   private static final float Нуи = 640.0F;
   private static final float Нуе = 420.0F;
   private static final float НуМ = 18.0F;
   private static final float Нуч = 176.0F;
   private static final float Нуп = 0.5F;
   private static final float НуЫ = 52.0F;
   private static final float Ну诶 = 0.01F;
   private static final float НуБ = 0.01F;
   private static final float Ну西 = 255.0F;
   private static final float НуК = 48.0F;
   private static final float Ну弟 = 0.5F;
   private static final float НуО = 176.0F;
   private static final float НуВ = 8.0F;
   private static final float НуЬ = 0.5F;
   private static final float НуУ = 0.5F;
   private static final float Нуб = 50.0F;
   private static final float НуС = 10.0F;
   private static final float Нуд = 0.02F;
   private static final float НуИ = 0.55F;
   private static final float Ну9 = 0.5F;
   private static final float Нук = 48.0F;
   private static final float Ну3 = 14.0F;
   private static final float Ну衣 = 0.5F;
   private static final float НуХ = 0.52F;
   private static final float Ну1 = 0.5F;
   private static final float Нун = 14.0F;
   private static final float Ну_ = 5.0F;
   private static final float Ну0 = 64.0F;
   private static final float Нуу = 18.0F;
   private static final float НуI = 0.5F;
   private static final float Нуы = 0.72F;
   private static final float Нуш = 0.45F;
   private static final float Нуц = 0.58F;
   private static final float НIЕ = 1.12F;
   private static final float НIЗ = 0.22F;
   private static final float НIН = 0.5F;
   private static final float НIЩ = 0.5F;
   private static final float НIа = 0.38F;
   private static final float НIс = 0.5F;
   private static final float НIх = 0.55F;
   private static final float НI必 = 1.15F;
   private static final float НIП = 1.45F;
   private static final float НIф = 0.5F;
   private static final float НIл = 0.82F;
   private static final float НIД = 0.02F;
   private static final float НIШ = 86.0F;
   private static final float НIР = 28.0F;
   private static final float НIз = 0.5F;
   private static final float НIр = 0.5F;
   private static final float НIГ = 1.2F;
   private static final float НIт = 3.8F;
   private static final float НIА = 1.6F;
   private static final float НIг = 0.42F;
   private static final float НIЖ = 32.0F;
   private static final float НIЭ = 50.0F;
   private static final float НIЙ = 10.0F;
   private static final long НIФ = 300000L;
   private static final float НIЮ = 0.86F;
   private static final float НIъ = 0.14F;
   private static final float НIЛ = 1.06F;
   private static final float НIO = 0.5F;
   private static final float НIТ = 2.2F;
   private static final float НIЧ = 2.6F;
   private static final float НIв = 16.0F;
   private static final float НIж = 0.5F;
   private static final float НIщ = 0.4F;
   private static final float НI7 = 0.01F;
   private static final float НIl = 3.4F;
   private static final float НIо = 205.0F;
   private static final float НIЪ = 1.15F;
   private static final float НIй = 0.7F;
   private static final float НIЯ = 0.4F;
   private static final float НIЦ = 3.4F;
   private static final float НI4 = 0.84F;
   private static final float НIя = 0.16F;
   private static final float НI5 = 0.05F;
   private static final float НIэ = 1.4F;
   private static final float НI2 = 1.4F;
   private static final float НI6 = 2.8F;
   private static final float НI8 = 2.8F;
   private static final float НIю = 2.4F;
   private static final float НIм = 0.12F;
   private static final float НIь = 7.2F;
   private static final float НIи = 0.92F;
   private static final float НIе = 2.6F;
   private static final float НIМ = 2.8F;
   private static final float НIч = 2.6F;
   private static final float НIп = 2.8F;
   private static final float НIЫ = 18.5F;
   private static final float НI诶 = 0.5F;
   private static final float НIБ = 0.5F;
   private static final float НI西 = 0.4F;
   private static final float НIК = 0.7F;
   private static final float НI弟 = 0.7F;
   private static final float НIО = 140.0F;
   private static final float НIВ = 0.5F;
   private static final float НIЬ = 236.0F;
   private static final float НIУ = 0.58F;
   private static final float НIб = 0.5F;
   private static final float НIС = 0.02F;
   private static final float НIд = 0.5F;
   private static final float НIИ = 0.03F;
   private static final float НI9 = 0.18F;
   private static final float НIк = 1.15F;
   private static final float НI3 = 0.04F;
   private static final float НI衣 = 0.5F;
   private static final float НIХ = 1.5F;
   private static final float НI1 = 1.5F;
   private static final float НIн = 3.0F;
   private static final float НI_ = 3.0F;
   private static final float НI0 = 0.95F;
   private static final float НIу = 3.0F;
   private static final float НII = 0.5F;
   private static final float НIы = 0.16F;
   private static final long НIш = 480L;
   private static final long НIц = 50L;
   private static final float НыЕ = 50.0F;
   private static final long НыЗ = 50L;
   private static final float НыН = 430.0F;
   private static final int НыЩ = -16777216;
   private static final long Ныа = 300000L;
   private static final float Ныс = 0.02F;
   private static final Identifier ю = ResourceIdentifiers.image(Ны必);
   private static final Identifier м = ResourceIdentifiers.image(НыП);
   private static final Identifier ь = ResourceIdentifiers.image(Ныф);
   private static final Vector4f 必 = new Vector4f(0.0F, 0.0F, 1.0F, 1.0F);

   private boolean щ(LivingEntity var1) {
      KillCardsModule.KillCard var2 = this.Р(var1);
      return var2 != null && var2.ФЯ() && var2.Зз;
   }

   private void о0() {
      KillCardsHud var1 = this.method_420__KillCardsHud_rup78a();
      if (var1 != null) {
         var1.п(0.0F);
         var1.О(0.0F);
      }
   }

   private void н(LivingEntity var1, boolean var2) {
      if (this.о(var1)) {
         for (KillCardsModule.KillCard var4 : this.Ея) {
            if (var4.а.getId() == var1.getId()) {
               var4.西(var1);
               if (var2) {
                  var4.弟И();
               }

               return;
            }
         }

         if (var2) {
            KillCardsModule.KillCard var5 = new KillCardsModule.KillCard(var1);
            var5.弟И();
            this.Ея.add(var5);
         }
      }
   }

   private void о(AttackEntityEvent var1) {
      if (this.isEnabled()
         && var1.getStage() == AttackEntityEvent.Stage.POST
         && var1.getPlayer() == MC.player
         && var1.getTarget() instanceof LivingEntity var2
         && var2.isAlive()) {
         this.н(var2, true);
      }
   }

   private void method_35(LivingEntity var1) {
      if (this.о(var1)) {
         KillCardsModule.KillCard var2 = this.Р(var1);
         if (var2 != null && var2.ФЯ() && var2.Зз && !var2.Зр) {
            var2.Зр = true;
            KillCardsModule.CardAnimation var3 = new KillCardsModule.CardAnimation();
            var3.Н.reset(0.0F);
            this.Е5.add(var3);

            while (this.Е5.size() > 5) {
               this.Е5.remove(0);
            }
         }
      }
   }

   private void Р(float var1, float var2, float var3, float var4, float var5, int var6, float var7, boolean var8, float var9) {
      float var10 = var1 + (var2 - var3) * 0.5F;
      float var11 = var4 - 0.55F * var5;
      float var12 = Math.max(1.15F, 1.45F * var5);
      float var13 = var3 * 0.5F;
      int var14 = ColorUtils.withOpacity(var6, 0.0F);
      int var15 = ColorUtils.withOpacity(var6, (var8 ? 1.0F : 0.82F) * var7);
      GuiRenderContext.drawRoundedRect(var10, var11, var13, var12, 0.0F, new Vector4i(var14, var14, var15, var15));
      GuiRenderContext.drawRoundedRect(var10 + var13, var11, var13, var12, 0.0F, new Vector4i(var15, var15, var14, var14));
      if (var8 && var9 > 0.02F) {
         float var16 = (86.0F + 28.0F * var9) * var5;
         float var17 = var1 + var2 * 0.5F;
         GuiRenderContext.drawRoundedRect(
            var17 - var16 * 0.5F, var11 - 1.2F * var5, var16, 3.8F * var5, 1.6F * var5, ColorUtils.withOpacity(var6, 0.42F * var9 * var7)
         );
      }
   }

   private KillCardsModule.KillCard Р(LivingEntity var1) {
      if (var1 == null) {
         return null;
      } else {
         for (KillCardsModule.KillCard var3 : this.Ея) {
            if (var3.а.getId() == var1.getId()) {
               return var3;
            }
         }

         return null;
      }
   }

   private void Щ(HudRenderEvent var1) {
      if (MC.player != null && MC.getWindow() != null) {
         this.оO();
         KillCardsHud var2 = this.method_420__KillCardsHud_rup78a();
         float var3 = var2 == null ? 1.0F : var2.getScaleSetting().getValue();
         float var4 = (float)MC.getWindow().getScreenWidth();
         float var5 = (float)MC.getWindow().getScreenHeight();
         if (!(var4 <= 0.0F) && !(var5 <= 0.0F)) {
            float var6 = Math.min(var4 * 0.26F, 640.0F * var3);
            var6 = Math.max(var6, 420.0F * var3);
            float var7 = var6 + 18.0F * var3;
            float var8 = 176.0F * var3;
            float var9 = Math.min(1.0F, Math.min(var4 / var7, var5 / var8));
            var3 *= var9;
            var6 *= var9;
            var7 *= var9;
            var8 *= var9;
            boolean var10 = MC.gui.screen() instanceof ChatScreen;
            boolean var11 = var10 && this.Е5.isEmpty();
            boolean var12 = !this.Е5.isEmpty() || var11;
            this.timedAnimation.update(var12 ? 1.0F : 0.0F);
            float var13 = this.timedAnimation.getValue();
            float var14 = (var4 - var7) * 0.5F;
            float var15 = var5 - var8 - 52.0F * var3;
            float var16 = var2 != null && var2.СЯ() ? var2.method_435__float() : var14;
            float var17 = var2 != null && var2.СЯ() ? var2.method_41c__float() : var15;
            if (var2 != null) {
               if (var13 > 0.01F) {
                  var2.method_36(var14, var15, var7, var8);
                  var16 = var2.method_435__float();
                  var17 = var2.method_41c__float();
               } else {
                  var2.п(0.0F);
                  var2.О(0.0F);
               }
            }

            if (!(var13 < 0.01F)) {
               GuiRenderContext.setMatrix(new Matrix4f());
               GuiRenderContext.setOpacity(255.0F * var13);

               try {
                  int var18 = var11 ? 2 : this.Е5.size();
                  this.Р(var16, var17, var7, var3, var6, var18, var11, var13);
               } finally {
                  GuiRenderContext.resetOpacity();
                  GuiRenderContext.setMatrix(new Matrix4f());
               }
            }
         }
      } else {
         this.о0();
      }
   }

   private KillCardsHud method_420__KillCardsHud_rup78a() {
      try {
         return DimasikClient.getInstance() != null && DimasikClient.getInstance().getManagers() != null
            ? DimasikClient.getInstance().getManagers().getHudLayout().method_439__KillCardsHud_rup78a()
            : null;
      } catch (Throwable var2) {
         return null;
      }
   }

   private float АР() {
      if (this.Е5.isEmpty()) {
         return 0.0F;
      } else {
         long var1 = System.currentTimeMillis() - this.Е5.get(this.Е5.size() - 1).л;
         if (var1 < 0L || var1 > 480L) {
            return 0.0F;
         } else if (var1 < 50L) {
            return (float)var1 / 50.0F;
         } else {
            float var3 = 1.0F - (float)(var1 - 50L) / 430.0F;
            return var3 * var3;
         }
      }
   }

   private int аl() {
      return ColorUtils.animatedAccent(0) | 0xFF000000;
   }

   private boolean 诶(LivingEntity var1) {
      if (var1 instanceof Player var2) {
         try {
            AntiBotModule var3 = DimasikClient.getInstance().getManagers().getModules().getAntiBot();
            return var3 != null && var3.isEnabled() && var3.Е2.contains(var2);
         } catch (Throwable var41) {
            return false;
         }
      } else {
         return false;
      }
   }

   private void Р(float var1, float var2, float var3, int var4, boolean var5, int var6, float var7, boolean var8, float var9) {
      if (var4 > 0) {
         float var10 = 32.0F * var3;
         float var11 = 50.0F * var3;
         float var12 = var2 - var11 + 10.0F * var3;

         for (int var13 = 0; var13 < var4; var13++) {
            float var14 = 1.0F;
            float var15 = var7;
            if (!var5 && var13 < this.Е5.size()) {
               KillCardsModule.CardAnimation var16 = this.Е5.get(var13);
               var16.Н.update(1.0F);
               boolean var17 = System.currentTimeMillis() - var16.л >= 300000L;
               var16.Щ.update(var17 ? 0.0F : 1.0F);
               var14 = var16.Н.getValue();
               var15 = var7 * var16.Щ.getValue();
            }

            boolean var27 = var13 == var4 - 1;
            float var28 = Math.max(0.0F, var14);
            float var18 = 0.86F + 0.14F * Math.min(var28, 1.06F);
            int var19 = var4 - 1 - var13;
            float var20 = var4 == 1 ? 0.0F : ((float)var13 / (float)(var4 - 1) - 0.5F) * 2.0F;
            float var21 = var10 * var18;
            float var22 = var11 * var18;
            float var23 = var20 * 2.2F * var3;
            float var24 = (float)(-var19) * 2.6F * var3 + (1.0F - Math.min(var28, 1.0F)) * 16.0F * var3;
            float var25 = var1 - var21 * 0.5F + var23;
            float var26 = var12 + (var11 - var22) + var24;
            this.Р(var25, var26, var21, var22, var13 + 1, var27, var6, var15 * Math.min(1.0F, 0.4F + var28), var8, var3, var27 ? var9 : 0.0F);
         }
      }
   }

   private void Р(float var1, float var2, float var3, float var4, int var5, boolean var6, int var7, float var8, boolean var9, float var10, float var11) {
      if (!(var8 < 0.01F)) {
         GuiRenderContext.drawRoundedRect(var1, var2, var3, var4, 3.4F * var10, ColorUtils.packArgb(8, 10, 14, (double)((int)(205.0F * var8))));
         float var12 = Math.max(1.0F, (1.15F + 0.7F * var11) * var10);
         int var13 = ColorUtils.lerpRgbaVector(var7, ColorUtils.opaqueRgb(255, 255, 255), 0.4F * var11);
         GuiRenderContext.drawOutline(var1, var2, var3, var4, var12, 3.4F * var10, ColorUtils.withOpacity(var13, (0.84F + 0.16F * var11) * var8));
         if (var9 && var11 > 0.05F) {
            GuiRenderContext.drawRoundedRect(
               var1 + 1.4F * var10,
               var2 + 1.4F * var10,
               var3 - 2.8F * var10,
               var4 - 2.8F * var10,
               2.4F * var10,
               ColorUtils.withOpacity(var7, 0.12F * var11 * var8)
            );
         }

         float var14 = 7.2F * var10;
         int var15 = ColorUtils.withOpacity(var7, 0.92F * var8);
         GuiRenderContext.drawTexture(var1 + 2.6F * var10, var2 + 2.8F * var10, var14, var14, 0.0F, 必, var15, ю, FilterMode.LINEAR);
         GuiRenderContext.drawTexture(
            var1 + var3 - var14 - 2.6F * var10, var2 + var4 - var14 - 2.8F * var10, var14, var14, 0.0F, 必, var15, ю, FilterMode.LINEAR
         );
         if (var6) {
            String var16 = String.valueOf(var5);
            int var17 = Math.max(13, Math.round(18.5F * var10));
            float var18 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var16, var17);
            float var19 = var1 + (var3 - var18) * 0.5F;
            float var20 = var2 + (var4 - (float)var17) * 0.5F - 0.4F * var10;
            GuiRenderContext.drawText(
               SdfFonts.medium(), var16, var19 + 0.7F * var10, var20 + 0.7F * var10, var17, ColorUtils.packArgb(0, 0, 0, (double)((int)(140.0F * var8)))
            );
            GuiRenderContext.drawText(SdfFonts.medium(), var16, var19, var20, var17, ColorUtils.withOpacity(var7, var8));
         }
      }
   }

   public KillCardsModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.addSettings(new Setting[]{this.affectMobsSetting, this.glowSetting});
   }

   private boolean о(LivingEntity var1) {
      if (var1 == null || var1 == MC.player || var1 instanceof ArmorStand) {
         return false;
      } else if (this.诶(var1)) {
         return false;
      } else {
         return var1 instanceof Player ? true : this.affectMobsSetting.getValue();
      }
   }

   private void аИ(PlayerTickEvent var1) {
      if (MC.level != null && MC.player != null) {
         try {
            AttackAuraModule var2 = DimasikClient.getInstance().getManagers().getModules().getAttackAura();
            if (var2 != null && var2.isEnabled()) {
               LivingEntity var9 = var2.method_420__LivingEntity_2zo57r();
               if (var9 instanceof LivingEntity && var9.isAlive()) {
                  this.н(var9, true);
               }
            }
         } catch (Throwable var6) {
         }

         Iterator var7 = this.Ея.iterator();

         while (var7.hasNext()) {
            KillCardsModule.KillCard var8 = (KillCardsModule.KillCard)var7.next();
            if (!var8.ФЯ()) {
               var7.remove();
            } else {
               LivingEntity var9 = var8.а;
               boolean var5 = MC.level.getEntity(var9.getId()) == null;
               if ((var9.getHealth() <= 0.0F || !var9.isAlive() || var5) && var8.Зз && !var8.Зр) {
                  this.method_35(var9);
                  var8.о(300L);
               }
            }
         }

         this.Ея.removeIf(var0 -> !var0.ФЯ());
         this.оO();
      } else {
         this.Ея.clear();
         this.Е5.clear();
      }
   }

   private void О(PacketReceiveEvent var1) {
      if (this.isEnabled()
         && MC.level != null
         && var1.getPacket() instanceof ClientboundEntityEventPacket var2
         && var2.getEntity(MC.level) instanceof LivingEntity var4
         && this.о(var4)
         && this.щ(var4)
         && var2.getEventId() == 3) {
         MC.execute(() -> this.method_35(var4));
      }
   }

   private void Р(float var1, float var2, float var3, int var4, float var5) {
      GuiRenderContext.drawRoundedRect(var1, var2, var3, var3, var3 * 0.5F, ColorUtils.packArgb(10, 12, 16, (double)((int)(236.0F * var5))));
      float var6 = var3 * 0.58F;
      float var7 = var1 + (var3 - var6) * 0.5F - var3 * 0.02F;
      float var8 = var2 + (var3 - var6) * 0.5F - var3 * 0.03F;
      GuiRenderContext.drawTexture(var7, var8, var6, var6, 0.0F, 必, ColorUtils.withOpacity(var4, var5), field_38, FilterMode.LINEAR);
      int var9 = ColorUtils.lerpRgbaVector(var4, ColorUtils.opaqueRgb(255, 255, 255), 0.18F);
      GuiRenderContext.drawOutline(var1, var2, var3, var3, Math.max(1.15F, var3 * 0.04F), var3 * 0.5F, ColorUtils.withOpacity(var9, var5));
      GuiRenderContext.drawOutline(
         var1 + 1.5F,
         var2 + 1.5F,
         var3 - 3.0F,
         var3 - 3.0F,
         0.95F,
         (var3 - 3.0F) * 0.5F,
         ColorUtils.withOpacity(ColorUtils.opaqueRgb(255, 255, 255), 0.16F * var5)
      );
   }

   @Override
   public void onDisable() {
      this.Ея.clear();
      this.о0();
   }

   private void Р(float var1, float var2, float var3, float var4, float var5, int var6, boolean var7, float var8) {
      int var9 = this.аl();
      boolean var10 = this.glowSetting.getValue();
      float var11 = var7 ? 0.0F : this.АР();
      float var12 = 48.0F * var4;
      float var13 = var1 + (var3 - var12) * 0.5F;
      float var14 = var2 + 176.0F * var4 - var12 - 8.0F * var4;
      float var15 = var13 + var12 * 0.5F;
      float var16 = var14 + var12 * 0.5F;
      float var17 = 50.0F * var4;
      float var18 = var14 - var17 + 10.0F * var4;
      if (var10 && var11 > 0.02F) {
         this.Р(var15, var18, var17, var16, var12, var4, var9, var8, var11);
      }

      this.Р(var1, var3, var5, var16, var4, var9, var8, var10, var11);
      this.Р(var15, var14, var4, var6, var7, var9, var8, var10, var11);
      this.Р(var13, var14, var12, var9, var8);
   }

   private void Р(float var1, float var2, float var3, float var4, float var5, float var6, int var7, float var8, float var9) {
      float var10 = var8 * var9;
      int var11 = ColorUtils.lerpRgbaVector(var7, ColorUtils.opaqueRgb(255, 255, 255), 0.55F);
      float var12 = var2 + var3 * 0.5F;
      float var13 = (48.0F + 14.0F * var9) * var6;
      GuiRenderContext.drawTexture(
         var1 - var13 * 0.5F, var12 - var13 * 0.52F, var13, var13, 0.0F, 必, ColorUtils.withOpacity(var7, 0.5F * var10), м, FilterMode.LINEAR
      );
      float var14 = (14.0F + 5.0F * var9) * var6;
      float var15 = (64.0F + 18.0F * var9) * var6;
      GuiRenderContext.drawTexture(
         var1 - var14 * 0.5F, var12 - var15 * 0.72F, var14, var15, var14 * 0.45F, 必, ColorUtils.withOpacity(var11, 0.58F * var10), ь, FilterMode.LINEAR
      );
      float var16 = var5 * (1.12F + 0.22F * var9);
      GuiRenderContext.drawTexture(
         var1 - var16 * 0.5F, var4 - var16 * 0.5F, var16, var16, 0.0F, 必, ColorUtils.withOpacity(var7, 0.38F * var10), м, FilterMode.LINEAR
      );
   }

   private void оO() {
      long var1 = System.currentTimeMillis();
      this.Е5.removeIf(var2 -> {
         if (var1 - var2.л < 300000L) {
            return false;
         } else {
            var2.Щ.update(0.0F);
            return var2.Щ.getValue() < 0.02F;
         }
      });

      while (this.Е5.size() > 5) {
         this.Е5.remove(0);
      }
   }

   private static final class CardAnimation {
      private final long л = System.currentTimeMillis();
      private final TimedAnimation Н = new TimedAnimation(0.0F, 6.0F, DoubleEasings.BACK_OUT);
      private final TimedAnimation Щ = new TimedAnimation(1.0F, 10.0F, DoubleEasings.CUBIC_IN);
      private static final float Зжь = 6.0F;
      private static final float Зжи = 10.0F;
   }

   private static final class KillCard {
      private LivingEntity а;
      private long Е4;
      private long Ея = 3500L;
      private boolean Зз;
      private boolean Зр;
      private static final long аФМ = 3500L;
      private static final long аФч = 3500L;

      private KillCard(LivingEntity var1) {
         this.西(var1);
      }

      private void 西(LivingEntity var1) {
         this.а = var1;
         this.Е4 = System.currentTimeMillis();
         this.Ея = 3500L;
         if (var1.getHealth() > 0.0F) {
            this.Зр = false;
         }
      }

      private void о(long var1) {
         this.Ея = var1;
         this.Е4 = System.currentTimeMillis();
      }

      private boolean ФЯ() {
         return this.а != null && System.currentTimeMillis() - this.Е4 < this.Ея;
      }

      private void 弟И() {
         this.Зз = true;
         this.Е4 = System.currentTimeMillis();
      }
   }
}
