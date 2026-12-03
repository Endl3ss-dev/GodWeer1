package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.object.crystal.EndCrystalModel;
import net.minecraft.client.renderer.entity.state.EndCrystalRenderState;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector4f;

public final class CrystalGhostRenderer {
   private static final String PIPELINE_LOCATION = new String("dimasik/crystal_aura_model");
   private static final int Ев = 12350975;
   private static final int Еж = 0;
   private static final int Ещ = 0;
   private static final long С = 0L;
   private static final long д = 0L;
   private static final long И = 0L;
   private final RenderPipeline modelPipeline;
   private final CrystalGlowPass glowPass;
   private final EndCrystalRenderState renderState;
   private EndCrystalModel model;
   private TextureTarget maskTarget;
   private final List<CrystalGhostRenderer.GhostState> ghosts;
   private long lastFrameMillis;
   private float animationTicks;
   private static final String VERTEX_SHADER = new String("crystal_aura_model");
   private static final String FRAGMENT_SHADER = new String("crystal_aura_model");
   private static final String SAMPLER_DECLARATION = new String("Sampler0");
   private static final String SAMPLER_BINDING = new String("Sampler0");
   private static final double PLACEMENT_MATCH_DISTANCE_SQUARED = 0.25;
   private static final double EXPLOSION_MATCH_DISTANCE_SQUARED = 0.25;
   private static final double DUPLICATE_MATCH_DISTANCE_SQUARED = 0.25;
   private static final float MILLIS_PER_SECOND = 1000.0F;
   private static final float MAX_FRAME_SECONDS = 0.1F;
   private static final float TICKS_PER_SECOND = 20.0F;
   private static final double CRYSTAL_SEARCH_MIN_X = -0.5;
   private static final double CRYSTAL_SEARCH_MIN_Y = -0.5;
   private static final double CRYSTAL_SEARCH_MIN_Z = -0.5;
   private static final double CRYSTAL_SEARCH_MAX_X = 0.5;
   private static final double CRYSTAL_SEARCH_MAX_Z = 0.5;
   private static final long UNCONFIRMED_LIFETIME_MILLIS = 1200L;
   private static final long FADE_LIFETIME_MILLIS = 450L;
   private static final float APPEAR_DURATION_MILLIS = 180.0F;
   private static final double APPEAR_EASING_EXPONENT = 3.0;
   private static final float FADE_DURATION_MILLIS = 450.0F;
   private static final float INITIAL_MODEL_SCALE = 0.5F;
   private static final float MODEL_SCALE_RANGE = 0.5F;
   private static final double FADE_RISE_HEIGHT = 0.5;
   private static final float MODEL_SCALE_PIVOT_Y = -1.0F;
   private static final float MODEL_TRANSLATE_Y = -0.5F;
   private static final int MODEL_LIGHT = 15728880;
   private static final int MODEL_COLOR = -4426241;
   private static final double MIN_GLOW_DISTANCE = 1.5;
   private static final float GLOW_HEIGHT_FACTOR = 0.08F;
   private static final float MIN_GLOW_RADIUS = 5.0F;
   private static final float MAX_GLOW_RADIUS = 24.0F;
   private static final int GLOW_COLOR = 10373375;
   private static final String MASK_TARGET_NAME = new String("crystal-aura-ghost");
   private static final String PASS_NAME = new String("crystalAuraGhost");
   private static final String VERTEX_BUFFER_NAME = new String("crystalAuraGhost");
   private static final String CRYSTAL_TEXTURE_PATH = new String("textures/entity/end_crystal/end_crystal.png");
   private static final double ENTITY_MATCH_DISTANCE_SQUARED = 0.25;
   private static final double POSITION_MATCH_X = 0.3;
   private static final double POSITION_MATCH_Z = 0.3;
   private static final double POSITION_MATCH_Y = 0.5;
   private static final Identifier CRYSTAL_TEXTURE = Identifier.withDefaultNamespace(CRYSTAL_TEXTURE_PATH);

   public void render(WorldRenderEvent event) {
      long nowMillis = System.currentTimeMillis();
      float frameSeconds = this.lastFrameMillis == 0L ? 0.0F : Mth.clamp((float)(nowMillis - this.lastFrameMillis) / 1000.0F, 0.0F, 0.1F);
      this.lastFrameMillis = nowMillis;
      Minecraft minecraft = Minecraft.getInstance();
      if (minecraft.level == null) {
         this.clear();
      } else {
         this.animationTicks += frameSeconds * 20.0F;
         Iterator iterator = this.ghosts.iterator();

         while (iterator.hasNext()) {
            CrystalGhostRenderer.GhostState ghost = (CrystalGhostRenderer.GhostState)iterator.next();
            if (ghost.fadeStartMillis == 0L) {
               boolean crystalPresent = !minecraft.level
                  .getEntitiesOfClass(
                     EndCrystal.class,
                     new AABB(ghost.position.add(-0.5, -0.5, -0.5), ghost.position.add(0.5, 1.0, 0.5)),
                     var1x -> var1x.isAlive() && var1x.position().distanceToSqr(ghost.position) < 0.25
                  )
                  .isEmpty();
               if (crystalPresent) {
                  ghost.observedCrystal = true;
               } else if (ghost.observedCrystal || nowMillis - ghost.createdMillis >= 1200L) {
                  ghost.fadeStartMillis = nowMillis;
                  ghost.riseOnFade = ghost.observedCrystal;
               }
            }

            if (ghost.fadeStartMillis != 0L && nowMillis - ghost.fadeStartMillis >= 450L) {
               iterator.remove();
            } else {
               this.renderGhost(event, ghost, nowMillis);
            }
         }
      }
   }

   private void renderGhost(WorldRenderEvent event, CrystalGhostRenderer.GhostState ghost, long nowMillis) {
      Minecraft minecraft = Minecraft.getInstance();
      RenderTarget mainTarget = minecraft.gameRenderer.mainRenderTarget();
      if (mainTarget != null && mainTarget.getColorTextureView() != null) {
         EndCrystalModel crystalModel = this.getModel(minecraft);
         if (crystalModel != null) {
            float appearProgress = Mth.clamp((float)(nowMillis - ghost.createdMillis) / 180.0F, 0.0F, 1.0F);
            float appearEased = 1.0F - (float)Math.pow((double)(1.0F - appearProgress), 3.0);
            if (ghost.riseOnFade && !ghost.observedCrystal) {
               appearEased = 1.0F;
            }

            float fadeProgress = ghost.fadeStartMillis == 0L ? 0.0F : Mth.clamp((float)(nowMillis - ghost.fadeStartMillis) / 450.0F, 0.0F, 1.0F);
            float opacity = appearEased * (1.0F - fadeProgress) * (1.0F - fadeProgress);
            float scale = 0.5F + 0.5F * appearEased;
            Vec3 position = ghost.position.add(0.0, ghost.riseOnFade ? 0.5 * (double)(1.0F - (1.0F - fadeProgress) * (1.0F - fadeProgress)) : 0.0, 0.0);
            Vec3 camera = event.getCameraPosition();
            PoseStack pose = new PoseStack();
            pose.last().pose().set(event.getPoseStack().last().pose());
            pose.translate((float)(position.x - camera.x), (float)(position.y - camera.y), (float)(position.z - camera.z));
            pose.translate(0.0F, 1.0F, 0.0F);
            pose.scale(scale, scale, scale);
            pose.translate(0.0F, -1.0F, 0.0F);
            pose.scale(2.0F, 2.0F, 2.0F);
            pose.translate(0.0F, -0.5F, 0.0F);
            this.renderState.ageInTicks = this.animationTicks;
            this.renderState.showsBottom = false;
            crystalModel.setupAnim(this.renderState);
            BufferBuilder vertices = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
            crystalModel.renderToBuffer(pose, vertices, 15728880, OverlayTexture.NO_OVERLAY, -4426241);
            MeshData mesh = vertices.build();
            if (mesh != null) {
               GpuBuffer vertexBuffer = null;

               try {
                  DrawState drawState = mesh.drawState();
                  int indexCount = drawState.indexCount();
                  AutoStorageIndexBuffer sequentialIndices = RenderSystem.getSequentialBuffer(drawState.primitiveTopology());
                  GpuBuffer indexBuffer = sequentialIndices.getBuffer(indexCount);
                  IndexType indexType = sequentialIndices.type();
                  vertexBuffer = RenderSystem.getDevice().createBuffer(() -> VERTEX_BUFFER_NAME, 32, mesh.vertexBuffer());
                  AbstractTexture texture = minecraft.getTextureManager().getTexture(CRYSTAL_TEXTURE);
                  this.ensureMaskTarget(mainTarget.width, mainTarget.height);
                  CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
                  encoder.clearColorAndDepthTextures(this.maskTarget.getColorTexture(), new Vector4f(0.0F), this.maskTarget.getDepthTexture(), 0.0);
                  this.drawModel(encoder, this.maskTarget, this.modelPipeline, vertexBuffer, indexBuffer, indexType, indexCount, texture);
                  float distance = (float)Math.max(1.5, position.distanceTo(camera));
                  float glowRadius = Mth.clamp((float)mainTarget.height * 0.08F / distance, 5.0F, 24.0F);
                  this.glowPass.draw(this.maskTarget, mainTarget, 10373375, glowRadius, opacity);
               } finally {
                  if (vertexBuffer != null) {
                     vertexBuffer.close();
                  }

                  mesh.close();
               }
            }
         }
      }
   }

   public void markExplosion(Vec3 position) {
      if (position != null) {
         for (CrystalGhostRenderer.GhostState activeGhost : this.ghosts) {
            if (activeGhost.fadeStartMillis == 0L && !(activeGhost.position.distanceToSqr(position) >= 0.25)) {
               activeGhost.fadeStartMillis = System.currentTimeMillis();
               activeGhost.riseOnFade = true;
               return;
            }
         }

         for (CrystalGhostRenderer.GhostState existingGhost : this.ghosts) {
            if (existingGhost.position.distanceToSqr(position) < 0.25) {
               return;
            }
         }

         this.addPlacement(position);
         CrystalGhostRenderer.GhostState newGhost = this.ghosts.getLast();
         newGhost.fadeStartMillis = System.currentTimeMillis();
         newGhost.riseOnFade = true;
      }
   }

   public CrystalGhostRenderer() {
      this.modelPipeline = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(PIPELINE_LOCATION)
         .withVertexShader(ResourceIdentifiers.core(VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(FRAGMENT_SHADER))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(true)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(SAMPLER_DECLARATION)
         .build();
      this.glowPass = new CrystalGlowPass();
      this.renderState = new EndCrystalRenderState();
      this.ghosts = new ArrayList<>();
   }

   public void addPlacement(Vec3 position) {
      if (position != null) {
         for (CrystalGhostRenderer.GhostState ghost : this.ghosts) {
            if (ghost.fadeStartMillis == 0L && ghost.position.distanceToSqr(position) < 0.25) {
               return;
            }
         }

         if (this.ghosts.size() >= 32) {
            this.ghosts.removeFirst();
         }

         this.ghosts.add(new CrystalGhostRenderer.GhostState(position));
      }
   }

   public void clear() {
      this.ghosts.clear();
      this.lastFrameMillis = 0L;
   }

   public boolean containsPosition(double x, double y, double z) {
      return this.ghosts
         .stream()
         .anyMatch(ghost -> Math.abs(x - ghost.position.x) < 0.3 && Math.abs(z - ghost.position.z) < 0.3 && Math.abs(y - ghost.position.y) < 0.5);
   }

   private void ensureMaskTarget(int width, int height) {
      width = Math.max(1, width);
      height = Math.max(1, height);
      if (this.maskTarget == null) {
         this.maskTarget = new TextureTarget(MASK_TARGET_NAME, width, height, true, GpuFormat.RGBA8_UNORM);
      } else if (this.maskTarget.width != width || this.maskTarget.height != height) {
         this.maskTarget.resize(width, height);
      }
   }

   private void drawModel(
      CommandEncoder encoder,
      RenderTarget target,
      RenderPipeline pipeline,
      GpuBuffer vertices,
      GpuBuffer indices,
      IndexType indexType,
      int indexCount,
      AbstractTexture texture
   ) {
      RenderPass pass = encoder.createRenderPass(
         () -> PASS_NAME, target.getColorTextureView(), Optional.empty(), target.getDepthTextureView(), OptionalDouble.empty()
      );

      try {
         RenderSystem.bindDefaultUniforms(pass);
         pass.setPipeline(pipeline);
         pass.bindTexture(SAMPLER_BINDING, texture.getTextureView(), texture.getSampler());
         pass.setVertexBuffer(0, vertices.slice());
         pass.setIndexBuffer(indices, indexType);
         pass.drawIndexed(indexCount, 1, 0, 0, 0);
      } catch (Throwable var13) {
         if (pass != null) {
            try {
               pass.close();
            } catch (Throwable var12) {
               var13.addSuppressed(var12);
            }
         }

         throw var13;
      }

      if (pass != null) {
         pass.close();
      }
   }

   private EndCrystalModel getModel(Minecraft minecraft) {
      if (this.model == null) {
         this.model = new EndCrystalModel(minecraft.getEntityModels().bakeLayer(ModelLayers.END_CRYSTAL));
      }

      return this.model;
   }

   private static final class GhostState {
      private final Vec3 position;
      private final long createdMillis = System.currentTimeMillis();
      private long fadeStartMillis;
      private boolean observedCrystal;
      private boolean riseOnFade;

      private GhostState(Vec3 position) {
         this.position = position;
      }
   }
}
