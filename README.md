# SelfHealthIndicator

A lightweight, client-side **Fabric** companion addon for **ZakoHealthIndicator** that displays your own health right underneath your opponent's HP indicator during PvP fights.

**Author:** `slavaslava10201`  
**License:** MIT  
**Minecraft:** `1.21.11` (Fabric)  
**Dependencies:** Fabric Loader `>= 0.18.0`, Fabric API (Cloth Config is bundled)

## Features
- **Synchronized PvP Display:** appears right below your opponent's health indicator when you hit a player (`targetDelay = 10000 ms` by default), and resets on non-player hits.
- **Color-Coded Health Tiers:** `≤ 5` Red, `≤ 10` Gold, `≤ 15` Yellow, `≤ 20` Green, `> 20` Dark Green.
- **Dynamic Scaling:** `1.3x` at `≥ 10 HP`, automatically scales up to `2.0x` below `10 HP`.
- **Separate Config:** `config/selfhealthindicator.json5` (no conflict with `zakohealthindicator.json5`).

## In-Game Commands
Use `/shi` (or `/selfhealthindicator`):
- `/shi toggle`
- `/shi relativeX <0..1>`
- `/shi relativeY <0..1>`
- `/shi normalScale <float>`
- `/shi lowHpScale <float>`
- `/shi targetDelay <ms>`
- `/shi help`

## Build
Requires Gradle (Java 21):
```bash
gradle clean build
```
Output JAR: `build/libs/SelfHealthIndicator-1.0.0+1.21.11.jar`
