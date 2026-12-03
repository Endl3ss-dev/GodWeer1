package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class ServerBookmarkTracker extends ClientService {
   private static final int UPDATE_TICKS = 40;
   private int ticks;
   private final EventListener<ClientWorldTickEvent> tickListener = this::onWorldTick;

   private void onWorldTick(ClientWorldTickEvent event) {
      if (MC.level != null && MC.player != null) {
         if (++this.ticks >= 40) {
            this.ticks = 0;
            BookmarkServer server = BookmarkServer.getCurrent();
            if (server != null) {
               ServerBookmarkConfigFile bookmarks = DimasikClient.getInstance().getManagers().getConfigs().getServerBookmarks();
               if (server == BookmarkServer.HOLY_WORLD) {
                  AutoJoinerModule.HolyWorldTarget holyWorldTarget = AutoJoinerModule.getCurrentHolyTarget();
                  if (holyWorldTarget != null) {
                     bookmarks.rememberHoly(server, holyWorldTarget);
                  }
               } else {
                  int serverNumber = AutoJoinerModule.щУ();
                  if (serverNumber > 0) {
                     bookmarks.rememberGrief(server, serverNumber);
                  }
               }
            }
         }
      } else {
         this.ticks = 0;
      }
   }
}
