package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class PvpAssistHud extends HudElement implements HudInteractionHandler {
   private static final float ШЗ = 16.0F;
   private static final float ШН = 0.0F;
   private static final float ШЩ = 0.0F;
   private static final float Ша = 0.0F;
   private static final float Шс = 0.0F;
   private static final float Шх = 0.0F;
   private static final float Ш必 = 0.0F;
   private static final float ШП = 0.0F;
   private static final float Шф = 0.0F;
   private static final float Шл = 0.0F;
   private static final int Ш2 = 0;
   private static final int Ш6 = 0;
   private static final String х弟Ш = new String("PvPAssist");
   private static final long сй = 0L;
   private static final float ШД = 0.0F;
   private static final String х弟т = new String("Порог брони");
   private final SliderSetting armorThresholdSetting = new SliderSetting(х弟т, 35.0F, 5.0F, 90.0F).withStep(1.0F);
   private final SliderSetting hintIntervalSetting;
   private final TimedAnimation Ео;
   private final TimedAnimation ЕЪ;
   private final TimedAnimation Ей;
   private final ElapsedTimer Л;
   private final ElapsedTimer O;
   private final ElapsedTimer Т;
   private LivingEntity А;
   private String ф1;
   private float ШШ;
   private float ШР;
   private int Шю;
   private float Шз;
   private float Шр;
   private PvpAssistHud.StatusLine З;
   private PvpAssistHud.StatusLine Н;
   private final EventListener<HudRenderEvent> hudRenderEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private static final String х弟Э = new String("Смена подсказок");
   private static final float х弟Р = 37.0F;
   private static final float х弟з = 187.0F;
   private static final float х弟р = 100.0F;
   private static final float х弟Г = 116.0F;
   private static final String х弟в = new String("PvP помощник");
   private static final float х弟А = 35.0F;
   private static final float х弟г = 5.0F;
   private static final float х弟Ж = 90.0F;
   private static final String х弟5 = new String("Молодец! Ты ебешь ");
   private static final float х弟Й = 2.5F;
   private static final float х弟Ф = 0.5F;
   private static final float х弟Ю = 10.0F;
   private static final float х弟ъ = 0.5F;
   private static final float х弟Л = 9.0F;
   private static final float х弟O = 12.0F;
   private static final float х弟Т = 6.0F;
   private static final float х弟Ч = -1.0F;
   private static final String х弟э = new String(" Так держать!");
   private static final float х弟ж = 0.01F;
   private static final float х弟щ = 180.0F;
   private static final float х弟7 = 260.0F;
   private static final float х弟l = 132.0F;
   private static final float х弟о = 116.0F;
   private static final float х弟Ъ = 116.0F;
   private static final float х弟й = 0.05F;
   private static final float х弟Я = 255.0F;
   private static final float х弟Ц = 18.0F;
   private static final float х弟4 = 1000.0F;
   private static final float х弟я = 0.5F;
   private static final String х弟6 = new String("Отхилься у тебя мало ХП");
   private static final String х弟ю = new String("Молодец ты дал ");
   private static final float х弟2 = 0.5F;
   private static final String х弟м = new String(" Тотем");
   private static final long х弟8 = 4000L;
   private static final String х弟и = new String("Эй! Откинь перл и отхилься тебе дали тотем! У тебя их осталось (");
   private static final String х弟е = new String("У тебя скоро сломается броня, Починись!");
   private static final long х弟ь = 4000L;
   private static final String х弟М = new String("Быстрее бей его, у него сейчас хрустнет броня!");
   private static final String х弟ч = new String("Помогаю тебе доминировать в бою");
   private static final String х弟3 = new String("N");
   private static final String х弟1 = new String("N");
   private static final float х弟п = 58.0F;
   private static final float х弟Ы = 58.0F;
   private static final float х弟诶 = 84.0F;
   private static final float х弟Б = 0.999F;
   private static final float х弟西 = 0.86F;
   private static final float х弟К = 0.14F;
   private static final float х弟弟 = 0.86F;
   private static final float х弟О = 0.14F;
   private static final float х弟В = 0.01F;
   private static final float х弟Ь = 0.2F;
   private static final float х弟У = 255.0F;
   private static final float х弟б = 255.0F;
   private static final float х弟С = 1.2F;
   private static final float х弟д = 0.8F;
   private static final float х弟И = 1.8F;
   private static final float х弟9 = 6.0F;
   private static final float х弟к = 0.07F;
   private static final String х弟_ = new String("PvP помощник");
   private static final float х弟衣 = 16.0F;
   private static final float х弟Х = 24.0F;
   private static final String хОД = new String(" ");
   private static final float х弟н = 20.0F;
   private static final String хОР = new String("N");
   private static final float х弟0 = 7.0F;
   private static final float х弟у = 20.0F;
   private static final float х弟I = 42.0F;
   private static final float х弟ы = 6.0F;
   private static final float х弟ш = 58.0F;
   private static final float х弟ц = 0.999F;
   private static final float хОЕ = -16.0F;
   private static final float хОЗ = 16.0F;
   private static final float хОН = 0.01F;
   private static final float хОЩ = 18.0F;
   private static final float хОа = 44.0F;
   private static final float хОс = 255.0F;
   private static final float хОх = 18.0F;
   private static final float хО必 = 18.0F;
   private static final float хОП = 6.0F;
   private static final float хОф = 2.5F;
   private static final float хОл = 0.12F;
   private static final String хОг = new String("hud/pvpassist/win");
   private static final float хОШ = 260.0F;
   private static final String хОЖ = new String("hud/pvpassist/lose");
   private static final float хОз = 7.0F;
   private static final float хОр = 15.0F;
   private static final float хОГ = 14.0F;
   private static final float хОт = -1.0F;
   private static final float хОА = 100.0F;
   private static final Identifier field_39 = ResourceIdentifiers.image(хОг);
   private static final Identifier к = ResourceIdentifiers.image(хОЖ);
   private static final int Ш8 = ColorUtils.packArgb(255, 96, 96, 255.0);
   private static final EquipmentSlot[] 必 = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
   private static final double хОЭ = 255.0;

   private float Щ(String var1) {
      return SdfFonts.medium().getRenderer().getWidth(var1, (float)this.l8(), 0.0F);
   }

   public void п(HudRenderEvent var1) {
      if (this.method_442__HudModule_13p3z8m().getElementsSetting().isSelected(х弟в) && MC.player != null) {
         GuiRenderContext.setMatrix(new Matrix4f());
         this.Шр = 1.0F;
         this.Ю8();
         this.ЮД();
         this.Ей.update(1.0F);
         float var2 = this.Ео.getValue();
         if (!(var2 < 0.01F) && this.З != null) {
            List var3 = this.ю(this.З.text());
            float var4 = Math.clamp(Math.max(this.Г(var3), this.тС()), 180.0F * this.Шр, 260.0F * this.Шр);
            this.ЕЪ.update(132.0F * this.Шр + var4);
            float var5 = this.ЕЪ.getValue();
            float var6 = 116.0F * this.Шр;
            this.п(var5);
            this.О(var6);
            float var7 = this.method_435__float();
            float var8 = this.method_41c__float();
            float var9 = var7 + 116.0F * this.Шр;
            float var10 = this.Ей.getValue();
            float var11 = 1.0F + 0.05F * (1.0F - var2);
            this.зШ();
            GuiRenderContext.setOpacity(255.0F * var2);
            ScreenProjection.scaleAroundRect(var7, var8, var5, var6, var11);

            try {
               GuiRenderContext.drawPanel(var7, var8, var5, var6, 18.0F * this.Шр);
               this.йх(var10);
               this.з(var9, var4);
               this.ы(var9, var4, var10);
               this.诶(var5, var6, var10);
            } finally {
               ScreenProjection.unscaleAroundRect(var7, var8, var5, var6, var11);
               GuiRenderContext.resetOpacity();
               this.зЯ();
            }
         } else {
            this.ЮС();
         }
      } else {
         this.getSettingsPopup().close();
         this.ЮС();
      }
   }

   public PvpAssistHud() {
      super(х弟Ш, 37.0F, 187.0F, 100.0F, 116.0F);
      this.hintIntervalSetting = new SliderSetting(х弟Э, 2.5F, 0.5F, 10.0F).withStep(0.5F);
      this.Ео = new TimedAnimation(0.0F, 9.0F, DoubleEasings.CUBIC_OUT);
      this.ЕЪ = new TimedAnimation(0.0F, 12.0F, DoubleEasings.CUBIC_OUT);
      this.Ей = new TimedAnimation(1.0F, 6.0F, DoubleEasings.CUBIC_OUT);
      this.Л = new ElapsedTimer();
      this.O = new ElapsedTimer();
      this.Т = new ElapsedTimer();
      this.ф1 = "";
      this.ШР = -1.0F;
      this.Шз = 1.0F;
      this.Шр = 1.0F;
      this.hudRenderEventListener = this::п;
      this.packetReceiveEventListener = this::йl;
      this.у(new Setting[]{this.armorThresholdSetting, this.hintIntervalSetting});
      this.O.setStartMillis(0L);
      this.Т.setStartMillis(0L);
   }

   @Override
   public void releaseMouse() {
      this.getSettingsPopup().releaseMouse();
   }

   private void ЮС() {
      this.п(0.0F);
      this.О(0.0F);
   }

   @Override
   public void closeInteractions() {
      this.getSettingsPopup().close();
   }

   private float тС() {
      int var1 = this.lД();
      return GuiRenderContext.getTextWidth(SdfFonts.icons(), хОР, var1) + 7.0F * this.Шр + SdfFonts.medium().getRenderer().getWidth(this.ф1, (float)var1, 0.0F);
   }

   private void 诶(float var1, float var2, float var3) {
      float var4 = this.method_435__float() + 18.0F * this.Шр;
      float var5 = var1 - 18.0F * this.Шр * 2.0F;
      float var6 = this.method_41c__float() + var2 - 6.0F * this.Шр;
      float var7 = 2.5F * this.Шр;
      int var8 = this.Н == null ? this.method_6c__int(this.З) : ColorUtils.lerpRgbaVector(this.method_6c__int(this.Н), this.method_6c__int(this.З), var3);
      GuiRenderContext.drawRoundedRect(var4, var6, var5, var7, var7 / 2.0F, ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT), 0.12F));
      GuiRenderContext.drawRoundedRect(var4, var6, Math.max(var7, var5 * this.Шз), var7, var7 / 2.0F, var8);
   }

   private void l(PvpAssistHud.StatusLine var1, float var2, float var3, float var4, float var5) {
      if (!(var5 <= 0.01F)) {
         float var6 = var2 - var4 / 2.0F;
         float var7 = var3 - var4 / 2.0F;
         float var8 = var4 * 0.2F;
         int var9 = this.method_6c__int(var1);
         this.щ(var6, var7, var4, var8, var9, var5);
         GuiRenderContext.drawRoundedRect(
            var6,
            var7,
            var4,
            var4,
            var8,
            ColorUtils.withOpacity(
               ThemeEditor.Я(ThemeColorRole.WINDOW_BACKGROUND_TWO), ThemeEditor.method_37(ThemeColorRole.WINDOW_BACKGROUND_TWO) / 255.0F * var5
            )
         );
         GuiRenderContext.drawTexture(
            var6, var7, var4, var4, var8, new Vector4f(1.0F), ColorUtils.packArgb(255, 255, 255, (double)(255.0F * var5)), var1.good() ? field_39 : к
         );
         GuiRenderContext.drawOutline(var6, var7, var4, var4, 1.2F * this.Шр, var8, ColorUtils.withOpacity(var9, 0.8F * var5));
      }
   }

   private float 必(LivingEntity var1) {
      float var2 = -1.0F;

      for (EquipmentSlot var6 : 必) {
         ItemStack var7 = var1.getItemBySlot(var6);
         if (!var7.isEmpty() && var7.isDamageableItem() && var7.getMaxDamage() > 0) {
            float var8 = (float)(var7.getMaxDamage() - var7.getDamageValue()) * 100.0F / (float)var7.getMaxDamage();
            if (var2 < 0.0F || var8 < var2) {
               var2 = var8;
            }
         }
      }

      return var2;
   }

   private int lД() {
      return Math.max(1, Math.round(14.0F * this.Шр));
   }

   private void l(PvpAssistHud.StatusLine var1, float var2, float var3, float var4) {
      if (!(var4 <= 0.01F)) {
         List var5 = this.ю(var1.text());
         float var6 = 18.0F * this.Шр;
         float var7 = this.method_41c__float() + 44.0F * this.Шр + (float)(3 - var5.size()) * var6 / 2.0F + var3;
         int var8 = ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT), ThemeEditor.method_37(ThemeColorRole.WINDOW_TEXT) / 255.0F * var4);

         for (int var9 = 0; var9 < var5.size(); var9++) {
            GuiRenderContext.drawText(SdfFonts.medium(), (String)var5.get(var9), var2, var7 + (float)var9 * var6, this.l8(), var8);
         }
      }
   }

   private void з(float var1, float var2) {
      int var3 = this.lД();
      float var4 = GuiRenderContext.getTextWidth(SdfFonts.icons(), х弟3, var3);
      GuiRenderContext.pushScissor(var1, this.method_41c__float() + 16.0F * this.Шр, var2, 24.0F * this.Шр);
      GuiRenderContext.drawText(SdfFonts.icons(), х弟1, var1, this.method_41c__float() + 20.0F * this.Шр, var3, ThemeEditor.Я(ThemeColorRole.MAIN));
      GuiRenderContext.drawText(
         SdfFonts.medium(),
         this.ф1.isEmpty() ? Localization.translate(х弟_) : this.ф1,
         var1 + var4 + 7.0F * this.Шр,
         this.method_41c__float() + 20.0F * this.Шр,
         var3,
         ThemeEditor.Я(ThemeColorRole.WINDOW_SUR_TEXT)
      );
      GuiRenderContext.popScissor();
   }

   private int lв() {
      int var1 = InventoryActions.countItems(Items.TOTEM_OF_UNDYING);
      ItemStack var2 = MC.player.getOffhandItem();
      return var2.is(Items.TOTEM_OF_UNDYING) ? var1 + var2.getCount() : var1;
   }

   private HudModule method_442__HudModule_13p3z8m() {
      return DimasikClient.getInstance().getManagers().getModules().getHud();
   }

   public void йl(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundEntityEventPacket var2 && MC.level != null && var2.getEventId() == 35) {
         Entity var4 = var2.getEntity(MC.level);
         if (var4 != null) {
            if (var4 == MC.player) {
               this.O.reset();
            } else if (var4 == this.А) {
               this.Т.reset();
            }
         }
      }
   }

   private float Г(List<String> var1) {
      float var2 = 0.0F;

      for (String var4 : var1) {
         var2 = Math.max(var2, this.Щ(var4));
      }

      return var2;
   }

   private void method_6c__void(PvpAssistHud.StatusLine var1) {
      if (this.З == null) {
         this.З = var1;
         this.Ей.reset(1.0F);
      } else if (!this.З.text().equals(var1.text())) {
         this.Н = this.З;
         this.З = var1;
         this.Ей.reset(0.0F);
      }
   }

   private List<PvpAssistHud.StatusLine> йф() {
      ArrayList var1 = new ArrayList();
      if (!this.ф1.isEmpty()) {
         float var2 = this.Щ(MC.player);
         if (var2 > this.ШШ + 0.5F) {
            var1.add(new PvpAssistHud.StatusLine(Localization.translate(х弟5) + this.ф1 + Localization.translate(х弟э), true));
         } else if (var2 < this.ШШ - 0.5F) {
            var1.add(new PvpAssistHud.StatusLine(Localization.translate(х弟6), false));
         }

         if (!this.Т.hasElapsed(4000L)) {
            var1.add(new PvpAssistHud.StatusLine(Localization.translate(х弟ю) + this.ф1 + Localization.translate(х弟м), true));
         }

         if (!this.O.hasElapsed(4000L)) {
            var1.add(new PvpAssistHud.StatusLine(Localization.translate(х弟и) + this.lв() + ")", false));
         }

         float var3 = this.必(MC.player);
         float var4 = this.armorThresholdSetting.getValue();
         if (var3 >= 0.0F && this.ШР >= 0.0F) {
            if (var3 < this.ШР && var3 <= var4) {
               var1.add(new PvpAssistHud.StatusLine(Localization.translate(х弟е), false));
            } else if (this.ШР < var3 && this.ШР <= var4) {
               var1.add(new PvpAssistHud.StatusLine(Localization.translate(х弟М), true));
            }
         }
      }

      if (var1.isEmpty() && MC.gui.screen() instanceof ChatScreen) {
         var1.add(new PvpAssistHud.StatusLine(Localization.translate(х弟ч), true));
      }

      return var1;
   }

   @Override
   public boolean mouseClicked(float var1, float var2, int var3) {
      if (var3 == 1
         && ScreenProjection.containsPoint(
            (double)var1, (double)var2, (double)this.method_435__float(), (double)this.method_41c__float(), (double)this.уе(), (double)this.у诶()
         )) {
         this.getSettingsPopup().toggleAt(var1, var2);
         return true;
      } else {
         return this.getSettingsPopup().mouseClicked(var1, var2, var3);
      }
   }

   private List<String> ю(String var1) {
      ArrayList var2 = new ArrayList(3);
      StringBuilder var3 = new StringBuilder();

      for (String var7 : var1.split(хОД)) {
         String var8 = var3.isEmpty() ? var7 : var3 + " " + var7;
         if (!var3.isEmpty() && !(this.Щ(var8) <= 260.0F * this.Шр)) {
            var2.add(var3.toString());
            var3.setLength(0);
            var3.append(var7);
            if (var2.size() == 3) {
               return var2;
            }
         } else {
            var3.setLength(0);
            var3.append(var8);
         }
      }

      if (!var3.isEmpty()) {
         var2.add(var3.toString());
      }

      return var2;
   }

   private void ы(float var1, float var2, float var3) {
      GuiRenderContext.pushScissor(var1 - 2.0F * this.Шр, this.method_41c__float() + 42.0F * this.Шр, var2 + 6.0F * this.Шр, 58.0F * this.Шр);
      if (this.Н != null && var3 < 0.999F) {
         this.l(this.Н, var1, -16.0F * this.Шр * var3, 1.0F - var3);
      }

      this.l(this.З, var1, 16.0F * this.Шр * (1.0F - var3), var3);
      GuiRenderContext.popScissor();
   }

   private void ЮД() {
      List var1 = this.йф();
      this.Ео.update(var1.isEmpty() ? 0.0F : 1.0F);
      if (!var1.isEmpty()) {
         long var2 = (long)(this.hintIntervalSetting.getValue() * 1000.0F);
         if (var1.size() > 1 && this.Л.elapsedAndReset(var2, true)) {
            this.Шю++;
         }

         this.Шз = var1.size() > 1 ? Math.clamp((float)this.Л.elapsedMillis() / (float)var2, 0.0F, 1.0F) : 1.0F;
         this.method_6c__void((PvpAssistHud.StatusLine)var1.get(Math.floorMod(this.Шю, var1.size())));
      }
   }

   private int method_6c__int(PvpAssistHud.StatusLine var1) {
      return var1.good() ? ThemeEditor.Я(ThemeColorRole.MAIN) : Ш8;
   }

   private float Щ(LivingEntity var1) {
      return DimasikClient.getInstance().getManagers().getModules().getScoreboardHP().isEnabled()
         ? Math.max(0.0F, EntityHealthUtils.getHealth(var1))
         : var1.getHealth() + var1.getAbsorptionAmount();
   }

   private void Ю8() {
      LivingEntity var1 = DimasikClient.getInstance().getManagers().getModules().getAttackAura().method_420__LivingEntity_2zo57r();
      if (var1 == null && this.А == null && MC.gui.screen() instanceof ChatScreen) {
         var1 = MC.player;
      }

      if (var1 != null) {
         if (var1 != this.А) {
            this.А = var1;
            this.Шю = 0;
            this.Л.reset();
            this.Т.setStartMillis(0L);
         }

         this.ф1 = var1.getName().getString();
         this.ШШ = this.Щ(var1);
         this.ШР = this.必(var1);
      }
   }

   private void щ(float var1, float var2, float var3, float var4, int var5, float var6) {
      for (int var7 = 5; var7 > 0; var7--) {
         float var8 = (float)var7 * 1.8F * this.Шр;
         float var9 = 1.0F - (float)var7 / 6.0F;
         GuiRenderContext.drawRoundedRect(
            var1 - var8, var2 - var8, var3 + var8 * 2.0F, var3 + var8 * 2.0F, var4 + var8, ColorUtils.withOpacity(var5, 0.07F * var9 * var6)
         );
      }
   }

   private void йх(float var1) {
      float var2 = this.method_435__float() + 58.0F * this.Шр;
      float var3 = this.method_41c__float() + 58.0F * this.Шр;
      float var4 = 84.0F * this.Шр;
      if (this.Н != null && var1 < 0.999F) {
         this.l(this.Н, var2, var3, var4 * (0.86F + 0.14F * (1.0F - var1)), 1.0F - var1);
      }

      this.l(this.З, var2, var3, var4 * (0.86F + 0.14F * var1), var1);
   }

   private int l8() {
      return Math.max(1, Math.round(15.0F * this.Шр));
   }

   private static record StatusLine(String text, boolean good) {
   }
}
