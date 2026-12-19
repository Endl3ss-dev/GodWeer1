# ПЛАН: перенос Scaffold из LiquidBounce в Dimasik (glear)

Дата: 2026-12-18
Источник: `/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/world/scaffold/` (клиент LiquidBounce, GPL-3.0)
Приёмник: `glear/` (Dimasik, MC 26.2, Java 25, Fabric, Loom 1.17.21)
Язык реализации: **Kotlin через мод Fabric Language Kotlin** (решение принято владельцем)
Промпты-основания: `docs/prompts/09-transfer-1to1.md` (перенос 1:1), `01-new-module.md`, `02-new-setting.md`, `03-new-event.md`, `РАЗБАЛОВКА.txt` (режим 100%)

---

## 0. Scope (строго по указаниям владельца)

### 0.1. ПЕРЕНОСИМ (19 файлов, 2405 строк scaffold-кода)

| # | Файл LB | Строк | Что это |
|---|---------|-------|---------|
| 1 | `ModuleScaffold.kt` | 751 | ядро модуля |
| 2 | `ScaffoldBlockItemSelection.kt` | 106 | списки блоков (Disallowed/Unfavorable) |
| 3 | `ScaffoldMovementPlanner.kt` | 323 | оптимальная линия движения под мост |
| 4 | `features/ScaffoldAccelerationFeature.kt` | 39 | ускорение при ставке |
| 5 | `features/ScaffoldAutoBlockFeature.kt` | 28 | тихий автовыбор блока |
| 6 | `features/ScaffoldHeadHitterFeature.kt` | 46 | битьё головой под потолком |
| 7 | `features/ScaffoldLedgeFeature.kt` | 72 | ledge (jump/sneak/stepBack у края) |
| 8 | `features/ScaffoldMovementPrediction.kt` | 155 | предсказание позиции для ставки |
| 9 | `features/ScaffoldSpeedLimiterFeature.kt` | 40 | лимит скорости |
| 10 | `features/ScaffoldSprintControlFeature.kt` | 148 | контроль спринта (client/server) |
| 11 | `techniques/ScaffoldTechnique.kt` | 63 | база техник |
| 12 | `techniques/ScaffoldNormalTechnique.kt` | 181 | Normal |
| 13 | `techniques/ScaffoldExpandTechnique.kt` | 95 | Expand |
| 14 | `techniques/normal/ScaffoldDownFeature.kt` | 51 | Down (спуск вниз) |
| 15 | `techniques/normal/ScaffoldEagleFeature.kt` | 75 | Eagle (присесть на краю) |
| 16 | `techniques/normal/ScaffoldStabilizeMovementFeature.kt` | 79 | стабилизация движения |
| 17 | `techniques/normal/ScaffoldTellyFeature.kt` | 93 | Telly |
| 18 | `tower/ScaffoldTower.kt` | 39 | база тавера (нужна только для настройки) |
| 19 | `tower/ScaffoldTowerNone.kt` | 21 | режим None |

### 0.2. НЕ ПЕРЕНОСИМ (11 файлов, 957 строк) — по указанию владельца

| Файл | Строк | Причина |
|------|-------|---------|
| `features/ScaffoldBlinkFeature.kt` | 87 | исключён владельцем |
| `features/ScaffoldCeilingFeature.kt` | 27 | исключён владельцем |
| `features/ScaffoldStrafeFeature.kt` | 84 | исключён владельцем |
| `features/ScaffoldJumpStrafe.kt` | 61 | исключён владельцем |
| `techniques/ScaffoldBreezilyTechnique.kt` | 168 | исключён владельцем |
| `techniques/ScaffoldGodBridgeTechnique.kt` | 227 | исключён владельцем |
| `tower/ScaffoldTowerHypixel.kt` | 74 | tower не переносим |
| `tower/ScaffoldTowerKarhu.kt` | 57 | tower не переносим |
| `tower/ScaffoldTowerMotion.kt` | 71 | tower не переносим |
| `tower/ScaffoldTowerPulldown.kt` | 44 | tower не переносим |
| `tower/ScaffoldTowerVulcan.kt` | 57 | tower не переносим |

### 0.3. Частичные ограничения

1. **Tower**: настройка `Tower` остаётся, но содержит ТОЛЬКО режим `None` (дефолт None). Логика `isTowering`/`wasTowering` всегда false — ветки с tower в `getTargetedPosition` сохраняются мёртвыми (чтобы будущие режимы можно было добавить без переделки).
2. **Technique**: только `Normal` и `Expand` (выпиливаются `GodBridge`, `Breezily` из массива choices).
3. **MovementCorrection**: остаётся ТОЛЬКО `Silent`. Настройки выбора нет — режим захардкожен (см. §5.6).
4. **Hot-path правило РАЗБАЛОВКИ** (п.4 чек-листа): в tick/render/packet-путях перенесённого Kotlin-кода убираем аллокации (лямбды в `firstOrNull{}`, `buildList`, итераторы) — механическая правка без изменения логики, отмечается в отчёте.

---

## 1. Сборка: Kotlin + Fabric Language Kotlin (Фаза 0)

### 1.1. Изменения в build-файлах

`glear/settings.gradle` — уже содержит `gradlePluginPortal()` в pluginManagement → KGP доступен, менять не надо.

`glear/build.gradle` — добавить:

```groovy
plugins {
    id 'net.fabricmc.fabric-loom' version "${loom_version}"
    id 'org.jetbrains.kotlin.jvm' version '2.5.0'   // версия под FLK, см. §1.2
}

dependencies {
    // ... существующие ...
    modImplementation "net.fabricmc:fabric-language-kotlin:1.14.4+kotlin.2.5.0"
}

kotlin {
    jvmToolchain(25)
}
```

`glear/src/main/resources/fabric.mod.json` — добавить в `depends`:

```json
"fabric-language-kotlin": "*"
```

Kotlin-исходники: `src/main/kotlin/**` — KGP добавляет автоматически. Смешанная компиляция Java+Kotlin из коробки: Kotlin компилируется первым, Java-код видит Kotlin-классы.

### 1.2. Выбор версий (проверено по CurseForge/Modrinth, 2026-12)

| FLK | Kotlin | Поддержка 26.2 |
|-----|--------|----------------|
| **1.14.4+kotlin.2.5.0** (рекомендую) | 2.5.0 | ✓ (26.4, 26.3, **26.2**, 26.1.x, 1.21.x) |
| 1.14.2+kotlin.2.4.21 (fallback) | 2.4.21 | ✓ (26.3, **26.2**, 26.1.x) |
| 1.14.0+kotlin.2.4.20 | 2.4.20 | ✓ (26.2+46) |

KGP подбирается = версии Kotlin из FLK (2.5.0), чтобы stdlib не расходился.

### 1.3. Честные ограничения песочницы (согласно РАЗБАЛОВКЕ, чек-лист п.2)

- В песочнице **нет `java`**, **нет `glear/gradle/`** (wrapper jar отсутствует), **нет сети** до `maven.fabricmc.net` / `plugins.gradle.org` / `repo1.maven.org`.
- **Сборку здесь запустить физически невозможно.** Я не выдаю сборку за выполненную.
- Точка проверки Фазы 0: владелец запускает `gradlew build` у себя (D:\...\glear) и подтверждает, что пустой Kotlin-класс собрался. Только после этого идём дальше.
- Риски Фазы 0: совместимость KGP 2.5.0 с Gradle-версией, которую тянет Loom 1.17.21; поддержка `jvmTarget 25` в KGP (fallback: `jvmTarget 21` — bytecode v65 читается Java 25, смешанная компиляция не ломается).

---

## 2. Стратегия переноса — как мне удобнее работать

Принцип (из промпта 09 + практика старого ScaffoldModule): **три слоя, три разных отношения к коду.**

### Слой A. ПОРТ КАК ЕСТЬ (Kotlin → Kotlin, дословно)
Чистая логика/математика без привязки к инфраструктуре LB. Копируем файл, меняем package/импорты, сохраняем GPL-шапки:
- `utils/block/targetfinding/*` (3 файла, 879 строк: `TargetFinding.kt`, `BlockPosOffsets.kt`, `FaceTargetPositionFactory.kt`) — весь target-finding с фабриками позиций (Center, EdgePoint, AngleYaw, DiagonalYaw, NearestRotation, ReverseYaw, Stabilized, Random). Сердце техник.
- `utils/aiming/data/Rotation.kt` (179) +最小 extensions (`withFixedYaw`).
- `utils/math/geometry/Line.kt` + математические extension-функции (`copy/minus/plus/toBlockPos/center/topCenter/bottomCenter/withLength/allEmpty/average/horizontalDistanceToSqr/toRadians/multiply`).
- `utils/movement/` (`DirectionalInput`, `getDegreesRelativeToView`, `getDirectionalInputForDegrees`, `findEdgeCollision`).
- `utils/sorting/ComparatorChain.kt` + `utils/item/Prefer*.kt` (6 компараторов выбора блока) + `getBlock`/`blockSortedSetOf`.
- `utils/client/SilentHotbar.kt` — тихий хотбар (нужен AutoBlock).
- `utils/kotlin/Priority.kt` + `EventPriorityConvention` — константы приоритетов (таблица соответствия §5.4).
- entity-extensions (`moving`, `rotation`, `horizontalSpeed`, `airTicks`, `isCloseToEdge`, `getMovementDirectionOfInput`) — один маленький Kotlin-файл `ScaffoldEntityExt.kt`, если grep не найдёт готовых аналогов в `sg/ec`.

### Слой B. АДАПТАЦИЯ НА glear (меняем «швы», логика та же)
Всё, что стыкуется с инфраструктурой: модуль, настройки, события, ротация, размещение, рендер, таймер. **Эталон решений — существующий `sg/ec/movement/ScaffoldModule.java` (2166 строк): он уже решил 80% этих швов для glear.** Где LB-паттерн уже имеет glear-аналог — повторяем решение старого scaffold, а не изобретаем.

### Слой C. ОТКАЗ (вырезаем с фиксацией в отчёте)
- Кросс-модульные ссылки без аналогов: `NoFallBlink` (в glear нет blink-режима NoFall), `ModuleInventoryCleaner` (только в KDoc-комментарии), `ModuleDebug` (в glear нет debug-geometry системы), `BlockCountChangeEvent` (нет HUD-потребителя), `EventManager.callEvent`.
- Всё из §0.2 + все `sequenceHandler`/`tickUntil` (использовались только в исключённых tower-файлах).
- `waitTicks(delay)` в ядре → заменяется на `cooldown`-счётчик (паттерн старого scaffold).

### Порядок файлов при переносе (удобно по фазам, каждая фаза компилируется)
```
Фаза 1: infra (Слой A целиком)           → компилируется без модуля
Фаза 2: каркас модуля + все настройки    → модуль виден в GUI, конфиг сохраняется
Фаза 3: ядро (тик, движение, ротация, ставка, Normal/Expand) → базовая работа
Фаза 4: techniques/normal/* + HeadHitter → Down/Eagle/Stabilize/Telly
Фаза 5: features + MovementPlanner + BlockItemSelection → полный scope
Фаза 6: замена старого scaffold (после подтверждения) + ModuleRegistry + PlayerMixin
Фаза 7: проверки (grep-чеклист, отчёт, сборка владельца)
```

---

## 3. Структура новых файлов (Фаза 1-2)

Ветка **«замена»** (рекомендуемая, вопрос Q1):

```
glear/src/main/kotlin/sg/ec/movement/
├── ScaffoldModule.kt              ← ядро (замена ScaffoldModule.java)
├── ScaffoldEntityExt.kt           ← entity-extensions (Слой A)
└── scaffold/
    ├── ScaffoldBlockItemSelection.kt
    ├── ScaffoldMovementPlanner.kt
    ├── ScaffoldLedge.kt               ← LedgeAction + ledge() + ScaffoldLedgeExtension
    ├── infra/
    │   ├── Rotation.kt                ← из aiming/data (порт)
    │   ├── SilentHotbar.kt
    │   ├── ComparatorChain.kt
    │   ├── PreferBlocks.kt            ← 6 компараторов
    │   ├── Line.kt                    ← geometry
    │   ├── MathExt.kt                 ← math extensions LB
    │   ├── MovementExt.kt             ← DirectionationalInput + degrees/edge
    │   ├── BlockExt.kt                ← state/canStandOn/collisionShape/targetBlockPos/getBlock/blockSortedSetOf
    │   ├── Priorities.kt              ← EventPriorityConvention + Priority
    │   └── targetfinding/             ← 3 файла LB как есть
    │       ├── TargetFinding.kt
    │       ├── BlockPosOffsets.kt
    │       └── FaceTargetPositionFactory.kt
    ├── features/                      ← 7 файлов scope
    ├── techniques/                    ← ScaffoldTechnique, Normal, Expand
    │   └── normal/                    ← Down, Eagle, StabilizeMovement, Telly
    └── tower/                         ← ScaffoldTower.kt + ScaffoldTowerNone.kt
```

Пакет `sg.ec.movement` для класса модуля — чтобы **не менять импорты в `ModuleRegistry.java` и `PlayerMixin.java`** (если замена) и иметь доступ к package-private `ScaffoldClicker`.

Ветка **«рядом»** (если Q1 = новый модуль): тот же tree, но класс называется иначе (например `ScaffoldLbModule`), регистрируется вторым полем в ModuleRegistry, имя в GUI — «Scaffold LB»; старый scaffold остаётся. Минус: два модуля с пересекающейся логикой ставки — конфликт, если включены оба (нужна взаимоблокировка).

---

## 4. Полный список инфраструктурных зависимостей (Слой A/B/C)

Проверено grep'ом по 19 in-scope файлам. Уникальные LB-импорты вне scaffold-пакета:

| Зависимость | Кол-во使用 | Решение |
|---|---|---|
| `config.types.group.ToggleableValueGroup` | 11 | **B**: BooleanSetting + visibleWhen (паттерн старого scaffold) |
| `event.handler` / `tickHandler` | 10+1 | **B**: поля `EventListener<T>` + `this::method` |
| `utils.kotlin.EventPriorityConvention` | 7 | **A**: константы → `getPriority()` |
| `utils.math.geometry.Line` | 6 | **A**: порт |
| `event.events.MovementInputEvent` | 6 | **B**: glear `MovementInputEvent` (§5.3) |
| `utils.movement.DirectionalInput` | 5 | **A**: порт + адаптер к glear impulses/pressed |
| `utils.block.targetfinding.*` | 5+ | **A**: порт пакета целиком (879 строк) |
| `event.events.GameTickEvent` | 5 | **B**: `ClientWorldTickEvent` |
| `utils.math.*` (extensions) | ~14 | **A**: порт одним файлом |
| `utils.aiming.data.Rotation` | 4 | **A**: порт (179 строк) |
| `utils.entity.*` (extensions) | ~8 | **A**: порт (grep-аналоги в glear первым делом) |
| `utils.client.player/world` | 5 | **B**: `MC.player` / `MC.level` |
| `features.module.modules.render.ModuleDebug` | 3+4 | **C**: отказ (debugGeometry/debugParameter вырезаются) |
| `config.types.list.Tagged` | 3 | **B**: `SettingOption` (имена строковые, те же) |
| `utils.raytracing.traceFromPlayer` | 2 | **B**: grep-аналог в glear, иначе порт |
| `utils.aiming.RotationManager` | 2 | **B**: glear `RequestedRotationService` (§5.5) |
| `render.engine.type.Color4b` | 2 | **C**: только debug → отказ |
| `event.events.PlayerAfterJumpEvent` | 2 | **B**: НОВОЕ событие в glear (§5.3) |
| `config.types.group.Mode/ModeValueGroup` | 2+2 | **B**: `ModeSetting` + `SettingOption` |
| `utils.sorting.ComparatorChain` | 1 | **A**: порт |
| `utils.render.placement.PlacementRenderer` | 1 | **B**: `ScaffoldEffects` (draw/placed/tick/reset) |
| `utils.movement.{getDegreesRelativeToView, getDirectionalInputForDegrees, findEdgeCollision}` | 3 | **A**: порт |
| `utils.item.Prefer*` (6 шт.) + `getBlock` | 7 | **A**: порт |
| `utils.client.SilentHotbar` | 1 | **A**: порт |
| `utils.client.Timer` | 1 | **B**: `TickRateScale.override(value, 60)` (старый scaffold) |
| `utils.clicking.Clicker` | 1 | **B**: **переиспользуем `ScaffoldClicker`** (он сам из LB-Clicker, GPL-шапка уже стоит) |
| `utils.block.{doPlacement, SwingMode, targetBlockPos, state, canStandOn, collisionShape}` | 7 | **B**: glear-путь ставки (§5.7) |
| `utils.aiming.{RotationsValueGroup, utils.withFixedYaw}` | 3 | **B**: §5.5/§5.6 |
| `event.EventManager` | 1 | **C**: отказ (только BlockCountChangeEvent) |
| `event.waitTicks` | 1 | **B**: cooldown-счётчик |
| `event.events.{WorldChangeEvent, SprintEvent, RotationUpdateEvent, PlayerSafeWalkEvent, BlockCountChangeEvent}` | 5 | **B/C**: см. таблицу §5.3 |
| `features.module.{ClientModule, ModuleCategories}` | 2 | **B**: `extends Module`, `ModuleCategory.MOVEMENT` |
| `features.module.modules.movement.ModuleSafeWalk` | 1 | **B**: собственный `ModeSetting SafeWalk` + метод `safeWalk()` (§5.9) |
| `features.module.modules.player.nofall.modes.NoFallBlink` | 1 | **C**: отказ |
| `features.module.modules.movement.ModuleFreeze` | 1 | **B**: замена на `FreeCamModule` (§5.9) |
| `config.utils.asRefreshable` | 1 | **B**: инлайн-замена в Eagle (уточнить при реализации) |
| `utils.collection.blockSortedSetOf` | 1 | **A**: порт |
| `lang.*`, `Chronometer`, `matchesAny`, `PlayerSimulationCache`, `traceFromPoint`, `withStrafe` | — | **C**: только в исключённых файлах |

---

## 5. Карта адаптации (Слой B) — детально

### 5.1. Модуль и регистрация

| LB | glear |
|----|-------|
| `object ModuleScaffold : ClientModule("Scaffold", WORLD)` | `class ScaffoldModule : Module("Scaffold", "Строительство мостов и башен", ModuleCategory.MOVEMENT)` |
| `onEnabled()/onDisabled()` | `onEnable()/onDisable()` |
| `tree(X)` в init | `addSettings(...)` / `addGroup(...)` в конструкторе |
| ручная регистрация listener'ов | **НЕ нужна**: `EventBus.register(this)` в `enable()` сам находит поля `EventListener<T>` рефлексией (проверено: `EventBus.visitListeners` читает `getDeclaredFields`) |

Регистрация в `ModuleRegistry.java` — 3 места (поле, геттер, `this.add(...)`). При замене — геттер/поле уже существуют, меняется только тип/конструктор (или имя класса Kotlin совпадает — тогда вообще без правок Registry, только удаление старого файла).

### 5.2. Настройки: полная таблица соответствия

| LB (делегат) | Пример из scaffold | glear-тип | Примечание |
|---|---|---|---|
| `by boolean("X", def)` | `Ledge`, `AutoSpeed`, `RequiresSight` | `BooleanSetting` | 1:1 |
| `by int("X", def, range)` | `WarmupPlacements`, `Straight` | `SliderSetting.withStep(1)` | int → float, `.intValue()` при чтении |
| `by float("X", def, range)` | `MinDist`, `Timer`, `SpeedLimit` | `SliderSetting.withStep(...)` | 1:1 |
| `by intRange("X", def, range)` | `Delay 0..40`, Telly `Jump 0..10` | `MinMaxSetting(low, high)` | паттерн старого scaffold: `Delay Min`/`Delay Max` + `sample(delay, delayMax)` |
| `by enumChoice("X", EN)` | `SameY`, `Swing`, `RotationTiming`, `RotationMode`, `AimMode` | `ModeSetting` + `SettingOption[]` | имена опций = `tag` LB, старые конфиги подхватятся |
| `by choices("X", default, arr)` | `Technique`, `Tower`, `SafeWalk` | `ModeSetting` + `SettingOption[]` | default = индекс |
| `ToggleableValueGroup` (enabled def=false) | Acceleration, SpeedLimiter, SprintControl, Prediction, Down, Eagle, Stabilize, Telly, HeadHitter | `BooleanSetting "<Name>"` + дети `.visibleWhen(())` | **эталон**: как `autoBlock/always/resetDelay/reserve` в старом scaffold |
| `ToggleableValueGroup` (def=true) | AutoBlock, Prediction | то же, def=true | |
| `ValueGroup` (без toggle) | `BlockItemSelection` | `addGroup("BlockItemSelection", disallowed, unfavorable)` | старый scaffold делает ровно так |
| `blocks("X", default)` | Disallowed/Unfavorable | `TextSetting` через запятую | старый scaffold: `TextSetting("Disallowed","tnt,cobweb,nether_portal")` — дефолты LB совпадают |
| `ToggleableValueGroup + Clicker child` | `SimulatePlacementAttempts` | `BooleanSetting` + `ScaffoldClicker.register(this, simulate)` + `failedOnly visibleWhen` | паттерн старого scaffold |
| группа ротации `ScaffoldRotationValueGroup` | ConsiderInventory, RotationTiming | `BooleanSetting` + `ModeSetting` | + §5.5 |

**Ключевое преимущество**: большинство имён настроек LB и старого glear-совпадают (`Technique`, `SameY`, `Delay`, `MinDist`, `Timer`, `AutoBlock`, `Always`, `SlotResetDelay`, `DoNotUseBelowCount`, `ConsiderInventory`, `RotationTiming`, `Swing`, `Disallowed`, `Unfavorable`, `AutoSpeed`, `SimulatePlacementAttempts`, `FailedAttemptsOnly`, `Length`, `RequiresSight`, `RotationMode`) → **существующие конфиги владельца подхватятся почти полностью**.

### 5.3. События: таблица соответствия

| LB-событие | Использование в scope | glear-решение | Тип работы |
|---|---|---|---|
| `GameTickEvent` (5) | тик модуля, Acceleration, HeadHitter, SprintControl, Telly | `ClientWorldTickEvent` (постится в `MinecraftClientLifecycleHooksMixin:166`) | адаптация |
| `MovementInputEvent` (6) | ядро (2 хендлера), Eagle, Down, Stabilize, SpeedLimiter | glear `MovementInputEvent` (`KeyboardInputMixin`) | адаптация, см. ниже |
| `RotationUpdateEvent` (1) | поиск цели + запрос ротации ДО применения | **нет аналога** → переносим вызов в `ClientWorldTickEvent` (по образцу старого scaffold: `findPlacementTarget()` внутри world-tick перед `requestRotation`) | адаптация |
| `WorldChangeEvent` (1) | `reset()` | **нет аналога** → проверка `world != MC.level || owner != MC.player` в тике (паттерн старого scaffold, строки 236-244) | адаптация |
| `PlayerAfterJumpEvent` (2) | Telly (afterJumpHandler), Normal (afterJumpEvent) | **НОВОЕ событие**: добавить `sg/ec/PlayerAfterJumpEvent.java` + инъекцию `@Inject(method="jumpFromGround", at=@At("RETURN"))` в существующий `LivingEntityAnimationHooksMixin` (рядом с уже висящим там `PlayerJumpEvent` HEAD-хуком), запись в `dimasik.mixins.json` не нужна (миксин уже зарегистрирован) | новое событие по промпту 03 |
| `PlayerJumpEvent` (в scope не используется — только в исключённых tower) | — | не нужен | — |
| `PlayerSafeWalkEvent` (1) | Down: блокировка спуска | glear-модель ДРУГАЯ: `PlayerMixin.glear$scaffoldSafeWalk` вызывает `scaffold.safeWalk()` → логика Down инкапсулируется в методе `safeWalk()` | адаптация |
| `SprintEvent` (1) | SprintControl (client/server режимы) | `SprintStartEvent` (allowed) + `CanStartSprintingEvent` (override) | адаптация |
| `PacketEvent` / `BlinkPacketEvent` | только исключённые файлы | не нужны | отказ |
| `BlockCountChangeEvent` (1) | счётчик блоков для HUD | нет потребителя в glear → вызов удаляется, свойство `blockCount` остаётся (его читает логика) | отказ |
| `sequenceHandler`/`tickUntil` | только tower (исключён) | не нужны | отказ |
| `waitTicks(currentDelay)` | задержка между ставками | `cooldown`-счётчик (старый scaffold: `cooldown = sample(delay, delayMax); if (cooldown>0) cooldown--`) | адаптация |

**Адаптация MovementInputEvent (самый частый хендлер):**

| LB (`directionalInput`, `jump`, `sneak`) | glear (`forwardPressed...`, `jumping`, `sneaking`, импульсы) |
|---|---|
| чтение `event.directionalInput` | конструировать `DirectionalInput(fwd, bwd, left, right)` из `isForwardPressed()...` (адаптер-функция) |
| `event.directionalInput = NONE` | `setForwardPressed(false)` ×4 |
| `event.directionalInput.copy(forwards=false, backwards=true)` | `setForwardPressed(false); setBackwardPressed(true)` |
| `event.jump = true` | `setJumping(true)` |
| `event.sneak = true` | `setSneaking(true)` |
| приоритеты хендлеров | `getPriority()` — см. §5.4 |

### 5.4. Приоритеты событий

LB `EventPriorityConvention` (short, чем больше — тем раньше; проверено по `Priority.kt`) → glear `EventListener.getPriority()` (int, сортировка descending — **семантика совпадает, переносим число как есть**):

| LB константа | Значение | glear getPriority() |
|---|---|---|
| `READ_FINAL_STATE` | -1000 | -1000 |
| `OBJECTION_AGAINST_EVERYTHING` | -100 | -100 |
| `SAFETY_FEATURE` | -50 | -50 |
| `MODEL_STATE` | -10 | -10 |
| дефолт (без аргумента) | 0 | 0 |

### 5.5. Ротация — самый сложный шов (детальный план)

**Как в LB:** `RotationUpdateEvent` → `findPlacementTarget()` → `RotationManager.setRotationTarget(rotation, valueGroup, provider, priority=IMPORTANT_FOR_PLAYER_LIFE)`; в tick: timing `OnTick`/`OnTickSnap` → отправка `PosRot`-пакета с целевым поворотом, `OnTickSnap` → повторный setRotationTarget, после ставки в `OnTick` → возврат взгляда (`withFixedYaw`).

**Как в glear (эталон — старый ScaffoldModule):**
- `RotationStrategy` (внутренний класс `ScaffoldRotationStrategy`) → `RequestedRotationService.request/releaseStrategy` (приоритет `ROTATION_PRIORITY = 40`).
- Трекинг серверного взгляда: `PacketSendObservedEvent` → `serverYaw/serverPitch` (старый scaffold, строки 156-165).
- Timing-режимы уже реализованы: `timing.is("Normal"/"OnTick"/"OnTickSnap")` + `sendLook()` + отправка PosRot (строки 304-335).
- `referenceYaw()` / `moveFixActive` / `moveFixViewYaw` — уже есть.

**Решение:** переносим ЛОГИКУ принятия решений LB (когда запрашивать ротацию, что делать в OnTick/OnTickSnap, куда смотреть после ставки), но **рулим через glear-сервисы** (`RequestedRotationService` + паттерн старого scaffold). Полный порт `utils/aiming` (40 файлов: RotationManager, angle-smooth процессоры, RequestHandler) — непропорционально и конфликтует с существующей ротационной системой клиента (в glear уже несколько стратегий: Aura, Baritone, Smooth...).

Настройки ротации в итоге:

| LB | glear |
|---|---|
| `RotationTiming` (Normal/OnTick/OnTickSnap) | `ModeSetting` — уже есть в старом scaffold, переносим логику LB |
| `ConsiderInventory` | `BooleanSetting` — 1:1 |
| `MovementCorrection` | **только Silent, настройки нет** (§5.6) |
| `ResetThreshold`, `TicksUntilReset` | **вопрос реализации**: glear-стратегия не имеет этих параметров → вариант1: не переносить (откат ротации даёт glear-сервис), вариант2: добавить в стратегию. Отмечу в отчёте как «не перенесено 1:1» с вариантами (по промпту 09 — не придумываю молча). |
| `AngleSmooth` (режимы сглаживания) | glear `RotationStrategy.UpdateRate`/`step()` — эквивалент грубее; отражу в отчёте |
| `calculateTicks(rotation)` (нужен ledge) | порт минимального расчёта (линейный angle-smooth LB: угловая дистанция / скорость поворота) — отдельная маленькая функция в `infra/Rotation.kt` |

### 5.6. MovementCorrection = только Silent

В glear **уже есть** реализация silent-коррекции: `FlightMovementHelper.method_37(event, referenceYaw)` — её использует старый scaffold (строка 419: `if (rotations.correction.is("Silent")) FlightMovementHelper.method_37(...)`).

**Решение:** настройку не создаём; в movement-input хендлере при активной ротации **всегда** вызываем `FlightMovementHelper.method_37(event, referenceYaw)` (режим Off/ChangeLook не переносим по указанию). Логику веток `else if (correction.is("Off"))` (поворот импульсов) — не переносим.

### 5.7. Размещение блоков (doPlacement → glear)

- **Не портим** LB `doPlacement()` целиком (он завязан на LB packet-инфраструктуру/SwingMode-дерево).
- **Повторяем паттерн старого scaffold**: `placeBlock(target)` через `BlockPlaceContext` + glear-адаптеры (комментарий в шапке старого файла: *«Uses the existing glear placement, hotbar and rotation adapters»*), swing-режимы уже совпадают (`DoNotHide/HideForBoth/HideForClient/HideForServer` — те же имена, что у LB `SwingMode`).
- `matches(target, crosshair)`, `validDistance`, trace глаза — переносим логику LB внутрь адаптированного места ставки (тела функций — из LB, вызовы — glear).
- **Target-finding** (`findBestBlockPlacementTarget` + фабрики) — порт как есть (Слой A): это чистый математический слой над `BlockPos`/`Vec3`/`BlockState`, он и даёт 1:1 поведение техник (все 8 `AimMode`).

### 5.8. Прочие швы

| Шв | Решение |
|---|---|
| `SilentHotbar.selectSlotSilently/resetSlot` | порт (Слой A), самодостаточный класс; AutoBlock + `handleSilentBlockSelection` работают на нём |
| `Timer.requestTimerSpeed` | `TickRateScale.override(timer, 60)` (строка старого scaffold 250) |
| `Clicker` (SimulatePlacementAttempts) | **переиспользовать `ScaffoldClicker`** — это уже адаптированный LB-Clicker (CPS Min/Max + те же 7 паттернов), package-private в `sg.ec.movement` → наш модуль в том же пакете имеет доступ |
| `PlacementRenderer("Render", ...)` | `ScaffoldEffects`: `draw/placed/tick/reset` (регистрация **без** `registerBlink` — blink исключён) |
| `ComparatorChain` + `Prefer*` | порт (Слой A) — используются в `findBestValidHotbarSlotForTarget` |
| `ScaffoldMovementPlanner` | порт с вырезанными `ModuleDebug.debugGeometry` (Слой A/B) |
| `ledge()` / `LedgeAction` / `ScaffoldLedgeExtension` | порт (чистая логика), вызывается из movement-input хендлера ядра |
| hot-path аллокации (§0.3 п.4) | `InteractionHand.entries.firstOrNull{}` → ручной цикл; `buildList(9)` → предаллоцированный массив; лямбды в тике → методы. Логика не меняется. |

### 5.9. Кросс-модульные ссылки

| Ссылка | Решение |
|---|---|
| `ModuleSafeWalk.safeWalkChoices` (None/Safe/OnEdge) | собственный `ModeSetting("SafeWalk")` с этими 3 опциями (дефолт индекс 1 = Safe); поведение → метод `safeWalk()` модуля |
| `PlayerMixin` → `getScaffold().safeWalk()` | при замене: метод `safeWalk(): Boolean` обязателен в новом классе (иначе миксин не соберётся) |
| `NoFallBlink.waitUntilGround` | **отказ**: в glear нет blink-режима NoFall (режимы: Grim72/73/ReallyWorld/FunTime). Две строки (`reset()` + `rotationUpdateHandler`) удаляются. Фиксирую в отчёте как «не перенесено: нет аналога». |
| `ModuleFreeze.running` (ветка offsets в Normal) | замена на `FreeCamModule` enabled (ближайший семантический аналог «тело не управляется»; старый scaffold использует `getFreeCam().ый()`). Альтернатива (выбрать при реализации): всегда `NORMAL.offsets`. Отмечу в отчёте. |
| `ModuleDebug.debugGeometry/debugParameter` | **отказ**: вырезаются вызовы (в glear нет системы debug-geometry; `PacketDebugModule` — другое). |
| `ModuleInventoryCleaner` | только KDoc-упоминание → импорт удаляется, комментарий перефразируется |

---

## 6. Правки внутри ModuleScaffold.kt при переносе (список швов ядра)

| Место в LB | Правка |
|---|---|
| `import ...Blink/Ceiling/Strafe/JumpStrafe/Breezily/GodBridge/NoFallBlink/ModuleDebug/...` | удалить |
| `init { tree(ScaffoldBlinkFeature) ... tree(ScaffoldStrafeFeature) tree(ScaffoldJumpStrafe) }` | удалить строки |
| `choices("Technique", ..., GodBridge, Breezily)` | оставить `[Normal, Expand]` |
| `choices("Tower", ...6 режимов)` | оставить `[None]` |
| `ScaffoldBlinkFeature.onBlockPlacement()` в `commonPlaceSucceed` | удалить вызов |
| `ScaffoldCeilingFeature.running && ...` в `getTargetedPosition` | удалить ветку (ветка tower → мертва через None) |
| `NoFallBlink.waitUntilGround = true/false` | удалить |
| `EventManager.callEvent(BlockCountChangeEvent(...))` + `updateRenderCount` | удалить |
| `waitTicks(currentDelay)` | `cooldown`-счётчик |
| `RotationManager.setRotationTarget(...)` | `requestRotation(...)` по паттерну старого scaffold |
| `RotationManager.currentRotation/serverRotation` | glear-аналоги (`isRotationActive()`, serverYaw/Pitch из observed-packet) |
| `handler<MovementInputEvent>(priority = ...)` | анонимный EventListener-класс/лямбда с `getPriority()` |
| `tickHandler { ... }` | тело переносится в `EventListener<ClientWorldTickEvent>` |
| `debugGeometry/debugParameter` | удалить |
| `ModuleDebug`/`Color4b` | удалить |
| `ScaffoldRotationValueGroup.calculateTicks` (из ledge) | локальная функция в infra/Rotation.kt |
| `import lang.*`, `chat`, `warning` | только tower → не попадает |

---

## 7. Фазы работ с чек-листами

### Фаза 0 — Kotlin + FLK в сборке
- [ ] build.gradle: KGP 2.5.0 + `modImplementation` FLK 1.14.4+kotlin.2.5.0
- [ ] fabric.mod.json: `depends.fabric-language-kotlin = "*"`
- [ ] smoke-test: пустой Kotlin-объект в `src/main/kotlin`
- [ ] **Точка остановки**: владелец запускает `gradlew build` → подтверждает сборку (я в песочнице сборку запустить не могу — нет Java/wrapper/сети)

### Фаза 1 — infra (Слой A)
- [ ] targetfinding (3 файла, дословно, GPL-шапки сохраняем)
- [ ] Rotation.kt + calculateTicks + withFixedYaw
- [ ] SilentHotbar, ComparatorChain, PreferBlocks, Line, MathExt, MovementExt, BlockExt, Priorities, EntityExt
- [ ] grep-проверка: каждый используемый в port-файлах метод MC-класса существует в 26.2 (Yarn не публикуется — сверка по официальным именам + локальному коду glear)
- [ ] компиляция

### Фаза 2 — каркас модуля (Слой B)
- [ ] `ScaffoldModule.kt`: все настройки из таблицы §5.2 (тела хендлеров — заглушки `return`)
- [ ] регистрация (3 места ModuleRegistry / или новое поле)
- [ ] модуль виден в ClickGUI, конфиг сохраняется/грузится (имена настроек — LB-шие)
- [ ] компиляция

### Фаза 3 — ядро
- [ ] тик: placementY/startY/jumps/cooldown/blockCount/isValidCrosshairTarget/handleSilentBlockSelection/simulatePlacementAttempts
- [ ] movement-input: optimalLine + ledge + forceSneak + Silent-correction (§5.6)
- [ ] ротация: findPlacementTarget в world-tick, requestRotation, OnTick/OnTickSnap-ветки (§5.5)
- [ ] ставка: placeBlock по паттерну старого scaffold + targetfinding-порция
- [ ] Technique = Normal работает end-to-end (мост ставится)
- [ ] компиляция + ручной тест владельца в одиночном мире

### Фаза 4 — техники и normal-фичи
- [x] Expand, Down, Eagle, StabilizeMovement, Telly, HeadHitter
- [x] `PlayerAfterJumpEvent` (новый миксин-хук в `LivingEntityAnimationHooksMixin`)
- [x] `safeWalk()` для Down (fun safeWalk() в Kotlin-модуле; переключение PlayerMixin — Фаза 6)

### Фаза 5 — features
- [ ] Acceleration, AutoBlock, MovementPrediction, SpeedLimiter, SprintControl, Ledge, BlockItemSelection
- [x] SprintControl → glear seam: ScaffoldMotion.input/tick (MovementInputEvent + world-tick);
  `SprintStartEvent`/`CanStartSprintingEvent` этой фиче не нужны — их читают другие модули (§11)

### Фаза 6 — замена старого scaffold (после ответа на Q1)
- [ ] удаление: `ScaffoldModule.java`, `ScaffoldBridge`, `ScaffoldEffects`* , `ScaffoldFaceTarget`, `ScaffoldMotion`, `ScaffoldMovementPlanner.java`, `ScaffoldPlanner`, `ScaffoldRotations`, `ScaffoldTower.java` (*Effects переиспользуется — не удаляем, а переносим использования)
- [x] `ScaffoldClicker` — остаётся (переиспользуем); choice/sample переехали в новый `ScaffoldSettings.java`
- [x] ModuleRegistry: старый scaffold удалён, поле/геттер `scaffoldLb` → `scaffold` (3 точки);
  PlayerMixin: явный импорт `sg.ec.movement.scaffold.ScaffoldModule`; имя модуля «Scaffold LB» → «Scaffold»
- [x] `git diff --stat` (см. §11)

### Фаза 7 — проверки (режим 100%)
- [x] grep: ни одного `import net.ccbluex` вне слоя порта
- [x] grep: нет ссылок на удалённые классы (остатки — только упоминания в комментариях)
- [x] каждый `EventListener<T>`-класс поля реально постится: MovementInputEvent, ClientWorldTickEvent,
  PacketSendObservedEvent, WorldRenderEvent (GameRendererMixin:373), PlayerAfterJumpEvent (миксин RETURN)
- [x] hot-path аудит (п.4 РАЗБАЛОВКИ): стримов/лямбд в тике нет; pre-sized ArrayList(9) вместо buildList
- [ ] сборка владельцем + ручной тест-сценарий: мост, тавер(None), SameY, Down, Eagle, Telly, Expand, AutoBlock, спринт, лимит скорости, задержка, MinDist, таймер, свич слота, ротации Normal/OnTick/OnTickSnap
- [x] отчёт по формату РАЗБАЛОВКИ (§11)

---

## 8. Лицензия и юридические риски

- LiquidBounce = **GPL-3.0**. Портированные файлы сохраняют GPL-шапки (уже стоят в исходниках; новые файлы из слоя A получают шапку + указание источника).
- `fabric.mod.json` glear заявляет `All-Rights-Reserved`. Встраивание GPL-кода в закрытый клиент — копиляйт-риск: формально дистрибутив становится производным под GPL. **Это решение владельца**; фиксирую в отчёте (требование промпта 09 п.6: «использованные проекты и лицензии»).
- Альтернатива, если риск неприемлем: перенос «по изученной идее» без копирования текста (дольше, допустимо промптом 09 при неизвестной лицензии — но лицензия здесь ИЗВЕСТНА, поэтому копирование возможно при согласии владельца).

---

## 9. Риски (честно)

| Риск | Вероятность | Что делаю |
|---|---|---|
| Сборка в песочнице невозможна (нет Java/wrapper/сети) | факт | проверка только на машине владельца, прямо указано в отчётах |
| KGP 2.5.0 не встанет с Gradle от Loom 1.17.21 | средняя | fallback: KGP 2.4.21 + FLK 1.14.2+kotlin.2.4.21; последний fallback — jvmTarget 21 |
| FLK-версия не для 26.2 | низкая | выбрана 1.14.4 (поддержка 26.2 заявлена), fallback 1.14.2 |
| Ротационный шов (§5.5) — поведение OnTick/OnTickSnap может отличаться | средняя | сверка построчно со старым scaffold + тест владельцем, отклонения — в отчёте |
| `ResetThreshold`/`TicksUntilReset`/`AngleSmooth` не имеют 1:1 в glear | высокая | не выдумываю: переношу то, что есть, остальное — в отчёт с вариантами (промпт 09) |
| `ModuleFreeze`→FreeCam — неточная семантика | средняя | помечаю в отчёте, владелец выбирает |
| Два scaffold (ветка «рядом») конфликтуют при одновременном включении | при Q1=рядом | взаимоблокировка или предупреждение в отчёте |
| Удаление старого scaffold сломает скрытые зависимости | низкая | grep перед удалением (вне scaffold-файлов используют только ModuleRegistry + PlayerMixin — проверено) |
| GPL-3.0 → закрытый клиент | факт | решение владельца, §8 |

---

## 10. Решения владельца (получены 2026-12-18)

**Q1 = (A) ЗАМЕНА.** Новый LB-Scaffold занимает имя «Scaffold», существующий `ScaffoldModule.java` и неиспользуемые helper'ы удаляются в Фазе 6. `ScaffoldClicker` и `ScaffoldEffects` переиспользуются.

**Q2 = Захардкодить Silent.** Настройки `MovementCorrection` нет; всегда `FlightMovementHelper.method_37(event, referenceYaw)` при активной ротации.

---

## 11. Формат отчёта по каждой фазе (из РАЗБАЛОВКИ)

```
[СДЕЛАНО] — файлы с путями
[ПРОВЕРЕНО] — какие grep/компиляции запускались и результат
[НЕ ПРОВЕРЕНО] — сборка/ингреневый тест — почему
[РИСКИ] — что может сломаться
[!] — только после минуса, разбор без оправданий
```
