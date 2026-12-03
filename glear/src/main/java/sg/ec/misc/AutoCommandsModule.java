package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class AutoCommandsModule extends Module {
   private static final int COMMAND_SLOT_COUNT = 6;
   private final List<TextSetting> commandSettings = new ArrayList<>();
   private final List<SliderSetting> delaySettings = new ArrayList<>();
   private final ArrayDeque<AutoCommandsModule.ScheduledMessage> pendingMessages = new ArrayDeque<>();
   private final EventListener<PlayerTickEvent> tickListener = this::onPlayerTick;
   private static final String MODULE_NAME = new String("AutoCommands");
   private static final String MODULE_DESCRIPTION = new String("Отправляет команды и сообщения в чат с задержками");
   private static final float MAX_DELAY_SECONDS = 600.0F;
   private static final float DELAY_STEP_SECONDS = 0.5F;
   private static final double MILLIS_PER_SECOND = 1000.0;
   private static final String COMMAND_PREFIX = new String("/");

   private void sendMessage(String message) {
      if (message.startsWith(COMMAND_PREFIX)) {
         MC.getConnection().sendCommand(message.substring(1).trim());
      } else {
         MC.getConnection().sendChat(message);
      }
   }

   @Override
   public void onDisable() {
      this.pendingMessages.clear();
   }

   public AutoCommandsModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);

      for (int slot = 1; slot <= 6; slot++) {
         TextSetting commandSetting = new TextSetting("Команда " + slot, "");
         SliderSetting delaySetting = new SliderSetting("Задержка " + slot + " (сек)", 0.0F, 0.0F, 600.0F).withStep(0.5F);
         this.commandSettings.add(commandSetting);
         this.delaySettings.add(delaySetting);
         this.addSettings(new Setting[]{commandSetting, delaySetting});
      }
   }

   @Override
   public void onEnable() {
      this.pendingMessages.clear();
      long nowMillis = System.currentTimeMillis();
      ArrayList scheduledMessages = new ArrayList();

      for (int slot = 0; slot < 6; slot++) {
         String message = this.commandSettings.get(slot).getValue().trim();
         if (!message.isEmpty()) {
            long dueAt = nowMillis + Math.round((double)this.delaySettings.get(slot).getValue().floatValue() * 1000.0);
            scheduledMessages.add(new AutoCommandsModule.ScheduledMessage(dueAt, message));
         }
      }

      scheduledMessages.sort(Comparator.comparingLong(AutoCommandsModule.ScheduledMessage::dueAt));
      this.pendingMessages.addAll(scheduledMessages);
   }

   private void onPlayerTick(PlayerTickEvent event) {
      if (!this.pendingMessages.isEmpty() && MC.player != null && MC.getConnection() != null) {
         long nowMillis = System.currentTimeMillis();

         while (!this.pendingMessages.isEmpty() && this.pendingMessages.peek().dueAt() <= nowMillis) {
            this.sendMessage(this.pendingMessages.poll().text());
         }
      }
   }

   private static record ScheduledMessage(long dueAt, String text) {
   }
}
