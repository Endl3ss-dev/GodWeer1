# Port compatibility matrix — LightBeta GUI → glear (Minecraft 1.21.4)

## Build environment (Maven is blocked in this sandbox)

| Concern | Resolution |
|---|---|
| Gradle/Loom | Cannot run — `maven.fabricmc.net`, `repo1.maven.org`, `libraries.minecraft.net` are unreachable (HTTP 000). |
| Java compiler | `jdk4py` ships a **JRE only** (no `jdk.compiler`). Fixed by using **Eclipse JDT (ECJ)**: `org.eclipse.jdt.internal.compiler.batch.Main` from the npm package `@ctxo/lang-java-analyzer` (jar `ctxo-jdt-analyzer-17.jar`, ECJ 2024-08, supports `-source 21`). |
| Minecraft 1.21.4 classes | Reused from `Swerve/.gradle/loom-cache/minecraftMaven/.../minecraft-merged-...-1.21.4-loom.mappings.1_21_4.layered+hash.2198-v2.jar` — Mojang-mapped, matching `loom.officialMojangMappings()` in `glear/build.gradle`. |
| Fabric API 0.119.4+1.21.4 | Reused from `Swerve/.gradle/loom-cache/remapped_mods/` (remapped to the same mappings). |
| loader / mixin / LWJGL / gson / guava / authlib / brigadier / datafixerupper / fastutil / joml / netty / slf4j | Reused from `Prestige/libs/compile/` (loader 0.19.5, sponge-mixin 0.17.4, LWJGL 3.3.3). |
| JDK target | Project targets Java 21; ECJ compiles with `-source 21 -target 21`. |

Harness: `glear/tools/env.sh` + `glear/tools/compile.sh`.

## API differences between LightBeta (1.21.11, Yarn) and glear (1.21.4, Mojang)

| LightBeta API (1.21.11 / Yarn) | glear equivalent (1.21.4 / Mojang) | Action |
|---|---|---|
| `net.minecraft.util.Identifier` | `net.minecraft.resources.ResourceLocation` | Rename + `Identifier.of(ns, path)` → `ResourceLocation.fromNamespaceAndPath(ns, path)` |
| `net.minecraft.client.input.KeyInput` | `int keyCode, int scanCode, int modifiers` | `Screen.keyPressed(int,int,int)`; rewrite call sites |
| `net.minecraft.client.input.CharInput` | `Screen.charTyped(char, int)` | Rewrite call sites |
| `net.minecraft.client.gui.Click` | `double x, double y, int button` | `Screen.mouseClicked(double,double,int)`; rewrite call sites |
| `net.minecraft.client.texture.AbstractTexture` / `TextureManager` | `net.minecraft.client.renderer.texture.*` | Move package |
| `AbstractTexture.getGlTextureView()` | `AbstractTexture.getId()` (int) | Adapt `Renderer2D.resolveTextureId` / `getTextureGlIdDirect` |
| `net.minecraft.client.texture.GlTexture` | *not present* in 1.21.4 | Rewrite `GlBackend` FBO attachment handling to use raw `GL30`/`GL11` calls |
| `net.minecraft.client.gl.Framebuffer` / `SimpleFramebuffer` | `net.minecraft.client.renderer.texture.*` + raw GL | Rework blur path in `Renderer2D`/`GlBackend` to raw GL |
| `net.minecraft.client.gui.render.state.GuiRenderState` / `GuiRenderer` | *not present* in 1.21.4 | `ItemTextureCache` must be reimplemented on the vanilla `GuiGraphics` path, or dropped |
| `net.minecraft.client.gl.Framebuffer` (blur source) | `com.mojang.blaze3d.platform.TextureUtil` / raw GL | Adapt blur implementation |
| `net.minecraft.text.Text` | `net.minecraft.network.chat.Component` | Rename (1:1 mapping) |
| `net.minecraft.client.util.math.MatrixStack` | `com.mojang.blaze3d.vertex.PoseStack` | Rename |
| `net.minecraft.client.MinecraftClient` | `net.minecraft.client.Minecraft` | Rename |
| `net.minecraft.item.ItemStack` / `Items` | `net.minecraft.world.item.ItemStack` / `Items` | Move package |
| `net.minecraft.util.Util` | `net.minecraft.Util` | Move package |

## Resource compatibility

| LightBeta resource | glear equivalent | Notes |
|---|---|---|
| `assets/light/fonts/CLICKGUI.ttf`, `LIGHT_GUI.ttf`, `light.ttf` | `assets/glear/fonts/…` | Runtime TTF parsing (`RuntimeTtfFont`) — self-contained, no MC API needed |
| `assets/light/fonts/*.json` (MSDF atlases) | `assets/glear/fonts/*.json` + `.png` | `MsdfFont` uses `NativeImage`/`NativeImageBackedTexture` → move to `client.renderer.texture` in 1.21.4 |
| category icons | `assets/glear/…` | Namespace `light` → `glear` throughout |
| `assets/light/cosmetics/**` | *not required* | Cosmetic/HUD assets — out of scope for the ClickGUI port |

## Scope decision — "GUI without modules"

The requested deliverable is the ClickGUI **without** the module system. Therefore the port keeps:

* `ui/gui/**` — screen, grid, cards, widgets, settings components
* `client/utils/render/**` — `Renderer2D`, `GlBackend`, `ShapeBatcher`, `TransformStack`, text stack
* `client/utils/eventbus/**` + `client/events/**` — the event bus the GUI renders through
* `client/utils/config/**`, `client/utils/math/**`, `client/utils/color/**`, animations
* `modules/api/settings/**` — the settings model the widgets render

and **drops** the actual cheat modules (`modules/impl/**`), scripting, HUD, commands and
autobuy. The GUI's module grid is therefore driven by an empty registry, keeping the GUI
code path intact and compilable.

## Modules added on top of the GUI port

| Module | Category | Source | Status |
|---|---|---|---|
| AutoSprint | Movement | Kimiko (`Utils/AutoSprint.java`) | Ported |
| GuiMove | Movement | AlphaDLC (`GuiMove.java`, legit mode) | Ported; bypass queue not ported (needs packet pipeline) |
| CustomChat | Player | Supplied code (`CustomChatModule`) | Ported via `ClientPacketListenerMixin` |
| NoDelay | Player | Supplied code | Ported via accessors on `Minecraft.rightClickDelay`/`missTime`, `MultiPlayerGameMode.destroyDelay`, `LivingEntity.noJumpDelay`. Each option has its own delay; "Кристаллы" added (end crystal in hand) |
| AirStuck | Movement | Supplied code | **Reduced**: generic mode only. Freezes position, withholds `ServerboundMovePlayerPacket` through `ConnectionMixin`, sends one resync packet on disable. Server-specific modes, chestplate/elytra logic and inventory pausing are not ported (no packet/inventory events in glear) |

## GUI changes

- Removed from the menu: Events, AutoBuy, Configs, search.
- Settings popup fills the whole ClickGui panel; title centred at the top.
- Icon filtering: the TTF atlas now has a mip chain and is sampled trilinearly (`RuntimeTtfFont`). Not yet verified visually in-game.
- Blur panel background colour is a setting (`simpleBackgroundColor`).

`glearold` is a gitlink without `.gitmodules` and no remote is reachable, so nothing could be taken from it; CustomChat came from the supplied code.
