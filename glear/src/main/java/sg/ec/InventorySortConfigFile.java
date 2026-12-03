package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.GsonBuilder;
import com.google.gson.JsonParser;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class InventorySortConfigFile extends ConfigFile {
   private static final String ЩРК = new String("dimasik/client");
   private boolean лК;
   private boolean л弟;
   private static final String ЩР弟 = new String("inventorysort");
   private static final String ЩРО = new String("inventorysort-");
   private static final String ЩРВ = new String(".tmp");
   private static final String ЩРЬ = new String("Could not save inventory presets");
   private static final String ЩРУ = new String("Could not read inventory presets from {}");
   private static final String ЩРб = new String("inventorysort.conf.bak");
   private static final Logger р = LoggerFactory.getLogger(InventorySortConfigFile.class);

   private InventorySortModule method_41d__InventorySortModule_sby7b5() {
      return DimasikClient.getInstance().getManagers().getModules().getInventorySort();
   }

   @Override
   protected void writeContent() {
      this.Цо();
   }

   public InventorySortConfigFile() {
      super(ЩРК, ЩР弟);
   }

   @Override
   protected synchronized void readContent() {
      Path var1 = this.getPath();
      if (!Files.exists(var1) && !Files.exists(this.method_430__Path_cmjjww())) {
         this.лК = true;
      } else {
         for (Path var5 : new Path[]{var1, this.method_430__Path_cmjjww()}) {
            if (Files.exists(var5)) {
               try {
                  InventoryPresetStore var6 = InventoryPresetStore.method_437__YpFAxwQEeLbbtQjm_yf68aq(
                     JsonParser.parseString(Files.readString(var5)).getAsJsonObject()
                  );
                  this.method_41d__InventorySortModule_sby7b5().л(var6);
                  this.лК = true;
                  this.л弟 = var5.equals(var1);
                  return;
               } catch (Exception var71) {
                  р.warn(ЩРУ, var5, var71);
               }
            }
         }

         this.лК = false;
      }
   }

   private Path method_430__Path_cmjjww() {
      return this.getPath().resolveSibling(ЩРб);
   }

   public synchronized boolean Цо() {
      if (!this.лК) {
         return false;
      } else {
         Path var1 = this.getPath();
         Path var2 = null;

         boolean var15;
         try {
            String var3 = new GsonBuilder().setPrettyPrinting().create().toJson(this.method_41d__InventorySortModule_sby7b5().method_448__JsonObject_76xh9f());
            Files.createDirectories(var1.getParent());
            var2 = Files.createTempFile(var1.getParent(), ЩРО, ЩРВ);
            Files.writeString(var2, var3);
            if (this.л弟 && Files.exists(var1)) {
               Files.copy(var1, this.method_430__Path_cmjjww(), StandardCopyOption.REPLACE_EXISTING);
            }

            try {
               Files.move(var2, var1, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException var151) {
               Files.move(var2, var1, StandardCopyOption.REPLACE_EXISTING);
            }

            this.л弟 = true;
            return true;
         } catch (Exception var161) {
            р.error(ЩРЬ, var161);
            var15 = false;
         } finally {
            if (var2 != null) {
               try {
                  Files.deleteIfExists(var2);
               } catch (Exception var14) {
               }
            }
         }

         return var15;
      }
   }
}
