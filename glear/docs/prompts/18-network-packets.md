# Промпт: пакеты, сеть, обход античита

Скопируй этот текст в AI-агента ПОСЛЕ главного промпта (PROMPT_FOR_AI.md).

---

Ты работаешь в проекте Dimasik (glear, Minecraft 26.2, Java 25, Fabric).
Задача: работа с ПАКЕТАМИ / СЕТЬЮ / ОБХОДОМ.

## Как устроена сеть в проекте

- События: `PacketReceiveEvent` (`getPacket()`), `PacketSendEvent`,
  `PacketSendObservedEvent`. Постятся из `ConnectionPacketEventsMixin`
  и `ClientPacketEntityHooksMixin` в `sg/mx/`.
- Отправка: `MC.player.connection.sendCommand(...)` /
  `sendChat(...)` (см. `ChatMessages.sendText`), пакеты —
  `Serverbound*Packet` / `Clientbound*Packet` из `net.minecraft.network.protocol.game`.
- Предикт: `MultiPlayerGameMode.ensureHasSentCarriedItem()`,
  `startPrediction(...)` (см. `dimasik.accesswidener`),
  `BlockStatePredictionHandler`.
- Прокси/боты: `ProxyConfiguration`, `BotNetworkConnection`,
  `BotPacketDecodeRepair`, `BotProtocolCompatibility`,
  `BotWorldContexts` (фоновый контекст — `EventBus.post` не постится).
- ViaFabricPlus `5.0.2` и Voicechat `2.6.21+26.2` в `run_test.log`
  (не в `build.gradle` — проверь, откуда подхватываются).

## Правила

- Пакеты — только из клиентского потока, с проверкой
  `MC.player`, `MC.level`, `MC.getConnection()`, `connection` на null.
- Не отправляй пакеты в фоновом контексте ботов без проверки
  `BotWorldContexts`.
- Обход античита: сверяй с существующими модулями (`GrimGlideModule`,
  `NoFallModule` с режимами Grim/ReallyWorld/FunTime, `PhaseModule`),
  не выдумывай обход с нуля. Опиши, какой античит предполагается.
- Не используй API из 1.21 без проверки для 26.2 (пакеты меняются).

## Шаги

1. Прочитай похожий модуль + миксин, который постит событие.
2. Реализуй через события/пакеты по образцу, с null-проверками.
3. Сборка, `git diff --stat`, отчёт. Опиши риски (бан/кик) честно.

## Задача пользователя

[ВСТАВЬ: какие пакеты/события, что делать, какой античит]
