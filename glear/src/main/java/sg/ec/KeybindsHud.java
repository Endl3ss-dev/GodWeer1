package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.gui.screens.ChatScreen;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class KeybindsHud extends HudElement implements HudInteractionHandler {
   private static final String ЛП = "Двойной клик — настроить заголовок";
   private static final long 必И = 0L;
   private final TimedAnimation Ец = new TimedAnimation(0.0F, 15.0F);
   private final TimedAnimation ЗЕ = new TimedAnimation(0.0F, 15.0F);
   private final TimedAnimation ЗЗ = new TimedAnimation(0.0F, 10.0F);
   private final TimedAnimation ЗН = new TimedAnimation(0.0F, 12.0F);
   private final TimedAnimation ЗЩ = new TimedAnimation(0.0F, 10.0F);
   private final TimedAnimation За = new TimedAnimation(0.0F, 10.0F);
   private final TimedAnimation Зс = new TimedAnimation(0.0F, 10.0F);
   private final TimedAnimation Зх = new TimedAnimation(0.0F, 15.0F);
   private final ThemePanelPlacementEditor Н = new ThemePanelPlacementEditor();
   private final Map<KeybindsHud.DisplayBinding, TimedAnimation[]> Н0 = new HashMap<>();
   private final List<KeybindsHud.DisplayBinding> Н2 = new ArrayList<>();
   private final List<KeybindsHud.BindingSource> Н6 = new ArrayList<>();
   private final Map<Module, Integer> Ну = new IdentityHashMap<>();
   private List<Module> Н8 = List.of();
   private long 必9 = Long.MIN_VALUE;
   private boolean лЬ;
   private boolean лУ;
   private boolean лб;
   private float АЦ = Float.NaN;
   private int А1;
   private long 必к;
   private final EventListener<HudRenderEvent> hudRenderEventListener = this::method_34_427;
   private static final String ЩЭ0 = new String("Keybinds");
   private static final float ЩЭу = 239.0F;
   private static final float ЩЭI = 820.0F;
   private static final float ЩЭы = 120.0F;
   private static final float ЩЭш = 35.0F;
   private static final float ЩЭц = 15.0F;
   private static final float ЩЙЕ = 15.0F;
   private static final float ЩЙЗ = 10.0F;
   private static final float ЩЙН = 12.0F;
   private static final float ЩЙЩ = 10.0F;
   private static final float ЩЙа = 10.0F;
   private static final float ЩЙс = 10.0F;
   private static final float ЩЙх = 15.0F;
   private static final long ЩЙ必 = Long.MIN_VALUE;
   private static final String ЩЙП = new String("Горячие клавиши");
   private static final float ЩЙф = 0.001F;
   private static final float ЩЙл = 13.0F;
   private static final float ЩЙД = 13.0F;
   private static final float ЩЙШ = 13.0F;
   private static final float ЩЙР = 110.0F;
   private static final float ЩЙз = 50.0F;
   private static final float ЩЙр = 36.0F;
   private static final float ЩЙГ = 36.0F;
   private static final float ЩЙт = 20.0F;
   private static final float ЩЙА = 7.0F;
   private static final float ЩЙг = 0.5F;
   private static final float ЩЙЖ = 255.0F;
   private static final float ЩЙЭ = 12.0F;
   private static final float ЩЙЙ = 20.0F;
   private static final double ЩЙФ = 300.0;
   private static final float ЩЙЮ = 1.2F;
   private static final float ЩЙъ = 1.9F;
   private static final float ЩЙЛ = 9.0F;
   private static final String ЩЙO = new String("Keybinds");
   private static final float ЩЙТ = 14.0F;
   private static final float ЩЙЧ = 8.0F;
   private static final float ЩЙв = 9.0F;
   private static final float ЩЙж = 33.0F;
   private static final float ЩЙщ = 19.0F;
   private static final float ЩЙ7 = 36.0F;
   private static final float ЩЙl = -26.0F;
   private static final float ЩЙо = 9.0F;
   private static final float ЩЙЪ = 33.0F;
   private static final float ЩЙй = 10.0F;
   private static final float ЩЙЯ = 0.01F;
   private static final float ЩЙЦ = 0.5F;
   private static final float ЩЙ4 = 0.5F;
   private static final double ЩЙя = 700.0;
   private static final float ЩЙ5 = 0.55F;
   private static final float ЩЙэ = 10.0F;
   private static final float ЩЙ2 = 20.0F;
   private static final float ЩЙ6 = 1.4F;
   private static final String ЩЙ8 = new String("@");
   private static final float ЩЙю = 10.0F;
   private static final String ЩЙм = new String("Keybinds");
   private static final float ЩЙь = 32.0F;
   private static final float ЩЙи = 10.0F;
   private static final float ЩЙе = -10.0F;
   private static final float ЩЙМ = 255.0F;
   private static final float ЩЙч = 32.0F;
   private static final float ЩЙп = 2.5F;
   private static final float ЩЙЫ = 10.0F;
   private static final float ЩЙ诶 = 13.0F;
   private static final float ЩЙБ = 2.5F;
   private static final float ЩЙ西 = 10.0F;
   private static final float ЩЙК = 3.0F;
   private static final float ЩЙ弟 = 0.01F;
   private static final String ЩЙО = new String("Двойной клик — настроить заголовок");
   private static final float ЩЙВ = 12.0F;
   private static final float ЩЙЬ = 20.0F;
   private static final float ЩЙУ = 0.5F;
   private static final float ЩЙб = 0.5F;
   private static final float ЩЙС = 6.0F;
   private static final float ЩЙд = 6.0F;
   private static final float ЩЙИ = 255.0F;
   private static final float ЩЙ9 = 5.0F;
   private static final float ЩЙк = 0.55F;
   private static final float ЩЙ3 = 4.0F;
   private static final int ЩЙ衣 = 16777215;
   private static final float ЩЙХ = 0.95F;
   private static final long ЩЙ1 = 450L;
   private static final long ЩЙн = 450L;
   private static final float ЩЙ_ = 13.0F;
   private static final float ЩЙ0 = 20.0F;
   private static final float ЩЙу = 34.0F;
   private static final String ЩЙI = new String("Keybinds");
   private static final float ЩЙы = 15.0F;
   private static final float ЩЙш = 10.0F;
   private static final float ЩЙц = -10.0F;
   private static final float ЩФЕ = 15.0F;
   private static final float ЩФЗ = 15.0F;

   public void method_34_427(HudRenderEvent var1) {
      if (!DimasikClient.getInstance().getManagers().getModules().getHud().getElementsSetting().isSelected(ЩЙП)) {
         this.п(0.0F);
         this.О(0.0F);
      } else {
         List<KeybindsHud.DisplayBinding> var2 = this.method_34_42c();
         boolean var3 = MC.gui.screen() instanceof ChatScreen || !var2.isEmpty();
         this.ЗЗ.update(var3 ? 1.0F : 0.0F);
         if (!var3 && this.ЗЗ.getValue() <= 0.001F) {
            this.Н0.clear();
            this.п(0.0F);
            this.О(0.0F);
         } else {
            float var4 = 0.0F;
            float var5 = 0.0F;
            float var6 = 0.0F;

            for (KeybindsHud.DisplayBinding var8 : var2) {
               var4 = Math.max(var4, SdfFonts.medium().getRenderer().getWidth(var8.name(), 13.0F, 0.0F));
               var5 = Math.max(var5, SdfFonts.medium().getRenderer().getWidth(KeyDisplayNames.getLabel(var8.key()), 13.0F, 0.0F));
               var6 = Math.max(var6, SdfFonts.medium().getRenderer().getWidth(var8.icon(), 13.0F, 0.0F));
            }

            float var37 = Math.max(110.0F, var4 + var5 + var6 + 50.0F);
            float var38 = var2.isEmpty() ? 36.0F : 36.0F + (float)var2.size() * 20.0F + 7.0F;
            this.А1 = var2.size();
            this.Ец.update(var37);
            this.ЗЕ.update(var38);
            this.п(this.Ец.getValue());
            this.О(this.ЗЕ.getValue());
            float var9 = this.method_435__float();
            float var10 = this.method_41c__float();
            boolean var11 = MC.gui.screen() == null || MC.gui.screen() instanceof ChatScreen;
            boolean var12 = var11
               && ScreenProjection.containsPoint(
                  (double)var1.getMouseX(), (double)var1.getMouseY(), (double)var9, (double)var10, (double)this.уе(), (double)this.у诶()
               );
            if (this.лУ && var11) {
               float var13 = var10 + this.у诶() * 0.5F + (float)(this.лб ? -4 : 4) * this.method_419__float();
               boolean var14 = var1.getMouseY() > var13;
               if (var14 != this.лб) {
                  this.method_34_44c(var14);
               }
            }

            this.За.update(!var2.isEmpty() && this.лб ? 1.0F : 0.0F);
            this.Зх.update((float)this.А1);
            this.Зс.update(var12 && this.лЬ && this.Щ(var1.getMouseY(), var10) ? 1.0F : 0.0F);
            this.ЗН.update(this.лЬ ? 1.0F : 0.0F);
            HudLayout var39 = DimasikClient.getInstance().getManagers().getHudLayout();
            boolean var40 = var39 != null && var39.method_49__boolean(this);
            this.ЗЩ.update(var12 && !this.лЬ && !var40 && !this.лУ ? 1.0F : 0.0F);
            GuiRenderContext.setOpacity(255.0F * this.ЗЗ.getValue());
            this.зШ();
            GuiDrawing.beginBatch(SdfFonts.medium(), SdfFonts.icons());

            try {
               GuiDrawing.drawThemedPanel(var9, var10, this.Ец.getValue(), this.ЗЕ.getValue(), 12.0F);
               float var15 = this.Зх.getValue() * 20.0F;
               float var16 = var2.isEmpty() ? 0.0F : this.За.getValue();
               float var17 = this.Зс.getValue();
               float var18 = (float)Math.sin((double)System.currentTimeMillis() / 300.0) * 1.2F * var17;
               float var19 = this.ЗЕ.getValue() - 1.9F * (9.0F + SdfFonts.medium().getRenderer().getTextVerticalCenter(ЩЙO, 14.0F));
               float var20 = var10 + 8.0F + var16 * var19 + var18;
               float var21 = var10 + 9.0F + var16 * var19;
               float var22 = var10 + 33.0F + var16 * (var15 - 19.0F);
               float var23 = 36.0F + var16 * -26.0F;
               ThemePanelPlacementEditor.и(var9, var21 - 9.0F, this.Ец.getValue(), this.ЗН.getValue(), var17, this.лУ);
               float var24 = Math.clamp((this.ЗЕ.getValue() - 33.0F) / 10.0F, 0.0F, 1.0F);
               if (var24 > 0.01F) {
                  int var25 = ColorUtils.withOpacity(
                     ColorUtils.lerpRgba(
                        ThemeEditor.Я(ThemeColorRole.MAIN),
                        ThemeEditor.Я(ThemeColorRole.MAIN_TWO),
                        0.5F + 0.5F * (float)Math.sin((double)System.currentTimeMillis() / 700.0)
                     ),
                     0.55F * var24
                  );
                  int var26 = ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.MAIN), 0.0F);
                  GuiDrawing.drawRoundedRect(
                     var9 + 10.0F, var22, this.Ец.getValue() - 20.0F, 1.4F, new Vector4f(0.0F), new Vector4i(var26, var25, var25, var26)
                  );
               }

               GuiDrawing.drawText(SdfFonts.icons(), ЩЙ8, var9 + 10.0F, var20, 16, ThemeEditor.Я(ThemeColorRole.MAIN));
               GuiDrawing.drawText(SdfFonts.medium(), ЩЙм, var9 + 32.0F, var21, 14, ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT));
               ArrayList var41 = new ArrayList();

               for (int var42 = 0; var42 < var2.size(); var42++) {
                  KeybindsHud.DisplayBinding var27 = var2.get(var42);
                  final int index = var42;
                  TimedAnimation[] var29 = this.Н0
                     .computeIfAbsent(
                        var27,
                        var2x -> new TimedAnimation[]{
                              new TimedAnimation(0.0F, 15.0F),
                              new TimedAnimation(this.лб ? 10.0F : -10.0F, 15.0F),
                              new TimedAnimation((float)(index * 20), 15.0F)
                           }
                     );
                  var29[0].update(1.0F);
                  var29[1].update(0.0F);
                  float var30 = (float)(var42 * 20);
                  var29[2].update(var30);
               }

               for (Entry var45 : this.Н0.entrySet()) {
                  if (!var2.contains(var45.getKey())) {
                     TimedAnimation[] var47 = (TimedAnimation[])var45.getValue();
                     var47[0].update(0.0F);
                     var47[1].update(this.лб ? 10.0F : -10.0F);
                     if (var47[0].isFinished() && var47[1].isFinished()) {
                        var41.add((KeybindsHud.DisplayBinding)var45.getKey());
                     }
                  }
               }

               var41.forEach(this.Н0::remove);

               for (Entry var46 : this.Н0.entrySet()) {
                  KeybindsHud.DisplayBinding var48 = (KeybindsHud.DisplayBinding)var46.getKey();
                  TimedAnimation[] var49 = (TimedAnimation[])var46.getValue();
                  float var50 = var49[0].getValue();
                  if (!(var50 <= 0.0F) || !var49[0].isFinished()) {
                     float var31 = var10 + var23 + var49[2].getValue();
                     String var32 = KeyDisplayNames.getLabel(var48.key());
                     float var33 = var49[1].getValue();
                     GuiRenderContext.setOpacity(var50 * 255.0F);
                     GuiDrawing.drawText(SdfFonts.medium(), var48.name(), var9 + 32.0F, var31 + 2.5F + var33, 13, ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT));
                     GuiDrawing.drawText(
                        SdfFonts.medium(),
                        var32,
                        var9 + this.Ец.getValue() - 10.0F - SdfFonts.medium().getRenderer().getWidth(var32, 13.0F, 0.0F),
                        var31 + 2.5F + var33,
                        13,
                        ThemeEditor.Я(ThemeColorRole.WINDOW_SUR_TEXT)
                     );
                     GuiDrawing.drawText(SdfFonts.icons(), var48.icon(), var9 + 10.0F, var31 + 3.0F + var33, 13, ThemeEditor.Я(ThemeColorRole.MAIN));
                     GuiRenderContext.resetOpacity();
                  }
               }

               this.п(var9, var10, this.Ец.getValue(), this.ЗЕ.getValue());
            } finally {
               GuiDrawing.endBatch(SdfFonts.medium(), SdfFonts.icons());
               GuiRenderContext.resetOpacity();
               this.зЯ();
            }
         }
      }
   }

   public KeybindsHud() {
      super(ЩЭ0, 239.0F, 820.0F, 120.0F, 35.0F);
   }

   @Override
   public void о(float var1) {
      if (this.лб && !Float.isNaN(this.АЦ)) {
         this.АЦ = var1 + this.у诶();
      }

      super.о(var1);
   }

   public boolean 衣_() {
      return this.лЬ;
   }

   private void М(List<Module> var1, long var2) {
      this.Н6.clear();
      this.Ну.clear();
      this.Н8 = List.copyOf(var1);
      this.必9 = var2;

      for (Module var5 : var1) {
         this.Ну.put(var5, var5.getMutableSettings().size());
         if (var5.getKeyBinding().getKeyCode() != -1) {
            this.Н6
               .add(
                  new KeybindsHud.BindingSource(
                     var5,
                     null,
                     new KeybindsHud.DisplayBinding(
                        "module:" + var5.getName(), var5.getName(), var5.getCategory().getIconGlyph(), var5.getKeyBinding().getKeyCode()
                     )
                  )
               );
         }

         for (Setting var7 : var5.getMutableSettings()) {
            if (var7 instanceof BooleanSetting) {
               BooleanSetting var8 = (BooleanSetting)var7;
               int var9 = var8.getBinding().getKeyCode();
               if (var9 >= 0) {
                  this.Н6
                     .add(
                        new KeybindsHud.BindingSource(
                           var5,
                           var8,
                           new KeybindsHud.DisplayBinding(
                              "checkbox:" + var5.getName() + ":" + var8.getName(), var8.getName(), var5.getCategory().getIconGlyph(), var9
                           )
                        )
                     );
               }
            }
         }
      }
   }

   @Override
   public float method_49__float() {
      return this.лб && !Float.isNaN(this.АЦ) ? this.必(this.АЦ - this.у诶()) : super.method_49__float();
   }

   private void method_34_44c(boolean var1) {
      if (this.лб != var1) {
         if (var1) {
            this.АЦ = this.method_49__float() + this.у诶();
         } else {
            super.о(this.method_49__float());
            this.АЦ = Float.NaN;
         }

         this.лб = var1;
      }
   }

   @Override
   public void releaseMouse() {
      this.лУ = false;
   }

   @Override
   public boolean mouseClicked(float var1, float var2, int var3) {
      if (var3 == 0 && this.мБ()) {
         float var4 = this.method_435__float();
         float var5 = this.method_41c__float();
         float var6 = this.уе();
         float var7 = this.у诶();
         if (!ScreenProjection.containsPoint((double)var1, (double)var2, (double)var4, (double)var5, (double)var6, (double)var7)) {
            return false;
         } else {
            long var8 = System.currentTimeMillis();
            if (this.лЬ) {
               if (var8 - this.必к <= 450L) {
                  this.closeInteractions();
                  return true;
               } else if (this.Щ(var2, var5)) {
                  this.лУ = true;
                  this.必к = var8;
                  return true;
               } else {
                  this.必к = var8;
                  return false;
               }
            } else if (var8 - this.必к <= 450L) {
               DimasikClient.getInstance().getManagers().getHudLayout().method_49__void(this);
               this.лЬ = true;
               this.必к = 0L;
               return true;
            } else {
               this.必к = var8;
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private List<KeybindsHud.DisplayBinding> method_34_42c() {
      ModuleRegistry var1 = DimasikClient.getInstance().getManagers().getModules();
      long var2 = KeyBinding.getRevision();
      boolean var4 = this.必9 != var2 || !this.Н8.equals(var1);
      if (!var4) {
         for (Module var6 : var1) {
            if (this.Ну.get(var6) != var6.getMutableSettings().size()) {
               var4 = true;
               break;
            }
         }
      }

      if (var4) {
         this.М(var1, var2);
      }

      this.Н2.clear();

      for (KeybindsHud.BindingSource var8 : this.Н6) {
         if (var8.module().isEnabled() && (var8.setting() == null || var8.setting().getValue())) {
            this.Н2.add(var8.item());
         }
      }

      return this.Н2;
   }

   public void method_34_41e(HudRenderEvent var1) {
      HudLayout var2 = DimasikClient.getInstance().getManagers().getHudLayout();
      this.Н.必(var1, this, ЩЙI, this.лЬ, this.лУ, this.лб, var2 != null && var2.method_49__boolean(this));
   }

   @Override
   public float method_41c__float() {
      return this.лб && !Float.isNaN(this.АЦ) ? this.必(this.必(this.АЦ - this.у诶()) + HudObstacleAvoidance.getElementYOffset(this)) : super.method_41c__float();
   }

   @Override
   public void closeInteractions() {
      this.лЬ = false;
      this.лУ = false;
      this.必к = 0L;
      this.Н.ГI();
   }

   public boolean п(float var1, float var2, int var3) {
      if (this.лЬ && this.мБ()) {
         ThemePanelPlacementEditor.PlacementMode var4 = this.Н.必(var1, var2, var3);
         if (var4 == ThemePanelPlacementEditor.PlacementMode.NONE) {
            return false;
         } else {
            if (var4 == ThemePanelPlacementEditor.PlacementMode.TOP || var4 == ThemePanelPlacementEditor.PlacementMode.BOTTOM) {
               this.method_34_44c(var4 == ThemePanelPlacementEditor.PlacementMode.BOTTOM);
               this.лУ = false;
               this.必к = 0L;
            } else if (var4 == ThemePanelPlacementEditor.PlacementMode.DONE) {
               this.closeInteractions();
            }

            return true;
         }
      } else {
         return false;
      }
   }

   private boolean Щ(float var1, float var2) {
      float var3 = this.м(var1);
      return this.лб && this.А1 > 0 ? var3 >= var2 + 13.0F + (float)this.А1 * 20.0F : var3 <= var2 + 34.0F;
   }

   private void п(float var1, float var2, float var3, float var4) {
      float var5 = this.ЗЩ.getValue();
      if (!(var5 <= 0.01F) && !this.лЬ) {
         String var6 = ЩЙО;
         float var7 = 12.0F;
         float var8 = SdfFonts.medium().getRenderer().getWidth(var6, var7, 0.0F);
         float var9 = 20.0F;
         float var10 = (float)MC.getWindow().getScreenWidth();
         float var11 = (float)MC.getWindow().getScreenHeight();
         float var12 = Math.clamp(var1 + var3 * 0.5F - var8 * 0.5F, 2.0F, Math.max(2.0F, var10 - var8 - 2.0F));
         float var13 = var2 + var4 + 6.0F;
         if (var13 + var9 > var11) {
            var13 = var2 - var9 - 6.0F;
         }

         var13 = Math.clamp(var13, 2.0F, Math.max(2.0F, var11 - var9 - 2.0F));
         GuiRenderContext.setOpacity(var5 * 255.0F * this.ЗЗ.getValue());
         GuiDrawing.drawText(SdfFonts.medium(), var6, var12 + 1.0F, var13 + 5.0F, (int)var7, ColorUtils.withOpacity(0, 0.55F));
         GuiDrawing.drawText(SdfFonts.medium(), var6, var12, var13 + 4.0F, (int)var7, ColorUtils.withOpacity(16777215, 0.95F));
         GuiRenderContext.resetOpacity();
      }
   }

   private static record BindingSource(Module module, BooleanSetting setting, KeybindsHud.DisplayBinding item) {
   }

   private static record DisplayBinding(String id, String name, String icon, int key) {
   }
}
