package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.Minecraft;

public final class ScriptBrowserPanel {
   private final ModuleBrowserScreen moduleBrowserScreen;
   private final List<ScriptBrowserPanel.ClickRegion> ЗА = new ArrayList<>();
   private final TimedAnimation ЕЮ = new TimedAnimation(0.0F, 10.0F);
   private final TimedAnimation Еъ = new TimedAnimation(0.0F, 10.0F);
   private final TimedAnimation ЕЛ = new TimedAnimation(0.0F, 10.0F);
   private final Map<String, TimedAnimation> ЗЦ = new HashMap<>();
   private String фЯ = "";
   private String фЦ = "";
   private String ф4 = "";
   private ScriptManager.ScriptInstance scriptInstance;
   private ScriptSettingsPanel field_417__C_7gaUMpokShSTLrJi_xmgs38;
   private int Дэ;
   private int Д2;
   private float Д诶;
   private float ДБ;
   private float Д西;
   private float ДК;
   private float Д弟;
   private float ДО;
   private float ДВ;
   private float ДЬ;
   private float ДУ;
   private float Дб;
   private float ДС;
   private float Дд;
   private float ДИ;
   private float Д9;
   private float Дк;
   private float Д3;
   private float Д衣;
   private long с必 = System.nanoTime();
   private long сП = this.с必;
   private long сф;
   private long сл;
   private static final float ЕоЧ = 10.0F;
   private static final float Еов = 10.0F;
   private static final float Еож = 10.0F;
   private static final String Еощ = new String("Включён");
   private static final double Ео7 = 13.0;
   private static final float Еоl = 24.0F;
   private static final float Еоо = 48.0F;
   private static final double ЕоЪ = 13.0;
   private static final float Еой = 1.0E9F;
   private static final float ЕоЯ = 24.0F;
   private static final float ЕоЦ = 24.0F;
   private static final float Ео4 = 8.0F;
   private static final float Еоя = 13.0F;
   private static final float Ео5 = 15.0F;
   private static final float Еоэ = 12.0F;
   private static final float Ео2 = 4.5F;
   private static final float Ео6 = 24.0F;
   private static final long Ео8 = 4500L;
   private static final long Еою = 150L;
   private static final float Еом = 18.0F;
   private static final float Еоь = 78.0F;
   private static final float Еои = 44.0F;
   private static final float Еое = 94.0F;
   private static final float ЕоМ = 40.0F;
   private static final float Еоч = 58.0F;
   private static final float Еоп = 56.0F;
   private static final float ЕоЫ = 200.0F;
   private static final float Ео诶 = 574.0F;
   private static final float ЕоБ = 12.0F;
   private static final float Ео西 = 12.0F;
   private static final float ЕоК = 0.3F;
   private static final String Ео弟 = new String("library");
   private static final String ЕоО = new String("Scripts");
   private static final float ЕоВ = 76.0F;
   private static final String ЕоЬ = new String("console");
   private static final String ЕоУ = new String("Консоль");
   private static final float Еоб = 82.0F;
   private static final float ЕоС = 76.0F;
   private static final String Еод = new String("mcp");
   private static final String ЕоИ = new String("MCP");
   private static final float Ео9 = 164.0F;
   private static final float Еок = 48.0F;
   private static final String Ео3 = new String("reload");
   private static final String Ео衣 = new String("Загрузка...");
   private static final String ЕоХ = new String("Обновить");
   private static final float Ео1 = 152.0F;
   private static final float Еон = 80.0F;
   private static final String Ео_ = new String("site");
   private static final String Ео0 = new String("Сайт");
   private static final float Еоу = 66.0F;
   private static final float ЕоI = 66.0F;
   private static final float Еоы = 12.0F;
   private static final String Еош = new String("Компиляция скриптов...");
   private static final String Еоц = new String("Скриптов: ");
   private static final float ЕЪЕ = 12.0F;
   private static final float ЕЪЗ = 0.07F;
   private static final float ЕЪН = 0.045F;
   private static final float ЕЪЩ = 0.3F;
   private static final float ЕЪа = 18.0F;
   private static final float ЕЪс = 52.0F;
   private static final float ЕЪх = 52.0F;
   private static final float ЕЪ必 = 10.0F;
   private static final double ЕЪП = 220.0;
   private static final float ЕЪф = 12.0F;
   private static final float ЕЪл = 14.0F;
   private static final float ЕЪД = 4.0F;
   private static final float ЕЪШ = 4.0F;
   private static final float ЕЪР = 60.0F;
   private static final float ЕЪз = 22.0F;
   private static final float ЕЪр = 8.0F;
   private static final String ЕЪГ = new String("Ошибка · ");
   private static final float ЕЪт = 24.0F;
   private static final float ЕЪА = 12.0F;
   private static final float ЕЪг = 29.0F;
   private static final float ЕЪЖ = 32.0F;
   private static final float ЕЪЭ = 4.0F;
   private static final float ЕЪЙ = 24.0F;
   private static final float ЕЪФ = 28.0F;
   private static final String ЕЪЮ = new String("×");
   private static final float ЕЪъ = 8.0F;
   private static final double ЕЪЛ = 255.0;
   private static final float ЕЪO = 28.0F;
   private static final float ЕЪТ = 52.0F;
   private static final float ЕЪЧ = 0.3F;
   private static final float ЕЪв = 4.0F;
   private static final String ЕЪж = new String("Скриптов пока нет");
   private static final String ЕЪщ = new String("Ничего не найдено");
   private static final float ЕЪ7 = 12.0F;
   private static final float ЕЪl = 14.0F;
   private static final String ЕЪо = new String("Нажмите «Сайт»");
   private static final float ЕЪЪ = 12.0F;
   private static final float ЕЪй = 35.0F;
   private static final float ЕЪЯ = 10.0F;
   private static final String ЕЪЦ = new String("Выберите скрипт");
   private static final float ЕЪ4 = 12.0F;
   private static final float ЕЪя = 14.0F;
   private static final float ЕЪ5 = 0.08F;
   private static final float ЕЪэ = 0.34F;
   private static final float ЕЪ2 = 34.0F;
   private static final float ЕЪ6 = 10.0F;
   private static final float ЕЪ8 = 112.0F;
   private static final float ЕЪю = 12.0F;
   private static final float ЕЪм = 10.0F;
   private static final String ЕЪь = new String("edit");
   private static final String ЕЪи = new String("Сайт");
   private static final float ЕЪе = 72.0F;
   private static final float ЕЪМ = 6.0F;
   private static final float ЕЪч = 60.0F;
   private static final float ЕЪп = 36.0F;
   private static final float ЕЪЫ = 44.0F;
   private static final String ЕЪ诶 = new String("Ошибка запуска · см. консоль");
   private static final float ЕЪБ = 24.0F;
   private static final float ЕЪ西 = 12.0F;
   private static final float ЕЪК = 44.0F;
   private static final float ЕЪ弟 = 24.0F;
   private static final float ЕЪО = 8.0F;
   private static final float ЕЪВ = 12.0F;
   private static final float ЕЪЬ = 4.0F;
   private static final float ЕЪУ = 9.0F;
   private static final float ЕЪб = 0.3F;
   private static final float ЕЪС = 28.0F;
   private static final float ЕЪд = 3.0F;
   private static final float ЕЪИ = 1.5F;
   private static final String ЕЪ9 = new String("Все");
   private static final String ЕЪк = new String("Ошибки");
   private static final String ЕЪ3 = new String("Предупреждения");
   private static final String ЕЪ衣 = new String("filter");
   private static final float ЕЪХ = 210.0F;
   private static final float ЕЪ1 = 124.0F;
   private static final String ЕЪн = new String("clear");
   private static final String ЕЪ_ = new String("Очистить");
   private static final float ЕЪ0 = 80.0F;
   private static final float ЕЪу = 80.0F;
   private static final float ЕЪI = 10.0F;
   private static final String ЕЪы = new String("Журнал");
   private static final float ЕЪш = 12.0F;
   private static final float ЕЪц = 10.0F;
   private static final String ЕйЕ = new String("Нажмите строку, чтобы скопировать");
   private static final float ЕйЗ = 228.0F;
   private static final float ЕйН = 12.0F;
   private static final float ЕйЩ = 36.0F;
   private static final String Ейа = new String("error");
   private static final String Ейс = new String("warn");
   private static final float Ейх = 44.0F;
   private static final float Ей必 = 52.0F;
   private static final float ЕйП = 44.0F;
   private static final String Ейф = new String("error");
   private static final double Ейл = 220.0;
   private static final float ЕйД = 32.0F;
   private static final float ЕйШ = 12.0F;
   private static final float ЕйР = 32.0F;
   private static final float Ейз = 12.0F;
   private static final float Ейр = 18.0F;
   private static final float ЕйГ = 40.0F;
   private static final float Ейт = 6.0F;
   private static final float ЕйА = 20.0F;
   private static final String Ейг = new String("Сообщений нет");
   private static final float ЕйЖ = 12.0F;
   private static final float ЕйЭ = 6.0F;
   private static final float ЕйЙ = 9.0F;
   private static final float ЕйФ = 10.0F;
   private static final String ЕйЮ = new String("MCP");
   private static final float Ейъ = 12.0F;
   private static final float ЕйЛ = 10.0F;
   private static final String ЕйO = new String("Подключение к ИИ");
   private static final float ЕйТ = 54.0F;
   private static final float ЕйЧ = 12.0F;
   private static final float Ейв = 36.0F;
   private static final float Ейж = 12.0F;
   private static final float Ейщ = 48.0F;
   private static final float Ей7 = 24.0F;
   private static final String Ейl = new String("Адрес");
   private static final float Ейо = 38.0F;
   private static final String ЕйЪ = new String("Сервер выключен");
   private static final float Ейй = 100.0F;
   private static final float ЕйЯ = 39.0F;
   private static final String ЕйЦ = new String("Транспорт");
   private static final float Ей4 = 66.0F;
   private static final String Ейя = new String("Streamable HTTP");
   private static final float Ей5 = 100.0F;
   private static final float Ейэ = 67.0F;
   private static final String Ей2 = new String("Авторизация");
   private static final float Ей6 = 94.0F;
   private static final String Ей8 = new String("Bearer token");
   private static final float Ейю = 100.0F;
   private static final float Ейм = 95.0F;
   private static final String Ейь = new String("connection");
   private static final String Ейи = new String("Копировать подключение");
   private static final float Ейе = 131.0F;
   private static final float ЕйМ = 174.0F;
   private static final String Ейч = new String("guide");
   private static final String Ейп = new String("Руководство");
   private static final float ЕйЫ = 182.0F;
   private static final float Ей诶 = 131.0F;
   private static final float ЕйБ = 110.0F;
   private static final String Ей西 = new String("Добавьте адрес и заголовок Authorization в настройках своего агента.");
   private static final float ЕйК = 181.0F;
   private static final String Ей弟 = new String("Миксины применяются после перезапуска игры.");
   private static final float ЕйО = 205.0F;
   private static final String ЕйВ = new String("Удалён скрипт ");
   private static final float ЕйЬ = 42.0F;
   private static final float ЕйУ = 42.0F;
   private static final float Ейб = 42.0F;
   private static final String ЕйС = new String(".api/README.md");
   private static final String Ейд = new String("Сначала включите MCP");
   private static final String ЕйИ = new String("Адрес и токен скопированы");
   private static final String Ей9 = new String("Сообщение скопировано");
   private static final float Ейк = 10.0F;

   private int method_33(ThemeColorRole var1) {
      return ThemeEditor.Я(var1);
   }

   private void ФЧ() {
      this.о(this.Д诶, this.ДЬ, this.Д西, this.ДУ, 10.0F);
      this.щ(ЕйЮ, this.Д诶 + 12.0F, this.ДЬ + 10.0F, 14, this.method_33(ThemeColorRole.TEXT));
      this.必("MCP недоступен в этой сборке", this.Д诶 + 12.0F, this.ДЬ + 48.0F);
      this.必("Остальные функции скриптов доступны.", this.Д诶 + 12.0F, this.ДЬ + 48.0F + 18.0F);
   }

   private void О(ScriptManager.ScriptInstance scriptInstance) {
      this.Фж();
      this.фЯ = scriptInstance.id;
      this.scriptInstance = scriptInstance;
      this.field_417__C_7gaUMpokShSTLrJi_xmgs38 = new ScriptSettingsPanel(scriptInstance);
      this.ДИ = 0.0F;
      this.Еъ.reset(0.0F);
      this.сП = System.nanoTime();
   }

   private void О必(String var1) {
      this.ф4 = var1;
      this.сл = System.currentTimeMillis() + 4500L;
   }

   public boolean ЦO(String var1) {
      return this.Дэ == 0 && this.field_417__C_7gaUMpokShSTLrJi_xmgs38 != null && this.field_417__C_7gaUMpokShSTLrJi_xmgs38.ФЭ(var1);
   }

   public boolean method_36(float var1, float var2, int var3) {
      if (this.Дэ == 0 && this.field_417__C_7gaUMpokShSTLrJi_xmgs38 != null && this.field_417__C_7gaUMpokShSTLrJi_xmgs38.д(var1, var2, var3)) {
         return true;
      } else if (!(var1 < this.Д诶) && !(var1 > this.Д诶 + this.Д西) && !(var2 < this.ДБ) && !(var2 > this.ДБ + this.ДК)) {
         try {
            if (var3 == 0) {
               for (ScriptBrowserPanel.ClickRegion var5 : List.copyOf(this.ЗА)) {
                  if (var5.hit(var1, var2)) {
                     this.Фж();
                     ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.TAB);
                     var5.run.run();
                     return true;
                  }
               }
            }

            if (this.Дэ == 0 && this.field_417__C_7gaUMpokShSTLrJi_xmgs38 != null && this.field_417__C_7gaUMpokShSTLrJi_xmgs38.method_39(var1, var2, var3)) {
               return true;
            }
         } catch (Exception var6) {
            this.О必(String.valueOf(var6.getMessage()));
         }

         return true;
      } else {
         this.Фж();
         return false;
      }
   }

   public void е(float var1, float var2, int var3) {
      if (this.field_417__C_7gaUMpokShSTLrJi_xmgs38 != null) {
         this.field_417__C_7gaUMpokShSTLrJi_xmgs38.с(var1, var2, var3);
      }
   }

   public void О4(String var1) {
      if (!this.фЦ.equals(var1)) {
         this.фЦ = var1;
         this.Дд = this.Д9 = 0.0F;
      }
   }

   public boolean ш(int var1, int var2) {
      if ((var2 & 2) != 0 && var1 == 70) {
         this.Фж();
         return false;
      } else {
         return this.Дэ == 0 && this.field_417__C_7gaUMpokShSTLrJi_xmgs38 != null && this.field_417__C_7gaUMpokShSTLrJi_xmgs38.O(var1);
      }
   }

   public void ь(float var1, float var2) {
      this.Дб = var1;
      this.ДС = var2;
      long var3 = System.currentTimeMillis();
      if (var3 - this.сф > 150L) {
         this.с必 = this.сП = System.nanoTime();
      }

      this.сф = var3;
      this.Д诶 = this.moduleBrowserScreen.getGuiX() + this.moduleBrowserScreen.getSidebarWidth() + 18.0F;
      this.ДБ = this.moduleBrowserScreen.getGuiY() + 78.0F;
      this.Д西 = this.moduleBrowserScreen.getGuiWidth() - this.moduleBrowserScreen.getSidebarWidth() - 44.0F;
      this.ДК = this.moduleBrowserScreen.getGuiHeight() - 94.0F;
      this.ДЬ = this.ДБ + 40.0F;
      this.ДУ = this.ДК - 58.0F;
      this.Д弟 = (this.moduleBrowserScreen.getGuiWidth() - this.moduleBrowserScreen.getSidebarWidth() - 56.0F) * 200.0F / 574.0F;
      this.ДО = this.Д诶 + this.Д弟 + 12.0F;
      this.ДВ = this.Д西 - this.Д弟 - 12.0F;
      this.ЗА.clear();
      if (this.О() != null) {
         float var5 = GuiRenderContext.getOpacity();
         GuiRenderContext.setOpacity(var5 * this.О(this.с必, 0.0F, 0.3F) * this.moduleBrowserScreen.getLayoutContentAlpha(0));
         this.О(Ео弟, ЕоО, this.Д诶, this.ДБ, 76.0F, this.Дэ == 0, () -> this.Цю(0));
         this.О(ЕоЬ, Localization.translate(ЕоУ), this.Д诶 + 82.0F, this.ДБ, 76.0F, this.Дэ == 1, () -> this.Цю(1));
         this.О(Еод, ЕоИ, this.Д诶 + 164.0F, this.ДБ, 48.0F, this.Дэ == 2, () -> this.Цю(2));
         if (this.Дэ == 0) {
            this.О(
               Ео3,
               this.О().isReloading() ? Localization.translate(Ео衣) : Localization.translate(ЕоХ),
               this.Д诶 + this.Д西 - 152.0F,
               this.ДБ,
               80.0F,
               false,
               () -> {
                  this.Фж();
                  this.О().reload();
               }
            );
            this.О(Ео_, Localization.translate(Ео0), this.Д诶 + this.Д西 - 66.0F, this.ДБ, 66.0F, false, StudioClient::openScriptsPage);
            this.Цд(var5);
         } else if (this.Дэ == 1) {
            this.Фр();
         } else if (this.Дэ == 2) {
            this.ФЧ();
         }

         if (System.currentTimeMillis() < this.сл) {
            this.必(this.method_32(this.ф4, this.Д西, 12), this.Д诶, this.ДБ + this.ДК - 12.0F);
         } else if (this.Дэ == 0) {
            this.必(
               this.О().isReloading() ? Localization.translate(Еош) : Localization.translate(Еоц) + this.О().getScripts().size(),
               this.Д诶,
               this.ДБ + this.ДК - 12.0F
            );
         }

         if (this.Дэ == 0 && this.field_417__C_7gaUMpokShSTLrJi_xmgs38 != null) {
            this.field_417__C_7gaUMpokShSTLrJi_xmgs38.т(this.Дб, this.ДС);
         }

         GuiRenderContext.setOpacity(var5);
      }
   }

   public void Ф_() {
      if (this.field_417__C_7gaUMpokShSTLrJi_xmgs38 != null) {
         this.field_417__C_7gaUMpokShSTLrJi_xmgs38.ЯЭ();
      }
   }

   private void 必(String var1, float var2, float var3) {
      this.щ(Localization.translate(var1), var2, var3, 12, this.method_33(ThemeColorRole.DEACTIVE_TEXT));
   }

   private void Фр() {
      String[] var1 = new String[]{Localization.translate(ЕЪ9), Localization.translate(ЕЪк), Localization.translate(ЕЪ3)};
      this.О(ЕЪ衣, var1[this.Д2], this.Д诶 + this.Д西 - 210.0F, this.ДБ, 124.0F, this.Д2 != 0, () -> {
         this.Д2 = (this.Д2 + 1) % 3;
         this.Д9 = 0.0F;
      });
      this.О(ЕЪн, Localization.translate(ЕЪ_), this.Д诶 + this.Д西 - 80.0F, this.ДБ, 80.0F, false, () -> this.О().logs.clear());
      this.о(this.Д诶, this.ДЬ, this.Д西, this.ДУ, 10.0F);
      this.щ(Localization.translate(ЕЪы), this.Д诶 + 12.0F, this.ДЬ + 10.0F, 14, this.method_33(ThemeColorRole.TEXT));
      this.必(Localization.translate(ЕйЕ), this.Д诶 + this.Д西 - 228.0F, this.ДЬ + 12.0F);
      this.а(this.Д诶, this.ДЬ + 36.0F, this.Д西);
      String var2 = this.Д2 == 1 ? Ейа : (this.Д2 == 2 ? Ейс : "");
      ArrayList var3 = new ArrayList<>(
         this.О()
            .logs
            .getSince(0L, var2)
            .stream()
            .filter(var1x -> (var1x.script() + " " + var1x.message()).toLowerCase(Locale.ROOT).contains(this.фЦ.toLowerCase(Locale.ROOT)))
            .toList()
      );
      Collections.reverse(var3);
      float var4 = this.ДЬ + 44.0F;
      float var5 = this.ДУ - 52.0F;
      this.Д衣 = Math.max(0.0F, (float)(var3.size() * 44) - var5);
      this.Д9 = Math.clamp(this.Д9, 0.0F, this.Д衣);
      this.ЕЛ.update(this.Д9);
      GuiRenderContext.pushScissor(this.Д诶 + 1.0F, var4, this.Д西 - 2.0F, var5);

      for (int var6 = 0; var6 < var3.size(); var6++) {
         ScriptLogBuffer.Entry var7 = (ScriptLogBuffer.Entry)var3.get(var6);
         float var8 = var4 + (float)(var6 * 44) - this.ЕЛ.getValue();
         if (!(var8 + 44.0F < var4) && !(var8 > var4 + var5)) {
            int var9 = var7.level().equals(Ейф) ? ColorUtils.packArgb(255, 92, 92, 220.0) : this.method_33(ThemeColorRole.DEACTIVE_TEXT);
            this.щ(this.method_32(var7.time().substring(11, 19) + " · " + var7.script(), this.Д西 - 32.0F, 11), this.Д诶 + 12.0F, var8 + 1.0F, 11, var9);
            this.щ(this.method_32(var7.message(), this.Д西 - 32.0F, 12), this.Д诶 + 12.0F, var8 + 18.0F, 12, this.method_33(ThemeColorRole.ACTIVE_TEXT));
            float var10 = Math.max(var8, var4);
            float var11 = Math.min(var8 + 40.0F, var4 + var5);
            this.ЗА.add(new ScriptBrowserPanel.ClickRegion(this.Д诶 + 6.0F, var10, this.Д西 - 20.0F, Math.max(0.0F, var11 - var10), () -> {
               Minecraft.getInstance().keyboardHandler.setClipboard(var7.message());
               this.О必(Localization.translate(Ей9));
            }));
         }
      }

      if (var3.isEmpty()) {
         this.必(Localization.translate(Ейг), this.Д诶 + 12.0F, var4 + 6.0F);
      }

      GuiRenderContext.popScissor();
      this.С(this.Д诶 + this.Д西 - 9.0F, var4, var5, this.Д衣, this.ЕЛ.getValue());
   }

   private void щ(String var1, float var2, float var3, int var4, int var5) {
      GuiRenderContext.drawText(SdfFonts.medium(), var1, var2, var3, var4, var5);
   }

   private void method_5fc5__void(ScriptManager.ScriptInstance var1) {
      try {
         this.О().deleteScript(var1);
         if (var1 == this.scriptInstance) {
            this.Фж();
            this.фЯ = "";
            this.scriptInstance = null;
            this.field_417__C_7gaUMpokShSTLrJi_xmgs38 = null;
            this.ДИ = 0.0F;
         }

         this.ЗА.clear();
         this.О必(Localization.translate(ЕйВ) + var1.filename);
      } catch (Exception var3) {
         this.О必(String.valueOf(var3.getMessage()));
      }
   }

   public ScriptBrowserPanel(ModuleBrowserScreen moduleBrowserScreen) {
      this.moduleBrowserScreen = moduleBrowserScreen;
   }

   private void О(String var1, String var2, float var3, float var4, float var5, boolean var6, Runnable var7) {
      boolean var8 = this.Дб >= var3 && this.Дб <= var3 + var5 && this.ДС >= var4 && this.ДС <= var4 + 24.0F;
      TimedAnimation var9 = this.ЗЦ.computeIfAbsent(var1, var0 -> new TimedAnimation(0.0F, 10.0F, DoubleEasings.CUBIC_OUT));
      var9.update(var8 ? 1.0F : 0.0F);
      GuiRenderContext.drawOutline(var3, var4, var5, 24.0F, 1.0F, 8.0F, ColorUtils.packArgb(255, 255, 255, (double)(13.0F + 15.0F * var9.getValue())));
      String var10 = this.method_32(Localization.translate(var2), var5 - 12.0F, 12);
      int var11 = var6
         ? this.method_33(ThemeColorRole.ACTIVE_TEXT)
         : ColorUtils.lerpRgbaVector(this.method_33(ThemeColorRole.DEACTIVE_TEXT), this.method_33(ThemeColorRole.ACTIVE_TEXT), var9.getValue());
      this.щ(var10, var3 + (var5 - GuiRenderContext.getTextWidth(SdfFonts.medium(), var10, 12)) / 2.0F, var4 + 4.5F, 12, var11);
      this.ЗА.add(new ScriptBrowserPanel.ClickRegion(var3, var4, var5, 24.0F, var7));
   }

   private float О(long var1, float var3, float var4) {
      return (float)DoubleEasings.CUBIC_OUT.к((double)(Math.clamp((float)(System.nanoTime() - var1) / 1.0E9F - var3, 0.0F, var4) / var4));
   }

   public boolean method_37(float var1, float var2, double var3) {
      if (var1 < this.Д诶 || var1 > this.Д诶 + this.Д西 || var2 < this.ДЬ || var2 > this.ДЬ + this.ДУ) {
         return false;
      } else if (this.Дэ == 0 && this.field_417__C_7gaUMpokShSTLrJi_xmgs38 != null && this.field_417__C_7gaUMpokShSTLrJi_xmgs38.Х(var1, var2, var3)) {
         return true;
      } else {
         this.Фж();
         if (this.Дэ == 1) {
            this.Д9 = Math.clamp(this.Д9 - (float)var3 * 42.0F, 0.0F, this.Д衣);
         } else if (this.Дэ == 0) {
            if (var1 < this.ДО) {
               this.Дд = Math.clamp(this.Дд - (float)var3 * 42.0F, 0.0F, this.Дк);
            } else {
               this.ДИ = Math.clamp(this.ДИ - (float)var3 * 42.0F, 0.0F, this.Д3);
            }
         }

         ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.SCROLL);
         return true;
      }
   }

   private void а(float var1, float var2, float var3) {
      GuiRenderContext.drawRoundedRect(var1 + 24.0F, var2, var3 - 48.0F, 1.0F, 0.0F, ColorUtils.packArgb(255, 255, 255, 13.0));
   }

   private void О(String var1, float var2, float var3) {
      this.щ(Localization.translate(var1), var2, var3, 13, this.method_33(ThemeColorRole.ACTIVE_TEXT));
   }

   private void Цю(int var1) {
      this.Фж();
      this.Дэ = var1;
      this.с必 = this.сП = System.nanoTime();
      this.ЗА.clear();
   }

   private String method_32(String var1, float var2, int var3) {
      String var4 = var1.replace('\n', ' ');
      if (GuiRenderContext.getTextWidth(SdfFonts.medium(), var4, var3) <= var2) {
         return var4;
      } else {
         while (!var4.isEmpty()) {
            var4 = var4.substring(0, var4.offsetByCodePoints(var4.length(), -1));
            if (GuiRenderContext.getTextWidth(SdfFonts.medium(), var4 + "...", var3) <= var2) {
               return var4 + "...";
            }
         }

         return "";
      }
   }

   private void С(float var1, float var2, float var3, float var4, float var5) {
      if (!(var4 <= 0.0F)) {
         float var6 = Math.min(var3, Math.max(28.0F, var3 * var3 / (var3 + var4)));
         GuiRenderContext.drawRoundedRect(
            var1, var2 + (var3 - var6) * Math.clamp(var5 / var4, 0.0F, 1.0F), 3.0F, var6, 1.5F, this.method_33(ThemeColorRole.SCROLL)
         );
      }
   }

   public void ЦЮ(int var1) {
      if (this.field_417__C_7gaUMpokShSTLrJi_xmgs38 != null) {
         this.field_417__C_7gaUMpokShSTLrJi_xmgs38.Фн(var1);
      }
   }

   private void о(float var1, float var2, float var3, float var4, float var5) {
      GuiRenderContext.drawOutline(var1, var2, var3, var4, 1.0F, var5, ColorUtils.packArgb(255, 255, 255, 13.0));
   }

   private void Цд(float var1) {
      List var2 = this.О()
         .getScripts()
         .stream()
         .filter(var1x -> (var1x.displayName + " " + var1x.filename + " " + var1x.id).toLowerCase(Locale.ROOT).contains(this.фЦ.toLowerCase(Locale.ROOT)))
         .toList();
      ScriptManager.ScriptInstance var3 = this.О().getScripts().stream().filter(var1x -> var1x.id.equals(this.фЯ)).findFirst().orElse(null);
      if (var3 == null && !var2.isEmpty()) {
         var3 = (ScriptManager.ScriptInstance)var2.getFirst();
      }

      if (var3 != this.scriptInstance) {
         if (var3 != null) {
            this.О(var3);
         } else {
            this.Фж();
            this.field_417__C_7gaUMpokShSTLrJi_xmgs38 = null;
            this.scriptInstance = null;
         }
      }

      this.Дк = Math.max(0.0F, (float)(var2.size() * 60 - 8) - this.ДУ);
      this.Дд = Math.clamp(this.Дд, 0.0F, this.Дк);
      this.ЕЮ.update(this.Дд);
      GuiRenderContext.pushScissor(this.Д诶 - 1.0F, this.ДЬ, this.Д弟 + 2.0F, this.ДУ);

      for (int var4 = 0; var4 < var2.size(); var4++) {
         ScriptManager.ScriptInstance var5 = (ScriptManager.ScriptInstance)var2.get(var4);
         float var6 = this.О(this.с必, 0.07F + (float)Math.min(var4, 8) * 0.045F, 0.3F);
         float var7 = this.Д诶 + (float)(var4 % 2 == 0 ? -20 : 20) * (1.0F - var6);
         float var8 = this.ДЬ + (float)(var4 * 60) - this.ЕЮ.getValue() + 18.0F * (1.0F - var6);
         if (!(var8 + 52.0F < this.ДЬ) && !(var8 > this.ДЬ + this.ДУ)) {
            GuiRenderContext.setOpacity(var1 * var6 * this.moduleBrowserScreen.getLayoutContentAlpha(0));
            this.о(var7, var8, this.Д弟, 52.0F, 10.0F);
            int var9 = !var5.error.isEmpty()
               ? ColorUtils.packArgb(255, 92, 92, 220.0)
               : this.method_33(var5.enabled ? ThemeColorRole.MAIN : ThemeColorRole.DEACTIVE_TEXT);
            GuiRenderContext.drawRoundedRect(var7 + 12.0F, var8 + 14.0F, 4.0F, 4.0F, 2.0F, var9);
            this.щ(
               this.method_32(var5.displayName, this.Д弟 - 60.0F, 14),
               var7 + 22.0F,
               var8 + 8.0F,
               14,
               this.method_33(var5.id.equals(this.фЯ) ? ThemeColorRole.ACTIVE_TEXT : ThemeColorRole.DEACTIVE_TEXT)
            );
            this.必(
               this.method_32(!var5.error.isEmpty() ? Localization.translate(ЕЪГ) + var5.filename : var5.filename, this.Д弟 - 24.0F, 12),
               var7 + 12.0F,
               var8 + 29.0F
            );
            float var10 = var7 + this.Д弟 - 32.0F;
            float var11 = var8 + 4.0F;
            float var12 = Math.max(var11, this.ДЬ);
            float var13 = Math.min(var11 + 24.0F, this.ДЬ + this.ДУ);
            boolean var14 = this.Дб >= var10 && this.Дб < var10 + 28.0F && this.ДС >= var12 && this.ДС < var13;
            this.щ(ЕЪЮ, var10 + 8.0F, var11 + 2.0F, 16, var14 ? ColorUtils.packArgb(255, 92, 92, 255.0) : this.method_33(ThemeColorRole.DEACTIVE_TEXT));
            if (var13 > var12) {
               this.ЗА.add(new ScriptBrowserPanel.ClickRegion(var10, var12, 28.0F, var13 - var12, () -> this.method_5fc5__void(var5)));
            }

            float var15 = Math.max(var8, this.ДЬ);
            float var16 = Math.min(var8 + 52.0F, this.ДЬ + this.ДУ);
            this.ЗА.add(new ScriptBrowserPanel.ClickRegion(var7, var15, this.Д弟, Math.max(0.0F, var16 - var15), () -> this.О(var5)));
         }
      }

      GuiRenderContext.popScissor();
      GuiRenderContext.setOpacity(var1 * this.О(this.с必, 0.0F, 0.3F) * this.moduleBrowserScreen.getLayoutContentAlpha(0));
      this.С(this.Д诶 + this.Д弟 - 4.0F, this.ДЬ, this.ДУ, this.Дк, this.ЕЮ.getValue());
      if (var2.isEmpty()) {
         this.必(this.фЦ.isBlank() ? Localization.translate(ЕЪж) : Localization.translate(ЕЪщ), this.Д诶 + 12.0F, this.ДЬ + 14.0F);
         if (this.фЦ.isBlank()) {
            this.必(Localization.translate(ЕЪо), this.Д诶 + 12.0F, this.ДЬ + 35.0F);
         }
      }

      if (this.scriptInstance == null) {
         this.о(this.ДО, this.ДЬ, this.ДВ, this.ДУ, 10.0F);
         this.必(Localization.translate(ЕЪЦ), this.ДО + 12.0F, this.ДЬ + 14.0F);
      } else {
         ScriptManager.ScriptInstance var17 = this.scriptInstance;
         float var18 = this.О(this.сП, 0.08F, 0.34F);
         float var19 = this.ДО + 34.0F * (1.0F - var18);
         GuiRenderContext.setOpacity(var1 * var18 * this.moduleBrowserScreen.getLayoutContentAlpha(0));
         this.о(var19, this.ДЬ, this.ДВ, this.ДУ, 10.0F);
         this.щ(this.method_32(var17.displayName, this.ДВ - 112.0F, 14), var19 + 12.0F, this.ДЬ + 10.0F, 14, this.method_33(ThemeColorRole.TEXT));
         this.О(ЕЪь, Localization.translate(ЕЪи), var19 + this.ДВ - 72.0F, this.ДЬ + 6.0F, 60.0F, false, StudioClient::openScriptsPage);
         this.а(var19, this.ДЬ + 36.0F, this.ДВ);
         float var20 = 44.0F;
         if (!var17.error.isEmpty()) {
            this.必(this.method_32(Localization.translate(ЕЪ诶), this.ДВ - 24.0F, 12), var19 + 12.0F, this.ДЬ + 44.0F);
            var20 += 24.0F;
         }

         float var21 = this.ДЬ + var20;
         float var22 = this.ДУ - var20 - 8.0F;
         this.Д3 = Math.max(0.0F, this.field_417__C_7gaUMpokShSTLrJi_xmgs38.Ыт() - var22);
         this.ДИ = Math.clamp(this.ДИ, 0.0F, this.Д3);
         this.Еъ.update(this.ДИ);
         this.field_417__C_7gaUMpokShSTLrJi_xmgs38
            .ф(var19 + 12.0F, var21 + 4.0F, this.ДВ - (float)(this.Д3 > 0.0F ? 32 : 24), var21, var22, this.Еъ.getValue(), this.Дб, this.ДС);
         this.С(var19 + this.ДВ - 9.0F, var21, var22, this.Д3, this.Еъ.getValue());
         GuiRenderContext.setOpacity(var1 * this.О(this.с必, 0.0F, 0.3F) * this.moduleBrowserScreen.getLayoutContentAlpha(0));
      }
   }

   private ScriptManager О() {
      return ScriptManager.getInstance();
   }

   public void Фн() {
      this.Фж();
      if (this.О() != null) {
         this.О().saveState();
      }
   }

   private void Фж() {
      if (this.field_417__C_7gaUMpokShSTLrJi_xmgs38 != null) {
         this.field_417__C_7gaUMpokShSTLrJi_xmgs38.Я4();
      }
   }

   private static record ClickRegion(float x, float y, float w, float h, Runnable run) {
      boolean hit(float var1, float var2) {
         return var1 >= this.x && var2 >= this.y && var1 < this.x + this.w && var2 < this.y + this.h;
      }
   }
}
