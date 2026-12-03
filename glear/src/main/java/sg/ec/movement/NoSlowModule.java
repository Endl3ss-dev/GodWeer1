package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.multiplayer.prediction.BlockStatePredictionHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ClientboundPingPacket;
import net.minecraft.network.protocol.common.ServerboundPongPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityDataPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.network.syncher.SynchedEntityData.DataValue;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Items;

public class NoSlowModule extends Module {
   private final ModeSetting modeSetting;
   private final CopyOnWriteArrayList<Packet<?>> П;
   private int РЩ;
   private boolean 必в;
   private boolean 必ж;
   private boolean 必щ;
   private final EventListener<ItemUseSlowdownEvent> itemUseSlowdownEventListener;
   private final EventListener<PacketSendEvent> packetSendEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private static final String MODULE_NAME = new String("NoSlow");
   private static final String MODULE_DESCRIPTION = new String("Убирает замедление");
   private static final String сlм = new String("Режим");
   private static final String сlь = new String("Ванильный");
   private static final String сlи = new String("ReallyWorld");
   private static final String сlе = new String("Выбрасывание");
   private static final String сlМ = new String("Грим 73");
   private static final String сlч = new String("GroundedGrim");
   private static final String сlп = new String("Ванильный");
   private static final String сlЫ = new String("ReallyWorld");
   private static final String сl诶 = new String("Выбрасывание");
   private static final String сlБ = new String("Грим 73");
   private static final String сl西 = new String("GroundedGrim");
   private static final String сlК = new String("Грим 73");
   private static final String сl弟 = new String("ReallyWorld");
   private static final String сlО = new String("GroundedGrim");
   private static final String сlВ = new String("Грим 73");
   private static final String сlЬ = new String("Shard");
   private static final String сlУ = new String("GroundedGrim");

   private Byte й(ClientboundSetEntityDataPacket var1) {
      int var2 = 8;

      for (DataValue sx : var1.packedItems()) {
         if (sx.id() == var2) {
            Object var6 = sx.value();
            if (var6 instanceof Byte) {
               return (Byte)var6;
            }
         }
      }

      return null;
   }

   private int йф() {
      BlockStatePredictionHandler var1 = MC.level.getBlockStatePredictionHandler();
      BlockStatePredictionHandler var2 = var1.startPredicting();

      int var3;
      try {
         var3 = var2.currentSequence();
      } catch (Throwable var6) {
         if (var2 != null) {
            try {
               var2.close();
            } catch (Throwable var5) {
               var6.addSuppressed(var5);
            }
         }

         throw var6;
      }

      if (var2 != null) {
         var2.close();
      }

      return var3;
   }

   @Override
   public void loadSettings(JsonObject var1) {
      JsonObject var2 = SettingOptionMigration.migrate(var1, this.modeSetting.getName(), сlЬ, сlУ);
      super.loadSettings(var2);
   }

   @Override
   public void onDisable() {
      this.ЖЙ();
   }

   public void м(PacketSendEvent var1) {
      if (!this.зГ()) {
         this.ЖЙ();
      } else if (this.必в) {
         if (var1.getPacket() instanceof ServerboundPongPacket var2) {
            if (!this.必щ && var2.getId() != this.РЩ) {
               return;
            }

            this.必щ = true;
            this.П.add(var2);
            var1.setCancelled(true);
         } else if (this.Ю(var1.getPacket())) {
            this.ЖЙ();
         }
      }
   }

   public NoSlowModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.modeSetting = new ModeSetting(
         сlм, new SettingOption(сlь), new SettingOption(сlи), new SettingOption(сlе), new SettingOption(сlМ), new SettingOption(сlч)
      );
      this.П = new CopyOnWriteArrayList<>();
      this.itemUseSlowdownEventListener = this::и;
      this.packetSendEventListener = this::м;
      this.packetReceiveEventListener = this::кБ;
      this.playerTickEventListener = var1 -> {
         if (!this.зГ()) {
            this.ЖЙ();
         }
      };
      this.addSettings(new Setting[]{this.modeSetting});
   }

   public void кБ(PacketReceiveEvent var1) {
      if (!this.зГ()) {
         this.ЖЙ();
      } else if (var1.getPacket() instanceof ClientboundPlayerPositionPacket) {
         this.ЖЙ();
      } else {
         if (var1.getPacket() instanceof ClientboundSetEntityMotionPacket var2) {
            ClientboundSetEntityMotionPacket var10000 = var2;

            int motionEntityId;
            try {
               motionEntityId = var10000.id();
            } catch (Throwable var9) {
               throw new MatchException(var9.toString(), var9);
            }

            var10000 = var2;

            try {
               var10000.movement();
            } catch (Throwable var8) {
               throw new MatchException(var8.toString(), var8);
            }

            if (MC.level.getEntity(motionEntityId) instanceof LocalPlayer) {
               this.ЖЙ();
               return;
            }
         }

         if (var1.getPacket() instanceof ClientboundSetEntityDataPacket var5 && MC.level.getEntity(var5.id()) instanceof LocalPlayer) {
            Byte var14 = this.й(var5);
            if (var14 != null) {
               this.ЖЙ();
               this.必ж = (var14 & 1) != 0;
            }

            return;
         }

         if (this.必ж && var1.getPacket() instanceof ClientboundPingPacket var6) {
            this.必ж = false;
            this.必в = true;
            this.РЩ = var6.getId();
         }
      }
   }

   private void ЖЙ() {
      if (MC.getConnection() != null) {
         this.П.forEach(SilentPacketSender::sendSilently);
      }

      this.П.clear();
      this.必ж = false;
      this.必в = false;
      this.必щ = false;
      this.РЩ = 0;
   }

   private boolean зГ() {
      return MC.player != null && MC.level != null && (this.modeSetting.is(сlК) || this.modeSetting.is(сl弟) || this.modeSetting.is(сlО) && this.з弟());
   }

   private void 弟(ItemUseSlowdownEvent var1) {
      if (this.必щ) {
         if (MC.player.getUsedItemHand() == InteractionHand.OFF_HAND) {
            int var2 = MC.player.getInventory().selected;
            SilentPacketSender.sendSilently(new ServerboundSetCarriedItemPacket((var2 + 1) % 9));
            SilentPacketSender.sendSilently(new ServerboundSetCarriedItemPacket(var2));
            var1.setCancelled(true);
            return;
         }

         if (MC.player.isInWater()) {
            var1.setCancelled(true);
            return;
         }

         if (this.modeSetting.is(сlВ)) {
            var1.setCancelled(true);
         }
      }
   }

   public void и(ItemUseSlowdownEvent var1) {
      if (this.modeSetting.is(сlп)) {
         this.Б(var1);
      } else if (this.modeSetting.is(сlЫ)) {
         if (this.зГ()) {
            this.弟(var1);
         } else {
            this.ЖЙ();
         }
      } else if (this.modeSetting.is(сl诶)) {
         this.Г(var1);
      } else if (this.modeSetting.is(сlБ)) {
         this.弟(var1);
      } else if (this.modeSetting.is(сl西)) {
         if (this.з弟()) {
            this.弟(var1);
         } else {
            this.ЖЙ();
         }
      }
   }

   private boolean Ю(Object var1) {
      if (var1 instanceof ServerboundSetCarriedItemPacket || var1 instanceof ServerboundUseItemPacket || var1 instanceof ServerboundUseItemOnPacket) {
         return true;
      } else {
         if (var1 instanceof ServerboundPlayerActionPacket var2 && var2.getAction() == Action.RELEASE_USE_ITEM) {
            return true;
         }

         return false;
      }
   }

   private void Б(ItemUseSlowdownEvent var1) {
      var1.setCancelled(true);
   }

   private boolean з弟() {
      return MC.player != null && MC.player.isUsingItem() && (MC.player.getUseItem().is(Items.BOW) || MC.player.getUseItem().is(Items.CROSSBOW));
   }

   private void Г(ItemUseSlowdownEvent var1) {
      if (MC.player.isUsingItem() && MC.player.getUsedItemHand() == InteractionHand.MAIN_HAND && MC.player.getTicksUsingItem() == 0) {
         SilentPacketSender.sendSilently(new ServerboundPlayerActionPacket(Action.DROP_ALL_ITEMS, BlockPos.ZERO, MC.player.getDirection()));
      }

      var1.setCancelled(true);
   }
}
