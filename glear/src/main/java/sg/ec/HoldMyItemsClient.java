package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.concurrent.atomic.AtomicInteger;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import org.joml.Matrix4f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HoldMyItemsClient implements ModInitializer {
   public static final String MOD_ID = "holdmyitems";
   private static final String DEBUG_HUD_NAMESPACE = new String("example");
   private static final String DEBUG_HUD_PATH = new String("hud");
   private static final String PACK_NAMESPACE = new String("holdmyitems");
   private static final String PACK_PATH = new String("pack_test");
   private static final String OWNER_MOD_ID = new String("dimasik");
   private static final String INITIALIZATION_MESSAGE = new String("What you staring at?");
   private static final String PACK_DISPLAY_NAME = new String("Example Pack!");
   private static final String PACK_REGISTERED_LOG_FORMAT = new String("Registered embedded resource pack: {}");
   private static final String LOGGER_NAME = new String("holdmyitems");
   public static Matrix4f rightHandPose = new Matrix4f();
   public static Matrix4f leftHandPose = new Matrix4f();
   public static float partialTick = 0.0F;
   public static final Logger LOGGER = LoggerFactory.getLogger(LOGGER_NAME);
   public static Minecraft client = Minecraft.getInstance();
   public static float previousFrameTime = 0.0F;
   public static float deltaTime = 0.0F;

   public void onInitialize() {
      ClassLoader classLoader = this.getClass().getClassLoader();
      System.out.println("HMI ClassLoader: " + classLoader);
      HudElementRegistry.addLast(ResourceLocation.fromNamespaceAndPath(DEBUG_HUD_NAMESPACE, DEBUG_HUD_PATH), (graphics, ignoredTickCounter) -> {
         AtomicInteger lineY = new AtomicInteger(10);
         ItemScriptRegistry.debugger.getLines().forEach(line -> {
            graphics.drawString(Minecraft.getInstance().font, line, 10, lineY.get(), -1);
            lineY.addAndGet(10);
         });
         ItemScriptRegistry.debugger.clear();
      });
      ResourceManagerHelper.get(PackType.CLIENT_RESOURCES).registerReloadListener(new ItemLuaResourceLoader());
      ResourceLocation packId = ResourceLocation.fromNamespaceAndPath(PACK_NAMESPACE, PACK_PATH);
      FabricLoader.getInstance().getModContainer(OWNER_MOD_ID).ifPresent(container -> {
         ResourceLoader.registerBuiltinPack(packId, container, Component.literal(PACK_DISPLAY_NAME), PackActivationType.NORMAL);
         LOGGER.info(PACK_REGISTERED_LOG_FORMAT, packId);
      });
      LOGGER.info(INITIALIZATION_MESSAGE);
   }
}
