# ПЛАН ПЕРЕНОСА SCAFFOLD: LiquidBounce (Kotlin) → Dimasik/glear (Java)

> Источник: `src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/world/scaffold/` —
> 30 файлов, **3362 строки** Kotlin.
> Цель: **работоспособность точь-в-точь (1:1)**, только Kotlin → Java.
> Лицензия источника: **GPL-3.0-or-later** (CCBlueX) — каждый портированный файл
> обязан сохранить copyright-заголовок/атрибуцию (п. K4).
> План: **70 пунктов** (0.1–0.3 выполнены при планировании, **осталось 67**).

---

## 0. ПРАВИЛА ПЕРЕНОСА (не нарушать)

1. **1:1 по логике**: каждая ветка, константа, формула, приоритет, рандом-диапазон
   переносятся как есть. Упрощения, «аналоги», оптимизации — только с пометкой
   `[!]` в отчёте и описанием расхождения (правило промпта 09-transfer-1to1).
2. **Только Kotlin → Java.** Никаких фич сверх того, что есть в LB-источнике.
3. Новый код — **читаемые имена** (англ.), без обфускации; `final` поля,
   константы строк, маленькие методы — стиль `AutoSprintModule`/`FullBrightModule`.
4. Всё в `glear/`. Коммиты/push — только по явной просьбе.
5. Каждый вызов MC-API **проверяется grep'ом по `glear/src`** (26.2, Yarn не
   публикуется). Код «по памяти из 1.21» — запрещён.

## 0.x ВЫПОЛНЕНО НА ЭТАПЕ ПЛАНИРОВАНИЯ

- **[x] 0.1** Прочитаны все 30 Kotlin-исходников scaffold-пакета (3362 стр.),
  выявлены все внешние зависимости LB-ядра.
- **[x] 0.2** Инвентарь зависимостей сверен с glear: найдены готовые адаптеры
  (`BlockPlacementController`, `HotbarSlotLease`, `TickRateScale`, `RotationStrategy`,
  `RotationRequestManager`, `RayTraceUtils`, `FakeLagModule`, `NoFallModule`,
  `SpeedModule`, `InputPredictor`, `MinMaxSetting`, `ChatMessages`, `WorldRenderEvent`)
  и выявлены пробелы (см. §Пробелы).
- **[x] 0.3** Зафиксированы архитектура, маппинг настроек, маппинг событий и
  приоритетов (см. ниже).

---

## 1. ЦЕЛЕВАЯ СТРУКТУРА ПАКЕТОВ

```
glear/src/main/java/sg/ec/
  Rotation.java                          ← A1 (запись yaw/pitch; НЕ путать с baritone.api.utils.Rotation)
  DirectionalInput.java                  ← A2
  math/Line.java                         ← A3
  blockfind/                             ← Этап B (общий инфраструктурный поиск цели)
    BlockOffsets.java                    ← B1
    TargetFinding.java                   ← B2
    BlockPlacementTarget.java            ← B3
    FaceTargetPositionFactory.java       ← B4
    RotationTargetPositionFactories.java ← B5
    AimMode.java                         ← B6
  ItemStackComparators.java              ← C2
  ComparatorChain.java                   ← C3
  movement/
    ScaffoldMovementMath.java            ← A4 (edge/strafe/direction math)
    scaffold/                            ← пакет модуля (D, E, F, G, H, I)
      ScaffoldModule.java                ← I1–I7
      ScaffoldBlockItemSelection.java    ← C1
      ScaffoldMovementPlanner.java       ← D1
      ScaffoldMovementPrediction.java    ← E1
      ScaffoldRenderer.java              ← J1
      technique/                         ← F1–F5
        normal/                          ← F6–F9
      feature/                           ← F10, G1–G9
      tower/                             ← H1–H7
```

Почему подпакет `scaffold/`: ~30 новых файлов не должны засорять `sg/ec/movement`
(34 файла); `ModuleRegistry` подключается обычным import. Общая инфраструктура
(`Rotation`, `DirectionalInput`, `Line`, `blockfind/`) — вне `scaffold/`, потому что
это кандидаты на повторное использование (там же будет проверка на дубликаты).

## 2. МАППИНГ НАСТРОЕК LiquidBounce → glear

| LB-конструктор | glear-тип | Примечание |
|---|---|---|
| `boolean(...)` | `BooleanSetting` | |
| `int(...)`, `float(...)` | `SliderSetting` + `.withStep(...)` | диапазоны как в LB |
| `intRange(...)`, `floatRange(...)` (случайное значение) | **`MinMaxSetting`** (уже есть в glear, `sample()`) | старый scaffold делал «Delay Min/Max» — MinMaxSetting чище |
| `enumChoice(...)` | `ModeSetting` + `SettingOption[]` | имена опций — ключи конфига, по образцу LB-тегов |
| `choices(...)` (режим-дерево Technique/Tower) | `ModeSetting` | |
| `multiEnumChoice(...)` | `MultiToggleSetting` | GodBridge `Modes`, Blink `FlushOn` |
| `tree(ToggleableValueGroup)` | `BooleanSetting "X"` + под-настройки с `visibleWhen(() -> x.getValue())` | предсказание, AutoBlock, все features |
| `ValueGroup` (нет тумблера) | группа настроек + `visibleWhen(parentEnabled)` | `BlockItemSelection` |
| `blocks(...)` (set блоков) | **`TextSetting`** через запятую | так же делал старый scaffold: `"tnt,cobweb,nether_portal"` |
| `Clicker(...)` | внутренний планировщик кликов (A8) + настройки CPS | |
| `tagBy` / `Tagged` | не нужен (теги LB для UI) | не переносим |

## 3. МАППИНГ СОБЫТИЙ И ПРИОРИТЕТОВ

glear: `EventListener<T>` поле класса + `this::method`, приоритет **больше = раньше**
(по умолчанию 0). LB: `EventPriorityConvention` (меньше = позже).

| LB-константа | LB value | glear priority | Назначение в scaffold |
|---|---|---|---|
| `FIRST_PRIORITY` | 1000 | **100** | reset `wasPlaced` (SprintControl) |
| `CRITICAL_MODIFICATION` | 500 | **90** | (резерв) |
| `MODEL_STATE` | −10 | **50** | `handleMovementInput` (optimal line), StabilizeMovement |
| `SAFETY_FEATURE` | −50 | **30** | ledge/eagle/speedlimiter/breezily input |
| `OBJECTION_AGAINST_EVERYTHING` | −100 | **10** | Down-фича (переопределяет sneak/safewalk) |
| `FINAL_DECISION` | −500 | **5** | (резерв) |
| `READ_FINAL_STATE` | −1000 | **0** | sequence-хендлеры Tower (Karhu/Pulldown) |

Соответствие событий LB → glear:

| LB-событие | glear-решение | Пункт |
|---|---|---|
| `GameTickEvent` | `PlayerTickEvent` (в мире) | I5, G1, G8 |
| `tickHandler` (повтор каждый тик) | слушатель `PlayerTickEvent` | все tick-хендлеры |
| `waitTicks(n)` (корутина) | счётчик отложенного действия (state machine) | I5 |
| `MovementInputEvent(directionalInput, jump, sneak)` | **существующий** `sg.ec.MovementInputEvent` (forward/backward/left/right/jump/sneak/sprint) — маппинг полей | A12, I4 |
| `RotationUpdateEvent` | **новое** событие, постить после обновления ротаций (аналог `RotationManager.kt:325`, точка — `SelectedRotationService`/`RotationRequestManager`) | A11.5 |
| `WorldChangeEvent` | сравнение ссылки `MC.level` в tick-хендлере (старый scaffold так делал: `Object world`) | I2 |
| `PlayerAfterJumpEvent` | **новое** событие + миксин (после `jumpFromGround`) | A11.1 |
| `PlayerJumpEvent(motion, yaw) : Cancellable` | **расширить существующий** `PlayerJumpEvent` полями motion/yaw + `CancellableEvent` (постинг уже есть: `LivingEntityAnimationHooksMixin`), слушатели ClawdPet/Script/CubeField не сломаются | A11.2 |
| `SprintEvent(directionalInput, sprint, source)` | **новое** `SprintStateEvent` + посты (INPUT/MOVEMENT_TICK/NETWORK) | A11.3 |
| `PlayerSafeWalkEvent` | **новое** событие + общий миксин `isStayingOnGroundSurface` (на месте удалённого `glear$scaffoldSafeWalk`) | A11.4 |
| `BlinkPacketEvent` | интеграция с `FakeLagModule` (очередь исходящих пакетов) | A11.6 |
| `BlockCountChangeEvent` | **новое** событие (потребителей в glear нет — постить без слушателей; LB тоже шлёт только в WebSocket) | A11.7 |
| `PlayerSafeWalkEvent`/`SequenceHandler`/`tickUntil` | state machine на счётчиках тиков | A11, H5 |

## 4. ПРОБЕЛЫ glear (честный список — закрыть или зафиксировать расхождение)

| Пробел LB-зависимости | Решение |
|---|---|
| `ModuleFreeze` (используется в NormalTechnique: `BlockPosOffsets.FULL`) | в glear **нет Freeze-модуля** → ветка `if (Freeze.running)` переносится заглушкой `false` **с пометкой [!] в отчёте** (не выдумывать модуль) |
| `PlayerSimulationCache` (GodBridge: снапшот на тик +1, `clipLedged`) | использовать существующий `InputPredictor.simulateLocalPlayer(1)` + воспроизвести проверку ledge; если семантика не совпадает — сверить с LB-кодом и указать расхождение |
| `ModuleDebug` (debugGeometry/debugParameter) | **заглушки no-op** (debug-инфраструктуры в glear нет) — поведение игры не зависит от неё |
| `isEqual1_8` (Hypixel Tower предупреждение) | найти в glear проверку протокола/версии (grep `1.8`/`protocol`); нет — предупреждение в `ChatMessages` с честной пометкой |
| `awardStat(Stats.JUMP)` (Motion/Vulcan tower) | проверить наличие `awardStat` в 26.2 grep'ом; нет — опустить с пометкой [!] |
| `ModuleSafeWalk.safeWalkChoices` | в glear модуля SafeWalk нет — режимы SafeWalk в настройках Scaffold заменить на BooleanSetting `SafeWalk` + миксин-хук (A11.4), с пометкой расхождения |
| `NoFallBlink.waitUntilGround` | адаптер на `NoFallModule` (проверить его структуру; нет нужного флага — флаг внутри ScaffoldModule + связка, пометить) |
| `BlockCountChange` WebSocket | не переносить (внешняя интеграция LB) |

---

## 5. ПУНКТЫ ПЛАНА

### Этап A — Инфраструктура (12 пунктов) — **без него ничего не соберётся**

- **[x] A1** `sg/ec/Rotation.java` ← `utils/aiming/data/Rotation.kt` (86 стр.):
  record(yaw, pitch, isNormalized), `lookingAt`, `fromRotationVec`, `directionVector`,
  `normalize()` (GCD-фикс из `RotationFinding` — подмножество), `withFixedYaw`,
  `xRot/yRot`. Проверить конфликт: `baritone.api.utils.Rotation` — другой пакет, ок.
- **[x] A2** `sg/ec/DirectionalInput.java` ← `utils/movement/DirectionalInput.kt` (99):
  record(forwards, backwards, left, right), `NONE`, конструктор из `player.input`,
  `isMoving`, `copy(...)`, равенство. Зависимостей от LB нет.
- **[x] A3** `sg/ec/math/Line.java` ← `utils/math/geometry/Line.kt`: pos+direction,
  `getNearestPointTo(Vec3)`, `getNearestPointTo(BlockPos)`, проверки. Нужен для
  планировщика/предикта/стабилизации.
- **[x] A4** `sg/ec/movement/ScaffoldMovementMath.java` ← подмножество
  `utils/entity/EntityExtensions.kt` + `utils/movement/MovementUtils.kt`:
  `getMovementDirectionOfInput` (2 перегрузки), `getDegreesRelativeToView`,
  `getDirectionalInputForDegrees`, `findEdgeCollision`, `withStrafe`,
  `horizontalSpeed`, `airTicks`, `moving`, `isCloseToEdge(distance)`.
  **Перед реализацией**: grep по `sg/ec` — нет ли уже в `MathUtils`/других
  (дубликаты запрещены).
- **[x] A5** `traceFromPlayer`/`traceFromPoint` ← `utils/raytracing/Raytracing.kt:55,71`
  → обёртка поверх `RayTraceUtils`/`MC.level.clip` (ClipContext OUTLINE/NONE,
  range = max(blockInteractionRange, entityInteractionRange) — **проверить имена
  26.2 grep'ом**).
- **[x] A6** Адаптер тихого хотбара ← `utils/client/SilentHotbar.kt` (117) поверх
  **существующего** `sg/ec/HotbarSlotLease` (`acquire(owner, slot, waitForNextTick)`,
  `release(owner)`): `selectSlotSilently(owner, slot, resetDelayTicks)` +
  `resetSlot(owner)` — точная семантика LB (слот возвращается через N тиков).
- **[x] A7** Адаптер таймера ← `utils/client/Timer.kt` (59) поверх
  **существующего** `sg/ec/TickRateScale` (`override(scale, durationMillis)` /
  `clearOverride()`): `requestTimerSpeed(speed, priority, provider)` с учётом
  конкуренции (сейчас вызывают Scaffold-таймер и Tower-Karhu — оставить приоритет
  как в LB `IMPORTANT_FOR_USAGE_1`).
- **[x] A8** Кликер ← `utils/clicking/Clicker.kt` (подмножество: `isClickTick`,
  `click {}`, maxCps=100, `failedAttemptsOnly`) для `SimulatePlacementAttempts`.
  Сверить со старым `ScaffoldClicker` (восстановить из git:
  `git show HEAD:glear/src/main/java/sg/ec/movement/ScaffoldClicker.java`) —
  glear-идиома, но семантика = LB.
- **[x] A9** `doPlacement(hitResult, rotation, hand, onPlacementSuccess, swingMode)`
  ← `utils/block/BlockExtensions.kt:523` + `SwingMode` enum
  (DO_NOT_HIDE, HIDE_FOR_BOTH, HIDE_FOR_CLIENT, HIDE_FOR_SERVER) → обёртка над
  **существующим** `sg/ec/BlockPlacementController` (288 стр., обфусцирован —
  читать тело!) + ручные swing-варианты (старый scaffold имел ту же настройку Swing).
  Обратить внимание: LB-версия без «окружающих проверок» `startUseItem` —
  сохранить это поведение.
- **[x] A10** Ротации ← `utils/aiming/RotationManager.kt:setRotationTarget` (174) +
  `RotationsValueGroup.kt` (97) + подмножество `RotationFinding.kt` (693 — взять
  только: angle-smooth режимы/`calculateTicks`, GCD, normalize, clamp pitch) →
  класс `ScaffoldRotationStrategy extends sg.ec.RotationStrategy` (существующий),
  регистрация через `RotationRequestManager` с priority **40**
  (`IMPORTANT_FOR_PLAYER_LIFE` = 40; старый scaffold использовал ровно 40).
  + отправка `ServerboundMovePlayerPacket.PosRot` для режимов OnTick/OnTickSnap
  (как в LB tickHandler).
- **[x] A11** События (7 подпунктов):
  - **A11.1** `PlayerAfterJumpEvent` (новый) + точка постинга (миксин после прыжка).
  - **A11.2** Расширить `PlayerJumpEvent`: `motion`, `yaw`, cancellable;
    заполнение в `LivingEntityAnimationHooksMixin` (там уже постится).
  - **A11.3** `SprintStateEvent(directionalInput, sprint, source)` + 3 точки постинга
    (input/movement tick/network) — изучить миксины спринта (`SprintStartEvent`,
    `SprintSyncEvent` — как они постятся).
  - **A11.4** `PlayerSafeWalkEvent` + общий миксин на `isStayingOnGroundSurface()Z`
    (аналог удалённого `glear$scaffoldSafeWalk`, но с постом события вместо жёсткой
    привязки к модулю); **запись в `dimasik.mixins.json`**.
  - **A11.5** `RotationUpdateEvent` — найти точку после обновления ротаций в glear
    (аналог `RotationManager.kt:325`) и постить там.
  - **A11.6** Blink — `BlinkPacketEvent`-эквивалент поверх очереди `FakeLagModule`
    (167 стр., обфусцирован — изучить `PacketSendEvent`-хендлер `Ц(...)`).
  - **A11.7** `BlockCountChangeEvent(nextBlock, count)` — создать и постить из
    tick-хендлера (потребителей нет — как в LB).
- **[x] A12** Таблица приоритетов (§3) применить ко **всем** слушателям scaffold;
  проверить, что конфликтов с чужими слушателями `MovementInputEvent`/`PlayerTickEvent`
  нет (grep по приоритетам).

### Этап B — Поиск цели установки (targetfinding), 879 стр. LB (6 пунктов)

- **[x] B1** `BlockPosOffsets.java` ← `BlockPosOffsets.kt` (60): NORMAL, DOWN, FULL
  наборы офсетов.
- **[x] B2** `TargetFinding.java` ← `TargetFinding.kt` (413): `BlockPlacementTargetFindingOptions`,
  `BlockOffsetOptions`, `FaceHandlingOptions`, `PlayerLocationOnPlacement`,
  `findBestBlockPlacementTarget`, компараторы `leastBlockDistanceToLine/Pos`.
- **[x] B3** `BlockPlacementTarget.java` ← (в `TargetFinding.kt:359`): placedBlock,
  rotation, blockHitResult, interactedBlockPos, `doesCrosshairTargetMatchRequirements`.
- **[x] B4** `FaceTargetPositionFactory.java` ← начало `FaceTargetPositionFactory.kt`:
  базовый класс + `PositionFactoryConfiguration` + `CenterTargetPositionFactory`
  + `RandomTargetPositionFactory`.
- **[x] B5** `RotationTargetPositionFactories.java` ← остальное `FaceTargetPositionFactory.kt`
  (406 стр.): `StabilizedRotationTargetPositionFactory` (161), `NearestRotation`,
  `ReverseYaw`, `DiagonalYaw`, `AngleYaw`, `EdgePoint`.
- **[x] B6** `AimMode.java` enum ← (CENTER, RANDOM, STABILIZED, NEAREST_ROTATION,
  REVERSE_YAW, DIAGONAL_YAW, ANGLE_YAW, EDGE_POINT).

### Этап C — Выбор блоков (3 пункта)

- **[x] C1** `ScaffoldBlockItemSelection.java` ← (106): `isValidBlock` (entityCanStandOnFace
  — **сигнатуру 26.2 проверить**), FallingBlock-фильтр, disallowed/unfavorable
  (настройки-списки через `TextSetting`), `isBlockUnfavourable` (friction/speedFactor/
  jumpFactor/BaseEntityBlock/isCollisionShapeFullBlock).
- **[x] C2** `ItemStackComparators.java` ← `ItemStackComparators.kt` (132):
  `PreferFavourableBlocks`, `PreferSolidBlocks`, `PreferFullCubeBlocks`,
  `PreferWalkableBlocks`, `PreferAverageHardBlocks(neutralRange)`, `PreferStackSize`
  (PREFER_MORE/FEWER).
- **[x] C3** `ComparatorChain.java` ← `sorting/ComparatorChain.kt` (57).

### Этап D — Планировщик движения (2 пункта)

- **[x] D1** `ScaffoldMovementPlanner.java` ← (323): `SupportReference`,
  `SupportCandidate` (compareTo с эпсилонами 1e-3/0.02), `collectSupportCandidates`
  (сетка офсетов ±0.301), `chooseStableSupportCandidate` (гистерезис к последнему
  поставленному), `getOptimalMovementLine`, `fitLinesThroughLastPlacedBlocks`,
  `divergesTooMuchFromDirection` (cos60°), `chooseDirection` (гистерезис 30°,
  8 направлений), `trackPlacedBlock` (deque=4), `reset`, `getCurrentSupportReference`.
- **[x] D2** Построчная сверка D1 с Kotlin (константы, порядок сравнений, epsilon).

### Этап E — Предсказание позиции (1 пункт)

- **[x] E1** `ScaffoldMovementPrediction.java` ← (155): `lastPlacementOffsets`
  (deque=4), `onPlace`, `getAvgPlacementPos`, `getPredictedPlacementPos`
  (bootstrapBackoff 0.2, predictionCutoffDistance 0.05, warmupPlacements 2,
  lerp/`yRot`), `getFallOffPositionOnLine` (через `findEdgeCollision` из A4),
  `reset`, `onDisabled`.

### Этап F — Техники (10 пунктов)

- **[x] F1** `ScaffoldTechnique.java` ← `ScaffoldTechnique.kt` (63): абстрактный
  `findPlacementTarget`, `getRotations`, `getCrosshairTarget` (traceFromPlayer),
  `priorityComparator`.
- **[x] F2** `ScaffoldNormalTechnique.java` ← (181): выбор офсетов
  (Freeze/Down/Normal — см. §Пробелы), `getFacePositionFactoryForConfig`
  (8 режимов AimMode), `getRotations` (Telly doNotAim: REVERSE/RESET;
  requiresSight), `getCrosshairTarget` (приоритет видимого hit + Down-fallback),
  `randomization` (±0.02, сброс ±0.01 после прыжка).
- **[x] F3** `ScaffoldExpandTechnique.java` ← (95): expandLength 1..10, `expandPos`
  (sin/cos по yaw), loop `0..length`, ротация в центр блока, fallback `blockHitResult`.
- **[x] F4** `ScaffoldGodBridgeTechnique.java` ← (227): ledge-расширение
  (snapshot+1 → `clipLedged` → trace → выбор Mode: Jump/Sneak/StopInput/Backwards,
  forceSneakBelowCount, sneakTime, `canJumpTwoBlocksHigh` — интеграция прыжка
  0.08/0.98), ротации: no-input (yaw кратен 90 → +45, pitch 75), straight
  (isOnRightSide-логика, 75.7), diagonal (75.6).
- **[x] F5** `ScaffoldBreezilyTechnique.java` ← (168): input-хендлер (breezily
  edge-strafe: 500мс окно, Direction.fromYRot, edgeDistance random 0.45..0.5),
  ротации (80 / 75.6 / 75).
- **[x] F6** `ScaffoldDownFeature.java` ← (51): shouldGoDown (Shift),
  shouldFallOffBlock, хуки sneak/safewalk с приоритетом OBJECTION.
- **[x] F7** `ScaffoldEagleFeature.java` ← (75): shouldEagle (isCloseToEdge,
  onlyOnGround, placedBlocks==0, blocksToEagle random), onBlockPlacement.
- **[x] F8** `ScaffoldTellyFeature.java` ← (93): doNotAim/isTellyBridging,
  ticksUntilJump/jumpTicks random, REVERSE/RESET режимы, хендлеры GameTick/
  MovementInput/AfterJump.
- **[x] F9** `ScaffoldStabilizeMovementFeature.java` ← (79): отклонение от линии
  0.2/0.075, `getDegreesRelativeToView`+`getDirectionalInputForDegrees`, приоритет MODEL_STATE.
- **[x] F10** `ScaffoldLedgeFeature.java` ← (72): `LedgeAction` record, `ledge()`
  (isCloseToEdge → calculateTicks → sneakTime=max(1,ticks)), `ScaffoldLedgeExtension`
  (fun interface → Java interface).

### Этап G — Features модуля (9 пунктов)

- **[x] G1** `ScaffoldAccelerationFeature.java` ← (39): множитель deltaMovement x/z.
- **[x] G2** `ScaffoldAutoBlockFeature.java` ← (28): alwaysHoldBlock, slotResetDelay,
  doNotUseBelowCount.
- **[x] G3** `ScaffoldBlinkFeature.java` ← (87): pulse time random 50..250мс,
  FlushOn multi-enum (Place/Towering/Sneaking/NotSneaking/OnGround/InAir),
  интеграция с A11.6.
- **[x] G4** `ScaffoldCeilingFeature.java` ← (27): canConstructCeiling.
- **[x] G5** `ScaffoldHeadHitterFeature.java` ← (46): canHeadHit (above(2) collision),
  jumpCooldown random, `jumpFromGround()` (в glear уже используется — ок).
- **[x] G6** `ScaffoldJumpStrafe.java` ← (61): afterJump → withStrafe
  (straightSpeed/diagonalSpeed random).
- **[x] G7** `ScaffoldSpeedLimiterFeature.java` ← (40): horizontalSpeed > limit → NONE.
- **[x] G8** `ScaffoldSprintControlFeature.java` ← (148): 5 режимов × client/server
  (DO_NOT_CHANGE, FORCE_SPRINT, FORCE_NO_SPRINT, NO_SPRINT_ON_PLACE,
  NO_SPRINT_ON_GROUND), wasPlaced, приоритеты FIRST/MODEL_STATE — зависит от A11.3.
- **[x] G9** `ScaffoldStrafeFeature.java` ← (84): speed 0.247, hypixel-режим
  (0.207/0.295 со Speed-эффектом/0.098 по таймеру, `MobEffects.SPEED` — проверить
  имя 26.2), onlyOnGround, гашение ×0.5 при отключении.

### Этап H — Tower (7 пунктов)

- **[x] H1** `ScaffoldTower.java` ← (39): абстрактный `getTargetedPosition` (below).
- **[x] H2** `ScaffoldTowerNone.java` ← (21).
- **[x] H3** `ScaffoldTowerMotion.java` ← (71): jumpOffPosition, triggerHeight 0.78,
  truncate Y, motion 0.42, slow, `awardStat(Stats.JUMP)` — **проверить 26.2**.
- **[x] H4** `ScaffoldTowerPulldown.java` ← (44): sequence на PlayerJumpEvent →
  tickUntil(y<trigger && !onGround) → isBlockBelow → y=-1.0 (state machine).
- **[x] H5** `ScaffoldTowerKarhu.java` ← (57): timerSpeed 5, trigger 0.06,
  pulldown, tickUntil-цепочки (READ_FINAL_STATE).
- **[x] H6** `ScaffoldTowerVulcan.java` ← (57): чёт/нечет таймера 0.7/0.42/0.6,
  пакетный сдвиг x/z+=0.1 при статике (PacketSendEvent).
- **[x] H7** `ScaffoldTowerHypixel.java` ← (74): 0.42/-0.38, проверка протокола
  1.8 (§Пробелы), предупреждения в чат один раз.

### Этап I — Ядро модуля (7 пунктов)

- **[x] I1** Каркас `ScaffoldModule.java`: все настройки по §2 (Delay MinMax 0..40,
  MinDist, Timer, Technique, SameY 5 режимов, Tower 6, SafeWalk, Swing,
  RotationTiming, ConsiderInventory, AutoSpeed, Ledge, Render, группы tree),
  `SameYMode` enum с лямбдами-стратегиями (в Java — switch/метод),
  состояние (placementY, forceSneak, startY, jumps, nextBlock, wasTowering,
  currentTarget, currentOptimalLine, rawInput).
- **[x] I2** Lifecycle: `onEnabled` (placementY/startY/jumps=2, planner.reset),
  `onDisabled`/`reset` (NoFall-флаг, silent slot, renderer.clearSilently...),
  world-change сброс (сравнение `MC.level`).
- **[x] I3** `rotationUpdateHandler` ← (RotationUpdateEvent): best hotbar slot
  (`findBestValidHotbarSlotForTarget` + `BLOCK_COMPARATOR_FOR_HOTBAR/INVENTORY`),
  `blockCount` (offhand + autoBlock-слоты), predictedPos/pose (Eagle CROUCHING),
  `technique.findPlacementTarget`, setRotationTarget при NORMAL.
- **[x] I4** Ввод: `handleMovementInput` (MODEL_STATE: optimalLine/rawInput) +
  `movementInputHandler` (SAFETY: forceSneak, ledge → jump/stopInput/stepBack/sneak).
- **[x] I5** `tickHandler` — главный конвейер: renderCount, placementY/jumps на
  земле, startY при удержании прыжка, выбор ротации по RotationTiming,
  crosshair target, delay random, silent block selection, `simulatePlacementAttempts`
  + Clicker, `doPlacement`, PosRot-снапшоты OnTick/OnTickSnap, `onPlace` предикта,
  `waitTicks` (state machine).
- **[x] I6** Хелперы: `getTargetedPosition` (tower/down/ceiling/jump/sameY),
  `isValidCrosshairTarget` (minDist по осям), `simulatePlacementAttempts`
  (UseOnContext/BlockPlaceContext — API 26.2 проверить),
  `handleSilentBlockSelection`, `findPlaceableSlots`.
- **[x] I7** `timerHandler` (Timer setting) + `autoSpeed` →
  `SpeedModule` (grep его API: включать на время scaffold, выключать — сверить
  с LB `ModuleSpeed`-семантикой).

### Этап J — Рендер (1 пункт)

- **[x] J1** `ScaffoldRenderer.java` ← `utils/render/placement/PlacementRenderer.kt`
  (207) + `PlacementRenderHandler.kt` (297): addBlock/clearSilently/draw
  на `WorldRenderEvent` (glear-аналог). Свериться со старым `ScaffoldEffects`
  (git HEAD) — он уже рисует по-глэру; реализация = LB-семантика (keep=false,
  «Render» вкл по умолчанию, исчезновение по таймауту).

### Этап K — Интеграция (5 пунктов)

- **[x] K1** `ModuleRegistry`: поле + геттер `getScaffold()` + `this.add(...)`
  (3 места, как в главном промпте).
- **[x] K2** Миксины: все новые из A11 — классы в `sg.mx` + **записи в
  `dimasik.mixins.json`** (иначе не применятся); существующие не трогать.
- **[x] K3** Кросс-модульные связи: NoFall (A11-флаг), Speed (I7), SafeWalk (A11.4),
  Freeze (заглушка — §Пробелы), Debug (no-op), ChatMessages для предупреждений H7.
- **[x] K4** GPL-3.0 заголовки/атрибуция в каждом портированном файле
  («Adapted from LiquidBounce (c) 2015-2026 CCBlueX, GPL-3.0-or-later» —
  практика старого scaffold).
- **[x] K5** RU-описание модуля + проверка, что все настройки сохраняются
  (`Module.saveSettings` — только поддерживаемые типы), ключи конфига = имена из LB.

### Этап L — Проверка (4 пункта)

- **[x] L1** Статическая сверка: grep — ни одного упоминания LB-пакетов/имён в
  Java; каждый используемый MC-API найден в `glear/src` (26.2); событие, на
  которое подписаны, реально постится (`grep "post(new"` в `sg/mx`); null-проверки
  `MC.player`/`MC.level`/`MC.getConnection()` во всех хендлерах; hot-path без
  new/стримов/лямбд/боксинга в tick/render.
- **[ ] L2** Сборка `./gradlew build` (Java 25, wrapper `glear/gradle/` — проверить
  наличие). **В песочнице Arena Java нет** → сборку запускает владелец, либо
  установим JDK в рабочей среде; без неё отчёт честно помечает «не проверено».
- **[x] L3** Построчная сверка 1:1 по чек-листу из 30 исходников (каждый файл →
  его Java-аналог: константы, формулы, приоритеты, рандом-диапазоны).
- **[ ] L4** Смоук в игре (владелец): мост вперёд/назад/по диагонали, все 4
  техники, 6 tower-режимов, SameY 5 режимов, Down/Eagle/Telly/GodBridge/Breezily,
  AutoBlock+silent slot, Blink, предикт/стабилизация, ротации Normal/OnTick/OnTickSnap.

---

## 6. ОЦЕНКА ОБЪЁМА

| Этап | Файлов LB | Строк LB | Пунктов |
|---|---|---|---|
| A Инфраструктура | ~12 утилит LB | ~1600 (подмножества) | 12 |
| B TargetFinding | 3 | 879 | 6 |
| C Выбор блоков | 3 | 295 | 3 |
| D Планировщик | 1 | 323 | 2 |
| E Предсказание | 1 | 155 | 1 |
| F Техники | 10 | 1032+298=1330 | 10 |
| G Features | 9 | 571 | 9 |
| H Tower | 7 | 363 | 7 |
| I Ядро | 1 (751) | 751 | 7 |
| J Рендер | 2 | 504 | 1 |
| K Интеграция | — | — | 5 |
| L Проверка | — | — | 4 |
| **ИТОГО** | **30 + ~12 утилит** | **3362 + инфраструктура** | **67** |

Java-кода выйдет больше примерно на 20–30% (~4200–4800 строк с инфраструктурой).
Порядок этапов = порядок зависимостей: **A → B → C → D → E → F → G → H → I → J → K → L**.

## 7. ЧЕК-ЛИСТ ПРИЁМКИ (каждый пункт закрывает перенос)

- [ ] Все 30 файлов-источников имеют Java-аналог, сверен построчно (L3).
- [ ] Ни одной фичи «сверх LB» и ни одного упрощения без пометки [!].
- [ ] Регистрация в `ModuleRegistry` (3 места), миксины в `dimasik.mixins.json`.
- [ ] Настройки сохраняются в конфиг (только поддерживаемые типы).
- [ ] null-проверки, hot-path чист, события постятся, приоритеты по §3.
- [ ] GPL-атрибуция в файлов-потомках.
- [ ] Сборка + смоук пройдены (L2/L4) либо честно помечены «не проверено».

## 8. ИТОГ ПЛАНА

**Всего пунктов: 70** (0.1–0.3 — подготовка, выполнены; **67 пунктов переноса —
не начаты**).

> **Осталось пунктов для полного переноса: 67 из 70.**
