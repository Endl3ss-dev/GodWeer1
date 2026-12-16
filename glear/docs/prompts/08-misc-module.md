# Промпт: Misc-модуль (автоматизация, утилиты)

Скопируй этот текст в AI-агента ПОСЛЕ главного промпта (PROMPT_FOR_AI.md).

---

Ты работаешь в проекте Dimasik (glear, Minecraft 26.2, Java 25, Fabric).
Задача: создать/изменить MISC-модуль (`sg.ec.misc`, `ModuleCategory.MISC`).

## Эталоны (прочитай перед работой)

- Простые: `AutoRespawnModule`, `AutoAcceptModule`, `AutoToolModule`,
  `LockSlotModule`, `NoDelayModule`, `OpenWallsModule`.
- Средние: `BaritoneModule`, `BotsModule`, `AutoCommandsModule`,
  `ElytraSwapModule`, `FastBreakModule`, `ContainerOpenerModule`.
- События: `PacketReceiveEvent`, `PacketSendEvent`, `ClientWorldTickEvent`,
  `PlayerTickEvent`, `ChatScreenInitEvent`, `InputKeyEvent`.
- Утилиты: `ChatMessages`, `ElapsedTimer`, `MathUtils`,
  `BlockInteractionResolver`, `CraftingInventoryHelper`.

## Правила Misc

- Автоматизация: проверяй `MC.player`, `MC.level`, `MC.getConnection()`,
  открыт ли контейнер (`MC.player.containerMenu`), не в GUI ли игрок.
- Пакеты: `MC.player.connection.sendCommand(...)` / `sendChat(...)`
  только из клиентского потока, с проверкой префикса команд
  (`CommandRegistry.getPrefix()`). См. `ChatMessages.sendText`.
- Таймеры: `ElapsedTimer`, задержки через тики, не `Thread.sleep`.
- Настройки: задержки/дистанции (`SliderSetting`), режимы (`ModeSetting`),
  фильтры (`MultiToggleSetting`), текст (`TextSetting`).

## Шаги

1. Прочитай эталон + похожий модуль.
2. Создай модуль по `01-new-module.md` + регистрация в `ModuleRegistry`.
3. Сборка, `git diff --stat`, отчёт.

## Задача пользователя

[ВСТАВЬ: что должен делать модуль, настройки, триггеры]
