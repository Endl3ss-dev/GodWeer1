# Промпт: ротации, аим, предикт

Скопируй этот текст в AI-агента ПОСЛЕ главного промпта (PROMPT_FOR_AI.md).

---

Ты работаешь в проекте Dimasik (glear, Minecraft 26.2, Java 25, Fabric).
Задача: работа с РОТАЦИЯМИ / АИМОМ / ПРЕДИКТОМ.

## Как устроены ротации

- Менеджеры: `RotationRequestManager`, `RotationStrategyRegistry`,
  `RotationAppliedEvent`, `CameraRotationEvent`, `FireworkRotationEvent`.
- Стратегии: `FixedRotationStrategy`, `AuraHvHRotationStrategy`,
  `BaritoneRotationStrategy`, `AimMotionLibrary`.
- Снапшоты/предикт: `LivingEntitySnapshot` (+ `MotionState`),
  `EntityMotionTracker`, `EntityMotionEstimator`, `EntityMovementPredictor`,
  `BallisticInterceptSolver`, `CrystalCombatMath`, `ElytraBoostPredictor`,
  `AttackReadinessPredictor`, `PredictionModule`.
- Математика: `MathUtils.getRotationTo(...)`, `AabbAimMath`,
  `AngleStatisticsMath`, `DepthProjection`, `RayTraceUtils`.
- Пример доступа: `DimasikClient.getInstance().getManagers()
  .getRotationRequests()` / `.getRotationStrategies()`.

## Правила

- Не ставь ротации напрямую в обход `RotationRequestManager`,
  если модуль конкурирует с аурой/барритоном. Проверь приоритеты.
- Предикт: используй существующие снапшоты/трекеры, не пиши свой
  с нуля без нужды. Проверь `grep` по `Snapshot`/`Predictor`/`Tracker`.
- Проверяй `MC.player`, `MC.level`, цель (жив, дистанция, друг/бот).
- Настройки: плавность (`SliderSetting`), режимы (`ModeSetting`),
  фильтры целей (`MultiToggleSetting`).

## Шаги

1. Прочитай похожий модуль + нужную стратегию/снапшот.
2. Реализуй через менеджеры/утилиты, с null-проверками.
3. Сборка, `git diff --stat`, отчёт.

## Задача пользователя

[ВСТАВЬ: что должен делать аим/предикт, цели, плавность, режимы]
