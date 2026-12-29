package baritone.utils;


import baritone.Baritone;
import baritone.api.BaritoneAPI;
import baritone.api.command.IBaritoneChatControl;
import baritone.api.pathing.goals.GoalBlock;
import baritone.api.utils.BetterBlockPos;
import baritone.api.utils.Helper;
import sg.ec.compat.BufferBuilder;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.Collections;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import sg.ec.compat.MouseButtonEvent;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class GuiClick extends Screen implements Helper {
   private Matrix4f projectionViewMatrix;
   private BlockPos clickStart;
   private BlockPos currentMouseOver;

   private Vec3 toWorld(double var1, double var3, double var5) {
      if (this.projectionViewMatrix == null) {
         return null;
      } else {
         var1 /= (double)mc.getWindow().getWidth();
         var3 /= (double)mc.getWindow().getHeight();
         var1 = var1 * 2.0 - 1.0;
         var3 = var3 * 2.0 - 1.0;
         Vector4f var7 = new Vector4f((float)var1, (float)var3, (float)var5, 1.0F);
         this.projectionViewMatrix.transform(var7);
         if (var7.w() == 0.0F) {
            return null;
         } else {
            var7.mul(1.0F / var7.w());
            return new Vec3((double)var7.x(), (double)var7.y(), (double)var7.z());
         }
      }
   }

   @Override
   public boolean mouseReleased(double mouseX, double mouseY, int button) {
      return this.mouseReleasedOriginalCompat(new sg.ec.compat.MouseButtonEvent(mouseX, mouseY, new sg.ec.compat.MouseButtonInfo(button, 0), 0, 0));
   }

   public boolean mouseReleasedOriginalCompat(MouseButtonEvent var1) {
      if (this.currentMouseOver != null) {
         if (var1.button() == 0) {
            if (this.clickStart != null && !this.clickStart.equals(this.currentMouseOver)) {
               BaritoneAPI.getProvider().getPrimaryBaritone().getSelectionManager().removeAllSelections();
               BaritoneAPI.getProvider()
                  .getPrimaryBaritone()
                  .getSelectionManager()
                  .addSelection(BetterBlockPos.from(this.clickStart), BetterBlockPos.from(this.currentMouseOver));
               MutableComponent var2 = Component.literal("Selection made! For usage: " + Baritone.settings().prefix.value + "help sel");
               var2.setStyle(
                  var2.getStyle().withColor(ChatFormatting.WHITE).withClickEvent(new net.minecraft.network.chat.ClickEvent(net.minecraft.network.chat.ClickEvent.Action.RUN_COMMAND, IBaritoneChatControl.FORCE_COMMAND_PREFIX + "help sel"))
               );
               Helper.HELPER.logDirect(var2);
               this.clickStart = null;
            } else {
               BaritoneAPI.getProvider().getPrimaryBaritone().getCustomGoalProcess().setGoalAndPath(new GoalBlock(this.currentMouseOver));
            }
         } else if (var1.button() == 1) {
            BaritoneAPI.getProvider().getPrimaryBaritone().getCustomGoalProcess().setGoalAndPath(new GoalBlock(this.currentMouseOver.above()));
         }
      }

      this.clickStart = null;
      return super.mouseReleased(var1.x(), var1.y(), var1.button());
   }

   public boolean isPauseScreen() {
      return false;
   }

   public void onRender(PoseStack var1, Matrix4f var2) {
      this.projectionViewMatrix = new Matrix4f(var2);
      this.projectionViewMatrix.mul(var1.last().pose());
      this.projectionViewMatrix.invert();
      if (this.currentMouseOver != null) {
         Entity var3 = mc.getCameraEntity();
         PathRenderer.drawManySelectionBoxes(var1, var3, Collections.singletonList(this.currentMouseOver), Color.CYAN);
         if (this.clickStart != null && !this.clickStart.equals(this.currentMouseOver)) {
            BufferBuilder sx = IRenderer.startLines(Color.RED);
            BetterBlockPos sxx = new BetterBlockPos(this.currentMouseOver);
            BetterBlockPos sxxx = new BetterBlockPos(this.clickStart);
            IRenderer.emitAABB(
               sx,
               var1,
               new AABB(
                  (double)Math.min(sxx.x, sxxx.x),
                  (double)Math.min(sxx.y, sxxx.y),
                  (double)Math.min(sxx.z, sxxx.z),
                  (double)(Math.max(sxx.x, sxxx.x) + 1),
                  (double)(Math.max(sxx.y, sxxx.y) + 1),
                  (double)(Math.max(sxx.z, sxxx.z) + 1)
               ),
               Baritone.settings().pathRenderLineWidthPixels.value
            );
            IRenderer.endLines(sx, true);
         }
      }
   }

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      return this.mouseClickedOriginalCompat(new sg.ec.compat.MouseButtonEvent(mouseX, mouseY, new sg.ec.compat.MouseButtonInfo(button, 0), 1, 0), false);
   }

   public boolean mouseClickedOriginalCompat(MouseButtonEvent var1, boolean var2) {
      this.clickStart = this.currentMouseOver;
      return super.mouseClicked(var1.x(), var1.y(), var1.button());
   }

   public void render(GuiGraphics var1, int var2, int var3, float var4) {
      double var5 = mc.mouseHandler.xpos();
      double sx = mc.mouseHandler.ypos();
      sx = (double)mc.getWindow().getScreenHeight() - sx;
      sx *= (double)mc.getWindow().getHeight() / (double)mc.getWindow().getScreenHeight();
      var5 *= (double)mc.getWindow().getWidth() / (double)mc.getWindow().getScreenWidth();
      Vec3 sxx = this.toWorld(var5, sx, 1.0);
      Vec3 sxxx = this.toWorld(var5, sx, 0.0);
      if (sxx != null && sxxx != null) {
         Vec3 sxxxx = new Vec3(PathRenderer.posX(), PathRenderer.posY(), PathRenderer.posZ());
         LocalPlayer sxxxxx = BaritoneAPI.getProvider().getPrimaryBaritone().getPlayerContext().player();
         HitResult sxxxxxx = sxxxxx.level().clip(new ClipContext(sxx.add(sxxxx), sxxx.add(sxxxx), Block.OUTLINE, Fluid.NONE, sxxxxx));
         if (sxxxxxx != null && sxxxxxx.getType() == Type.BLOCK) {
            this.currentMouseOver = ((BlockHitResult)sxxxxxx).getBlockPos();
         }
      }
   }

   public GuiClick() {
      super(Component.literal("CLICK"));
   }

   public void extractBackground(GuiGraphics var1, int var2, int var3, float var4) {
   }
}
