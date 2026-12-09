# Duskholm

Duskholm adds a new dimension to Minecraft: a twilight realm of floating islands above a low sea of mist, with its own biomes, blocks, creatures, ruins, a fortress and a boss.

Install it on both the client and the server. It needs no other mod besides the loader (Fabric API on Fabric).

## Versions

| Minecraft | Loaders | Source |
| --- | --- | --- |
| 26.3 | Fabric, NeoForge | [26.3](https://github.com/santiagosantofimio/duskholm/tree/26.3) |
| 26.1.2 | Fabric, NeoForge | [26.1.2](https://github.com/santiagosantofimio/duskholm/tree/26.1.2) |
| 1.21.11 | Fabric, NeoForge | [1.21.11](https://github.com/santiagosantofimio/duskholm/tree/1.21.11) |
| 1.21.1 | Fabric, NeoForge | [main](https://github.com/santiagosantofimio/duskholm/tree/main) |
| 1.20.1 | Fabric, Forge | [1.20.1](https://github.com/santiagosantofimio/duskholm/tree/1.20.1) |
| 1.18.2 | Fabric, Forge | [1.18.2](https://github.com/santiagosantofimio/duskholm/tree/1.18.2) |
| 1.16.5 | Fabric, Forge | [1.16.5](https://github.com/santiagosantofimio/duskholm/tree/1.16.5) |

## Features

- A new dimension, Duskholm, reached through the Star Altar, a ritual under the night sky.
- Three biomes: Twilight Forest, Crystal Plain and Spectral Swamp.
- Duskwood trees, glow blooms, dusk stone and soil, crystal blocks.
- Duskite ore, ingots, a full set of tools and armor.
- Three creatures: Glimmerhen, Gloomhorn and the hostile Shade.
- Small ruins with loot and a fortress guarded by the Dusk Sovereign boss.
- Advancements, a JSON config and the `/duskholm` command.

## Getting in

1. Craft Dusk Shards: amethyst shard, glowstone dust and lapis lazuli, shapeless. You need 4 for the altar and 4 more for each trip.
2. Craft the Star Altar: a Dusk Shard in each corner, an amethyst block on each side and a lapis block in the middle.
3. Craft Constellation Pillars: an amethyst block above two blocks of quartz, in a single column, gives 4.
4. In the Overworld, under the open sky, place the altar and put one pillar 3 blocks away to the north, south, east and west, at the same height.
5. Use a Dusk Shard on each pillar to charge it.
6. At night, stand on the altar for two seconds.

The pillars lose their charge after each trip from the Overworld. You arrive next to an altar in Duskholm that works at any time: stand on it to go back. The destination is checked for solid floor, free air and no fluids.

## Configuration

The file `config/duskholm.json` is created on first start. Missing keys are added without touching your changes. Run `/duskholm reload` to apply edits.

| Key | Default | Meaning |
| --- | --- | --- |
| portalTransitionTicks | 40 | Ticks to stand on the altar before travelling |
| portalLookupRadius | 16 | Radius to look for an existing altar at the destination |
| portalSearchRadius | 32 | Radius to search for a safe landing |
| shadeDamage | 4.0 | Shade attack damage |
| gloomhornDamage | 4.0 | Gloomhorn attack damage |
| bossHealth | 300.0 | Dusk Sovereign health |
| bossDamage | 10.0 | Dusk Sovereign attack damage |
| bossShadeCap | 4 | Maximum Shades the boss keeps alive |
| bossSummonIntervalTicks | 200 | Ticks between boss summons |

## Commands

- `/duskholm reload` reloads the config (permission level 2).
- `/duskholm status` shows how many times the boss was defeated in the world.

## Building

```
./gradlew build
cd forge && ./gradlew build
```

The first command builds Fabric and the second builds Forge. Requires a Java 17 toolchain. The Forge build has its own Gradle 8.8 wrapper, which must run on JDK 17 or 21. Jars are produced in `fabric/build/libs` and `forge/build/libs`.

## License

MIT
