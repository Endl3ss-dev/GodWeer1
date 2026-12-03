package net.skycore.client.module.combat;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Player;
import net.skycore.client.command.FakeplayerCommand;
import net.skycore.client.module.ClientModule;
import net.skycore.client.module.ModuleCategory;
import net.skycore.client.util.FinishedHelper;

public final class AntiBotModule extends ClientModule {
   public static final AntiBotModule INSTANCE = new AntiBotModule();
   private final FinishedHelper timer = new FinishedHelper();
   public static final List<Player> bots = new ArrayList<>();

   public static boolean isBot(Player player) {
      if (player != null) {
         if (!FakeplayerCommand.isFake(player)) {
            if (INSTANCE.isEnabled()) {
               if (bots.contains(player)) {
                  return true;
               }
            }

            return false;
         }
      }

      return false;
   }

   @Override
   protected void onTick() {
      Minecraft instance = Minecraft.getInstance();
      LocalPlayer player = instance.player;
      if (player != null && instance.level != null) {
         if (this.timer.finished(10000L) && !bots.isEmpty()) {
            bots.clear();
            this.timer.reset();
         }

         for (Player player2 : instance.level.players()) {
            if (player2 != null && player2 != player) {
               // Matrix is the only bypass left: a bot is a player whose UUID does not match its
               // offline-mode name (servers using anti-bot plugins), so the check never has to
               // clear the list — a real player always matches its own name UUID.
               String name = player2.getName().getString();
               UUID offline = UUID.nameUUIDFromBytes(("OfflinePlayer:" + name).getBytes(StandardCharsets.UTF_8));
               boolean bot = !player2.getUUID().equals(offline);
               if (bot) {
                  if (!bots.contains(player2)) {
                     bots.add(player2);
                  }
               } else {
                  bots.remove(player2);
               }
            }
         }
      }
   }

   @Override
   protected void onDisable() {
      bots.clear();
   }

   private AntiBotModule() {
      super("Anti Bot", "Filters out bots", ModuleCategory.COMBAT);
   }

   @Override
   protected void onEnable() {
      bots.clear();
   }

}
