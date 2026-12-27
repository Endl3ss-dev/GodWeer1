package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.platform.Window;
import java.util.ArrayList;
import java.util.Objects;
import java.util.UUID;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.ItemEntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import offline.safety.LocalIdentity;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.lwjgl.glfw.GLFW;

public final class EntityEspEditorPanel implements MinecraftAccess {
   private static final float лЮ = 0.0F;
   private static final float лъ = 0.0F;
   private static final float лЛ = 0.0F;
   private static final float лO = 0.0F;
   private static final float лТ = 0.0F;
   private static final float лЧ = 0.0F;
   private static final float лв = 0.0F;
   private static final float лж = 0.0F;
   private static final float лщ = 0.0F;
   private static final float л7 = 0.0F;
   private static final float лl = 0.0F;
   private static final float ло = 0.0F;
   private static final float лЪ = 0.0F;
   private final GuiViewportContext context;
   private final TimedAnimation transitionAnimation = new TimedAnimation(1.0F, 5.5F, DoubleEasings.SINE_IN_OUT);
   private final TimedAnimation playerMenuAnimation = new TimedAnimation(0.0F, 10.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation scrollAnimation = new TimedAnimation(0.0F, 14.0F, DoubleEasings.CUBIC_OUT);
   private final ArrayList<SettingsWidget<? extends Setting<?>>> widgets = new ArrayList<>();
   private EntityESPModule module;
   private EntityEspCategorySettings widgetSettings;
   private EntityEspEditorPanel.EntityTab selectedTab = EntityEspEditorPanel.EntityTab.PLAYERS;
   private EntityEspEditorPanel.PlayerTab selectedPlayerTab = EntityEspEditorPanel.PlayerTab.SELF;
   private final TimedAnimation[] playerTabAnimations = createPlayerTabAnimations();
   private EntityEspEditorPanel.EntityTab previousTab;
   private RemotePlayer previewPlayer;
   private Zombie previewZombie;
   private Villager previewVillager;
   private ItemEntity previewItem;
   private int transitionDirection = 1;
   private boolean playerMenuPinned;
   private boolean draggingPreview;
   private float previewYaw;
   private float lastDragMouseX;
   private long lastRotationTime;
   private long previewStartTime;
   private float scroll;
   private float targetScroll;
   private float maxScroll;
   private float settingsX;
   private float settingsY;
   private float settingsWidth;
   private float settingsHeight;
   private boolean widgetMouseHeld;
   private boolean opened;
   private static final float ЩкУ = 5.5F;
   private static final float Щкб = 10.0F;
   private static final float ЩкС = 14.0F;
   private static final float Щкд = 10.0F;
   private static final float ЩкИ = 170.0F;
   private static final float Щк9 = 20.0F;
   private static final float Щкк = 170.0F;
   private static final float Щк3 = 0.46F;
   private static final float Щк衣 = 256.0F;
   private static final float ЩкХ = 324.0F;
   private static final float Щк1 = 324.0F;
   private static final float Щкн = 10.0F;
   private static final float Щк_ = 28.0F;
   private static final float Щк0 = 44.0F;
   private static final float Щку = 4.0F;
   private static final float ЩкI = 70.0F;
   private static final float Щкы = 3.0F;
   private static final float Щкш = 0.5F;
   private static final float Щкц = 0.5F;
   private static final float Щ3Е = 8.0F;
   private static final float Щ3З = 8.0F;
   private static final float Щ3Н = 24.0F;
   private static final float Щ3Щ = 250.0F;
   private static final float Щ3а = 90.0F;
   private static final float Щ3с = 300.0F;
   private static final float Щ3х = 0.5F;
   private static final float Щ3必 = 0.5F;
   private static final float Щ3П = 20.0F;
   private static final float Щ3ф = 40.0F;
   private static final float Щ3л = 60.0F;
   private static final float Щ3Д = 8.0F;
   private static final float Щ3Ш = 24.0F;
   private static final float Щ3Р = 8.0F;
   private static final float Щ3з = 16.0F;
   private static final float Щ3р = 0.22F;
   private static final float Щ3Г = 0.38F;
   private static final float Щ3т = 0.65F;
   private static final float Щ3А = 0.8F;
   private static final float Щ3г = 24.0F;
   private static final float Щ3Ж = 0.5F;
   private static final float Щ3Э = 0.5F;
   private static final float Щ3Й = 255.0F;
   private static final float Щ3Ф = 1.0E-4F;
   private static final float Щ3Ю = 0.5F;
   private static final float Щ3ъ = 42.0F;
   private static final float Щ3Л = 16.0F;
   private static final float Щ3O = 20.0F;
   private static final float Щ3Т = 12.0F;
   private static final float Щ3Ч = 60.0F;
   private static final float Щ3в = 24.0F;
   private static final float Щ3ж = 16.0F;
   private static final float Щ3щ = 18.0F;
   private static final float Щ37 = 32.0F;
   private static final float Щ3l = 250.0F;
   private static final float Щ3о = 100.0F;
   private static final float Щ3Ъ = 300.0F;
   private static final float Щ3й = 0.029999971F;
   private static final float Щ3Я = 0.97F;
   private static final float Щ3Ц = 0.029999971F;
   private static final float Щ34 = 48.0F;
   private static final float Щ3я = 48.0F;
   private static final float Щ35 = 12.0F;
   private static final float Щ3э = 8.0F;
   private static final float Щ32 = 34.0F;
   private static final float Щ36 = 48.0F;
   private static final String Щ38 = new String("EntityESP");
   private static final float Щ3ю = 12.0F;
   private static final float Щ3м = 12.0F;
   private static final String Щ3ь = new String("Подсвечивает выбранные сущности");
   private static final float Щ3и = 12.0F;
   private static final float Щ3е = 35.5F;
   private static final float Щ3М = 8.0F;
   private static final double Щ3ч = 32.0;
   private static final float Щ3п = 32.0F;
   private static final float Щ3Ы = 10.0F;
   private static final float Щ3诶 = 5.0F;
   private static final float Щ3Б = 10.0F;
   private static final float Щ3西 = 3.0F;
   private static final float Щ3К = 32.0F;
   private static final double Щ3弟 = 29.0;
   private static final float Щ3О = 0.01F;
   private static final float Щ3В = 1.4F;
   private static final float Щ3Ь = 3.2F;
   private static final float Щ3У = 3.2F;
   private static final float Щ3б = 0.5F;
   private static final float Щ3С = 0.5F;
   private static final float Щ3д = 2.2F;
   private static final float Щ3И = -1.0F;
   private static final float Щ39 = 0.5F;
   private static final float Щ3к = 0.5F;
   private static final float Щ33 = 0.5F;
   private static final float Щ3衣 = 0.001F;
   private static final float Щ3Х = 3.0F;
   private static final float Щ31 = 44.0F;
   private static final float Щ3н = -4.0F;
   private static final float Щ3_ = 3.0F;
   private static final double Щ30 = 25.0;
   private static final float Щ3у = 25.0F;
   private static final float Щ3I = 5.0F;
   private static final float Щ3ы = 11.0F;
   private static final float Щ3ш = 7.0F;
   private static final float Щ3ц = 12.0F;
   private static final float Щ衣Е = 76.0F;
   private static final float Щ衣З = 120.0F;
   private static final float Щ衣Н = 24.0F;
   private static final float Щ衣Щ = 40.0F;
   private static final float Щ衣а = 88.0F;
   private static final String Щ衣с = new String("Настройки: ");
   private static final float Щ衣х = 22.0F;
   private static final float Щ衣必 = 18.0F;
   private static final float Щ衣П = 22.0F;
   private static final float Щ衣ф = 0.2F;
   private static final float Щ衣л = 0.001F;
   private static final float Щ衣Д = 5.0F;
   private static final float Щ衣Ш = 0.001F;
   private static final float Щ衣Р = 18.0F;
   private static final float Щ衣з = 125.0F;
   private static final float Щ衣р = 150.0F;
   private static final float Щ衣Г = (float) Math.PI;
   private static final int Щ衣т = 15728880;
   private static final float Щ衣А = 180.0F;
   private static final float Щ衣г = -0.0F;
   private static final float Щ衣Ж = 0.05F;
   private static final float Щ衣Э = 20.0F;
   private static final int Щ衣Й = -2147483647;
   private static final float Щ衣Ф = 0.01F;
   private static final float Щ衣Ю = 3.0F;
   private static final float Щ衣ъ = 44.0F;
   private static final float Щ衣Л = -4.0F;
   private static final float Щ衣O = 3.0F;
   private static final double Щ衣Т = 25.0;
   private static final float Щ衣Ч = 8.0F;
   private static final double Щ衣в = 32.0;
   private static final float Щ衣ж = 26.0F;
   private static final float Щ衣щ = 1.0E9F;
   private static final float Щ衣7 = 0.05F;
   private static final float Щ衣l = 0.8F;
   private static final float Щ衣о = -10.0F;
   private static final float Щ衣Ъ = 0.01F;
   private static final float Щ衣й = 70.0F;
   private static final float Щ衣Я = 70.0F;
   private static final float Щ衣Ц = 162.0F;
   private static final float Щ衣4 = 18.0F;
   private static final float Щ衣я = 125.0F;
   private static final float Щ衣5 = 150.0F;
   private static final double Щ衣э = 250.0;
   private static final double Щ衣2 = 300.0;
   private static final float Щ衣6 = 5.0E7F;
   private static final float Щ衣8 = 360.0F;
   private static final float Щ衣ю = 180.0F;
   private static final float Щ衣м = 360.0F;
   private static final float Щ衣ь = -180.0F;
   private static final float Щ衣и = 360.0F;
   private static final float Щ衣е = 10.0F;
   private static final int Щ衣М = 16777215;
   private static final int Щ衣ч = 16777215;
   private static final int Щ衣п = 16777215;

   private void extractEntity(
      GuiGraphicsExtractor graphics, Entity entity, EntityEspCategorySettings settings, int left, int top, int right, int bottom, int size, float alpha
   ) {
      Quaternionf rotation = new Quaternionf().rotateZ((float) Math.PI + (float)Math.toRadians(0.0));
      Quaternionf yawRotation = new Quaternionf().rotateY((float)Math.toRadians((double)this.previewYaw));
      rotation.mul(yawRotation);
      EntityRenderDispatcher dispatcher = MC.getEntityRenderDispatcher();
      EntityRenderState state = dispatcher.extractEntity(entity, 1.0F);
      state.lightCoords = 15728880;
      state.shadowPieces.clear();
      state.outlineColor = 0;
      if (state instanceof ItemEntityRenderState itemState && entity instanceof ItemEntity itemEntity && isPreviewItem(itemEntity)) {
         itemState.ageInTicks = this.getPreviewAge();
      }

      if (state instanceof LivingEntityRenderState livingState) {
         livingState.isInvisible = false;
         livingState.isInvisibleToPlayer = false;
         livingState.bodyRot = 180.0F;
         livingState.yRot = -0.0F;
         livingState.xRot = 0.0F;
         livingState.pose = Pose.STANDING;
         if (livingState.scale != 0.0F) {
            livingState.boundingBoxWidth = livingState.boundingBoxWidth / livingState.scale;
            livingState.boundingBoxHeight = livingState.boundingBoxHeight / livingState.scale;
         }

         livingState.scale = 1.0F;
      }

      if (settings.getEnabled().getValue()) {
         EntityPreviewEffects.register(state, alpha, this.module.getEffectsRenderer(), settings);
      } else {
         EntityPreviewEffects.register(state, alpha);
      }

      Vector3f translation = new Vector3f(0.0F, state.boundingBoxHeight / 2.0F + 0.05F, 0.0F);
      graphics.entity(state, (float)size, translation, rotation, yawRotation, left, top, right, bottom);
   }

   private void renderHeader(float guiX, float guiY, float guiWidth) {
      GuiRenderContext.pushScissor(this.getPanelX() + 12.0F, this.getPanelY() + 8.0F, this.getPanelWidth() - this.getPreviewWidth() - 34.0F, 48.0F);

      try {
         GuiRenderContext.drawText(SdfFonts.medium(), Щ38, this.getPanelX() + 12.0F, this.getPanelY() + 12.0F, 15, ThemeEditor.Я(ThemeColorRole.TEXT));
         GuiRenderContext.drawText(
            SdfFonts.medium(), Localization.translate(Щ3ь), this.getPanelX() + 12.0F, this.getPanelY() + 35.5F, 13, ThemeEditor.Я(ThemeColorRole.SUR_TEXT)
         );
      } finally {
         GuiRenderContext.popScissor();
      }
   }

   private void createPreviewEntities() {
      final PlayerSkin var1 = MC.player.getSkin();
      this.previewPlayer = new RemotePlayer(MC.level, new GameProfile(UUID.randomUUID(), LocalIdentity.model().getName())) {
         {
            Objects.requireNonNull(EntityEspEditorPanel.this);
         }

         public PlayerSkin getSkin() {
            return var1;
         }
      };
      this.previewPlayer.setHealth(20.0F);
      this.previewPlayer.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.NETHERITE_SWORD));
      this.previewPlayer.setItemSlot(EquipmentSlot.OFFHAND, new ItemStack(Items.TOTEM_OF_UNDYING));
      this.previewPlayer.setItemSlot(EquipmentSlot.HEAD, new ItemStack(Items.NETHERITE_HELMET));
      this.previewPlayer.setItemSlot(EquipmentSlot.CHEST, new ItemStack(Items.NETHERITE_CHESTPLATE));
      this.previewPlayer.setItemSlot(EquipmentSlot.LEGS, new ItemStack(Items.NETHERITE_LEGGINGS));
      this.previewPlayer.setItemSlot(EquipmentSlot.FEET, new ItemStack(Items.NETHERITE_BOOTS));
      this.previewZombie = new Zombie(EntityTypes.ZOMBIE, MC.level);
      this.previewVillager = new Villager(EntityTypes.VILLAGER, MC.level);
      this.previewItem = new EntityEspEditorPanel.PreviewItemEntity(MC.level, new ItemStack(Items.ENDER_PEARL, 16));
      this.previewItem.setNoGravity(true);
      this.previewItem.setNeverPickUp();
      int nextEntityId = -2147483647;

      for (Entity entity : new Entity[]{this.previewPlayer, this.previewZombie, this.previewVillager, this.previewItem}) {
         while (MC.level.getEntity(nextEntityId) != null) {
            nextEntityId++;
         }

         entity.setId(nextEntityId++);
      }
   }

   private static int multiplyAlpha(int color, float alpha) {
      int alphaByte = color >>> 24;
      if (alphaByte == 0 && (color & 16777215) != 0) {
         alphaByte = 255;
      }

      int scaledAlpha = Math.round((float)alphaByte * Math.clamp(alpha, 0.0F, 1.0F));
      return scaledAlpha << 24 | color & 16777215;
   }

   private float getPanelHeight() {
      return this.isDocked() ? this.context.getModuleViewportHeight() : this.context.getGuiHeight();
   }

   private void renderWidgetOverlays(float mouseX, float mouseY, float delta) {
      for (SettingsWidget widget : this.widgets) {
         if (widget.getVisibilityAnimation().isVisible()) {
            widget.renderOverlay(mouseX, mouseY, delta);
         }
      }
   }

   private void releaseWidgets(float mouseX, float mouseY, int button) {
      for (SettingsWidget widget : this.widgets) {
         widget.mouseReleased(mouseX, mouseY, button);
      }
   }

   private static int getAlpha(int color) {
      int alpha = color >>> 24;
      return alpha == 0 && (color & 16777215) != 0 ? 255 : alpha;
   }

   public EntityEspEditorPanel(GuiViewportContext context) {
      this.context = context;
   }

   private float getPanelY() {
      return this.isDocked() ? this.context.getModuleViewportY() : this.context.getGuiY();
   }

   private void pollWidgetRelease(float mouseX, float mouseY) {
      if (this.widgetMouseHeld) {
         boolean leftButtonDown = GLFW.glfwGetMouseButton(MC.getWindow().handle(), 0) == 1;
         if (!leftButtonDown) {
            this.releaseWidgets(mouseX, mouseY, 0);
            this.widgetMouseHeld = false;
         }
      }
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
      if (!this.isOpen()) {
         return false;
      } else {
         for (SettingsWidget widget : this.widgets) {
            if (widget.mouseScrolled((float)mouseX, (float)mouseY, amount)) {
               return true;
            }
         }

         if (this.isSettingsHovered((float)mouseX, (float)mouseY) && !(this.maxScroll <= 0.0F)) {
            this.targetScroll = Math.clamp(this.targetScroll - (float)amount * 26.0F, 0.0F, this.maxScroll);
            return true;
         } else {
            return false;
         }
      }
   }

   public boolean keyReleased(int keyCode) {
      if (!this.isOpen()) {
         return false;
      } else {
         for (SettingsWidget widget : this.widgets) {
            widget.keyReleased(keyCode);
         }

         return true;
      }
   }

   private boolean isSettingsHovered(float mouseX, float mouseY) {
      return ScreenProjection.containsPoint(
         (double)mouseX, (double)mouseY, (double)this.settingsX, (double)this.settingsY, (double)this.settingsWidth, (double)this.settingsHeight
      );
   }

   private void drawLine(float x1, float y1, float x2, float y2, int color) {
      float centerX = (x1 + x2) * 0.5F;
      float centerY = (y1 + y2) * 0.5F;
      float thickness = 2.2F;
      float length = (float)Math.hypot((double)(x2 - x1), (double)(y2 - y1)) + thickness;
      float screenWidth = (float)MC.getWindow().getScreenWidth();
      float screenHeight = (float)MC.getWindow().getScreenHeight();
      float normalizedX = centerX * 2.0F / screenWidth - 1.0F;
      float normalizedY = 1.0F - centerY * 2.0F / screenHeight;
      Matrix4f matrix = GuiRenderContext.getMatrix();
      Matrix4f savedMatrix = new Matrix4f(matrix);

      try {
         matrix.translate(normalizedX, normalizedY, 0.0F)
            .scale(1.0F / screenWidth, -1.0F / screenHeight, 1.0F)
            .rotateZ((float)Math.atan2((double)(y2 - y1), (double)(x2 - x1)))
            .scale(screenWidth, -screenHeight, 1.0F)
            .translate(-normalizedX, -normalizedY, 0.0F);
         GuiRenderContext.drawRoundedRect(centerX - length * 0.5F, centerY - thickness * 0.5F, length, thickness, thickness * 0.5F, color);
      } finally {
         matrix.set(savedMatrix);
      }
   }

   private float getPreviewAge() {
      return this.previewStartTime == 0L ? 0.0F : (float)(System.nanoTime() - this.previewStartTime) / 5.0E7F;
   }

   private Entity getPreviewEntity(EntityEspEditorPanel.EntityTab tab) {
      return (Entity)(switch (tab) {
         case PLAYERS -> this.previewPlayer;
         case MOBS -> this.previewZombie;
         case VILLAGERS -> this.previewVillager;
         case ITEMS -> this.previewItem;
      });
   }

   private float getTabWidth() {
      return this.isDocked() ? (this.getPreviewWidth() - 44.0F) / 4.0F : 70.0F;
   }

   public void close() {
      this.closeWidgets();
      this.widgets.clear();
      this.widgetSettings = null;
      this.opened = false;
      this.module = null;
      this.previousTab = null;
      this.previewPlayer = null;
      this.previewZombie = null;
      this.previewVillager = null;
      this.previewItem = null;
      this.transitionAnimation.reset(1.0F);
      this.playerMenuAnimation.reset(0.0F);
      this.resetPlayerTabAnimations();
      this.playerMenuPinned = false;
      this.resetScroll();
      this.maxScroll = 0.0F;
      this.widgetMouseHeld = false;
      this.resetPreviewRotation();
      this.previewStartTime = 0L;
   }

   private void closeWidgets() {
      for (SettingsWidget widget : this.widgets) {
         widget.resetInteraction();
      }
   }

   private void resetPlayerTabAnimations() {
      for (int index = 0; index < this.playerTabAnimations.length; index++) {
         float selected = index == this.selectedPlayerTab.ordinal() ? 1.0F : 0.0F;
         this.playerTabAnimations[index].reset(selected);
      }
   }

   private float getPanelWidth() {
      return this.context.getGuiWidth() - (this.isDocked() ? this.context.getSidebarWidth() + 20.0F : 170.0F);
   }

   private EntityEspCategorySettings getSettingsFor(EntityEspEditorPanel.EntityTab tab) {
      if (this.module != null && tab != null) {
         return switch (tab) {
            case PLAYERS -> {
               switch (this.selectedPlayerTab) {
                  case SELF:
                     yield this.module.getSelfSettings();
                  case FRIENDS:
                     yield this.module.getFriendSettings();
                  case PLAYERS:
                     yield this.module.getPlayerSettings();
                  default:
                     throw new MatchException(null, null);
               }
            }
            case MOBS -> this.module.getMobSettings();
            case VILLAGERS -> this.module.getVillagerSettings();
            case ITEMS -> this.module.getItemSettings();
         };
      } else {
         return null;
      }
   }

   public void render(GuiGraphicsExtractor graphics, float mouseX, float mouseY, float delta) {
      if (this.isOpen()) {
         this.pollWidgetRelease(mouseX, mouseY);
         if (MC.level == null) {
            this.close();
         } else {
            float guiX = this.context.getGuiX();
            float guiY = this.context.getGuiY();
            float guiWidth = this.context.getGuiWidth();
            float guiHeight = this.context.getGuiHeight();
            this.updatePreviewRotation(mouseX);
            float x = this.getPanelX();
            float y = this.getPanelY();
            float width = this.getPanelWidth();
            float height = this.getPanelHeight();
            float settingsWidth = width - this.getPreviewWidth() - (float)(this.isDocked() ? 10 : 0);
            float radius = this.isDocked() ? WindowThemePalette.negativeRadius(16.0F) : 20.0F;
            int outlineColor = this.isDocked() ? WindowThemePalette.getOutlineColor() : ThemeEditor.Я(ThemeColorRole.OUTLINE);
            if (this.isDocked()) {
               GuiRenderContext.pushScissor(x, y, width, height);
            }

            try {
               if (this.isDocked()) {
                  GuiRenderContext.drawRoundedRect(x, y, settingsWidth, height, radius, WindowThemePalette.getTranslucentBackground());
                  GuiRenderContext.drawRoundedRect(
                     x + width - this.getPreviewWidth(), y, this.getPreviewWidth(), height, radius, WindowThemePalette.getTranslucentBackground()
                  );
               }

               GuiRenderContext.drawRoundedRect(x + 12.0F, y + 60.0F, settingsWidth - 24.0F, 1.0F, 0.0F, outlineColor);
               GuiRenderContext.drawOutline(x, y, this.isDocked() ? settingsWidth : width, height, 1.0F, radius, outlineColor);
               GuiRenderContext.drawOutline(
                  x + width - this.getPreviewWidth(), y, this.getPreviewWidth(), height, 1.0F, this.isDocked() ? radius : 16.0F, outlineColor
               );
               this.renderHeader(guiX, guiY, guiWidth);
               this.renderTabs(guiX, guiY, guiWidth, mouseX, mouseY);
               this.renderSettings(guiX, guiY, guiWidth, guiHeight, mouseX, mouseY, delta);
               float previewX = x + width - this.getPreviewWidth() / 2.0F;
               float previewY = y + height / 2.0F + 18.0F;
               float previewScale = this.isDocked() ? Math.min(1.0F, Math.min((this.getPreviewWidth() - 32.0F) / 250.0F, (height - 100.0F) / 300.0F)) : 1.0F;
               if (this.previousTab != null) {
                  this.transitionAnimation.update(1.0F);
                  float progress = Math.clamp(this.transitionAnimation.getValue(), 0.0F, 1.0F);
                  float oldAlpha = 1.0F - progress;
                  float oldScale = 1.0F - 0.029999971F * progress;
                  float newScale = 0.97F + 0.029999971F * progress;
                  float oldOffsetX = (float)(-this.transitionDirection) * 48.0F * progress;
                  float newOffsetX = (float)this.transitionDirection * 48.0F * (1.0F - progress);
                  if (!this.transitionAnimation.isFinished()) {
                     this.renderTabPreview(graphics, this.previousTab, previewX + oldOffsetX, previewY, oldScale * previewScale, oldAlpha);
                     this.renderTabPreview(graphics, this.selectedTab, previewX + newOffsetX, previewY, newScale * previewScale, progress);
                  } else {
                     this.previousTab = null;
                     this.transitionAnimation.reset(1.0F);
                     this.renderTabPreview(graphics, this.selectedTab, previewX, previewY, previewScale, 1.0F);
                  }
               } else {
                  this.renderTabPreview(graphics, this.selectedTab, previewX, previewY, previewScale, 1.0F);
               }

               this.renderPlayerTabs(guiX, guiY, guiWidth, mouseX, mouseY);
               this.renderWidgetOverlays(mouseX, mouseY, delta);
            } finally {
               if (this.isDocked()) {
                  GuiRenderContext.popScissor();
               }
            }
         }
      }
   }

   private void renderTabPreview(GuiGraphicsExtractor graphics, EntityEspEditorPanel.EntityTab tab, float centerX, float centerY, float scale, float alpha) {
      if (!(alpha <= 0.001F)) {
         Entity entity = this.getPreviewEntity(tab);
         EntityEspCategorySettings settings = this.getSettingsFor(tab);
         if (entity != null && settings != null) {
            this.renderEntity(graphics, entity, settings, centerX, centerY, tab.previewSize, scale, alpha);
            float adjustedY = centerY + (1.0F - scale) * (float)tab.previewSize;
            float labelY = adjustedY - (float)tab.previewSize * scale - 18.0F;
            if (settings.getEnabled().getValue()) {
               this.module.getLabelRenderer().renderPreview(entity, settings, centerX, labelY, alpha);
            }
         }
      }
   }

   public void renderEmbeddedPreview(GuiGraphicsExtractor graphics, float x, float y, float width, float height, float mouseX, float alpha) {
      this.renderEmbeddedPreview(graphics, x, y, width, height, mouseX, alpha, true);
   }

   public void open(EntityESPModule module) {
      if (module != null && MC.level != null && MC.player != null) {
         this.module = module;
         this.selectedTab = EntityEspEditorPanel.EntityTab.PLAYERS;
         this.previousTab = null;
         this.transitionAnimation.reset(1.0F);
         this.playerMenuAnimation.reset(0.0F);
         this.resetPlayerTabAnimations();
         this.playerMenuPinned = false;
         this.widgetSettings = null;
         this.resetScroll();
         this.maxScroll = 0.0F;
         this.widgetMouseHeld = false;
         this.resetPreviewRotation();
         this.previewStartTime = System.nanoTime();
         this.opened = true;
         this.createPreviewEntities();
      }
   }

   public void startPreviewDrag(float mouseX) {
      if (this.isOpen()) {
         this.draggingPreview = true;
         this.lastDragMouseX = mouseX;
         this.lastRotationTime = System.nanoTime();
      }
   }

   public void selectSettings(EntityEspCategorySettings settings) {
      if (this.isOpen() && settings != null) {
         if (settings == this.module.getMobSettings()) {
            this.selectTab(EntityEspEditorPanel.EntityTab.MOBS);
         } else if (settings == this.module.getVillagerSettings()) {
            this.selectTab(EntityEspEditorPanel.EntityTab.VILLAGERS);
         } else if (settings == this.module.getItemSettings()) {
            this.selectTab(EntityEspEditorPanel.EntityTab.ITEMS);
         } else {
            this.selectedPlayerTab = settings == this.module.getSelfSettings()
               ? EntityEspEditorPanel.PlayerTab.SELF
               : (settings == this.module.getFriendSettings() ? EntityEspEditorPanel.PlayerTab.FRIENDS : EntityEspEditorPanel.PlayerTab.PLAYERS);
            this.selectTab(EntityEspEditorPanel.EntityTab.PLAYERS);
         }
      }
   }

   private static int blendColor(int from, int to, float progress) {
      float amount = Math.clamp(progress, 0.0F, 1.0F);
      int fromAlpha = getAlpha(from);
      int toAlpha = getAlpha(to);
      int alpha = Math.round((float)fromAlpha + (float)(toAlpha - fromAlpha) * amount);
      int red = Math.round((float)(from >> 16 & 0xFF) + (float)((to >> 16 & 0xFF) - (from >> 16 & 0xFF)) * amount);
      int green = Math.round((float)(from >> 8 & 0xFF) + (float)((to >> 8 & 0xFF) - (from >> 8 & 0xFF)) * amount);
      int blue = Math.round((float)(from & 0xFF) + (float)((to & 0xFF) - (from & 0xFF)) * amount);
      return alpha << 24 | red << 16 | green << 8 | blue;
   }

   private void resetPreviewRotation() {
      this.draggingPreview = false;
      this.previewYaw = 0.0F;
      this.lastDragMouseX = 0.0F;
      this.lastRotationTime = 0L;
   }

   private void refreshWidgets() {
      EntityEspCategorySettings selectedSettings = this.getSelectedSettings();
      if (selectedSettings != this.widgetSettings) {
         this.closeWidgets();
         this.widgets.clear();
         this.widgetSettings = selectedSettings;
         this.resetScroll();
         this.maxScroll = 0.0F;
         if (selectedSettings != null) {
            for (Setting setting : selectedSettings.getSettings()) {
               if (setting instanceof BooleanSetting booleanSetting) {
                  this.widgets.add(new BooleanSettingWidget(booleanSetting));
               } else if (setting instanceof ColorSetting colorSetting) {
                  this.widgets.add(new ColorSettingWidget(colorSetting));
               } else if (setting instanceof SliderSetting sliderSetting) {
                  this.widgets.add(new SliderSettingWidget(sliderSetting));
               } else if (setting instanceof ModeSetting modeSetting) {
                  this.widgets.add(new ModeSettingWidget(modeSetting));
               }
            }
         }
      }
   }

   private static float wrapDegrees(float angle) {
      float wrapped = angle % 360.0F;
      if (wrapped >= 180.0F) {
         wrapped -= 360.0F;
      }

      if (wrapped < -180.0F) {
         wrapped += 360.0F;
      }

      return wrapped;
   }

   public void renderAnimatedPreview(GuiGraphicsExtractor graphics, float x, float y, float width, float height, float mouseX, float alpha) {
      if (this.isOpen() && MC.level != null) {
         if (GLFW.glfwGetMouseButton(MC.getWindow().handle(), 1) != 1) {
            this.draggingPreview = false;
         }

         this.updatePreviewRotation(mouseX);
         float scale = Math.min((width - 24.0F) / 250.0F, (height - 90.0F) / 300.0F);
         float centerX = x + width * 0.5F;
         float centerY = y + height * 0.5F + 20.0F;
         if (this.previousTab != null) {
            this.transitionAnimation.update(1.0F);
            float progress = Math.clamp(this.transitionAnimation.getValue(), 0.0F, 1.0F);
            this.renderTabPreview(
               graphics, this.previousTab, centerX - (float)(this.transitionDirection * 24) * progress, centerY, scale, (1.0F - progress) * alpha
            );
            this.renderTabPreview(
               graphics, this.selectedTab, centerX + (float)(this.transitionDirection * 24) * (1.0F - progress), centerY, scale, progress * alpha
            );
            if (this.transitionAnimation.isFinished()) {
               this.previousTab = null;
            }
         } else {
            this.renderTabPreview(graphics, this.selectedTab, centerX, centerY, scale, alpha);
         }
      }
   }

   public boolean isOpen() {
      return this.opened && this.module != null;
   }

   private float getTabY() {
      return this.getPanelY() + 28.0F;
   }

   private void renderSettings(float guiX, float guiY, float guiWidth, float guiHeight, float mouseX, float mouseY, float delta) {
      this.refreshWidgets();
      if (this.widgetSettings != null) {
         float panelWidth = this.getPanelWidth() - this.getPreviewWidth() - (float)(this.isDocked() ? 10 : 0);
         float x = this.getPanelX() + 12.0F;
         float y = this.getPanelY() + 76.0F;
         float width = Math.max(120.0F, panelWidth - 24.0F);
         float height = Math.max(40.0F, this.getPanelHeight() - 88.0F);
         GuiRenderContext.drawText(
            SdfFonts.medium(),
            Localization.translate(Щ衣с) + Localization.translate(this.widgetSettings.getDisplayName()),
            x,
            y,
            13,
            ThemeEditor.Я(ThemeColorRole.TEXT)
         );
         this.settingsX = x;
         this.settingsY = y + 22.0F;
         this.settingsWidth = width;
         this.settingsHeight = Math.max(18.0F, height - 22.0F);
         this.targetScroll = Math.clamp(this.targetScroll, 0.0F, this.maxScroll);
         this.scrollAnimation.update(this.targetScroll);
         this.scroll = this.scrollAnimation.getValue();
         GuiRenderContext.pushScissor(this.settingsX, this.settingsY, this.settingsWidth + (float)(this.isDocked() ? 0 : 15), this.settingsHeight);
         float contentHeight = 0.0F;

         for (SettingsWidget widget : this.widgets) {
            widget.getVisibilityAnimation().configure(0.0F, 1.0F, 0.2F, FloatEasings.SINE_OUT, delta);
            float visibility = Math.clamp(widget.getVisibilityAnimation().getEasedValue(), 0.0F, 1.0F);
            if (!(visibility <= 0.001F)) {
               widget.setX(this.settingsX);
               widget.setY(this.settingsY + contentHeight - this.scroll);
               widget.setWidth(this.settingsWidth);
               if (widget.getY() + widget.getHeight() >= this.settingsY && widget.getY() <= this.settingsY + this.settingsHeight) {
                  float previousOpacity = GuiRenderContext.getOpacity();
                  GuiRenderContext.setOpacity(previousOpacity * visibility);
                  widget.render(mouseX, mouseY, delta);
                  GuiRenderContext.setOpacity(previousOpacity);
               }

               contentHeight += (widget.getHeight() + 5.0F) * visibility;
            }
         }

         GuiRenderContext.popScissor();
         this.maxScroll = Math.max(0.0F, contentHeight - this.settingsHeight);
         this.targetScroll = Math.clamp(this.targetScroll, 0.0F, this.maxScroll);
         if (this.maxScroll <= 0.0F) {
            this.resetScroll();
         } else if (this.scroll > this.maxScroll) {
            this.scroll = this.maxScroll;
            this.scrollAnimation.reset(this.maxScroll);
         }
      }
   }

   private float getPreviewWidth() {
      return this.isDocked() ? Math.clamp(this.getPanelWidth() * 0.46F, 256.0F, 324.0F) : 324.0F;
   }

   public boolean keyPressed(int keyCode) {
      if (!this.isOpen()) {
         return false;
      } else {
         for (SettingsWidget widget : this.widgets) {
            widget.keyPressed(keyCode);
         }

         if (keyCode == 256) {
            this.close();
            return true;
         } else {
            return true;
         }
      }
   }

   private void selectTab(EntityEspEditorPanel.EntityTab tab) {
      if (tab != this.selectedTab) {
         this.previousTab = this.selectedTab;
         this.transitionDirection = Integer.compare(tab.ordinal(), this.selectedTab.ordinal());
         if (this.transitionDirection == 0) {
            this.transitionDirection = 1;
         }

         this.selectedTab = tab;
         this.transitionAnimation.reset(0.0F);
      }
   }

   public boolean charTyped(String text, int codePoint, int modifiers) {
      if (!this.isOpen()) {
         return false;
      } else {
         for (SettingsWidget widget : this.widgets) {
            widget.charTyped(text, codePoint, modifiers);
         }

         return true;
      }
   }

   private void renderEntity(
      GuiGraphicsExtractor graphics, Entity entity, EntityEspCategorySettings settings, float centerX, float centerY, int size, float scale, float alpha
   ) {
      Window window = MC.getWindow();
      if (!window.isIconified() && window.getScreenWidth() > 0 && window.getScreenHeight() > 0) {
         float guiScale = (float)window.getGuiScale();
         if (Float.isFinite(guiScale) && !(guiScale <= 0.0F) && Float.isFinite(scale) && !(scale <= 0.0F)) {
            float halfWidth = 125.0F;
            float halfHeight = 150.0F;
            float adjustedY = centerY + (1.0F - scale) * (float)size;
            Vector2f screenTopLeft = ScreenProjection.transformPixelPosition(centerX - halfWidth, adjustedY - halfHeight);
            Vector2f screenBottomRight = ScreenProjection.transformPixelPosition(centerX + halfWidth, adjustedY + halfHeight);
            if (Float.isFinite(screenTopLeft.x)
               && Float.isFinite(screenTopLeft.y)
               && Float.isFinite(screenBottomRight.x)
               && Float.isFinite(screenBottomRight.y)) {
               float screenScale = (screenBottomRight.x - screenTopLeft.x) / (halfWidth * 2.0F);
               int left = Math.round(screenTopLeft.x / guiScale);
               int top = Math.round(screenTopLeft.y / guiScale);
               int right = Math.round(screenBottomRight.x / guiScale);
               int bottom = Math.round(screenBottomRight.y / guiScale);
               if (right > left && bottom > top) {
                  int pixelSize = Math.max(1, Math.round((float)size * scale * screenScale / guiScale));
                  this.extractEntity(graphics, entity, settings, left, top, right, bottom, pixelSize, alpha);
               }
            }
         }
      }
   }

   public EntityEspEditorPanel.PlayerTab getSelectedPlayerTab() {
      return this.selectedPlayerTab;
   }

   public boolean mouseReleased(double mouseX, double mouseY, int button) {
      this.releaseWidgets((float)mouseX, (float)mouseY, button);
      if (button == 0) {
         this.widgetMouseHeld = false;
      }

      if (!this.isOpen()) {
         return false;
      } else if (button == 1 && this.draggingPreview) {
         this.draggingPreview = false;
         this.lastRotationTime = System.nanoTime();
         return true;
      } else {
         return this.isSettingsHovered((float)mouseX, (float)mouseY);
      }
   }

   private static TimedAnimation[] createPlayerTabAnimations() {
      EntityEspEditorPanel.PlayerTab[] tabs = EntityEspEditorPanel.PlayerTab.values();
      TimedAnimation[] animations = new TimedAnimation[tabs.length];

      for (int index = 0; index < tabs.length; index++) {
         animations[index] = new TimedAnimation(index == EntityEspEditorPanel.PlayerTab.SELF.ordinal() ? 1.0F : 0.0F, 10.0F, DoubleEasings.CUBIC_OUT);
      }

      return animations;
   }

   private void drawDropdownArrow(float x, float y, float progress, int color) {
      float offset = 1.4F * (1.0F - 2.0F * progress);
      this.drawLine(x - 3.2F, y - offset, x, y + offset, color);
      this.drawLine(x, y + offset, x + 3.2F, y - offset, color);
   }

   private boolean clickWidgets(float mouseX, float mouseY, int button) {
      for (SettingsWidget widget : this.widgets) {
         if (widget instanceof ModeSettingWidget modeWidget && modeWidget.method_39_44f()) {
            modeWidget.handleOverlayClick(mouseX, mouseY, button);
            if (modeWidget.getVisibilityAnimation().isVisible()) {
               modeWidget.mouseClicked(mouseX, mouseY, button);
            }

            return true;
         }
      }

      boolean handled = false;

      for (SettingsWidget candidate : this.widgets) {
         if (candidate.handleOverlayClick(mouseX, mouseY, button)) {
            handled = true;
            break;
         }
      }

      if (!handled && !this.isSettingsHovered(mouseX, mouseY)) {
         return false;
      } else {
         for (SettingsWidget visibleWidget : this.widgets) {
            if (visibleWidget.getVisibilityAnimation().isVisible()) {
               visibleWidget.mouseClicked(mouseX, mouseY, button);
            }
         }

         return true;
      }
   }

   private float getPanelX() {
      return this.context.getGuiX() + (this.isDocked() ? this.context.getSidebarWidth() + 10.0F : 170.0F);
   }

   public void renderEmbeddedPreview(GuiGraphicsExtractor graphics, float x, float y, float width, float height, float mouseX, float alpha, boolean drawLabels) {
      if (this.isOpen() && MC.level != null && graphics != null && !(width < 40.0F) && !(height < 60.0F)) {
         this.updatePreviewRotation(mouseX);
         this.previousTab = null;
         Entity entity = this.getPreviewEntity(this.selectedTab);
         EntityEspCategorySettings settings = this.getSelectedSettings();
         if (entity != null && settings != null) {
            Window window = MC.getWindow();
            if (!window.isIconified() && window.getScreenWidth() > 0 && window.getScreenHeight() > 0) {
               float guiScale = (float)window.getGuiScale();
               if (Float.isFinite(guiScale) && !(guiScale <= 0.0F)) {
                  Vector2f screenTopLeft = ScreenProjection.transformPixelPosition(x + 8.0F, y + 24.0F);
                  Vector2f screenBottomRight = ScreenProjection.transformPixelPosition(x + width - 8.0F, y + height);
                  float screenScale = (screenBottomRight.x - screenTopLeft.x) / (width - 16.0F);
                  int left = Math.round(screenTopLeft.x / guiScale);
                  int top = Math.round(screenTopLeft.y / guiScale);
                  int right = Math.round(screenBottomRight.x / guiScale);
                  int bottom = Math.round(screenBottomRight.y / guiScale);
                  if (right > left && bottom > top && Float.isFinite(screenScale) && !(screenScale <= 0.0F)) {
                     float heightRatio = this.selectedTab == EntityEspEditorPanel.EntityTab.ITEMS ? 0.22F : 0.38F;
                     int pixelSize = Math.max(1, Math.round(Math.min(height * heightRatio, width * 0.65F) * 0.8F * screenScale / guiScale));
                     this.extractEntity(graphics, entity, settings, left, top, right, bottom, pixelSize, alpha);
                     if (drawLabels && settings.getEnabled().getValue()) {
                        float modelSize = (float)pixelSize * guiScale / screenScale;
                        float centerY = y + (height + 24.0F) * 0.5F;
                        float topY = centerY - entity.getBbHeight() * modelSize * 0.5F;
                        float currentOpacity = GuiRenderContext.getOpacity() / 255.0F;
                        float labelAlpha = currentOpacity > 1.0E-4F ? Math.clamp(alpha / currentOpacity, 0.0F, 1.0F) : 0.0F;
                        this.module.getLabelRenderer().renderPreview(entity, settings, x + width * 0.5F, topY - 42.0F, labelAlpha);
                     }
                  }
               }
            }
         }
      }
   }

   private EntityEspCategorySettings getSelectedSettings() {
      return this.getSettingsFor(this.selectedTab);
   }

   private boolean isDocked() {
      return this.context instanceof ModuleBrowserScreen;
   }

   private void resetScroll() {
      this.scroll = 0.0F;
      this.targetScroll = 0.0F;
      this.scrollAnimation.reset(0.0F);
   }

   private void renderPlayerTabs(float guiX, float guiY, float guiWidth, float mouseX, float mouseY) {
      float progress = Math.clamp(this.playerMenuAnimation.getValue(), 0.0F, 1.0F);
      if (!(progress <= 0.001F)) {
         EntityEspEditorPanel.PlayerTab[] tabs = EntityEspEditorPanel.PlayerTab.values();
         float tabsX = this.getTabsX();
         float menuWidth = (float)tabs.length * this.getTabWidth() + (float)(tabs.length - 1) * 3.0F;
         float menuX = this.getPlayerTabsX();
         float menuY = this.getTabY() + 44.0F;
         float offsetY = (1.0F - progress) * -4.0F;

         for (int index = 0; index < tabs.length; index++) {
            EntityEspEditorPanel.PlayerTab tab = tabs[index];
            float x = menuX + (float)index * (this.getTabWidth() + 3.0F);
            float y = menuY + offsetY;
            boolean hovered = ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)x, (double)y, (double)this.getTabWidth(), 25.0);
            boolean selected = this.selectedPlayerTab == tab;
            TimedAnimation animation = this.playerTabAnimations[index];
            animation.update(!selected && !hovered ? 0.0F : 1.0F);
            float selection = Math.clamp(animation.getValue(), 0.0F, 1.0F);
            int backgroundColor = blendColor(ThemeEditor.Я(ThemeColorRole.OUTLINE), ThemeEditor.Я(ThemeColorRole.MAIN), selection);
            int textColor = blendColor(ThemeEditor.Я(ThemeColorRole.SUR_TEXT), ThemeEditor.Я(ThemeColorRole.TEXT), selection);
            GuiRenderContext.drawRoundedRect(x, y, this.getTabWidth(), 25.0F, 5.0F, multiplyAlpha(backgroundColor, progress));
            String label = Localization.translate(tab.label);
            float textWidth = SdfFonts.medium().getRenderer().getWidth(label, 11.0F, 0.0F);
            GuiRenderContext.drawText(
               SdfFonts.medium(), label, x + this.getTabWidth() / 2.0F - textWidth / 2.0F, y + 7.0F, 11, multiplyAlpha(textColor, progress)
            );
         }
      }
   }

   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      if (!this.isOpen()) {
         return false;
      } else if (this.isDocked()
         && !ScreenProjection.containsPoint(
            (double)((float)mouseX),
            (double)((float)mouseY),
            (double)this.getPanelX(),
            (double)this.getPanelY(),
            (double)this.getPanelWidth(),
            (double)this.getPanelHeight()
         )) {
         return false;
      } else if (button == 1) {
         if (!this.isPreviewHovered((float)mouseX, (float)mouseY)) {
            return false;
         } else {
            this.draggingPreview = true;
            this.lastDragMouseX = (float)mouseX;
            this.lastRotationTime = System.nanoTime();
            return true;
         }
      } else if (button != 0) {
         return false;
      } else if (this.clickWidgets((float)mouseX, (float)mouseY, button)) {
         this.widgetMouseHeld = true;
         return true;
      } else {
         float guiX = this.context.getGuiX();
         float guiY = this.context.getGuiY();
         float guiWidth = this.context.getGuiWidth();
         float tabsX = this.getTabsX();
         float tabsY = this.getTabY();
         EntityEspEditorPanel.EntityTab[] tabs = EntityEspEditorPanel.EntityTab.values();
         float tabWidth = this.getTabWidth();
         if (this.playerMenuAnimation.getValue() > 0.01F) {
            float menuProgress = Math.clamp(this.playerMenuAnimation.getValue(), 0.0F, 1.0F);
            EntityEspEditorPanel.PlayerTab[] playerTabs = EntityEspEditorPanel.PlayerTab.values();
            float menuWidth = (float)playerTabs.length * tabWidth + (float)(playerTabs.length - 1) * 3.0F;
            float menuX = this.getPlayerTabsX();
            float menuY = tabsY + 44.0F;
            float offsetY = (1.0F - menuProgress) * -4.0F;
            float y = menuY + offsetY;

            for (int index = 0; index < playerTabs.length; index++) {
               float x = menuX + (float)index * (tabWidth + 3.0F);
               if (ScreenProjection.containsPoint((double)((float)mouseX), (double)((float)mouseY), (double)x, (double)y, (double)tabWidth, 25.0)) {
                  this.selectedPlayerTab = playerTabs[index];
                  this.playerMenuPinned = false;
                  this.selectTab(EntityEspEditorPanel.EntityTab.PLAYERS);
                  return true;
               }
            }
         }

         for (int tabIndex = 0; tabIndex < tabs.length; tabIndex++) {
            float tabX = tabsX + (float)tabIndex * (tabWidth + 8.0F);
            if (ScreenProjection.containsPoint((double)((float)mouseX), (double)((float)mouseY), (double)tabX, (double)tabsY, (double)tabWidth, 32.0)) {
               EntityEspEditorPanel.EntityTab tab = tabs[tabIndex];
               if (tab == EntityEspEditorPanel.EntityTab.PLAYERS && this.selectedTab == EntityEspEditorPanel.EntityTab.PLAYERS) {
                  this.playerMenuPinned = !this.playerMenuPinned;
                  return true;
               }

               this.playerMenuPinned = false;
               this.selectTab(tab);
               if (tab == EntityEspEditorPanel.EntityTab.PLAYERS) {
                  this.playerMenuAnimation.reset(0.0F);
               }

               return true;
            }
         }

         return true;
      }
   }

   private boolean isPreviewHovered(float mouseX, float mouseY) {
      if (this.isDocked()) {
         return ScreenProjection.containsPoint(
            (double)mouseX,
            (double)mouseY,
            (double)(this.getPanelX() + this.getPanelWidth() - this.getPreviewWidth()),
            (double)(this.getPanelY() + 70.0F),
            (double)this.getPreviewWidth(),
            (double)(this.getPanelHeight() - 70.0F)
         );
      } else {
         float guiX = this.context.getGuiX();
         float guiY = this.context.getGuiY();
         float guiWidth = this.context.getGuiWidth();
         float guiHeight = this.context.getGuiHeight();
         float centerX = guiX + guiWidth - 162.0F;
         float centerY = guiY + guiHeight / 2.0F + 18.0F;
         return ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)(centerX - 125.0F), (double)(centerY - 150.0F), 250.0, 300.0);
      }
   }

   private void updatePreviewRotation(float mouseX) {
      long now = System.nanoTime();
      float deltaSeconds = this.lastRotationTime == 0L ? 0.0F : Math.min((float)(now - this.lastRotationTime) / 1.0E9F, 0.05F);
      this.lastRotationTime = now;
      if (this.draggingPreview) {
         boolean rightButtonDown = GLFW.glfwGetMouseButton(MC.getWindow().handle(), 1) == 1;
         if (!rightButtonDown) {
            this.draggingPreview = false;
         } else {
            float deltaX = mouseX - this.lastDragMouseX;
            this.previewYaw = wrapDegrees(this.previewYaw + deltaX * 0.8F);
         }

         this.lastDragMouseX = mouseX;
      }

      if (!this.draggingPreview && deltaSeconds > 0.0F) {
         float returnProgress = 1.0F - (float)Math.exp((double)(-10.0F * deltaSeconds));
         this.previewYaw = this.previewYaw + (0.0F - this.previewYaw) * returnProgress;
         if (Math.abs(this.previewYaw) < 0.01F) {
            this.previewYaw = 0.0F;
         }
      }
   }

   public static boolean isPreviewItem(ItemEntity entity) {
      return entity instanceof EntityEspEditorPanel.PreviewItemEntity;
   }

   private float getPlayerTabsX() {
      float menuWidth = (float)EntityEspEditorPanel.PlayerTab.values().length * this.getTabWidth()
         + (float)(EntityEspEditorPanel.PlayerTab.values().length - 1) * 3.0F;
      float x = this.getTabsX() + this.getTabWidth() * 0.5F - menuWidth * 0.5F;
      return this.isDocked() ? Math.clamp(x, this.getPanelX() + 8.0F, this.getPanelX() + this.getPanelWidth() - menuWidth - 8.0F) : x;
   }

   private float getTabsX() {
      return this.getPanelX() + this.getPanelWidth() - this.getPreviewWidth() + 10.0F;
   }

   private void renderTabs(float guiX, float guiY, float guiWidth, float mouseX, float mouseY) {
      float tabsX = this.getTabsX();
      float tabsY = this.getTabY();
      EntityEspEditorPanel.EntityTab[] tabs = EntityEspEditorPanel.EntityTab.values();
      float tabWidth = this.getTabWidth();
      int fontSize = this.isDocked() ? 11 : 12;
      boolean playersHovered = false;

      for (int index = 0; index < tabs.length; index++) {
         EntityEspEditorPanel.EntityTab tab = tabs[index];
         float x = tabsX + (float)index * (tabWidth + 8.0F);
         boolean selected = this.selectedTab == tab;
         boolean hovered = ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)x, (double)tabsY, (double)tabWidth, 32.0);
         if (tab == EntityEspEditorPanel.EntityTab.PLAYERS) {
            playersHovered = hovered;
         }

         int lineColor;
         if (selected) {
            lineColor = ThemeEditor.Я(ThemeColorRole.MAIN);
         } else {
            lineColor = ThemeEditor.Я(ThemeColorRole.OUTLINE);
         }

         GuiRenderContext.drawRoundedRect(x, tabsY + 32.0F, tabWidth, 1.0F, 0.0F, lineColor);
         int textColor = selected ? ThemeEditor.Я(ThemeColorRole.TEXT) : ThemeEditor.Я(ThemeColorRole.SUR_TEXT);
         String label = Localization.translate(tab.label);
         float textWidth = SdfFonts.medium().getRenderer().getWidth(label, (float)fontSize, 0.0F);
         boolean hasMenu = tab == EntityEspEditorPanel.EntityTab.PLAYERS;
         float arrowWidth = 10.0F;
         float arrowGap = 5.0F;
         float labelWidth = textWidth + (hasMenu ? arrowGap + arrowWidth : 0.0F);
         float labelX = x + (tabWidth - labelWidth) / 2.0F;
         float labelY = tabsY + 10.0F;
         GuiRenderContext.drawText(SdfFonts.medium(), label, labelX, labelY, fontSize, textColor);
         if (hasMenu) {
            float progress = Math.clamp(this.playerMenuAnimation.getValue(), 0.0F, 1.0F);
            int arrowColor = blendColor(textColor, ThemeEditor.Я(ThemeColorRole.MAIN), hovered ? 1.0F : progress);
            float arrowY = labelY + SdfFonts.medium().getRenderer().getTextVerticalCenter(label, (float)fontSize);
            this.drawDropdownArrow(labelX + textWidth + arrowGap + arrowWidth / 2.0F, arrowY, progress, arrowColor);
         }
      }

      float menuWidth = (float)EntityEspEditorPanel.PlayerTab.values().length * tabWidth + (float)(EntityEspEditorPanel.PlayerTab.values().length - 1) * 3.0F;
      float menuX = this.getPlayerTabsX();
      boolean menuHovered = ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)menuX, (double)(tabsY + 32.0F), (double)menuWidth, 29.0);
      boolean showMenu = this.playerMenuPinned
         || this.selectedTab != EntityEspEditorPanel.EntityTab.PLAYERS && (playersHovered || this.playerMenuAnimation.getValue() > 0.01F && menuHovered);
      this.playerMenuAnimation.update(showMenu ? 1.0F : 0.0F);
   }

   public void tick() {
      if (this.isOpen()) {
         this.refreshWidgets();

         for (SettingsWidget widget : this.widgets) {
            widget.getVisibilityAnimation().tick(widget.getSetting().getVisibility().getAsBoolean());
            widget.tickAnimations();
         }
      }
   }

   private static enum EntityTab {
      PLAYERS("Игроки", "Player763", 94),
      MOBS("Мобы", "Зомби", 94),
      VILLAGERS("Жители", "Житель", 80),
      ITEMS("Предметы", "Эндер-жемчуг ×16", 80);

      private final String label;
      private final String previewLabel;
      private final int previewSize;

      private EntityTab(String label, String previewLabel, int previewSize) {
         this.label = label;
         this.previewLabel = previewLabel;
         this.previewSize = previewSize;
      }
   }

   public static enum PlayerTab {
      SELF("Себя"),
      FRIENDS("Друзей"),
      PLAYERS("Игроков");

      private final String label;

      private PlayerTab(String label) {
         this.label = label;
      }
   }

   private static final class PreviewItemEntity extends ItemEntity {
      private PreviewItemEntity(Level level, ItemStack stack) {
         super(level, 0.0, 0.0, 0.0, stack);
      }
   }
}
