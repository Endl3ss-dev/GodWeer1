package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
public final class BotProtocolCompatibility {
   private static final String З必л = new String("com.viaversion.viafabricplus.ViaFabricPlusImpl");
   private static final String З必Д = new String("impl");
   private static final String З必Ш = new String("advanced");
   private static final String З必Р = new String("com.viaversion.viafabricplus.settings.impl.DebugSettings");
   private static final String З必з = new String("INSTANCE");
   private static final String З必р = new String("Не удалось включить Advanced ViaFabricPlus для ботов");
   private static final String З必Г = new String("ADVANCED (shared Via settings)");
   private static final String З必т = new String("AUTO_INDEX");
   private static final String З必А = new String("setValue");
   private static final String З必г = new String("=true");
   private static final String З必Ж = new String("setActive");
   private static final String З必Э = new String("value");
   private static final String З必Й = new String("isActive");
   private static final String З必Ф = new String("isActive");
   private static final String З必Ю = new String("isActive");
   private static final String З必ъ = new String("=true");
   private static final String З必Л = new String("(outside target version range)");
   private static final String З必O = new String("viaFabricPlus$setTargetVersion");
   private static final String З必Т = new String("Не удалось применить версию ViaFabricPlus к боту");
   private static final String З必Ч = new String("queueConfigPackets");
   private static final String З必в = new String("printNetworkingErrorsToLogs");
   private static final String З必ж = new String("ignoreFabricSyncErrors");
   private static final String З必щ = new String("filterNonExistingGlyphs");
   private static final String З必7 = new String("removeServerDescriptionSanitize");
   private static final String З必l = new String("dontCreatePacketErrorCrashReports");
   private static final String З必о = new String("disableSequencing");
   private static final String[] Г = new String[]{З必Ч, З必в, З必ж, З必щ, З必7, З必l, З必о};

   static String method_429__String_10kvj7p(Object var0) {
      try {
         Class var1 = Class.forName(З必л);

         Object var2;
         try {
            Object var3 = var1.getMethod(З必Д).invoke(null);
            var2 = var1.getMethod(З必Ш).invoke(var3);
         } catch (NoSuchMethodException var51) {
            Class var4 = Class.forName(З必Р);
            var2 = var4.getField(З必з).get(null);
         }

         return I(var2, var0);
      } catch (ReflectiveOperationException var61) {
         throw new IllegalStateException(З必р, var61);
      }
   }

   static Object Д() {
      return ClientProtocolVersion.getTargetVersion();
   }

   static void I(BotNetworkConnection var0, Object var1) {
      if (var1 != null) {
         try {
            var0.getClass().getMethod(З必O, ProtocolVersion.class).invoke(var0, var1);
         } catch (ReflectiveOperationException var3) {
            throw new IllegalStateException(З必Т, var3);
         }
      }
   }

   static String I(Object var0, Object var1) throws ReflectiveOperationException {
      StringBuilder var2 = new StringBuilder(З必Г);

      for (String var6 : Г) {
         try {
            Object var15x = var0.getClass().getField(var6).get(var0);

            Object var16;
            try {
               var16 = var15x.getClass().getField(З必т).get(null);
            } catch (NoSuchFieldException var141) {
               var16 = Boolean.TRUE;
            }

            var15x.getClass().getMethod(З必А, Object.class).invoke(var15x, var16);
            var2.append(' ').append(var6).append(З必г);
         } catch (NoSuchFieldException var15) {
            Object var7 = var0.getClass().getMethod(var6).invoke(var0);
            var7.getClass().getMethod(З必Ж, boolean.class).invoke(var7, true);

            boolean var8;
            try {
               var8 = (Boolean)var7.getClass().getMethod(З必Э).invoke(var7);
            } catch (NoSuchMethodException var13) {
               var8 = (Boolean)var7.getClass().getMethod(З必Й).invoke(var7);
            }

            if (!var8) {
               throw new IllegalStateException("Advanced ViaFabricPlus не включён: " + var6);
            }

            boolean var9;
            try {
               var9 = (Boolean)var7.getClass().getMethod(З必Ф, ProtocolVersion.class).invoke(var7, var1);
            } catch (NoSuchMethodException var12) {
               var9 = (Boolean)var7.getClass().getMethod(З必Ю).invoke(var7);
            }

            var2.append(' ').append(var6).append(З必ъ);
            if (!var9) {
               var2.append(З必Л);
            }
         }
      }

      return var2.toString();
   }

   static boolean method_429__boolean(Object var0) {
      if (var0 instanceof ProtocolVersion var1 && var1.olderThanOrEqualTo(ProtocolVersion.v1_20_3)) {
         return true;
      }

      return false;
   }
}
