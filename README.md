# BedwarsBro — OneClient / Ornithe Gen 2

Minecraft 1.8.9 client-side port targeting OneClient 2.14.1
(Fabric Loader 0.20.1, Ornithe Calamus Gen 2).

## Build

Requires JDK 25 and Gradle. Run `gradle build`; the remapped mod JAR is
written under `build/libs/`.

## Port status

This branch establishes the Ornithe Gen 2 build and Fabric client entrypoint.
The upstream recovery repository contains Forge 1.8.9 sources, not a Fabric
project. Forge lifecycle, event bus, keybind, command, GUI and configuration
APIs must be migrated to Fabric/Ornithe equivalents before feature parity.
The initial bootstrap is not yet a functional port of the original mod.

Upstream source: https://github.com/agrepnadrop/vdsfwedfs
