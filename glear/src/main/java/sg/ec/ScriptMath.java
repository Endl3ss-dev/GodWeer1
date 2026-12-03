package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;

public class ScriptMath {
   @ScriptMemberName("PI")
   public double PI = (float) Math.PI;
   private static final double FLOAT_PI = (float) Math.PI;

   @ScriptMemberName("rotateZ")
   public void rotateZ(PoseStack matrices, double degrees) {
      matrices.mulPose(Axis.ZP.rotationDegrees((float)degrees));
   }

   @ScriptMemberName("pop")
   public void pop(PoseStack matrices) {
      matrices.popPose();
   }

   @ScriptMemberName("moveZ")
   public void moveZ(PoseStack matrices, double offset) {
      matrices.translate(0.0, 0.0, offset);
   }

   @ScriptMemberName
   public double в6(double value) {
      return Math.ceil(value);
   }

   @ScriptMemberName("clamp")
   public double clamp(double value, double minimum, double maximum) {
      return Math.clamp(value, minimum, maximum);
   }

   @ScriptMemberName("rotateY")
   public void rotateY(PoseStack matrices, double degrees) {
      matrices.mulPose(Axis.YP.rotationDegrees((float)degrees));
   }

   @ScriptMemberName("moveX")
   public void moveX(PoseStack matrices, double offset) {
      matrices.translate(offset, 0.0, 0.0);
   }

   @ScriptMemberName("pow")
   public double pow(double base, double exponent) {
      return Math.pow(base, exponent);
   }

   @ScriptMemberName("rotateY")
   public void rotateY(PoseStack matrices, double degrees, double pivotX, double pivotY, double pivotZ) {
      matrices.rotateAround(Axis.YP.rotationDegrees((float)degrees), (float)pivotX, (float)pivotY, (float)pivotZ);
   }

   @ScriptMemberName("lerp")
   public double lerp(double progress, double start, double end) {
      return Mth.lerp(progress, start, end);
   }

   @ScriptMemberName
   public double вв(double value) {
      return Math.floor(value);
   }

   @ScriptMemberName("push")
   public void push(PoseStack matrices) {
      matrices.pushPose();
   }

   @ScriptMemberName("translate")
   public void translate(PoseStack matrices, double x, double y, double z) {
      matrices.translate(x, y, z);
   }

   @ScriptMemberName("moveY")
   public void moveY(PoseStack matrices, double offset) {
      matrices.translate(0.0, offset, 0.0);
   }

   @ScriptMemberName("rotateX")
   public void rotateX(PoseStack matrices, double degrees, double pivotX, double pivotY, double pivotZ) {
      matrices.rotateAround(Axis.XP.rotationDegrees((float)degrees), (float)pivotX, (float)pivotY, (float)pivotZ);
   }

   @ScriptMemberName("cos")
   public double cos(double value) {
      return Math.cos(value);
   }

   @ScriptMemberName("rotateZ")
   public void rotateZ(PoseStack matrices, double degrees, double pivotX, double pivotY, double pivotZ) {
      matrices.rotateAround(Axis.ZP.rotationDegrees((float)degrees), (float)pivotX, (float)pivotY, (float)pivotZ);
   }

   @ScriptMemberName("abs")
   public double abs(double value) {
      return Math.abs(value);
   }

   @ScriptMemberName("shear")
   public void shear(PoseStack matrices, double x, double y, double z) {
      Matrix4f var8 = new Matrix4f(1.0F, (float)x, (float)x, 0.0F, (float)y, 1.0F, (float)y, 0.0F, (float)z, (float)z, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F);
      matrices.last().pose().mul(var8);
   }

   @ScriptMemberName("sin")
   public double sin(double value) {
      return Math.sin(value);
   }

   @ScriptMemberName("scale")
   public void scale(PoseStack matrices, double x, double y, double z) {
      matrices.scale((float)x, (float)y, (float)z);
   }

   @ScriptMemberName
   public double вб(double value) {
      return (double)Math.round(value);
   }

   @ScriptMemberName("rotateX")
   public void rotateX(PoseStack matrices, double degrees) {
      matrices.mulPose(Axis.XP.rotationDegrees((float)degrees));
   }
}
