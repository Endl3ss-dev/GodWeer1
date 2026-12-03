package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStarted;
import net.minecraft.client.Minecraft;

public class ConfigRegistry extends ArrayList<ConfigFile> {
   private String activeConfigName;
   private final ModuleConfigFile modules;
   private final SwingAnimationsConfigFile swingAnimations;
   private final MacroConfigFile macros;
   private final FriendConfigFile friends;
   private final ChestStealerConfigFile chestStealer;
   private final HeadSwapConfigFile headSwap;
   private final InventorySortConfigFile inventorySort;
   private final BlockEspConfigFile blockEsp;
   private final NukerConfigFile nuker;
   private final HudLayoutConfigFile hudLayout;
   private final ThemeConfigFile theme;
   private final SoundpadConfigFile soundpad;
   private final MainMenuConfigFile mainMenu;
   private final ServerBookmarkConfigFile serverBookmarks;
   private final ThemeRegistry themes;
   private static final String сжЦ = new String("auto");
   private static final String сж4 = new String("Auto Save Thread");
   private static final String сжя = new String("DimasikRoot");
   private static final String сж5 = new String("DimasikRoot");
   private static final String сжэ = new String("dimasik/configs/custom");
   private static final String сж2 = new String("Created configs folder.");
   private static final String сж6 = new String("Failed to create configs folder.");
   private static final String сж8 = new String(".conf");

   public List<String> listCustomNames() {
      List var1 = new ArrayList();
      String sx = System.getenv(сжя) == null ? Minecraft.getInstance().gameDirectory.toString() : System.getenv(сж5);
      File sxx = new File(sx + "/Dimas/", сжэ);
      if (!sxx.exists()) {
         if (sxx.mkdirs()) {
            System.out.println(сж2);
         } else {
            System.out.println(сж6);
         }
      }

      File[] sxxx = sxx.listFiles();
      if (sxxx == null) {
         return var1;
      } else {
         for (File sxxxx : sxxx) {
            if (sxxxx.isFile() && sxxxx.getName().endsWith(сж8)) {
               var1.add(sxxxx.getName().substring(0, sxxxx.getName().length() - 5));
            }
         }

         return var1;
      }
   }

   private void registerShutdownSave() {
      Thread var1 = new Thread(сж4) {
         private static final String аук = new String("Thread finished.");

         {
            Objects.requireNonNull(ConfigRegistry.this);
         }

         @Override
         public void run() {
            ConfigRegistry.this.saveAll();
            System.out.println(аук);
         }
      };
      Runtime.getRuntime().addShutdownHook(var1);
   }

   public ThemeRegistry getThemes() {
      return this.themes;
   }

   public HeadSwapConfigFile getHeadSwap() {
      return this.headSwap;
   }

   public SoundpadConfigFile getSoundpad() {
      return this.soundpad;
   }

   public ModuleConfigFile getModules() {
      return this.modules;
   }

   public HudLayoutConfigFile getHudLayout() {
      return this.hudLayout;
   }

   public MainMenuConfigFile getMainMenu() {
      return this.mainMenu;
   }

   public void loadWhenReady() {
      Minecraft var1 = Minecraft.getInstance();
      if (var1.getResourceManager() != null) {
         var1.execute(this::loadAll);
      } else {
         ClientLifecycleEvents.CLIENT_STARTED.register((ClientStarted)var1x -> var1x.execute(this::loadAll));
      }
   }

   public MacroConfigFile getMacros() {
      return this.macros;
   }

   public NukerConfigFile getNuker() {
      return this.nuker;
   }

   public void setActiveConfigName(String name) {
      this.activeConfigName = name;
   }

   public String getActiveConfigName() {
      return this.activeConfigName;
   }

   public InventorySortConfigFile getInventorySort() {
      return this.inventorySort;
   }

   public SwingAnimationsConfigFile getSwingAnimations() {
      return this.swingAnimations;
   }

   public ConfigRegistry(ThemeRegistry themes, SoundpadController soundpad) {
      this.activeConfigName = сжЦ;
      this.themes = themes;
      this.modules = new ModuleConfigFile();
      this.swingAnimations = new SwingAnimationsConfigFile();
      this.macros = new MacroConfigFile();
      this.friends = new FriendConfigFile();
      this.chestStealer = new ChestStealerConfigFile();
      this.headSwap = new HeadSwapConfigFile();
      this.inventorySort = new InventorySortConfigFile();
      this.blockEsp = new BlockEspConfigFile();
      this.nuker = new NukerConfigFile();
      this.hudLayout = new HudLayoutConfigFile();
      this.theme = new ThemeConfigFile(themes);
      this.soundpad = new SoundpadConfigFile(soundpad);
      this.mainMenu = new MainMenuConfigFile();
      this.serverBookmarks = new ServerBookmarkConfigFile();
      this.add(this.theme);
      this.add(this.modules);
      this.add(this.swingAnimations);
      this.add(this.macros);
      this.add(this.friends);
      this.add(this.chestStealer);
      this.add(this.headSwap);
      this.add(this.inventorySort);
      this.add(this.blockEsp);
      this.add(this.nuker);
      this.add(this.hudLayout);
      this.add(this.soundpad);
      this.add(this.mainMenu);
      this.add(this.serverBookmarks);
      themes.setChangeListener(this.theme::save);
      soundpad.setChangeListener(this.soundpad::save);
      this.registerShutdownSave();
   }

   public void loadAll() {
      for (ConfigFile var2 : this) {
         var2.load();
      }

      this.themes.repairTransparentInterfaceColors();
   }

   public ThemeConfigFile getTheme() {
      return this.theme;
   }

   public BlockEspConfigFile getBlockEsp() {
      return this.blockEsp;
   }

   public FriendConfigFile getFriends() {
      return this.friends;
   }

   public ChestStealerConfigFile getChestStealer() {
      return this.chestStealer;
   }

   public void saveAll() {
      if (DimasikClient.getInstance() == null
         || DimasikClient.getInstance().getManagers() == null
         || DimasikClient.getInstance().getManagers().method_445__L5T1QCCjVKEnCU1H_1uf0v18() == null
         || !DimasikClient.getInstance().getManagers().method_445__L5T1QCCjVKEnCU1H_1uf0v18().нл()) {
         for (ConfigFile var2 : this) {
            var2.save();
         }
      }
   }

   public ServerBookmarkConfigFile getServerBookmarks() {
      return this.serverBookmarks;
   }
}
