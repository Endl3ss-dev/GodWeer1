package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector4f;

public final class ScreenProjection implements CustomGuiRenderSupport, MinecraftAccess {
   private static final String UTILITY_CONSTRUCTOR_MESSAGE = new String("This is a utility class and cannot be instantiated");
   private static final Matrix4f viewRotationMatrix = new Matrix4f();
   private static boolean matricesReady;
   private static final float HORIZONTAL_PIXEL_FACTOR = 0.5F;
   private static final float VERTICAL_PIXEL_FACTOR = 0.5F;
   private static final float CLIP_ORIGIN = -1.0F;
   private static final float INVERSE_CLIP_ORIGIN = -1.0F;
   private static final float BEHIND_CAMERA_THRESHOLD = -0.15F;
   private static final float BEHIND_CAMERA_PLANE = -0.15F;
   private static final Matrix4f projectionMatrix = new Matrix4f();

   public static Vector2f guiToPixels(double guiX, double guiY) {
      return new Vector2f((float)(guiX * (double)MC.getWindow().getGuiScale()), (float)(guiY * (double)MC.getWindow().getGuiScale()));
   }

   public static Vector2f projectNormalized(Vec3 position, boolean cullOffscreen) {
      Vector2f pixels = projectToScreen(position, cullOffscreen);
      if (pixels == null) {
         return null;
      } else {
         int width = Math.max(MC.getWindow().getScreenWidth(), 1);
         int height = Math.max(MC.getWindow().getScreenHeight(), 1);
         return new Vector2f(pixels.x / (float)width, 1.0F - pixels.y / (float)height);
      }
   }

   public static void setMatrices(Matrix4f viewRotation, Matrix4f projection) {
      if (viewRotation != null && projection != null) {
         viewRotationMatrix.set(viewRotation);
         projectionMatrix.set(projection);
         matricesReady = true;
      } else {
         matricesReady = false;
      }
   }

   public static Matrix4f getProjectionMatrixCopy() {
      return matricesReady ? new Matrix4f(projectionMatrix) : null;
   }

   public static Vector2f projectToScreen(Vec3 position) {
      return projectToScreen(position, true);
   }

   public static Matrix4f getViewRotationMatrixCopy() {
      return matricesReady ? new Matrix4f(viewRotationMatrix) : null;
   }

   private ScreenProjection() {
      throw new UnsupportedOperationException(UTILITY_CONSTRUCTOR_MESSAGE);
   }

   public static void scaleAroundRect(float x, float y, float width, float height, float scale) {
      float clipWidth = 2.0F / (float)Minecraft.getInstance().getWindow().getScreenWidth() * width;
      float clipHeight = 2.0F / (float)Minecraft.getInstance().getWindow().getScreenHeight() * height;
      float clipX = -1.0F + x * 2.0F / (float)Minecraft.getInstance().getWindow().getScreenWidth();
      float clipY = 1.0F - y * 2.0F / (float)Minecraft.getInstance().getWindow().getScreenHeight() - clipHeight;
      float centerX = clipX + clipWidth / 2.0F;
      float centerY = clipY + clipHeight / 2.0F;
      GuiRenderContext.getMatrix().translate(centerX, centerY, 0.0F);
      GuiRenderContext.getMatrix().scale(scale, scale, 1.0F);
      GuiRenderContext.getMatrix().translate(-centerX, -centerY, 0.0F);
   }

   public static Vector2f projectToScreen(Vec3 position, boolean cullOffscreen) {
      try {
         if (matricesReady && MC.gameRenderer != null) {
            Vec3 cameraRelative = position.subtract(MC.gameRenderer.mainCamera().position());
            Vector4f clipPosition = new Vector4f((float)cameraRelative.x, (float)cameraRelative.y, (float)cameraRelative.z, 1.0F);
            clipPosition.mul(viewRotationMatrix);
            clipPosition.mul(projectionMatrix);
            if (clipPosition.w <= 0.0F) {
               if (cullOffscreen) {
                  return null;
               }

               Vector4f behindCamera = new Vector4f((float)cameraRelative.x, (float)cameraRelative.y, (float)cameraRelative.z, 1.0F);
               behindCamera.mul(viewRotationMatrix);
               if (behindCamera.z > -0.15F) {
                  behindCamera.z = -0.15F;
               }

               behindCamera.w = 1.0F;
               behindCamera.mul(projectionMatrix);
               if (behindCamera.w <= 0.0F) {
                  return null;
               }

               clipPosition = behindCamera;
            }

            float ndcX = clipPosition.x / clipPosition.w;
            float ndcY = clipPosition.y / clipPosition.w;
            if (cullOffscreen && (Math.abs(ndcX) > 1.0F || Math.abs(ndcY) > 1.0F)) {
               return null;
            } else {
               int width = MC.getWindow().getScreenWidth();
               int height = MC.getWindow().getScreenHeight();
               return new Vector2f((ndcX + 1.0F) / 2.0F * (float)width, (1.0F - ndcY) / 2.0F * (float)height);
            }
         } else {
            return null;
         }
      } catch (Exception var81) {
         return null;
      }
   }

   public static Vector2f transformPixelPosition(float x, float y) {
      float width = (float)MC.getWindow().getScreenWidth();
      float height = (float)MC.getWindow().getScreenHeight();
      Vector4f clipPosition = new Vector4f(x * 2.0F / width - 1.0F, 1.0F - y * 2.0F / height, 0.0F, 1.0F);
      GuiRenderContext.getMatrix().transform(clipPosition);
      return new Vector2f((clipPosition.x + 1.0F) * width * 0.5F, (1.0F - clipPosition.y) * height * 0.5F);
   }

   public static boolean containsPoint(double pointX, double pointY, double x, double y, double width, double height) {
      return pointX >= x && pointX <= x + width && pointY >= y && pointY <= y + height;
   }

   public static void unscaleAroundRect(float x, float y, float width, float height, float scale) {
      float clipWidth = 2.0F / (float)Minecraft.getInstance().getWindow().getScreenWidth() * width;
      float clipHeight = 2.0F / (float)Minecraft.getInstance().getWindow().getScreenHeight() * height;
      float clipX = -1.0F + x * 2.0F / (float)Minecraft.getInstance().getWindow().getScreenWidth();
      float clipY = 1.0F - y * 2.0F / (float)Minecraft.getInstance().getWindow().getScreenHeight() - clipHeight;
      float centerX = clipX + clipWidth / 2.0F;
      float centerY = clipY + clipHeight / 2.0F;
      GuiRenderContext.getMatrix().translate(centerX, centerY, 0.0F);
      GuiRenderContext.getMatrix().scale(1.0F / scale, 1.0F / scale, 1.0F);
      GuiRenderContext.getMatrix().translate(-centerX, -centerY, 0.0F);
   }
}
