# Duskholm

Duskholm adds a new dimension to Minecraft: a twilight realm of floating islands above a low sea of mist, with its own biomes, blocks, creatures, ruins, a fortress and a boss.

Install it on both the client and the server. It needs no other mod besides the loader (Fabric API on Fabric).

## Features

- A new dimension, Duskholm, reached through a portal built from Portal Frame blocks and lit with a Dusk Shard.
- Three biomes: Twilight Forest, Crystal Plain and Spectral Swamp.
- Duskwood trees, glow blooms, dusk stone and soil, crystal blocks.
- Duskite ore, ingots, a full set of tools and armor.
- Three creatures: Glimmerhen, Gloomhorn and the hostile Shade.
- Small ruins with loot and a fortress guarded by the Dusk Sovereign boss.
- Advancements, a JSON config and the `/duskholm` command.

## Getting in

1. Craft Portal Frames: 8 polished blackstone around 1 quartz gives 4.
2. Craft a Dusk Shard: quartz, glowstone dust and lapis lazuli, shapeless.
3. Build a closed rectangle of Portal Frame blocks, at least 2 wide and 3 tall inside, and use the Dusk Shard on the frame.
4. Step into the portal. The destination is always checked for solid floor, free air and no fluids.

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
