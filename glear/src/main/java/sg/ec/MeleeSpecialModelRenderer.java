package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import sg.ec.compat.SubmitNodeCollector;
import sg.ec.compat.RenderTypes;
import net.minecraft.client.renderer.special.NoDataSpecialModelRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderer.BakingContext;
import net.minecraft.resources.ResourceLocation;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public final class MeleeSpecialModelRenderer implements NoDataSpecialModelRenderer {
   private static final Map<String, MeleeSpecialModelRenderer> CACHE = new ConcurrentHashMap<>();
   final Map<String, CosmeticAnimationClip> animations;
   private final CosmeticModel model;
   private final ResourceLocation texture;
   private final float itemScale;
   private final CosmeticModel.Bounds bounds;
   private static final float ITEM_FIT_SIZE = 1.5F;
   private static final float MIN_BOUNDS_SIZE = 0.001F;
   private static final float ITEM_CENTER_X = 0.5F;
   private static final float ITEM_CENTER_Y = 0.5F;
   private static final float ITEM_CENTER_Z = 0.5F;
   private static final float EXTENTS_CENTER_X = 0.5F;
   private static final float EXTENTS_CENTER_Y = 0.5F;
   private static final float EXTENTS_CENTER_Z = 0.5F;

   public void submit(PoseStack poses, SubmitNodeCollector collector, int light, int overlay, boolean foil, int outlineColor) {
      poses.pushPose();
      poses.translate(0.5F, 0.5F, 0.5F);
      poses.scale(this.itemScale, this.itemScale, this.itemScale);
      poses.translate(-this.bounds.centerX(), -this.bounds.centerY(), -this.bounds.centerZ());
      collector.submitCustomGeometry(poses, RenderTypes.entityTranslucent(this.texture), (submittedPose, vertices) -> {
         PoseStack geometryPoses = new PoseStack();
         geometryPoses.mulPose(submittedPose.pose());
         CosmeticModelRenderer.render(geometryPoses, vertices, this.model, light, overlay, 1.0F, 1.0F, 1.0F, 1.0F);
      });
      poses.popPose();
   }

   final ResourceLocation texture() {
      return this.texture;
   }

   final CosmeticModel geometry() {
      return this.model;
   }

   private MeleeSpecialModelRenderer(CosmeticModel geometry, ResourceLocation textureId, Map<String, CosmeticAnimationClip> clips) {
      this.animations = clips;
      this.model = geometry;
      this.texture = textureId;
      CosmeticCubeMesher.compile(geometry);
      this.bounds = geometry.getBounds();
      this.itemScale = 1.5F / Math.max(0.001F, this.bounds.largestSize());
   }

   public static MeleeSpecialModelRenderer get(String key) {
      return CACHE.get(key);
   }

   public void getExtents(Consumer<Vector3fc> consumer) {
      for (int cornerX = 0; cornerX < 2; cornerX++) {
         for (int cornerY = 0; cornerY < 2; cornerY++) {
            for (int cornerZ = 0; cornerZ < 2; cornerZ++) {
               consumer.accept(
                  new Vector3f(
                     0.5F + ((cornerX == 0 ? this.bounds.minX() : this.bounds.maxX()) - this.bounds.centerX()) * this.itemScale,
                     0.5F + ((cornerY == 0 ? this.bounds.minY() : this.bounds.maxY()) - this.bounds.centerY()) * this.itemScale,
                     0.5F + ((cornerZ == 0 ? this.bounds.minZ() : this.bounds.maxZ()) - this.bounds.centerZ()) * this.itemScale
                  )
               );
            }
         }
      }
   }

   public static record Unbaked(String key) implements net.minecraft.client.renderer.special.NoDataSpecialModelRenderer.Unbaked {
      public static final MapCodec<MeleeSpecialModelRenderer.Unbaked> MAP_CODEC = Codec.STRING
         .fieldOf("key")
         .xmap(MeleeSpecialModelRenderer.Unbaked::new, MeleeSpecialModelRenderer.Unbaked::key);

      public MapCodec<MeleeSpecialModelRenderer.Unbaked> type() {
         return MAP_CODEC;
      }

      public MeleeSpecialModelRenderer bake(BakingContext context) {
         ResourceLocation geometryId = ResourceLocation.fromNamespaceAndPath("dimasik", "cosmetics/melee/" + this.key + ".geo.json");
         ResourceLocation textureId = ResourceLocation.fromNamespaceAndPath("dimasik", "textures/cosmetics/melee/" + this.key + ".png");

         try {
            MeleeSpecialModelRenderer var8;
            try (InputStream geometryStream = Minecraft.getInstance().getResourceManager().getResourceOrThrow(geometryId).open()) {
               ResourceLocation animationId = ResourceLocation.fromNamespaceAndPath("dimasik", "cosmetics/melee/" + this.key + ".anim.json");

               try (InputStream animationStream = Minecraft.getInstance().getResourceManager().getResourceOrThrow(animationId).open()) {
                  MeleeSpecialModelRenderer renderer = new MeleeSpecialModelRenderer(
                     CosmeticModel.loadAbsolute(geometryStream), textureId, Map.copyOf(CosmeticAnimationClip.loadAll(animationStream))
                  );
                  MeleeSpecialModelRenderer.CACHE.put(this.key, renderer);
                  var8 = renderer;
               }
            }

            return var8;
         } catch (IOException var13) {
            throw new IllegalStateException("Cannot load melee cosmetic " + this.key, var13);
         }
      }
   }
}
