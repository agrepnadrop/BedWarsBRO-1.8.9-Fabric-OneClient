# BedwarsBro — OneClient / Ornithe Gen 2

Target: Minecraft 1.8.9, OneClient 2.14.1, Fabric Loader 0.20.1,
Ornithe Calamus Gen 2.

## Migrated so far

- Ornithe/Ploceus Gradle build scaffold.
- Fabric client entrypoint and Minecraft lifecycle/tick mixins.
- Native keybind registration without Forge ClientRegistry.
- Status overlay, toggled with **O**.
- Native non-pausing settings screen, opened with **F8**.
- Persistent configuration in `bedwarsbro.properties`.
- Local session clock, enabled by default and configurable in settings. It measures time since the current world was loaded; it is not a server-verified BedWars match timer.

## Still to migrate

The recovered upstream Forge project has 83 Java files. Its Forge event bus,
configuration framework, commands, minimap, chat listeners and remaining
feature modules need individual migration. Decompiler-style MCP/SRG references
must be checked against the 1.8.9 mappings. Features intended to provide
unfair multiplayer advantage or evade anti-cheat are intentionally excluded.

## Build

Requires JDK 25. Run `gradle --no-daemon build`; output is under
`build/libs/`. GitHub Actions builds this branch and PR #1.

Upstream recovered sources: https://github.com/agrepnadrop/vdsfwedfs
