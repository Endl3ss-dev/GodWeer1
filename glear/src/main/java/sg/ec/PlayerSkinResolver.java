package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.authlib.GameProfile;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.PlayerSkin;

public final class PlayerSkinResolver {
   private static final String ано = new String("[A-Za-z0-9_]{1,16}");
   private static final String анЪ = new String("Нужен ник владельца скина Minecraft");
   private static final ConcurrentHashMap<String, CompletableFuture<PlayerSkin>> cache = new ConcurrentHashMap<>();

   public static CompletableFuture<PlayerSkin> resolve(String name) {
      if (!name.matches(ано)) {
         return CompletableFuture.failedFuture(new IllegalArgumentException(анЪ));
      } else {
         if (cache.size() > 32) {
            cache.clear();
         }

         String key = name.toLowerCase(Locale.ROOT);
         CompletableFuture future = cache.computeIfAbsent(
            key,
            var1x -> CompletableFuture.<GameProfile>supplyAsync(
                     () -> (GameProfile)Minecraft.getInstance().services().profileResolver().fetchByName(name).orElseThrow()
                  )
                  .thenCompose(var0xx -> Minecraft.getInstance().getSkinManager().get(var0xx))
                  .thenApply(var0xx -> (PlayerSkin)var0xx.orElseThrow())
         );
         future.whenComplete((var2x, var3) -> {
            if (var3 != null) {
               cache.remove(key, future);
            }
         });
         return future;
      }
   }

   private PlayerSkinResolver() {
   }
}
