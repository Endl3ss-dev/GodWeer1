package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class ClientManagers {
   private final EspTargetRegistry espTargets = new EspTargetRegistry();
   private final NukerBlockRegistry nukerBlocks = new NukerBlockRegistry();
   private final ModuleRegistry modules = new ModuleRegistry();
   private final CommandRegistry commands = new CommandRegistry();
   private final ConfigRegistry configs;
   private final RotationStrategyRegistry rotationStrategies = new RotationStrategyRegistry();
   private final RotationRequestManager rotationRequests = new RotationRequestManager();
   private final FriendRegistry friends = new FriendRegistry();
   private final ThemeRegistry themes;
   private final OptionalModPresence optionalMods;
   private final HudLayout hudLayout;
   private final MacroRegistry macros;
   private final StaffNameRegistry staffNames = new StaffNameRegistry();
   private final ProxyConfiguration proxyConfiguration;
   private final SoundpadController soundpad;
   private final RuntimeBrandHider field_417__L5T1QCCjVKEnCU1H_1uf0v18;

   public RuntimeBrandHider method_445__L5T1QCCjVKEnCU1H_1uf0v18() {
      return this.field_417__L5T1QCCjVKEnCU1H_1uf0v18;
   }

   public OptionalModPresence getOptionalMods() {
      return this.optionalMods;
   }

   public ProxyConfiguration getProxyConfiguration() {
      return this.proxyConfiguration;
   }

   public ClientManagers() {
      this.themes = new ThemeRegistry();
      this.optionalMods = new OptionalModPresence();
      this.hudLayout = new HudLayout(this.modules.getHud());
      this.macros = new MacroRegistry();
      this.soundpad = new SoundpadController();
      this.field_417__L5T1QCCjVKEnCU1H_1uf0v18 = new RuntimeBrandHider();
      this.configs = new ConfigRegistry(this.themes, this.soundpad);
      this.modules.getInventorySort().Н(this.configs.getInventorySort()::Цо);
      this.proxyConfiguration = new ProxyConfiguration();
   }

   public EspTargetRegistry getEspTargets() {
      return this.espTargets;
   }

   public MacroRegistry getMacros() {
      return this.macros;
   }

   public RotationStrategyRegistry getRotationStrategies() {
      return this.rotationStrategies;
   }

   public ModuleRegistry getModules() {
      return this.modules;
   }

   public SoundpadController getSoundpad() {
      return this.soundpad;
   }

   public StaffNameRegistry getStaffNames() {
      return this.staffNames;
   }

   public NukerBlockRegistry getNukerBlocks() {
      return this.nukerBlocks;
   }

   public FriendRegistry getFriends() {
      return this.friends;
   }

   public ThemeRegistry getThemes() {
      return this.themes;
   }

   public HudLayout getHudLayout() {
      return this.hudLayout;
   }

   public ConfigRegistry getConfigs() {
      return this.configs;
   }

   public CommandRegistry getCommands() {
      return this.commands;
   }

   public RotationRequestManager getRotationRequests() {
      return this.rotationRequests;
   }
}
