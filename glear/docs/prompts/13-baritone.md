# Промпт: Baritone (пути, фарм, строительство)

Скопируй этот текст в AI-агента ПОСЛЕ главного промпта (PROMPT_FOR_AI.md).

---

Ты работаешь в проекте Dimasik (glear, Minecraft 26.2, Java 25, Fabric).
Задача: работа с BARITONE.

## Факты

- Baritone **встроен** в проект (`baritone/*`, ~300 файлов),
  НЕ внешний мод: в `fabric.mod.json` — `"breaks": {"baritone": "*"}`.
  Не подключай внешний Baritone, не дублируй его API.
- Миксины Baritone — в `dimasik-extra.mixins.json` (`required: false`).
- Модуль-обёртка: `sg/ec/misc/BaritoneModule.java`,
  `BaritoneClientControls`, `BaritoneChatFilter`,
  `EmbeddedBaritoneAdapter`, `ContextualBaritoneController`.
- API: `baritone/api/BaritoneAPI.java`, `IBaritone.java`,
  процессы (`IBuilderProcess`, `IMineProcess`, `IFarmProcess`, ...),
  цели (`GoalBlock`, `GoalXZ`, `GoalYLevel`, ...).
- Референс: https://github.com/cabaletta/baritone (только как API,
  не как зависимость).

## Шаги

1. Прочитай `BaritoneModule`, `BaritoneAPI`, нужный процесс/цель.
   `grep` как существующие модули вызывают Baritone
   (`grep -rn "BaritoneAPI\|getBaritone" glear/src/main/java/sg/ec/`).
2. Реализуй через существующий API/процессы. Не создавай второй Baritone.
3. Проверь фоновый контекст: `BotWorldContexts.isBackgroundContext()`,
   `EventBus.post` не постится в фоне. Baritone-миксины помечены
   `*Baritone*` в `dimasik-extra.mixins.json`.
4. Сборка, `git diff --stat`, отчёт.

## Запрещено

- Подключение внешнего Baritone / дублирование API.
- Выдумывание методов Baritone — только из `baritone/api/`.

## Задача пользователя

[ВСТАВЬ: что должен делать Baritone (путь/фарм/стройка), цель, настройки]
