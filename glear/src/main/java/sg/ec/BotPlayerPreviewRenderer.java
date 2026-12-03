package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.authlib.GameProfile;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.PlayerSkin;
import org.joml.Quaternionf;
import org.joml.Vector3f;
public final class BotPlayerPreviewRenderer {
   private final Map<String, RemotePlayer> playersByNickname = new HashMap<>();
   private ClientLevel level;
   private int nextEntityId = Integer.MIN_VALUE;
   private static final int INITIAL_ENTITY_ID = Integer.MIN_VALUE;
   private static final int RESET_ENTITY_ID = Integer.MIN_VALUE;
   private static final int PREVIEW_LIGHT = 15728880;
   private static final float BODY_ROTATION_DEGREES = 180.0F;
   private static final float WIDTH_SCALE_FACTOR = 0.65F;
   private static final float HEIGHT_SCALE_FACTOR = 0.46F;
   private static final double YAW_DEGREES = -15.0;
   private static final float UPRIGHT_ROLL_RADIANS = (float) Math.PI;
   private static final float VERTICAL_CENTER_OFFSET = 0.025F;
   private static final float PREVIEW_HEALTH = 20.0F;

   void retainPlayers(List<BotSessionManager.SavedBot> bots) {
      this.refreshWorld();
      HashSet nicknames = new HashSet();

      for (BotSessionManager.SavedBot bot : bots) {
         nicknames.add(bot.nickname().toLowerCase(Locale.ROOT));
      }

      this.playersByNickname.keySet().removeIf(nickname -> !nicknames.contains(nickname));
   }

   void clear() {
      this.playersByNickname.clear();
      this.level = null;
      this.nextEntityId = Integer.MIN_VALUE;
   }

   private void refreshWorld() {
      ClientLevel currentLevel = Minecraft.getInstance().level;
      if (this.level != currentLevel) {
         this.clear();
         this.level = currentLevel;
      }
   }

   private RemotePlayer createPlayer(final String var1) {
      UUID uuid = UUID.nameUUIDFromBytes(("OfflinePlayer:" + var1).getBytes(StandardCharsets.UTF_8));
      RemotePlayer player = new RemotePlayer(this.level, new GameProfile(uuid, var1)) {
         {
            Objects.requireNonNull(BotPlayerPreviewRenderer.this);
         }

         public PlayerSkin getSkin() {
            return BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().method_41a__PlayerSkin_xxhz81(var1);
         }
      };

      while (this.level.getEntity(this.nextEntityId) != null) {
         this.nextEntityId++;
      }

      player.setId(this.nextEntityId++);
      player.setHealth(20.0F);
      return player;
   }

   void render(GuiGraphicsExtractor graphics, String nickname, float x, float y, float width, float height, float clipTop, float clipBottom) {
      this.refreshWorld();
      Minecraft minecraft = Minecraft.getInstance();
      if (this.level != null
         && graphics != null
         && !minecraft.getWindow().isIconified()
         && Float.isFinite(x)
         && Float.isFinite(y)
         && Float.isFinite(width)
         && Float.isFinite(height)
         && !(width <= 0.0F)
         && !(height <= 0.0F)
         && !(clipBottom <= clipTop)
         && !(y + height <= clipTop)
         && !(y >= clipBottom)) {
         String cacheKey = nickname.toLowerCase(Locale.ROOT);
         RemotePlayer player = this.playersByNickname.computeIfAbsent(cacheKey, var2x -> this.createPlayer(nickname));
         GuiPreviewViewport viewport = GuiPreviewViewport.of(x, y, width, height);
         GuiPreviewViewport clippedViewport = GuiPreviewViewport.of(x, Math.max(y, clipTop), width, Math.min(y + height, clipBottom) - Math.max(y, clipTop));
         int clipX1 = Math.max(viewport.x1(), clippedViewport.x1());
         int clipY1 = Math.max(viewport.y1(), clippedViewport.y1());
         int clipX2 = Math.min(viewport.x2(), clippedViewport.x2());
         int clipY2 = Math.min(viewport.y2(), clippedViewport.y2());
         if (clipX2 > clipX1 && clipY2 > clipY1 && Float.isFinite(viewport.scaleY()) && !(viewport.scaleY() <= 0.0F)) {
            EntityRenderState renderState = minecraft.getEntityRenderDispatcher().extractEntity(player, 1.0F);
            renderState.lightCoords = 15728880;
            renderState.shadowPieces.clear();
            renderState.outlineColor = 0;
            renderState.nameTag = null;
            renderState.scoreText = null;
            renderState.isInvisible = false;
            renderState.displayFireAnimation = false;
            if (renderState instanceof AvatarRenderState avatarState) {
               avatarState.showHat = true;
               avatarState.showJacket = true;
               avatarState.showLeftPants = true;
               avatarState.showRightPants = true;
               avatarState.showLeftSleeve = true;
               avatarState.showRightSleeve = true;
               avatarState.showCape = false;
            }

            if (renderState instanceof LivingEntityRenderState livingState) {
               livingState.isInvisibleToPlayer = false;
               livingState.bodyRot = 180.0F;
               livingState.yRot = 0.0F;
               livingState.xRot = 0.0F;
               livingState.pose = Pose.STANDING;
               livingState.walkAnimationPos = 0.0F;
               livingState.walkAnimationSpeed = 0.0F;
               livingState.deathTime = 0.0F;
               if (livingState.scale > 0.0F) {
                  livingState.boundingBoxWidth = livingState.boundingBoxWidth / livingState.scale;
                  livingState.boundingBoxHeight = livingState.boundingBoxHeight / livingState.scale;
               }

               livingState.scale = 1.0F;
            }

            float scale = Math.max(1.0F, Math.min(width * 0.65F, height * 0.46F) * viewport.scaleY());
            Quaternionf yaw = new Quaternionf().rotateY((float)Math.toRadians(-15.0));
            Quaternionf rotation = new Quaternionf().rotateZ((float) Math.PI).mul(yaw);
            Vector3f translation = new Vector3f(0.0F, renderState.boundingBoxHeight / 2.0F + 0.025F, 0.0F);
            graphics.enableScissor(clipX1, clipY1, clipX2, clipY2);

            try {
               graphics.entity(renderState, scale, translation, rotation, yaw, viewport.x1(), viewport.y1(), viewport.x2(), viewport.y2());
            } finally {
               graphics.disableScissor();
            }
         }
      }
   }
}
