# Applied Color Applicators — Forge 1.20.1 backport

This directory is the **Minecraft 1.20.1 / Forge** backport of
[Applied Color Applicators](https://github.com/BlueSheep2804/AppliedColorApplicator).

The upstream mod targets Minecraft 1.21.1 on NeoForge. This repository is the
standalone Forge 1.20.1 backport; the development/porting notes live outside the
repository.

Current release: **1.2.1+1.20.1** (`appliedcolorapplicators-1.2.1+1.20.1.jar`).
This release only adds attribution/licence notices (see [NOTICE.md](NOTICE.md));
gameplay is unchanged from 1.2.0.

## Features

- **Infinity Color Applicator** — a Color Applicator that does not consume dye.
- **Creative Color Applicator** — an applicator that consumes neither dye nor power.
- **Infinity Dyes Cell** — a storage cell that yields dye indefinitely.
- **Fluix / transparent scroll step** — one step past the last dye selects AE2's
  transparent colour. It is not a dye, so it never appears in the cell, tooltip or
  network contents.
- **FTB Ultimine integration** — right-clicking recolours Ultimine's whole selection;
  shapeless mode walks the connected AE2 cable bus network up to Ultimine's `maxBlocks`.

## Fluix (transparent) on the scroll wheel

AE2's `ColorApplicatorItem` only cycles through colours that are physically present in
the applicator's cell, and it represents transparent with a snowball. The infinity
applicators always have every dye, so `InfinityColorApplicatorItem.cycleColors` rebuilds
that cycle from the dyes the cell actually exposes (partition/inverter filters still
apply) and appends a single hidden entry: Fluix / transparent. Scroll one step past the
last dye to reach it; scrolling further wraps back to the first dye.

The snowball behind that entry is hidden on purpose. It stays out of the cell's
`getAvailableStacks`, so it never appears in the Infinity Dyes Cell tooltip, the
applicator tooltip or the ME network view, and it cannot be inserted. It is only
*extractable*, which is what tells the scroll cycle whether the applicator's config
still permits transparent mode; a transparent use itself is charged for AE, never a dye.
A fresh applicator with no stored colour still defaults to the first dye (AE2's
`getColor` behaviour), never to Fluix.

## Requirements

| Component          | Version                |
| ------------------ | ---------------------- |
| Minecraft          | 1.20.1                 |
| Forge              | 47.4.20                |
| Kotlin for Forge   | 4.12.0                 |
| Applied Energistics 2 | 15.4.12 to 15.5.9-uelm |
| Java               | 17                     |

The single jar supports AE2 **15.4.12** (last upstream Forge 1.20.1 release) through
**AE2 UELM 15.5.9-uelm** (the unofficial extended-lifecycle fork). `mods.toml` declares
`[15.4.12,15.6)`; both endpoints were verified against a production Forge 47.4.20
dedicated server. No UELM-only API is used, so the jar stays compatible with 15.4.12.

[FTB Ultimine](https://www.curseforge.com/minecraft/mc-mods/ftb-ultimine-forge)
is compiled against (2001.1.8) for the right-click handler integration but is
not a hard dependency at runtime.

## FTB Ultimine integration

When Ultimine is installed, right-clicking with a Color Applicator recolours every
block in Ultimine's selection. The selected face is reused for each block, so the
applicator still colours the side the player clicked.

Shapeless mode needed special handling: Ultimine's `merge_tags_shapeless` defaults
only cover stone/ore tags, and AE2 cable bus blocks match none of them, so Ultimine
returns an empty (or single-block) selection. For that case the mod walks the
connected cable bus network itself, starting at the clicked block and following the
six axis directions through adjacent `CableBusBlock` positions only. The walk is
bounded by Ultimine's `maxBlocks` setting, so shapeless cable colouring covers up to
that many connected cable buses. It never crosses into a non-cable block, and every
target is still applied through AE2's normal `useOn` path (power, dye, creative and
transparent-colour behaviour are unchanged).

Tunnel and shaped modes already return the right positions (`merge_tags_shaped`
defaults to `["*"]`), so those modes keep using Ultimine's selection unchanged.

## Project layout

```
forge-1.20.1/
├── build.gradle                 # ForgeGradle 6, Kotlin, AE2/Ultimine deps
├── gradle.properties            # versions + mod metadata (expanded into mods.toml)
├── settings.gradle              # Forge maven + foojay toolchain resolver
└── src/
    ├── generated/resources/     # datagen output (assets + data), included in the jar
    └── main/
        ├── kotlin/               # mod sources (Kotlin)
        └── resources/            # mods.toml, pack.mcmeta, mixin config, assets
```

Data files use the 1.20.1 layout and schema:

- `data/<ns>/recipes/*.json` (not `recipe/`)
- `data/<ns>/advancements/*.json` (not `advancement/`)
- recipe results use `"item"` (not `"id"`)
- `inventory_changed` item predicates use `"items": ["<id>"]` (an array)
- Forge conventional tags (`forge:dyes/*`, `forge:ingots/netherite`) instead of
  the `c:` tags that NeoForge/modern conventions use

## Building

Requires JDK 17.

```bash
./gradlew build
```

The resulting jar is written to `build/libs/appliedcolorapplicators-<version>.jar`.

## Validation

- `gradle clean build` passes with JDK 17 + Gradle 8.8.
- Production Forge 1.20.1 dedicated server smoke test (Forge 47.4.20, AE2
  15.4.12, KFF 4.12.0, GuideME 20.1.7): the mod loads, both common Mixins
  apply, the config registers, all three items register, and the server reaches
  `Done` and stops cleanly with exit 0.
- Same smoke test with **AE2 UELM 15.5.9-uelm** (`ae2` 15.5.9-uelm, KFF 4.12.0,
  GuideME 20.1.7): mod loads, both common Mixins apply, `Done (6.377s)`, no
  `dev.bluesheep.*` errors. Compiles against the Expandium Maven artifact;
  runtime was tested with the published UELM release jar.
- FTB Ultimine is compile-only; it is not present in the test server, so the
  optional handler is never registered there. The shapeless cable-bus walk is
  covered by a static bytecode check (six-direction neighbours, `CableBusBlock`
  filter, `maxBlocks` cap, `visited` set); in-game verification is done by the
  user with Ultimine installed.
- Dev `runServer` with a production AE2 jar can fail inside AE2's own Mixin
  refmap (SRG vs dev mappings). That is an AE2 dev-runtime issue, not this mod;
  use a production server test for end-to-end validation.

## License

Original project: **Applied Color Applicators**, (c) 2026 BlueSheep2804 —
<https://github.com/BlueSheep2804/AppliedColorApplicator>.

- Mod code (original and backport): LGPL-3.0 — see [LICENSE.md](LICENSE.md),
  <https://www.gnu.org/licenses/lgpl-3.0.html>. Complete corresponding source for this
  backport is this repository:
  <https://github.com/LunaeKim99/AppliedColorApplicator-1.20.1>.
- Textures and models: CC BY-NC-SA 3.0, (c) 2026 BlueSheep2804 —
  <https://creativecommons.org/licenses/by-nc-sa/3.0/>. Some textures and models are
  reused from Applied Energistics 2, (c) 2020 Ridanisaurus Rid and (c) 2013–2020
  AlgorithmX2 et al., also under CC BY-NC-SA 3.0.
- Text and translations: no restriction (CC0) —
  <https://creativecommons.org/publicdomain/zero/1.0/>.

Attribution, the full asset notice and the list of modifications are in
[NOTICE.md](NOTICE.md); the same files are shipped inside the jar under `META-INF/`.

### Asset modifications

All textures are copied byte-for-byte from the original project. The four applicator item
models were re-authored for 1.20.1: instead of parenting to
`ae2:item/color_applicator[_colored]`, they embed the full Blockbench geometry ported from
AE2 1.21.1, with `textures.base`/`textures.particle` and the `overrides[0].model` target
repointed to this mod's own textures and models. Element geometry, UVs, tint indices and
the AE2 tip texture references are unchanged. See [NOTICE.md](NOTICE.md) for details.
