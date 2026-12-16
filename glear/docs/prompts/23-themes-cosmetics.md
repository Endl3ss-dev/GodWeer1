# Промпт: темы и косметика

Скопируй этот текст в AI-агента ПОСЛЕ главного промпта (PROMPT_FOR_AI.md).

---

Ты работаешь в проекте Dimasik (glear, Minecraft 26.2, Java 25, Fabric).
Задача: работа с ТЕМАМИ или КОСМЕТИКОЙ.

## Темы (проверено по файлам)

- `ThemeRegistry`, `ThemeConfigFile`, `ThemeEditor`, `ThemePalette`,
  `ThemePaletteRenderer`, `ThemePanels`, `ThemePanelPlacementEditor`,
  `ThemePresets`, `ThemePresetGallery`, `ThemePresetCreateDialog`,
  `ThemeColorRole`, `ThemeAlphaColors`, `ThemeWaveRenderer`,
  `BuiltinThemePalettes`, `WindowThemePalette`, `DropdownThemePanel`,
  `ThemeBrowserPanel`.
- Категория `ModuleCategory.THEMES` — это редактор тем в
  `ModuleBrowserScreen`, а не модуль.
- Конфиг темы сохраняется через `ThemeConfigFile` +
  `ConfigRegistry.getTheme()`.

## Косметика (проверено по файлам)

- `CosmeticDefinition`, `CosmeticCatalog`, `CosmeticCategory`,
  `CosmeticSettings`, `CosmeticSelection`, `CosmeticModel`,
  `CosmeticModelRenderer`, `CosmeticCubeMesher`, `CosmeticAttachment`,
  `CosmeticAnimationClip`, `CosmeticClipTransition`, `CosmeticPetState`,
  `CosmeticPreviewStyle`, `CosmeticRenderLayer`, `CosmeticRenderOptions`,
  `CosmeticsPanel`, `PlayerCosmeticRenderer`,
  `PlayerHeadCosmeticRenderLayer`, `WorldCosmeticPetService`.
- Категория `ModuleCategory.COSMETICS` — редактор косметики.

## Правила

- Не ломай формат конфигов тем/косметики: старые пресеты должны
  открываться. Если меняешь формат — миграция (`14-config-migration.md`).
- Рендер — только Blaze3D (Vulkan в 26.2), клиентский поток,
  без тяжёлых вычислений каждый кадр (`15-performance.md`).
- Кэшируй модели/шрифты/текстуры, не создавай каждый кадр.

## Шаги

1. Прочитай похожий элемент (палитра/модель/рендер-слой).
2. Реализуй по образцу, сохранив стиль и формат данных.
3. Сборка, `git diff --stat`, отчёт: что добавлено, как выглядит,
   как настраивается, не сломались ли старые конфиги.

## Задача пользователя

[ВСТАВЬ: тема или косметика, что именно добавить/изменить]
