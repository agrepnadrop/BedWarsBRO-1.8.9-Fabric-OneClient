# BedwarsBro — OneClient / Ornithe Gen 2

Target: Minecraft 1.8.9, OneClient 2.14.1, Fabric Loader 0.20.1,
Ornithe Calamus Gen 2.

## Migrated feature batches

- Ornithe/Ploceus build scaffold and Fabric client entrypoint.
- Minecraft lifecycle/tick mixins and native keybind registration.
- Settings screen on **F8**, status overlay toggle on **O**.
- Persistent configuration in `bedwarsbro.properties`.
- HUD: local session clock, match clock, generator countdowns, coordinates and FPS.
- Match-state detection based on the recovered project's scoreboard team heuristic,
  with the original Russian game-start and team-victory chat markers as additional signals.
- Generator countdowns are read from nearby server-provided armor-stand holograms.
- Each HUD feature can be toggled independently and survives restart.

## Migration status

The recovered upstream Forge project has 83 Java files. This batch ports the
match-state and generator-timer foundations without carrying over the Forge event
bus. Remaining work includes the original command system, hint modules, minimap,
chat formatting/listeners and settings coverage. Decompiled MCP/SRG references
must be checked module by module against the target mappings.

Features intended to provide unfair multiplayer advantage, player tracking/ESP,
automated aiming or anti-cheat evasion are intentionally excluded.

The session clock measures local world session time. The match clock starts from
the source project's BedWars scoreboard heuristic or its explicit game-start chat
line, and stops when the scoreboard no longer matches or the victory line arrives.
Generator values are only displayed when the matching server holograms are found.

## Build

Requires JDK 25. Run `gradle --no-daemon build`; output is under
`build/libs/`. GitHub Actions builds this branch and PR #1.

Recovered upstream source: https://github.com/agrepnadrop/vdsfwedfs
