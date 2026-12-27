# CLAUDE.md

Полные инструкции по проекту — в `AGENTS.md` (прочитай его первым).

Кратко:
- Проект: клиент **Dimasik**, Fabric, Minecraft **26.2**, Java **25**,
  Loader `0.19.5`, Loom `1.17.21`, Fabric API `0.154.0+26.2`, client-only.
- Yarn для 26.2 нет — только официальные имена `net.minecraft.*`.
- Архитектура: `sg.ec.DimasikClientInitializer` → `DimasikClient` →
  `ClientManagers` → `ModuleRegistry`.
- Модуль = `extends Module`, регистрация в `ModuleRegistry` в 3 местах
  (поле + геттер + `this.add(...)`).
- События: поле `EventListener<T>` + `this::method`; `EventBus` регистрирует
  рефлексией в `enable()`/`disable()`.
- Доступ к игре: `MC` (`MinecraftAccess`), всегда с null-проверками.
- Править только внутри `glear/`; без коммитов/push/reset без просьбы.
- Перенос фич — строго 1:1, без упрощений.
- Отчёт на русском: файлы, команды, результат, что не проверено.

Подробности и готовые промпты:
- `PROMPT_FOR_AI.md` — главный подробный промпт.
- `docs/prompts/` — промпты под конкретные задачи (индекс в README).
- `docs/SKILLS_LINKS.md` — ссылки на скиллы и документацию.
