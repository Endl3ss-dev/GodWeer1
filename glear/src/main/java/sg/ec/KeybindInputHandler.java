package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;

public class KeybindInputHandler extends ClientService {
   private String pendingMacroCommand = null;
   private int macroDelayTicks = 0;
   private final EventListener<InputKeyEvent> keyListener = this::onKeyInput;
   private final EventListener<PlayerTickEvent> tickListener = this::onPlayerTick;
   private static final String ЩУй = new String("Никакой");
   private static final String ЩУЯ = new String("Никакой");

   private void releaseHeldModules(int var1) {
      for (Module var3 : DimasikClient.getInstance().getManagers().getModules()) {
         if (var3.getKeyBinding().getKeyCode() == var1 && var3.getKeyBinding().getMode() == KeyBindMode.HOLD && var3.isEnabled()) {
            var3.disable();
         }
      }
   }

   public void onKeyInput(InputKeyEvent var1) {
      if (!DimasikClient.getInstance().getManagers().method_445__L5T1QCCjVKEnCU1H_1uf0v18().нл() && var1.getKeyCode() >= 0) {
         int var2 = var1.getAction();
         if (var2 == 1 || var2 == 0) {
            if (var2 == 0) {
               this.releaseHeldModules(var1.getKeyCode());
            } else if (MC.gui.screen() == null) {
               DimasikClient.getInstance().getManagers().getSoundpad().handleKey(var1.getKeyCode());

               for (Module var4 : DimasikClient.getInstance().getManagers().getModules()) {
                  if (var4.getKeyBinding().getKeyCode() == var1.getKeyCode()) {
                     if (var4.getKeyBinding().getMode() == KeyBindMode.HOLD) {
                        if (!var4.isEnabled()) {
                           var4.enable();
                        }
                     } else {
                        var4.toggle();
                     }
                  }

                  for (Setting var6 : var4.getMutableSettings()) {
                     if (var6 instanceof MultiToggleSetting) {
                        MultiToggleSetting var7 = (MultiToggleSetting)var6;

                        for (SettingOption var17 : var7.getValue()) {
                           int var18 = var17.getBinding().getKeyCode();
                           if (var18 >= 0 && var18 == var1.getKeyCode()) {
                              var17.setSelected(!var17.isSelected());
                           }
                        }
                     } else if (var6 instanceof ModeSetting var8) {
                        for (SettingOption var11 : var8.getValue()) {
                           int var12 = var11.getBinding().getKeyCode();
                           if (var12 >= 0 && var12 == var1.getKeyCode()) {
                              var8.select(var11);
                              break;
                           }
                        }
                     } else if (var6 instanceof BooleanSetting var9) {
                        int var10 = var9.getBinding().getKeyCode();
                        if (var10 >= 0 && var10 == var1.getKeyCode()) {
                           var9.setValue(Boolean.valueOf(!var9.getValue()));
                        }
                     }
                  }
               }

               for (KeybindMacro var14 : DimasikClient.getInstance().getManagers().getMacros()) {
                  if (var14.getKeyCode() == var1.getKeyCode()) {
                     if (DimasikClient.getInstance().getManagers().getModules().getGuiMove().method_41d__ModeSetting_auoqtu().is(ЩУй)) {
                        ChatMessages.sendText(var14.getCommand());
                     } else {
                        this.pendingMacroCommand = var14.getCommand();
                        this.macroDelayTicks = 2;
                     }
                  }
               }

               if (var1.getKeyCode() == 344 && MC.gui.screen() == null) {
                  DimasikClient.getInstance().getManagers().getModules().getClickGui().toggle();
               }
            }
         }
      }
   }

   public void onPlayerTick(PlayerTickEvent var1) {
      if (DimasikClient.getInstance().getManagers().method_445__L5T1QCCjVKEnCU1H_1uf0v18().нл()) {
         this.pendingMacroCommand = null;
         this.macroDelayTicks = 0;
      } else if (this.pendingMacroCommand != null
         && !this.pendingMacroCommand.isEmpty()
         && !DimasikClient.getInstance().getManagers().getModules().getGuiMove().method_41d__ModeSetting_auoqtu().is(ЩУЯ)) {
         KeyMapping[] var2 = new KeyMapping[]{
            MC.options.keyUp, MC.options.keyDown, MC.options.keyLeft, MC.options.keyRight, MC.options.keyJump, MC.options.keySprint
         };

         for (KeyMapping var6 : var2) {
            var6.setDown(false);
         }

         DimasikClient.getInstance().getManagers().getModules().getGuiMove().з(true);
         if (!FlightMovementHelper.method_37_42d()) {
            if (this.macroDelayTicks > 0) {
               this.macroDelayTicks--;
               return;
            }

            ChatMessages.sendText(this.pendingMacroCommand);
            this.pendingMacroCommand = null;
            DimasikClient.getInstance().getManagers().getModules().getGuiMove().з(false);
            if (MC.gui.screen() == null) {
               for (KeyMapping var10 : var2) {
                  var10.setDown(InputConstants.isKeyDown(MC.getWindow(), var10.key.getValue()));
               }
            }
         }
      }
   }
}
