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
- Singleplayer-only Godbridge angle helper: `/bwbro godbridge` smoothly aligns yaw to the nearest diagonal and pitch to 75 degrees; `/bwbro godbridge off` disables it.
- Singleplayer-only bed scanner: `/bwbro bedscan` scans the local integrated world within 24 blocks horizontally and 8 vertically, then displays up to three nearest bed-block coordinates and distances; `/bwbro bedscan off` disables it.
- Singleplayer-only convenience ports: `/bwbro autosprint` enables sprint while moving forward; `/bwbro maxwool` switches to a larger wool stack when the held stack is low; `/bwbro bedtool` selects the strongest hotbar tool when mining a bed. Use the same commands with `off` to disable.
- All offline helpers forcibly reset when leaving singleplayer.
- Match-state detection based on scoreboard team-name/suffix heuristic,
  with original Russian game-start and team-victory chat markers as additional signals.
- Generator countdowns read from nearby server-provided armor-stand holograms.
- Local client command aliases from the recovered `CommandModHelp`: `/bwbro`,
  `/bedwarswbro`, and `/bro`. Includes help and local HUD/timer/settings toggles.
- Local friends and mute-name lists: `/bwf add|remove|list` and `/bwmute add|remove|list`.
- Local mute filter suppresses matching visible chat sender lines; friend names are exempt.
- Purchase history from visible server purchase confirmations via `/bwbroshop`.
- User-triggered rainbow chat: `/r текст` (or `/bwrainbow текст`) and persistent palette controls with `/rs`; no automatic message queue or background chat sending.

## Migration status

The recovered upstream Forge project has 83 Java files. Safe local command, chat,
HUD and purchase-history pieces have been ported in batches. Remaining work includes
additional harmless hint/UI modules, minimap review, and broader settings coverage.
Decompiled MCP/SRG references must be checked module by module against target mappings.

The Godbridge angle helper and bed scanner are hard-gated to an integrated singleplayer
world and disable themselves when a multiplayer server is joined. No aim, bed scanning, movement automation or hotbar automation
feature is active on multiplayer servers. Other features intended to provide unfair
multiplayer advantage, player tracking/ESP, automated combat aiming or anti-cheat
evasion are intentionally excluded.

The session clock measures local world session time. The match clock starts from
the source project's BedWars scoreboard heuristic or explicit game-start chat
line, and stops when the scoreboard no longer matches or the victory line arrives.
Generator values are displayed only when matching server holograms are found.

## Build

Requires JDK 25. Run `gradle --no-daemon build`; output is under
`build/libs/`. GitHub Actions builds this branch and PR #1.

Recovered upstream source: https://github.com/agrepnadrop/vdsfwedfs
