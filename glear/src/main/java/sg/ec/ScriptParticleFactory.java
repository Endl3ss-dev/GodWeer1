package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import org.luaj.vm2.LuaFunction;
import org.luaj.vm2.LuaValue;

public class ScriptParticleFactory {
   private static final String KEYFRAME_ANIMATION = new String("KEYFRAME");

   @ScriptMemberName("addParticle")
   public void addParticle(
      ArrayList<ScriptParticle> particles,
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
      ResourceLocation texture,
      String metadata,
      InteractionHand hand,
      String animation,
      String renderMode,
      double lifetime,
      double opacity
   ) {
      renderMode = renderMode.intern();
      animation = animation.intern();
      metadata = metadata.intern();
      particles.add(
         new ScriptParticle(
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
            metadata,
            hand,
            animation,
            renderMode,
            lifetime,
            opacity
         )
      );
   }

   @ScriptMemberName("addParticle")
   public void addParticle(
      ArrayList<ScriptParticle> particles,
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
      ResourceLocation texture,
      List<ResourceLocation> textures,
      String metadata,
      InteractionHand hand,
      String animation,
      String renderMode,
      double lifetime,
      double opacity,
      LuaValue callback
   ) {
      renderMode = renderMode.intern();
      animation = animation.intern();
      metadata = metadata.intern();
      LuaParticleCallback consumer = null;
      if (callback.isfunction()) {
         consumer = new LuaParticleCallback((LuaFunction)callback);
      }

      if (particles.stream().noneMatch(var1x -> var1x.Е8 == KEYFRAME_ANIMATION && var1x.field_417__InteractionHand_mvgtrk == hand)) {
         particles.add(
            new ScriptParticle(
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
               consumer
            )
         );
      }
   }

   @ScriptMemberName("addParticle")
   public void addParticle(
      ArrayList<ScriptParticle> particles,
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
      ResourceLocation texture,
      String metadata,
      InteractionHand hand,
      String animation,
      String renderMode,
      double lifetime,
      double opacity,
      LuaValue callback
   ) {
      renderMode = renderMode.intern();
      animation = animation.intern();
      metadata = metadata.intern();
      LuaParticleCallback consumer = null;
      if (callback.isfunction()) {
         consumer = new LuaParticleCallback((LuaFunction)callback);
      }

      particles.add(
         new ScriptParticle(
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
            metadata,
            hand,
            animation,
            renderMode,
            lifetime,
            opacity,
            consumer
         )
      );
   }

   @ScriptMemberName("addParticle")
   public void addParticle(
      ArrayList<ScriptParticle> particles,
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
      ResourceLocation texture,
      String metadata,
      InteractionHand hand,
      String animation,
      String renderMode,
      double lifetime,
      double opacity,
      LuaValue callback,
      PoseStack matrices
   ) {
      renderMode = renderMode.intern();
      animation = animation.intern();
      metadata = metadata.intern();
      LuaParticleCallback consumer = null;
      if (callback.isfunction()) {
         consumer = new LuaParticleCallback((LuaFunction)callback);
      }

      particles.add(
         new ScriptParticle(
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
            metadata,
            hand,
            animation,
            renderMode,
            lifetime,
            opacity,
            consumer,
            matrices
         )
      );
   }
}
