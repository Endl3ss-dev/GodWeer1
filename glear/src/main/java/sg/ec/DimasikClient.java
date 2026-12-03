package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public class DimasikClient {
   private static DimasikClient instance;
   private final ClientManagers managers;
   private final ClientServiceRegistry services;
   private final EventBus eventBus;
   private final ClientGuiScreens guiScreens;
   private static final String анО = new String("217.60.245.54");
   private static final String анВ = new String("dimasik");
   private static final String INIT_MESSAGE = new String("Inited!");

   public ClientManagers getManagers() {
      return this.managers;
   }

   public DimasikClient() {
      instance = this;
      GuiTranslationLoader.load();
      this.eventBus = new EventBus();
      this.managers = new ClientManagers();
      this.services = new ClientServiceRegistry();
      this.guiScreens = new ClientGuiScreens();
      PartyController.method_418__lPc430LIkyo22MjR_waxm6x().Мт();
      MessengerClient.method_437__os5yWULlFNfJ5be1_7e4ht().method_428__void();
      IrcResponseCallbacks.register(IrcMessagePacket.class, var1 -> {
         if (this.managers.getModules().getIRC().isEnabled()) {
            Component var2 = ChatRoleFormatter.formatDirectMessage(var1[0], var1[2]);
            Minecraft.getInstance().execute(() -> ChatMessages.show(var2));
         }
      });
      IrcResponseCallbacks.register(IrcDebugMessagePacket.class, var1 -> {
         if (Integer.parseInt(var1[0]) == 1) {
            this.services.getPlayerStateHistory().getChatQueue().add(var1[1]);
         } else if (Integer.parseInt(var1[0]) == 2) {
            System.out.println(var1[1]);
         }
      });
      try {
         Minecraft mc = Minecraft.getInstance();
         if (mc != null && mc.getUser() != null) {
            String currentName = mc.getUser().getName();
            if (currentName == null || currentName.isBlank() || currentName.startsWith("Player")) {
               java.util.UUID defaultUuid = java.util.UUID.nameUUIDFromBytes("OfflinePlayer:tmereadysrs".getBytes(java.nio.charset.StandardCharsets.UTF_8));
               net.minecraft.client.User defaultUser = new net.minecraft.client.User("tmereadysrs", defaultUuid, "", java.util.Optional.empty(), java.util.Optional.empty());
               ((sg.mx.MinecraftSessionAccessor)mc).dimasik$setSession(defaultUser);
            }
         }
      } catch (Throwable ignored) {
      }
      this.loadConfigsWhenReady();
      System.out.println(INIT_MESSAGE);
   }

   public ClientGuiScreens getGuiScreens() {
      return this.guiScreens;
   }

   public static DimasikClient getInstance() {
      return instance;
   }

   public void loadConfigsWhenReady() {
      this.managers.getConfigs().loadWhenReady();
   }

   public EventBus getEventBus() {
      return this.eventBus;
   }

   public ClientServiceRegistry getServices() {
      return this.services;
   }
}
