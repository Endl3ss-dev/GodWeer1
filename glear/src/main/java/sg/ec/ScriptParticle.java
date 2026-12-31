package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class ScriptParticle {
   private int lastUpdateTick = 0;
   private Consumer<ScriptParticle> updateCallback = null;
   public String Е8;
   public String Ею;
   public boolean ЕО = false;
   private boolean appearing = true;
   private final String renderMode;
   private double ЕА = 0.0;
   private double Ег = 0.0;
   private double remainingLife = 0.0;
   public double ЕЭ;
   public double ЕЙ;
   public double ЕФ;
   public double ЕЮ;
   public double Еъ;
   public double ЕЛ;
   private double opacity = 255.0;
   private double scale = 0.0;
   public double ЕЧ = 1.0;
   public double Ев;
   public double Еж;
   public double Ещ;
   public double Е7;
   public double Еl;
   public double Ео;
   private boolean gravity;
   public InteractionHand field_417__InteractionHand_mvgtrk;
   private double elapsedLife = 0.0;
   private Identifier texture;
   private List<Identifier> textures = new ArrayList<>();
   public PoseStack field_417__PoseStack_o5inhz = null;
   Iterator<Identifier> textureIterator;
   private static final double DEFAULT_OPACITY = 255.0;
   private static final float TIME_SCALE = 30.0F;
   private static final float LIFE_DECREMENT = 0.1F;
   private static final double MAX_LIFE = 9999.0;
   private static final float ELAPSED_INCREMENT = 0.1F;
   private static final double VELOCITY_RETENTION = 0.9;
   private static final double GRAVITY_ACCELERATION = 0.01;
   private static final String SCALE_ANIMATION = new String("SCALE");
   private static final double SCALE_FADE_SPEED = 0.03;
   private static final double SCALE_APPEAR_SPEED = 0.07;
   private static final String OPACITY_ANIMATION = new String("OPACITY");
   private static final float OPACITY_FADE_SPEED = 10.0F;
   private static final double FULL_OPACITY = 255.0;
   private static final String SPAWN_ANIMATION = new String("SPAWN");
   private static final String KEYFRAME_ANIMATION = new String("KEYFRAME");
   private static final String ADDITIVE_RENDER_MODE = new String("ADDITIVE");
   private static final String FULL_BRIGHT_RENDER_MODE = new String("CUTOUT_L");
   private static final double QUAD_HALF_SIZE = 0.25;

   public void Я(PoseStack matrices, SubmitNodeCollector collector, int light, AbstractClientPlayer player, float partialTick) {
      if (!this.ЕО) {
         matrices.pushPose();
         matrices.translate(this.ЕЭ, this.ЕЙ, this.ЕФ);
         matrices.scale((float)this.scale, (float)this.scale, (float)this.scale);
         RenderType renderType = ADDITIVE_RENDER_MODE.equals(this.renderMode)
            ? AdditiveParticleRenderTypes.get(this.texture)
            : RenderTypes.breezeWind(this.texture, 0.0F, 0.0F);
         Matrix4f pose = matrices.last().pose();
         Vector3f translation = new Vector3f();
         Vector3f scaleVector = new Vector3f();
         Quaternionf rotation = new Quaternionf();
         pose.getTranslation(translation);
         pose.getUnnormalizedRotation(rotation);
         pose.getScale(scaleVector);
         pose.identity().translate(translation).scale(scaleVector).rotate(Minecraft.getInstance().gameRenderer.mainCamera().rotation());
         pose.rotate(new Quaternionf().rotateX((float)Math.toRadians(this.Ев)));
         pose.rotate(new Quaternionf().rotateY((float)Math.toRadians(this.Еж)));
         pose.rotate(new Quaternionf().rotateZ((float)Math.toRadians(this.Ещ)));
         Matrix3f normalMatrix = matrices.last().normal();
         if (Objects.equals(this.renderMode, FULL_BRIGHT_RENDER_MODE)) {
            light = LightCoordsUtil.pack(15, 15);
         }

         double halfSize = 0.25;
         Vector3f normal = new Vector3f(0.0F, 0.0F, 1.0F);
         normal.mul(normalMatrix);
         int lightCoords = light;
         collector.submitCustomGeometry(
            matrices,
            renderType,
            (var5x, var6x) -> {
               int var7x = Math.clamp((long)((int)this.opacity), 0, 255);
               var6x.addVertex(var5x, (float)halfSize, (float)halfSize, 0.0F)
                  .setColor(255, 255, 255, var7x)
                  .setUv(1.0F, 0.0F)
                  .setOverlay(OverlayTexture.NO_OVERLAY)
                  .setLight(lightCoords)
                  .setNormal(normal.x, normal.y, normal.z);
               var6x.addVertex(var5x, (float)(-halfSize), (float)halfSize, 0.0F)
                  .setColor(255, 255, 255, var7x)
                  .setUv(0.0F, 0.0F)
                  .setOverlay(OverlayTexture.NO_OVERLAY)
                  .setLight(lightCoords)
                  .setNormal(normal.x, normal.y, normal.z);
               var6x.addVertex(var5x, (float)(-halfSize), (float)(-halfSize), 0.0F)
                  .setColor(255, 255, 255, var7x)
                  .setUv(0.0F, 1.0F)
                  .setOverlay(OverlayTexture.NO_OVERLAY)
                  .setLight(lightCoords)
                  .setNormal(normal.x, normal.y, normal.z);
               var6x.addVertex(var5x, (float)halfSize, (float)(-halfSize), 0.0F)
                  .setColor(255, 255, 255, var7x)
                  .setUv(1.0F, 1.0F)
                  .setOverlay(OverlayTexture.NO_OVERLAY)
                  .setLight(lightCoords)
                  .setNormal(normal.x, normal.y, normal.z);
            }
         );
         matrices.popPose();
      }
   }

   public ScriptParticle(
      boolean gravity,
      double x,
      double y,
      double z,
      double velocityX,
      double velocityY,
      double velocityZ,
      double rotationX,
      double rotationY,
      double rotationZ,
      double angularVelocityX,
      double angularVelocityY,
      double angularVelocityZ,
      double targetScale,
      Identifier texture,
      String metadata,
      InteractionHand hand,
      String animation,
      String renderMode,
      double lifetime,
      double opacity,
      Consumer<ScriptParticle> callback
   ) {
      this(
         gravity,
         x,
         y,
         z,
         velocityX,
         velocityY,
         velocityZ,
         rotationX,
         rotationY,
         rotationZ,
         angularVelocityX,
         angularVelocityY,
         angularVelocityZ,
         targetScale,
         texture,
         new ArrayList<>(),
         metadata,
         hand,
         animation,
         renderMode,
         lifetime,
         opacity,
         callback,
         null
      );
   }

   public ScriptParticle(
      boolean gravity,
      double x,
      double y,
      double z,
      double velocityX,
      double velocityY,
      double velocityZ,
      double rotationX,
      double rotationY,
      double rotationZ,
      double angularVelocityX,
      double angularVelocityY,
      double angularVelocityZ,
      double targetScale,
      Identifier texture,
      String metadata,
      InteractionHand hand,
      String animation,
      String renderMode,
      double lifetime,
      double opacity
   ) {
      this(
         gravity,
         x,
         y,
         z,
         velocityX,
         velocityY,
         velocityZ,
         rotationX,
         rotationY,
         rotationZ,
         angularVelocityX,
         angularVelocityY,
         angularVelocityZ,
         targetScale,
         texture,
         new ArrayList<>(),
         metadata,
         hand,
         animation,
         renderMode,
         lifetime,
         opacity,
         null,
         null
      );
   }

   public ScriptParticle(
      boolean gravity,
      double x,
      double y,
      double z,
      double velocityX,
      double velocityY,
      double velocityZ,
      double rotationX,
      double rotationY,
      double rotationZ,
      double angularVelocityX,
      double angularVelocityY,
      double angularVelocityZ,
      double targetScale,
      Identifier texture,
      String metadata,
      InteractionHand hand,
      String animation,
      String renderMode,
      double lifetime,
      double opacity,
      Consumer<ScriptParticle> callback,
      PoseStack matrices
   ) {
      this(
         gravity,
         x,
         y,
         z,
         velocityX,
         velocityY,
         velocityZ,
         rotationX,
         rotationY,
         rotationZ,
         angularVelocityX,
         angularVelocityY,
         angularVelocityZ,
         targetScale,
         texture,
         new ArrayList<>(),
         metadata,
         hand,
         animation,
         renderMode,
         lifetime,
         opacity,
         callback,
         matrices
      );
   }

   public ScriptParticle(
      boolean gravity,
      double x,
      double y,
      double z,
      double velocityX,
      double velocityY,
      double velocityZ,
      double rotationX,
      double rotationY,
      double rotationZ,
      double angularVelocityX,
      double angularVelocityY,
      double angularVelocityZ,
      double targetScale,
      Identifier texture,
      List<Identifier> textures,
      String metadata,
      InteractionHand hand,
      String animation,
      String renderMode,
      double lifetime,
      double opacity,
      Consumer<ScriptParticle> callback
   ) {
      this(
         gravity,
         x,
         y,
         z,
         velocityX,
         velocityY,
         velocityZ,
         rotationX,
         rotationY,
         rotationZ,
         angularVelocityX,
         angularVelocityY,
         angularVelocityZ,
         targetScale,
         texture,
         textures,
         metadata,
         hand,
         animation,
         renderMode,
         lifetime,
         opacity,
         callback,
         null
      );
   }

   private ScriptParticle(
      boolean gravity,
      double x,
      double y,
      double z,
      double velocityX,
      double velocityY,
      double velocityZ,
      double rotationX,
      double rotationY,
      double rotationZ,
      double angularVelocityX,
      double angularVelocityY,
      double angularVelocityZ,
      double targetScale,
      Identifier texture,
      List<Identifier> textures,
      String metadata,
      InteractionHand hand,
      String animation,
      String renderMode,
      double lifetime,
      double opacity,
      Consumer<ScriptParticle> callback,
      PoseStack matrices
   ) {
      this.remainingLife = lifetime;
      this.gravity = gravity;
      this.Е8 = animation;
      this.renderMode = renderMode;
      this.Ею = metadata;
      this.field_417__InteractionHand_mvgtrk = hand;
      this.updateCallback = callback;
      this.ЕЭ = x;
      this.ЕЙ = y;
      this.ЕФ = z;
      this.opacity = opacity;
      this.ЕЮ = velocityX;
      this.Еъ = velocityY;
      this.ЕЛ = velocityZ;
      this.Ев = rotationX;
      this.Еж = rotationY;
      this.Ещ = rotationZ;
      this.Е7 = angularVelocityX;
      this.Еl = angularVelocityY;
      this.Ео = angularVelocityZ;
      this.ЕЧ = targetScale;
      this.texture = texture;
      this.textures = textures;
      this.textureIterator = textures.iterator();
      this.field_417__PoseStack_o5inhz = matrices;
   }

   public void ь弟() {
      if (!this.ЕО) {
         float step = HoldMyItemsClient.deltaTime * 30.0F;
         this.remainingLife -= (double)(0.1F * step);
         this.remainingLife = Math.clamp(this.remainingLife, 0.0, 9999.0);
         this.elapsedLife += (double)(0.1F * step);
         this.ЕЭ = this.ЕЭ + this.ЕЮ * (double)step;
         this.ЕЙ = this.ЕЙ + this.Еъ * (double)step;
         this.ЕФ = this.ЕФ + this.ЕЛ * (double)step;
         double damping = Math.pow(0.9, (double)step);
         this.ЕЮ *= damping;
         this.Еъ *= damping;
         this.ЕЛ *= damping;
         LocalPlayer player = Minecraft.getInstance().player;
         double yaw = (double)player.getYRot();
         double yawRadians = Math.toRadians(yaw);
         double forwardX = -Math.sin(yawRadians);
         double forwardZ = Math.cos(yawRadians);
         Vec3 movement = player.getDeltaMovement();
         double forwardMovement = movement.x * forwardX + movement.z * forwardZ;
         double lateralMovement = player.getDeltaMovement().normalize().x * forwardZ - movement.z * forwardX;
         if (this.gravity) {
            this.Еъ -= 0.01 * (double)step;
         }

         this.Ев = this.Ев + this.Е7 * (double)step;
         this.Еж = this.Еж + this.Еl * (double)step;
         this.Ещ = this.Ещ + this.Ео * (double)step;
         if (!this.textures.isEmpty()
            && this.textureIterator.hasNext()
            && Minecraft.getInstance().player.tickCount % 4 == 0
            && player.tickCount != this.lastUpdateTick) {
            this.texture = this.textureIterator.next();
         }

         if (this.Е8 == SCALE_ANIMATION) {
            if (!this.appearing && this.remainingLife == 0.0) {
               this.scale -= 0.03 * (double)step;
               if (this.scale <= 0.0) {
                  this.ЕО = true;
               }
            } else {
               this.scale += 0.07 * (double)step;
               if (this.scale >= this.ЕЧ) {
                  this.scale = this.ЕЧ;
                  this.appearing = false;
               }
            }
         } else if (this.Е8 == OPACITY_ANIMATION) {
            if (!this.appearing && this.remainingLife == 0.0) {
               this.opacity -= (double)(10.0F * step);
               if (this.opacity <= 0.0) {
                  this.ЕО = true;
                  this.opacity = 0.0;
               }
            } else {
               this.scale = this.ЕЧ;
               this.appearing = false;
               this.opacity = 255.0;
            }
         } else if (this.Е8 == SPAWN_ANIMATION) {
            if (!this.appearing && this.remainingLife == 0.0) {
               this.ЕО = true;
            } else {
               this.scale = this.ЕЧ;
               this.appearing = false;
            }
         } else if (this.Е8 == KEYFRAME_ANIMATION) {
            if (!this.appearing && !this.textureIterator.hasNext()) {
               this.ЕО = true;
            } else {
               this.scale = this.ЕЧ;
               this.appearing = false;
            }
         }

         if (this.updateCallback != null) {
            this.updateCallback.accept(this);
         }

         this.lastUpdateTick = player.tickCount;
      }
   }
}
