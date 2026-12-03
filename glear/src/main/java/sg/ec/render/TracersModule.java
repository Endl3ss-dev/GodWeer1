package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class TracersModule extends Module {
   private final MultiToggleSetting targetsSetting;
   private final ColorSetting colorSetting;
   private final ColorSetting friendColorSetting;
   private final ColorSetting monsterColorSetting;
   private final ColorSetting animalColorSetting;
   private final ColorSetting villagerColorSetting;
   private final BooleanSetting armoredPlayersOnlySetting;
   private final BooleanSetting blockEspLinesSetting;
   private final ColorSetting blockEspLineColorSetting;
   private final EventListener<WorldRenderEvent> renderListener;
   private static final String MODULE_NAME = new String("Tracers");
   private static final String MODULE_DESCRIPTION = new String("Рисует линии к энтити");
   private static final String TARGETS_LABEL = new String("Цели");
   private static final String PLAYERS_OPTION = new String("Игроки");
   private static final String FRIENDS_OPTION = new String("Друзья");
   private static final String MONSTERS_OPTION = new String("Монстры");
   private static final String ANIMALS_OPTION = new String("Животные");
   private static final String VILLAGERS_OPTION = new String("Жители");
   private static final String COLOR_LABEL = new String("Цвет");
   private static final String FRIEND_COLOR_LABEL = new String("Цвет друзей");
   private static final String MONSTER_COLOR_LABEL = new String("Цвет монстров");
   private static final String ANIMAL_COLOR_LABEL = new String("Цвет животных");
   private static final String VILLAGER_COLOR_LABEL = new String("Цвет жителей");
   private static final String ARMORED_ONLY_LABEL = new String("Только игроки в броне");
   private static final String BLOCK_ESP_LINES_LABEL = new String("Линии к блокам BlockESP");
   private static final String BLOCK_ESP_COLOR_LABEL = new String("Цвет линий BlockESP");
   private static final double LINE_ORIGIN_DISTANCE = 150.0;
   private static final String FRIEND_SELECTION = new String("Друзья");
   private static final String PLAYER_SELECTION = new String("Игроки");
   private static final String MOB_SELECTION = new String("Монстры");
   private static final String ANIMAL_SELECTION = new String("Животные");
   private static final String VILLAGER_SELECTION = new String("Жители");
   private static final String ARMOR_SETTING_VISIBILITY = new String("Игроки");
   private static final String VILLAGER_COLOR_VISIBILITY = new String("Жители");
   private static final String ANIMAL_COLOR_VISIBILITY = new String("Монстры");
   private static final String MONSTER_COLOR_VISIBILITY = new String("Животные");
   private static final String FRIEND_COLOR_VISIBILITY = new String("Друзья");
   private static final String PLAYER_COLOR_VISIBILITY = new String("Игроки");

   private boolean isSelectedTarget(Entity entity) {
      if (entity instanceof Player player) {
         if (DimasikClient.getInstance().getManagers().getFriends().containsName(player.getGameProfile().name())) {
            return this.targetsSetting.isSelected(FRIEND_SELECTION);
         } else {
            boolean armorMatches = !this.armoredPlayersOnlySetting.getValue() || player.getArmorValue() > 0;
            return this.targetsSetting.isSelected(PLAYER_SELECTION) && armorMatches;
         }
      } else if (entity instanceof Mob) {
         return this.targetsSetting.isSelected(MOB_SELECTION);
      } else if (entity instanceof Animal) {
         return this.targetsSetting.isSelected(ANIMAL_SELECTION);
      } else {
         return entity instanceof Villager ? this.targetsSetting.isSelected(VILLAGER_SELECTION) : false;
      }
   }

   private int getTargetColor(Entity entity) {
      if (entity instanceof Player player) {
         return DimasikClient.getInstance().getManagers().getFriends().containsName(player.getGameProfile().name())
            ? this.friendColorSetting.getValue()
            : this.colorSetting.getValue();
      } else if (entity instanceof Mob) {
         return this.animalColorSetting.getValue();
      } else if (entity instanceof Animal) {
         return this.monsterColorSetting.getValue();
      } else {
         return entity instanceof Villager ? this.villagerColorSetting.getValue() : -1;
      }
   }

   private void onWorldRender(WorldRenderEvent event) {
      if (MC.player != null && MC.level != null) {
         PoseStack poseStack = event.getPoseStack();
         VertexConsumer vertices = event.getBuffers().getBuffer(XrayRenderTypes.LINES);
         Vec3 cameraPosition = event.getCameraPosition();
         float partialTick = event.getPartialTick();
         Camera camera = MC.gameRenderer.mainCamera();
         Vec3 lineOrigin = new Vec3(0.0, 0.0, 150.0)
            .xRot((float)(-Math.toRadians((double)camera.xRot())))
            .yRot((float)(-Math.toRadians((double)camera.yRot())));
         BlockESPModule blockEsp = DimasikClient.getInstance().getManagers().getModules().getBlockESP();
         if (this.blockEspLinesSetting.getValue()) {
            blockEsp.Р(event, vertices, lineOrigin, this.blockEspLineColorSetting.getValue());
         }

         for (Entity entity : MC.level.entitiesForRendering()) {
            boolean blockEspTarget = this.blockEspLinesSetting.getValue() && entity != MC.player && blockEsp.м(entity);
            if ((blockEspTarget || this.isSelectedTarget(entity)) && entity != MC.player && entity.isAlive() && !entity.isRemoved()) {
               double x = Mth.lerp((double)partialTick, entity.xo, entity.getX());
               double y = Mth.lerp((double)partialTick, entity.yo, entity.getY());
               double z = Mth.lerp((double)partialTick, entity.zo, entity.getZ());
               Vec3 targetPosition = new Vec3(x, y, z).subtract(cameraPosition);
               int color = blockEspTarget ? this.blockEspLineColorSetting.getValue() : this.getTargetColor(entity);
               WorldGeometryRenderer.drawLine(
                  poseStack.last(),
                  vertices,
                  (float)lineOrigin.x,
                  (float)lineOrigin.y,
                  (float)lineOrigin.z,
                  (float)targetPosition.x,
                  (float)targetPosition.y,
                  (float)targetPosition.z,
                  color
               );
            }
         }
      }
   }

   public TracersModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.targetsSetting = new MultiToggleSetting(
         TARGETS_LABEL,
         new SettingOption(PLAYERS_OPTION, true),
         new SettingOption(FRIENDS_OPTION, true),
         new SettingOption(MONSTERS_OPTION, false),
         new SettingOption(ANIMALS_OPTION, false),
         new SettingOption(VILLAGERS_OPTION, false)
      );
      this.colorSetting = new ColorSetting(COLOR_LABEL, false, -1).visibleWhen(() -> this.targetsSetting.isSelected(PLAYER_COLOR_VISIBILITY));
      this.friendColorSetting = new ColorSetting(FRIEND_COLOR_LABEL, false, ColorUtils.opaqueRgb(0, 255, 0))
         .visibleWhen(() -> this.targetsSetting.isSelected(FRIEND_COLOR_VISIBILITY));
      this.monsterColorSetting = new ColorSetting(MONSTER_COLOR_LABEL, false, -1).visibleWhen(() -> this.targetsSetting.isSelected(MONSTER_COLOR_VISIBILITY));
      this.animalColorSetting = new ColorSetting(ANIMAL_COLOR_LABEL, false, -1).visibleWhen(() -> this.targetsSetting.isSelected(ANIMAL_COLOR_VISIBILITY));
      this.villagerColorSetting = new ColorSetting(VILLAGER_COLOR_LABEL, false, -1)
         .visibleWhen(() -> this.targetsSetting.isSelected(VILLAGER_COLOR_VISIBILITY));
      this.armoredPlayersOnlySetting = new BooleanSetting(ARMORED_ONLY_LABEL, false)
         .visibleWhen(() -> this.targetsSetting.isSelected(ARMOR_SETTING_VISIBILITY));
      this.blockEspLinesSetting = new BooleanSetting(BLOCK_ESP_LINES_LABEL, false);
      this.blockEspLineColorSetting = new ColorSetting(BLOCK_ESP_COLOR_LABEL, false, -1).visibleWhen(() -> this.blockEspLinesSetting.getValue());
      this.renderListener = this::onWorldRender;
      this.addSettings(
         new Setting[]{
            this.targetsSetting,
            this.colorSetting,
            this.friendColorSetting,
            this.monsterColorSetting,
            this.animalColorSetting,
            this.villagerColorSetting,
            this.armoredPlayersOnlySetting,
            this.blockEspLinesSetting,
            this.blockEspLineColorSetting
         }
      );
   }
}
