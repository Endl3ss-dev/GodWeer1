# Промпт: карта кодовой базы (быстро найти нужное)

Скопируй этот текст в AI-агента ПОСЛЕ главного промпта (PROMPT_FOR_AI.md).

---

Ты работаешь в проекте Dimasik (glear, Minecraft 26.2, Java 25, Fabric).
Задача: ОРИЕНТИРОВАТЬСЯ в коде и найти нужное перед изменениями.

## Карта (проверено по файлам)

Всего ~1699 `.java`; `sg/ec` — 1004 файла в корне + подпакеты,
`sg/mx` — 224 миксина, `baritone/*` — встроенный Baritone.

| Где | Что лежит |
|---|---|
| `sg/ec/*.java` (1004) | ядро: модули в корне, менеджеры, события, настройки, GUI, рендер-утилиты, Lua-рантайм, косметика, темы, боты, прокси |
| `sg/ec/combat` (39) | боевые модули |
| `sg/ec/movement` (35) | движение |
| `sg/ec/render` (48) | рендер/ESP/HUD-модули |
| `sg/ec/misc` (27) | автоматизация/утилиты (в т.ч. `BaritoneModule`) |
| `sg/ec/autobuy` (1) | `FunTimeModule` |
| `sg/ec/measure` (3) | замеры/диагностика (`FlagTimeline`, `ElytraSpeedMeter`) |
| `sg/mx` (224) | миксины, постят события |
| `baritone/api` | API Baritone (не менять без нужды) |
| `src/main/resources` | `fabric.mod.json`, `dimasik.mixins.json`, `dimasik-extra.mixins.json`, `dimasik.accesswidener` |

Категории `THEMES` / `COSMETICS` / `SCRIPTS` в `ModuleCategory` — это
редакторы в `ModuleBrowserScreen` (темы, косметика, Lua-скрипты),
НЕ пакеты модулей. Модулей с такими категориями нет.

## Полезные команды (запускай из `glear/`)

```bash
# где объявлен класс
grep -rn "class ИмяКласса" src/main/java | head
# кто использует класс/метод
grep -rn "ИмяКласса\|имяМетода(" src/main/java | head -n 30
# где постятся события
grep -rn "getEventBus().post\|\.post(new" src/main/java/sg/mx | head -n 30
# все модули категории
grep -rln "ModuleCategory.COMBAT" src/main/java/sg/ec | head
# регистрация в реестре
grep -n "this.add(this\." src/main/java/sg/ec/ModuleRegistry.java | wc -l
# настройки модуля
grep -n "Setting" src/main/java/sg/ec/movement/AutoSprintModule.java
# где ключ конфига
grep -rn "\"ИмяНастройки\"" src/main/java/sg/ec | head
```

## Правила

- Не делай выводов по имени обфусцированного класса — читай тело.
- Не создавай новый класс, пока не проверил `grep`, что аналога нет.
- Не дублируй утилиты (`MathUtils`, `ChatMessages`, `ElapsedTimer`,
  `RayTraceUtils`, `GuiRenderSupport`, кэши).
- Найденное фиксируй в отчёте: путь + строка.

## Задача пользователя

[ВСТАВЬ: что нужно найти/понять в проекте]
