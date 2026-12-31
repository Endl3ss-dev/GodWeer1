package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.network.chat.Component;
import net.minecraft.util.StringUtil;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class ReallyWorldSpecialItems implements MinecraftAccess {
   private static ReallyWorldSpecialItems З;
   private final Map<ReallyWorldSpecialItems.ProductKind, Long> Ею = new EnumMap<>(ReallyWorldSpecialItems.ProductKind.class);
   private boolean Щд;
   private static final String хТl = new String("reallyworld");
   private static final float хТо = 1000.0F;
   private static final long хТЪ = 500L;
   private static final float хТй = 1000.0F;
   private static final String хТЯ = new String("\\s+");
   private static final String хТЦ = new String(" ");

   public void эк() {
      if (this.В1() && MC.player != null && MC.gui.screen() == null) {
         ReallyWorldSpecialItems.ProductKind var1 = 必(MC.player.getMainHandItem(), ReallyWorldSpecialItems.UseMode.USE);
         if (var1 == null) {
            var1 = 必(MC.player.getOffhandItem(), ReallyWorldSpecialItems.UseMode.USE);
         }

         if (var1 != null) {
            this.method_5fc5__void(var1);
         }
      }
   }

   public List<ReallyWorldSpecialItems.CooldownEntry> method_439__List_1wvunsu() {
      ArrayList var1 = new ArrayList();
      if (this.В1() && MC.player != null) {
         long var2 = System.currentTimeMillis();

         for (ReallyWorldSpecialItems.ProductKind var7 : ReallyWorldSpecialItems.ProductKind.values()) {
            Long var8 = this.Ею.get(var7);
            if (var8 != null) {
               float var9 = (float)(var8 - var2) / 1000.0F;
               if (!(var9 <= 0.0F)) {
                  var1.add(new ReallyWorldSpecialItems.CooldownEntry(var7, Component.literal(var7.ЕГ), var9, var7.field_417__Item_14b9q8u));
               }
            }
         }

         return var1;
      } else {
         return var1;
      }
   }

   public static ReallyWorldSpecialItems 必() {
      if (З == null) {
         З = new ReallyWorldSpecialItems();
      }

      return З;
   }

   private static ReallyWorldSpecialItems.ProductKind 必(ItemStack var0, ReallyWorldSpecialItems.UseMode var1) {
      ReallyWorldSpecialItems.ProductKind var2 = 必(var0);
      return var2 != null && var2.field_417__giLXfaGuyMgwnvB9_dh5ZH99kow5jr0dW_dm9df2 == var1 ? var2 : null;
   }

   private void method_5fc5__void(ReallyWorldSpecialItems.ProductKind var1) {
      Long var2 = this.Ею.get(var1);
      long var3 = System.currentTimeMillis();
      if (var2 == null || var2 <= var3 + 500L) {
         this.Ею.put(var1, var3 + (long)(var1.Зф * 1000.0F));
      }
   }

   public static String Х2(String var0) {
      return var0 == null ? "" : var0.toLowerCase(Locale.ROOT).replace('ё', 'е').replaceAll(хТЯ, хТЦ).trim();
   }

   private ReallyWorldSpecialItems() {
   }

   public void эЪ() {
      if (this.В1()) {
         this.method_5fc5__void(ReallyWorldSpecialItems.ProductKind.BLOOD_BALL);
      }
   }

   public void э_() {
      if (this.В1() && MC.player != null) {
         boolean var1 = MC.player.isShiftKeyDown() || MC.options.keyShift.isDown();
         if (var1 && !this.Щд && MC.gui.screen() == null) {
            ReallyWorldSpecialItems.ProductKind var2 = 必(MC.player.getOffhandItem(), ReallyWorldSpecialItems.UseMode.SNEAK_OFFHAND);
            if (var2 != null) {
               this.method_5fc5__void(var2);
            }
         }

         this.Щд = var1;
         long var4 = System.currentTimeMillis();
         this.Ею.entrySet().removeIf(var2x -> var2x.getValue() <= var4);
      } else {
         this.Щд = false;
         this.Ею.clear();
      }
   }

   public static ReallyWorldSpecialItems.ProductKind 必(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = Х2(StringUtil.stripColor(var0.getHoverName().getString()));
         if (var1.isEmpty()) {
            return null;
         } else {
            for (ReallyWorldSpecialItems.ProductKind var5 : ReallyWorldSpecialItems.ProductKind.values()) {
               if (var0.getItem() == var5.field_417__Item_14b9q8u && var5.б(var1)) {
                  return var5;
               }
            }

            return null;
         }
      } else {
         return null;
      }
   }

   public boolean В1() {
      if (MC.getConnection() == null) {
         return false;
      } else {
         ServerData var1 = MC.getConnection().getServerData();
         return var1 != null && var1.ip != null ? var1.ip.toLowerCase(Locale.ROOT).contains(хТl) : false;
      }
   }

   public boolean method_5fc5__boolean(ReallyWorldSpecialItems.ProductKind var1) {
      if (var1 != null && this.В1()) {
         Long var2 = this.Ею.get(var1);
         return var2 != null && var2 > System.currentTimeMillis();
      } else {
         return false;
      }
   }

   public boolean method_32(Item var1) {
      if (!this.В1()) {
         return false;
      } else {
         long var2 = System.currentTimeMillis();

         for (ReallyWorldSpecialItems.ProductKind var7 : ReallyWorldSpecialItems.ProductKind.values()) {
            if (var7.field_417__Item_14b9q8u == var1) {
               Long var8 = this.Ею.get(var7);
               if (var8 != null && var8 > var2) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   public static record CooldownEntry(ReallyWorldSpecialItems.ProductKind item, Component name, float remaining, Item icon) {
   }

   public static enum ProductKind {
      BLOOD_BALL("Шар крови", Items.PLAYER_HEAD, ReallyWorldSpecialItems.UseMode.SNEAK_OFFHAND, 90.0F),
      TRAP("Ловушка", Items.HEART_OF_THE_SEA, ReallyWorldSpecialItems.UseMode.USE, 60.0F),
      ENDER_TRAP("Эндер Ловушка", Items.HEART_OF_THE_SEA, ReallyWorldSpecialItems.UseMode.USE, 60.0F),
      ANTI_FLIGHT("Анти Полет", Items.FIREWORK_STAR, ReallyWorldSpecialItems.UseMode.SNEAK_OFFHAND, 1800.0F),
      DARK_PULSE("Тёмный Пульс", Items.FIREWORK_STAR, ReallyWorldSpecialItems.UseMode.SNEAK_OFFHAND, 180.0F),
      STONE_TRAP("Каменная ловушка", Items.FIREWORK_STAR, ReallyWorldSpecialItems.UseMode.USE, 90.0F, true),
      HELL_TRAP("Адская ловушка", Items.NETHERITE_SCRAP, ReallyWorldSpecialItems.UseMode.USE, 120.0F, true);

      private final String ЕГ;
      private final String Ет;
      private final Item field_417__Item_14b9q8u;
      private final ReallyWorldSpecialItems.UseMode field_417__giLXfaGuyMgwnvB9_dh5ZH99kow5jr0dW_dm9df2;
      private final float Зф;
      private final boolean Ер;

      private ProductKind(String var3, Item var4, ReallyWorldSpecialItems.UseMode var5, float var6) {
         this(var3, var4, var5, var6, false);
      }

      private ProductKind(String var3, Item var4, ReallyWorldSpecialItems.UseMode var5, float var6, boolean var7) {
         this.ЕГ = var3;
         this.Ет = ReallyWorldSpecialItems.Х2(var3);
         this.field_417__Item_14b9q8u = var4;
         this.field_417__giLXfaGuyMgwnvB9_dh5ZH99kow5jr0dW_dm9df2 = var5;
         this.Зф = var6;
         this.Ер = var7;
      }

      private boolean б(String var1) {
         return this.Ер ? var1.contains(this.Ет) : var1.equals(this.Ет);
      }

      public String lУ() {
         return this.ЕГ;
      }

      public Item method_428__Item_14b9q8u() {
         return this.field_417__Item_14b9q8u;
      }

      public ReallyWorldSpecialItems.UseMode method_428__giLXfaGuyMgwnvB9_dh5ZH99kow5jr0dW_dm9df2() {
         return this.field_417__giLXfaGuyMgwnvB9_dh5ZH99kow5jr0dW_dm9df2;
      }
   }

   public static enum UseMode {
      USE,
      SNEAK_OFFHAND;
   }
}
