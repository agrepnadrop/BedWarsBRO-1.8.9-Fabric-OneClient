# BedwarsBro — OneClient / Ornithe Gen 2

Target: Minecraft 1.8.9, OneClient 2.14.1, Fabric Loader 0.20.1,
Ornithe Calamus Gen 2.

## Current migration state

- Ornithe/Ploceus Gradle build scaffold is in place.
- Fabric client entrypoint and lifecycle mixins replace the Forge bootstrap.
- A first native client feature is implemented: toggleable status overlay
  (default key: **O**, category: BedwarsBro).
- The original Forge event bus, Forge config system, commands, full keybind
  catalog, minimap, chat listener and feature modules are not yet migrated.

The upstream recovery repository has 83 recovered Java files. They still
contain Forge imports and decompiler-style MCP/SRG references; they cannot be
dropped into a Fabric project unchanged. Migration is being done module by
module. Multiplayer advantage/anti-cheat evasion features are excluded.

## Build

Requires JDK 25. Run `gradle --no-daemon build`; output is under
`build/libs/`. GitHub Actions is configured to run the same build on pushes
to this branch and pull requests.

Upstream recovered sources: https://github.com/agrepnadrop/vdsfwedfs
