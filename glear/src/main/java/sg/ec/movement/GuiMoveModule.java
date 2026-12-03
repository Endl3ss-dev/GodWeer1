package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.InputConstants;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Objects;
import java.util.Set;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.inventory.SignEditScreen;
import net.minecraft.network.protocol.game.ClientboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.world.inventory.ContainerInput;

public class GuiMoveModule extends Module {
   private final ModeSetting Э;
   private final ModeSetting swapModeSetting;
   private final SliderSetting stopTicksSetting;
   private boolean ЗO;
   private final InventoryMoveController З;
   private final EventListener<PacketSendEvent> packetSendEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<MovementInputEvent> movementInputEventListener;
   private final EventListener<SprintStartEvent> sprintStartEventListener;
   private final Set<Object> Ж;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private static final String MODULE_NAME = new String("GuiMove");
   private static final String MODULE_DESCRIPTION = new String("Свободное перемещение в гуишках");
   private static final String Щ8м = new String("Обход");
   private static final String Щ8ь = new String("Никакой");
   private static final String Щ8и = new String("Grim");
   private static final String Щ8е = new String("Grim2");
   private static final String Щ8М = new String("Режим свапов");
   private static final String Щ8ч = new String("Рейджовый");
   private static final String Щ8п = new String("Легитный");
   private static final String Щ8Ы = new String("Тики остановки");
   private static final float Щ8诶 = 20.0F;
   private static final String Щ8Б = new String("Grim2");
   private static final String Щ8西 = new String("Легитный");
   private static final String Щ8К = new String("Grim2");
   private static final String Щ8弟 = new String("Grim2");
   private static final String Щ8О = new String("Grim2");
   private static final String Щ8В = new String("Grim2");
   private static final String Щ8Ь = new String("Grim2");
   private static final String Щ8У = new String("Легитный");

   public boolean method_34_36() {
      return this.ЗO || !this.Ж.isEmpty() || this.З.л必();
   }

   public ModeSetting getSwapModeSetting() {
      return this.swapModeSetting;
   }

   public EventListener<PacketReceiveEvent> method_432__EventListener_1gvw892() {
      return this.packetReceiveEventListener;
   }

   public EventListener<PlayerTickEvent> method_43e__EventListener_1gvw892() {
      return this.playerTickEventListener;
   }

   public void к(PlayerTickEvent var1) {
      if (!BotWorldContexts.isBackgroundContext()) {
         this.З.method_5f(this.Э.is(Щ8Б), this.swapModeSetting.is(Щ8西) ? this.stopTicksSetting.getValue().intValue() : 2);
         KeyMapping[] var2 = new KeyMapping[]{MC.options.keyUp, MC.options.keyDown, MC.options.keyLeft, MC.options.keyRight, MC.options.keyJump};
         if (BotWorldContexts.hasLoadingWorld()
            || MC.gui.screen() instanceof MessengerScreen
            || MC.gui.screen() != null && MC.gui.screen().getFocused() instanceof EditBox var3 && var3.isFocused()) {
            for (KeyMapping var7 : var2) {
               var7.setDown(false);
            }
         } else if (!this.method_34_36() && !(MC.gui.screen() instanceof ChatScreen) && !(MC.gui.screen() instanceof SignEditScreen)) {
            for (KeyMapping var12 : var2) {
               boolean var13 = InputConstants.isKeyDown(MC.getWindow(), var12.key.getValue());
               var12.setDown(var13);
            }
         }
      }
   }

   public EventListener<PacketSendEvent> method_41d__EventListener_1gvw892() {
      return this.packetSendEventListener;
   }

   public void в(Object var1) {
      if (var1 != null) {
         this.Ж.add(var1);
      }
   }

   public void з(boolean var1) {
      this.ЗO = var1;
   }

   public EventListener<SprintStartEvent> l() {
      return this.sprintStartEventListener;
   }

   public GuiMoveModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.Э = new ModeSetting(Щ8м, new SettingOption(Щ8ь), new SettingOption(Щ8и), new SettingOption(Щ8е));
      this.swapModeSetting = new ModeSetting(Щ8М, 1, new SettingOption(Щ8ч), new SettingOption(Щ8п));
      this.stopTicksSetting = new SliderSetting(Щ8Ы, 1.0F, 0.0F, 20.0F).withStep(1.0F).visibleWhen(() -> this.swapModeSetting.is(Щ8У));
      this.ЗO = false;
      this.З = new InventoryMoveController();
      this.packetSendEventListener = var1 -> {
         if (!var1.isCancelled()
            && (this.Э.is(Щ8Ь) || this.З.лФ())
            && var1.getPacket() instanceof ServerboundContainerClickPacket var2
            && this.З.method_5f(var2)) {
            var1.setCancelled(true);
         }
      };
      this.packetReceiveEventListener = var1 -> {
         if (!BotWorldContexts.isBackgroundContext()
            && this.Э.is(Щ8В)
            && var1.getPacket() instanceof ClientboundContainerClosePacket var2
            && var2.getContainerId() == 0) {
            var1.setCancelled(true);
         }
      };
      this.movementInputEventListener = new EventListener<MovementInputEvent>() {
         {
            Objects.requireNonNull(GuiMoveModule.this);
         }

         public void onEvent(MovementInputEvent event) {
            this.handleEvent(event);
         }

         public void handleEvent(MovementInputEvent event) {
            if (!BotWorldContexts.isBackgroundContext()) {
               GuiMoveModule.this.З.Б(event);
            }
         }

         @Override
         public int getPriority() {
            return -1000;
         }
      };
      this.sprintStartEventListener = var1 -> {
         if (this.З.л必() && !BotWorldContexts.isBackgroundContext()) {
            var1.setAllowed(false);
         }
      };
      this.Ж = Collections.newSetFromMap(new IdentityHashMap<>());
      this.playerTickEventListener = this::к;
      this.addSettings(new Setting[]{this.Э, this.swapModeSetting, this.stopTicksSetting});
   }

   public InventoryMoveController method_34__IcM0EGmUO6KpkB5B_55hkj1() {
      return this.З;
   }

   public EventListener<MovementInputEvent> method_32__EventListener_1gvw892() {
      return this.movementInputEventListener;
   }

   public boolean method_34(int var1, ContainerInput var2) {
      return this.isEnabled() && (this.Э.is(Щ8К) || this.З.лФ()) && this.З.А(var1, var2);
   }

   public boolean method_34_447() {
      return this.isEnabled() && this.З.л必();
   }

   public Set<Object> method_442__Set_i9etj6() {
      return this.Ж;
   }

   public SliderSetting getStopTicksSetting() {
      return this.stopTicksSetting;
   }

   public ModeSetting method_41d__ModeSetting_auoqtu() {
      return this.Э;
   }

   public void method_32(Object var1) {
      if (var1 != null) {
         this.Ж.remove(var1);
      }
   }

   public boolean method_34_414() {
      return this.isEnabled() && (this.Э.is(Щ8弟) || this.З.лФ()) && this.З.method_38(this.Э.is(Щ8О));
   }

   @Override
   public void onDisable() {
      this.З.ШШ();
   }
}
