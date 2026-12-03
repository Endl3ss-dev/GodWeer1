package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundBossEventPacket;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.network.protocol.game.ClientboundBossEventPacket.Handler;
import net.minecraft.util.StringUtil;
import net.minecraft.world.BossEvent.BossBarColor;
import net.minecraft.world.BossEvent.BossBarOverlay;

public final class AutoContractModule extends Module {
   private final SliderSetting Н诶;
   private final KeybindSetting disableKeybindSetting;
   private final ElapsedTimer elapsedTimer;
   private boolean хы;
   private boolean хш;
   private boolean хц;
   private UUID Ж;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<InputKeyEvent> inputKeyEventListener;
   private static final String MODULE_NAME = new String("AutoContract");
   private static final String MODULE_DESCRIPTION = new String("Автоматически ищет цель, на указанном вами грифе");
   private static final String хЬф = new String("Гриф");
   private static final float хЬл = 96.0F;
   private static final String хЬД = new String("Клавиша отключения");
   private static final String хЬШ = new String("Вы находитесь в PVP-режиме!");
   private static final String хЬР = new String("Укажите цель! .autocontract <name> | .act <name>");
   private static final String хЬз = new String("Ваша цель");
   private static final String хЬр = new String("Найден нужный игрок");
   private static final String хЬГ = new String("Ваша цель");
   private static final String хЬт = new String("Не спамь!");
   private static final String хЬА = new String("Не получилось");
   private static final String хЬг = new String("К сожалению сервер переполнен");
   private static final String хЬЖ = new String("Подождите 20 секунд!");
   private static final String хЬЭ = new String("большой поток игроков");
   private static final long хЬЙ = 600L;
   private static final String хЬФ = new String("contract get");

   @Override
   public void onDisable() {
      this.хы = false;
      this.хш = false;
      this.elapsedTimer.reset();
      super.onDisable();
   }

   private boolean method_31_418() {
      return this.хц;
   }

   private void мФ(PlayerTickEvent var1) {
      if (MC.player != null && MC.getConnection() != null) {
         if (this.хы && this.elapsedTimer.hasElapsed(600L)) {
            this.нш();
            this.хы = false;
         }

         boolean var2 = true;
         String var3 = AutoContractCommand.лП;
         if (var3 != null) {
            for (PlayerInfo var5 : MC.getConnection().getOnlinePlayers()) {
               if (var5.getProfile().name().equals(var3)) {
                  var2 = false;
                  break;
               }
            }
         }

         if (this.хш && !var2) {
            MC.player.connection.sendCommand(хЬФ);
            this.хш = false;
         }
      }
   }

   @Override
   public void onEnable() {
      this.хы = false;
      this.хш = false;
      this.elapsedTimer.reset();
      if (AutoContractCommand.лП != null) {
         this.нш();
      }

      super.onEnable();
   }

   public AutoContractModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.Н诶 = new SliderSetting(хЬф, 1.0F, 1.0F, 96.0F).withStep(1.0F);
      this.disableKeybindSetting = new KeybindSetting(хЬД, -1);
      this.elapsedTimer = new ElapsedTimer();
      this.packetReceiveEventListener = this::Х;
      this.playerTickEventListener = this::мФ;
      this.inputKeyEventListener = this::Д;
      this.addSettings(new Setting[]{this.Н诶, this.disableKeybindSetting});
   }

   private void нш() {
      AutoJoinerModule var1 = DimasikClient.getInstance().getManagers().getModules().getAutoJoiner();
      var1.Ы(this.Н诶.getValue().intValue());
   }

   private void Д(InputKeyEvent var1) {
      if (this.disableKeybindSetting.getValue() == var1.getKeyCode() && var1.getAction() == 1) {
         this.toggle();
      }
   }

   private void С(ClientboundBossEventPacket var1) {
      var1.dispatch(new Handler() {
         private static final String аБП = new String("pvp");
         private static final String аБф = new String("у вас осталось");

         {
            Objects.requireNonNull(AutoContractModule.this);
         }

         public void add(UUID var1, Component var2, float var3, BossBarColor var4, BossBarOverlay var5, boolean var6, boolean var7, boolean var8) {
            String var9 = StringUtil.stripColor(var2.getString()).toLowerCase(Locale.ROOT);
            if (var9.contains(аБП) || var9.contains(аБф)) {
               AutoContractModule.this.хц = true;
               AutoContractModule.this.Ж = var1;
            }
         }

         public void remove(UUID var1) {
            if (AutoContractModule.this.Ж != null && AutoContractModule.this.Ж.equals(var1)) {
               AutoContractModule.this.хц = false;
               AutoContractModule.this.Ж = null;
            }
         }
      });
   }

   private void Х(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundBossEventPacket var2) {
         this.С(var2);
      }

      if (this.method_31_418()) {
         ChatMessages.show(хЬШ);
         this.toggle();
      } else if (AutoContractCommand.лП == null) {
         ChatMessages.show(хЬР);
         this.toggle();
      } else {
         if (var1.getPacket() instanceof ClientboundLoginPacket) {
            this.хш = true;
         }

         if (var1.getPacket() instanceof ClientboundSystemChatPacket var5) {
            String var7 = StringUtil.stripColor(var5.content().getString());
            if (var7 == null) {
               var7 = var5.content().getString();
            }

            String var4 = AutoContractCommand.лП;
            if (var7.contains(хЬз) && var7.contains(var4)) {
               ChatMessages.show(хЬр);
               this.toggle();
            } else if (var7.contains(хЬГ) || var7.contains(хЬт) || var7.contains(хЬА)) {
               this.хш = false;
               this.хы = true;
               this.elapsedTimer.reset();
            } else if (var7.contains(хЬг) || var7.contains(хЬЖ) || var7.contains(хЬЭ)) {
               this.хы = true;
               this.elapsedTimer.reset();
            }
         }
      }
   }
}
