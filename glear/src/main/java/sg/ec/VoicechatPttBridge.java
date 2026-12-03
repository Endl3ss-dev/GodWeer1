package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class VoicechatPttBridge {
   private static boolean initialized;
   private static boolean available;
   private static Method getPlayerStateManager;
   private static Method isMuted;
   private static Method setMuted;
   private static Method isDisabled;
   private static Method setDisabled;
   private static Method canEnable;
   private static Method getPttKeyHandler;
   private static Field pttKeyDown;
   private static Boolean savedMuted;
   private static Boolean savedDisabled;
   private static boolean playbackPttActive;
   private static final String ьх = new String("de.maxhenkel.voicechat.voice.client.ClientManager");
   private static final String ь必 = new String("getPlayerStateManager");
   private static final String ьП = new String("isMuted");
   private static final String ьф = new String("setMuted");
   private static final String ьл = new String("isDisabled");
   private static final String ьД = new String("setDisabled");
   private static final String ьШ = new String("canEnable");
   private static final String ьР = new String("getPttKeyHandler");
   private static final String ьз = new String("pttKeyDown");

   public static synchronized void restorePlayerState() {
      playbackPttActive = false;
      setPttPressed(false);
      if (available && savedMuted != null) {
         try {
            Object var0 = getPlayerStateManager.invoke(null);
            if (var0 != null) {
               setMuted.invoke(var0, savedMuted);
               if (savedDisabled != null) {
                  setDisabled.invoke(var0, savedDisabled);
               }
            }
         } catch (LinkageError | ReflectiveOperationException var1) {
         }

         savedMuted = null;
         savedDisabled = null;
      } else {
         savedMuted = null;
         savedDisabled = null;
      }
   }

   public static boolean isAvailable() {
      return initialize() && available;
   }

   private static boolean initialize() {
      if (initialized) {
         return available;
      } else {
         initialized = true;

         try {
            Class var0 = Class.forName(ьх);
            getPlayerStateManager = var0.getMethod(ь必);
            Class var1 = getPlayerStateManager.getReturnType();
            isMuted = var1.getMethod(ьП);
            setMuted = var1.getMethod(ьф, boolean.class);
            isDisabled = var1.getMethod(ьл);
            setDisabled = var1.getMethod(ьД, boolean.class);

            try {
               canEnable = var1.getMethod(ьШ);
            } catch (NoSuchMethodException var3) {
               canEnable = null;
            }

            getPttKeyHandler = var0.getMethod(ьР);
            Class var2 = getPttKeyHandler.getReturnType();
            pttKeyDown = var2.getDeclaredField(ьз);
            pttKeyDown.setAccessible(true);
            available = true;
            return true;
         } catch (LinkageError | ReflectiveOperationException var41) {
            available = false;
            return false;
         }
      }
   }

   public static synchronized void beginPlayback() {
      if (initialize() && available) {
         try {
            Object var0 = getPlayerStateManager.invoke(null);
            if (var0 != null) {
               if (savedMuted == null) {
                  savedMuted = (Boolean)isMuted.invoke(var0);
                  savedDisabled = (Boolean)isDisabled.invoke(var0);
               }

               Boolean var1 = (Boolean)isDisabled.invoke(var0);
               if (Boolean.TRUE.equals(var1)) {
                  Boolean var2 = canEnable != null ? (Boolean)canEnable.invoke(var0) : Boolean.TRUE;
                  if (Boolean.TRUE.equals(var2)) {
                     setDisabled.invoke(var0, false);
                  }
               }

               setMuted.invoke(var0, false);
            }
         } catch (LinkageError | ReflectiveOperationException var3) {
         }

         playbackPttActive = true;
         setPttPressed(true);
      }
   }

   private VoicechatPttBridge() {
   }

   private static void setPttPressed(boolean var0) {
      if (pttKeyDown != null && getPttKeyHandler != null) {
         try {
            Object var1 = getPttKeyHandler.invoke(null);
            if (var1 != null) {
               pttKeyDown.setBoolean(var1, var0);
            }
         } catch (LinkageError | ReflectiveOperationException var2) {
         }
      }
   }

   public static synchronized void refreshPtt() {
      if (playbackPttActive) {
         setPttPressed(true);
      }
   }

   public static boolean isPlaybackPttActive() {
      return playbackPttActive;
   }
}
