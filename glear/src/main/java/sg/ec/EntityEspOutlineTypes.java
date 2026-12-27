package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.CompareOp;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import net.minecraft.client.renderer.rendertype.OutputTarget;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.rendertype.RenderSetup.OutlineProperty;
import net.minecraft.client.renderer.rendertype.RenderSetup.TextureBinding;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import sg.mx.RenderPipelinesAccessor;
import sg.mx.RenderSetupAccessor;
import sg.mx.RenderTypeAccessor;

public final class EntityEspOutlineTypes {
   private static final String хХЯ = new String("textures/misc/enchanted_glint");
   private static final String хХЦ = new String("dimasik_entity_esp1_outline_complete");
   private static final String хХ4 = new String("Sampler0");
   private static final String хХя = new String("Sampler0");
   private static final String хХ5 = new String("dimasik");
   private static final String хХэ = new String("pipeline/entity_esp1_outline_complete");
   private static final RenderPipeline outlinePipeline = RenderPipelinesAccessor.register(
      RenderPipelineBuilder.create(RenderPipelinesAccessor.getOutlineSnippet())
         .withLocation(Identifier.fromNamespaceAndPath(хХ5, хХэ))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .build()
   );
   private static final Function<Identifier, RenderType> outlinesByTexture = Util.memoize(EntityEspOutlineTypes::createOutline);
   private static final Map<RenderType, RenderType> outlineReplacements = new ConcurrentHashMap<>();
   private static final Map<RenderType, RenderType> maskTypes = new ConcurrentHashMap<>();

   public static void captureSurfaces(
      PreparedRenderType renderType, GpuBuffer vertices, GpuBuffer indices, IndexType indexType, int baseVertex, int firstIndex, int indexCount
   ) {
      if (renderType.pipeline() == outlinePipeline && isActive()) {
         DimasikClient.getInstance()
            .getManagers()
            .getModules()
            .getEntityESP()
            .getEffectsRenderer()
            .captureSurfaces(renderType, vertices, indices, indexType, baseVertex, firstIndex, indexCount);
      }
   }

   public static RenderType replaceOutline(RenderType renderType) {
      if (renderType != null && renderType.isOutline() && isActive()) {
         RenderType cached = outlineReplacements.get(renderType);
         if (cached != null) {
            return cached;
         } else {
            Identifier texture = getTexture(renderType);
            RenderType replacement = texture == null ? renderType : getOutline(texture);
            if (outlineReplacements.size() >= 1024) {
               outlineReplacements.clear();
            }

            outlineReplacements.put(renderType, replacement);
            outlineReplacements.put(replacement, replacement);
            return replacement;
         }
      } else {
         return renderType;
      }
   }

   public static void clearCaches() {
      outlineReplacements.clear();
      maskTypes.clear();
   }

   public static Identifier getTexture(RenderType renderType) {
      RenderSetup setup = ((RenderTypeAccessor)renderType).getRenderSetup();
      if (setup == null) {
         return null;
      } else {
         Map textures = ((RenderSetupAccessor)(Object)setup).getTextures();
         if (textures == null) {
            return null;
         } else {
            TextureBinding binding = (TextureBinding)textures.get(хХя);
            return binding == null ? null : binding.location();
         }
      }
   }

   public static boolean isActive() {
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null) {
         EntityESPModule module = DimasikClient.getInstance().getManagers().getModules().getEntityESP();
         return module != null && module.isEnabled() && module.getEffectsRenderer() != null && module.getEffectsRenderer().shouldReplaceVanillaOutline();
      } else {
         return false;
      }
   }

   public static boolean isGlint(RenderType renderType) {
      if (renderType == null) {
         return false;
      } else {
         RenderPipeline pipeline = renderType.pipeline();
         if (pipeline != RenderTypes.armorEntityGlint().pipeline()
            && pipeline != RenderTypes.entityGlint().pipeline()
            && pipeline != RenderTypes.glint().pipeline()
            && pipeline != RenderTypes.glintTranslucent().pipeline()) {
            Identifier texture = getTexture(renderType);
            return texture != null && texture.getPath().startsWith(хХЯ);
         } else {
            return true;
         }
      }
   }

   private EntityEspOutlineTypes() {
   }

   public static RenderType getOutline(Identifier texture) {
      return outlinesByTexture.apply(texture);
   }

   private static RenderType createOutline(Identifier texture) {
      return RenderTypeAccessor.create(
         хХЦ,
         RenderSetup.builder(outlinePipeline)
            .withTexture(хХ4, texture)
            .setOutputTarget(OutputTarget.OUTLINE_TARGET)
            .setOutline(OutlineProperty.IS_OUTLINE)
            .createRenderSetup()
      );
   }

   public static RenderType getMaskType(RenderType renderType) {
      if (renderType == null || !isActive() || isGlint(renderType)) {
         return null;
      } else if (renderType.isOutline()) {
         return replaceOutline(renderType);
      } else {
         RenderType cached = maskTypes.get(renderType);
         if (cached != null) {
            return cached;
         } else {
            Identifier texture = getTexture(renderType);
            if (texture == null) {
               return null;
            } else {
               RenderType replacement = getOutline(texture);
               if (maskTypes.size() >= 1024) {
                  maskTypes.clear();
               }

               maskTypes.put(renderType, replacement);
               return replacement;
            }
         }
      }
   }
}
