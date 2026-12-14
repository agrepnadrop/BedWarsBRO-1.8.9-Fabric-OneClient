# BedwarsBro — OneClient / Ornithe Gen 2

Target: Minecraft 1.8.9, OneClient 2.14.1, Fabric Loader 0.20.1,
Ornithe Calamus Gen 2.

## Migrated feature batch

- Ornithe/Ploceus build scaffold and Fabric client entrypoint.
- Minecraft lifecycle/tick mixins and native keybind registration.
- Settings screen on **F8**, status overlay toggle on **O**.
- Persistent configuration in `bedwarsbro.properties`.
- Session clock since current world load.
- HUD coordinates (X/Y/Z) and FPS counter, each independently configurable.
- All four HUD/settings switches are stored across restarts.

## Migration status

The recovered upstream Forge project has 83 Java files. Its Forge event bus,
configuration framework, commands, minimap, chat listeners and remaining
feature modules need individual migration. Decompiled MCP/SRG references must
be checked against the 1.8.9 mappings. Features intended to provide unfair
multiplayer advantage, player tracking/ESP, automated aiming or anti-cheat
evasion are intentionally excluded.

The session clock measures local world session time, not a server-confirmed
BedWars match duration. Match-state detection and the original generator timers
remain pending chat/scoreboard migration.

## Build

Requires JDK 25. Run `gradle --no-daemon build`; output is under
`build/libs/`. GitHub Actions builds this branch and PR #1.

Recovered upstream source: https://github.com/agrepnadrop/vdsfwedfs
