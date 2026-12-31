package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.network.chat.Component;

public final class MultiplayerIntegrationScreens {
   private static final String PROXY_CLASS_NAME = "ru.fiw.proxyserver.ProxyServer";
   private static final String Ш = null;
   private static final String Р = null;
   private static Field proxyMenuButtonField;
   private static Field proxyEnabledField;
   private static Method lastProxyIpMethod;
   private static boolean proxyAvailable;
   private static final String PROXY_CLASS_LOOKUP = new String("ru.fiw.proxyserver.ProxyServer");
   private static final String PROXY_BUTTON_FIELD = new String("proxyMenuButton");
   private static final String PROXY_ENABLED_FIELD = new String("proxyEnabled");
   private static final String LAST_PROXY_IP_METHOD = new String("getLastUsedProxyIp");
   private static final String EMPTY_PROXY_BUTTON_LABEL = new String("Proxy: none");
   private static final String PROTOCOL_FALLBACK_LABEL = new String("Via");
   private static final String PROXY_DEFAULT_LABEL = new String("Прокси");
   private static final String NONE_VALUE = new String("none");
   private static final String NULL_VALUE = new String("null");
   private static final String PROXY_DISABLED_LABEL = new String("Прокси: выкл");
   private static final String PROXY_LABEL_PREFIX = new String("Прокси: ");
   private static final String PROXY_ERROR_LABEL = new String("Прокси");
   private static final String PROTOCOL_SCREEN_CLASS = new String("com.viaversion.viafabricplus.screen.impl.ProtocolSelectionScreen");
   private static final String SCREEN_SINGLETON_FIELD = new String("INSTANCE");
   private static final String SCREEN_OPEN_METHOD = new String("open");
   private static final String PREVIOUS_SCREEN_FIELD = new String("prevScreen");
   private static final String PROXY_SCREEN_CLASS = new String("ru.fiw.proxyserver.GuiProxy");

   private static Method findMethod(Class<?> type, String name, Class<?>... parameterTypes) {
      for (Class currentType = type; currentType != null; currentType = currentType.getSuperclass()) {
         try {
            return currentType.getDeclaredMethod(name, parameterTypes);
         } catch (NoSuchMethodException var5) {
         }
      }

      return null;
   }

   private static Field findField(Class<?> type, String name) {
      for (Class currentType = type; currentType != null; currentType = currentType.getSuperclass()) {
         try {
            return currentType.getDeclaredField(name);
         } catch (NoSuchFieldException var4) {
         }
      }

      return null;
   }

   private MultiplayerIntegrationScreens() {
   }

   public static String getProxyLabel() {
      initializeProxy();
      if (!proxyAvailable) {
         return Localization.translate(PROXY_DEFAULT_LABEL);
      } else {
         try {
            boolean enabled = proxyEnabledField.getBoolean(null);
            String address = String.valueOf(lastProxyIpMethod.invoke(null));
            return enabled && !address.isBlank() && !NONE_VALUE.equalsIgnoreCase(address) && !NULL_VALUE.equalsIgnoreCase(address)
               ? Localization.translate(PROXY_LABEL_PREFIX) + address
               : Localization.translate(PROXY_DISABLED_LABEL);
         } catch (Throwable var21) {
            return Localization.translate(PROXY_ERROR_LABEL);
         }
      }
   }

   public static void initializeProxy() {
      try {
         if (proxyMenuButtonField == null) {
            Class proxyType = Class.forName(PROXY_CLASS_LOOKUP);
            proxyMenuButtonField = proxyType.getField(PROXY_BUTTON_FIELD);
            proxyEnabledField = proxyType.getField(PROXY_ENABLED_FIELD);
            lastProxyIpMethod = proxyType.getMethod(LAST_PROXY_IP_METHOD);
            proxyAvailable = true;
         }

         if (proxyMenuButtonField.get(null) == null) {
            proxyMenuButtonField.set(null, Button.builder(Component.literal(EMPTY_PROXY_BUTTON_LABEL), var0x -> {
            }).bounds(0, 0, 120, 20).build());
         }
      } catch (Throwable var11) {
         proxyAvailable = false;
      }
   }

   public static String getProtocolLabel() {
      try {
         ProtocolVersion protocol = ClientProtocolVersion.getTargetVersion();
         if (protocol != null && protocol.getName() != null && !protocol.getName().isBlank()) {
            return protocol.getName();
         }
      } catch (Throwable var1) {
      }

      return PROTOCOL_FALLBACK_LABEL;
   }

   public static boolean isProxyAvailable() {
      return proxyAvailable;
   }

   private static Screen createProxyScreen(Class<?> type, Screen parent) {
      try {
         Constructor screenConstructor = type.getConstructor(Screen.class);
         return (Screen)screenConstructor.newInstance(parent);
      } catch (Throwable var5) {
         try {
            Constructor multiplayerConstructor = type.getConstructor(JoinMultiplayerScreen.class);
            return (Screen)multiplayerConstructor.newInstance(new JoinMultiplayerScreen(parent));
         } catch (Throwable var41) {
            return null;
         }
      }
   }

   public static boolean openProtocolScreen(Screen parent) {
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getOptionalMods().isViaFabricPlusLoaded()) {
         try {
            Class screenType = Class.forName(PROTOCOL_SCREEN_CLASS);
            Object screen = screenType.getField(SCREEN_SINGLETON_FIELD).get(null);
            Method openMethod = findMethod(screenType, SCREEN_OPEN_METHOD, Screen.class);
            if (openMethod != null) {
               openMethod.setAccessible(true);
               openMethod.invoke(screen, parent);
               return true;
            } else {
               Field parentField = findField(screenType, PREVIOUS_SCREEN_FIELD);
               if (parentField != null) {
                  parentField.setAccessible(true);
                  parentField.set(screen, parent);
               }

               Minecraft.getInstance().gui.setScreen((Screen)screen);
               return true;
            }
         } catch (Throwable var51) {
            return false;
         }
      } else {
         return false;
      }
   }

   public static void initialize() {
      initializeProxy();
   }

   public static boolean openProxyScreen(Screen parent) {
      initializeProxy();

      try {
         Class screenType = Class.forName(PROXY_SCREEN_CLASS);
         Screen screen = createProxyScreen(screenType, parent);
         if (screen == null) {
            return false;
         } else {
            Minecraft.getInstance().gui.setScreen(screen);
            return true;
         }
      } catch (Throwable var31) {
         return false;
      }
   }
}
