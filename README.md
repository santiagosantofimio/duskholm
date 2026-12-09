# Duskholm

Duskholm adds a new dimension to Minecraft: a twilight realm of floating islands above a low sea of mist, with its own biomes, blocks, creatures, ruins, a fortress and a boss.

Install it on both the client and the server. It needs no other mod besides the loader (Fabric API on Fabric).

## Features

- A new dimension, Duskholm, reached by charging a Star Altar with Dusk Shards under the night sky.
- Three biomes: Twilight Forest, Crystal Plain and Spectral Swamp.
- Duskwood trees, glow blooms, dusk stone and soil, crystal blocks.
- Duskite ore, ingots, a full set of tools and armor.
- Three creatures: Glimmerhen, Gloomhorn and the hostile Shade.
- Small ruins with loot and a fortress guarded by the Dusk Sovereign boss.
- Advancements, a JSON config and the `/duskholm` command.

## Getting in

1. Craft a Dusk Shard: quartz, glowstone dust and lapis lazuli, shapeless.
2. Craft a Star Altar and four Constellation Pillars.
3. Place the altar in the Overworld with a Constellation Pillar three blocks away to the north, south, east and west, and right-click each pillar with a Dusk Shard to charge it.
4. At night, under open sky, stand on the altar. The way back from Duskholm is always open.

## Configuration

The file `config/duskholm.json` is created on first start. Missing keys are added without touching your changes. Run `/duskholm reload` to apply edits.

| Key | Default | Meaning |
| --- | --- | --- |
| portalTransitionTicks | 40 | Ticks to wait inside the portal |
| portalLookupRadius | 16 | Radius to look for an existing portal |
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

Requires a JDK 17 toolchain; jars are downgraded to run on Java 8. Jars are produced in `fabric/build/libs` and `forge/build/libs`.

## License

MIT
