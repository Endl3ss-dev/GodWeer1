package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Arrays;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.minecraft.world.entity.player.PlayerSkin;

public final class FakeRekModule extends Module {
   public static FakeRekModule instance;
   public final SettingLabel sourceLabel;
   public final SettingLabel replacementLabel;
   public final TextSetting sourceName;
   public final TextSetting sourceClan;
   public final TextSetting replacementName;
   public final ModeSetting replacementRank;
   public final TextSetting replacementClan;
   public final TextSetting skinOwner;
   private String lastRequestedSkin;
   private String settingsSignature;
   private int skinRequestRevision;
   private PlayerSkin skin;
   private static final String MODULE_NAME = new String("FakeRek");
   private static final String MODULE_DESCRIPTION = new String("Визуальная подмена данных выбранного игрока");
   private static final String SOURCE_LABEL = new String("Данные игрока");
   private static final String REPLACEMENT_LABEL = new String("Визуальная подмена");
   private static final String SOURCE_NAME_LABEL = new String("Настоящий ник");
   private static final String SOURCE_CLAN_LABEL = new String("Настоящий клан");
   private static final String REPLACEMENT_NAME_LABEL = new String("Новый ник");
   private static final String REPLACEMENT_RANK_LABEL = new String("Новый донат");
   private static final String REPLACEMENT_CLAN_LABEL = new String("Новый клан");
   private static final String SKIN_OWNER_LABEL = new String("Скин через .fakerek skin");

   public void setSkinOwner(String name) {
      this.lastRequestedSkin = "";
      this.skinOwner.setValue(name);
      this.refreshSkin();
   }

   @Override
   public void onDisable() {
      super.onDisable();
      FakeRekText.invalidateCaches();
   }

   public PlayerSkin getSkin() {
      return this.skin;
   }

   private void refreshSkin() {
      String name = this.skinOwner.getValue();
      if (!name.equals(this.lastRequestedSkin)) {
         this.lastRequestedSkin = name;
         this.skin = null;
         int revision = ++this.skinRequestRevision;
         if (!name.isBlank()) {
            PlayerSkinResolver.resolve(name).whenComplete((resolvedSkin, error) -> MC.execute(() -> {
                  if (revision == this.skinRequestRevision) {
                     if (error != null) {
                        ChatMessages.show("FakeRek: скин не найден или сервис недоступен: " + name);
                     } else {
                        this.skin = resolvedSkin;
                        FakeRekText.invalidateCaches();
                     }
                  }
               }));
         }
      }
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.refreshSkin();
      FakeRekText.invalidateCaches();
   }

   public void clearSkin() {
      this.skinOwner.setValue("");
      this.lastRequestedSkin = "";
      this.skinRequestRevision++;
      this.skin = null;
      FakeRekText.invalidateCaches();
   }

   public FakeRekModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.sourceLabel = new SettingLabel(SOURCE_LABEL);
      this.replacementLabel = new SettingLabel(REPLACEMENT_LABEL);
      this.sourceName = new TextSetting(SOURCE_NAME_LABEL, "");
      this.sourceClan = new TextSetting(SOURCE_CLAN_LABEL, "");
      this.replacementName = new TextSetting(REPLACEMENT_NAME_LABEL, "");
      this.replacementRank = new ModeSetting(
         REPLACEMENT_RANK_LABEL, Arrays.stream(TextReplacementRules.RANK_NAMES).map(SettingOption::new).toArray(SettingOption[]::new)
      );
      this.replacementClan = new TextSetting(REPLACEMENT_CLAN_LABEL, "");
      this.skinOwner = new TextSetting(SKIN_OWNER_LABEL, "");
      this.lastRequestedSkin = "";
      this.settingsSignature = "";
      instance = this;
      this.addSettings(
         new Setting[]{
            this.sourceLabel,
            this.sourceName,
            this.sourceClan,
            this.replacementLabel,
            this.replacementName,
            this.replacementRank,
            this.replacementClan,
            this.skinOwner
         }
      );
      ClientTickEvents.END_CLIENT_TICK
         .register(
            (EndTick)client -> {
               if (this.isEnabled()) {
                  this.refreshSkin();
               }

               String signature = this.isEnabled()
                  + "|"
                  + this.sourceName.getValue()
                  + "|"
                  + this.sourceClan.getValue()
                  + "|"
                  + this.replacementName.getValue()
                  + "|"
                  + this.replacementRank.getSelectedOption().getName()
                  + "|"
                  + this.replacementClan.getValue()
                  + "|"
                  + this.skinOwner.getValue();
               if (!this.settingsSignature.equals(signature)) {
                  this.settingsSignature = signature;
                  FakeRekText.invalidateCaches();
               }
            }
         );
   }
}
