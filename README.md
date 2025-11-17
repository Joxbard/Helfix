# Cobblemon Fabric Addon Template (MC 1.21.1 / Cobblemon 1.6.1)

Fabric starter mod preloaded with Cobblemon 1.6.1 dependencies. Use this when Codex needs to build add-ons against Cobblemon APIs.

## Highlights
- `PGPlugin` registers a `/playergames` command and verifies the Cobblemon mod is present
- `gradle.properties` pins Minecraft 1.21.1 + Cobblemon 1.6.1 coordinates
- Already configured for server-side generation (DedicatedServerModInitializer)

## Build
```bash
./gradlew build
```
