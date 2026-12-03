package sg.ec.autobuy;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;
import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.HashedStack;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.util.StringUtil;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemLore;

public class FunTimeModule extends Module {
   private static final long аэ = 900L;
   private static final long а2 = 0L;
   private static final long а6 = 0L;
   private static final long а8 = 0L;
   private static final long аю = 0L;
   private static final long ам = 0L;
   private static final long аь = 0L;
   private static final int ДД = 0;
   private static final long аи = 0L;
   private static final long ае = 0L;
   private static final long аМ = 0L;
   private static final long ач = 0L;
   private static final long ап = 0L;
   private static final long аЫ = 0L;
   private static final long а诶 = 0L;
   private static final int ДШ = 0;
   private static final long аБ = 0L;
   private static final long а西 = 0L;
   private final EventListener<PlayerTickEvent> playerTickEventListener = this::жы;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener = this::З;
   private boolean хЪ;
   private final List<FunTimeModule.Product> Зз = new ArrayList<>();
   private final List<FunTimeModule.Product> Зр = new ArrayList<>();
   private final List<FunTimeModule.Product> ЗГ = new ArrayList<>();
   private final List<FunTimeModule.Product> Зт = new ArrayList<>();
   private final ModeSetting serverSetting;
   private final BooleanSetting wholeLotPriceSetting;
   private final TextSetting auctionCommandSetting;
   private boolean хй;
   private FunTimeModule.Product а;
   private ItemStack O;
   private long аК;
   private long а弟;
   private boolean хЯ;
   private volatile long аО;
   private volatile int ДР;
   private volatile long аВ;
   private int Дз;
   private final Map<String, Long> Зй;
   private final BooleanSetting autoBuySetting;
   private final BooleanSetting parsePricesSetting;
   private final BooleanSetting autoReparseSetting;
   private final SliderSetting parsingDiscountSetting;
   private boolean хЦ;
   private boolean х4;
   private int Др;
   private long аЬ;
   private long аУ;
   private long аб;
   private long аС;
   private volatile long ад;
   private volatile long аИ;
   private volatile int ДГ;
   private volatile int Дт;
   private volatile int ДА;
   private int Дг;
   private double аГ;
   private int ДЖ;
   private int ДЭ;
   private long а9;
   private volatile boolean хя;
   private long ак;
   private int ДЙ;
   private long а3;
   private String фщ;
   private final Map<String, Long> ЗЯ;
   private boolean х5;
   private long а衣;
   private double ат;
   private double аА;
   private boolean хэ;
   private int ДФ;
   private int ДЮ;
   private long аХ;
   private long а1;
   private static final String MODULE_NAME = new String("FunTime");
   private static final String MODULE_DESCRIPTION = new String("AutoBuy");
   private static final String З4Ю = new String("Сервер");
   private static final String З4ъ = new String("FunTime");
   private static final String З4Л = new String("ReallyWorld");
   private static final String З4O = new String("RW: цена за весь лот");
   private static final String З4Т = new String("RW: команда аукциона");
   private static final String З4Ч = new String("ah");
   private static final String З4в = new String("Авто-бай");
   private static final String З4ж = new String("Парсить цены");
   private static final String З4щ = new String("Авто-ReParse");
   private static final String З47 = new String("Скидка парсинга");
   private static final float З4l = 30.0F;
   private static final float З4о = 100.0F;
   private static final float З4Ъ = 1.0E9F;
   private static final float З4й = 100.0F;
   private static final String З4Я = new String("ReallyWorld");
   private static final String З4Ц = new String("ReallyWorld");
   private static final String З44 = new String("FunTime");
   private static final String З4я = new String("FunTime");
   private static final String З45 = new String("ReallyWorld");
   private static final String З4э = new String("ReallyWorldPrices");
   private static final String З42 = new String("ReallyWorldEnchantments");
   private static final String З46 = new String("ReallyWorldEnchantments");
   private static final String З48 = new String("ReallyWorldEnchantments");
   private static final String З4ю = new String("ReallyWorldPrices");
   private static final String З4м = new String("ReallyWorldPrices");
   private static final String З4ь = new String("ReallyWorldPrices");
   private static final String З4и = new String("ReallyWorldPrices");
   private static final String З4е = new String("id");
   private static final String З4М = new String("id");
   private static final long З4ч = 120000L;
   private static final String З4п = new String("выкл");
   private static final long З4Ы = 1000000L;
   private static final double З4诶 = 1000000.0;
   private static final long З4Б = 1000L;
   private static final double З4西 = 1000.0;
   private static final String З4К = new String("%,d");
   private static final long З4弟 = 120000L;
   private static final long З4О = 100L;
   private static final long З4В = 100L;
   private static final String З4Ь = new String("block.note_block.basedrum");
   private static final String З4У = new String("sound");
   private static final String З4б = new String("inventory");
   private static final long З4С = 1000L;
   private static final String З4д = new String("вы успешно купили");
   private static final String З4И = new String("вы купили");
   private static final String З49 = new String("недостаточно");
   private static final String З4к = new String("не хватает");
   private static final long З43 = 30000L;
   private static final float З4衣 = 1.0E9F;
   private static final float З4Х = 100.0F;
   private static final long З41 = 900L;
   private static final long З4н = 4000L;
   private static final long З4_ = 200L;
   private static final long З40 = 1500L;
   private static final long З4у = 250L;
   private static final long З4I = 500L;
   private static final long З4ы = 8000L;
   private static final String З4ш = new String("^/");
   private static final String З4ц = new String("ah");
   private static final long ЗяЕ = 8000L;
   private static final long ЗяЗ = 8000L;
   private static final long ЗяН = 100L;
   private static final long ЗяЩ = 100L;
   private static final long Зяа = 100L;
   private static final long Зяс = 900L;
   private static final long Зях = 900L;
   private static final String Зя必 = new String("ah");
   private static final long ЗяП = 120000L;
   private static final long Зяф = 80000L;
   private static final long Зял = 120000L;
   private static final long ЗяД = 120000L;
   private static final long ЗяШ = 12000L;
   private static final long ЗяР = 350L;
   private static final double Зяз = 150.0;
   private static final double Зяр = 0.9;
   private static final double ЗяГ = 0.1;
   private static final String Зят = new String("подтверждение покупки");
   private static final String ЗяА = new String("подозрительная цена");
   private static final String Зяг = new String("[^\\p{L}\\p{N}$¤]+");
   private static final String ЗяЖ = new String(" ");
   private static final String ЗяЭ = new String("[★]");
   private static final String ЗяЙ = new String("[⚡]");
   private static final String ЗяФ = new String("xxx");
   private static final double ЗяЮ = 0.05;
   private static final String Зяъ = new String("%.0f");
   private static final String ЗяЛ = new String("%.1f");
   private static final String ЗяO = new String("\\.0$");
   private static final long ЗяТ = 75L;
   private static final double ЗяЧ = 0.0025;
   private static final double Зяв = 4.0;
   private static final long Зяж = 350L;
   private static final long Зящ = 3500L;
   private static final long Зя7 = 250L;
   private static final long Зяl = -1L;
   private static final long Зяо = -1L;
   private static final float ЗяЪ = 1.0E9F;
   private static final float Зяй = 100.0F;

   private void method_433__void(long var1) {
      int var3;
      do {
         var3 = ThreadLocalRandom.current().nextBoolean() ? ThreadLocalRandom.current().nextInt(205, 231) : ThreadLocalRandom.current().nextInt(305, 325);
      } while (var3 == this.ДЙ);

      this.х(var3, var1);
      this.а3 = var1;
      if (this.х4) {
         this.ак = var1 + 120000L;
      }
   }

   private void Ъ(long var1) {
      String var3 = this.auctionCommandSetting.getValue().trim().replaceFirst(З4ш, "");
      if (var3.isEmpty()) {
         var3 = З4ц;
      }

      MC.player.connection.sendCommand(var3);
      this.аЬ = var1;
   }

   public void жы(PlayerTickEvent var1) {
      this.Щ6();
      if (MC.player != null && MC.level != null && MC.player.connection != null) {
         if (this.хэ) {
            this.ЦЦ();
         } else {
            this.Цш();
            if (this.хЦ) {
               if (this.щу()) {
                  this.Цв();
                  return;
               }

               if (this.ши()) {
                  return;
               }

               this.Це();
            }
         }
      } else if (this.х5) {
         this.ЦД();
      }
   }

   private int Д(AbstractContainerMenu var1) {
      return Math.max(0, Math.min(54, var1.slots.size() - 36));
   }

   private int 必(AbstractContainerMenu var1) {
      String var2 = MC.player.getName().getString();
      int var3 = Math.min(45, this.Д(var1));

      for (int var4 = 0; var4 < var3; var4++) {
         ItemStack var5 = var1.getSlot(var4).getItem();
         if (this.Ф(var5)) {
            long var6 = FuntimeItemCatalog.getPrice(var5);
            if (var6 > 0L) {
               String var8 = FuntimeItemCatalog.getSeller(var5);
               if (var8 == null || !var8.equalsIgnoreCase(var2)) {
                  int var9 = Math.max(1, var5.getCount());
                  long var10 = Math.max(1L, (var6 + (long)var9 - 1L) / (long)var9);
                  FunTimeModule.Product var12 = this.и(var5);
                  if (var12 != null && var10 <= var12.price() && !this.жб(var12.name())) {
                     this.фщ = var12.name();
                     return var4;
                  }
               }
            }
         }
      }

      return -1;
   }

   private boolean шЬ() {
      if (!this.щу()) {
         return MC.gui.screen() != null && MC.gui.screen().getTitle() != null
            ? FuntimeItemCatalog.isAuctionTitle(MC.gui.screen().getTitle().getString())
            : false;
      } else {
         if (MC.gui.screen() instanceof ContainerScreen var1 && AuctionMenuParser.isAuctionMenu(var1.getMenu())) {
            return true;
         }

         return false;
      }
   }

   private void и(SpecialItemCatalog.CatalogItem var1) {
      String var2 = var1.name();
      SliderSetting var3 = new SliderSetting(var2, 0.0F, 0.0F, 1.0E9F).withStep(100.0F);
      this.Зз.add(new FunTimeModule.Product(var2, var3, this.жИ(var2), new String[0], var1));
   }

   @Override
   public JsonObject saveSettings() {
      JsonObject var1 = super.saveSettings();
      JsonObject var2 = new JsonObject();

      for (FunTimeModule.Product var4 : this.ж3()) {
         var2.addProperty(var4.setting().getName(), var4.price());
      }

      var1.add(З4э, var2);
      JsonObject var6 = new JsonObject();

      for (FunTimeModule.Product var5 : this.ЗГ) {
         if (!var5.enchantments().getLevels().isEmpty()) {
            var6.add(var5.setting().getName(), var5.enchantments().toJson());
         }
      }

      var1.add(З42, var6);
      return var1;
   }

   private void Цс() {
      if (MC.options != null) {
         MC.options.keyUp.setDown(false);
         MC.options.keyDown.setDown(false);
         MC.options.keyLeft.setDown(false);
         MC.options.keyRight.setDown(false);
      }

      this.и(false, false, false, false);
   }

   private void Це() {
      if (MC.gameMode != null && MC.player.containerMenu != null && this.шъ()) {
         long var1 = System.currentTimeMillis();
         if (this.ад != 0L && var1 - this.ад >= 8000L || this.аИ != 0L && var1 - this.аИ >= 8000L) {
            this.хя = true;
         }

         if (this.хя) {
            this.method_433__void(var1);
         } else if (var1 >= this.а9) {
            if (MC.gui.screen() instanceof ContainerScreen var3) {
               AbstractContainerMenu var7 = var3.getMenu();
               if (this.и(var3)) {
                  this.Цх();
                  this.ДА = -1;
                  this.Дг = -1;
                  this.аб = 0L;
                  this.Цщ();
                  if (var1 - this.аС >= 100L) {
                     if (var7.slots.size() > 1) {
                        this.ъ(var7, 1, ContainerInput.QUICK_MOVE);
                     }

                     this.аС = var1;
                  }
               } else if (this.шЬ()) {
                  if (this.Дг != var7.containerId) {
                     long var5 = this.аИ;
                     if (var5 != 0L) {
                        this.аИ = 0L;
                        this.Ь("screen:" + this.Дг + "->" + var7.containerId, var1 - var5);
                        if (this.хя) {
                           this.method_433__void(var1);
                           return;
                        }
                     }

                     this.Цх();
                     this.Дг = var7.containerId;
                     this.ДА = var7.containerId;
                  }

                  if (this.ад != 0L && this.ДГ == var7.containerId && this.Дт != var7.getStateId()) {
                     this.ъ("revision:" + this.Дт + "->" + var7.getStateId(), var1);
                  }

                  int var8 = this.必(var7);
                  if (var8 != -1) {
                     this.Цх();
                     this.аб = 0L;
                     this.Цщ();
                     if (var1 - this.аУ >= 100L) {
                        this.ъ(var7, var8, ContainerInput.QUICK_MOVE);
                        this.аУ = var1;
                     }
                  } else if (var7.slots.size() > 49 && this.ДА == var7.containerId && var1 - this.аб >= 100L) {
                     ContainerInput var6 = ThreadLocalRandom.current().nextInt(100) < 25 ? ContainerInput.QUICK_MOVE : ContainerInput.PICKUP;
                     this.ъ(var7, 49, var6);
                     this.аб = var1;
                     this.ДА = -1;
                     this.ад = var1;
                     this.аИ = var1;
                     this.ДГ = var7.containerId;
                     this.Дт = var7.getStateId();
                  }
               } else {
                  this.Цх();
                  this.ДА = -1;
                  this.Дг = -1;
                  this.аб = 0L;
                  this.Цщ();
                  if (var1 - this.аЬ >= 900L) {
                     MC.player.clientSideCloseContainer();
                     this.А(var1);
                  }
               }
            } else if (MC.gui.screen() == null && var1 - this.аЬ >= 900L) {
               this.А(var1);
            }
         }
      }
   }

   private String method_43b__String_10kvj7p(ItemStack var1) {
      StringBuilder var2 = new StringBuilder(this.жИ(var1.getHoverName().getString()));
      ItemLore var3 = (ItemLore)var1.getComponents().get(DataComponents.LORE);
      if (var3 != null) {
         for (Component var5 : var3.lines()) {
            var2.append(' ').append(this.жИ(var5.getString()));
         }
      }

      return var2.toString();
   }

   public void Щу() {
      if (!this.щу()) {
         if (this.хэ) {
            this.хэ = false;
            this.parsePricesSetting.setValue(Boolean.valueOf(false));
            this.ЦД();
         } else {
            this.parsePricesSetting.setValue(Boolean.valueOf(true));
            this.хэ = true;
            this.ДФ = 0;
            this.ДЮ = 0;
            this.аХ = 0L;
            this.а1 = 0L;
         }
      }
   }

   private void Щ6() {
      if (this.хй != this.щу()) {
         this.хй = this.щу();
         this.жЙ(false);
         this.хэ = false;
         this.parsePricesSetting.setValue(Boolean.valueOf(false));
      }

      if (this.autoBuySetting.getValue() != this.хЦ) {
         this.хЦ = this.autoBuySetting.getValue();
         this.Щч();
      }

      if (this.parsePricesSetting.getValue() != this.хэ) {
         if (this.parsePricesSetting.getValue()) {
            this.ДФ = 0;
            this.ДЮ = 0;
            this.аХ = 0L;
            this.а1 = 0L;
            this.хэ = true;
         } else {
            this.хэ = false;
            this.ЦД();
         }
      }

      if (this.autoReparseSetting.getValue() != this.х4) {
         this.х4 = this.autoReparseSetting.getValue();
         long var1 = System.currentTimeMillis();
         this.ак = this.х4 ? var1 + 120000L : 0L;
         this.а3 = var1;
      }

      this.Др = Mth.clamp(Math.round(this.parsingDiscountSetting.getValue()), 0, 100);
   }

   public void Щ衣() {
      this.иж(this.щу() ? З4я : З45);
   }

   public List<FunTimeModule.Product> ъ(boolean var1) {
      return Collections.unmodifiableList(var1 ? this.ЗГ : this.Зр);
   }

   @Override
   public void onEnable() {
      this.Щч();
   }

   public int иЛ() {
      return this.Др;
   }

   private void Ци() {
      this.Цъ();
      this.аО = 0L;
      this.аВ = 0L;
      this.ДР = -1;
      this.Дз = -1;
      this.Зй.clear();
   }

   public void иж(String var1) {
      if (!this.Ьы().equals(var1)) {
         this.жЙ(false);
         this.хэ = false;
         this.parsePricesSetting.setValue(Boolean.valueOf(false));
         this.serverSetting.selectByName(var1);
         this.хй = this.щу();
         this.Щч();
      }
   }

   private synchronized void Цщ() {
      this.аГ = 0.0;
      this.ДЖ = 0;
      this.ДЭ = 0;
   }

   private static String жЧ(String var0) {
      return var0.replace(ЗяЭ, "").replace(ЗяЙ, "").replace(ЗяФ, "").trim();
   }

   private void ЦЦ() {
      if (MC.player != null && MC.player.connection != null) {
         long var1 = System.currentTimeMillis();
         if (var1 >= this.а1) {
            if (this.ДФ >= this.Зз.size()) {
               this.хэ = false;
               this.parsePricesSetting.setValue(Boolean.valueOf(false));
            } else {
               FunTimeModule.Product var3 = this.Зз.get(this.ДФ);
               if (this.ДЮ == 0) {
                  MC.player.connection.sendCommand("ah search " + жЧ(var3.name()));
                  this.ДЮ = 1;
                  this.аХ = var1;
               } else {
                  boolean var4 = MC.gui.screen() instanceof ContainerScreen && this.шЬ();
                  if (this.ДЮ == 1) {
                     if (var4 && var1 - this.аХ >= 350L) {
                        this.ДЮ = 2;
                     } else if (var1 - this.аХ >= 3500L) {
                        this.ы(var1);
                     }
                  } else if (this.ДЮ == 2) {
                     if (var4) {
                        long var5 = this.и(var3);
                        if (var5 > 0L) {
                           byte var7 = 1;
                           long var8 = Math.max(1L, (var5 + (long)var7 - 1L) / (long)var7);
                           var3.setting().setValue((float)FuntimeItemCatalog.applyDiscount(var8, this.Др));
                        }

                        MC.player.clientSideCloseContainer();
                     }

                     this.ы(var1);
                  }
               }
            }
         }
      } else {
         this.хэ = false;
      }
   }

   private void Щч() {
      this.Ци();
      long var1 = System.currentTimeMillis();
      this.аЬ = 0L;
      this.аУ = 0L;
      this.аб = 0L;
      this.аС = 0L;
      this.а3 = var1;
      this.фщ = null;
      this.Цх();
      this.ДА = -1;
      this.Дг = -1;
      this.Цщ();
      this.хя = false;
      this.а9 = 0L;
      this.ЗЯ.clear();
   }

   private long ъ(long var1, int var3) {
      return this.wholeLotPriceSetting.getValue() ? var1 : (var1 + (long)Math.max(1, var3) - 1L) / (long)Math.max(1, var3);
   }

   @Override
   public void onDisable() {
      this.Ци();
      this.хЦ = false;
      this.хэ = false;
      this.Цх();
      this.ДА = -1;
      this.Дг = -1;
      this.Цщ();
      this.а9 = 0L;
      this.хя = false;
      this.ЦД();
   }

   private void Цш() {
      boolean var1 = false;
      if (!var1) {
         if (this.х5) {
            this.ЦД();
         }
      } else {
         if (!this.х5) {
            this.х5 = true;
            this.а衣 = System.currentTimeMillis();
            this.ат = MC.player.getX();
            this.аА = MC.player.getZ();
         }

         long var2 = Math.max(0L, System.currentTimeMillis() - this.а衣);
         boolean var4 = (var2 / 75L & 1L) == 0L;
         Boolean var5 = this.и(var4);
         if (var5 == null) {
            this.Цс();
         } else {
            this.ъ(var5, !var5);
         }
      }
   }

   private long и(FunTimeModule.Product var1) {
      if (MC.player != null && MC.player.containerMenu != null) {
         AbstractContainerMenu var2 = MC.player.containerMenu;
         long var3 = -1L;
         int var5 = Math.min(45, this.Д(var2));

         for (int var6 = 0; var6 < var5; var6++) {
            ItemStack var7 = var2.getSlot(var6).getItem();
            if (this.Ф(var7) && this.и(var1, var7)) {
               long var8 = FuntimeItemCatalog.getPrice(var7);
               if (var8 > 0L && (var3 < 0L || var8 < var3)) {
                  var3 = var8;
               }
            }
         }

         return var3;
      } else {
         return -1L;
      }
   }

   private void х(int var1, long var2) {
      this.ДЙ = var1;
      this.Цх();
      this.ДА = -1;
      this.Дг = -1;
      this.аб = 0L;
      this.Цщ();
      this.хя = false;
      if (MC.gui.screen() != null) {
         MC.player.clientSideCloseContainer();
      }

      MC.player.connection.sendCommand("an" + var1);
      this.аЬ = var2;
      this.а9 = var2 + 12000L;
   }

   private void Цъ() {
      this.а = null;
      this.O = ItemStack.EMPTY;
      this.аК = 0L;
      this.а弟 = 0L;
      this.хЯ = false;
   }

   private synchronized void Ь(String var1, long var2) {
      boolean var4 = var2 >= 350L;
      boolean var5 = this.ДЖ >= 2 && (double)var2 >= this.аГ + 150.0;
      if (!var4 && !var5) {
         this.ДЭ = 0;
         this.аГ = this.ДЖ == 0 ? (double)var2 : this.аГ * 0.9 + (double)var2 * 0.1;
         this.ДЖ++;
      } else {
         this.ДЭ++;
      }

      this.хя = this.ДЭ >= 2;
   }

   public boolean щ6() {
      return this.хЦ;
   }

   public boolean шж() {
      return this.х4;
   }

   private void Цв() {
      if (MC.gameMode != null) {
         long var1 = System.currentTimeMillis();
         this.Зй.values().removeIf(var2 -> var2 <= var1);
         if (MC.gui.screen() instanceof ContainerScreen var3) {
            AbstractContainerMenu var14 = var3.getMenu();
            boolean var5 = AuctionMenuParser.isAuctionMenu(var14);
            if (this.а != null) {
               if (var1 - this.а弟 > 4000L) {
                  this.Цъ();
                  this.аО = 0L;
                  if (!var5) {
                     MC.player.clientSideCloseContainer();
                  }
               } else if (var5) {
                  if (this.хЯ) {
                     this.Цъ();
                     this.и(var14, var1);
                  }
               } else if (!this.хЯ && var1 - this.а弟 >= 200L) {
                  int var15 = AuctionMenuParser.findConfirmationSlot(var14);
                  boolean var16 = false;
                  int var17 = var14 instanceof ChestMenu var18 ? var18.getRowCount() * 9 : 0;

                  for (int var19 = 0; var19 < var17; var19++) {
                     ItemStack var20 = var14.getSlot(var19).getItem();
                     long var11 = AuctionMenuParser.getPrice(var20);
                     if (this.а.matches(var20) && var20.getCount() == this.O.getCount() && (var11 == 0L || var11 == this.аК)) {
                        var16 = true;
                     }
                  }

                  if (var15 >= 0 && var16 && this.а.enabled() && this.ъ(this.аК, this.O.getCount()) <= this.а.price()) {
                     this.и(var14, var15);
                     this.аС = var1;
                     this.хЯ = true;
                  }
               }
            } else if (var5) {
               if (this.аО != 0L) {
                  if ((this.аВ == 0L || var1 < this.аВ) && var14.containerId == this.ДР && var14.getStateId() == this.Дз) {
                     if (var1 - this.аО < 1500L) {
                        return;
                     }

                     this.аО = 0L;
                     this.аВ = 0L;
                  } else {
                     this.аО = 0L;
                     this.аВ = 0L;
                  }
               }

               if (var1 - this.аУ >= 250L && var1 - this.аб >= 500L) {
                  int var6 = Math.min(54, this.Д(var14));

                  for (int var7 = 0; var7 < var6; var7++) {
                     ItemStack var8 = var14.getSlot(var7).getItem();
                     if (AuctionMenuParser.isListing(var8) && !MC.player.getName().getString().equalsIgnoreCase(AuctionMenuParser.getSeller(var8))) {
                        String var9 = var8.getItem() + "|" + var8.getCount() + "|" + var8.getComponents();
                        if (!this.Зй.containsKey(var9)) {
                           long var10 = AuctionMenuParser.getPrice(var8);

                           for (FunTimeModule.Product var13 : this.ж3()) {
                              if (var13.enabled() && !this.жб(var13.name()) && var13.matches(var8) && this.ъ(var10, var8.getCount()) <= var13.price()) {
                                 this.а = var13;
                                 this.O = var8.copy();
                                 this.аК = var10;
                                 this.а弟 = var1;
                                 this.хЯ = false;
                                 this.фщ = var13.name();
                                 this.Зй.put(var9, var1 + 8000L);
                                 this.и(var14, var7);
                                 this.аУ = var1;
                                 return;
                              }
                           }
                        }
                     }
                  }

                  this.и(var14, var1);
               }
            }
         } else {
            this.Цъ();
            if (MC.gui.screen() == null && var1 - this.аЬ >= 900L) {
               this.Ъ(var1);
            }
         }
      }
   }

   private boolean С(ItemStack var1) {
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

   private void ъ(String var1, long var2) {
      if (this.ад != 0L) {
         this.ад = 0L;
         this.ДГ = -1;
         this.Дт = -1;
      }
   }

   public boolean щ弟() {
      return this.wholeLotPriceSetting.getValue();
   }

   private void ъ(AbstractContainerMenu var1, int var2, ContainerInput var3) {
      HashedStack var4 = HashedStack.create(var1.getCarried(), MC.player.connection.decoratedHashOpsGenenerator());
      MC.player
         .connection
         .send(new ServerboundContainerClickPacket(var1.containerId, var1.getStateId(), (short)var2, (byte)0, var3, Int2ObjectMaps.emptyMap(), var4));
   }

   public List<FunTimeModule.Product> жМ() {
      return this.щу() ? this.ж3() : Collections.unmodifiableList(this.Зз);
   }

   private FunTimeModule.Product и(ItemStack var1) {
      String var2 = this.method_43b__String_10kvj7p(var1);

      for (FunTimeModule.Product var4 : this.Зз) {
         if (var4.enabled() && this.и(var4, var2) && var4.catalogEntry().matches(var1)) {
            return var4;
         }
      }

      return null;
   }

   private Boolean и(boolean var1) {
      if (MC.player == null) {
         return var1;
      } else {
         double var2 = MC.player.getX() - this.ат;
         double var4 = MC.player.getZ() - this.аА;
         double var6 = var2 * var2 + var4 * var4;
         if (var6 <= 1.0) {
            return var1;
         } else {
            double var8 = Math.toRadians((double)MC.player.getYRot());
            double var10 = Math.cos(var8) * -var2 + Math.sin(var8) * -var4;
            if (Math.abs(var10) > 0.0025) {
               return var10 > 0.0;
            } else {
               return var6 >= 4.0 ? null : var1;
            }
         }
      }
   }

   public void З(PacketReceiveEvent var1) {
      if (!this.щу() || var1.getPacket() instanceof ClientboundSystemChatPacket) {
         long var2 = System.currentTimeMillis();
         if (var1.getPacket() instanceof ClientboundSoundPacket var12) {
            if (this.хЦ
               && MC.player != null
               && MC.gui.screen() instanceof ContainerScreen
               && ((SoundEvent)var12.getSound().value()).location().getPath().equals(З4Ь)
               && this.шЬ()) {
               long var19 = this.аИ;
               if (var19 != 0L) {
                  this.аИ = 0L;
                  this.Ь(З4У, var2 - var19);
               }

               this.ДА = MC.player.containerMenu.containerId;
            }
         } else if (var1.getPacket() instanceof ClientboundContainerSetContentPacket var11) {
            if (this.хЦ && this.ад != 0L && var11.containerId() == this.ДГ) {
               this.ъ(З4б, var2);
            }
         } else if (var1.getPacket() instanceof ClientboundContainerSetSlotPacket var10) {
            if (this.хЦ && this.ад != 0L && var10.getContainerId() == this.ДГ && var10.getSlot() >= 0 && var10.getSlot() < 45) {
               this.ъ("slot:" + var10.getSlot(), var2);
            }
         } else if (var1.getPacket() instanceof ClientboundSystemChatPacket var4) {
            String var18 = StringUtil.stripColor(var4.content().getString());
            String var6 = var18.toLowerCase(Locale.ROOT).replace('ё', 'е');
            long var7 = FuntimeItemCatalog.parseCooldownSeconds(var18);
            if (var7 > 0L) {
               this.а1 = var2 + var7 * 1000L;
            }

            if (var6.contains(З4д) || var6.contains(З4И)) {
               this.а3 = var2;
            }

            if (this.фщ != null && (var6.contains(З49) || var6.contains(З4к))) {
               this.ЗЯ.put(this.фщ, var2 + 30000L);
               this.фщ = null;
            }
         }
      } else if (this.хЦ && this.аО != 0L) {
         if (var1.getPacket() instanceof ClientboundContainerSetContentPacket var9 && var9.containerId() == this.ДР) {
            this.аВ = System.currentTimeMillis() + 100L;
            return;
         }

         if (var1.getPacket() instanceof ClientboundContainerSetSlotPacket var3
            && var3.getContainerId() == this.ДР
            && var3.getSlot() >= 9
            && var3.getSlot() < 45) {
            this.аВ = System.currentTimeMillis() + 100L;
         }
      }
   }

   public void Щ弟() {
      this.х4 = !this.х4;
      this.autoReparseSetting.setValue(Boolean.valueOf(this.х4));
      long var1 = System.currentTimeMillis();
      this.ак = this.х4 ? var1 + 120000L : 0L;
      this.а3 = var1;
   }

   public boolean щч() {
      return this.хэ;
   }

   private boolean и(FunTimeModule.Product var1, String var2) {
      if (var2.contains(var1.normalizedName())) {
         return true;
      } else {
         for (String var6 : var1.aliases()) {
            if (!var6.isEmpty() && var2.contains(var6)) {
               return true;
            }
         }

         return false;
      }
   }

   private void ъ(boolean var1, boolean var2) {
      if (MC.options != null && MC.player != null) {
         MC.options.keyUp.setDown(false);
         MC.options.keyDown.setDown(false);
         MC.options.keyLeft.setDown(var1);
         MC.options.keyRight.setDown(var2);
         this.и(false, false, var1, var2);
      }
   }

   public String Ьы() {
      return this.щу() ? З4Ц : З44;
   }

   public void Щ4() {
      this.жЙ(!this.хЦ);
   }

   private boolean ши() {
      if (!this.х4) {
         return false;
      } else {
         long var1 = System.currentTimeMillis();
         if (this.ак == 0L) {
            this.ак = var1 + 120000L;
            this.а3 = var1;
            return false;
         } else {
            boolean var3 = this.шъ() && var1 - this.а3 >= 80000L;
            boolean var4 = var1 >= this.ак;
            if (!var3 && !var4) {
               return false;
            } else {
               this.Ж(var1);
               return true;
            }
         }
      }
   }

   private boolean Ф(ItemStack var1) {
      return var1 != null && !var1.isEmpty() && !this.С(var1);
   }

   private boolean шъ() {
      for (FunTimeModule.Product var2 : this.жМ()) {
         if (var2.enabled()) {
            return true;
         }
      }

      return false;
   }

   private boolean и(FunTimeModule.Product var1, ItemStack var2) {
      return var1.reallyWorldProduct() != null
         ? var1.reallyWorldProduct().matches(var2)
         : this.и(var1, this.method_43b__String_10kvj7p(var2)) && var1.catalogEntry().matches(var2);
   }

   private void Ж(long var1) {
      int var3;
      do {
         var3 = 901 + ThreadLocalRandom.current().nextInt(3);
      } while (var3 == this.ДЙ);

      this.х(var3, var1);
      this.ак = var1 + 120000L;
      this.а3 = var1;
   }

   private void и(boolean var1, boolean var2, boolean var3, boolean var4) {
      if (MC.player != null && MC.player.input != null) {
         Input var5 = MC.player.input.keyPresses;
         if (var5 != null) {
            MC.player.input.keyPresses = new Input(var1, var2, var3, var4, var5.jump(), var5.shift(), var5.sprint());
         }
      }
   }

   private List<FunTimeModule.Product> ж3() {
      return Collections.unmodifiableList(this.Зт);
   }

   private String и(double var1) {
      return Math.abs(var1 - Math.rint(var1)) < 0.05 ? String.format(Locale.ROOT, Зяъ, var1) : String.format(Locale.ROOT, ЗяЛ, var1).replaceAll(ЗяO, "");
   }

   public void жЙ(boolean var1) {
      this.хЦ = var1;
      this.autoBuySetting.setValue(Boolean.valueOf(var1));
      this.Щч();
   }

   public void жэ(int var1) {
      this.Др = Mth.clamp(var1, 0, 100);
      this.parsingDiscountSetting.setValue((float)this.Др);
   }

   private boolean жб(String var1) {
      Long var2 = this.ЗЯ.get(var1);
      if (var2 == null) {
         return false;
      } else if (System.currentTimeMillis() >= var2) {
         this.ЗЯ.remove(var1);
         return false;
      } else {
         return true;
      }
   }

   public int и5() {
      int var1 = 0;

      for (FunTimeModule.Product var3 : this.жМ()) {
         if (var3.enabled()) {
            var1++;
         }
      }

      return var1;
   }

   public FunTimeModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.AUTOBUY);
      this.serverSetting = new ModeSetting(З4Ю, new SettingOption(З4ъ), new SettingOption(З4Л));
      this.wholeLotPriceSetting = new BooleanSetting(З4O, false);
      this.auctionCommandSetting = new TextSetting(З4Т, З4Ч);
      this.O = ItemStack.EMPTY;
      this.ДР = -1;
      this.Дз = -1;
      this.Зй = new HashMap<>();
      this.autoBuySetting = new BooleanSetting(З4в, false);
      this.parsePricesSetting = new BooleanSetting(З4ж, false);
      this.autoReparseSetting = new BooleanSetting(З4щ, false);
      this.parsingDiscountSetting = new SliderSetting(З47, 30.0F, 0.0F, 100.0F).withStep(1.0F);
      this.Др = 25;
      this.ДГ = -1;
      this.Дт = -1;
      this.ДА = -1;
      this.Дг = -1;
      this.ДЙ = -1;
      this.ЗЯ = new HashMap<>();

      for (SpecialItemCatalog.CatalogItem var2 : SpecialItemCatalog.З0) {
         this.и(var2);
      }

      for (ReallyWorldItemCatalog.CatalogEntry var5 : ReallyWorldItemCatalog.method_30_34()) {
         SliderSetting var3 = new SliderSetting("RW:builtin:" + var5.name(), 0.0F, 0.0F, 1.0E9F).withStep(100.0F);
         this.Зр.add(new FunTimeModule.Product(var5.name(), var3, this.жИ(var5.name()), new String[0], null, var5));
      }

      BuiltInRegistries.ITEM
         .stream()
         .filter(var0 -> var0 != Items.AIR)
         .sorted(Comparator.comparing(var0 -> BuiltInRegistries.ITEM.getKey(var0).toString()))
         .forEach(var1 -> {
            String var2x = BuiltInRegistries.ITEM.getKey(var1).toString();
            String var3x = ReallyWorldItemCatalog.method_426__String_10kvj7p(var1);
            SliderSetting var4 = new SliderSetting("RW:vanilla:" + var2x, 0.0F, 0.0F, 1.0E9F).withStep(100.0F);
            this.ЗГ.add(new FunTimeModule.Product(var3x, var4, this.жИ(var3x), new String[0], null, null, var1));
         });
      this.Зт.addAll(this.Зр);
      this.Зт.addAll(this.ЗГ);
      this.addSettings(
         new Setting[]{
            this.serverSetting, this.autoBuySetting, this.wholeLotPriceSetting.visibleWhen(this::щу), this.auctionCommandSetting.visibleWhen(this::щу)
         }
      );
      this.addSettings(this.Зз.stream().map(FunTimeModule.Product::setting).toArray(SliderSetting[]::new));
   }

   private void А(long var1) {
      MC.player.connection.sendCommand(Зя必);
      this.аЬ = var1;
      this.а9 = 0L;
   }

   private void ы(long var1) {
      this.ДФ++;
      this.ДЮ = 0;
      this.аХ = var1;
      this.а1 = var1 + 250L;
   }

   private void и(AbstractContainerMenu var1, int var2) {
      MC.gameMode.handleContainerInput(var1.containerId, var2, 0, ContainerInput.PICKUP, MC.player);
   }

   public String е(long var1) {
      if (var1 <= 0L) {
         return З4п;
      } else if (var1 >= 1000000L) {
         double var5 = (double)var1 / 1000000.0;
         return this.и(var5) + "м";
      } else if (var1 >= 1000L) {
         double var3 = (double)var1 / 1000.0;
         return this.и(var3) + "к";
      } else {
         return String.format(Locale.ROOT, З4К, var1).replace(',', ' ');
      }
   }

   public boolean щу() {
      return this.serverSetting.is(З4Я);
   }

   public void ЩК() {
      this.жЙ(false);
      this.wholeLotPriceSetting.setValue(Boolean.valueOf(!this.wholeLotPriceSetting.getValue()));
   }

   private void Цх() {
      this.ад = 0L;
      this.аИ = 0L;
      this.ДГ = -1;
      this.Дт = -1;
   }

   private void и(AbstractContainerMenu var1, long var2) {
      int var4 = AuctionMenuParser.getRefreshSlot(var1);
      if (var4 >= 0) {
         this.ДР = var1.containerId;
         this.Дз = var1.getStateId();
         this.аВ = 0L;
         this.аО = var2;
         this.аб = var2;
         this.и(var1, var4);
      }
   }

   private void ЦД() {
      this.х5 = false;
      this.Цс();
   }

   @Override
   public void loadSettings(JsonObject var1) {
      this.жЙ(false);
      super.loadSettings(var1);

      for (FunTimeModule.Product var3 : this.ЗГ) {
         JsonObject var4 = null;
         if (var1 != null && var1.has(З46)) {
            JsonObject var5 = var1.getAsJsonObject(З48);
            if (var5.has(var3.setting().getName()) && var5.get(var3.setting().getName()).isJsonObject()) {
               var4 = var5.getAsJsonObject(var3.setting().getName());
            }
         }

         var3.enchantments().loadJson(var4);
      }

      for (FunTimeModule.Product var11 : this.ж3()) {
         var11.setting().setClampedValue(0.0F);
         if (var1 != null && var1.has(З4ю)) {
            JsonObject var13 = var1.getAsJsonObject(З4м);
            if (var13.has(var11.setting().getName())) {
               var11.setting().setClampedValue(var13.get(var11.setting().getName()).getAsFloat());
            }
         }
      }

      if (var1 != null && var1.has(З4ь)) {
         JsonObject var10 = var1.getAsJsonObject(З4и);
         int var12 = 0;

         for (ReallyWorldItemCatalog.CatalogEntry var15 : ReallyWorldItemCatalog.method_30_43b()) {
            String var6 = "RW:" + var12++;
            if (var10.has(var6)) {
               for (FunTimeModule.Product var8 : this.Зр) {
                  if (!var10.has(var8.setting().getName())
                     && this.жИ(var8.name()).equals(this.жИ(var15.name()))
                     && var8.reallyWorldProduct().sample().get(З4е).equals(var15.sample().get(З4М))) {
                     var8.setting().setClampedValue(var10.get(var6).getAsFloat());
                  }
               }
            }
         }
      }

      this.хй = this.щу();
      this.жЙ(false);
   }

   private boolean и(ContainerScreen var1) {
      String var2 = this.жИ(var1.getTitle().getString());
      return var2.contains(Зят) || var2.contains(ЗяА);
   }

   private String жИ(String var1) {
      return StringUtil.stripColor(var1 == null ? "" : var1).toLowerCase(Locale.ROOT).replace('ё', 'е').replaceAll(Зяг, ЗяЖ).trim();
   }

   public static record Product(
      String name,
      SliderSetting setting,
      String normalizedName,
      String[] aliases,
      SpecialItemCatalog.CatalogItem catalogEntry,
      ReallyWorldItemCatalog.CatalogEntry reallyWorldProduct,
      Item vanillaItem,
      ItemEnchantmentRequirements enchantments
   ) {
      public Product(
         String var1, SliderSetting var2, String var3, String[] var4, SpecialItemCatalog.CatalogItem var5, ReallyWorldItemCatalog.CatalogEntry var6, Item var7
      ) {
         this(var1, var2, var3, var4, var5, var6, var7, new ItemEnchantmentRequirements());
      }

      public Product(String var1, SliderSetting var2, String var3, String[] var4, SpecialItemCatalog.CatalogItem var5) {
         this(var1, var2, var3, var4, var5, null, null);
      }

      public Product(String var1, SliderSetting var2, String var3, String[] var4, SpecialItemCatalog.CatalogItem var5, ReallyWorldItemCatalog.CatalogEntry var6) {
         this(var1, var2, var3, var4, var5, var6, null);
      }

      public long price() {
         return this.setting.getValue().longValue();
      }

      public boolean enabled() {
         return this.price() > 0L;
      }

      public ItemStack stack() {
         if (this.vanillaItem != null) {
            return new ItemStack(this.vanillaItem);
         } else if (this.reallyWorldProduct != null) {
            return this.reallyWorldProduct.stack();
         } else {
            ItemStack var1 = FuntimeItemCatalog.getHeadStack(FunTimeModule.жЧ(this.name));
            return var1 != null ? var1.copy() : this.catalogEntry.stack();
         }
      }

      public boolean matches(ItemStack var1) {
         if (this.vanillaItem == null) {
            return this.reallyWorldProduct != null ? this.reallyWorldProduct.matches(var1) : this.catalogEntry.matches(var1);
         } else if (var1.is(this.vanillaItem) && !var1.has(DataComponents.CUSTOM_NAME)) {
            ItemLore var2 = (ItemLore)var1.get(DataComponents.LORE);
            if (var2 != null) {
               for (Component var4 : var2.lines()) {
                  String var5 = StringUtil.stripColor(var4.getString()).trim();
                  if (var5.toLowerCase(Locale.ROOT).startsWith("продавец:")) {
                     break;
                  }

                  if (!var5.isBlank()) {
                     return false;
                  }
               }
            }

            return this.enchantments.matchesStack(var1);
         } else {
            return false;
         }
      }
   }
}
