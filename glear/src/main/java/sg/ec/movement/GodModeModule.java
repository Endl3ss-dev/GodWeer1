package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Locale;
import net.minecraft.client.KeyMapping;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.util.StringUtil;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.level.block.Blocks;
import sg.mx.BossHealthOverlayAccessor;

public final class GodModeModule extends Module {
   private static final long Еб = 5000L;
   private final ModeSetting modeSetting;
   private long ЕС;
   private long Ед;
   private long ЕИ;
   private int ЩЯ;
   private int ЩЦ;
   private String ЗО;
   private boolean З5;
   private boolean Зэ;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<PacketSendEvent> packetSendEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<InputKeyEvent> inputKeyEventListener;
   private static final String MODULE_NAME = new String("GodMode");
   private static final String MODULE_DESCRIPTION = new String("Режимы GodMode для ReallyWorld");
   private static final String Нпр = new String("Режим");
   private static final String НпГ = new String("Без движения RW");
   private static final String Нпт = new String("Полный RW");
   private static final String НпА = new String("Полный RW");
   private static final String Нпг = new String("warp");
   private static final String НпЖ = new String("Полный RW");
   private static final String НпЭ = new String("warp");
   private static final String НпЙ = new String("Без движения RW");
   private static final String НпФ = new String("Полный RW");
   private static final double НпЮ = 2.0;
   private static final double Нпъ = 2.0;
   private static final double НпЛ = 2.0;
   private static final double НпO = 2.0;
   private static final double НпТ = 2.0;
   private static final double НпЧ = 2.0;
   private static final long Нпв = 500L;
   private static final long Нпж = 1000L;
   private static final long Нпщ = 700L;
   private static final String Нп7 = new String("Полный RW");
   private static final String Нпl = new String("Без движения RW");
   private static final long Нпо = 5000L;
   private static final String НпЪ = new String("Полный RW");
   private static final String Нпй = new String("Вы находитесь в PVP-режиме!");
   private static final String НпЯ = new String("вы успешно телепортированы на варп");
   private static final String НпЦ = new String("вы не можете телепортироваться в pvp режиме");
   private static final String Нп4 = new String("⚔");
   private static final String Нпя = new String("PVP");

   private void l(PacketSendEvent var1) {
      if (this.modeSetting.is(Нпl) && this.ЕС != 0L) {
         long var2 = System.currentTimeMillis() - this.ЕС;
         if (var2 >= 0L && var2 < 5000L && var1.getPacket() instanceof ServerboundAcceptTeleportationPacket) {
            var1.setCancelled(true);
         }
      }
   }

   private void ЕА() {
      if (MC.player != null && MC.level != null) {
         int var1 = (int)(MC.player.getX() - 2.0);
         int var2 = (int)(MC.player.getX() + 2.0);
         int var3 = (int)(MC.player.getY() - 2.0);
         int var4 = (int)(MC.player.getY() + 2.0);
         int var5 = (int)(MC.player.getZ() - 2.0);
         int var6 = (int)(MC.player.getZ() + 2.0);

         for (int var7 = var1; var7 < var2; var7++) {
            for (int var8 = var3; var8 < var4; var8++) {
               for (int var9 = var5; var9 < var6; var9++) {
                  BlockPos var10 = BlockPos.containing((double)var7, (double)var8, (double)var9);
                  if (MC.level.getBlockState(var10).is(Blocks.NETHER_PORTAL)) {
                     this.ЕС = System.currentTimeMillis();
                  }
               }
            }
         }
      }
   }

   @Override
   public void onDisable() {
      this.ЕO();
      this.ЕС = 0L;
      this.ЗО = null;
      super.onDisable();
   }

   public GodModeModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.modeSetting = new ModeSetting(Нпр, new SettingOption(НпГ), new SettingOption(Нпт));
      this.ЩЯ = -1;
      this.ЩЦ = -1;
      this.playerTickEventListener = this::ц;
      this.packetSendEventListener = this::l;
      this.packetReceiveEventListener = this::Э;
      this.inputKeyEventListener = this::ф;
      this.addSettings(new Setting[]{this.modeSetting});
   }

   private void ЕO() {
      this.Ед = System.currentTimeMillis();
      this.ЕИ = 0L;
      this.ЩЯ = MC.player == null ? -1 : MC.player.getInventory().getSelectedSlot();
      this.ЩЦ = -1;
      this.З5 = false;
      this.Зэ = false;
   }

   private void ф(InputKeyEvent var1) {
      if (this.modeSetting.is(Нп7) && var1.getAction() == 1) {
         if (MC.gui.screen() != null && var1.getKeyCode() >= 0 && var1.getKeyCode() <= 7) {
            this.ЕИ = System.currentTimeMillis();
         } else if (MC.options != null) {
            for (KeyMapping var5 : MC.options.keyHotbarSlots) {
               if (var5.key.getValue() == var1.getKeyCode()) {
                  this.ЕИ = System.currentTimeMillis();
                  return;
               }
            }
         }
      }
   }

   private void Е_() {
      if (MC.player != null && MC.gameMode != null) {
         AbstractContainerMenu var1 = MC.player.containerMenu;
         boolean var2 = var1 != null && !(var1 instanceof InventoryMenu);
         if (var2) {
            this.ЩЦ = var1.containerId;
         }

         int var3 = MC.player.getInventory().getSelectedSlot();
         if (this.ЩЯ >= 0 && var3 != this.ЩЯ) {
            this.ЕИ = System.currentTimeMillis();
         }

         this.ЩЯ = var3;
         if (var2 && System.currentTimeMillis() - this.Ед >= 500L && !this.З5) {
            MC.gameMode.handleContainerInput(var1.containerId, 21, 0, ContainerInput.QUICK_MOVE, MC.player);
            this.З5 = true;
         }

         if (System.currentTimeMillis() - this.Ед >= 1000L && !this.Зэ && !MC.options.keyJump.isDown()) {
            MC.gui.setScreen(null);
            this.Зэ = true;
         }

         if (this.З5 && this.Чж() && this.ЩЦ >= 0 && System.currentTimeMillis() - this.ЕИ >= 700L) {
            MC.gameMode.handleContainerInput(this.ЩЦ, 11, 0, ContainerInput.QUICK_MOVE, MC.player);
         }
      }
   }

   private boolean Чж() {
      return ((BossHealthOverlayAccessor)MC.gui.hud.getBossOverlay())
         .getBossBars()
         .values()
         .stream()
         .map(var0 -> var0.getName().getString())
         .anyMatch(var0 -> var0.contains(Нп4) || var0.contains(Нпя));
   }

   private void Э(PacketReceiveEvent var1) {
      if (this.modeSetting.is(НпЪ) && var1.getPacket() instanceof ClientboundSystemChatPacket var2) {
         String var5 = StringUtil.stripColor(var2.content().getString());
         if (var5 == null) {
            var5 = var2.content().getString();
         }

         String var4 = var5.toLowerCase(Locale.ROOT);
         if (var5.equalsIgnoreCase(Нпй) || var4.contains(НпЯ) || var4.contains(НпЦ)) {
            var1.setCancelled(true);
         }
      }
   }

   @Override
   public void onEnable() {
      this.ЕO();
      this.ЕС = 0L;
      this.ЗО = this.modeSetting.getSelectedOption() == null ? null : this.modeSetting.getSelectedOption().getName();
      if (this.modeSetting.is(НпА) && MC.player != null && MC.player.connection != null) {
         MC.player.connection.sendCommand(Нпг);
      }

      super.onEnable();
   }

   private void ц(PlayerTickEvent var1) {
      String var2 = this.modeSetting.getSelectedOption() == null ? null : this.modeSetting.getSelectedOption().getName();
      if (var2 != null && !var2.equals(this.ЗО)) {
         this.ЗО = var2;
         this.ЕO();
         this.ЕС = 0L;
         if (this.modeSetting.is(НпЖ) && MC.player != null && MC.player.connection != null) {
            MC.player.connection.sendCommand(НпЭ);
         }
      }

      if (this.modeSetting.is(НпЙ)) {
         this.ЕА();
      } else if (this.modeSetting.is(НпФ)) {
         this.Е_();
      }
   }
}
