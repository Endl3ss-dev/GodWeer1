# Промпт: добавить/изменить настройку модуля

Скопируй этот текст в AI-агента ПОСЛЕ главного промпта (PROMPT_FOR_AI.md).

---

Ты работаешь в проекте Dimasik (glear, Minecraft 26.2, Java 25, Fabric).
Задача: добавить или изменить НАСТРОЙКУ существующего модуля.

## Правила настроек (проверено по коду)

- Базовый класс `sg.ec.Setting<T>`: `getValue()`, `setValue()`,
  `getName()`, `visibleWhen(BooleanSupplier)`.
- Поддерживаемые типы (только они сохраняются в конфиг):
  - `BooleanSetting(name, default)` → `getValue()` Boolean
  - `SliderSetting(name, value, min, max)` + `.withStep(step)` → Float
  - `ModeSetting(name, SettingOption...)` / `(name, int selectedIndex, SettingOption...)`
    → `is("Имя")`, `getSelectedOption()` → `getName()`
  - `ColorSetting(name, int)` → Integer
  - `TextSetting(name, String)` → String
  - `KeybindSetting(name)` / `(name, keyCode)` → Integer
  - `MultiToggleSetting(name, options...)` → `List<SettingOption>`, `isSelected(String name)`
  - `Vector2Setting(name, Vector2f, min, max)` → Vector2f
  - `SettingOption(name)` / `(name, selected)`
- Имя настройки и имена опций — ключи в конфиге (JSON). Не переименовывай
  существующие без нужды, иначе старые конфиги сломаются.
- Условный показ: `.visibleWhen(() -> otherSetting.is("..."))`
  (см. `FullBrightModule`).

## Шаги

1. Прочитай модуль целиком + `Setting.java` и нужный тип настройки.
2. Добавь поле `final` + инициализацию в конструкторе + `addSettings(...)`.
   Не дублируй `addSettings` — проверь существующий вызов.
3. Используй настройку в логике через `getValue()` / `is(...)`.
   Проверь null-безопасность и диапазоны (Slider уже клампит).
4. Если меняешь имя/тип существующей настройки — опиши миграцию конфига
   (см. `14-config-migration.md`) и проверь `Module.loadSettings`.
5. Сборка `./gradlew build`, `git diff --stat`, отчёт по разделу 17.

## Запрещено

- Новый кастомный тип без правки `Module.saveSettings/loadSettings`.
- Переименование ключей без миграции.
- Выдумывание методов настройки — только из исходников.

## Задача пользователя

[ВСТАВЬ: модуль, какая настройка нужна, тип, диапазон, дефолт, условия показа]
