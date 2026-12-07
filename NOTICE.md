# Notices and Attribution

**Applied Color Applicators — Forge 1.20.1 backport**
<https://github.com/LunaeKim99/AppliedColorApplicator-1.20.1>

This is an unofficial backport. It is not affiliated with or endorsed by the original
author beyond the permission granted in
<https://github.com/BlueSheep2804/AppliedColorApplicator/issues/1>.

## Original project

**Applied Color Applicators**

- (c) 2026 BlueSheep2804
- <https://github.com/BlueSheep2804/AppliedColorApplicator>
- Code: GNU Lesser General Public License v3.0 (LGPL-3.0) — <https://www.gnu.org/licenses/lgpl-3.0.html>
- Textures and models: Creative Commons Attribution-NonCommercial-ShareAlike 3.0 Unported
  (CC BY-NC-SA 3.0) — <https://creativecommons.org/licenses/by-nc-sa/3.0/>

## This backport

**Forge 1.20.1 port and its modifications**

- (c) 2026 LunaeKim99
- <https://github.com/LunaeKim99/AppliedColorApplicator-1.20.1>
- Code: LGPL-3.0, same as the original. The complete corresponding source for this
  backport is the repository above; the exact source for every published jar is the
  matching Git tag / release.
- The LGPL-3.0 text is shipped in the jar as `META-INF/LICENSE-AppliedColorApplicators.md`
  and in the repository as `LICENSE.md`.

## Applied Energistics 2 assets

Some textures and models are reused from Applied Energistics 2.

- (c) 2020 Ridanisaurus Rid — <https://github.com/Ridanisaurus/>
- (c) 2013-2020 AlgorithmX2 et al.
- CC BY-NC-SA 3.0 — <https://creativecommons.org/licenses/by-nc-sa/3.0/>

## Modifications to the original assets in this backport

- **Textures:** every PNG, `.png.mcmeta` animation file and `.aseprite` source in
  `assets/appliedcolorapplicators/textures/` is copied byte-for-byte from the original
  project. No texture was modified.
- **Item models:** the four applicator models
  (`infinity_color_applicator.json`, `infinity_color_applicator_colored.json`,
  `creative_color_applicator.json`, `creative_color_applicator_colored.json`) were
  re-authored for Minecraft 1.20.1. The original models only declared
  `"parent": "ae2:item/color_applicator"` (plus an `overrides` entry); the backport
  replaces them with standalone Blockbench geometry ported from AE2 1.21.1's
  `ae2:item/color_applicator` and `ae2:item/color_applicator_colored` models. The
  changes are limited to:
  - `textures.base` and `textures.particle` now point at this mod's own
    `appliedcolorapplicators:item/tool_base_infinity` / `tool_base_creative` textures;
  - the `overrides[0].model` entry now points at this mod's own `_colored` model.

  Element geometry, UVs, `tintindex` values and the AE2 tip texture references are
  unchanged from that AE2 1.21.1 geometry.
- **Other resources:** `infinity_dyes_cell.json`, the block model, the language files and
  the remaining data files are unmodified ports of the original project (adapted only for
  the 1.20.1 directory layout and JSON schema).
- **Source code:** ported from NeoForge 1.21.1 to Forge 1.20.1. See the repository commit
  history and `CHANGELOG.md` for the exact changes.
