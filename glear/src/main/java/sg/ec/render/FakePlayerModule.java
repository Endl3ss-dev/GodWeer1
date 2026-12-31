package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.authlib.GameProfile;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.item.ItemStack;

public final class FakePlayerModule extends Module {
   private static final String MODULE_NAME = new String("FakePlayer");
   private final Map<String, RemotePlayer> ЗД = new LinkedHashMap<>();
   private final EventListener<PlayerTickEvent> playerTickEventListener = this::Ч必;
   private ClientLevel field_37;
   private boolean са;
   private int фъ = 1;
   private static final String MODULE_DESCRIPTION = new String("Создаёт и настраивает несколько фейковых игроков");
   private static final String НЪн = new String("[^A-Za-z0-9_]");
   private static final EquipmentSlot[] с = new EquipmentSlot[]{
      EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET, EquipmentSlot.MAINHAND, EquipmentSlot.OFFHAND
   };
   private static int фЛ = -1;

   private String Чи(String var1) {
      if (var1 != null && !var1.isBlank()) {
         String var2 = var1.trim().replaceAll(НЪн, "");
         return var2.isEmpty() ? null : var2.substring(0, Math.min(16, var2.length()));
      } else {
         return null;
      }
   }

   private void Ч必(PlayerTickEvent var1) {
      if (!this.ЗД.isEmpty()) {
         if (MC.level != null && this.field_37 == MC.level) {
            this.ЗД.entrySet().removeIf(var0 -> var0.getValue() == null || var0.getValue().isRemoved());
         } else {
            this.ЫД();
         }
      }
   }

   public boolean ЧO(String var1) {
      RemotePlayer var2 = this.У(var1);
      if (var2 != null && MC.player != null) {
         this.Ы(var2);
         return true;
      } else {
         return false;
      }
   }

   public RemotePlayer У(String var1) {
      String var2 = this.ЧЯ(var1);
      return var2 == null ? null : this.ЗД.get(var2);
   }

   private RemotePlayer method_31(String var1) {
      UUID var2 = UUID.nameUUIDFromBytes(("dimasik-fake:" + var1).getBytes(StandardCharsets.UTF_8));
      RemotePlayer var3 = new RemotePlayer(MC.level, new GameProfile(var2, var1));

      while (MC.level.getEntity(фЛ) != null) {
         фЛ--;
      }

      var3.setId(фЛ--);
      var3.snapTo(MC.player.getX(), MC.player.getY(), MC.player.getZ(), MC.player.getYRot(), MC.player.getXRot());
      var3.yHeadRot = MC.player.yHeadRot;
      var3.yBodyRot = MC.player.yBodyRot;
      var3.setHealth(MC.player.getHealth());
      var3.setAbsorptionAmount(MC.player.getAbsorptionAmount());
      this.Ы(var3);
      MC.level.addEntity(var3);
      this.ЗД.put(this.ЧЯ(var1), var3);
      this.field_37 = MC.level;
      return var3;
   }

   public int ЫД() {
      int var1 = this.ЗД.size();

      for (RemotePlayer var3 : this.ЗД.values()) {
         if (var3 != null && !var3.isRemoved()) {
            var3.remove(RemovalReason.DISCARDED);
         }
      }

      this.ЗД.clear();
      this.field_37 = null;
      return var1;
   }

   private void Ы(RemotePlayer var1) {
      var1.getInventory().replaceWith(MC.player.getInventory());

      for (EquipmentSlot var5 : с) {
         var1.setItemSlot(var5, MC.player.getItemBySlot(var5).copy());
      }
   }

   private String У6() {
      String var1;
      do {
         var1 = "FakePlayer" + this.фъ++;
      } while (this.У(var1) != null);

      return var1;
   }

   public List<String> Ч8() {
      ArrayList var1 = new ArrayList();

      for (RemotePlayer var3 : this.ЗД.values()) {
         var1.add(var3.getGameProfile().name());
      }

      return List.copyOf(var1);
   }

   @Override
   public void onDisable() {
      this.ЫД();
      super.onDisable();
   }

   public boolean Ч诶(String var1) {
      String var2 = this.ЧЯ(var1);
      if (var2 == null) {
         return false;
      } else {
         RemotePlayer var3 = this.ЗД.remove(var2);
         if (var3 == null) {
            return false;
         } else {
            var3.remove(RemovalReason.DISCARDED);
            return true;
         }
      }
   }

   @Override
   public void onEnable() {
      if (!this.са && this.ЗД.isEmpty() && MC.player != null && MC.level != null) {
         this.method_31(this.У6());
      }

      this.са = false;
      super.onEnable();
   }

   private String ЧЯ(String var1) {
      String var2 = this.Чи(var1);
      return var2 == null ? null : var2.toLowerCase(Locale.ROOT);
   }

   public FakePlayerModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
   }

   public boolean Ы(String var1, EquipmentSlot var2, ItemStack var3) {
      RemotePlayer var4 = this.У(var1);
      if (var4 != null && var2 != null && var3 != null) {
         var4.setItemSlot(var2, var3.copy());
         return true;
      } else {
         return false;
      }
   }

   public boolean Ы(String var1, ItemStack var2) {
      RemotePlayer var3 = this.У(var1);
      return var3 != null && var2 != null && !var2.isEmpty() ? var3.addItem(var2.copy()) : false;
   }

   public RemotePlayer Ы(String var1) {
      if (MC.player != null && MC.level != null) {
         if (!this.isEnabled()) {
            this.са = true;
            this.enable();
         }

         String var2 = this.Чи(var1);
         if (var2 == null) {
            var2 = this.У6();
         }

         return this.У(var2) != null ? null : this.method_31(var2);
      } else {
         return null;
      }
   }
}
