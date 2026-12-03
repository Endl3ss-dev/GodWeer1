package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.tree.RootCommandNode;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.common.ClientboundPingPacket;

public final class ACDetectorModule extends Module {
   private static final int ЗК = 5;
   private static final long Ел = 0L;
   private static final int З弟 = 0;
   private Object Ш;
   private boolean ЕЪ;
   private boolean Ей;
   private boolean ЕЯ;
   private int ЗО;
   private int ЗВ;
   private long ЕД;
   private boolean ЕЦ;
   private boolean Е4;
   private int ЗЬ;
   private long ЕШ;
   private boolean Ея;
   private int ЗУ;
   private int Зб;
   private long ЕР;
   private boolean Е5;
   private int ЗС;
   private int Зд;
   private long Ез;
   private boolean Еэ;
   private int ЗИ;
   private int З9;
   private long Ер;
   private boolean Е2;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener = this::Ж;
   private final EventListener<PlayerTickEvent> playerTickEventListener = var1 -> this.ус();
   private static final String MODULE_NAME = new String("ACDetector");
   private static final String MODULE_DESCRIPTION = new String("Определяет вероятный античит по Ping и доступным командам");
   private static final String ЕиВ = new String("ncp");
   private static final String ЕиЬ = new String("nocheatplus");
   private static final String ЕиУ = new String("Команда NCP доступна: возможен NoCheatPlus");
   private static final String Еиб = new String("aac");
   private static final String ЕиС = new String("Команда AAC доступна: возможен AAC");
   private static final String Еид = new String("intave");
   private static final String ЕиИ = new String("Команда Intave доступна: возможен Intave AC");
   private static final long Еи9 = 10000000000L;
   private static final String Еик = new String("Возможен Grim AC или его форк; версия не определена");
   private static final int Еи3 = -65536;
   private static final int Еи衣 = -178978816;
   private static final long ЕиХ = 10000000000L;
   private static final String Еи1 = new String("Возможен Intave AC; версия не определена");
   private static final long Еин = 10000000000L;
   private static final String Еи_ = new String("Возможен Matrix AC; версия не определена");
   private static final long Еи0 = 10000000000L;
   private static final String Еиу = new String("Возможен Polar AC; версия не определена");
   private static final long ЕиI = 10000000000L;
   private static final String Еиы = new String("Возможен Vulcan AC; версия не определена");
   private static final String Еиш = new String("ACDetector");

   private synchronized void уМ() {
      ClientPacketListener var1 = MC.getConnection();
      if (var1 != this.Ш) {
         this.уЗ();
         this.Ш = var1;
      }
   }

   private synchronized void Ж(PacketReceiveEvent var1) {
      this.уМ();
      if (this.Ш != null && var1.getPacket() instanceof ClientboundPingPacket var2) {
         int var7 = var2.getId();
         long var4 = System.nanoTime();
         this.method_5f(var7, var4);
         this.у(var7, var4);
         if (var7 <= 0 && var7 >= -32767) {
            this.щ(var7, var4);
            this.Д(var7, var4);
            int var6 = this.ЗС == -32767 ? 0 : this.ЗС - 1;
            this.Зд = this.Зд > 0 && var4 - this.Ез <= 10000000000L && var7 == var6 ? this.Зд + 1 : 1;
            this.ЗС = var7;
            this.Ез = var4;
            if (this.Зд >= 5 && !this.Еэ) {
               this.Еэ = true;
               this.method_413__void(Еик);
            }
         }
      }
   }

   @Override
   public synchronized void onDisable() {
      this.уЗ();
   }

   private void у(int var1, long var2) {
      if (this.Зб > 0 && var2 - this.ЕР <= 10000000000L && var1 == this.ЗУ + 1) {
         this.Зб++;
      } else {
         if ((var1 < 95 || var1 > 105) && (var1 < -20005 || var1 > -19995)) {
            return;
         }

         this.Зб = 1;
      }

      this.ЗУ = var1;
      this.ЕР = var2;
      if (this.Зб >= 5 && !this.Е5) {
         this.Е5 = true;
         this.method_413__void(Еи_);
      }
   }

   public ACDetectorModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
   }

   private void щ(int var1, long var2) {
      if (this.З9 > 0 && var2 - this.Ер <= 10000000000L && var1 == this.ЗИ + 1) {
         this.З9++;
         this.ЗИ = var1;
         this.Ер = var2;
      } else {
         if (var1 < -23772 || var1 > -23762) {
            return;
         }

         this.З9 = 1;
         this.ЗИ = var1;
         this.Ер = var2;
      }

      if (this.З9 >= 5 && !this.Е2) {
         this.Е2 = true;
         this.method_413__void(Еиы);
      }
   }

   private void method_413__void(String var1) {
      Object var2 = this.Ш;
      MC.execute(() -> {
         synchronized (this) {
            if (!this.isEnabled() || MC.getConnection() != var2) {
               return;
            }
         }

         ChatMessages.showWithPrefix(var1, Еиш);
      });
   }

   private void Д(int var1, long var2) {
      if (!this.ЕЦ || var2 - this.ЕД > 10000000000L) {
         this.ЗВ = 0;
      } else if (this.ЗВ > 0 && var1 == this.ЗО - 1) {
         this.ЗВ++;
      } else if (var1 < 0 && var1 - this.ЗО >= 100) {
         this.ЗВ = 1;
      } else {
         this.ЗВ = 0;
      }

      this.ЗО = var1;
      this.ЕД = var2;
      this.ЕЦ = true;
      if (this.ЗВ >= 4 && !this.Е4) {
         this.Е4 = true;
         this.method_413__void(Еиу);
      }
   }

   private synchronized void ус() {
      this.уМ();
      ClientPacketListener var1 = MC.getConnection();
      if (var1 != null && MC.player != null) {
         RootCommandNode var2 = var1.getCommands().getRoot();
         if (!this.ЕЪ && (var2.getChild(ЕиВ) != null || var2.getChild(ЕиЬ) != null)) {
            this.ЕЪ = true;
            this.method_413__void(ЕиУ);
         }

         if (!this.Ей && var2.getChild(Еиб) != null) {
            this.Ей = true;
            this.method_413__void(ЕиС);
         }

         if (!this.ЕЯ && var2.getChild(Еид) != null) {
            this.ЕЯ = true;
            this.method_413__void(ЕиИ);
         }
      }
   }

   private void method_5f(int var1, long var2) {
      if ((var1 & -65536) == -178978816) {
         this.ЗЬ = this.ЗЬ > 0 && var2 - this.ЕШ <= 10000000000L ? this.ЗЬ + 1 : 1;
         this.ЕШ = var2;
         if (this.ЗЬ >= 3 && !this.Ея) {
            this.Ея = true;
            this.method_413__void(Еи1);
         }
      }
   }

   @Override
   public synchronized void onEnable() {
      this.уЗ();
   }

   private void уЗ() {
      this.Ш = null;
      this.ЕЪ = false;
      this.Ей = false;
      this.ЕЯ = false;
      this.ЗО = 0;
      this.ЗВ = 0;
      this.ЕД = 0L;
      this.ЕЦ = false;
      this.Е4 = false;
      this.ЗЬ = 0;
      this.ЕШ = 0L;
      this.Ея = false;
      this.ЗУ = 0;
      this.Зб = 0;
      this.ЕР = 0L;
      this.Е5 = false;
      this.Зд = 0;
      this.ЗС = 0;
      this.Ез = 0L;
      this.Еэ = false;
      this.ЗИ = 0;
      this.З9 = 0;
      this.Ер = 0L;
      this.Е2 = false;
   }
}
