# Custom Chat

`Custom Chat` changes ordinary outgoing chat only while the module is enabled. Slash commands, the client's configured command prefix, and `$` IRC messages pass through unchanged. If a configured prefix would make a normal message look like one of those commands, that message is left unchanged.

## Letter replacements

`Letter replacements` is on by default; `I replacement` selects Latin `I` or digit `1` for Cyrillic `И/и` (the choice applies consistently to both cases):

| Cyrillic | Output |
|---|---|
| `В` | `V` |
| `Д` | `D` |
| `И` | `I` or `1` |
| `Ч` | `4` |
| `С` | unchanged |
| `О` | `O` |
| `У` | `U` |
| `Б` | `6` |
| `З` | `3` |
| `Е` | `E` |
| `М` | `M` |
| `К` | `K` |

Lowercase letters are mapped to lowercase Latin equivalents when applicable; `ч`, `б`, and `з` become `4`, `6`, and `3`. Cyrillic `С/с` is deliberately preserved. Replacements apply to the entire composed outgoing message, including the configured prefix and postfix.

## Message formatting

- `Global chat` adds `*` before the configured prefix and message.
- `Chat prefix` and `Chat postfix` are concatenated exactly as entered; add spaces yourself if desired.
- Formatting order is `*` (if enabled), prefix, message, postfix, then letter replacements.

## Optional messages

- `Spammer` sends `Spam message` repeatedly at `Spam delay` (500–60,000 ms, default 1,000 ms) while both the module and option are enabled. An empty message sends nothing.
- `Send kill message` listens for Russian or English kill announcements. `Kill message` is sent after a detected kill; `{player}` and `%player%` are replaced with the victim's name. The option is off by default and an empty template is ignored.

## Headless check

From `sk 26.2` with JDK 25, run `sh ./gradlew testCustomChat`. The test covers the mapping (including unchanged Cyrillic `С`), `И` alternatives, formatting order, command bypass and kill-message parsing.
