# What the fuck is this biome?

A tiny Fabric mod for Minecraft Java 26.3 that answers the question with `/whatthefuckisthisbiome`.

## Command

Run `/whatthefuckisthisbiome` to display the biome at your current position. The reply includes the biome's registry ID and a human-readable name. It works server-side and is available to players with permission level 0.

## Build

Requires JDK 21+ and Gradle (the wrapper is included).

```sh
./gradlew build
```

The mod jar is written to `build/libs/`.

## Compatibility

Targets Minecraft Java 26.3, Fabric Loader, and Fabric API. Dependency versions are centralized in `gradle.properties`; verify them against the Fabric Maven metadata if you update Minecraft.

## License

MIT
