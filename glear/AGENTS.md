# AGENTS.md — Dimasik Client (папка glear)

> Этот файл читает AI-агент автоматически, если он работает в репозитории.
> Если ты даёшь промпт вручную (копипаста в чат) — используй
> `PROMPT_FOR_AI.md` (полный главный промпт) + нужный файл из
> `docs/prompts/` под конкретную задачу.

## Что это за проект

- Клиент **Dimasik**, Fabric-мод `id=dimasik`, `group=sg.ec`, client-only.
- Папка `glear/` — это НЕ версия и НЕ публичный фреймворк. Искать «glear»
  в интернете бессмысленно. Искать по стеку ниже.
- Масштаб: ~4746 файлов, ~1699 `.java`, 224 миксина в `sg/mx`,
  встроенный Baritone (`baritone/*`), пакеты `offline`, `ru`, `u05pS`.

## Стек (фактические версии, не гадать, не обновлять без нужды)

| Компонент | Версия |
|---|---|
| Minecraft | `26.2` |
| Java | **25** |
| Fabric Loader | `0.19.5` |
| Fabric Loom | `1.17.21` |
| Fabric API | `0.154.0+26.2` |
| MixinExtras | `0.5.5` |

- Yarn для 26.2 не публикуется — только официальные имена `net.minecraft.*`.
  Не пиши код по Yarn 1.21.
- Документация 26.2: https://fabricmc.net/2026/06/15/262.html
- Loom: https://docs.fabricmc.net/develop/loom/
- Mixin: https://wiki.fabricmc.net/tutorial:mixin_introduction

## Архитектура (кратко, детали — в PROMPT_FOR_AI.md)

- Entrypoint: `sg.ec.DimasikClientInitializer` → `DimasikClient`
  (синглтон) → `ClientManagers` → `ModuleRegistry`.
- Модуль: `sg.ec.Module implements MinecraftAccess` (`MC` поле).
  Жизненный цикл: `enable()` → `onEnable()` + `EventBus.register(this)`,
  `disable()` → `onDisable()` + `unregister(this)`.
- Регистрация модуля — **3 места** в `ModuleRegistry`:
  поле `private final XxxModule xxx = new XxxModule();` +
  геттер `getXxx()` + `this.add(this.xxx)` в конструкторе.
- Категории `THEMES` / `COSMETICS` / `SCRIPTS` в `ModuleCategory` — это
  редакторы в `ModuleBrowserScreen` (темы, косметика, Lua), НЕ пакеты
  модулей.
- Настройки: `BooleanSetting`, `SliderSetting`, `ModeSetting`
  (`is("...")`), `ColorSetting`, `TextSetting`, `KeybindSetting`,
  `MultiToggleSetting`, `Vector2Setting`. Только эти типы сохраняются
  в конфиг (`Module.saveSettings/loadSettings`).
- События: `EventListener<T>` поле + `this::method`, рефлексия в `EventBus`.
  Не вызывай `register()` вручную. События постятся из миксинов `sg.mx`.
- Доступ: `MC.player` / `MC.level` / `MC.getConnection()` — **всегда**
  с null-проверкой. Только клиентский поток (`MC.execute(...)` для
  перехода из других потоков).
- Миксины: пакет `sg.mx`, конфиги `dimasik.mixins.json` +
  `dimasik-extra.mixins.json`, доступ — `dimasik.accesswidener`.
- Baritone встроен (`breaks` в `fabric.mod.json`), не подключай внешний.
- Обфускация: кириллица + `method_...`. Не гадай по именам, только
  `grep` по телу и вызовам. Новый код — с читаемыми именами.

## Эталоны

- Простой модуль: `sg/ec/movement/AutoSprintModule.java`
- Модуль с настройками: `sg/ec/render/FullBrightModule.java`
- Полный главный промпт: `PROMPT_FOR_AI.md`
- Специализированные промпты: `docs/prompts/` (см. `docs/prompts/README.md`)
- Ссылки на скиллы и ресурсы: `docs/SKILLS_LINKS.md`
- Система оценки и режим работы: `docs/prompts/РАЗБАЛОВКА.txt`

## Правила

1. Изменять только внутри `glear/`. Файлы вне — только чтение.
2. Не трогать `.gitignore`, `.gitattributes`, `Разбаловка.txt`, `.git/`.
3. Без явной просьбы: без `reset`/`clean`/переключения веток/коммитов/push.
4. Не выдумывать API. Сначала `grep` по `glear/src`, затем интернет
   по версии 26.2 (не «glear»).
5. Перенос фич — 1:1, без упрощений. Если 1:1 нельзя — описать
   расхождение, не выдумывать замену.
6. Сборка: Java 25, `./gradlew build`. Папки `glear/gradle/` (wrapper)
   сейчас нет — проверь перед сборкой, не утверждай об успехе без запуска.
7. Отчёт на русском: файлы, команды, результат, что не проверено.

## Куда идти за промптом под задачу

| Задача | Файл |
|---|---|
| Любая задача (главный) | `PROMPT_FOR_AI.md` |
| Новый модуль | `docs/prompts/01-new-module.md` |
| Новая настройка | `docs/prompts/02-new-setting.md` |
| Новое событие | `docs/prompts/03-new-event.md` |
| Новый миксин | `docs/prompts/04-new-mixin.md` |
| Combat-модуль | `docs/prompts/05-combat-module.md` |
| Movement-модуль | `docs/prompts/06-movement-module.md` |
| Render-модуль | `docs/prompts/07-render-module.md` |
| Misc-модуль | `docs/prompts/08-misc-module.md` |
| Перенос 1:1 | `docs/prompts/09-transfer-1to1.md` |
| Краш / баг | `docs/prompts/10-debug-crash.md` |
| Сборка / тесты | `docs/prompts/11-build-test.md` |
| Деобфускация / рефакторинг | `docs/prompts/12-deobfuscate-refactor.md` |
| Baritone | `docs/prompts/13-baritone.md` |
| Конфиги / миграции | `docs/prompts/14-config-migration.md` |
| Производительность | `docs/prompts/15-performance.md` |
| Команда | `docs/prompts/16-command.md` |
| HUD / GUI | `docs/prompts/17-hud-gui.md` |
| Пакеты / сеть | `docs/prompts/18-network-packets.md` |
| Ротации / аим | `docs/prompts/19-rotation-aim.md` |
| Ревью кода | `docs/prompts/20-review-code.md` |
| Карта кода / поиск | `docs/prompts/21-codebase-map.md` |
| Lua-скрипты | `docs/prompts/22-lua-scripts.md` |
| Темы и косметика | `docs/prompts/23-themes-cosmetics.md` |
| Обновление версии MC | `docs/prompts/24-mc-version-update.md` |

Полный индекс: `docs/prompts/README.md`.
