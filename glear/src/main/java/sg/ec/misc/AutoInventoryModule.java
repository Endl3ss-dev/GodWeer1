package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.HashedStack;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.util.StringUtil;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemLore;

public final class AutoInventoryModule extends Module {
   private static final String MODULE_NAME = new String("AutoInventory");
   private static final String MODULE_DESCRIPTION = new String("Автоматически собирает инвентарь");
   private static final long аШ = 100L;
   private static final long аР = 0L;
   private static final long аз = 0L;
   private static final int лl = 0;
   private final AutoInventoryModule.DurabilityEntry[][] field_417__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2kArray2 = new AutoInventoryModule.DurabilityEntry[2][36];
   private final ModeSetting serverSetting;
   private final ActionSetting openPanelSetting;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private AutoInventoryModule.PurchasePhase field_417__AutoInventoryModule_yzCsKftZX6WuVhIz_wpgjwo;
   private AutoInventoryModule.DurabilityEntry field_417__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2k;
   private long ар;
   private int ло;
   private int лЪ;
   private final List<AutoInventoryModule.PurchaseEntry> За;
   private final List<AutoInventoryModule.PurchaseState> Зс;
   private final List<AutoInventoryModule.ScanGroup> Зх;
   private boolean ха;
   private AutoInventoryModule.PurchaseState Щ;
   private int лй;
   private final List<AutoInventoryModule.AuctionPage> З必;
   private AutoInventoryModule.AuctionPage field_417__AutoInventoryModule_avLeJOdgOUUjeASl_sb20d9;
   private final Map<String, Integer> Зщ;
   private final Map<String, Integer> З7;
   private int лЯ;
   private int лЦ;
   private int л4;
   private long аГ;
   private static final String ЩШБ = new String("Сервер");
   private static final String ЩШ西 = new String("Funtime 1.21");
   private static final String ЩШК = new String("Открыть панель");
   private static final String ЩШ9 = new String("������������� �������");
   private static final String ЩШ3 = new String("������� ��������");
   private static final long ЩШ弟 = 1000L;
   private static final long ЩШО = 3500L;
   private static final long ЩШВ = 100L;
   private static final long ЩШЬ = 300L;
   private static final long ЩШУ = 100L;
   private static final long ЩШб = 300L;
   private static final long ЩШС = 100L;
   private static final long ЩШд = 1500L;
   private static final long ЩШИ = 5000L;
   private static final String ЩШI = new String("следующая страница");
   private static final long ЩШк = 100L;
   private static final String ЩШы = new String("следующая страница");
   private static final long ЩШ衣 = 100L;
   private static final long ЩШХ = 300L;
   private static final long ЩШ1 = 3000L;
   private static final long ЩШн = 700L;
   private static final float ЩШ_ = 0.5F;
   private static final long ЩШ0 = Long.MAX_VALUE;
   private static final long ЩШу = Long.MAX_VALUE;
   private static final String ЩШш = new String("предыдущая страница");
   private static final String ЩРЕ = new String("подтверждение покупки");
   private static final String ЩРЗ = new String("подозрительная цена");
   private static final long ЩШц = Long.MAX_VALUE;
   private static final String ЩРН = new String("купить");
   private static final String ЩРЩ = new String("подтвердить");
   private static final String ЩРа = new String("[������]");
   private static final String ЩРс = new String("�������");
   private static final String ЩРх = new String("[★]");
   private static final String ЩР必 = new String("[⚡]");
   private static final String ЩРП = new String("xxx");
   private static final String ЩРф = new String("[^\\p{L}\\p{N}$¤]+");
   private static final String ЩРл = new String(" ");
   private static final String ЩРШ = new String(" ");
   private static final String ЩРР = new String(",");
   private static final long ЩРД = Long.MAX_VALUE;
   private static final String ЩРз = new String(" ");
   private static final String ЩРр = new String("\\s+");
   private static final String ЩРГ = new String(" ");
   private static final String ЩРт = new String("HolyWorld");
   private static final String ЩРг = new String("Name");
   private static final String ЩРЖ = new String("Enabled");
   private static final float ЩРА = 0.5F;
   private static final String ЩРЭ = new String("Scan");
   private static final String ЩРЙ = new String("Count");
   private static final String ЩРФ = new String("Loadout");
   private static final String ЩРЮ = new String("Name");
   private static final String ЩРъ = new String("Name");
   private static final String ЩРЛ = new String("Scan");
   private static final String ЩРO = new String("Count");
   private static final String ЩРТ = new String("Items");
   private static final String ЩРЧ = new String("Presets");
   private static final String ЩРв = new String("Loadout");
   private static final String ЩРж = new String("Loadout");
   private static final String ЩРщ = new String("Loadout");
   private static final String ЩР7 = new String("Name");
   private static final String ЩРl = new String("Name");
   private static final String ЩРо = new String("Enabled");
   private static final String ЩРЪ = new String("Enabled");
   private static final String ЩРй = new String("Scan");
   private static final String ЩРЯ = new String("Scan");
   private static final String ЩРЦ = new String("Count");
   private static final String ЩР4 = new String("Count");
   private static final String ЩРя = new String("Presets");
   private static final String ЩР5 = new String("Presets");
   private static final String ЩРэ = new String("Presets");
   private static final String ЩР2 = new String("Name");
   private static final String ЩР6 = new String("Items");
   private static final String ЩР8 = new String("Items");
   private static final String ЩРю = new String("Items");
   private static final String ЩРм = new String("Name");
   private static final String ЩРь = new String("Name");
   private static final String ЩРи = new String("Scan");
   private static final String ЩРе = new String("Scan");
   private static final String ЩРМ = new String("Count");
   private static final String ЩРч = new String("Count");
   private static final String ЩРп = new String("Name");
   private static final String ЩРЫ = new String("Funtime 1.21");
   private static final String ЩР诶 = new String("(?:\\$|¤)\\s*(?:Цена:?\\s*)?([0-9][\\d, ]*)");
   private static final String ЩРБ = new String("(\\d+)\\s*/\\s*(\\d+)");
   private static final Pattern и = Pattern.compile(ЩР诶);
   private static final Pattern е = Pattern.compile(ЩРБ);

   private boolean O(AbstractContainerMenu var1, AutoInventoryModule.DurabilityEntry var2, long var3) {
      int[] var5 = this.method_8bf6__intArray1();
      if (var5 == null) {
         return false;
      } else {
         int sx = var5[0];
         int sxx = Math.min(4, var5[1]);
         if (this.field_417__AutoInventoryModule_avLeJOdgOUUjeASl_sb20d9 == null) {
            boolean sxxx = this.З必.stream().anyMatch(var1x -> var1x.page() == sx);
            if (!sxxx) {
               int sxxxx = Math.min(45, this.о(var1));

               for (int sxxxxx = 0; sxxxxx < sxxxx; sxxxxx++) {
                  ItemStack sxxxxxx = var1.getSlot(sxxxxx).getItem();
                  if (this.Ы(sxxxxxx) && this.O(var2, sxxxxxx) && sxxxxxx.getCount() <= var2.count()) {
                     long sxxxxxxx = FuntimeItemCatalog.getPrice(sxxxxxx);
                     if (sxxxxxxx > 0L) {
                        this.З必.add(new AutoInventoryModule.AuctionPage(sx, sxxxxxxx));
                     }
                  }
               }
            }

            if (sx < sxx) {
               if (this.method_4f__boolean(var1, ЩШI)) {
                  this.ар = var3;
               }

               return true;
            }

            this.field_417__AutoInventoryModule_avLeJOdgOUUjeASl_sb20d9 = this.З必
               .stream()
               .min((var0, var1x) -> Long.compare(var0.price(), var1x.price()))
               .orElse(null);
            if (this.field_417__AutoInventoryModule_avLeJOdgOUUjeASl_sb20d9 == null) {
               this.З必.clear();
               return false;
            }
         }

         if (sx != this.field_417__AutoInventoryModule_avLeJOdgOUUjeASl_sb20d9.page()) {
            if (this.method_4f__boolean(var1, sx < this.field_417__AutoInventoryModule_avLeJOdgOUUjeASl_sb20d9.page() ? ЩШы : ЩШш)) {
               this.ар = var3;
            }

            return true;
         } else {
            int sxxxx = Math.min(45, this.о(var1));
            int sxxxxxx = -1;
            long sxxxxxxx = Long.MAX_VALUE;

            for (int sxxxxxxxx = 0; sxxxxxxxx < sxxxx; sxxxxxxxx++) {
               ItemStack sxxxxxxxxx = var1.getSlot(sxxxxxxxx).getItem();
               if (this.Ы(sxxxxxxxxx) && this.O(var2, sxxxxxxxxx) && sxxxxxxxxx.getCount() <= var2.count()) {
                  long sxxxxxxxxxx = FuntimeItemCatalog.getPrice(sxxxxxxxxx);
                  if (sxxxxxxxxxx == this.field_417__AutoInventoryModule_avLeJOdgOUUjeASl_sb20d9.price()) {
                     this.O(sxxxxxxxxx, sxxxxxxxx, var3);
                     this.O(var1, sxxxxxxxx, ContainerInput.QUICK_MOVE);
                     this.field_417__AutoInventoryModule_yzCsKftZX6WuVhIz_wpgjwo = AutoInventoryModule.PurchasePhase.WAIT_PURCHASE;
                     this.ар = var3;
                     return true;
                  }

                  if (sxxxxxxxxxx > 0L && sxxxxxxxxxx < sxxxxxxx) {
                     sxxxxxxx = sxxxxxxxxxx;
                     sxxxxxx = sxxxxxxxx;
                  }
               }
            }

            if (sxxxxxx >= 0) {
               this.O(var1.getSlot(sxxxxxx).getItem(), sxxxxxx, var3);
               this.O(var1, sxxxxxx, ContainerInput.QUICK_MOVE);
               this.field_417__AutoInventoryModule_yzCsKftZX6WuVhIz_wpgjwo = AutoInventoryModule.PurchasePhase.WAIT_PURCHASE;
               this.ар = var3;
               return true;
            } else {
               this.field_417__AutoInventoryModule_avLeJOdgOUUjeASl_sb20d9 = null;
               this.З必.clear();
               return false;
            }
         }
      }
   }

   private int Г(AbstractContainerMenu var1) {
      int var2 = Math.max(0, var1.slots.size() - 36);

      for (int var3 = 0; var3 < var2; var3++) {
         Slot var4 = var1.getSlot(var3);
         if (var4.hasItem()) {
            String var5 = this.р7(var4.getItem().getHoverName().getString());
            if (var5.contains(ЩРН) || var5.contains(ЩРЩ)) {
               return var3;
            }
         }
      }

      return var2 == 27 ? 0 : this.method_4f__int(var1, ЩРа);
   }

   public void рЗ(String var1) {
      AutoInventoryModule.ScanGroup var2 = this.Зх.stream().filter(var1xx -> var1xx.method_431__String_10kvj7p().equals(var1)).findFirst().orElse(null);
      if (var2 != null) {
         for (AutoInventoryModule.PurchaseState var4 : this.р5()) {
            AutoInventoryModule.ScanSummary var5 = null;

            for (AutoInventoryModule.ScanSummary var7 : var2.method_43c__List_1wvunsu()) {
               if (var7.name().equals(var4.еН())) {
                  var5 = var7;
               }
            }

            if (var5 == null) {
               var4.К1(false);
            } else {
               var4.К1(true);
               var4.КУ(var5.scan());
               var4.Ки(var5.count());
            }
         }
      }
   }

   private void ю(int var1, long var2) {
      AutoInventoryModule.PurchaseState var4 = this.Щ;
      this.рм(var1);
      AutoInventoryModule.DurabilityEntry var5 = this.method_4f__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2k();
      if (var5 == null) {
         this.ха = false;
         if (MC.gui.screen() != null) {
            MC.player.closeContainer();
         }

         this.method_35_42a();
      } else {
         this.field_417__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2k = var5;
         if (var4 == this.Щ && this.Б衣()) {
            this.field_417__AutoInventoryModule_yzCsKftZX6WuVhIz_wpgjwo = AutoInventoryModule.PurchasePhase.WAIT_AUCTION;
            this.ар = var2;
         } else {
            if (MC.gui.screen() != null) {
               MC.player.closeContainer();
            }

            MC.player.connection.sendCommand("ah search " + this.рв(this.field_417__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2k.name()));
            this.field_417__AutoInventoryModule_yzCsKftZX6WuVhIz_wpgjwo = AutoInventoryModule.PurchasePhase.WAIT_AUCTION;
            this.ар = var2;
            this.ло = -1;
         }
      }
   }

   public AutoInventoryModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.serverSetting = new ModeSetting(ЩШБ, new SettingOption(ЩШ西));
      this.openPanelSetting = new ActionSetting(ЩШК).onAction(this::method_35_897f).method_418__ActionSetting_1k40qf3();
      this.playerTickEventListener = this::р2;
      this.field_417__AutoInventoryModule_yzCsKftZX6WuVhIz_wpgjwo = AutoInventoryModule.PurchasePhase.IDLE;
      this.ло = -1;
      this.За = new ArrayList<>();
      this.Зс = new ArrayList<>();
      this.Зх = new ArrayList<>();
      this.З必 = new ArrayList<>();
      this.Зщ = new HashMap<>();
      this.З7 = new HashMap<>();
      this.л4 = -1;
      this.addSettings(new Setting[]{this.serverSetting, this.openPanelSetting});
   }

   private boolean Ы(ItemStack var1) {
      return var1 != null && !var1.isEmpty() && !this.Я(var1);
   }

   public String ф1() {
      return this.serverSetting.getSelectedOption().getName();
   }

   public void method_35_429() {
      if (this.O9() != 0) {
         this.method_35_42a();
         this.Зщ.clear();
         this.З7.clear();

         for (AutoInventoryModule.PurchaseState var2 : this.р5()) {
            if (var2.Ыя()) {
               AutoInventoryModule.DurabilityEntry var3 = new AutoInventoryModule.DurabilityEntry(
                  var2.у(), var2.еН(), var2.Гl(), var2.у().isDamageableItem() ? 0.5F : 0.0F
               );
               this.Зщ.put(var2.еН(), this.O(var3));
            }
         }

         this.ха = true;
         this.ар = 0L;
      }
   }

   private String р7(String var1) {
      return StringUtil.stripColor(var1 == null ? "" : var1).toLowerCase(Locale.ROOT).replaceAll(ЩРр, ЩРГ).trim();
   }

   public int Oв() {
      return this.лй;
   }

   private boolean БЦ() {
      return this.serverSetting.is(ЩРЫ);
   }

   private void method_35_415() {
      this.рм(Math.max(1, this.лЯ));
   }

   private void O(AbstractContainerMenu var1, int var2, int var3) {
      MC.gameMode.handleContainerInput(var1.containerId, var2, var3, ContainerInput.PICKUP, MC.player);
   }

   public void рД(String var1) {
      if (this.Зх.removeIf(var1xx -> var1xx.method_431__String_10kvj7p().equals(var1))) {
         this.method_35_423();
      }
   }

   private void рм(int var1) {
      if (this.field_417__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2k != null) {
         var1 = Math.max(1, var1);
         if (this.Щ != null) {
            this.З7.merge(this.Щ.еН(), var1, Integer::sum);
         }

         this.За
            .add(
               new AutoInventoryModule.PurchaseEntry(
                  this.field_417__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2k.stack().copy(),
                  this.field_417__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2k.name(),
                  var1,
                  System.currentTimeMillis()
               )
            );
         this.method_35_31();
      }
   }

   private void O(AbstractContainerMenu var1, int var2, ContainerInput var3) {
      HashedStack var4 = HashedStack.create(var1.getCarried(), MC.player.connection.decoratedHashOpsGenenerator());
      MC.player
         .connection
         .send(new ServerboundContainerClickPacket(var1.containerId, var1.getStateId(), (short)var2, (byte)0, var3, Int2ObjectMaps.emptyMap(), var4));
   }

   private int O(AbstractContainerMenu var1, AutoInventoryModule.DurabilityEntry var2) {
      int var3 = Math.min(45, Math.max(0, var1.slots.size() - 36));
      int var4 = -1;
      long var5 = Long.MAX_VALUE;

      for (int var7 = 0; var7 < var3; var7++) {
         Slot var8 = var1.getSlot(var7);
         if (var8.hasItem() && this.O(var2, var8.getItem())) {
            long var9 = this.I(var8.getItem());
            if (var9 < var5) {
               var5 = var9;
               var4 = var7;
            }
         }
      }

      return var4;
   }

   private void method_35_897f() {
      if (MC.player != null) {
         if (!this.isEnabled()) {
            this.enable();
         } else {
            this.method_35_42a();
            this.ха = false;
            this.За.clear();
            if (MC.player != null) {
               MC.gui.setScreen(new AutoInventoryScreen(this));
            }
         }
      }
   }

   private long I(ItemStack var1) {
      Matcher var2 = и.matcher(this.ц(var1));
      long var3 = Long.MAX_VALUE;

      while (var2.find()) {
         try {
            var3 = Math.min(var3, Long.parseLong(var2.group(1).replace(ЩРШ, "").replace(ЩРР, "")));
         } catch (NumberFormatException var6) {
         }
      }

      return var3;
   }

   public void method_35_43a() {
      AutoInventoryModule.DurabilityEntry[] var1 = this.method_4f__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2kArray1();

      for (int var2 = 0; var2 < 36; var2++) {
         ItemStack var3 = MC.player.getInventory().getItem(var2);
         float var4 = var3.isDamageableItem() ? (float)(var3.getMaxDamage() - var3.getDamageValue()) / (float)var3.getMaxDamage() : 0.0F;
         var1[var2] = var3.isEmpty()
            ? null
            : new AutoInventoryModule.DurabilityEntry(var3.copyWithCount(1), var3.getHoverName().getString(), var3.getCount(), var4);
      }
   }

   private AutoInventoryModule.DurabilityEntry method_4f__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2k() {
      List<AutoInventoryModule.PurchaseState> var1 = this.р5();
      this.лй = 0;

      for (AutoInventoryModule.PurchaseState var3 : var1) {
         if (var3.Ыя()) {
            AutoInventoryModule.DurabilityEntry var4 = new AutoInventoryModule.DurabilityEntry(
               var3.у(), var3.еН(), var3.Гl(), var3.у().isDamageableItem() ? 0.5F : 0.0F
            );
            int var5 = this.O(var4);
            int var6 = this.Зщ.getOrDefault(var3.еН(), var5) + this.З7.getOrDefault(var3.еН(), 0);
            int var7 = Math.max(var5, var6);
            if (var7 < var4.count()) {
               this.Щ = var3;
               return new AutoInventoryModule.DurabilityEntry(var4.stack(), var4.name(), var4.count() - var7, var4.durability());
            }

            this.лй++;
         }
      }

      this.Щ = null;
      return null;
   }

   private int о(AbstractContainerMenu var1) {
      return Math.max(0, Math.min(54, var1.slots.size() - 36));
   }

   private void р2(PlayerTickEvent var1) {
      if (MC.player != null && MC.level != null && MC.gameMode != null && MC.player.connection != null) {
         long var2 = System.currentTimeMillis();
         if (!(MC.gui.screen() instanceof AutoInventoryScreen) && this.ха) {
            if (MC.player.getInventory().getFreeSlot() == -1 && this.method_4f__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2k() != null) {
               this.ха = false;
               if (MC.gui.screen() != null) {
                  MC.player.closeContainer();
               }

               this.method_35_42a();
            } else if (this.field_417__AutoInventoryModule_yzCsKftZX6WuVhIz_wpgjwo == AutoInventoryModule.PurchasePhase.IDLE) {
               if (var2 - this.ар >= 1000L) {
                  this.field_417__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2k = this.method_4f__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2k();
                  if (this.field_417__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2k == null) {
                     this.ха = false;
                     this.method_35_42a();
                  } else {
                     MC.player.connection.sendCommand("ah search " + this.рв(this.field_417__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2k.name()));
                     this.field_417__AutoInventoryModule_yzCsKftZX6WuVhIz_wpgjwo = AutoInventoryModule.PurchasePhase.WAIT_AUCTION;
                     this.ар = var2;
                  }
               }
            } else {
               if (this.field_417__AutoInventoryModule_yzCsKftZX6WuVhIz_wpgjwo == AutoInventoryModule.PurchasePhase.WAIT_PURCHASE) {
                  int var4 = this.O7();
                  if (var4 > 0) {
                     this.ю(var4, var2);
                     return;
                  }
               }

               if (!(MC.gui.screen() instanceof ContainerScreen)) {
                  if (var2 - this.ар > 3500L) {
                     this.method_39(var2);
                  }
               } else {
                  AbstractContainerMenu var10 = MC.player.containerMenu;
                  if (this.field_417__AutoInventoryModule_yzCsKftZX6WuVhIz_wpgjwo == AutoInventoryModule.PurchasePhase.WAIT_AUCTION) {
                     if (this.ло != var10.containerId) {
                        this.ло = var10.containerId;
                        this.ар = var2;
                     }

                     long var11 = this.БЦ() ? 100L : 300L;
                     if (var2 - this.ар >= var11
                        && (!this.БЦ() || this.Щ == null || !this.Щ.Ый() || !this.O(var10, this.field_417__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2k, var2))
                        )
                      {
                        int var7 = this.БЦ()
                           ? this.I(var10, this.field_417__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2k)
                           : this.O(var10, this.field_417__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2k);
                        if (var7 >= 0) {
                           ItemStack var8 = var10.getSlot(var7).getItem();
                           this.O(var8, var7, var2);
                           boolean var9 = !this.БЦ() && var8.getCount() > this.field_417__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2k.count();
                           this.лЪ = var9 ? Math.max(0, this.field_417__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2k.count() - 1) : 0;
                           if (this.БЦ()) {
                              this.O(var10, var7, ContainerInput.QUICK_MOVE);
                           } else {
                              this.O(var10, var7, var9 ? 1 : 0);
                           }

                           this.field_417__AutoInventoryModule_yzCsKftZX6WuVhIz_wpgjwo = AutoInventoryModule.PurchasePhase.WAIT_PURCHASE;
                           this.ар = var2;
                        } else if (this.БЦ() && var10.slots.size() > 49 && var2 - this.ар >= 100L) {
                           ContainerInput var12 = ThreadLocalRandom.current().nextInt(100) < 25 ? ContainerInput.QUICK_MOVE : ContainerInput.PICKUP;
                           this.O(var10, 49, var12);
                           this.ар = var2;
                        } else if (this.БЦ()) {
                           this.ар = var2;
                        } else if (this.ю(var10) && var2 - this.ар >= 300L) {
                           this.O(var10, 50, 0);
                           this.ар = var2;
                           this.ло = -1;
                        } else if (!this.ю(var10)) {
                           MC.player.closeContainer();
                           this.method_39(var2);
                        }
                     }
                  } else if (this.field_417__AutoInventoryModule_yzCsKftZX6WuVhIz_wpgjwo == AutoInventoryModule.PurchasePhase.WAIT_PURCHASE) {
                     if (this.БЦ()) {
                        if (this.诶(var10)) {
                           if (var2 - this.аГ >= 100L && var10.slots.size() > 1) {
                              this.O(var10, 1, ContainerInput.QUICK_MOVE);
                              this.аГ = var2;
                           }
                        } else if (this.Б衣()) {
                           if (var2 - this.ар > 1500L) {
                              this.method_35_31();
                              this.field_417__AutoInventoryModule_yzCsKftZX6WuVhIz_wpgjwo = AutoInventoryModule.PurchasePhase.WAIT_AUCTION;
                              this.ар = var2;
                           }
                        } else if (var2 - this.ар > 5000L) {
                           if (MC.gui.screen() != null) {
                              MC.player.closeContainer();
                           }

                           this.method_35_31();
                           this.method_39(var2);
                        }
                     } else {
                        String var5 = this.р7(MC.gui.screen().getTitle().getString());
                        if (this.БЦ() && var5.contains(ЩШ9)) {
                           if (var2 - this.ар >= 100L) {
                              int var6 = this.Г(var10);
                              if (var6 >= 0) {
                                 this.O(var10, var6, 0);
                                 this.method_35_415();
                                 this.field_417__AutoInventoryModule_yzCsKftZX6WuVhIz_wpgjwo = AutoInventoryModule.PurchasePhase.VERIFY;
                                 this.ар = var2;
                              }
                           }
                        } else if (!this.БЦ() && var5.contains(ЩШ3) && var2 - this.ар >= 100L) {
                           if (this.лЪ >= 10) {
                              this.O(var10, 4, 0);
                              this.лЪ -= 10;
                           } else if (this.лЪ > 0) {
                              this.O(var10, 3, 0);
                              this.лЪ--;
                           } else if (var10.slots.size() > 2) {
                              this.O(var10, 2, 0);
                              this.method_35_415();
                              this.field_417__AutoInventoryModule_yzCsKftZX6WuVhIz_wpgjwo = AutoInventoryModule.PurchasePhase.VERIFY;
                           }

                           this.ар = var2;
                        } else if (this.Р(var10) && var2 - this.ар >= 300L) {
                           this.field_417__AutoInventoryModule_yzCsKftZX6WuVhIz_wpgjwo = AutoInventoryModule.PurchasePhase.WAIT_AUCTION;
                           this.ар = var2;
                        } else if (var2 - this.ар > 3000L) {
                           MC.player.closeContainer();
                           this.method_39(var2);
                        }
                     }
                  } else if (this.field_417__AutoInventoryModule_yzCsKftZX6WuVhIz_wpgjwo == AutoInventoryModule.PurchasePhase.VERIFY && var2 - this.ар >= 700L) {
                     if (MC.gui.screen() != null) {
                        MC.player.closeContainer();
                     }

                     this.method_39(var2);
                  }
               }
            }
         }
      }
   }

   private boolean Р(AbstractContainerMenu var1) {
      return var1.slots.size() >= 45 && !this.р7(MC.gui.screen().getTitle().getString()).contains(ЩРс);
   }

   public int O9() {
      int var1 = 0;

      for (AutoInventoryModule.PurchaseState var3 : this.р5()) {
         if (var3.Ыя()) {
            var1++;
         }
      }

      return var1;
   }

   public int O2() {
      return this.O9();
   }

   public void рl(int var1) {
      if (MC.player != null && var1 >= 0 && var1 < 36) {
         ItemStack var2 = MC.player.getMainHandItem();
         if (!var2.isEmpty()) {
            float var3 = var2.isDamageableItem() ? (float)(var2.getMaxDamage() - var2.getDamageValue()) / (float)var2.getMaxDamage() : 0.0F;
            this.method_4f__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2kArray1()[var1] = new AutoInventoryModule.DurabilityEntry(
               var2.copyWithCount(1), var2.getHoverName().getString(), Math.max(1, var2.getCount()), var3
            );
         }
      }
   }

   private boolean ю(AbstractContainerMenu var1) {
      return var1.slots.size() > 50 && var1.getSlot(50).hasItem() && var1.getSlot(50).getItem().is(Items.ARROW);
   }

   @Override
   public void onEnable() {
      this.method_35_897f();
   }

   private boolean method_4f__boolean(AbstractContainerMenu var1, String var2) {
      int var3 = this.о(var1);

      for (int var4 = 0; var4 < var3; var4++) {
         ItemStack var5 = var1.getSlot(var4).getItem();
         if (!var5.isEmpty() && this.р7(var5.getHoverName().getString()).contains(var2)) {
            this.O(var1, var4, ContainerInput.QUICK_MOVE);
            return true;
         }
      }

      return false;
   }

   private int method_4f__int(AbstractContainerMenu var1, String var2) {
      int var3 = Math.max(0, var1.slots.size() - 36);

      for (int var4 = 0; var4 < var3; var4++) {
         Slot var5 = var1.getSlot(var4);
         if (var5.hasItem() && this.р7(var5.getItem().getHoverName().getString()).equals(var2)) {
            return var4;
         }
      }

      return -1;
   }

   private boolean Б衣() {
      return MC.gui.screen() != null && MC.gui.screen().getTitle() != null && FuntimeItemCatalog.isAuctionTitle(MC.gui.screen().getTitle().getString());
   }

   private boolean 诶(AbstractContainerMenu var1) {
      String var2 = this.р7(MC.gui.screen().getTitle().getString());
      return var2.contains(ЩРЕ) || var2.contains(ЩРЗ);
   }

   private int I(AbstractContainerMenu var1, AutoInventoryModule.DurabilityEntry var2) {
      String var3 = MC.player.getName().getString();
      int var4 = Math.min(45, this.о(var1));
      int var5 = -1;
      long var6 = Long.MAX_VALUE;

      for (int var8 = 0; var8 < var4; var8++) {
         ItemStack var9 = var1.getSlot(var8).getItem();
         if (this.Ы(var9) && this.O(var2, var9) && var9.getCount() <= var2.count()) {
            String var10 = FuntimeItemCatalog.getSeller(var9);
            if (var10 == null || !var10.equalsIgnoreCase(var3)) {
               long var11 = FuntimeItemCatalog.getPrice(var9);
               if (var11 > 0L && var11 < var6) {
                  var6 = var11;
                  var5 = var8;
               }
            }
         }
      }

      return var5;
   }

   private void method_35_31() {
      this.лЯ = 0;
      this.лЦ = 0;
      this.л4 = -1;
      this.аГ = 0L;
   }

   public boolean БФ() {
      return this.ха;
   }

   private int O(AutoInventoryModule.DurabilityEntry var1) {
      if (MC.player == null) {
         return 0;
      } else {
         int var2 = 0;

         for (int var3 = 0; var3 < MC.player.getInventory().getContainerSize(); var3++) {
            ItemStack var4 = MC.player.getInventory().getItem(var3);
            if (this.O(var1, var4)) {
               var2 += var4.getCount();
            }
         }

         return var2;
      }
   }

   public void рК(int var1) {
      if (var1 >= 0 && var1 < 36) {
         this.method_4f__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2kArray1()[var1] = null;
      }
   }

   private void method_35_423() {
      DimasikClient.getInstance().getManagers().getConfigs().getModules().save();
   }

   public void I(int var1, ItemStack var2, String var3) {
      if (var1 >= 0 && var1 < 36 && var2 != null && !var2.isEmpty()) {
         float var4 = var2.isDamageableItem() ? 1.0F : 0.0F;
         this.method_4f__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2kArray1()[var1] = new AutoInventoryModule.DurabilityEntry(
            var2.copyWithCount(1), var3, Math.max(1, var2.getCount()), var4
         );
      }
   }

   private boolean O(AutoInventoryModule.DurabilityEntry var1, ItemStack var2) {
      if (var2 != null && !var2.isEmpty() && var2.getItem() == var1.stack().getItem()) {
         if (var1.durability() > 0.0F && var2.isDamageableItem()) {
            float var3 = (float)(var2.getMaxDamage() - var2.getDamageValue()) / (float)var2.getMaxDamage();
            if (var3 < var1.durability()) {
               return false;
            }
         }

         AutoInventoryModule.PurchaseState var5 = this.р5().stream().filter(var1xx -> var1xx.еН().equals(var1.name())).findFirst().orElse(null);
         if (var5 != null) {
            return var5.е(var2, this.р2(this.ц(var2)));
         } else {
            String var4 = this.р7(this.рв(var1.name()));
            return (var4.isEmpty() || this.ц(var2).contains(var4)) && FuntimeItemCatalog.matchesItem(this.рв(var1.name()), var2);
         }
      } else {
         return false;
      }
   }

   private String ц(ItemStack var1) {
      ArrayList var2 = new ArrayList();
      var2.add(var1.getHoverName().getString());
      ItemLore var3 = (ItemLore)var1.getComponents().get(DataComponents.LORE);
      if (var3 != null) {
         var3.lines().forEach(var1x -> var2.add(var1x.getString()));
      }

      return this.р7(String.join(ЩРз, var2));
   }

   private String рв(String var1) {
      return var1 == null ? "" : var1.replace(ЩРх, "").replace(ЩР必, "").replace(ЩРП, "").trim();
   }

   public List<AutoInventoryModule.ScanGroup> рЧ() {
      return this.Зх;
   }

   private boolean Я(ItemStack var1) {
      Item var2 = var1.getItem();
      return var2 == Items.BARRIER
         || var2 == Items.CHEST
         || var2 == Items.ENDER_CHEST
         || var2 == Items.HOPPER
         || var2 == Items.COMPASS
         || var2 == Items.ARROW
         || var2 == Items.SPECTRAL_ARROW
         || var2 == Items.PAPER
         || var2 == Items.STAINED_GLASS_PANE.green()
         || var2 == Items.STAINED_GLASS_PANE.black()
         || var2 == Items.STAINED_GLASS_PANE.lime()
         || var2 == Items.STAINED_GLASS_PANE.red()
         || var2 == Items.STAINED_GLASS_PANE.gray()
         || var2 == Items.STAINED_GLASS_PANE.white()
         || var2 == Items.STAINED_GLASS_PANE.orange()
         || var2 == Items.STAINED_GLASS_PANE.yellow()
         || var2 == Items.DYE.gray();
   }

   private void method_39(long var1) {
      this.field_417__AutoInventoryModule_yzCsKftZX6WuVhIz_wpgjwo = AutoInventoryModule.PurchasePhase.IDLE;
      this.field_417__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2k = null;
      this.ар = var1;
      this.ло = -1;
      this.method_35_31();
      this.З必.clear();
      this.field_417__AutoInventoryModule_avLeJOdgOUUjeASl_sb20d9 = null;
   }

   private int[] method_8bf6__intArray1() {
      if (MC.gui.screen() != null && MC.gui.screen().getTitle() != null) {
         Matcher var1 = е.matcher(this.р7(MC.gui.screen().getTitle().getString()));
         if (!var1.find()) {
            return null;
         } else {
            try {
               return new int[]{Integer.parseInt(var1.group(1)), Integer.parseInt(var1.group(2))};
            } catch (NumberFormatException var3) {
               return null;
            }
         }
      } else {
         return null;
      }
   }

   public List<AutoInventoryModule.PurchaseEntry> р8() {
      return List.copyOf(this.За);
   }

   private void O(ItemStack var1, int var2, long var3) {
      this.лЯ = var1 != null && !var1.isEmpty() ? Math.max(1, var1.getCount()) : 1;
      this.лЦ = this.field_417__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2k == null ? 0 : this.O(this.field_417__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2k);
      this.л4 = var2;
      this.аГ = var3;
   }

   public void с(int var1, int var2) {
      if (var1 >= 0 && var1 < 36) {
         AutoInventoryModule.DurabilityEntry var3 = this.method_4f__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2kArray1()[var1];
         if (var3 != null) {
            int var4 = Math.clamp((long)(var3.count() + var2), 1, var3.stack().getMaxStackSize());
            this.method_4f__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2kArray1()[var1] = new AutoInventoryModule.DurabilityEntry(
               var3.stack(), var3.name(), var4, var3.durability()
            );
         }
      }
   }

   private int O7() {
      return this.field_417__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2k == null
         ? 0
         : Math.max(0, this.O(this.field_417__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2k) - this.лЦ);
   }

   @Override
   public void onDisable() {
      this.ха = false;
      this.method_35_42a();
   }

   public void method_35_416() {
      AutoInventoryModule.DurabilityEntry[] var1 = this.method_4f__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2kArray1();

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = null;
      }
   }

   private String р2(String var1) {
      return StringUtil.stripColor(var1 == null ? "" : var1).toLowerCase(Locale.ROOT).replace('ё', 'е').replaceAll(ЩРф, ЩРл).trim();
   }

   public List<AutoInventoryModule.PurchaseState> р5() {
      for (FunTimeModule.Product var3 : DimasikClient.getInstance().getManagers().getModules().getFunTime().жМ()) {
         boolean var4 = this.Зс.stream().anyMatch(var1 -> var1.еН().equals(var3.name()));
         if (!var4) {
            this.Зс.add(new AutoInventoryModule.PurchaseState(var3));
         }
      }

      return this.Зс;
   }

   private void method_35_42a() {
      this.field_417__AutoInventoryModule_yzCsKftZX6WuVhIz_wpgjwo = AutoInventoryModule.PurchasePhase.IDLE;
      this.field_417__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2k = null;
      this.ар = System.currentTimeMillis();
      this.ло = -1;
      this.лЪ = 0;
      this.method_35_31();
      this.Щ = null;
      this.З必.clear();
      this.field_417__AutoInventoryModule_avLeJOdgOUUjeASl_sb20d9 = null;
   }

   @Override
   public JsonObject saveSettings() {
      JsonObject var1 = super.saveSettings();
      JsonArray var2 = new JsonArray();

      for (AutoInventoryModule.PurchaseState var4 : this.р5()) {
         JsonObject var5 = new JsonObject();
         var5.addProperty(ЩРг, var4.еН());
         var5.addProperty(ЩРЖ, var4.Ыя());
         var5.addProperty(ЩРЭ, var4.Ый());
         var5.addProperty(ЩРЙ, var4.Гl());
         var2.add(var5);
      }

      var1.add(ЩРФ, var2);
      JsonArray var11 = new JsonArray();

      for (AutoInventoryModule.ScanGroup var13 : this.Зх) {
         JsonObject var6 = new JsonObject();
         var6.addProperty(ЩРЮ, var13.method_431__String_10kvj7p());
         JsonArray var7 = new JsonArray();

         for (AutoInventoryModule.ScanSummary var9 : var13.method_43c__List_1wvunsu()) {
            JsonObject var10 = new JsonObject();
            var10.addProperty(ЩРъ, var9.name());
            var10.addProperty(ЩРЛ, var9.scan());
            var10.addProperty(ЩРO, var9.count());
            var7.add(var10);
         }

         var6.add(ЩРТ, var7);
         var11.add(var6);
      }

      var1.add(ЩРЧ, var11);
      return var1;
   }

   @Override
   public void loadSettings(JsonObject var1) {
      super.loadSettings(var1);
      if (var1 != null && var1.has(ЩРв) && var1.get(ЩРж).isJsonArray()) {
         List<AutoInventoryModule.PurchaseState> var2 = this.р5();

         for (JsonElement var4 : var1.getAsJsonArray(ЩРщ)) {
            if (var4.isJsonObject()) {
               JsonObject var5 = var4.getAsJsonObject();
               if (var5.has(ЩР7)) {
                  String var6 = var5.get(ЩРl).getAsString();
                  AutoInventoryModule.PurchaseState var7 = var2.stream().filter(var1x -> var1x.еН().equals(var6)).findFirst().orElse(null);
                  if (var7 != null) {
                     if (var5.has(ЩРо)) {
                        var7.К1(var5.get(ЩРЪ).getAsBoolean());
                     }

                     if (var5.has(ЩРй)) {
                        var7.КУ(var5.get(ЩРЯ).getAsBoolean());
                     }

                     if (var5.has(ЩРЦ)) {
                        var7.Ки(var5.get(ЩР4).getAsInt());
                     }
                  }
               }
            }
         }

         this.Зх.clear();
         if (var1.has(ЩРя) && var1.get(ЩР5).isJsonArray()) {
            for (JsonElement var11 : var1.getAsJsonArray(ЩРэ)) {
               if (var11.isJsonObject()) {
                  JsonObject var12 = var11.getAsJsonObject();
                  if (var12.has(ЩР2)) {
                     ArrayList var13 = new ArrayList();
                     if (var12.has(ЩР6) && var12.get(ЩР8).isJsonArray()) {
                        for (JsonElement var8 : var12.getAsJsonArray(ЩРю)) {
                           if (var8.isJsonObject()) {
                              JsonObject var9 = var8.getAsJsonObject();
                              if (var9.has(ЩРм)) {
                                 var13.add(
                                    new AutoInventoryModule.ScanSummary(
                                       var9.get(ЩРь).getAsString(), var9.has(ЩРи) && var9.get(ЩРе).getAsBoolean(), var9.has(ЩРМ) ? var9.get(ЩРч).getAsInt() : 1
                                    )
                                 );
                              }
                           }
                        }
                     }

                     this.Зх.add(new AutoInventoryModule.ScanGroup(var12.get(ЩРп).getAsString(), var13));
                  }
               }
            }
         }
      }
   }

   public void рХ(String var1) {
      String var2 = var1 == null ? "" : var1.trim();
      if (!var2.isEmpty()) {
         ArrayList var3 = new ArrayList();

         for (AutoInventoryModule.PurchaseState var5 : this.р5()) {
            if (var5.Ыя()) {
               var3.add(new AutoInventoryModule.ScanSummary(var5.еН(), var5.Ый(), var5.Гl()));
            }
         }

         this.Зх.removeIf(var1x -> var1x.method_431__String_10kvj7p().equalsIgnoreCase(var2));
         this.Зх.add(new AutoInventoryModule.ScanGroup(var2, var3));
         this.method_35_423();
      }
   }

   public AutoInventoryModule.DurabilityEntry[] method_4f__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2kArray1() {
      return this.field_417__AutoInventoryModule_TxYcTw47wz6nyDV1_1qtzj2kArray2[this.serverSetting.is(ЩРт) ? 1 : 0];
   }

   private static record AuctionPage(int page, long price) {
   }

   public static record DurabilityEntry(ItemStack stack, String name, int count, float durability) {
   }

   public static record PurchaseEntry(ItemStack stack, String name, int count, long time) {
   }

   private static enum PurchasePhase {
      IDLE,
      WAIT_AUCTION,
      WAIT_PURCHASE,
      VERIFY;
   }

   public static final class PurchaseState {
      private final FunTimeModule.Product с;
      private boolean фн;
      private boolean ф_;
      private int тя = 1;
      private boolean ф0;

      private boolean е(ItemStack var1, String var2) {
         if (!this.с.matches(var1)) {
            return false;
         } else if (this.с.reallyWorldProduct() == null && this.с.vanillaItem() == null) {
            if (var2.contains(this.с.normalizedName())) {
               return true;
            } else {
               for (String var6 : this.с.aliases()) {
                  if (!var6.isEmpty() && var2.contains(var6)) {
                     return true;
                  }
               }

               return false;
            }
         } else {
            return true;
         }
      }

      public ItemStack у() {
         return this.с.stack();
      }

      public int Гl() {
         if (this.ф0 && MinecraftAccess.MC.level != null) {
            this.Ки(this.тя);
         }

         return this.тя;
      }

      public boolean Ыя() {
         return this.фн;
      }

      public void Ки(int var1) {
         this.ф0 = MinecraftAccess.MC.level == null;
         this.тя = this.ф0 ? Math.max(1, var1) : Math.clamp((long)var1, 1, Math.max(1, this.у().getMaxStackSize() * 4));
      }

      public void К1(boolean var1) {
         this.фн = var1;
      }

      private PurchaseState(FunTimeModule.Product var1) {
         this.с = var1;
      }

      public boolean Ый() {
         return this.ф_;
      }

      public String еН() {
         return this.с.name();
      }

      public void КУ(boolean var1) {
         this.ф_ = var1;
      }
   }

   public static final class ScanGroup {
      private final String К;
      private final List<AutoInventoryModule.ScanSummary> л;

      public String method_431__String_10kvj7p() {
         return this.К;
      }

      private ScanGroup(String var1, List<AutoInventoryModule.ScanSummary> var2) {
         this.К = var1;
         this.л = var2;
      }

      private List<AutoInventoryModule.ScanSummary> method_43c__List_1wvunsu() {
         return this.л;
      }
   }

   private static record ScanSummary(String name, boolean scan, int count) {
   }
}
