# Промпт: создать/изменить миксин

Скопируй этот текст в AI-агента ПОСЛЕ главного промпта (PROMPT_FOR_AI.md).

---

Ты работаешь в проекте Dimasik (glear, Minecraft 26.2, Java 25, Fabric).
Задача: создать или изменить МИКСИН.

## Факты о миксинах в проекте

- Пакет `sg.mx`, 224 файла. Конфиги: `dimasik.mixins.json`
  (`package: sg.mx`, `compatibilityLevel: JAVA_25`,
  `plugin: sg.ec.DimasikMixinPlugin`) и `dimasik-extra.mixins.json`
  (`required: false`, Baritone). Оба в `fabric.mod.json`.
- Доступ к приватному — через `dimasik.accesswidener` (официальные имена)
  или `*Accessor.java` в `sg.mx`. Не дублируй акцессоры.
- MixinExtras `0.5.5`: `@ModifyExpressionValue` и др.
  (пример — `LocalPlayerMovementSyncMixin`).
- Документация: https://wiki.fabricmc.net/tutorial:mixin_introduction
  и https://docs.fabricmc.net/develop/loom/

## Шаги

1. Сначала проверь, можно ли без миксина (событие/утилита/модуль).
   Миксин — крайнее средство.
2. Найди похожий миксин: `grep -rn "class.*Mixin" glear/src/main/java/sg/mx/`,
   прочитай его целиком (аннотации, `@Shadow`, `@Unique`, `@Inject`).
3. Создай `glear/src/main/java/sg/mx/MyMixin.java`:
   - `@Mixin(TargetClass.class)`, `abstract class`
   - `@Shadow` только для нужных полей/методов, `@Unique` для своих
   - Инъекции: `@Inject(method = "...", at = @At("HEAD"/"TAIL"))`,
     `cancellable = true` только если нужна отмена
   - Имена методов миксина — читаемые. НЕ `method_...`.
4. Зарегистрируй в `dimasik.mixins.json` (в `client` или `mixins`).
   Без записи миксин не применится.
5. Если постишь событие — `DimasikClient.getInstance().getEventBus().post(...)`.
6. Сборка + `runClient` (если задача требует). Проверь лог на
   `Mixin apply failed` / `ClassNotFoundException`.
7. Отчёт: файлы, конфиг, результат запуска.

## Запрещено

- `@Overwrite` без крайней нужды (несовместим).
- Миксин без регистрации в конфиге.
- Выдумывание сигнатур методов Minecraft — только по локальному коду
  и документации 26.2 (Yarn нет!).

## Задача пользователя

[ВСТАВЬ: какой класс/метод перехватить, что делать, какое событие постить]
