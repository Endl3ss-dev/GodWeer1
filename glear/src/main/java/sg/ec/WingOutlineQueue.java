package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.ARGB;

public final class WingOutlineQueue {
   private static final List<WingOutlineQueue.Entry> entries = new ArrayList<>();
   private static final int FULL_BRIGHT = 15728880;
   private static final float RED_SCALE = 255.0F;
   private static final float GREEN_SCALE = 255.0F;
   private static final float BLUE_SCALE = 255.0F;
   private static final float ALPHA_SCALE = 255.0F;

   private WingOutlineQueue() {
   }

   public static void enqueue(Pose pose, WingType type, WingAnimator animator, float partialTick, int outlineColor) {
      if (outlineColor != 0) {
         entries.add(new WingOutlineQueue.Entry(pose.copy(), type, animator, partialTick, outlineColor));
      }
   }

   public static void clear() {
      entries.clear();
   }

   public static void submit(SubmitNodeCollector collector) {
      if (!entries.isEmpty() && collector != null) {
         PoseStack poseStack = new PoseStack();

         for (WingOutlineQueue.Entry entry : entries) {
            poseStack.last().set(entry.matricesEntry);
            collector.submitCustomGeometry(
               poseStack,
               RenderTypes.outline(entry.type.getTexture()),
               (var1x, var2) -> {
                  PoseStack geometryPose = new PoseStack();
                  geometryPose.last().set(var1x);
                  entry.type
                     .getModel()
                     .render(
                        entry.animator,
                        entry.tickDelta,
                        geometryPose,
                        var2,
                        15728880,
                        OverlayTexture.NO_OVERLAY,
                        (float)ARGB.red(entry.outlineColor) / 255.0F,
                        (float)ARGB.green(entry.outlineColor) / 255.0F,
                        (float)ARGB.blue(entry.outlineColor) / 255.0F,
                        (float)ARGB.alpha(entry.outlineColor) / 255.0F
                     );
               }
            );
         }

         entries.clear();
      }
   }

   private static record Entry(Pose matricesEntry, WingType type, WingAnimator animator, float tickDelta, int outlineColor) {
   }
}
