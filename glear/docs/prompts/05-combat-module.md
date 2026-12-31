# Промпт: Combat-модуль (аура, кристаллы, аим)

Скопируй этот текст в AI-агента ПОСЛЕ главного промпта (PROMPT_FOR_AI.md).

---

Ты работаешь в проекте Dimasik (glear, Minecraft 26.2, Java 25, Fabric).
Задача: создать/изменить COMBAT-модуль (`sg.ec.combat`, `ModuleCategory.COMBAT`).

## Эталоны и связанные классы (прочитай перед работой)

- Простые: `AimAssistModule`, `TriggerBotModule`, `AutoTotemModule`,
  `CriticalsModule`, `VelocityModule` в `sg/ec/combat/`.
- Сложные: `AttackAuraModule`, `CrystalAuraModule`, `AnchorAuraModule`.
- Ротации: `RotationRequestManager`, `RotationStrategyRegistry`,
  `AuraHvHRotationStrategy`, `FixedRotationStrategy` (см. `19-rotation-aim.md`).
- Снапшоты: `LivingEntitySnapshot`, `CrystalPlayerSnapshot`,
  `EntityMotionTracker`, `BallisticInterceptSolver`, `CrystalCombatMath`.
- События: `AttackEntityEvent` (PRE/POST), `PlayerAttackEvent`,
  `PacketReceiveEvent`, `PlayerTickEvent`, `ClientWorldTickEvent`.

## Правила Combat

- Цели: проверяй `MC.player`, `MC.level`, дистанцию, жив/мертв,
  друг (`FriendRegistry`), бот (`AntiBotModule`), невидимость.
- Атаки/пакеты: только из клиентского потока. Проверяй
  `MC.getConnection()` / `MC.player.connection` на null.
- Ротации: не ставь напрямую без `RotationRequestManager`, если модуль
  конкурирует с аурой. Проверь `getRotationStrategies()`.
- Тайминги: `ElapsedTimer`, `AttackReadiness`, `AdaptiveHitTimingSelector`.
  Не используй `Thread.sleep` в клиентском потоке.
- Настройки: дистанция (`SliderSetting`), приоритеты целей (`ModeSetting`),
  задержки (`SliderSetting` + `withStep`), фильтры (`MultiToggleSetting`).

## Шаги

1. Прочитай эталонный модуль + связанные утилиты (`grep` по именам).
2. Создай модуль по шаблону из `01-new-module.md` + регистрация
   в `ModuleRegistry` (поле + геттер + `add()`).
3. Реализуй логику с null-проверками и проверкой `isEnabled()` чужих модулей.
4. Сборка, `git diff --stat`, отчёт. Если нужен миксин — см. `04-new-mixin.md`.

## Задача пользователя

[ВСТАВЬ: что должен делать модуль, настройки, приоритеты, античит-цели]
