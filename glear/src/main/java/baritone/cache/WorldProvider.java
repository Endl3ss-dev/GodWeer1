package baritone.cache;

import baritone.api.cache.IWorldProvider;
import baritone.api.utils.IPlayerContext;
import baritone.api.utils.Pair;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.LevelResource;
import org.apache.commons.lang3.SystemUtils;

public class WorldProvider implements IWorldProvider {
   private static final Map<Path, WorldData> worldCache = new HashMap<>();
   private final baritone.Baritone baritone;
   private final IPlayerContext ctx;
   private WorldData currentWorld;
   private Level mcWorld;

   private Path getWorldDataDirectory(Path var1, Level var2) {
      ResourceLocation var3 = var2.dimension().identifier();
      int sx = var2.dimensionType().logicalHeight();
      return var1.resolve(var3.getNamespace()).resolve(var3.getPath() + "_" + sx);
   }

   public final void initWorld(Level var1) {
      this.getSaveDirectories(var1).ifPresent(var2 -> {
         Path var3 = var2.first();
         Path sx = var2.second();

         try {
            Files.createDirectories(sx);
            Files.write(sx.resolve("readme.txt"), "https://github.com/cabaletta/baritone\n".getBytes(StandardCharsets.US_ASCII));
         } catch (IOException var10) {
         }

         Path sxx = this.getWorldDataDirectory(var3, var1);

         try {
            Files.createDirectories(sxx);
         } catch (IOException var9) {
         }

         System.out.println("Baritone world data dir: " + sxx);
         synchronized (worldCache) {
            this.currentWorld = worldCache.computeIfAbsent(sxx, var1xxx -> new WorldData(var1xxx, var1.dimensionType(), var1.dimension()));
         }

         this.mcWorld = this.ctx.world();
      });
   }

   public final void closeWorld() {
      WorldData var1 = this.currentWorld;
      this.currentWorld = null;
      this.mcWorld = null;
      if (var1 != null) {
         var1.onClose();
      }
   }

   public WorldProvider(baritone.Baritone var1) {
      this.baritone = var1;
      this.ctx = var1.getPlayerContext();
   }

   private void detectAndHandleBrokenLoading() {
      if (this.mcWorld != this.ctx.world()) {
         if (this.currentWorld != null) {
            System.out.println("mc.world unloaded unnoticed! Unloading Baritone cache now.");
            this.closeWorld();
         }

         if (this.ctx.world() != null) {
            System.out.println("mc.world loaded unnoticed! Loading Baritone cache now.");
            this.initWorld(this.ctx.world());
         }
      } else if (this.currentWorld == null
         && this.ctx.world() != null
         && (this.ctx.minecraft().hasSingleplayerServer() || this.ctx.minecraft().getCurrentServer() != null)) {
         System.out.println("Retrying to load Baritone cache");
         this.initWorld(this.ctx.world());
      }
   }

   private Optional<Pair<Path, Path>> getSaveDirectories(Level var1) {
      Path var3;
      Path sx;
      if (this.ctx.minecraft().hasSingleplayerServer()) {
         sx = this.ctx.minecraft().getSingleplayerServer().getWorldPath(LevelResource.ROOT);
         if (sx.relativize(this.ctx.minecraft().gameDirectory.toPath()).getNameCount() != 2) {
            sx = sx.getParent();
         }

         sx = sx.resolve("baritone");
         var3 = sx;
      } else {
         ServerData sxx = this.ctx.minecraft().getCurrentServer();
         if (sxx == null) {
            System.out.println("World seems to be a replay. Not loading Baritone cache.");
            this.currentWorld = null;
            this.mcWorld = this.ctx.world();
            return Optional.empty();
         }

         String sxxx = sxx.isRealm() ? "realms" : sxx.ip;
         if (SystemUtils.IS_OS_WINDOWS) {
            sxxx = sxxx.replace(":", "_");
         }

         sx = this.baritone.getDirectory().resolve(sxxx);
         var3 = this.baritone.getDirectory();
      }

      return Optional.of(new Pair<>(sx, var3));
   }

   public final WorldData getCurrentWorld() {
      this.detectAndHandleBrokenLoading();
      return this.currentWorld;
   }
}
