package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;
import java.util.HashSet;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

public class NameProtectModule extends Module {
   private static final String лф = "Protected";
   private static final String лл = null;
   private final TextSetting selfAlias;
   private final ModeSetting rank;
   private final MultiToggleSetting rankTargets;
   private final BooleanSetting replaceClan;
   private final TextSetting clanAlias;
   private final BooleanSetting hideGrief;
   private final BooleanSetting replaceLinks;
   private final BooleanSetting fullCustom;
   private final EventListener<ChatMouseClickEvent> chatMouseClickEventListener;
   private final EventListener<ChatScreenRemovedEvent> chatScreenRemovedEventListener;
   private static final String MODULE_NAME = new String("NameProtect");
   private static final String MODULE_DESCRIPTION = new String("Скрывает ваш ник и ники друзей");
   private static final String аэЙ = new String("Custom name");
   private static final String аэФ = new String("Protected");
   private static final String аэЮ = new String("Донат");
   private static final String аэъ = new String("Кому заменять донат");
   private static final String аэЛ = new String("Себе");
   private static final String аэO = new String("Друзьям");
   private static final String аэТ = new String("Всем в пати");
   private static final String аэЧ = new String("Заменять клан");
   private static final String аэв = new String("Клан");
   private static final String аэж = new String("dimasik");
   private static final String аэщ = new String("Скрыть гриф");
   private static final String аэ7 = new String("Скрыть ссылки");
   private static final String аэl = new String("Полный Кастом");
   private static final String аэо = new String("ScoreboardValues");
   private static final String аэЪ = new String("ScoreboardValues");
   private static final String аэй = new String("ScoreboardValues");
   private static final String аэЯ = new String("ScoreboardValues");
   private static final String аэЦ = new String("Себе");
   private static final String аэ4 = new String("Себе");
   private static final String аэя = new String("Друзьям");
   private static final String аэ5 = new String("Всем в пати");
   private static final String аээ = new String("Себе");
   private static final String аэ2 = new String("dimasik");
   private static final String аэ6 = new String("dimasik");
   private static final String аэ8 = new String("Protected");
   private static final String аэю = new String("Protected");
   private static final String аэм = new String("Default");
   private static final String аэь = new String("Default");

   public boolean isClanReplacementEnabled() {
      return this.replaceClan.getValue();
   }

   private void 西(ChatMouseClickEvent var1) {
      if (!var1.isCancelled() && ScoreboardValueEditor.mouseClicked(var1.getMouseX(), var1.getMouseY(), var1.getButton())) {
         var1.setCancelled(true);
      }
   }

   public boolean isLinkReplacementEnabled() {
      return this.replaceLinks.getValue();
   }

   public String getClanAlias() {
      String var1 = this.clanAlias.getValue();
      return var1 != null && !var1.isBlank() ? var1.trim() : аэ2;
   }

   public boolean isGriefHidden() {
      return this.hideGrief.getValue();
   }

   public boolean isFullCustomEnabled() {
      return this.fullCustom.getValue();
   }

   public String getSelfAlias() {
      String var1 = this.selfAlias.getValue();
      return var1 != null && !var1.isBlank() ? var1 : аэ8;
   }

   public char getRankGlyph() {
      return FontGlyphAliases.getRankGlyph(this.rank.getSelectedOption().getName());
   }

   public Set<String> getRankTargetNames() {
      HashSet var1 = new HashSet();
      if (MC.player != null && this.rankTargets.isSelected(аэ4)) {
         var1.add(MC.player.getGameProfile().name().toLowerCase(Locale.ROOT));
      }

      if (this.rankTargets.isSelected(аэя)) {
         for (FriendEntry var3 : DimasikClient.getInstance().getManagers().getFriends()) {
            var1.add(var3.getName().toLowerCase(Locale.ROOT));
         }
      }

      if (this.rankTargets.isSelected(аэ5)) {
         for (String var5 : PartyController.method_418__lPc430LIkyo22MjR_waxm6x().method_44e__List_1wvunsu()) {
            var1.add(var5.toLowerCase(Locale.ROOT));
         }
      }

      if (MC.player != null && !this.rankTargets.isSelected(аээ)) {
         var1.remove(MC.player.getGameProfile().name().toLowerCase(Locale.ROOT));
      }

      return Set.copyOf(var1);
   }

   public boolean isRankReplacementEnabled() {
      return !this.rank.is(аэм);
   }

   public void setSelfAlias(String alias) {
      String var2 = Objects.requireNonNullElse(alias, "").trim();
      this.selfAlias.setValue(var2.isEmpty() ? аэю : var2);
      NameProtectText.invalidateReplacementTable();
   }

   public NameProtectModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.selfAlias = new TextSetting(аэЙ, аэФ);
      this.rank = new ModeSetting(аэЮ, createRankOptions());
      this.rankTargets = new MultiToggleSetting(аэъ, new SettingOption(аэЛ, true), new SettingOption(аэO, true), new SettingOption(аэТ))
         .visibleWhen(this::isRankReplacementEnabled);
      this.replaceClan = new BooleanSetting(аэЧ, false);
      this.clanAlias = new TextSetting(аэв, аэж).visibleWhen(this.replaceClan::getValue);
      this.hideGrief = new BooleanSetting(аэщ, false);
      this.replaceLinks = new BooleanSetting(аэ7, false);
      this.fullCustom = new BooleanSetting(аэl, false);
      this.chatMouseClickEventListener = this::西;
      this.chatScreenRemovedEventListener = var0 -> ScoreboardValueEditor.finishEditing();
      this.addSettings(
         new Setting[]{this.selfAlias, this.rank, this.rankTargets, this.replaceClan, this.clanAlias, this.hideGrief, this.replaceLinks, this.fullCustom}
      );
   }

   public boolean isSelfRankReplacementEnabled() {
      return this.isRankReplacementEnabled() && this.rankTargets.isSelected(аэЦ);
   }

   @Override
   public JsonObject saveSettings() {
      JsonObject var1 = super.saveSettings();
      var1.add(аэо, ScoreboardValueEditor.saveValues());
      return var1;
   }

   @Override
   public void onDisable() {
      ScoreboardValueEditor.finishEditing();
   }

   public int replaceRankCodePoint(int codePoint) {
      return this.isRankReplacementEnabled() && FontGlyphAliases.isRankCode(codePoint) ? this.getRankGlyph() : codePoint;
   }

   public void setClanAlias(String alias) {
      String var2 = Objects.requireNonNullElse(alias, "").trim();
      this.clanAlias.setValue(var2.isEmpty() ? аэ6 : var2);
   }

   public String replaceRankGlyphs(String text) {
      if (text != null && !text.isEmpty() && this.isRankReplacementEnabled()) {
         char var2 = this.getRankGlyph();
         StringBuilder var3 = null;

         for (int var4 = 0; var4 < text.length(); var4++) {
            char var5 = text.charAt(var4);
            if (FontGlyphAliases.isRankCode(var5)) {
               if (var3 == null) {
                  var3 = new StringBuilder(text);
               }

               var3.setCharAt(var4, var2);
            }
         }

         return var3 == null ? text : var3.toString();
      } else {
         return text;
      }
   }

   private static SettingOption[] createRankOptions() {
      String[] var0 = FontGlyphAliases.getRankNames();
      SettingOption[] var1 = new SettingOption[var0.length + 1];
      var1[0] = new SettingOption(аэь);

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2 + 1] = new SettingOption(var0[var2]);
      }

      return var1;
   }

   @Override
   public void loadSettings(JsonObject var1) {
      ScoreboardValueEditor.finishEditing();
      super.loadSettings(var1);
      ScoreboardValueEditor.loadValues(var1 != null && var1.has(аэЪ) && var1.get(аэй).isJsonObject() ? var1.getAsJsonObject(аэЯ) : null);
      NameProtectText.invalidateReplacementTable();
   }
}
