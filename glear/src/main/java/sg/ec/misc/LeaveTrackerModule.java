package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.ChatFormatting;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public final class LeaveTrackerModule extends Module {
   private final EventListener<EntityRemovedEvent> entityRemovedListener = this::onEntityRemoved;
   private static final String MODULE_NAME = new String("LeaveTracker");
   private static final String MODULE_DESCRIPTION = new String("Отслеживает координаты, на которых пропадают дальние игроки");
   private static final float MIN_TRACKED_DISTANCE = 250.0F;
   private static final String IGNORED_PROFILE_NAME_FRAGMENT = new String("CIT-");
   private static final String COORDINATE_MESSAGE = new String(" замечен на координатах ");

   private void onEntityRemoved(EntityRemovedEvent event) {
      if (MC.player != null
         && MC.level != null
         && event.getEntity() instanceof AbstractClientPlayer player
         && !(player instanceof LocalPlayer)
         && player != MC.player
         && !(MC.player.distanceTo(player) < 250.0F)) {
         String profileName = player.getGameProfile().name();
         if (profileName != null && !profileName.isBlank() && !profileName.contains(IGNORED_PROFILE_NAME_FRAGMENT)) {
            int blockX = (int)player.getX();
            int blockY = (int)player.getY();
            int blockZ = (int)player.getZ();
            MutableComponent message = Component.empty();
            message.append(ClientDisplayInfo.getDisplayName(player).copy());
            message.append(Component.literal(COORDINATE_MESSAGE).withStyle(ChatFormatting.GRAY));
            message.append(Component.literal(blockX + " " + blockY + " " + blockZ).withStyle(ChatFormatting.WHITE));
            ChatMessages.show(message);
         }
      }
   }

   public LeaveTrackerModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
   }
}
