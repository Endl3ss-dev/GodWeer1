# Промпт: Render-модуль (ESP, HUD, шейдеры)

Скопируй этот текст в AI-агента ПОСЛЕ главного промпта (PROMPT_FOR_AI.md).

---

Ты работаешь в проекте Dimasik (glear, Minecraft 26.2, Java 25, Fabric).
Задача: создать/изменить RENDER-модуль (`sg.ec.render`, `ModuleCategory.RENDER`).

## Эталоны (прочитай перед работой)

- Простой: `FullBrightModule` (Mode + Slider + visibleWhen, onEnable/onDisable).
- ESP: `ESPModule`, `EntityESPModule`, `FireworkESPModule`,
  `EntityEspCategorySettings`, `EntityEspGlowRenderer`, `ChamsModule`.
- HUD: `HudModule`, `HudElement`, `HudLayout`, `HudRenderEvent`.
- Эффекты: `FogAtmosphereModule`, `FogBloomModule`, `ShaderMistModule`,
  `HitEffectModule`, `KillEffectsModule`, `TrailsModule`.
- События: `WorldRenderEvent`, `HudRenderEvent`, `FogRenderEvent`,
  `EntityRenderStateEvent`, `PlayerNameTagRenderEvent`,
  `FirstPersonItemRenderEvent`, `RenderFrameStartEvent`,
  `Frame60HzEvent` / `Frame240HzEvent` / `Frame40HzEvent`.
- Утилиты: `GuiRenderSupport`, `CustomGuiRenderContext`,
  `MathUtils.lerpFrame`, `TimedAnimation`, `SmoothAnimation`.

## Правила Render

- Рендер только в клиентском потоке, с проверкой `MC.player`/`MC.level`.
- Не делай тяжёлые вычисления в рендер-цикле (каждый кадр).
  Кэшируй, используй `FramePosePool`, `ComponentTransformCache` и т.п.
- Цвета: `ColorSetting` (int), `ColorUtils`. Шрифты: `FontTextRenderer`,
  `FontCacheKeys` — не создавай шрифты каждый кадр.
- Настройки: режимы (`ModeSetting`), яркость/толщина (`SliderSetting`),
  фильтры сущностей (`MultiToggleSetting`, `EntityEspCategorySettings`).
- В 26.2 рендер на Vulkan — не используй сырой OpenGL, только Blaze3D API
  (см. https://fabricmc.net/2026/06/15/262.html).

## Шаги

1. Прочитай эталон + похожий модуль.
2. Создай модуль по `01-new-module.md` + регистрация в `ModuleRegistry`.
3. Сборка, `git diff --stat`, отчёт. Миксин — по `04-new-mixin.md`.

## Задача пользователя

[ВСТАВЬ: что должен делать модуль, настройки, стиль рендера]
