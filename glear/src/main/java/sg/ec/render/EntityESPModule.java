package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.Objects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;

public class EntityESPModule extends Module {
   private final EntityEspCategorySettings selfSettings;
   private final EntityEspCategorySettings friendSettings;
   private final EntityEspCategorySettings playerSettings;
   private final EntityEspCategorySettings mobSettings;
   private final EntityEspCategorySettings villagerSettings;
   private final EntityEspCategorySettings itemSettings;
   private final List<EntityEspCategorySettings> categories;
   private final EntityEspLabelRenderer labelRenderer;
   private final EntityEspEffectsRenderer effectsRenderer;
   private final ActionSetting openSettingsSetting;
   private final EventListener<HudRenderEvent> hudListener;
   private final EventListener<PlayerNameTagRenderEvent> nameTagListener;
   private final EventListener<EntityRenderStateEvent> entityStateListener;
   private static final String MODULE_NAME = new String("EntityESP");
   private static final String MODULE_DESCRIPTION = new String("Подсвечивает выбранные сущности");
   private static final String SELF_LABEL = new String("Себя");
   private static final String SELF_CONFIG_KEY = new String("players_self");
   private static final String FRIENDS_LABEL = new String("Друзей");
   private static final String FRIENDS_CONFIG_KEY = new String("players_friends");
   private static final String PLAYERS_LABEL = new String("Игроков");
   private static final String PLAYERS_CONFIG_KEY = new String("players_all");
   private static final String MOBS_LABEL = new String("Мобы");
   private static final String MOBS_CONFIG_KEY = new String("mobs");
   private static final String VILLAGERS_LABEL = new String("Жители");
   private static final String VILLAGERS_CONFIG_KEY = new String("villagers");
   private static final String ITEMS_LABEL = new String("Предметы");
   private static final String ITEMS_CONFIG_KEY = new String("items");
   private static final String OPEN_SETTINGS_LABEL = new String("Открыть настройки");
   private static final String SAVE_CATEGORIES_KEY = new String("Categories");
   private static final String LOAD_CATEGORIES_KEY = new String("Categories");

   public List<EntityEspCategorySettings> getCategories() {
      return this.categories;
   }

   @Override
   public void loadSettings(JsonObject json) {
      super.loadSettings(json);
      if (json != null) {
         JsonElement categoriesJson = json.get(LOAD_CATEGORIES_KEY);
         if (categoriesJson != null && categoriesJson.isJsonObject()) {
            for (EntityEspCategorySettings category : this.categories) {
               JsonElement settingsJson = categoriesJson.getAsJsonObject().get(category.getConfigKey());
               if (settingsJson != null && settingsJson.isJsonObject()) {
                  category.loadJson(settingsJson.getAsJsonObject());
               }
            }
         }
      }
   }

   public EntityESPModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.selfSettings = new EntityEspCategorySettings(SELF_LABEL, SELF_CONFIG_KEY, EntityEspCategorySettings.EntityKind.PLAYER, false);
      this.friendSettings = new EntityEspCategorySettings(FRIENDS_LABEL, FRIENDS_CONFIG_KEY, EntityEspCategorySettings.EntityKind.PLAYER, true);
      this.playerSettings = new EntityEspCategorySettings(PLAYERS_LABEL, PLAYERS_CONFIG_KEY, EntityEspCategorySettings.EntityKind.PLAYER, true);
      this.mobSettings = new EntityEspCategorySettings(MOBS_LABEL, MOBS_CONFIG_KEY, EntityEspCategorySettings.EntityKind.LIVING, false);
      this.villagerSettings = new EntityEspCategorySettings(VILLAGERS_LABEL, VILLAGERS_CONFIG_KEY, EntityEspCategorySettings.EntityKind.LIVING, false);
      this.itemSettings = new EntityEspCategorySettings(ITEMS_LABEL, ITEMS_CONFIG_KEY, EntityEspCategorySettings.EntityKind.ITEM, true);
      this.categories = List.of(this.selfSettings, this.friendSettings, this.playerSettings, this.mobSettings, this.villagerSettings, this.itemSettings);
      this.labelRenderer = new EntityEspLabelRenderer(this::getSettingsFor);
      this.effectsRenderer = new EntityEspEffectsRenderer(this::getSettingsFor, this::getCategories);
      this.openSettingsSetting = new ActionSetting(OPEN_SETTINGS_LABEL).onAction(this::openEditor).method_418__ActionSetting_1k40qf3();
      this.hudListener = new EventListener<HudRenderEvent>() {
         {
            Objects.requireNonNull(EntityESPModule.this);
         }

         public void onEvent(HudRenderEvent event) {
            this.handleEvent(event);
         }

         public void handleEvent(HudRenderEvent event) {
            EntityESPModule.this.onHudRender(event);
         }

         @Override
         public int getPriority() {
            return -60;
         }
      };
      this.nameTagListener = this::onNameTagRender;
      this.entityStateListener = this.effectsRenderer::onExtractEntity;
      this.addSettings(new Setting[]{this.openSettingsSetting});
   }

   private void openEditor() {
      if (MC.player != null && MC.level != null) {
         if (MC.gui.screen() instanceof ModuleBrowserScreen moduleBrowser) {
            moduleBrowser.openEntityEsp1Editor(this);
         } else if (MC.gui.screen() instanceof DropdownGuiScreen dropdown) {
            dropdown.openEntityEsp1Editor(this);
         }
      }
   }

   private EntityEspCategorySettings getSettingsFor(Entity entity) {
      if (entity == MC.player) {
         return this.selfSettings;
      } else if (entity instanceof Player player) {
         return DimasikClient.getInstance().getManagers().getFriends().containsName(player.getGameProfile().name()) ? this.friendSettings : this.playerSettings;
      } else if (entity instanceof Villager) {
         return this.villagerSettings;
      } else if (entity instanceof ItemEntity) {
         return this.itemSettings;
      } else {
         return entity instanceof LivingEntity ? this.mobSettings : null;
      }
   }

   public EventListener<PlayerNameTagRenderEvent> getNameTagListener() {
      return this.nameTagListener;
   }

   public EventListener<EntityRenderStateEvent> getEntityStateListener() {
      return this.entityStateListener;
   }

   public EntityEspCategorySettings getVillagerSettings() {
      return this.villagerSettings;
   }

   public EventListener<HudRenderEvent> getHudListener() {
      return this.hudListener;
   }

   public EntityEspCategorySettings getItemSettings() {
      return this.itemSettings;
   }

   public ActionSetting getOpenSettingsSetting() {
      return this.openSettingsSetting;
   }

   public EntityEspCategorySettings getFriendSettings() {
      return this.friendSettings;
   }

   public void onHudRender(HudRenderEvent event) {
      this.labelRenderer.renderHud(event);
   }

   public void onNameTagRender(PlayerNameTagRenderEvent event) {
      event.setCancelled(true);
   }

   public EntityEspCategorySettings getPlayerSettings() {
      return this.playerSettings;
   }

   public EntityEspCategorySettings getMobSettings() {
      return this.mobSettings;
   }

   @Override
   public JsonObject saveSettings() {
      JsonObject json = super.saveSettings();
      JsonObject categoriesJson = new JsonObject();

      for (EntityEspCategorySettings category : this.categories) {
         categoriesJson.add(category.getConfigKey(), category.toJson());
      }

      json.add(SAVE_CATEGORIES_KEY, categoriesJson);
      return json;
   }

   public EntityEspEffectsRenderer getEffectsRenderer() {
      return this.effectsRenderer;
   }

   public EntityEspLabelRenderer getLabelRenderer() {
      return this.labelRenderer;
   }

   public EntityEspCategorySettings getSelfSettings() {
      return this.selfSettings;
   }
}
