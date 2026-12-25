# NY POGODY VISUALS — BETA 0.1

Minecraft Java Edition client project. The custom ClickGUI is intended to appear **inside Minecraft**, not as a replacement for the vanilla main menu.

## Project structure
- `mod/` — Fabric client mod for Minecraft 1.21.1.
- `launcher/` — Electron desktop launcher shell.
- `gradle.properties`, `settings.gradle`, `build.gradle` — Gradle project configuration.

## Requirements
- Windows 10/11
- JDK 21
- Minecraft Java 1.21.1
- Fabric Loader 0.16.5+ and Fabric API

## Build the mod
From the repository root:

```bash
gradlew.bat :mod:build
```

The JAR should be generated in `mod/build/libs/`. Install Fabric API and copy the mod JAR into `%AppData%\\.minecraft\\mods`.

In game, press **Right Shift** to open the NY POGODY ClickGUI.

## Build the Windows launcher installer
```bash
cd launcher
npm install
npm run dist
```

The NSIS installer is generated in `launcher/dist/`. This build has not been run in this environment.

## Current beta limitations
- The ClickGUI is an in-game UI prototype. Module toggles currently change UI state only; their actual visual/game effects still need implementation.
- The Electron launcher is a shell, not a complete Minecraft launcher. It does not yet download game versions, perform Microsoft authentication, or launch Minecraft.
- No prebuilt EXE or mod JAR is included yet. Build them using the commands above.
- GitHub's **Code → Download ZIP** can download the complete source repository as a ZIP archive.
