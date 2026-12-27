package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class NotificationOverlay extends ClientService implements MinecraftAccess {
   private static final float Ръ = 16.0F;
   private static final String сЦы = new String("Уведомления");
   private final ArrayList<NotificationEntry> Г = new ArrayList<>(10);
   private boolean 必_;
   private final PlayerWarningTracker З = new PlayerWarningTracker();
   private final EventListener<PlayerTickEvent> playerTickEventListener = this::чм;
   private final EventListener<HudRenderEvent> hudRenderEventListener = new EventListener<HudRenderEvent>() {
      {
         Objects.requireNonNull(NotificationOverlay.this);
      }

      public void onEvent(HudRenderEvent event) {
         this.handleEvent(event);
      }

      public void handleEvent(HudRenderEvent event) {
         NotificationOverlay.this.l(event);
      }

      @Override
      public int getPriority() {
         return -90;
      }
   };
   private static final String сЦц = new String("Уведомления");
   private static final long сЦш = 3500L;
   private static final String с4Щ = new String("TNT рядом — расстояние %.1f блоков, взорвётся через %.1f сек.");
   private static final double с4Е = Double.MAX_VALUE;
   private static final double с4З = 16.0;
   private static final double с4Н = 16.0;
   private static final String с4с = new String("Уведомления");
   private static final float с4а = 20.0F;
   private static final List<NotificationEntry> З诶 = new LinkedList<>();
   private static final float с4х = 0.001F;
   private static final float с4必 = 36.0F;
   private static final float с4П = 4.0F;
   private static final float с4ф = 0.5F;
   private static final float с4л = 0.001F;
   private static final float с4Д = 36.0F;
   private static final float с4Ш = 36.0F;
   private static final float с4Р = 0.5F;

   public static void З(String var0, String var1, String var2, int var3) {
      З(var0, var1, var3);
   }

   public static void З(String var0, Component var1, int var2) {
      З(new NotificationCard(var0, var1, var2));
   }

   public static void З(String var0, Component var1, int var2, NotificationCategory var3) {
      if (З(var3)) {
         З(new NotificationCard(var0, var1, var2), var3);
      }
   }

   private void чм(PlayerTickEvent var1) {
      if (UnhookState.诶Б()) {
         this.必_ = false;
         this.З.ч必();
      } else if (MC.player != null && MC.level != null) {
         HudModule var2 = DimasikClient.getInstance().getManagers().getModules().getHud();
         if (var2.isEnabled() && var2.getElementsSetting().isSelected(сЦц)) {
            this.З.Ы(MC.player, З(NotificationCategory.ARMOR), З(NotificationCategory.EFFECTS));
            if (!З(NotificationCategory.TNT)) {
               this.必_ = false;
            } else {
               PrimedTnt var3 = null;
               double var4 = Double.MAX_VALUE;

               for (PrimedTnt var7 : MC.level.getEntitiesOfClass(PrimedTnt.class, MC.player.getBoundingBox().inflate(16.0), var0 -> true)) {
                  double var8 = (double)var7.distanceTo(MC.player);
                  if (!(var8 > 16.0) && !(var8 >= var4)) {
                     var3 = var7;
                     var4 = var8;
                  }
               }

               if (var3 == null) {
                  this.必_ = false;
               } else if (!this.必_) {
                  this.必_ = true;
                  String var10 = String.format(Locale.ROOT, Localization.translate(с4Щ), var4, (float)Math.max(0, var3.getFuse()) / 20.0F);
                  З(Component.literal(var10), new ItemStack(Items.TNT), ColorUtils.opaqueRgb(255, 55, 55), NotificationCategory.TNT);
               }
            }
         } else {
            this.必_ = false;
            this.З.ч必();
         }
      } else {
         this.必_ = false;
         this.З.ч必();
      }
   }

   private void З(NotificationEntry var1, float var2, float var3, float var4, float var5) {
      float var6 = var2 - var1.getWidth() * var4 * 0.5F;
      GuiRenderContext.pushScale(var6, var3, var4);

      try {
         var1.render(var6, var3, var5);
      } finally {
         GuiRenderContext.popTransform();
      }
   }

   public static void З(String var0, Component var1, String var2, int var3, ItemStack var4) {
      З(new NotificationCard(var0, var1, var3, var4));
   }

   public static boolean З(NotificationCategory var0) {
      if (!UnhookState.诶Б() && MC.player != null && MC.level != null) {
         ClientManagers var1 = DimasikClient.getInstance().getManagers();
         if (var1 == null) {
            return false;
         } else {
            HudModule var2 = var1.getModules().getHud();
            NotificationsHud var3 = var1.getHudLayout() == null ? null : var1.getHudLayout().method_49__NotificationsHud_h4qrvl();
            return var2.isEnabled() && var2.getElementsSetting().isSelected(сЦы) && var3 != null && var0.isEnabled(var3.getCategories());
         }
      } else {
         return false;
      }
   }

   public static void З(String var0, Component var1, String var2, int var3) {
      З(var0, var1, var3);
   }

   public static void З(String var0, String var1, int var2) {
      З(new NotificationCard(var0, var1, var2));
   }

   public static boolean Ън() {
      return !З诶.isEmpty();
   }

   private static void З(NotificationEntry var0) {
      З(var0, NotificationCategory.OTHER);
   }

   public static void З(Component var0, ItemStack var1, int var2, NotificationCategory var3) {
      if (З(var3)) {
         З(new NotificationCard("", var0, var2, var1, 3500L), var3);
      }
   }

   public void l(HudRenderEvent var1) {
      if (MC.getWindow() != null) {
         ClientManagers var2 = DimasikClient.getInstance().getManagers();
         if (var2 != null) {
            NotificationsHud var3 = var2.getHudLayout().method_49__NotificationsHud_h4qrvl();
            HudModule var4 = var2.getModules().getHud();
            if (!UnhookState.诶Б() && MC.player != null && MC.level != null && var4.isEnabled() && var4.getElementsSetting().isSelected(с4с)) {
               synchronized (З诶) {
                  З诶.removeIf(var1x -> !var1x.getCategory().isEnabled(var3.getCategories()) || var1x.isExpired() && var1x.getVisibilityAnimation().isFinished());
                  this.Г.clear();
                  this.Г.addAll(З诶);
               }

               var3.updatePreview();
               NotificationEntry var23 = var3.getPreview();
               NotificationEntry var6 = var3.getPreviousPreview();
               float var7 = var23 == null ? 0.0F : var23.getWidth();
               if (var6 != null && var6.getVisibilityAnimation().getValue() > 0.001F) {
                  var7 = Math.max(var7, var6.getWidth());
               }

               for (NotificationEntry var9 : this.Г) {
                  var7 = Math.max(var7, var9.getWidth());
               }

               int var24 = this.Г.size() + (var23 == null ? 0 : 1);
               var3.п(var7);
               var3.О(var24 == 0 ? 0.0F : (float)var24 * 36.0F - 4.0F);
               if (var24 != 0) {
                  float var25 = var3.method_419__float();
                  float var10 = var3.method_435__float() + var3.уе() * 0.5F;
                  float var11 = var3.method_41c__float();
                  float var12 = 0.0F;
                  GuiDrawing.beginBatch(SdfFonts.medium(), SdfFonts.icons());

                  try {
                     if (var23 != null) {
                        if (var6 != null && var6.getVisibilityAnimation().getValue() > 0.001F) {
                           this.З(var6, var10, var11, var25, var12);
                        }

                        this.З(var23, var10, var11, var25, var12);
                        var12 += 36.0F;
                     }

                     for (NotificationEntry var14 : this.Г) {
                        this.З(var14, var10, var11, var25, var12);
                        var12 += 36.0F;
                     }
                  } finally {
                     GuiDrawing.endBatch(SdfFonts.medium(), SdfFonts.icons());
                     ThemePanels.flushDeferredShine();
                  }
               }
            } else {
               synchronized (З诶) {
                  З诶.clear();
               }

               var3.п(0.0F);
               var3.О(0.0F);
               var3.closeInteractions();
            }
         }
      }
   }

   private static void З(NotificationEntry var0, NotificationCategory var1) {
      if (З(var1)) {
         var0.setCategory(var1);
         synchronized (З诶) {
            З诶.add(0, var0);

            for (int var3 = 10; var3 < З诶.size(); var3++) {
               З诶.get(var3).dismiss();
            }
         }
      }
   }

   public static void З(Component var0, ItemStack var1, int var2) {
      З(var0, var1, var2, NotificationCategory.OTHER);
   }
}
