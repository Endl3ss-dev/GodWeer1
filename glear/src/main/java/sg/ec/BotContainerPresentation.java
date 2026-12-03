package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;

public final class BotContainerPresentation {
   private static BotClientWorld pendingWorld;
   private static boolean suppressClose;
   private static boolean refreshing;
   private static Set<BotSession> mirroredSessions = Set.of();
   private static boolean mirroringClick;

   static void withSuppressedClose(Runnable action) {
      boolean previous = suppressClose;
      suppressClose = true;

      try {
         action.run();
      } finally {
         suppressClose = previous;
      }
   }

   static void refresh() {
      if (!refreshing) {
         refreshing = true;

         try {
            Minecraft client = Minecraft.getInstance();
            if (client.gui.screen() instanceof BotContainerScreen removedProxy && removedProxy.isRemoved()) {
               return;
            }

            if (client.gui.screen() instanceof BotContainerScreen invalidProxy && !invalidProxy.valid()) {
               client.gui.setScreen(null);
            }

            BotClientWorld world = pendingWorld;
            if (world != null) {
               if (world.session.isClosed() || !(world.screen instanceof AbstractContainerScreen container)) {
                  pendingWorld = null;
               } else if (world.isReady()) {
                  pendingWorld = null;
                  if (client.gui.screen() instanceof BotContainerScreen groupProxy
                     && groupProxy.valid()
                     && mirroredSessions.contains(world.session)
                     && groupProxy.belongsTo(mirroredSessions)) {
                     return;
                  }

                  if (client.gui.screen() instanceof BotContainerScreen existingProxy && existingProxy.matches(world, container)) {
                     return;
                  }

                  if (client.gui.screen() instanceof AbstractContainerScreen previousContainer && client.player != null) {
                     previousContainer.onClose();
                  }

                  client.gui.setScreen(new BotContainerScreen(world, container));
               }
            }
         } finally {
            refreshing = false;
         }
      }
   }

   static void onContainerClosed(BotClientWorld world) {
      if (mirroredSessions.contains(world.session)) {
         Set<BotSession> sessions = mirroredSessions;
         mirroredSessions = Set.of();

         for (BotSession session : sessions) {
            BotClientWorld other = session.world();
            if (session != world.session
               && !session.isClosed()
               && other != null
               && other.player != null
               && other.player.containerMenu != other.player.inventoryMenu) {
               BotWorldContexts.run(other, () -> other.player.closeContainer());
            }
         }
      }
   }

   static void releaseForControl(BotClientWorld world) {
      if (pendingWorld == world) {
         pendingWorld = null;
      }

      if (Minecraft.getInstance().gui.screen() instanceof BotContainerScreen proxy && proxy.owns(world)) {
         proxy.releaseForControl();
      }
   }

   public static void mirrorClick(int containerId, int slot, int button, ContainerInput input) {
      BotClientWorld current = BotWorldContexts.getCurrentWorld();
      if (!mirroringClick
         && BotWorldContexts.isIsolatedScreenContext()
         && current != null
         && mirroredSessions.contains(current.session)
         && current.player != null) {
         AbstractContainerMenu menu = current.player.containerMenu;
         if (menu.containerId == containerId && menu != current.player.inventoryMenu) {
            mirroringClick = true;

            try {
               for (BotSession session : mirroredSessions) {
                  BotClientWorld other = session.world();
                  if (session != current.session && !session.isClosed() && other != null && other.isReady()) {
                     AbstractContainerMenu otherMenu = other.player.containerMenu;
                     if (otherMenu != other.player.inventoryMenu
                        && otherMenu.getType() == menu.getType()
                        && otherMenu.slots.size() == menu.slots.size()
                        && Objects.equals(other.containerTitle, current.containerTitle)
                        && slot >= -999
                        && slot < otherMenu.slots.size()) {
                        BotWorldContexts.run(other, () -> other.gameMode.handleContainerInput(otherMenu.containerId, slot, button, input, other.player));
                     }
                  }
               }
            } finally {
               mirroringClick = false;
            }
         }
      }
   }

   private BotContainerPresentation() {
   }

   public static void setMirroredSessions(List<String> nicknames) {
      HashSet sessions = new HashSet();

      for (String nickname : nicknames) {
         BotSession session = BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().method_418__rpp1dTKyPPBFM5Qe_cvw0er(nickname);
         if (session != null && !session.isClosed()) {
            sessions.add(session);
         }
      }

      mirroredSessions = Set.copyOf(sessions);
   }

   static void clearWorld(BotClientWorld world) {
      if (pendingWorld == world) {
         pendingWorld = null;
      }

      if (Minecraft.getInstance().gui.screen() instanceof BotContainerScreen proxy && proxy.owns(world)) {
         Minecraft.getInstance().gui.setScreen(null);
      }

      world.screen = null;
   }

   public static boolean captureScreen(Screen screen) {
      if (suppressClose && screen == null) {
         return true;
      } else {
         BotClientWorld world = BotWorldContexts.getCurrentWorld();
         if (world == null || !BotWorldContexts.isBackgroundContext()) {
            return false;
         } else if (world.suppressScreen) {
            world.screen = null;
            return true;
         } else if (BotWorldContexts.isIsolatedScreenContext()) {
            if (screen != null) {
               return false;
            } else {
               world.screen = null;
               pendingWorld = world;
               return true;
            }
         } else if (screen instanceof AbstractContainerScreen || screen == null && world.screen instanceof AbstractContainerScreen) {
            world.screen = screen;
            pendingWorld = world;
            return true;
         } else {
            return false;
         }
      }
   }
}
