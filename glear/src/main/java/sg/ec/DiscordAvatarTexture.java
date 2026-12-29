package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.mojang.blaze3d.platform.NativeImage;
import java.io.InputStream;
import java.net.URI;
import java.net.URLConnection;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.ResourceLocation;

public final class DiscordAvatarTexture {
   private static volatile boolean ЗГ;
   private static final String Змк = new String("Avatar exceeds size limit");
   private static final String Зм3 = new String("v");
   private static long Е5;
   private static volatile DiscordUser З;
   private static volatile boolean Зт;
   private static long Еэ;
   private static final long ЗмС = 60000L;
   private static final long Змд = 30000L;
   private static final int ЗмИ = 1048577;
   private static final int Зм9 = 1048576;
   private static final String Зм衣 = new String("client_id");
   private static final String Змн = new String("[0-9]{1,20}");
   private static final String Зм_ = new String("(?:a_)?[a-fA-F0-9]{16,64}");
   private static final long ЗмХ = 1521827847151554590L;
   private static final long Зм1 = 3L;
   private static final String Зм0 = new String("[0-9]{1,4}");
   private static final String ЗмI = new String("evt");
   private static final String Змы = new String("READY");
   private static final long Зму = 6L;
   private static final String Змш = new String("evt");
   private static final String Змц = new String("data");
   private static final String ЗьЕ = new String("user");
   private static final String ЗьЗ = new String("user");
   private static final String ЗьН = new String("Discord profile avatar");
   private static final String ЗьЩ = new String("dimasik");
   private static final String Зьа = new String("profile/discord_avatar");
   private static final ResourceLocation Г = ResourceLocation.fromNamespaceAndPath(ЗьЩ, Зьа);
   private static String Зя = "";
   private static String З5 = "";

   private static void ф(String var0) {
      try {
         URLConnection var1 = URI.create("https://cdn.discordapp.com/" + var0).toURL().openConnection();
         var1.setConnectTimeout(4000);
         var1.setReadTimeout(4000);

         byte[] sx;
         try (InputStream sxx = var1.getInputStream()) {
            sx = sxx.readNBytes(1048577);
         }

         if (sx.length > 1048576) {
            throw new IllegalStateException(Змк);
         }

         NativeImage image = NativeImage.read(sx);
         Minecraft.getInstance().execute(() -> {
            try {
               DiscordUser var2x = DiscordRichPresence.getUser();
               if (!var0.equals(method_33(var2x == null ? З : var2x))) {
                  image.close();
                  return;
               }

               Minecraft.getInstance().getTextureManager().register(Г, new DynamicTexture(() -> ЗьН, image));
               З5 = var0;
            } catch (RuntimeException var61) {
               image.close();
               return;
            } finally {
               ЗГ = false;
            }
         });
      } catch (Exception var81) {
         ЗГ = false;
      }
   }

   private DiscordAvatarTexture() {
   }

   public static ResourceLocation getAvatarTexture() {
      DiscordUser var0 = DiscordRichPresence.getUser();
      long var1 = System.currentTimeMillis();
      if (var0 == null) {
         var0 = З;
         if (!Зт && var1 >= Еэ) {
            Зт = true;
            Еэ = var1 + 60000L;
            CompletableFuture.runAsync(DiscordAvatarTexture::必2);
         }
      }

      String var3 = method_33(var0);
      if (var3 == null) {
         return null;
      } else if (var3.equals(З5)) {
         return Г;
      } else if (ЗГ || var3.equals(Зя) && var1 < Е5) {
         return null;
      } else {
         Зя = var3;
         Е5 = var1 + 30000L;
         ЗГ = true;
         CompletableFuture.runAsync(() -> ф(var3));
         return null;
      }
   }

   private static void 必2() {
      DiscordIpcTransport var0 = null;

      try {
         CompletableFuture var1 = new CompletableFuture();
         var0 = DiscordIpcTransport.connect(var1xx -> {
            if (var1xx.opcode() == DiscordIpcOpcode.Frame && var1xx.data().has(ЗмI) && Змы.equals(var1xx.data().get(Змш).getAsString())) {
               JsonObject var2x = var1xx.data().getAsJsonObject(Змц);
               if (var2x != null && var2x.has(ЗьЕ)) {
                  var1.complete(new Gson().fromJson(var2x.get(ЗьЗ), DiscordUser.class));
               }
            }
         });
         if (var0 != null) {
            JsonObject var2 = new JsonObject();
            var2.addProperty(Зм3, 1);
            var2.addProperty(Зм衣, Long.toString(1521827847151554590L));
            var0.send(DiscordIpcOpcode.Handshake, var2);
            З = (DiscordUser)var1.get(3L, TimeUnit.SECONDS);
            return;
         }
      } catch (Exception var61) {
         if (var61 instanceof InterruptedException) {
            Thread.currentThread().interrupt();
         }

         return;
      } finally {
         if (var0 != null) {
            var0.close();
         }

         Зт = false;
      }
   }

   private static String method_33(DiscordUser var0) {
      if (var0 == null || var0.id == null || !var0.id.matches(Змн)) {
         return null;
      } else if (var0.avatar != null && var0.avatar.matches(Зм_)) {
         return "avatars/" + var0.id + "/" + var0.avatar + ".png?size=128";
      } else {
         try {
            int var1 = var0.discriminator != null && var0.discriminator.matches(Зм0) && Integer.parseInt(var0.discriminator) != 0
               ? Integer.parseInt(var0.discriminator) % 5
               : (int)((Long.parseUnsignedLong(var0.id) >>> 22) % 6L);
            return "embed/avatars/" + var1 + ".png";
         } catch (NumberFormatException var21) {
            return null;
         }
      }
   }
}
