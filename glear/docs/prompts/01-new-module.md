# Промпт: создать новый модуль с нуля

Скопируй этот текст в AI-агента ПОСЛЕ главного промпта (PROMPT_FOR_AI.md).

---

Ты работаешь в проекте Dimasik (папка glear, Minecraft 26.2, Java 25, Fabric).
Задача: создать НОВЫЙ модуль.

## Шаги (строго по порядку)

1. **Изучи эталоны:** прочитай целиком `sg/ec/movement/AutoSprintModule.java`
   (простой модуль) и `sg/ec/render/FullBrightModule.java` (настройки).
   Также прочитай `sg/ec/Module.java`, `sg/ec/ModuleRegistry.java`
   (конструктор + геттер), `sg/ec/EventBus.java`, `sg/ec/EventListener.java`.
2. **Определи категорию и пакет:**
   - Combat → `sg.ec.combat`, `ModuleCategory.COMBAT`
   - Movement → `sg.ec.movement`, `ModuleCategory.MOVEMENT`
   - Render → `sg.ec.render`, `ModuleCategory.RENDER`
   - Misc → `sg.ec.misc`, `ModuleCategory.MISC`
   - AutoBuy → `sg.ec.autobuy`, `ModuleCategory.AUTOBUY`
3. **Создай класс** `glear/src/main/java/sg/ec/<пакет>/MyModule.java`:
   - `extends Module`, конструктор `super(MODULE_NAME, MODULE_DESCRIPTION, category)`
   - Константы `MODULE_NAME`, `MODULE_DESCRIPTION` (русское описание)
   - Поля-настройки `final`, поля-слушатели `EventListener<...>`, таймеры `ElapsedTimer`
   - В конструкторе: создание настроек, `this.xxxListener = this::method`,
     `addSettings(setting1, setting2, ...)` (varargs `Setting<?>...`)
   - Обработчики событий — отдельные методы, в начале каждого:
     `if (MC.player == null || MC.level == null) return;`
   - `onEnable()` / `onDisable()` — сброс/очистка состояния
   - Имена методов/полей — читаемые, английские. НЕ кириллица, НЕ `method_...`
4. **Зарегистрируй в `ModuleRegistry.java` (3 места):**
   - Поле: `private final MyModule my = new MyModule();`
   - Геттер: `public MyModule getMy() { return this.my; }`
   - В конструкторе: `this.add(this.my);`
5. **Проверь:** `grep` что модуль нигде не дублируется, `git diff --stat`,
   сборка `./gradlew build` (Java 25). Если wrapper отсутствует — сообщи.
6. **Отчёт** по формату из главного промпта (раздел 17).

## Запрещено

- Выдумывать классы/методы/события. Всё через `grep` по `glear/src`.
- Вызывать `getEventBus().register(this)` вручную.
- Обращаться к `MC.player`/`MC.level` без null-проверки.
- Создавать новый тип настройки без правки `Module.java`.
- Несвязанный рефакторинг.

## Задача пользователя

[ВСТАВЬ СЮДА КОНКРЕТНУЮ ЗАДАЧУ: что должен делать модуль, категория,
настройки, события]
