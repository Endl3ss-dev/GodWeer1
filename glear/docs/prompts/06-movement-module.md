# Промпт: Movement-модуль (полёт, скорость, спринт)

Скопируй этот текст в AI-агента ПОСЛЕ главного промпта (PROMPT_FOR_AI.md).

---

Ты работаешь в проекте Dimasik (glear, Minecraft 26.2, Java 25, Fabric).
Задача: создать/изменить MOVEMENT-модуль (`sg.ec.movement`, `ModuleCategory.MOVEMENT`).

## Эталоны (прочитай перед работой)

- Простой: `AutoSprintModule` (полный эталон в главном промпте).
- Средние: `NoFallModule`, `NoSlowModule`, `NoPushModule`, `NoDelayModule`,
  `JesusModule`, `SpiderModule`, `StrafeModule`, `SpeedModule`.
- Сложные: `FlightModule`, `ElytraFlyModule`, `PhaseModule`,
  `ScaffoldModule`, `TimerModule`, `FakeLagModule`.
- События: `PlayerTickEvent` (+Post), `PlayerMoveEvent`,
  `MovementInputEvent`, `CanStartSprintingEvent`,
  `AttackSprintReductionEvent`, `StuckInBlockEvent`,
  `LivingEntityTravelEvent`, `GlidingVelocityEvent`, `SprintStartEvent`.
- Утилиты: `FlightMovementHelper`, `ElytraMovementMath`,
  `ElytraFlightController`, `CustomElytraFlightController`, `MathUtils`.

## Правила Movement

- В начале каждого обработчика: `if (MC.player == null || MC.level == null) return;`
- Движение: `MC.player.setSprinting(...)`, `MC.options.keySprint.setDown(...)`,
  `MC.player.setVelocity(...)` / `push(...)` — только после проверок
  (вода, полёт, пассажир, слепота, коллизии — см. `AutoSprintModule.ГН()`).
- Вода/лава/полёт: проверяй `isInWater()`, `isUnderWater()`,
  `isFallFlying()`, `isPassenger()`, `hasEffect(MobEffects.BLINDNESS)`.
- Таймеры/задержки: `ElapsedTimer`, не `Thread.sleep`.
- Настройки: скорость (`SliderSetting`), режимы (`ModeSetting`:
  Grim, ReallyWorld, FunTime и т.п. — сверяй с существующими модулями),
  видимость через `visibleWhen`.

## Шаги

1. Прочитай эталон + похожий модуль (`grep` по ключевым словам).
2. Создай модуль по `01-new-module.md` + регистрация в `ModuleRegistry`.
3. Сборка, `git diff --stat`, отчёт. Миксин — только по `04-new-mixin.md`.

## Задача пользователя

[ВСТАВЬ: что должен делать модуль, режимы, настройки, античит-цели]
