# Промпт: HUD-элемент, ClickGUI, экраны

Скопируй этот текст в AI-агента ПОСЛЕ главного промпта (PROMPT_FOR_AI.md).

---

Ты работаешь в проекте Dimasik (glear, Minecraft 26.2, Java 25, Fabric).
Задача: создать/изменить HUD-ЭЛЕМЕНТ или GUI-ЭКРАН.

## Как устроен GUI

- HUD: `HudElement`, `HudLayout`, `HudLayoutConfigFile`,
  `HudRenderEvent`, `HudRenderBegin`/`Finish`, `HudMouseClickEvent`,
  `HudMouseReleaseEvent`, `HudMouseScrollEvent`, `HudSettingsPopup`.
- ClickGUI: `DropdownGuiScreen`, `DropdownModuleEntry`,
  `DropdownSettingWidgets`, `ModuleBrowserScreen`, `ModuleCard`,
  `ClientGuiScreens`, `ClickGuiModule`, `ClickGuiConfig`.
- Рендер GUI: `GuiRenderSupport`, `CustomGuiRenderContext`,
  `GuiDrawing`, `GuiRectRenderer`, `GuiTextureRenderer`,
  `FontTextRenderer`, `ColorUtils`.
- В 26.2 `Gui`/`Hud` вынесены из `Minecraft`: `MC.gui`, `MC.gui.hud`,
  `MC.gui.screen()`. См. https://fabricmc.net/2026/06/15/262.html

## Шаги

1. Прочитай похожий HUD/GUI (например `HudModule`, `CoordinatesHud`,
   `ArmorTotemHud` или нужный экран) целиком.
2. Создай/измени элемент по образцу: позиция/размер, рендер,
   обработка мыши (если нужна), настройки (`SliderSetting` для позиции/масштаба,
   `ColorSetting` для цвета).
3. Проверь сохранение позиции в `HudLayoutConfigFile` (если элемент
   перетаскиваемый) и null (`MC.gui`, `MC.gui.hud`).
4. Сборка, `git diff --stat`, отчёт. Опиши, как элемент выглядит
   и где настраивается.

## Запрещено

- Тяжёлые вычисления в рендере каждый кадр (см. `15-performance.md`).
- Создание шрифтов/текстур каждый кадр.
- Сырой OpenGL — только Blaze3D API (Vulkan в 26.2).

## Задача пользователя

[ВСТАВЬ: что должен показывать элемент/экран, где, настройки]
