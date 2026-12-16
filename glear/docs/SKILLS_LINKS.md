# Скиллы и ресурсы для AI (скачать/открыть)

> Что это: ссылки, которые стоит дать AI-агенту (или скачать самому),
> чтобы он лучше работал с Dimasik (Minecraft 26.2 + Fabric).
> Проверено: декабрь 2026. Не качай неизвестные .exe/.jar без проверки.

## 1. Agent Skills (Anthropic) — скиллы для AI-агентов

- **Репозиторий скиллов (официальный):**
  https://github.com/anthropics/skills
  Скиллы — это папки с `SKILL.md`, которые Claude загружает под задачу.
  В репозитории: примеры скиллов, шаблон и спецификация.
  Установка в Claude Code:
  `/plugin marketplace add anthropics/skills`, затем
  `/plugin install document-skills@anthropic-agent-skills`
  или `example-skills`. Подробнее: README репозитория.
- **Спецификация Agent Skills:** https://agentskills.io/specification
- **Шаблон скилла:** папка `template/` внутри репозитория выше.
- **CLI установки скиллов (сообщество):** https://skills.sh —
  `npx skills add <owner>/<repo> --skill <name>`.
- **Каталог/рейтинг коллекций скиллов:** https://agentskillshub.top/best/claude-code-skills/
- **Awesome-списки скиллов (скачивать по одному, не целиком):**
  - https://github.com/ComposioHQ/awesome-claude-skills
  - https://github.com/sickn33/agentic-awesome-skills
  - https://github.com/VoltAgent/awesome-agent-skills
  - https://github.com/zhuyansen/awesome-claude-code-skills-collections
  - https://github.com/hesreallyhim/awesome-claude-code
- **Спецификация AGENTS.md (для файла `AGENTS.md` в корне проекта):**
  https://agents.md и https://github.com/openai/codex/blob/main/docs/agents_md.md
  Важно: Claude Code читает `AGENTS.md` только если рядом нет `CLAUDE.md`
  (с версии 2.1.277). Поэтому в `glear/` есть и `CLAUDE.md` (указатель).
- **Как создавать свои скиллы:** папка с `SKILL.md` (frontmatter `name` +
  `description` + инструкции). Для Dimasik можно сделать скилл
  «dimasik-module» по образцу `PROMPT_FOR_AI.md` + `docs/prompts/`.

## 2. Fabric / Minecraft 26.2 (главное для этого проекта)

- **Fabric для Minecraft 26.2 (официальный пост):**
  https://fabricmc.net/2026/06/15/262.html
  Java 25, Loom 1.17, Gradle 9.5.1, Vulkan-бэкенд, `Gui`/`Hud`,
  `BlockIds`/`ItemIds`. Читать первым.
- **Fabric Documentation (Loom):** https://docs.fabricmc.net/develop/loom/
  Как работает Loom, run-конфиги, jar-in-jar, Mixin-обработка.
- **Fabric Documentation (главная):** https://docs.fabricmc.net/
- **Fabric Wiki — Mixins (введение):** https://wiki.fabricmc.net/tutorial:mixin_introduction
  `@Inject`, `@Overwrite`, MixinExtras. Читать перед написанием миксинов.
- **Fabric Loom (GitHub):** https://github.com/FabricMC/fabric-loom
- **Fabric Loader (GitHub):** https://github.com/FabricMC/fabric-loader
- **Fabric API (GitHub):** https://github.com/FabricMC/fabric-api
- **Fabric Meta API (версии):** https://meta.fabricmc.net/
  Проверить актуальные Loader/Loom/Fabric API для 26.2.

## 3. Mixin / MixinExtras

- **Mixin (GitHub):** https://github.com/SpongePowered/Mixin
- **Mixin Wiki:** https://github.com/SpongePowered/Mixin/wiki
- **MixinExtras (GitHub):** https://github.com/LlamaLad7/MixinExtras
  В проекте версия `0.5.5`. `@ModifyExpressionValue` и др.
- **Mixin Javadoc:** смотреть в исходниках/IDE (аннотации `@Inject`,
  `@Redirect`, `@ModifyArg` и т.д.).

## 4. Baritone (встроен в проект, не внешний мод)

- **Baritone (GitHub):** https://github.com/cabaletta/baritone
  В `glear` Baritone уже встроен (`baritone/*`), внешний мод запрещён
  (`breaks` в `fabric.mod.json`). Используй как референс API, не как зависимость.

## 5. Сопутствующие моды (из run_test.log / fabric.mod.json)

- **ViaFabricPlus:** https://github.com/ViaVersion/ViaFabricPlus
  В `run_test.log` версия `5.0.2` (протоколы, ViaBackwards и др.).
- **Voicechat:** https://github.com/henkelmax/voicechat
  В `run_test.log` версия `2.6.21+26.2`. В `fabric.mod.json` — `suggests`.
- **MeteorDev Maven (репозиторий в build.gradle):**
  https://maven.meteordev.org/releases/

## 6. Локальные референсы (уже в репозитории, лучше интернета)

- `SystemSRC 26.2/` — та же версия Minecraft 26.2, другой клиент.
- `sk 26.2/` — та же версия 26.2, другой клиент.
- `Swerve/docs/` — пример документации модулей (KillAura, Speed и др.).
- `Prestige/` — другой клиент, `BUILD-STATUS.txt`, `MODULES.tsv`.
- `glear/renaming-mapping.json` — карта переименований (224 модуля).

## 7. Что НЕ искать

- «glear» — имя папки, публичной версии нет.
- Yarn для 26.2 — не публикуется. Не ищи Yarn-маппинги для 26.2,
  используй официальные имена `net.minecraft.*` и локальный код.
- Примеры для 1.21.x без сверки с 26.2 — только как идеи, не как код.
