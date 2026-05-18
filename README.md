# studio-legacy

A standalone fork of the now-removed **Maestro Studio** (server + web) from
[mobile-dev-inc/Maestro](https://github.com/mobile-dev-inc/Maestro).

## Status

This is not an official project.

This repo is a *demonstration* of how someone could resurrect Maestro Studio
as a standalone project if they wanted to. It was scaffolded quickly with Claude Code as a starting point. **It is not
maintained.** Fork it if fancy.

## How it works

The Studio source (`server/` and `web/`) was recovered from Maestro at
commit `ca392f7e^` — i.e. the last commit where it still existed.

Maestro itself is pulled in as a **git submodule** at `Maestro/`, and the
Gradle build is wired as a **composite build** (`includeBuild("Maestro")`).
The server's `dev.mobile:maestro-orchestra` / `maestro-client` / `maestro-utils`
dependencies are substituted by Gradle with the submodule's local project
outputs. The submodule tracks Maestro's `main` HEAD.

## Build & run

```sh
git clone --recurse-submodules <this repo>
cd studio-legacy

# Start a device first (Android emulator, iOS simulator, or `chromium`).
# Then:
./gradlew :server:run                                    # port 9999, auto-pick
./gradlew :server:run --args="9988"                      # custom port
./gradlew :server:run --args="9988 emulator-5554"        # custom port + device id
```

The Gradle build triggers `npm install` and the web production build
automatically. Re-run the same command to pick up server or web edits.

Device selection mirrors the old `maestro studio` CLI command: it
delegates to `MaestroSessionManager` from `:maestro-cli`, so any device
visible to `maestro test` should work here too.

> The original `npm start` dev-server entry from `react-scripts` is
> broken in this codebase (it uses removed `webpack-dev-server@4` hooks),
> so there's no hot-reload workflow out of the box. Fixing it is left as
> an exercise for the fork.

## What changed vs. the source we extracted

### New files (no equivalent upstream)

| Path | Reason                                                                                                                                                                                                            |
| --- |-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `settings.gradle.kts` | Standalone root build with `includeBuild("Maestro")` and dependency substitutions for `dev.mobile:maestro-{orchestra,client,utils,cli}`. The version catalog is sourced from `Maestro/gradle/libs.versions.toml`. |
| `server/src/main/java/maestro/studio/Server.kt` | New `main()` entry point to reproduce essential bits of the old `StudioCommand`.                                                                                                                                  |

Other changes are boring project things, like root `build.gradle.kts`, `.gitignore`, retaining the `LICENSE`, etc. 

### Modifications

| Path | Reason                                                                                                                                                                                                            |
| --- |-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `server/build.gradle` | - Removed `maven-publish` and associated bits <br> - Rewired dependencies, inc external coordinates `dev.mobile:maestro-orchestra:0` etc. The version `0` is a placeholder for Gradle's composite-build. <br> - a new dependency on `dev.mobile:maestro-cli:0` so that `Server.kt` can use `MaestroSessionManager`.

## License

Apache 2.0, inherited from Maestro. See [`LICENSE`](LICENSE).
