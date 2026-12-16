# Промпт: создать новое событие + миксин для него

Скопируй этот текст в AI-агента ПОСЛЕ главного промпта (PROMPT_FOR_AI.md).

---

Ты работаешь в проекте Dimasik (glear, Minecraft 26.2, Java 25, Fabric).
Задача: создать НОВОЕ СОБЫТИЕ и точку его публикации.

## Как устроены события

- `sg.ec.Event` — пустой маркер. `CancellableEvent` — отменяемое
  (`isCancelled()` / `setCancelled(boolean)`).
- `EventBus.post(event)` рассылает по точному типу класса.
  Событие без `post` никогда не вызовется.
- События постятся из миксинов `sg.mx`, например:
  `PlayerTickEvent` в `LocalPlayerMovementSyncMixin.tick()` (HEAD),
  `PlayerTickEvent.Post` в TAIL.
- Слушатель: поле `EventListener<T>` + `this::method` в модуле.

## Шаги

1. Проверь, что события ещё нет: `ls glear/src/main/java/sg/ec/*Event*.java`,
   `grep -rn "class XxxEvent" glear/src`.
2. Создай `glear/src/main/java/sg/ec/XxxEvent.java`:
   - `implements Event` (или `extends CancellableEvent` если нужна отмена)
   - Поля — только данные события (пакет, сущность, позиция и т.п.),
     геттеры, конструктор. Без логики.
   - Пример: `PacketReceiveEvent` (поле `Packet<?> packet`, `getPacket()`).
3. Найди точку публикации: прочитай похожий миксин
   (`grep -rn "getEventBus().post" glear/src/main/java/sg/mx/`).
   Добавь `post` в нужное место с проверкой
   `!BotWorldContexts.isBackgroundContext()` (см. `EventBus.post`).
   Если нужен новый миксин — см. `04-new-mixin.md`.
4. Подпиши модуль: поле `EventListener<XxxEvent>` + `this::method`.
5. Сборка, `git diff --stat`, отчёт.

## Запрещено

- Событие без `post` (мёртвый код).
- Логика внутри класса события.
- Пост из фонового потока без `MC.execute(...)`.

## Задача пользователя

[ВСТАВЬ: какое событие нужно, какие данные, где публиковать, кто слушает]
