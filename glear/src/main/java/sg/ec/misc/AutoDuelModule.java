package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.authlib.GameProfile;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;

public final class AutoDuelModule extends Module {
   private static final String MODULE_NAME = new String("AutoDuel");
   private final ModeSetting modeSetting;
   private final SliderSetting duelPriceSetting;
   private final KeybindSetting disableKeybindSetting;
   private final List<String> Е6;
   private final ElapsedTimer elapsedTimer;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<InputKeyEvent> inputKeyEventListener;
   private int 必Б;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private static final String MODULE_DESCRIPTION = new String("Автоматически отправляет вызов на дуэль игрокам");
   private static final String ЩВ_ = new String("Режим");
   private static final String ЩВ0 = new String("Ball");
   private static final String ЩВу = new String("Shield");
   private static final String ЩВI = new String("Spikes");
   private static final String ЩВы = new String("Netherite");
   private static final String ЩВш = new String("CheatParadise");
   private static final String ЩВц = new String("Bow");
   private static final String ЩЬЕ = new String("Classic");
   private static final String ЩЬЗ = new String("Totems");
   private static final String ЩЬН = new String("NoDebuff");
   private static final String ЩЬЩ = new String("Цена дуэли");
   private static final String ЩЬх = new String("Клавиша отключения");
   private static final float ЩЬа = 500000.0F;
   private static final float ЩЬс = 1000.0F;
   private static final String ЩЬф = new String("Выбор набора (1/1)");
   private static final long ЩЬ必 = 800L;
   private static final long ЩЬП = 1000L;
   private static final String ЩЬД = new String("Настройка поединка");
   private static final long ЩЬл = 150L;
   private static final String ЩЬР = new String("начало");
   private static final long ЩЬШ = 150L;
   private static final String ЩЬз = new String("через");
   private static final String ЩЬр = new String("секунд!");
   private static final String ЩЬГ = new String("^\\w{3,16}$");
   private static final Pattern field_32 = Pattern.compile(ЩЬГ);

   public AutoDuelModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.modeSetting = new ModeSetting(
         ЩВ_,
         new SettingOption(ЩВ0),
         new SettingOption(ЩВу),
         new SettingOption(ЩВI),
         new SettingOption(ЩВы),
         new SettingOption(ЩВш),
         new SettingOption(ЩВц),
         new SettingOption(ЩЬЕ),
         new SettingOption(ЩЬЗ),
         new SettingOption(ЩЬН)
      );
      this.duelPriceSetting = new SliderSetting(ЩЬЩ, 0.0F, 0.0F, 500000.0F).withStep(1000.0F);
      this.disableKeybindSetting = new KeybindSetting(ЩЬх, -1);
      this.Е6 = new ArrayList<>();
      this.elapsedTimer = new ElapsedTimer();
      this.packetReceiveEventListener = this::method_36;
      this.inputKeyEventListener = this::Т;
      this.playerTickEventListener = this::хТ;
      this.addSettings(new Setting[]{this.modeSetting, this.duelPriceSetting, this.disableKeybindSetting});
   }

   @Override
   public void onEnable() {
      this.Е6.clear();
      this.必Б = 0;
      this.elapsedTimer.reset();
      super.onEnable();
   }

   @Override
   public void onDisable() {
      this.Е6.clear();
      this.必Б = 0;
      this.elapsedTimer.reset();
      super.onDisable();
   }

   private void Т(InputKeyEvent var1) {
      if (this.disableKeybindSetting.getValue() == var1.getKeyCode() && var1.getAction() == 1) {
         this.toggle();
      }
   }

   private void хТ(PlayerTickEvent var1) {
      if (MC.player != null && MC.getConnection() != null && MC.gameMode != null) {
         List var2 = MC.getConnection()
            .getOnlinePlayers()
            .stream()
            .map(PlayerInfo::getProfile)
            .<String>map(GameProfile::name)
            .filter(var0 -> field_32.matcher(var0).matches())
            .collect(Collectors.toList());
         if (this.elapsedTimer.hasElapsed(800L * (long)var2.size())) {
            this.Е6.clear();
            this.必Б = 0;
            this.elapsedTimer.reset();
         }

         if (!var2.isEmpty() && this.elapsedTimer.hasElapsed(1000L)) {
            if (this.必Б >= var2.size()) {
               this.必Б = 0;
            }

            String var3 = (String)var2.get(this.必Б);
            String var4 = MC.player.getGameProfile().name();
            if (!this.Е6.contains(var3) && !var3.equals(var4)) {
               int var5 = this.duelPriceSetting.getValue().intValue() + this.必Б % 2;
               MC.getConnection().sendCommand("duel " + var3 + " " + var5 + this.必Б % 2);
               System.out.println(var5);
               this.Е6.add(var3);
            }

            this.必Б++;
            this.elapsedTimer.reset();
         }

         if (MC.player.containerMenu instanceof ChestMenu var6 && MC.gui.screen() != null) {
            String var8 = MC.gui.screen().getTitle().getString();
            if (var8.contains(ЩЬф)) {
               if (!this.elapsedTimer.hasElapsed(150L)) {
                  return;
               }

               AutoDuelModule.DuelKit var9 = AutoDuelModule.DuelKit.valueOf(this.modeSetting.getSelectedOption().getName());
               MC.gameMode.handleContainerInput(var6.containerId, var9.ordinal(), 0, ContainerInput.QUICK_MOVE, MC.player);
               this.elapsedTimer.reset();
            } else if (var8.contains(ЩЬД)) {
               if (!this.elapsedTimer.hasElapsed(150L)) {
                  return;
               }

               MC.gameMode.handleContainerInput(var6.containerId, 0, 0, ContainerInput.QUICK_MOVE, MC.player);
               this.elapsedTimer.reset();
            }
         }
      }
   }

   private void method_36(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundSystemChatPacket var2) {
         String var4 = var2.content().getString().toLowerCase(Locale.ROOT);
         if (var4.contains(ЩЬР) && var4.contains(ЩЬз) && var4.contains(ЩЬр) || var4.isEmpty()) {
            this.toggle();
         }
      }
   }

   public static enum DuelKit {
      Shield,
      Spikes,
      Bow,
      Totems,
      NoDebuff,
      Ball,
      Classic,
      CheatParadise,
      Netherite;
   }
}
