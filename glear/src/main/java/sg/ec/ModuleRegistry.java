package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.Comparator;
import net.fabricmc.loader.api.FabricLoader;

public class ModuleRegistry extends ArrayList<Module> {
   private final BaritoneModule baritone = new BaritoneModule();
   private final ClickGuiModule clickGui = new ClickGuiModule();
   private final CosmeticModule cosmetic = new CosmeticModule();
   private final BotsModule bots = new BotsModule();
   private final ScreenReturnModule screenReturn = new ScreenReturnModule();
   private final AdventurePlaceModule adventurePlace = new AdventurePlaceModule();
   private final AirStuckModule airStuck = new AirStuckModule();
   private final PearlBoostModule pearlBoost = new PearlBoostModule();
   private final PearlModule pearl = new PearlModule();
   private final BlockGhosterModule blockGhoster = new BlockGhosterModule();
   private final SpearMaskirovkaModule spearMaskirovka = new SpearMaskirovkaModule();
   private final CarModule car = new CarModule();
   private final FakeRekModule fakeRek = new FakeRekModule();
   private final AutoDodgeModule autoDodge = new AutoDodgeModule();
   private final BacktrackModule backtrack = new BacktrackModule();
   private final HitBoxModule hitBox = new HitBoxModule();
   private final AimbotModule aimbot = new AimbotModule();
   private final AimAssistModule aimAssist = new AimAssistModule();
   private final TargetPearlModule targetPearl = new TargetPearlModule();
   private final PacketDebugModule packetDebug = new PacketDebugModule();
   private final ACDetectorModule aCDetector = new ACDetectorModule();
   private final ScoreboardHPModule scoreboardHP = new ScoreboardHPModule();
   private final NameProtectModule nameProtect = new NameProtectModule();
   private final CommandFixerModule commandFixer = new CommandFixerModule();
   private final SaturationModule saturation = new SaturationModule();
   private final FullBrightModule fullBright = new FullBrightModule();
   private final NBTTooltipsModule nBTTooltips = new NBTTooltipsModule();
   private final CustomFontModule customFont = new CustomFontModule();
   private final BeautifulModule beautiful = new BeautifulModule();
   private final SpearBoostModule spearBoost = new SpearBoostModule();
   private final HeatVeilModule heatVeil = new HeatVeilModule();
   private final BowChargeModule bowCharge = new BowChargeModule();
   private final MotionBlurModule motionBlur = new MotionBlurModule();
   private final JumpCircleModule jumpCircle = new JumpCircleModule();
   private final PvPHelperModule pvPHelper = new PvPHelperModule();
   private final CubeFieldModule cubeField = new CubeFieldModule();
   private final WorldParticlesModule worldParticles = new WorldParticlesModule();
   private final VoidButterfliesModule voidButterflies = new VoidButterfliesModule();
   private final CubesModule cubes = new CubesModule();
   private final ParticlesModule particles = new ParticlesModule();
   private final ImpactNovaModule impactNova = new ImpactNovaModule();
   private final FreeCamModule freeCam = new FreeCamModule();
   private final CriticalsModule criticals = new CriticalsModule();
   private final SpearExploitModule spearExploit = new SpearExploitModule();
   private final MusicPlayerHudModule musicPlayerHud = new MusicPlayerHudModule();
   private final TotemSoundModule totemSound = new TotemSoundModule();
   private final TriggerBotModule triggerBot = new TriggerBotModule();
   private final AutoShiftModule autoShift = new AutoShiftModule();
   private final AutoWebTrapModule autoWebTrap = new AutoWebTrapModule();
   private final AutoTrapModule autoTrap = new AutoTrapModule();
   private final AntiBotModule antiBot = new AntiBotModule();
   private final NoWebModule noWeb = new NoWebModule();
   private final NoWebControllerModule noWebController = new NoWebControllerModule();
   private final NoSlowModule noSlow = new NoSlowModule();
   private final AutoSprintModule autoSprint = new AutoSprintModule();
   private final ElytraBoosterModule elytraBooster = new ElytraBoosterModule();
   private final ElytraFlyModule elytraFly = new ElytraFlyModule();
   private final ElytraPlusModule elytraPlus = new ElytraPlusModule();
   private final ElytraFlyCreativeModule elytraFlyCreative = new ElytraFlyCreativeModule();
   private final ElytraSpeedTestModule elytraSpeedTest = new ElytraSpeedTestModule();
   private final TestBypassModule testBypass = new TestBypassModule();
   private final ElytraMotionModule elytraMotion = new ElytraMotionModule();
   private final AmbienceModule ambience = new AmbienceModule();
   private final ESPModule eSP = new ESPModule();
   private final BlockESPModule blockESP = new BlockESPModule();
   private final BlockOverlayModule blockOverlay = new BlockOverlayModule();
   private final CustomCrystalModule customCrystal = new CustomCrystalModule();
   private final ItemScrollerModule itemScroller = new ItemScrollerModule();
   private final HandsModule hands = new HandsModule();
   private final HudModule hud = new HudModule();
   private final SpiderModule spider = new SpiderModule();
   private final JesusModule jesus = new JesusModule();
   private final WaterSpeedModule waterSpeed = new WaterSpeedModule();
   private final RemovalsModule removals = new RemovalsModule();
   private final NoFriendDamageModule noFriendDamage = new NoFriendDamageModule();
   private final NoEntityTraceModule noEntityTrace = new NoEntityTraceModule();
   private final TapeMouseModule tapeMouse = new TapeMouseModule();
   private final AutoAcceptModule autoAccept = new AutoAcceptModule();
   private final AutoFixModule autoFix = new AutoFixModule();
   private final AutoDuelModule autoDuel = new AutoDuelModule();
   private final AutoContractModule autoContract = new AutoContractModule();
   private final StaffSearcherModule staffSearcher = new StaffSearcherModule();
   private final FakeLagModule fakeLag = new FakeLagModule();
   private final AutoFishModule autoFish = new AutoFishModule();
   private final PulseEmuModule pulseEmu = new PulseEmuModule();
   private final OpenWallsModule openWalls = new OpenWallsModule();
   private final NoPushModule noPush = new NoPushModule();
   private final NoDelayModule noDelay = new NoDelayModule();
   private final NoClipModule noClip = new NoClipModule();
   private final WindHopModule windHop = new WindHopModule();
   private final FastBreakModule fastBreak = new FastBreakModule();
   private final NukerModule nuker = new NukerModule();
   private final ScaffoldModule scaffold = new ScaffoldModule();
   private final SwingAnimationsModule swingAnimations = new SwingAnimationsModule();
   private final ViewModelModule viewModel = new ViewModelModule();
   private final GuiMoveModule guiMove = new GuiMoveModule();
   private final AutoSwapModule autoSwap = new AutoSwapModule();
   private final ArrowSwapModule arrowSwap = new ArrowSwapModule();
   private final AtmosphereModule atmosphere = new AtmosphereModule();
   private final FogAtmosphereModule fogAtmosphere = new FogAtmosphereModule();
   private final FogBloomModule fogBloom = new FogBloomModule();
   private final ShaderMistModule shaderMist = new ShaderMistModule();
   private final ArrowsModule arrows = new ArrowsModule();
   private final PartyModule party = new PartyModule();
   private final PlayerAlertModule playerAlert = new PlayerAlertModule();
   private final SpeedModule speed = new SpeedModule();
   private final SpearFlightModule spearFlight = new SpearFlightModule();
   private final AutoFarmModule autoFarm = new AutoFarmModule();
   private final InvExploitModule invExploit = new InvExploitModule();
   private final GuiFixRWModule guiFixRW = new GuiFixRWModule();
   private final AutoBotFarmModule autoBotFarm = new AutoBotFarmModule();
   private final RedBallExploitModule redBallExploit = new RedBallExploitModule();
   private final CrystalOptimizerModule crystalOptimizer = new CrystalOptimizerModule();
   private final FlightModule flight = new FlightModule();
   private final GrimGlideModule grimGlide = new GrimGlideModule();
   private final GodModeModule godMode = new GodModeModule();
   private final StrafeModule strafe = new StrafeModule();
   private final TargetStrafeModule targetStrafe = new TargetStrafeModule();
   private final AirJumpModule airJump = new AirJumpModule();
   private final DiscordRPCModule discordRPC = new DiscordRPCModule();
   private final IRCModule iRC = new IRCModule();
   private final HolyWorldHelperModule holyWorldHelper = new HolyWorldHelperModule();
   private final RwHelperModule rwHelper = new RwHelperModule();
   private final FreeLookModule freeLook = new FreeLookModule();
   private final FuntimeHelperModule funtimeHelper = new FuntimeHelperModule();
   private final ClickPearlModule clickPearl = new ClickPearlModule();
   private final PotionSwapModule potionSwap = new PotionSwapModule();
   private final ItemHelperModule itemHelper = new ItemHelperModule();
   private final FakePlayerModule fakePlayer = new FakePlayerModule();
   private final AspectRatioModule aspectRatio = new AspectRatioModule();
   private final TrailsModule trails = new TrailsModule();
   private final DeathAnimationModule deathAnimation = new DeathAnimationModule();
   private final NoInteractModule noInteract = new NoInteractModule();
   private final ElytraTargetModule elytraTarget = new ElytraTargetModule();
   private final AutoTotemModule autoTotem = new AutoTotemModule();
   private final AutoPotionModule autoPotion = new AutoPotionModule();
   private final AutoThrowModule autoThrow = new AutoThrowModule();
   private final ElytraSwapModule elytraSwap = new ElytraSwapModule();
   private final HeadSwapModule headSwap = new HeadSwapModule();
   private final AutoExplosionModule autoExplosion = new AutoExplosionModule();
   private final LeaveTrackerModule leaveTracker = new LeaveTrackerModule();
   private final UseTrackerModule useTracker = new UseTrackerModule();
   private final AutoLeaveModule autoLeave = new AutoLeaveModule();
   private final PvpSafeModule pvpSafe = new PvpSafeModule();
   private final AhHelperModule ahHelper = new AhHelperModule();
   private final AimingItemsModule aimingItems = new AimingItemsModule();
   private final AutoJoinerModule autoJoiner = new AutoJoinerModule();
   private final FireworkESPModule fireworkESP = new FireworkESPModule();
   private final ChestStealerModule chestStealer = new ChestStealerModule();
   private final ItemFinderModule itemFinder = new ItemFinderModule();
   private final LockSlotModule lockSlot = new LockSlotModule();
   private final AutoCommandsModule autoCommands = new AutoCommandsModule();
   private final BetterF3Module betterF3 = new BetterF3Module();
   private final AppleFarmerModule appleFarmer = new AppleFarmerModule();
   private final AutoWardenModule autoWarden = new AutoWardenModule();
   private final AutoVaultModule autoVault = new AutoVaultModule();
   private final WardenESPModule wardenESP = new WardenESPModule();
   private final AiAimbotModule aiAimbot = new AiAimbotModule();
   private final AiTesterModule aiTester = new AiTesterModule();
   private final BlockerModule blocker = new BlockerModule();
   private final PictureModule picture = new PictureModule();
   private final FunTimeModule funTime = new FunTimeModule();
   private final AutoInventoryModule autoInventory = new AutoInventoryModule();
   private final InventorySortModule inventorySort = new InventorySortModule();
   private final VelocityModule velocity = new VelocityModule();
   private final AutoRespawnModule autoRespawn = new AutoRespawnModule();
   private final FastBowModule fastBow = new FastBowModule();
   private final AutoMessageModule autoMessage = new AutoMessageModule();
   private final CrystalAuraModule crystalAura = new CrystalAuraModule();
   private final AntiCrystalModule antiCrystal = new AntiCrystalModule();
   private final EcExploitModule ecExploit = new EcExploitModule();
   private final ClickFriendModule clickFriend = new ClickFriendModule();
   private final AutoToolModule autoTool = new AutoToolModule();
   private final HitWaveModule hitWave = new HitWaveModule();
   private final AntiThorsModule antiThors = new AntiThorsModule();
   private final KeyFinderModule keyFinder = new KeyFinderModule();
   private final TPLootModule tPLoot = new TPLootModule();
   private final OptimizationModule optimization = new OptimizationModule();
   private final TimerModule timer = new TimerModule();
   private final BrowserMusicPlayerModule browserMusicPlayer = new BrowserMusicPlayerModule();
   private final GhostHitModule ghostHit = new GhostHitModule();
   private final HitEffectModule hitEffect = new HitEffectModule();
   private final HitMarkersModule hitMarkers = new HitMarkersModule();
   private final AntiAimModule antiAim = new AntiAimModule();
   private final PredictionModule prediction = new PredictionModule();
   private final ChinaHatModule chinaHat = new ChinaHatModule();
   private final InvokerModule invoker = new InvokerModule();
   private final LineGlyphsModule lineGlyphs = new LineGlyphsModule();
   private final HoleESPModule holeESP = new HoleESPModule();
   private final ItemPhysicsModule itemPhysics = new ItemPhysicsModule();
   private final ClientSoundsModule clientSounds = new ClientSoundsModule();
   private final CreamyKeysModule creamyKeys = new CreamyKeysModule();
   private final FireFlyModule fireFly = new FireFlyModule();
   private final KillEffectsModule killEffects = new KillEffectsModule();
   private final KillSprayModule killSpray = new KillSprayModule();
   private final KillCardsModule killCards = new KillCardsModule();
   private final DeathManagerModule deathManager = new DeathManagerModule();
   private final TNTTimerModule tNTTimer = new TNTTimerModule();
   private final TNTEffectModule tNTEffect = new TNTEffectModule();
   private final TrapIndicatorModule trapIndicator = new TrapIndicatorModule();
   private final RegionHelperModule regionHelper = new RegionHelperModule();
   private final RGESPModule rGESP = new RGESPModule();
   private final AutoBuildModule autoBuild = new AutoBuildModule();
   private final TracersModule tracers = new TracersModule();
   private final SkeletonESPModule skeletonESP = new SkeletonESPModule();
   private final SeeInvisibleModule seeInvisible = new SeeInvisibleModule();
   private final ShulkerViewModule shulkerView = new ShulkerViewModule();
   private final CrosshairModule crosshair = new CrosshairModule();
   private final CursorModule cursor = new CursorModule();
   private final AntiServerSwapModule antiServerSwap = new AntiServerSwapModule();
   private final ArmorDurabilityModule armorDurability = new ArmorDurabilityModule();
   private final KillMessageModule killMessage = new KillMessageModule();
   private final HpHelperModule hpHelper = new HpHelperModule();
   private final AnchorAuraModule anchorAura = new AnchorAuraModule();
   private final KitHelperModule kitHelper = new KitHelperModule();
   private final GroundLootModule groundLoot = new GroundLootModule();
   private final PlayerEmotesModule playerEmotes = new PlayerEmotesModule();
   private final BetterMinecraftModule betterMinecraft = new BetterMinecraftModule();
   private final TestAutoPotionModule testAutoPotion = new TestAutoPotionModule();
   private final ChamsModule chams = new ChamsModule();
   private final AutoPotionSwapModule autoPotionSwap = new AutoPotionSwapModule();
   private final NoFallModule noFall = new NoFallModule();
   private final AutoExtinguishModule autoExtinguish = new AutoExtinguishModule();
   private final TpBackModule tpBack = new TpBackModule();
   private final AttackAuraModule attackAura = new AttackAuraModule();
   private final EntityESPModule entityESP = new EntityESPModule();
   private final HomeScannerModule homeScanner = new HomeScannerModule();
   private final TestModule test = new TestModule();

   public NoWebModule getNoWeb() {
      return this.noWeb;
   }

   public AutoFishModule getAutoFish() {
      return this.autoFish;
   }

   public AutoInventoryModule getAutoInventory() {
      return this.autoInventory;
   }

   public AutoFarmModule getAutoFarm() {
      return this.autoFarm;
   }

   public ElytraTargetModule getElytraTarget() {
      return this.elytraTarget;
   }

   public FastBowModule getFastBow() {
      return this.fastBow;
   }

   public NoInteractModule getNoInteract() {
      return this.noInteract;
   }

   public AntiBotModule getAntiBot() {
      return this.antiBot;
   }

   public AutoFixModule getAutoFix() {
      return this.autoFix;
   }

   public CriticalsModule getCriticals() {
      return this.criticals;
   }

   public AntiAimModule getAntiAim() {
      return this.antiAim;
   }

   public SpearBoostModule getSpearBoost() {
      return this.spearBoost;
   }

   public CubesModule getCubes() {
      return this.cubes;
   }

   public TargetPearlModule getTargetPearl() {
      return this.targetPearl;
   }

   public StrafeModule getStrafe() {
      return this.strafe;
   }

   public PvPHelperModule getPvPHelper() {
      return this.pvPHelper;
   }

   private void Хы() {
      this.sort(Comparator.comparing(Module::getName, String.CASE_INSENSITIVE_ORDER));
   }

   public TNTEffectModule getTNTEffect() {
      return this.tNTEffect;
   }

   public NoClipModule getNoClip() {
      return this.noClip;
   }

   public KillSprayModule getKillSpray() {
      return this.killSpray;
   }

   public SkeletonESPModule getSkeletonESP() {
      return this.skeletonESP;
   }

   public HomeScannerModule getHomeScanner() {
      return this.homeScanner;
   }

   public AiTesterModule getAiTester() {
      return this.aiTester;
   }

   public DiscordRPCModule getDiscordRPC() {
      return this.discordRPC;
   }

   public AutoWebTrapModule getAutoWebTrap() {
      return this.autoWebTrap;
   }

   public AutoPotionModule getAutoPotion() {
      return this.autoPotion;
   }

   public KitHelperModule getKitHelper() {
      return this.kitHelper;
   }

   public FakeRekModule getFakeRek() {
      return this.fakeRek;
   }

   public ItemPhysicsModule getItemPhysics() {
      return this.itemPhysics;
   }

   public FireFlyModule getFireFly() {
      return this.fireFly;
   }

   public NoFallModule getNoFall() {
      return this.noFall;
   }

   public AutoContractModule getAutoContract() {
      return this.autoContract;
   }

   public CrosshairModule getCrosshair() {
      return this.crosshair;
   }

   public HeatVeilModule getHeatVeil() {
      return this.heatVeil;
   }

   public CommandFixerModule getCommandFixer() {
      return this.commandFixer;
   }

   public RemovalsModule getRemovals() {
      return this.removals;
   }

   public AutoAcceptModule getAutoAccept() {
      return this.autoAccept;
   }

   public GuiMoveModule getGuiMove() {
      return this.guiMove;
   }

   public PartyModule getParty() {
      return this.party;
   }

   public BlockESPModule getBlockESP() {
      return this.blockESP;
   }

   public FireworkESPModule getFireworkESP() {
      return this.fireworkESP;
   }

   public FunTimeModule getFunTime() {
      return this.funTime;
   }

   public TargetStrafeModule getTargetStrafe() {
      return this.targetStrafe;
   }

   public TrapIndicatorModule getTrapIndicator() {
      return this.trapIndicator;
   }

   public NoFriendDamageModule getNoFriendDamage() {
      return this.noFriendDamage;
   }

   public NameProtectModule getNameProtect() {
      return this.nameProtect;
   }

   public SpiderModule getSpider() {
      return this.spider;
   }

   public AutoBuildModule getAutoBuild() {
      return this.autoBuild;
   }

   public ClickFriendModule getClickFriend() {
      return this.clickFriend;
   }

   public NoEntityTraceModule getNoEntityTrace() {
      return this.noEntityTrace;
   }

   public AutoTotemModule getAutoTotem() {
      return this.autoTotem;
   }

   public TapeMouseModule getTapeMouse() {
      return this.tapeMouse;
   }

   public PacketDebugModule getPacketDebug() {
      return this.packetDebug;
   }

   public ItemHelperModule getItemHelper() {
      return this.itemHelper;
   }

   public LeaveTrackerModule getLeaveTracker() {
      return this.leaveTracker;
   }

   public AirJumpModule getAirJump() {
      return this.airJump;
   }

   public ArrowSwapModule getArrowSwap() {
      return this.arrowSwap;
   }

   public GrimGlideModule getGrimGlide() {
      return this.grimGlide;
   }

   public AntiThorsModule getAntiThors() {
      return this.antiThors;
   }

   public AutoWardenModule getAutoWarden() {
      return this.autoWarden;
   }

   public TotemSoundModule getTotemSound() {
      return this.totemSound;
   }

   public AutoVaultModule getAutoVault() {
      return this.autoVault;
   }

   public CosmeticModule getCosmetic() {
      return this.cosmetic;
   }

   public ParticlesModule getParticles() {
      return this.particles;
   }

   public HpHelperModule getHpHelper() {
      return this.hpHelper;
   }

   public AutoToolModule getAutoTool() {
      return this.autoTool;
   }

   private void и(Module var1) {
      if (FabricLoader.getInstance().isDevelopmentEnvironment()) {
         this.add(var1);
      }
   }

   public HoleESPModule getHoleESP() {
      return this.holeESP;
   }

   public AiAimbotModule getAiAimbot() {
      return this.aiAimbot;
   }

   public SpearFlightModule getSpearFlight() {
      return this.spearFlight;
   }

   public FogBloomModule getFogBloom() {
      return this.fogBloom;
   }

   public KeyFinderModule getKeyFinder() {
      return this.keyFinder;
   }

   public RGESPModule getRGESP() {
      return this.rGESP;
   }

   public CursorModule getCursor() {
      return this.cursor;
   }

   public CarModule getCar() {
      return this.car;
   }

   public GodModeModule getGodMode() {
      return this.godMode;
   }

   public ShaderMistModule getShaderMist() {
      return this.shaderMist;
   }

   public HeadSwapModule getHeadSwap() {
      return this.headSwap;
   }

   public FreeLookModule getFreeLook() {
      return this.freeLook;
   }

   public AutoSwapModule getAutoSwap() {
      return this.autoSwap;
   }

   public VelocityModule getVelocity() {
      return this.velocity;
   }

   public ChamsModule getChams() {
      return this.chams;
   }

   public KillMessageModule getKillMessage() {
      return this.killMessage;
   }

   public ArmorDurabilityModule getArmorDurability() {
      return this.armorDurability;
   }

   public NBTTooltipsModule getNBTTooltips() {
      return this.nBTTooltips;
   }

   public SpeedModule getSpeed() {
      return this.speed;
   }

   public CreamyKeysModule getCreamyKeys() {
      return this.creamyKeys;
   }

   public FuntimeHelperModule getFuntimeHelper() {
      return this.funtimeHelper;
   }

   public InvExploitModule getInvExploit() {
      return this.invExploit;
   }

   public TestModule getTest() {
      return this.test;
   }

   public SaturationModule getSaturation() {
      return this.saturation;
   }

   public WardenESPModule getWardenESP() {
      return this.wardenESP;
   }

   public KillCardsModule getKillCards() {
      return this.killCards;
   }

   public CubeFieldModule getCubeField() {
      return this.cubeField;
   }

   public AutoCommandsModule getAutoCommands() {
      return this.autoCommands;
   }

   public RwHelperModule getRwHelper() {
      return this.rwHelper;
   }

   public ESPModule getESP() {
      return this.eSP;
   }

   public FreeCamModule getFreeCam() {
      return this.freeCam;
   }

   public ElytraMotionModule getElytraMotion() {
      return this.elytraMotion;
   }

   public ChestStealerModule getChestStealer() {
      return this.chestStealer;
   }

   public ElytraFlyModule getElytraFly() {
      return this.elytraFly;
   }

   public ElytraPlusModule getElytraPlus() {
      return this.elytraPlus;
   }

   public ElytraFlyCreativeModule getElytraFlyCreative() {
      return this.elytraFlyCreative;
   }

   public ElytraSpeedTestModule getElytraSpeedTest() {
      return this.elytraSpeedTest;
   }

   public TestBypassModule getTestBypass() {
      return this.testBypass;
   }

   public AntiCrystalModule getAntiCrystal() {
      return this.antiCrystal;
   }

   public PearlBoostModule getPearlBoost() {
      return this.pearlBoost;
   }

   public ACDetectorModule getACDetector() {
      return this.aCDetector;
   }

   public AirStuckModule getAirStuck() {
      return this.airStuck;
   }

   public BowChargeModule getBowCharge() {
      return this.bowCharge;
   }

   public WorldParticlesModule getWorldParticles() {
      return this.worldParticles;
   }

   public AppleFarmerModule getAppleFarmer() {
      return this.appleFarmer;
   }

   public TestAutoPotionModule getTestAutoPotion() {
      return this.testAutoPotion;
   }

   public AutoLeaveModule getAutoLeave() {
      return this.autoLeave;
   }

   public AimAssistModule getAimAssist() {
      return this.aimAssist;
   }

   public BlockerModule getBlocker() {
      return this.blocker;
   }

   public HudModule getHud() {
      return this.hud;
   }

   public WaterSpeedModule getWaterSpeed() {
      return this.waterSpeed;
   }

   public AutoBotFarmModule getAutoBotFarm() {
      return this.autoBotFarm;
   }

   public ScoreboardHPModule getScoreboardHP() {
      return this.scoreboardHP;
   }

   public AutoShiftModule getAutoShift() {
      return this.autoShift;
   }

   public AutoRespawnModule getAutoRespawn() {
      return this.autoRespawn;
   }

   public FakeLagModule getFakeLag() {
      return this.fakeLag;
   }

   public PearlModule getPearl() {
      return this.pearl;
   }

   public GuiFixRWModule getGuiFixRW() {
      return this.guiFixRW;
   }

   public TriggerBotModule getTriggerBot() {
      return this.triggerBot;
   }

   public SwingAnimationsModule getSwingAnimations() {
      return this.swingAnimations;
   }

   public AutoJoinerModule getAutoJoiner() {
      return this.autoJoiner;
   }

   public HitMarkersModule getHitMarkers() {
      return this.hitMarkers;
   }

   public NukerModule getNuker() {
      return this.nuker;
   }

   public ScaffoldModule getScaffold() {
      return this.scaffold;
   }

   public TpBackModule getTpBack() {
      return this.tpBack;
   }

   public ElytraSwapModule getElytraSwap() {
      return this.elytraSwap;
   }

   public TNTTimerModule getTNTTimer() {
      return this.tNTTimer;
   }

   public TimerModule getTimer() {
      return this.timer;
   }

   public LockSlotModule getLockSlot() {
      return this.lockSlot;
   }

   public PlayerEmotesModule getPlayerEmotes() {
      return this.playerEmotes;
   }

   public OptimizationModule getOptimization() {
      return this.optimization;
   }

   public FakePlayerModule getFakePlayer() {
      return this.fakePlayer;
   }

   public AutoTrapModule getAutoTrap() {
      return this.autoTrap;
   }

   public BlockGhosterModule getBlockGhoster() {
      return this.blockGhoster;
   }

   public BrowserMusicPlayerModule getBrowserMusicPlayer() {
      return this.browserMusicPlayer;
   }

   public SpearMaskirovkaModule getSpearMaskirovka() {
      return this.spearMaskirovka;
   }

   public TracersModule getTracers() {
      return this.tracers;
   }

   public PictureModule getPicture() {
      return this.picture;
   }

   public AutoMessageModule getAutoMessage() {
      return this.autoMessage;
   }

   public CustomFontModule getCustomFont() {
      return this.customFont;
   }

   public InvokerModule getInvoker() {
      return this.invoker;
   }

   public PotionSwapModule getPotionSwap() {
      return this.potionSwap;
   }

   public AmbienceModule getAmbience() {
      return this.ambience;
   }

   public BacktrackModule getBacktrack() {
      return this.backtrack;
   }

   public ItemScrollerModule getItemScroller() {
      return this.itemScroller;
   }

   public AimbotModule getAimbot() {
      return this.aimbot;
   }

   public NoWebControllerModule getNoWebController() {
      return this.noWebController;
   }

   public RegionHelperModule getRegionHelper() {
      return this.regionHelper;
   }

   public ItemFinderModule getItemFinder() {
      return this.itemFinder;
   }

   public ChinaHatModule getChinaHat() {
      return this.chinaHat;
   }

   public BetterF3Module getBetterF3() {
      return this.betterF3;
   }

   public NoPushModule getNoPush() {
      return this.noPush;
   }

   public DeathAnimationModule getDeathAnimation() {
      return this.deathAnimation;
   }

   public AtmosphereModule getAtmosphere() {
      return this.atmosphere;
   }

   public BetterMinecraftModule getBetterMinecraft() {
      return this.betterMinecraft;
   }

   public SpearExploitModule getSpearExploit() {
      return this.spearExploit;
   }

   public HitEffectModule getHitEffect() {
      return this.hitEffect;
   }

   public FastBreakModule getFastBreak() {
      return this.fastBreak;
   }

   public PulseEmuModule getPulseEmu() {
      return this.pulseEmu;
   }

   public ViewModelModule getViewModel() {
      return this.viewModel;
   }

   public SeeInvisibleModule getSeeInvisible() {
      return this.seeInvisible;
   }

   public AnchorAuraModule getAnchorAura() {
      return this.anchorAura;
   }

   public AspectRatioModule getAspectRatio() {
      return this.aspectRatio;
   }

   public StaffSearcherModule getStaffSearcher() {
      return this.staffSearcher;
   }

   public InventorySortModule getInventorySort() {
      return this.inventorySort;
   }

   public BaritoneModule getBaritone() {
      return this.baritone;
   }

   public FlightModule getFlight() {
      return this.flight;
   }

   public TPLootModule getTPLoot() {
      return this.tPLoot;
   }

   public KillEffectsModule getKillEffects() {
      return this.killEffects;
   }

   public RedBallExploitModule getRedBallExploit() {
      return this.redBallExploit;
   }

   public JesusModule getJesus() {
      return this.jesus;
   }

   public VoidButterfliesModule getVoidButterflies() {
      return this.voidButterflies;
   }

   public BotsModule getBots() {
      return this.bots;
   }

   public ScreenReturnModule getScreenReturn() {
      return this.screenReturn;
   }

   public AdventurePlaceModule getAdventurePlace() {
      return this.adventurePlace;
   }

   public GhostHitModule getGhostHit() {
      return this.ghostHit;
   }

   public CrystalOptimizerModule getCrystalOptimizer() {
      return this.crystalOptimizer;
   }

   public AutoExtinguishModule getAutoExtinguish() {
      return this.autoExtinguish;
   }

   public BlockOverlayModule getBlockOverlay() {
      return this.blockOverlay;
   }

   public CrystalAuraModule getCrystalAura() {
      return this.crystalAura;
   }

   public ImpactNovaModule getImpactNova() {
      return this.impactNova;
   }

   public AutoThrowModule getAutoThrow() {
      return this.autoThrow;
   }

   public ElytraBoosterModule getElytraBooster() {
      return this.elytraBooster;
   }

   public GroundLootModule getGroundLoot() {
      return this.groundLoot;
   }

   public AutoDodgeModule getAutoDodge() {
      return this.autoDodge;
   }

   public NoSlowModule getNoSlow() {
      return this.noSlow;
   }

   public AutoSprintModule getAutoSprint() {
      return this.autoSprint;
   }

   public AutoDuelModule getAutoDuel() {
      return this.autoDuel;
   }

   public EntityESPModule getEntityESP() {
      return this.entityESP;
   }

   public UseTrackerModule getUseTracker() {
      return this.useTracker;
   }

   public NoDelayModule getNoDelay() {
      return this.noDelay;
   }

   public MusicPlayerHudModule getMusicPlayerHud() {
      return this.musicPlayerHud;
   }

   public PlayerAlertModule getPlayerAlert() {
      return this.playerAlert;
   }

   public HitBoxModule getHitBox() {
      return this.hitBox;
   }

   public ArrowsModule getArrows() {
      return this.arrows;
   }

   public OpenWallsModule getOpenWalls() {
      return this.openWalls;
   }

   public TrailsModule getTrails() {
      return this.trails;
   }

   public AutoExplosionModule getAutoExplosion() {
      return this.autoExplosion;
   }

   public MotionBlurModule getMotionBlur() {
      return this.motionBlur;
   }

   public FogAtmosphereModule getFogAtmosphere() {
      return this.fogAtmosphere;
   }

   public JumpCircleModule getJumpCircle() {
      return this.jumpCircle;
   }

   public EcExploitModule getEcExploit() {
      return this.ecExploit;
   }

   public ClickPearlModule getClickPearl() {
      return this.clickPearl;
   }

   public AntiServerSwapModule getAntiServerSwap() {
      return this.antiServerSwap;
   }

   public AimingItemsModule getAimingItems() {
      return this.aimingItems;
   }

   public PredictionModule getPrediction() {
      return this.prediction;
   }

   public WindHopModule getWindHop() {
      return this.windHop;
   }

   public CustomCrystalModule getCustomCrystal() {
      return this.customCrystal;
   }

   public ShulkerViewModule getShulkerView() {
      return this.shulkerView;
   }

   public ModuleRegistry() {
      this.add(this.baritone);
      this.add(this.bots);
      this.add(this.screenReturn);
      this.add(this.adventurePlace);
      this.add(this.autoDodge);
      this.add(this.spearExploit);
      this.add(this.musicPlayerHud);
      this.add(this.totemSound);
      this.add(this.backtrack);
      this.add(this.hitBox);
      this.add(this.browserMusicPlayer);
      this.add(this.ghostHit);
      this.add(this.hitEffect);
      this.add(this.hitMarkers);
      this.add(this.antiAim);
      this.add(this.optimization);
      this.add(this.keyFinder);
      this.add(this.tPLoot);
      this.add(this.ecExploit);
      this.add(this.hitWave);
      this.add(this.aimbot);
      this.add(this.aimAssist);
      this.add(this.targetPearl);
      this.add(this.fastBreak);
      this.add(this.nuker);
      this.add(this.scaffold);
      this.add(this.autoRespawn);
      this.add(this.windHop);
      this.add(this.autoSprint);
      this.add(this.eSP);
      this.add(this.blockESP);
      this.add(this.blockOverlay);
      this.add(this.customCrystal);
      this.add(this.fastBow);
      this.add(this.noDelay);
      this.add(this.autoPotionSwap);
      this.add(this.spearBoost);
      this.add(this.noClip);
      this.add(this.antiServerSwap);
      this.add(this.aimingItems);
      this.add(this.tapeMouse);
      this.add(this.fireworkESP);
      this.add(this.guiMove);
      this.add(this.autoJoiner);
      this.add(this.fakeLag);
      this.add(this.chestStealer);
      this.add(this.itemFinder);
      this.add(this.homeScanner);
      this.add(this.aCDetector);
      this.add(this.lockSlot);
      this.add(this.autoCommands);
      this.add(this.betterF3);
      this.add(this.appleFarmer);
      this.add(this.autoWarden);
      this.add(this.autoVault);
      this.add(this.blocker);
      this.add(this.wardenESP);
      this.add(this.discordRPC);
      this.add(this.iRC);
      this.iRC.enable();
      this.и(this.test);
      this.и(this.aiAimbot);
      this.и(this.aiTester);
      this.и(this.packetDebug);
      this.и(this.testAutoPotion);
      this.и(new PearlHelperModule());
      this.add(this.attackAura);
      this.add(this.spearFlight);
      this.add(this.autoFarm);
      this.add(this.invExploit);
      this.add(this.autoBotFarm);
      this.add(this.guiFixRW);
      this.add(this.crystalOptimizer);
      this.add(this.redBallExploit);
      this.add(this.noPush);
      this.add(this.openWalls);
      this.add(this.autoAccept);
      this.add(this.autoFix);
      this.add(this.autoDuel);
      this.add(this.autoContract);
      this.add(this.staffSearcher);
      this.add(this.autoFish);
      this.add(this.picture);
      this.add(this.autoSwap);
      this.add(this.arrowSwap);
      this.add(this.prediction);
      this.add(this.elytraTarget);
      this.add(this.noEntityTrace);
      this.add(this.fakePlayer);
      this.add(this.noFriendDamage);
      this.add(this.leaveTracker);
      this.add(this.useTracker);
      this.add(this.autoLeave);
      this.add(this.pvpSafe);
      this.add(this.ahHelper);
      this.add(this.clickPearl);
      this.add(this.autoInventory);
      this.add(this.inventorySort);
      this.add(this.autoMessage);
      this.add(this.itemScroller);
      this.add(this.clickGui);
      this.add(this.cosmetic);
      this.add(this.airStuck);
      this.add(this.pvPHelper);
      this.add(this.trails);
      this.add(this.deathAnimation);
      this.add(this.freeLook);
      this.add(this.spider);
      this.add(this.jesus);
      this.add(this.waterSpeed);
      this.add(this.pearlBoost);
      this.add(this.pearl);
      this.add(this.blockGhoster);
      this.add(this.spearMaskirovka);
      this.add(this.car);
      this.add(this.fakeRek);
      this.add(this.elytraSwap);
      this.add(this.headSwap);
      this.add(this.atmosphere);
      this.add(this.fogAtmosphere);
      this.add(this.fogBloom);
      this.add(this.arrows);
      this.add(this.party);
      this.add(this.playerAlert);
      this.add(this.noInteract);
      this.add(this.aspectRatio);
      this.add(this.scoreboardHP);
      this.add(this.nameProtect);
      this.add(this.commandFixer);
      this.add(this.anchorAura);
      this.add(this.potionSwap);
      this.add(this.itemHelper);
      this.add(this.saturation);
      this.add(this.fullBright);
      this.add(this.nBTTooltips);
      this.add(this.customFont);
      this.add(this.beautiful);
      this.add(this.heatVeil);
      this.add(this.bowCharge);
      this.add(this.motionBlur);
      this.add(this.jumpCircle);
      this.add(this.cubeField);
      this.add(this.speed);
      this.add(this.flight);
      this.add(this.grimGlide);
      this.add(this.godMode);
      this.add(this.strafe);
      this.add(this.targetStrafe);
      this.add(this.airJump);
      this.add(this.autoTotem);
      this.add(this.autoPotion);
      this.add(this.autoThrow);
      this.add(this.worldParticles);
      this.add(this.voidButterflies);
      this.add(this.cubes);
      this.add(this.particles);
      this.add(this.impactNova);
      this.add(this.freeCam);
      this.add(this.criticals);
      this.add(this.triggerBot);
      this.add(this.autoShift);
      this.add(this.antiBot);
      this.add(this.autoWebTrap);
      this.add(this.autoTrap);
      this.add(this.noWeb);
      this.add(this.noWebController);
      this.add(this.noSlow);
      this.add(this.elytraBooster);
      this.add(this.elytraFly);
      this.add(this.elytraPlus);
      this.add(this.elytraFlyCreative);
      this.add(this.elytraSpeedTest);
      this.add(this.testBypass);
      this.add(this.elytraMotion);
      this.add(this.ambience);
      this.add(this.hands);
      this.add(this.hud);
      this.add(this.removals);
      this.add(this.swingAnimations);
      this.add(this.viewModel);
      this.add(this.holyWorldHelper);
      this.add(this.rwHelper);
      this.add(this.funtimeHelper);
      this.add(this.autoExplosion);
      this.add(this.velocity);
      this.add(this.crystalAura);
      this.add(this.antiCrystal);
      this.add(this.autoTool);
      this.add(this.antiThors);
      this.add(this.timer);
      this.add(this.chinaHat);
      this.add(this.invoker);
      this.add(this.holeESP);
      this.add(this.itemPhysics);
      this.add(this.clientSounds);
      this.add(this.creamyKeys);
      this.add(this.fireFly);
      this.add(this.killEffects);
      this.add(this.killSpray);
      this.add(this.killCards);
      this.add(this.deathManager);
      this.add(this.tNTTimer);
      this.add(this.tNTEffect);
      this.add(this.trapIndicator);
      this.add(this.regionHelper);
      this.add(this.rGESP);
      this.add(this.autoBuild);
      this.add(this.tracers);
      this.add(this.skeletonESP);
      this.add(this.seeInvisible);
      this.add(this.shulkerView);
      this.add(this.crosshair);
      this.add(this.cursor);
      this.add(this.armorDurability);
      this.add(this.killMessage);
      this.add(this.hpHelper);
      this.add(this.kitHelper);
      this.add(this.groundLoot);
      this.add(this.playerEmotes);
      this.add(this.betterMinecraft);
      this.add(this.chams);
      this.add(this.noFall);
      this.add(this.autoExtinguish);
      this.add(this.entityESP);
      this.add(this.pulseEmu);
      this.Хы();
   }

   public IRCModule getIRC() {
      return this.iRC;
   }

   public HolyWorldHelperModule getHolyWorldHelper() {
      return this.holyWorldHelper;
   }

   public HitWaveModule getHitWave() {
      return this.hitWave;
   }

   public AhHelperModule getAhHelper() {
      return this.ahHelper;
   }

   public HandsModule getHands() {
      return this.hands;
   }

   public ClientSoundsModule getClientSounds() {
      return this.clientSounds;
   }

   public AttackAuraModule getAttackAura() {
      return this.attackAura;
   }

   public LineGlyphsModule getLineGlyphs() {
      return this.lineGlyphs;
   }

   public PvpSafeModule getPvpSafe() {
      return this.pvpSafe;
   }

   public DeathManagerModule getDeathManager() {
      return this.deathManager;
   }

   public FullBrightModule getFullBright() {
      return this.fullBright;
   }

   public BeautifulModule getBeautiful() {
      return this.beautiful;
   }

   public ClickGuiModule getClickGui() {
      return this.clickGui;
   }

   public AutoPotionSwapModule getAutoPotionSwap() {
      return this.autoPotionSwap;
   }
}
