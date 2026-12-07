# Applied Color Applicators 1.2.1+1.20.1 — Forge 1.20.1

Forge 1.20.1 backport of Applied Color Applicators: an Infinity Color Applicator that never
consumes dye, a Creative variant that consumes neither dye nor power, and an Infinity Dyes
Cell that supplies every dye indefinitely.

1.2.1 is a metadata-only release: it adds the LGPL-3.0 and CC BY-NC-SA 3.0 notices to the
jar and documents attribution and asset modifications. Gameplay is unchanged from 1.2.0.

## Highlights

- **AE2 UELM 15.5.9 support** — one jar runs on AE2 15.4.12 through AE2 UELM 15.5.9-uelm.
  `mods.toml` declares the range `[15.4.12,15.6)`.
- **Fluix / transparent scroll step** — one hidden step past the last dye selects AE2's
  transparent colour, so cables can be cleaned without consuming dye. It is not listed in
  the Dyes Cell or applicator tooltip and never appears in the ME network.
- **FTB Ultimine shapeless support** — connected AE2 cable buses are recoloured in shapeless
  mode, up to Ultimine's `maxBlocks` setting.
- **Ultimine orientation fix** — the handler now uses the clicked face and block center
  instead of a hardcoded top face, so tunnel and shaped selections no longer depend on a
  single horizontal direction.

## Requirements

| Component | Version |
| --- | --- |
| Minecraft | 1.20.1 |
| Forge | 47.4.20 |
| Java | 17 |
| Kotlin for Forge | 4.12.0 |
| Applied Energistics 2 | 15.4.12 or UELM 15.5.9-uelm (`[15.4.12,15.6)`) |
| GuideME | 20.1.7 |
| FTB Ultimine | 2001.1.8 or newer (optional) |

## Installation

1. Install Forge 47.4.20 for Minecraft 1.20.1.
2. Drop `appliedcolorapplicators-1.2.1+1.20.1.jar` into your `mods` folder alongside
   Applied Energistics 2 (or AE2 UELM), Kotlin for Forge 4.12.0 and GuideME 20.1.7.
3. Optionally add FTB Ultimine to enable multi-block recolouring.
4. Start the game — no extra configuration is required.

Use an officially published AE2 / UELM release jar. The artifact hosted on the Expandium
Maven repository is a development jar and must not be placed in a production `mods` folder.

## Compatibility and validation

The same jar was verified on a production Forge 47.4.20 dedicated server with AE2 15.4.12
and with AE2 UELM 15.5.9-uelm. Both runs loaded the mod, applied the common Mixins and
reached `Done` without errors. `gradle clean build` is green. FTB Ultimine stays an optional
compile-time integration and remains dormant when it is not installed.

## Licence and attribution

Unofficial backport, distributed with permission from the original author
(<https://github.com/BlueSheep2804/AppliedColorApplicator/issues/1>).

- Original project: Applied Color Applicators, (c) 2026 BlueSheep2804,
  <https://github.com/BlueSheep2804/AppliedColorApplicator>.
- Code (original and backport): LGPL-3.0. Complete corresponding source:
  <https://github.com/LunaeKim99/AppliedColorApplicator-1.20.1>.
- Textures and models: CC BY-NC-SA 3.0,
  <https://creativecommons.org/licenses/by-nc-sa/3.0/>. Some assets are reused from
  Applied Energistics 2, (c) 2020 Ridanisaurus Rid and (c) 2013–2020 AlgorithmX2 et al.

The jar contains `META-INF/LICENSE-AppliedColorApplicators.md` and
`META-INF/NOTICE-AppliedColorApplicators.md`; see [NOTICE.md](NOTICE.md) for the full
attribution and the list of modified assets.
