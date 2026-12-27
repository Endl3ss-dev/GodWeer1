package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HudElement implements MinecraftAccess {
   private final String name;
   private final List<Setting<?>> settings = new ArrayList<>();
   private HudSettingsPopup hudSettingsPopup;
   private final SliderSetting scaleSetting;
   protected float Шт;
   protected float ША;
   protected float Шг;
   protected float ШЖ;
   private static final String field_33_416 = new String("GPS");
   private static final String field_33_42d = new String("Inventory");
   private static final String field_33_419 = new String("ItemIndicator");
   private static final String field_33_424 = new String("PvPAssist");
   private static final String field_33_42e = new String("Размер GPS");
   private static final String field_33_44a = new String("Размер инвентаря");
   private static final String field_33_41b = new String("Размер индикатора предметов");
   private static final String field_33_4f = new String("Размер PvP помощника");
   private static final float field_33_422 = 0.5F;
   private static final float field_33_427 = 3.0F;
   private static final float field_33_432 = 0.1F;
   private static final String field_33_436 = new String("hud_without_config");
   private static final float field_33_449 = 0.5F;
   private static final float field_33_37 = 3.0F;

   public float method_49__float() {
      return this.必(this.ША);
   }

   public float method_431__float() {
      return this.Шг;
   }

   public void п(float var1) {
      this.Шг = var1;
   }

   protected HudElement(String name, float var2, float var3, float var4, float var5, float var6) {
      this.name = name;
      this.Шт = var2;
      this.ША = var3;
      this.Шг = var4;
      this.ШЖ = var5;

      String var7 = switch (name) {
         case "GPS" -> field_33_42e;
         case "Inventory" -> field_33_44a;
         case "ItemIndicator" -> field_33_41b;
         case "PvPAssist" -> field_33_4f;
         default -> "Размер HUD " + name;
      };
      this.scaleSetting = new SliderSetting(var7, var6, 0.5F, 3.0F).withStep(0.1F);
      if (!field_33_436.equals(name)) {
         this.у(this.scaleSetting);
      }
   }

   public float 必(float var1) {
      return method_31(var1, this.у诶(), (float)MC.getWindow().getScreenHeight());
   }

   public HudSettingsPopup getSettingsPopup() {
      return this.hudSettingsPopup;
   }

   public float method_419__float() {
      float var1 = Float.isFinite(this.scaleSetting.getValue()) ? Math.clamp(this.scaleSetting.getValue(), 0.5F, 3.0F) : 1.0F;
      if (MC != null && MC.getWindow() != null) {
         int var2 = MC.getWindow().getScreenWidth();
         int var3 = MC.getWindow().getScreenHeight();
         if (var2 > 0 && var3 > 0) {
            if (this.Шг > 0.0F) {
               var1 = Math.min(var1, (float)var2 / this.Шг);
            }

            if (this.ШЖ > 0.0F) {
               var1 = Math.min(var1, (float)var3 / this.ШЖ);
            }

            return var1;
         } else {
            return var1;
         }
      } else {
         return var1;
      }
   }

   public SliderSetting getScaleSetting() {
      return this.scaleSetting;
   }

   public void зЯ() {
      GuiRenderContext.popTransform();
   }

   public boolean мБ() {
      return this.уе() > 1.0F && this.у诶() > 1.0F;
   }

   // [+] Non-rectangular HUDs share one hit test for dragging and context menus.
   public boolean containsHudPoint(float mouseX, float mouseY) {
      return ScreenProjection.containsPoint(mouseX, mouseY, this.method_435__float(),
         this.method_41c__float(), this.уе(), this.у诶());
   }

   public void onHudDragStarted() {
   }

   public float method_445__float() {
      return this.Шт;
   }

   public float 衣(float var1) {
      return method_31(var1, this.уе(), (float)MC.getWindow().getScreenWidth());
   }

   public void о(float var1) {
      this.ША = var1;
   }

   public List<Setting<?>> getSettings() {
      return this.settings;
   }

   protected void у(Setting<?>... var1) {
      Collections.addAll(this.settings, var1);
      if (this.hudSettingsPopup == null) {
         this.hudSettingsPopup = new HudSettingsPopup(this.name, this.settings);
      }
   }

   public void з(HudSettingsPopup hudSettingsPopup) {
      this.hudSettingsPopup = hudSettingsPopup;
   }

   public float П(float var1) {
      float var2 = this.method_435__float();
      return var2 + (var1 - var2) / this.method_419__float();
   }

   public float method_418__float() {
      return this.ШЖ;
   }

   public float м(float var1) {
      float var2 = this.method_41c__float();
      return var2 + (var1 - var2) / this.method_419__float();
   }

   public float у诶() {
      return this.ШЖ * this.method_419__float();
   }

   private static float method_31(float var0, float var1, float var2) {
      return Float.isFinite(var0) ? Math.clamp(var0, 0.0F, Math.max(0.0F, var2 - var1)) : 0.0F;
   }

   public void зШ() {
      GuiRenderContext.pushScale(this.method_435__float(), this.method_41c__float(), this.method_419__float());
   }

   public HudElement(String var1, float var2, float var3, float var4, float var5) {
      this(var1, var2, var3, var4, var5, 1.0F);
   }

   public void О(float var1) {
      this.ШЖ = var1;
   }

   public float IЮ() {
      return this.ША;
   }

   public float method_41c__float() {
      return this.必(this.method_49__float() + HudObstacleAvoidance.getElementYOffset(this));
   }

   public void method_39_35(float var1) {
      this.Шт = var1;
   }

   public float method_435__float() {
      return this.衣(this.уЖ() + HudObstacleAvoidance.getElementXOffset(this));
   }

   public String getName() {
      return this.name;
   }

   public float уе() {
      return this.Шг * this.method_419__float();
   }

   public float уЖ() {
      return this.衣(this.Шт);
   }
}
