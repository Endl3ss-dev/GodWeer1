package sg.ec.render;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import org.joml.Matrix4f;
import sg.ec.BooleanSetting;
import sg.ec.ColorSetting;
import sg.ec.EventListener;
import sg.ec.Module;
import sg.ec.ModuleCategory;
import sg.ec.RenderPipelineBuilder;
import sg.ec.SliderSetting;
import sg.ec.ThemeColorRole;
import sg.ec.ThemeEditor;
import sg.ec.WorldSceneEffectsEvent;
import sg.mx.RenderPipelinesAccessor;
import sg.mx.RenderTypeAccessor;

/** Local-player decoration only: no targets, packets or gameplay state changes. */
public final class AuraModule extends Module {
   private static final String MODULE_NAME = "Aura";
   private static final String MODULE_DESCRIPTION = "Три плавных волнистых кольца у своих ног";
   private static final float[] GLOW_STOPS = {0.0F, 0.30F, 0.65F, 1.0F};
   private final BooleanSetting themeColorSetting = new BooleanSetting("Цвет темы", true);
   private final ColorSetting colorSetting = new ColorSetting("Цвет", false, 0xFF9A7BFF)
      .visibleWhen(() -> !this.themeColorSetting.getValue());
   private final SliderSetting waveStrengthSetting = new SliderSetting("Сила волн", 0.5F, 0.0F, 1.0F).withStep(0.01F);
   private final SliderSetting deformationSpeedSetting = new SliderSetting("Скорость деформации", 1.0F, 0.0F, 3.0F).withStep(0.05F);
   private final SliderSetting ringSpacingSetting = new SliderSetting(
      "Расстояние между кольцами", AuraGeometry.DEFAULT_SPACING, AuraGeometry.MIN_SPACING, AuraGeometry.MAX_SPACING
   ).withStep(0.01F);
   private final SliderSetting glowStrengthSetting = new SliderSetting(
      "Сила свечения", AuraGeometry.DEFAULT_GLOW, AuraGeometry.MIN_GLOW, AuraGeometry.MAX_GLOW
   ).withStep(0.05F);
   private final EventListener<WorldSceneEffectsEvent> worldRenderListener;
   private final AuraGeometry geometry = new AuraGeometry();
   private final Matrix4f pose = new Matrix4f();
   private final BlockPos.MutableBlockPos surfaceBlock = new BlockPos.MutableBlockPos();
   private double lastSurfaceY = Double.NaN;
   private long lastFrameNanos;
   private double animationTime;

   public AuraModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.worldRenderListener = this::onWorldRender;
      this.addSettings(this.themeColorSetting, this.colorSetting, this.waveStrengthSetting, this.deformationSpeedSetting, this.ringSpacingSetting, this.glowStrengthSetting);
   }

   private void onWorldRender(WorldSceneEffectsEvent event) {
      if (MC.player == null || MC.level == null) {
         this.resetAnimation();
         return;
      }
      if (event == null || event.getBuffers() == null || event.getPoseStack() == null || event.getCameraPosition() == null) return;

      long now = System.nanoTime();
      if (now - this.lastFrameNanos > 1_000_000_000L) this.lastSurfaceY = Double.NaN;
      double elapsed = this.lastFrameNanos == 0L ? 0.0 : Math.clamp((now - this.lastFrameNanos) * 1.0E-9, 0.0, 0.1);
      this.lastFrameNanos = now;
      this.animationTime += elapsed * AuraGeometry.finiteClamp(this.deformationSpeedSetting.getValue(), 0.0F, 3.0F, 1.0F);
      this.geometry.update(this.animationTime, this.waveStrengthSetting.getValue(), this.ringSpacingSetting.getValue(), this.glowStrengthSetting.getValue());

      float partialTick = AuraGeometry.finiteClamp(event.getPartialTick(), 0.0F, 1.0F, 0.0F);
      Vec3 camera = event.getCameraPosition();
      // The event pose already contains view rotation, but not camera translation.
      // Subtract in double precision before converting to a camera-relative float.
      Vec3 feet = MC.player.getPosition(partialTick);
      double surfaceY = this.findSurfaceY(feet);
      if (!Double.isFinite(surfaceY)) return;
      this.lastSurfaceY = surfaceY;
      this.pose.set(event.getPoseStack().last().pose()).translate(
         (float)(feet.x - camera.x), (float)(surfaceY + AuraSurface.HEIGHT - camera.y), (float)(feet.z - camera.z)
      );
      int color = (this.themeColorSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN) : this.colorSetting.getValue()) & 0xFFFFFF;

      // Scene effects run after restoreFinalDepth(), so character models occlude the aura.
      // WorldRenderEvent temporarily uses the opaque-only depth and is not suitable here.
      // One buffer request for the entire aura: never retain a builder across a type switch.
      VertexConsumer vertices = event.getBuffers().getBuffer(RenderLayer.TYPE);
      for (int ring = 0; ring < AuraGeometry.RINGS; ring++) {
         this.drawStrip(vertices, ring, -AuraGeometry.CORE_HALF_WIDTH, AuraGeometry.CORE_HALF_WIDTH, color | 0xFF000000, color | 0xFF000000);
         float glow = this.geometry.glowWidth(ring);
         for (int band = 0; band < GLOW_STOPS.length - 1; band++) {
            float near = AuraGeometry.CORE_HALF_WIDTH + glow * GLOW_STOPS[band];
            float far = AuraGeometry.CORE_HALF_WIDTH + glow * GLOW_STOPS[band + 1];
            int nearColor = color | this.geometry.glowAlpha(band) << 24;
            int farColor = color | this.geometry.glowAlpha(band + 1) << 24;
            this.drawStrip(vertices, ring, near, far, nearColor, farColor);
            this.drawStrip(vertices, ring, -far, -near, farColor, nearColor);
         }
      }
   }

   private double findSurfaceY(Vec3 feet) {
      int blockX = (int)Math.floor(feet.x);
      int blockZ = (int)Math.floor(feet.z);
      double localX = feet.x - blockX;
      double localZ = feet.z - blockZ;
      CollisionContext context = CollisionContext.of(MC.player);
      return AuraSurface.renderY(feet.y, MC.level.getMinY(), MC.level.getMaxY(), blockY -> {
         this.surfaceBlock.set(blockX, blockY, blockZ);
         // VoxelShape.max(Y, ...) uses the cyclic axis order Z, X, not X, Z.
         // Querying the column avoids long-ray inside hits near a grounded player's feet.
         double top = MC.level.getBlockState(this.surfaceBlock).getCollisionShape(MC.level, this.surfaceBlock, context)
            .max(Direction.Axis.Y, localZ, localX);
         return blockY + top;
      }, blockY -> {
         this.surfaceBlock.set(blockX, blockY, blockZ);
         var state = MC.level.getBlockState(this.surfaceBlock);
         // Only opaque coverings, not the selection boxes of grass/flowers.
         // Snow's outline is one layer higher than its collision shape.
         return state.canOcclude()
            ? blockY + state.getShape(MC.level, this.surfaceBlock, context).max(Direction.Axis.Y, localZ, localX)
            : Double.NaN;
      }, this.lastSurfaceY);
   }

   private void drawStrip(VertexConsumer vertices, int ring, float inner, float outer, int innerColor, int outerColor) {
      for (int point = 0; point < AuraGeometry.SEGMENTS; point++) {
         // Up-facing winding; culling is disabled so the horizontal effect is two-sided.
         this.vertex(vertices, ring, point, inner, innerColor);
         this.vertex(vertices, ring, point + 1, inner, innerColor);
         this.vertex(vertices, ring, point + 1, outer, outerColor);
         this.vertex(vertices, ring, point, outer, outerColor);
      }
   }

   private void vertex(VertexConsumer vertices, int ring, int point, float offset, int color) {
      vertices.addVertex(this.pose, this.geometry.x(ring, point, offset), 0.0F, this.geometry.z(ring, point, offset)).setColor(color);
   }

   @Override
   public void onEnable() {
      this.resetAnimation();
   }

   @Override
   public void onDisable() {
      this.resetAnimation();
   }

   private void resetAnimation() {
      this.lastFrameNanos = 0L;
      this.animationTime = 0.0;
      this.lastSurfaceY = Double.NaN;
   }

   private static final class RenderLayer {
      // Minecraft 26.2 uses reversed depth: GREATER, not legacy LESS.
      private static final RenderPipeline PIPELINE = RenderPipelinesAccessor.register(
         RenderPipelineBuilder.create(RenderPipelinesAccessor.getPositionColorSnippet())
            .withLocation(Identifier.fromNamespaceAndPath("dimasik", "pipeline/aura"))
            .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
            .withDepthWrite(false)
            .withCull(false)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withVertexFormat(DefaultVertexFormat.POSITION_COLOR, PrimitiveTopology.QUADS)
            .build()
      );
      private static final RenderType TYPE = RenderTypeAccessor.create("dimasik_aura", RenderSetup.builder(PIPELINE).createRenderSetup());
   }
}
