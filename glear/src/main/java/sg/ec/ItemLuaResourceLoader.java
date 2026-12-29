package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;

public class ItemLuaResourceLoader implements SimpleSynchronousResourceReloadListener {
   private static final String LOADER_NAMESPACE = new String("holdmyitems");
   private static final String LOADER_PATH = new String("lua_animation_loader");
   private static final String GLOBAL_ASSIGNMENT_PATTERN = new String("global\\.(\\w+)\\s*=\\s*([^;]+)\\s*;");
   private static final String PACK_OPTION_PATTERN = new String("\\$\\{(\\w+)\\}");
   private static final String RESOURCE_PACK_OPTIONS_MOD_ID = new String("respackopts");
   private static final String LINE_SEPARATOR_PATTERN = new String("\\r?\\n");
   private static final String DEFAULT_OPTION_VALUE = new String("0");
   private static final String PERSISTENT_VARIABLES_HEADER = new String("\n-- PERSIST VARIABLES\n");
   private static final String PERSIST_CALL_PREFIX = new String("registry:put('");
   private static final String PERSIST_CALL_SEPARATOR = new String("',");
   private static final String PERSIST_CALL_SUFFIX = new String(")\n");
   private static final String HAND_POSE_PATH = new String("holdmyitems/hand_pose.lua");
   private static final String ITEM_POSE_PATH = new String("holdmyitems/item_pose.lua");
   private static final String HAND_RELATIVE_POSE_PATH = new String("holdmyitems/hand_relative_pose.lua");
   private static final String ITEM_MODEL_PATH = new String("holdmyitems/item_model.lua");
   private static final String HAND_ADDON_PATH = new String("holdmyitems/hand_addon.lua");
   private static final String HAND_RELATIVE_ADDON_PATH = new String("holdmyitems/hand_relative_addon.lua");
   private static final String ITEM_ADDON_PATH = new String("holdmyitems/item_addon.lua");
   private static final String ITEM_MODEL_ADDON_PATH = new String("holdmyitems/item_model_addon.lua");
   private static final String SINGLE_SCRIPT_NAMESPACE = new String("minecraft");
   private static final String ADDON_SCRIPT_NAMESPACE = new String("minecraft");
   private static final String MODEL_ADDON_NAMESPACE = new String("minecraft");

   public ResourceLocation getFabricId() {
      return ResourceLocation.fromNamespaceAndPath(LOADER_NAMESPACE, LOADER_PATH);
   }

   private String preprocessScript(String source) {
      if (source != null && !source.isEmpty()) {
         Pattern globalPattern = Pattern.compile(GLOBAL_ASSIGNMENT_PATTERN);
         Pattern optionPattern = Pattern.compile(PACK_OPTION_PATTERN);
         HashSet<String> persistentNames = new HashSet<>();
         StringBuilder result = new StringBuilder();
         boolean hasResourcePackOptions = FabricLoader.getInstance().isModLoaded(RESOURCE_PACK_OPTIONS_MOD_ID);

         for (String line : source.split(LINE_SEPARATOR_PATTERN)) {
            String processedLine = line;
            if (!hasResourcePackOptions) {
               Matcher options = optionPattern.matcher(line);
               StringBuffer optionsResult = new StringBuffer();

               while (options.find()) {
                  options.appendReplacement(optionsResult, DEFAULT_OPTION_VALUE);
               }

               options.appendTail(optionsResult);
               processedLine = optionsResult.toString();
            }

            Matcher globals = globalPattern.matcher(processedLine);
            StringBuffer globalsResult = new StringBuffer();

            boolean hasGlobals;
            for (hasGlobals = false; globals.find(); hasGlobals = true) {
               String name = globals.group(1);
               String initialValue = globals.group(2).trim();
               persistentNames.add(name);
               globals.appendReplacement(globalsResult, "local " + name + " = registry:getOrDefault('" + name + "', " + initialValue + ")");
            }

            globals.appendTail(globalsResult);
            result.append(hasGlobals ? globalsResult.toString() : processedLine).append('\n');
         }

         if (!persistentNames.isEmpty()) {
            result.append(PERSISTENT_VARIABLES_HEADER);

            for (String persistentName : persistentNames) {
               result.append(PERSIST_CALL_PREFIX).append(persistentName).append(PERSIST_CALL_SEPARATOR).append(persistentName).append(PERSIST_CALL_SUFFIX);
            }
         }

         return result.toString();
      } else {
         return source;
      }
   }

   private ArrayList<ItemModelLuaScript> loadMultipleModel(ResourceManager resources, String path) {
      ResourceLocation id = ResourceLocation.fromNamespaceAndPath(MODEL_ADDON_NAMESPACE, path);
      ArrayList scripts = new ArrayList();

      try {
         for (Resource resource : resources.getResourceStack(id)) {
            try (InputStream stream = resource.open()) {
               String source = this.preprocessScript(new String(stream.readAllBytes(), StandardCharsets.UTF_8));
               scripts.add(new ItemModelLuaScript(source));
            }
         }
      } catch (Exception var12) {
         var12.printStackTrace();
      }

      return scripts;
   }

   private ArrayList<ItemLuaScript> loadMultiple(ResourceManager resources, String path) {
      ResourceLocation id = ResourceLocation.fromNamespaceAndPath(ADDON_SCRIPT_NAMESPACE, path);
      ArrayList scripts = new ArrayList();

      try {
         for (Resource resource : resources.getResourceStack(id)) {
            try (InputStream stream = resource.open()) {
               String source = this.preprocessScript(new String(stream.readAllBytes(), StandardCharsets.UTF_8));
               scripts.add(new ItemLuaScript(source));
            }
         }
      } catch (Exception var12) {
         var12.printStackTrace();
      }

      return scripts;
   }

   private void loadSingle(ResourceManager resources, String path, Consumer<String> consumer) {
      ResourceLocation id = ResourceLocation.fromNamespaceAndPath(SINGLE_SCRIPT_NAMESPACE, path);

      try {
         Resource resource = (Resource)resources.getResource(id).orElse(null);
         if (resource == null) {
            consumer.accept("");
            return;
         }

         try (InputStream stream = resource.open()) {
            consumer.accept(this.preprocessScript(new String(stream.readAllBytes(), StandardCharsets.UTF_8)));
         }
      } catch (Exception var11) {
         consumer.accept("");
         var11.printStackTrace();
      }
   }

   public void onResourceManagerReload(ResourceManager resources) {
      ItemScriptRegistry.renderAsBlock.clear();
      ItemScriptRegistry.translateItem.clear();
      ItemScriptRegistry.registry.clear();
      ItemScriptRegistry.useDuration.clear();
      ItemScriptRegistry.applyBlockRotation.clear();
      this.loadSingle(resources, HAND_POSE_PATH, var0 -> {
         try {
            ItemLuaPrograms.handPose = new ItemLuaScript(var0);
         } catch (IOException var2) {
            throw new RuntimeException(var2);
         }
      });
      this.loadSingle(resources, ITEM_POSE_PATH, var0 -> {
         try {
            ItemLuaPrograms.itemPose = new ItemLuaScript(var0);
         } catch (IOException var2) {
            throw new RuntimeException(var2);
         }
      });
      this.loadSingle(resources, HAND_RELATIVE_POSE_PATH, var0 -> {
         try {
            ItemLuaPrograms.handRelativePose = new ItemLuaScript(var0);
         } catch (IOException var2) {
            throw new RuntimeException(var2);
         }
      });
      this.loadSingle(resources, ITEM_MODEL_PATH, var0 -> {
         try {
            ItemLuaPrograms.itemModel = new ItemModelLuaScript(var0);
         } catch (IOException var2) {
            throw new RuntimeException(var2);
         }
      });
      ItemLuaPrograms.handAddons = this.loadMultiple(resources, HAND_ADDON_PATH);
      ItemLuaPrograms.handRelativeAddons = this.loadMultiple(resources, HAND_RELATIVE_ADDON_PATH);
      ItemLuaPrograms.itemAddons = this.loadMultiple(resources, ITEM_ADDON_PATH);
      ItemLuaPrograms.itemModelAddons = this.loadMultipleModel(resources, ITEM_MODEL_ADDON_PATH);
   }
}
