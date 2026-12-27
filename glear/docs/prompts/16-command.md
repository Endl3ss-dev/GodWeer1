# Промпт: клиентская команда

Скопируй этот текст в AI-агента ПОСЛЕ главного промпта (PROMPT_FOR_AI.md).

---

Ты работаешь в проекте Dimasik (glear, Minecraft 26.2, Java 25, Fabric).
Задача: создать/изменить КЛИЕНТСКУЮ КОМАНДУ.

## Как устроены команды

- Реестр: `sg.ec.CommandRegistry extends ArrayList<ClientCommand>`,
  префикс `getPrefix()`, выполнение `execute(String input)`,
  проверка `isCommand(String input)`, диспетчер Brigadier
  `getDispatcher()`.
- Отправка из чата: `ChatMessages.sendText(String)` — если начинается
  с префикса, выполняется как команда, иначе как чат/серверная команда.
- Примеры: `BindCommand`, `ConfigCommand`, `FriendCommand`,
  `GpsCommand`, `HelpCommand`, `FakePlayerCommand` в `sg/ec/`.
  Прочитай 1–2 примера целиком перед работой.
- Аргументы: Brigadier (`CommandDispatcher<ClientSuggestionProvider>`),
  таб-комплит (`TabCompleteEvent`, `CommandSuggestionsBaritoneMixin`).

## Шаги

1. Прочитай `CommandRegistry` + 1–2 примера команд.
2. Создай класс команды (по образцу), зарегистрируй в `CommandRegistry`
   (найди место регистрации в конструкторе).
3. Реализуй парсинг аргументов, подсказки, обработку ошибок
   (`CommandException` и наследники в `baritone/api/command/exception/`
   или `sg/ec/` — проверь `grep`).
4. Проверь null (`MC.player`, `MC.level`) и клиентский поток.
5. Сборка, `git diff --stat`, отчёт. Опиши синтаксис команды.

## Запрещено

- Выдумывание базового класса команды — только из `CommandRegistry`
  и примеров.
- Команда без регистрации (не появится в клиенте).
- Отправка серверных команд без проверки префикса.

## Задача пользователя

[ВСТАВЬ: синтаксис команды, аргументы, что должна делать]
