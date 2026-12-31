package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class TeleportTargetResolver {
   private static final int фЭ = 8;
   private static final int фЙ = 0;
   private static final double ЩЗ = 0.0;
   private static final double ЩН = 0.0;
   private static final double ЩЩ = 0.0;
   private final Minecraft П;
   private static final double Щ4О = Double.MAX_VALUE;
   private static final double Щ4В = 0.5;
   private static final double Щ4Ь = 0.5;
   private static final double Щ4У = 0.5;
   private static final double Щ4б = 0.5;
   private static final double Щ4С = 0.29;
   private static final double Щ4д = 0.29;
   private static final double Щ4И = 0.29;
   private static final double Щ49 = 1.8;
   private static final double Щ4к = 0.29;
   private static final double Щ43 = 0.5;
   private static final double Щ4衣 = 0.5;

   private Optional<AbstractClientPlayer> ц(String var1) {
      return this.П.level == null
         ? Optional.empty()
         : this.П.level.players().stream().filter(var1xx -> var1xx.getName().getString().equalsIgnoreCase(var1)).findFirst();
   }

   public Optional<Vec3> О(String var1) {
      return this.П.player == null
         ? Optional.empty()
         : this.ц(var1).map(this::method_433__BlockPos_8chxhf).map(var0 -> new Vec3((double)var0.getX() + 0.5, (double)var0.getY(), (double)var0.getZ() + 0.5));
   }

   private boolean Л(BlockPos var1) {
      if (this.П.level != null && this.П.level.hasChunk(var1.getX() >> 4, var1.getZ() >> 4)) {
         BlockState var2 = this.П.level.getBlockState(var1);
         if (var2.getCollisionShape(this.П.level, var1).isEmpty()) {
            return false;
         } else {
            double var3 = (double)var1.getX() + 0.5;
            double var5 = (double)var1.getZ() + 0.5;
            AABB var7 = new AABB(var3 - 0.29, (double)var1.getY() + 1.0, var5 - 0.29, var3 + 0.29, (double)var1.getY() + 1.8, var5 + 0.29);
            return this.П.level.noCollision(this.П.player, var7);
         }
      } else {
         return false;
      }
   }

   public Optional<Vec3> method_433__Optional_k6hv40(String var1) {
      return this.ц(var1).map(Entity::position);
   }

   private BlockPos method_433__BlockPos_8chxhf(AbstractClientPlayer var1) {
      BlockPos var2 = var1.blockPosition();
      BlockPos var3 = null;
      double var4 = Double.MAX_VALUE;

      for (int var6 = -4; var6 <= 4; var6++) {
         for (int var7 = -8; var7 <= 8; var7++) {
            for (int var8 = -8; var8 <= 8; var8++) {
               BlockPos var9 = var2.offset(var7, var6, var8);
               if (this.Л(var9)) {
                  double var10 = (double)var9.getX() + 0.5;
                  double var12 = (double)var9.getZ() + 0.5;
                  double var14 = var10 - var1.getX();
                  double var16 = (double)var9.getY() - var1.getY();
                  double var18 = var12 - var1.getZ();
                  double var20 = var14 * var14 + var16 * var16 + var18 * var18;
                  if (var20 < var4) {
                     var3 = var9;
                     var4 = var20;
                  }
               }
            }
         }
      }

      return var3;
   }

   public TeleportTargetResolver(Minecraft var1) {
      this.П = var1;
   }

   public CompletableFuture<Suggestions> Ю(SuggestionsBuilder var1) {
      if (this.П.getConnection() == null) {
         return var1.buildFuture();
      } else {
         String var2 = var1.getRemaining().toLowerCase(Locale.ROOT);
         this.П
            .getConnection()
            .getOnlinePlayers()
            .stream()
            .map(PlayerInfo::getProfile)
            .<String>map(GameProfile::name)
            .filter(var1x -> var1x != null && var1x.toLowerCase(Locale.ROOT).startsWith(var2))
            .distinct()
            .sorted(String.CASE_INSENSITIVE_ORDER)
            .forEach(var1::suggest);
         return var1.buildFuture();
      }
   }

   public void Ф(Vec3 var1) {
      this.П.player.setPos(var1.x, var1.y, var1.z);
   }

   public boolean method_36(Vec3 var1) {
      return this.П.player != null && var1 != null && Double.isFinite(var1.x) && Double.isFinite(var1.y) && Double.isFinite(var1.z);
   }
}
