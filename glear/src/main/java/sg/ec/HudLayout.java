package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.Objects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import org.joml.Matrix4f;
import org.lwjgl.glfw.GLFW;

public class HudLayout extends ArrayList<HudElement> {
   private static final float ри = 26.0F;
   private static final float ре = 0.0F;
   private static final String ЕДн = new String("GPS");
   private static final String гы = null;
   private float рМ;
   private float рч;
   private float рп;
   private float рЫ;
   private HudElement field_417__HudElement_fq76zy = null;
   private HudElement Н = null;
   private float р诶;
   private float рБ;
   private float р西 = Float.NaN;
   private float рК = Float.NaN;
   private long х1;
   private final WatermarkHud watermarkHud;
   private final TargetHud targetHud;
   private final StatusEffectsHud statusEffectsHud;
   private final KillCardsHud killCardsHud;
   private final ScoreboardHud scoreboardHud;
   private final NotificationsHud notificationsHud;
   private final HudElement Щ;
   private final HudQuickDock quickDock = new HudQuickDock();
   private final BooleanSetting Ни;
   private final TimedAnimation timedAnimation = new TimedAnimation(0.0F, 12.0F);
   private boolean фх;
   private final EventListener<HudMouseReleaseEvent> hudMouseReleaseEventListener = this::I;
   private final EventListener<ChatScreenRemovedEvent> chatScreenRemovedEventListener = this::й;
   private final EventListener<HudRenderEvent> ст = this::ъМ;
   private final EventListener<HudRenderEvent> сА = new EventListener<HudRenderEvent>() {
      {
         Objects.requireNonNull(HudLayout.this);
      }

      @Override
      public int getPriority() {
         return -150;
      }

      public void onEvent(HudRenderEvent event) {
         this.handleEvent(event);
      }

      public void handleEvent(HudRenderEvent event) {
         HudLayout.this.ъу(event);
      }
   };
   private final EventListener<ChatMouseClickEvent> chatMouseClickEventListener = this::й;
   private final EventListener<HudMouseScrollEvent> hudMouseScrollEventListener = this::I;
   private static final float ЕД1 = 12.0F;
   private static final String ЕДI = new String("Зажми Ctrl + Shift чтобы показалась сетка");
   private static final float ЕД_ = -1.0F;
   private static final float ЕД0 = -1.0F;
   private static final float ЕДу = 0.01F;
   private static final String ЕШг = new String("Отпустите ЛКМ для подтверждения позиции.");
   private static final float ЕДы = 0.5F;
   private static final float ЕДш = 17.0F;
   private static final double ЕДц = 170.0;
   private static final double ЕШЕ = 210.0;
   private static final double ЕШЗ = 230.0;
   private static final double ЕШН = 22.0;
   private static final double ЕШЩ = 210.0;
   private static final float ЕШа = 1.5F;
   private static final float ЕШс = 8.0F;
   private static final float ЕШх = 5.0F;
   private static final float ЕШ必 = 1.5F;
   private static final float ЕШП = 8.0F;
   private static final float ЕШф = 5.0F;
   private static final float ЕШл = 1.5F;
   private static final float ЕШД = 8.0F;
   private static final float ЕШШ = 5.0F;
   private static final float ЕШР = 1.5F;
   private static final float ЕШз = 8.0F;
   private static final float ЕШр = 5.0F;
   private static final float ЕШГ = 8.0F;
   private static final float ЕШт = 1.25F;
   private static final float ЕША = 8.0F;
   private static final String ЕШЧ = new String("Отпустите ЛКМ для подтверждения позиции.");
   private static final float ЕШЖ = 9.0F;
   private static final float ЕШЭ = 6.0F;
   private static final float ЕШЙ = 0.5F;
   private static final float ЕШФ = 6.0F;
   private static final float ЕШЮ = 6.0F;
   private static final float ЕШъ = 6.0F;
   private static final float ЕШЛ = 8.0F;
   private static final float ЕШO = 6.0F;
   private static final float ЕШТ = 8.0F;
   private static final float[] Ез = new float[]{0.16666667F, 0.33333334F, 0.5F, 0.6666667F, 0.8333333F};
   private static final float ЕШв = 0.5F;
   private static final float ЕШж = 0.75F;
   private static final float ЕШщ = 0.65F;
   private static final float ЕШ7 = 0.5F;
   private static final float ЕШl = 0.5F;
   private static final float ЕШо = 0.5F;
   private static final float ЕШЪ = 40.0F;
   private static final float ЕШй = 0.5F;
   private static final float ЕШЯ = Float.MAX_VALUE;
   private static final float ЕШЦ = 26.0F;
   private static final float ЕШ4 = 0.5F;
   private static final float ЕШя = 0.1F;
   private static final float ЕШ5 = 1.0E9F;
   private static final float ЕШэ = -35.0F;
   private static final float ЕШ2 = 0.16666667F;
   private static final float ЕШ6 = 0.33333334F;
   private static final float ЕШ8 = 0.5F;
   private static final float ЕШю = 0.6666667F;
   private static final float ЕШм = 0.8333333F;

   public ScoreboardHud method_49__ScoreboardHud_h6vkhz() {
      return this.scoreboardHud;
   }

   private void й(HudElement var1) {
      if (this.Н != null && this.Н != var1) {
         this.Н.method_39_35(this.р诶);
         this.Н.о(this.рБ);
         this.ЧЩ();
      }
   }

   public boolean method_49__boolean(HudElement var1) {
      return this.field_417__HudElement_fq76zy == var1;
   }

   private void ЧЩ() {
      this.Н = null;
      this.х1 = 0L;
   }

   public NotificationsHud method_49__NotificationsHud_h4qrvl() {
      return this.notificationsHud;
   }

   public HudLayout(HudModule var1) {
      this.Ни = var1.getShowMovementSetting();
      this.add(new HudRenderBegin());
      this.add(new KeybindsHud());
      this.add(new ArrayListHud());
      this.watermarkHud = new WatermarkHud();
      this.add(this.watermarkHud);
      this.targetHud = new TargetHud();
      this.add(this.targetHud);
      this.statusEffectsHud = new StatusEffectsHud();
      this.add(this.statusEffectsHud);
      this.add(new StaffListHud());
      this.add(new SpeedHud());
      this.add(new ArmorTotemHud(false));
      this.notificationsHud = new NotificationsHud();
      this.add(this.notificationsHud);
      // Kept for external modules/mixins (GpsArrowHudRenderer, KillCardsModule, ScoreboardPanelRenderer).
      this.Щ = new HudElement(ЕДн, -1.0F, -1.0F, 0.0F, 0.0F);
      this.killCardsHud = new KillCardsHud();
      this.scoreboardHud = new ScoreboardHud();
      this.add(this.Щ);
      this.add(this.killCardsHud);
      this.add(this.scoreboardHud);
      this.add(new HudRenderFinish());
      ArrayList<Setting<?>> var2 = new ArrayList<>();

      for (HudElement var4 : this) {
         var2.addAll(var4.getSettings());
      }

      if (!var2.isEmpty()) {
         var1.addSettings(var2.toArray(Setting[]::new));
      }

      DimasikClient.getInstance().getEventBus().register(this);
   }

   public void ЧЫ() {
      if (!this.фх) {
         this.фх = true;
         this.forEach(var0 -> {
            DimasikClient.getInstance().getEventBus().register(var0);
            if (var0.getSettingsPopup() != null) {
               DimasikClient.getInstance().getEventBus().register(var0.getSettingsPopup());
            }
         });
      }
   }

   private void Ча() {
      if (this.Бщ() && this.field_417__HudElement_fq76zy != null) {
         Minecraft var1 = Minecraft.getInstance();
         float var2 = (float)var1.getWindow().getScreenWidth();
         float var3 = (float)var1.getWindow().getScreenHeight();
         float var4 = this.field_417__HudElement_fq76zy.уе();
         float var5 = this.field_417__HudElement_fq76zy.у诶();
         float var6 = this.field_417__HudElement_fq76zy.衣(this.рп);
         float var7 = this.field_417__HudElement_fq76zy.必(this.рЫ);
         float var8 = this.field_417__HudElement_fq76zy.衣(this.р诶);
         float var9 = this.field_417__HudElement_fq76zy.必(this.рБ);
         int var10 = ColorUtils.packArgb(255, 255, 255, 210.0);
         int var11 = ColorUtils.packArgb(255, 255, 255, 230.0);
         int var12 = ColorUtils.packArgb(255, 255, 255, 22.0);
         int var13 = ColorUtils.packArgb(12, 14, 18, 210.0);
         GuiRenderContext.setMatrix(new Matrix4f());
         GuiDrawing.beginBatch(SdfFonts.medium());

         try {
            // [!] Keep the placement preview as tight as the actual clickable panels.
            if (this.field_417__HudElement_fq76zy == this.watermarkHud) {
               this.watermarkHud.drawPlacementPreview(var8, var9, var12, var11);
            } else {
               this.й(var6, var7, var8, var9, 1.5F, 8.0F, 5.0F, var10);
               this.й(var6 + var4, var7, var8 + var4, var9, 1.5F, 8.0F, 5.0F, var10);
               this.й(var6, var7 + var5, var8, var9 + var5, 1.5F, 8.0F, 5.0F, var10);
               this.й(var6 + var4, var7 + var5, var8 + var4, var9 + var5, 1.5F, 8.0F, 5.0F, var10);
               GuiDrawing.drawRoundedRect(var8, var9, var4, var5, 8.0F, var12);
               GuiDrawing.drawOutline(var8, var9, var4, var5, 1.25F, 8.0F, var11);
            }
            byte var14 = 11;
            float var15 = GuiRenderContext.getTextWidth(SdfFonts.medium(), Localization.translate(ЕШг), var14);
            float var16 = 9.0F;
            float var17 = 6.0F;
            float var18 = var15 + var16 * 2.0F;
            float var19 = (float)var14 + var17 * 2.0F;
            float var20 = Math.clamp(var8 + (var4 - var18) * 0.5F, 6.0F, Math.max(6.0F, var2 - var18 - 6.0F));
            float var21 = var9 + var5 + 8.0F;
            if (var21 + var19 > var3 - 6.0F) {
               var21 = var9 - var19 - 8.0F;
            }

            GuiDrawing.drawText(SdfFonts.medium(), Localization.translate(ЕШЧ), var20 + var16, var21 + var17, var14, -1);
         } finally {
            GuiDrawing.endBatch();
         }
      }
   }

   public boolean я(float var1, float var2, int var3) {
      if (this.фх && var3 == 0) {
         for (HudElement var5 : this.reversed()) {
            if (var5.мБ() && var5.containsHudPoint(var1, var2)) {
               this.closeAllPopups();
               this.й(var5);
               if (var5 == this.watermarkHud && this.watermarkHud.pressItem(var1, var2)) {
                  return true;
               }
               this.startHudDrag(var5, var1, var2);
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private void closeAllPopups() {
      for (HudElement element : this) {
         if (element.getSettingsPopup() != null) {
            element.getSettingsPopup().close();
         }
      }
   }

   private void startHudDrag(HudElement element, float x, float y) {
      element.onHudDragStarted();
      float visualX = element.method_435__float();
      float visualY = element.method_41c__float();
      this.рМ = visualX - x;
      this.рч = visualY - y;
      this.рп = element.уЖ();
      this.рЫ = element.method_49__float();
      this.р诶 = visualX;
      this.рБ = visualY;
      this.р西 = Float.NaN;
      this.рК = Float.NaN;
      this.field_417__HudElement_fq76zy = element;
      this.Н = element;
      if (element instanceof ScoreboardHud var8) {
         var8.method_34_420();
      }

      this.х1 = System.nanoTime();
   }

   public void Чэ() {
      if (this.фх) {
         this.фх = false;
         this.quickDock.onHudDisabled();
         WatermarkBackdrop.release();
         this.ЧЖ();
         this.targetHud.getSettingsPopup().close();
         this.statusEffectsHud.getSettingsPopup().close();
         this.notificationsHud.closeInteractions();
         this.notificationsHud.п(0.0F);
         this.notificationsHud.О(0.0F);
         this.forEach(var0 -> {
            if (var0 instanceof HudInteractionHandler var1) {
               var1.closeInteractions();
            }

            if (var0.getSettingsPopup() != null) {
               var0.getSettingsPopup().close();
            }

            DimasikClient.getInstance().getEventBus().unregister(var0);
            if (var0.getSettingsPopup() != null) {
               DimasikClient.getInstance().getEventBus().unregister(var0.getSettingsPopup());
            }
         });
      }
   }

   public KillCardsHud method_439__KillCardsHud_rup78a() {
      return this.killCardsHud;
   }

   private boolean Бщ() {
      return this.field_417__HudElement_fq76zy != null && !(this.field_417__HudElement_fq76zy instanceof NotificationsHud) && this.Ни.getValue();
   }

   private boolean д(Minecraft var1) {
      long var2 = var1.getWindow().handle();
      boolean var4 = GLFW.glfwGetKey(var2, 340) == 1 || GLFW.glfwGetKey(var2, 344) == 1;
      boolean var5 = GLFW.glfwGetKey(var2, 341) == 1 || GLFW.glfwGetKey(var2, 345) == 1;
      return var4 && var5;
   }

   public void ъМ(HudRenderEvent var1) {
      Minecraft var2 = Minecraft.getInstance();
      boolean chatOpen = var2.gui.screen() instanceof ChatScreen;
      boolean editorOpen = chatOpen || var2.gui.screen() instanceof ModuleBrowserScreen;
      boolean leftDown = GLFW.glfwGetMouseButton(var2.getWindow().handle(), GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;

      // Auto-release stuck drags if focus was lost, screen changed, or mouseReleased was missed.
      if (this.field_417__HudElement_fq76zy != null && (!editorOpen || !leftDown)) {
         this.ЧЖ();
         return;
      }

      // [+] A stationary press belongs to the item, not to the placement preview.
      if (this.фх && this.watermarkHud.moveItem(var1)) {
         this.startHudDrag(this.watermarkHud, this.watermarkHud.editor.pressX, this.watermarkHud.editor.pressY);
      }

      if (this.field_417__HudElement_fq76zy != null) {
         float var3 = (float)var2.getWindow().getScreenWidth();
         float var4 = (float)var2.getWindow().getScreenHeight();
         float var5 = Math.max(0.0F, var3 - this.field_417__HudElement_fq76zy.уе());
         float var6 = Math.clamp(var1.getMouseX() + this.рМ, 0.0F, var5);
         boolean var10 = this.д(var2);
         if (var10) {
            var6 = this.I(var6, this.field_417__HudElement_fq76zy.уе(), var3, var5, true);
         } else {
            this.р西 = Float.NaN;
         }

         if (this.field_417__HudElement_fq76zy instanceof NotificationsHud) {
            var6 = this.field_417__HudElement_fq76zy.method_435__float();
            this.р西 = Float.NaN;
         }

         float var11 = Math.max(0.0F, var4 - this.field_417__HudElement_fq76zy.у诶());
         float var9 = Math.clamp(var1.getMouseY() + this.рч, 0.0F, var11);
         if (var10) {
            var9 = this.I(var9, this.field_417__HudElement_fq76zy.у诶(), var4, var11, false);
         } else {
            this.рК = Float.NaN;
         }

         this.р诶 = var6;
         this.рБ = var9;

         if (this.Бщ()) {
            // Preview-only mode: keep element at original anchor while preview box follows cursor.
            this.field_417__HudElement_fq76zy.method_39_35(this.рп);
            this.field_417__HudElement_fq76zy.о(this.рЫ);
         } else {
            // Direct drag for ALL elements: avoids conflicts between raw field lerp and anchors.
            this.field_417__HudElement_fq76zy.method_39_35(this.р诶);
            this.field_417__HudElement_fq76zy.о(this.рБ);
         }
         this.х1 = System.nanoTime();
      } else {
         this.р西 = Float.NaN;
         this.рК = Float.NaN;
         this.ЧТ();
      }
   }

   public void й(ChatMouseClickEvent var1) {
      if (!var1.isCancelled()) {
         // Quick dock always gets first priority so clicks never drag HUD elements behind it.
         if (this.quickDock.mouseClicked(var1.getMouseX(), var1.getMouseY(), var1.getButton())) {
            var1.setCancelled(true);
         } else if (this.ь(var1.getMouseX(), var1.getMouseY(), var1.getButton())) {
            var1.setCancelled(true);
         } else if (this.я(var1.getMouseX(), var1.getMouseY(), var1.getButton())) {
            // Cancel click for ANY grabbed HUD element so ChatScreen doesn't lose focus or trigger links.
            var1.setCancelled(true);
         }
      }
   }

   public void I(HudMouseReleaseEvent var1) {
      this.ЧЖ();
   }

   private void ЧТ() {
      if (this.Н != null) {
         if (this.Н instanceof NotificationsHud) {
            this.р诶 = this.Н.method_435__float();
            this.Н.о(this.рБ);
            if (this.field_417__HudElement_fq76zy == null) {
               this.ЧЩ();
            }
         } else {
            long var1 = System.nanoTime();
            float var3 = this.х1 == 0L ? 0.0F : Math.min(0.1F, (float)(var1 - this.х1) / 1.0E9F);
            this.х1 = var1;
            if (!(var3 <= 0.0F)) {
               float var4 = 1.0F - (float)Math.exp((double)(-35.0F * var3));
               this.Н.method_39_35(this.Н.method_445__float() + (this.р诶 - this.Н.method_445__float()) * var4);
               this.Н.о(this.Н.IЮ() + (this.рБ - this.Н.IЮ()) * var4);
            }
         }
      }
   }

   public HudElement method_49__HudElement_fq76zy() {
      return this.Щ;
   }

   public void ЧЖ() {
      for (HudElement var2 : this) {
         if (var2.getSettingsPopup() != null) {
            var2.getSettingsPopup().releaseMouse();
         }

         if (var2 instanceof HudInteractionHandler var3) {
            var3.releaseMouse();
         }
      }

      this.Б9();
      this.field_417__HudElement_fq76zy = null;
      this.рМ = 0.0F;
      this.рч = 0.0F;
      this.р西 = Float.NaN;
      this.рК = Float.NaN;
   }

   private void ъу(HudRenderEvent var1) {
      if (UnhookState.诶Б()) {
         this.timedAnimation.reset(0.0F);
      } else {
         Minecraft var2 = Minecraft.getInstance();
         boolean var3 = var2.gui.screen() instanceof ChatScreen;
         float var4 = (float)var2.getWindow().getScreenWidth();
         float var5 = (float)var2.getWindow().getScreenHeight();
         this.timedAnimation.update(var3 && this.д(var2) ? 1.0F : 0.0F);
         if (this.timedAnimation.getValue() > 0.01F) {
            GravityGridRenderer.INSTANCE.draw(var4, var5, this.timedAnimation.getValue());
         }

         if (var3) {
            String var6 = Localization.translate(ЕДI);
            float var7 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var6, 11);
            float var8 = (var4 - var7) * 0.5F;
            GuiRenderContext.setMatrix(new Matrix4f());
            GuiRenderContext.drawText(SdfFonts.medium(), var6, var8, 17.0F, 11, ColorUtils.packArgb(255, 255, 255, 170.0));
         }

         if (var3) {
            this.Ча();
         }

         if (this.фх) {
            for (HudElement var11 : this) {
               if (var11 instanceof AnimatedHudList var12) {
                  var12.method_34(var1);
               } else if (var11 instanceof KeybindsHud var9) {
                  var9.method_34_41e(var1);
               }
            }
            // Draw the collapsible HUD quick dock above HUD elements while chat is open/fading.
            this.quickDock.render(var3, var1.getMouseX(), var1.getMouseY());
         }
      }
   }

   private float I(float var1, float var2, float var3, float var4, boolean var5) {
      // Soft edge snap so elements align cleanly to screen boundaries.
      if (var1 <= 12.0F) {
         if (var5) {
            this.р西 = Float.NaN;
         } else {
            this.рК = Float.NaN;
         }
         return 0.0F;
      }
      if (var4 - var1 <= 12.0F) {
         if (var5) {
            this.р西 = Float.NaN;
         } else {
            this.рК = Float.NaN;
         }
         return var4;
      }

      float var6 = var1 + var2 * 0.5F;
      float var7 = var5 ? this.р西 : this.рК;
      if (!Float.isNaN(var7)) {
         float snapped = Math.clamp(var7 - var2 * 0.5F, 0.0F, var4);
         if (Math.abs(var6 - var7) <= 32.0F && Math.abs(snapped - (var7 - var2 * 0.5F)) < 1.0F) {
            return snapped;
         }

         if (var5) {
            this.р西 = Float.NaN;
         } else {
            this.рК = Float.NaN;
         }
      }

      float var8 = Float.NaN;
      float var9 = Float.MAX_VALUE;

      for (float var13 : Ез) {
         float var14 = var3 * var13;
         float candidate = var14 - var2 * 0.5F;
         if (candidate < 0.0F || candidate > var4) {
            continue;
         }
         float var15 = Math.abs(var6 - var14);
         if (var15 < var9) {
            var9 = var15;
            var8 = var14;
         }
      }

      if (!Float.isNaN(var8) && var9 <= 26.0F) {
         if (var5) {
            this.р西 = var8;
         } else {
            this.рК = var8;
         }

         return Math.clamp(var8 - var2 * 0.5F, 0.0F, var4);
      } else {
         return Math.clamp(var1, 0.0F, var4);
      }
   }

   private boolean Б9() {
      if (this.field_417__HudElement_fq76zy == null) {
         return false;
      } else {
         this.field_417__HudElement_fq76zy.method_39_35(this.р诶);
         this.field_417__HudElement_fq76zy.о(this.рБ);
         this.field_417__HudElement_fq76zy = null;
         this.рМ = 0.0F;
         this.рч = 0.0F;
         this.р西 = Float.NaN;
         this.рК = Float.NaN;
         this.ЧЩ();
         return true;
      }
   }

   public void method_49__void(HudElement var1) {
      this.ЧЖ();

      for (HudElement var3 : this) {
         if (var3 != var1 && (var3 instanceof AnimatedHudList || var3 instanceof KeybindsHud) && var3 instanceof HudInteractionHandler var4) {
            var4.closeInteractions();
         }
      }
   }

   public void I(HudMouseScrollEvent var1) {
      if (this.фх) {
         if (this.quickDock.isPointInside(var1.getMouseX(), var1.getMouseY())) {
            var1.setCancelled(true);
            return;
         }
         for (HudElement var3 : this.reversed()) {
            if (var3 instanceof HudInteractionHandler var4 && var4.mouseScrolled(var1.getMouseX(), var1.getMouseY(), var1.getScrollDelta())) {
               var1.setCancelled(true);
               return;
            }
         }
      }
   }

   private void й(float var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      float var9 = var3 - var1;
      float var10 = var4 - var2;
      float var11 = (float)Math.hypot((double)var9, (double)var10);
      if (!(var11 < 0.5F)) {
         float var12 = var9 / var11;
         float var13 = var10 / var11;
         float var14 = Math.max(0.75F, var5 * 0.65F);
         float var15 = 0.0F;

         while (var15 < var11) {
            float var16 = Math.min(var15 + var6, var11);

            for (float var17 = var15; var17 < var16; var17 += var14) {
               float var18 = var1 + var12 * var17;
               float var19 = var2 + var13 * var17;
               GuiDrawing.drawRoundedRect(var18 - var5 * 0.5F, var19 - var5 * 0.5F, var5, var5, 0.0F, var8);
            }

            var15 += var6 + var7;
         }
      }
   }

   public void й(ChatScreenRemovedEvent var1) {
      // Commit active drag position instead of reverting it when chat closes.
      this.ЧЖ();
      this.quickDock.onChatClosed();

      for (HudElement var3 : this) {
         if (var3.getSettingsPopup() != null) {
            var3.getSettingsPopup().close();
         }

         if (var3 instanceof HudInteractionHandler var4) {
            var4.closeInteractions();
         }
      }

      this.ЧЩ();
      this.field_417__HudElement_fq76zy = null;
      this.рМ = 0.0F;
      this.рч = 0.0F;
      this.р西 = Float.NaN;
      this.рК = Float.NaN;
   }

   public boolean ь(float var1, float var2, int var3) {
      if (!this.фх) {
         return false;
      } else {
         for (HudElement var5 : this.reversed()) {
            if (var5.getSettingsPopup() != null && var5.getSettingsPopup().mouseClicked(var1, var2, var3)) {
               return true;
            }
         }

         for (HudElement var11 : this.reversed()) {
            if (var11 instanceof AnimatedHudList var6 && var6.method_34(var1, var2, var3)) {
               return true;
            }

            if (var11 instanceof KeybindsHud var14 && var14.п(var1, var2, var3)) {
               return true;
            }
         }

         for (HudElement var12 : this.reversed()) {
            if (var12 instanceof HudInteractionHandler var15 && var15.mouseClicked(var1, var2, var3)) {
               return true;
            }
         }

         if (var3 == 1) {
            for (HudElement var13 : this.reversed()) {
               if (var13.getSettingsPopup() != null
                  && var13.уе() > 1.0F
                  && var13.у诶() > 1.0F
                  && var13.containsHudPoint(var1, var2)) {
                  for (HudElement var7 : this) {
                     if (var7 != var13 && var7.getSettingsPopup() != null) {
                        var7.getSettingsPopup().close();
                     }
                  }

                  var13.getSettingsPopup().toggleBeside(var13.method_435__float(), var13.method_41c__float(), var13.уе());
                  return true;
               }
            }
         }

         return false;
      }
   }

   public boolean Б4() {
      return this.фх;
   }
}
