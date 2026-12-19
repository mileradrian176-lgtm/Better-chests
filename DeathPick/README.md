# Death Pick — Minecraft 1.9 / Forge

This project contains the supplied Death Pick mod source. It targets Minecraft 1.9 with Forge 12.16.1.1938.

## Gameplay described by the source
- On eligible deaths, the player can choose up to five item stacks to keep after respawning.
- Unselected items are dropped at the recorded death location when the menu closes.
- The eligibility period is controlled by `PERIOD` in `DeathEvents.java`.

## Build
The GitHub Actions workflow in the parent repository builds this project with JDK 8 and legacy ForgeGradle. The resulting JAR is uploaded as a workflow artifact.

**Status:** Not yet compiler-tested or tested in Minecraft. A successful CI build verifies compilation and packaging only; it does not prove runtime behavior.
