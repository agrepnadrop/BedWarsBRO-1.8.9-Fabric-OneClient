# BedwarsBro — OneClient / Ornithe Gen 2

Target: Minecraft 1.8.9, OneClient 2.14.1, Fabric Loader 0.20.1,
Ornithe Calamus Gen 2.

## Migrated feature batches

- Ornithe/Ploceus build scaffold and Fabric client entrypoint.
- Minecraft lifecycle/tick mixins and native keybind registration.
- Settings screen on **F8**, status overlay toggle on **O**.
- Persistent configuration in `bedwarsbro.properties`.
- HUD: local session clock, match clock, generator countdowns, coordinates and FPS.
- Low-wool crosshair warning from the original `GuiCrosshairBlocks`: displays only the local held wool count (10 or fewer) when looking down in an active BedWars match; configurable in F8.
- Match-state detection based on scoreboard team-name/suffix heuristic,
  with original Russian game-start and team-victory chat markers as additional signals.
- Generator countdowns read from nearby server-provided armor-stand holograms.
- Local client command aliases from the recovered `CommandModHelp`: `/bwbro`,
  `/bedwarswbro`, and `/bro`. Includes help and local HUD/timer/settings toggles.
- Command router intercepts only these three local aliases; all other chat commands
  are passed through to the server unchanged.

## Migration status

The recovered upstream Forge project has 83 Java files. This batch replaces the
Forge client-command registration for the safe help/settings subset. Remaining
work includes the original friends/mute/shop/history command logic, hint modules,
minimap, chat formatting/listeners and settings coverage. Decompiled MCP/SRG
references must be checked module by module against target mappings.

Features intended to provide unfair multiplayer advantage, player tracking/ESP,
automated aiming or anti-cheat evasion are intentionally excluded.

The session clock measures local world session time. The match clock starts from
the source project's BedWars scoreboard heuristic or explicit game-start chat
line, and stops when the scoreboard no longer matches or the victory line arrives.
Generator values are displayed only when matching server holograms are found.

## Build

Requires JDK 25. Run `gradle --no-daemon build`; output is under
`build/libs/`. GitHub Actions builds this branch and PR #1.

Recovered upstream source: https://github.com/agrepnadrop/vdsfwedfs
