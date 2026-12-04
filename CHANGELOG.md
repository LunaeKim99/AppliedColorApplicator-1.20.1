# Changelog

All notable changes to the Forge 1.20.1 backport of Applied Color Applicators are
documented here. The format is based on
[Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and release artifacts follow
`<mod version>+<minecraft version>`.

## [1.2.0+1.20.1] - 2026-12-04

### Added

- AE2 UELM 15.5.9 compatibility: one jar supports AE2 15.4.12 through UELM 15.5.9-uelm
  (mods.toml range `[15.4.12,15.6)`).
- Hidden Fluix/transparent step in the Infinity Color Applicator scroll cycle; it is not
  listed in the Dyes Cell/applicator tooltip or ME network, but can be scrolled to and used
  to clean cables.
- FTB Ultimine shapeless support: connected AE2 cable buses are recolored up to Ultimine's
  `maxBlocks`.

### Changed

- Ultimine handler now uses the clicked face and block center instead of a hardcoded top
  face, so selections work in any orientation.

### Fixed

- Ultimine tunnel/shaped selections no longer depend on a single horizontal direction.

### Requirements

- Forge 47.4.20, Java 17, Kotlin for Forge 4.12.0, GuideME 20.1.7, AE2 15.4.12 or
  UELM 15.5.9-uelm.

### Validation

- `gradle clean build` green.
- Production Forge 1.20.1 server: AE2 15.4.12 and UELM 15.5.9-uelm both reached `Done`
  with the mod and common Mixins loaded.

## [1.1.0+1.20.1] - 2026-12-04

### Added

- Initial Forge 1.20.1 backport of Applied Color Applicators (upstream targets
  Minecraft 1.21.1 / NeoForge).
- Infinity Color Applicator: colours AE2 cables and cable buses without consuming dye.
- Creative Color Applicator: consumes neither dye nor power.
- Infinity Dyes Cell: supplies all 16 dyes indefinitely.
- Own creative tab, placed before AE2's Facades tab.
- FTB Ultimine integration (optional): right-clicking with a Color Applicator recolours
  every block in the current Ultimine selection.

### Miscellaneous

- Transparent colour costs AE only and is excluded from cell contents and tooltips.
- Data generation output follows the 1.20.1 schema (`recipes/`, `advancements/`, and
  `forge:` conventional tags).

[1.2.0+1.20.1]: https://github.com/LunaeKim99/AppliedColorApplicator-1.20.1/releases/tag/v1.2.0%2B1.20.1
[1.1.0+1.20.1]: https://github.com/LunaeKim99/AppliedColorApplicator-1.20.1/releases/tag/v1.1.0%2B1.20.1
