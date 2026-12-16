# Промпт: Lua-скрипты (предметы, модели, HUD, команды)

Скопируй этот текст в AI-агента ПОСЛЕ главного промпта (PROMPT_FOR_AI.md).

---

Ты работаешь в проекте Dimasik (glear, Minecraft 26.2, Java 25, Fabric).
Задача: работа с LUA-СКРИПТАМИ клиента.

## Что есть (проверено по файлам)

- Рантайм: `ItemLuaScript`, `ItemModelLuaScript`, `ItemScriptContext`,
  `ItemModelScriptContext`, `LuaRuntimeGlobals`, `LuaJsonObject`,
  `LuaMapView`, `LuaObjectView`, `LuaParticleCallback`.
- Реестр/жизненный цикл: `ItemScriptRegistry`, `ScriptArchive`,
  `ScriptFileMetadata`, `MarketplaceScriptPackages`, `ScriptBrowserPanel`,
  `ScriptCompilerHttpsTransport`, `RemoteScriptCompiler`,
  `ScriptBytecodeSandbox` (sandbox байткода — не отключай проверки).
- API для скриптов: `ScriptGameAccess`, `ScriptClientEventBridge`,
  `ScriptCommand`, `ScriptDraw2DAdapter` / `ScriptDraw3D` (+ `DeferredScriptDraw2D`),
  `DeferredScriptDraw2D`, `ScriptGuiScreen`, `ScriptHudSnapshot`,
  `ScriptHudText`, `ScriptImageResources`, `ScriptEasings`,
  `ScriptCameraControls`, `ScriptBlockInteraction`, `ScriptBlockUpdates`,
  `ScriptItemQueries`, `ScriptParticleFactory`, `ScriptHitCapabilities`.
- Встроенные хуки: `BuiltinScriptHooks`.
- Миксин, правящий имена Lua-классов: `sg/mx/LuaJavaClassMemberNamesMixin`.

## Правила

- Не отключай `ScriptBytecodeSandbox` и проверки компилятора.
- Не тяни скрипты/байткод из сети без явного разрешения пользователя
  (`RemoteScriptCompiler`, `ScriptCompilerHttpsTransport` — сеть!).
- Новые глобальные функции Lua добавляй через `LuaRuntimeGlobals`
  и документируй, что доступно скрипту.
- Всё, что касается мира/игрока — только в клиентском потоке,
  с null-проверками (см. `ScriptGameAccess`).

## Шаги

1. Прочитай `ItemScriptRegistry` + `ItemLuaScript` + `LuaRuntimeGlobals`.
2. Найди похожий хук/функцию (`grep` по `Script*`).
3. Реализуй минимально, сохранив стиль проекта.
4. Сборка, `git diff --stat`, отчёт: что добавлено, какие риски.

## Задача пользователя

[ВСТАВЬ: какой скрипт/хук/функция нужны, что должен делать]
