package net.skycore.client.module.misc;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundDisguisedChatPacket;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.skycore.client.SkycoreClient;
import net.skycore.client.event.PacketReceiveEvent;
import net.skycore.client.module.ClientModule;
import net.skycore.client.module.ModuleCategory;
import net.skycore.client.setting.BooleanSetting;
import net.skycore.client.setting.ModeSetting;
import net.skycore.client.setting.NumberSetting;
import net.skycore.client.setting.StringSetting;

public final class CustomChatModule extends ClientModule {
   public static final CustomChatModule INSTANCE = new CustomChatModule();

   private final BooleanSetting letterReplacements = this.add(new BooleanSetting("Letter replacements",
      "Transliterates the configured Cyrillic letters in outgoing chat messages.", true));
   private final ModeSetting iReplacement = this.add(new ModeSetting("I replacement", "I", "I", "1"));
   private final BooleanSetting globalChat = this.add(new BooleanSetting("Global chat",
      "Adds an asterisk before ordinary outgoing messages.", false));
   private final StringSetting prefix = this.add(new StringSetting("Chat prefix", "", 64));
   private final StringSetting postfix = this.add(new StringSetting("Chat postfix", "", 64));
   private final BooleanSetting spammer = this.add(new BooleanSetting("Spammer", false));
   private final StringSetting spamMessage = this.add(new StringSetting("Spam message", "", 256));
   private final NumberSetting spamDelay = this.add(new NumberSetting("Spam delay", "", 1000.0, 500.0, 60000.0, 100.0, " ms"));
   private final BooleanSetting sendKillMessage = this.add(new BooleanSetting("Send kill message", false));
   private final StringSetting killMessage = this.add(new StringSetting("Kill message", "", 256));

   private boolean spammerWasEnabled;
   private long lastSpamNanos;

   private CustomChatModule() {
      super("Custom Chat", "Customizes outgoing chat with letter replacements, prefix/postfix, global chat, spam and kill replies.",
         ModuleCategory.MISC);
      this.iReplacement.visibleWhen(this.letterReplacements::get);
      this.spamMessage.visibleWhen(this.spammer::get);
      this.spamDelay.visibleWhen(this.spammer::get);
      this.killMessage.visibleWhen(this.sendKillMessage::get);
      SkycoreClient.events().subscribe(PacketReceiveEvent.class, this::onPacket);
   }

   /** Called by ClientPacketListener.sendChat before vanilla signs and sends the message. */
   public String transformOutgoingMessage(String text) {
      if (!this.isEnabled() || text == null || text.isEmpty()) {
         return text;
      }
      return CustomChatText.formatOutgoing(text, this.globalChat.get(), this.prefix.get(), this.postfix.get(),
         this.letterReplacements.get(), this.iReplacement.is("1"), this.clientCommandPrefix());
   }

   @Override
   protected void onEnable() {
      this.spammerWasEnabled = false;
      this.lastSpamNanos = 0L;
   }

   @Override
   protected void onDisable() {
      this.spammerWasEnabled = false;
      this.lastSpamNanos = 0L;
   }

   @Override
   protected void onTick() {
      if (!this.spammer.get()) {
         this.spammerWasEnabled = false;
         return;
      }

      long now = System.nanoTime();
      if (!this.spammerWasEnabled) {
         this.spammerWasEnabled = true;
         this.lastSpamNanos = now;
         return;
      }

      long delayNanos = this.spamDelay.get().longValue() * 1_000_000L;
      if (now - this.lastSpamNanos < delayNanos) {
         return;
      }
      this.lastSpamNanos = now;

      String message = this.spamMessage.get();
      Minecraft minecraft = Minecraft.getInstance();
      if (message == null || message.isBlank() || CustomChatText.isCommand(message, this.clientCommandPrefix())
         || minecraft.player == null || minecraft.player.connection == null) {
         return;
      }
      minecraft.player.connection.sendChat(message);
   }

   private void onPacket(PacketReceiveEvent event) {
      if (!this.isEnabled() || !this.sendKillMessage.get()) {
         return;
      }

      String received = chatText(event.getPacket());
      if (received == null) {
         return;
      }
      String victim = CustomChatText.extractKillTarget(ChatFormatting.stripFormatting(received));
      String template = this.killMessage.get();
      if (victim == null || template == null || template.isBlank()) {
         return;
      }

      String message = CustomChatText.withPlayer(template, victim);
      Minecraft minecraft = Minecraft.getInstance();
      if (message.isBlank() || CustomChatText.isCommand(message, this.clientCommandPrefix())
         || minecraft.player == null || minecraft.player.connection == null) {
         return;
      }
      minecraft.player.connection.sendChat(message);
   }

   private String clientCommandPrefix() {
      return SkycoreClient.commands() == null ? null : SkycoreClient.commands().getPrefix();
   }

   private static String chatText(Packet<?> packet) {
      if (packet instanceof ClientboundSystemChatPacket systemChatPacket) {
         return systemChatPacket.content() == null ? null : systemChatPacket.content().getString();
      }
      if (packet instanceof ClientboundDisguisedChatPacket disguisedChatPacket) {
         return disguisedChatPacket.message() == null ? null : disguisedChatPacket.message().getString();
      }
      return null;
   }
}
