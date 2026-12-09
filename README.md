# Duskholm

Duskholm adds a new dimension to Minecraft: a twilight realm of floating islands above a low sea of mist, with its own biomes, blocks, creatures, ruins, a fortress and a boss.

Install it on both the client and the server. It needs no other mod besides the loader (Fabric API on Fabric).

## Features

- A new dimension, Duskholm, reached through a Star Altar ringed by four Constellation Pillars charged with Dusk Shards.
- Three biomes: Twilight Forest, Crystal Plain and Spectral Swamp.
- Duskwood trees, glow blooms, dusk stone and soil, crystal blocks.
- Duskite ore, ingots, a full set of tools and armor.
- Three creatures: Glimmerhen, Gloomhorn and the hostile Shade.
- Small ruins with loot and a fortress guarded by the Dusk Sovereign boss.
- Advancements, a JSON config and the `/duskholm` command.

## Getting in

1. Craft a Dusk Shard: amethyst shard, glowstone dust and lapis lazuli, shapeless.
2. Craft a Star Altar: 4 Dusk Shards, 4 amethyst blocks and a lapis block.
3. Craft Constellation Pillars: an amethyst block over 2 quartz blocks gives 4.
4. In the Overworld, place the altar with a pillar 3 blocks away to its north, south, east and west, and right-click each pillar with a Dusk Shard.
5. At night, with open sky above the altar, stand on it. The destination is always checked for solid floor, free air and no fluids.
6. In Duskholm the arrival altar is permanent and always lets you return. Pillars discharge after each trip from the Overworld.

## Configuration

The file `config/duskholm.json` is created on first start. Missing keys are added without touching your changes. Run `/duskholm reload` to apply edits.

| Key | Default | Meaning |
| --- | --- | --- |
| portalTransitionTicks | 40 | Ticks to wait on the altar |
| portalLookupRadius | 16 | Radius to look for an existing altar |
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
```

Requires Gradle on JDK 25 and a Java 21 toolchain. Jars are produced in `fabric/build/libs` and `neoforge/build/libs`.

## License

MIT
