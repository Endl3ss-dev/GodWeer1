# Промпт: конфиги, сохранение, миграции

Скопируй этот текст в AI-агента ПОСЛЕ главного промпта (PROMPT_FOR_AI.md).

---

Ты работаешь в проекте Dimasik (glear, Minecraft 26.2, Java 25, Fabric).
Задача: работа с КОНФИГАМИ (сохранение/загрузка/миграция).

## Как устроены конфиги

- `Module.saveSettings()` / `loadSettings(JsonObject)` в `sg/ec/Module.java`.
  Поддерживаются ТОЛЬКО: `BooleanSetting`, `ColorSetting`, `SliderSetting`,
  `TextSetting`, `KeybindSetting`, `Vector2Setting`, `ModeSetting`,
  `MultiToggleSetting`. Новый тип без правки `Module.java` не сохранится.
- Ключи: `State`, `Favorite`, `Key`, `Type`, `Settings` + имя настройки
  (+ ` Bind` / ` Binds` для биндов). Имена настроек/опций — ключи.
- Реестр: `ConfigRegistry` (`getModules()`, `getHudLayout()`, `getTheme()`,
  `getFriends()`, `loadWhenReady()`, `saveAll()`, `loadAll()`).
- Миграции: `ModuleConfigMigration`, `SettingOptionMigration`,
  `ModuleConfigFile`. Изучи их перед изменением ключей.

## Шаги

1. Прочитай `Module.java` (save/load), `ConfigRegistry`, миграции.
2. Если меняешь имя/тип настройки: добавь миграцию старого ключа
   в новый (не просто переименуй). Проверь `loadSettings` на
   отсутствующие ключи (не падай, используй дефолт).
3. Если добавляешь новый тип настройки: расширь `saveSettings` +
   `loadSettings` + миграцию, иначе конфиг не сохранится.
4. Проверь загрузку при старте (`loadWhenReady`), сохранение (`saveAll`).
5. Сборка, `git diff --stat`, отчёт. Опиши, как старые конфиги
   пользователей не сломаются.

## Запрещено

- Переименование ключей без миграции.
- Новый тип настройки без поддержки в `Module.java`.
- Падение при отсутствующем ключе в конфиге.

## Задача пользователя

[ВСТАВЬ: что меняется в конфиге, старые/новые ключи, нужна ли миграция]
