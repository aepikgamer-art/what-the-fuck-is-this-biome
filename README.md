# What the fuck is this biome?

A small Fabric mod for Minecraft Java 26.3 that answers the question with `/whatthefuckisthisbiome`.

## Command

Run `/whatthefuckisthisbiome` to display the biome at your current block position. The reply shows its namespaced registry ID, such as `minecraft:plains` or `minecraft:cherry_grove`.

The command is registered on the logical server and can be used by any player. It works in single-player and multiplayer when the mod is installed on the server.

## Build

Requires JDK 25 and Gradle 9.6 or newer. From the project directory run:

```sh
gradle build
```

The mod jar is written to `build/libs/`.

## Compatibility

Targets Minecraft Java 26.3 with Fabric Loader 0.20.1 and Fabric API 0.167.0+26.3. Minecraft 26.x uses Mojang's unobfuscated names, so this project intentionally does not configure Yarn mappings.

## License

MIT
