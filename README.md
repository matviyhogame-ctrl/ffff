# NY POGODY VISUALS

Client-side Minecraft Java mod and Windows launcher. Theme: premium dark UI with red accents and subtle Ну, погоди! easter eggs.

## Current target
- Minecraft Java 1.21.1
- Fabric Loader 0.16.5+
- Fabric API 0.110.0+1.21.1
- Java 21

## Working in-game modules
- **Fullbright** — raises client gamma while enabled and restores the previous value when disabled.
- **Custom Crosshair** — draws a compact red crosshair.
- **FPS Counter** — displays current FPS.
- **Coordinates** — displays player block coordinates.
- **Keystrokes** — live WASD indicator.
- **Zoom** — hold **C** to zoom; release to restore the previous FOV.

Open the ClickGUI with **Right Shift**. Module states are saved in `.minecraft/config/ny-pogody-visuals.properties`. The menu does not pause single-player.

## Build the mod
Install JDK 21 and Gradle 8.10.2, then run:
```bash
gradle :mod:build
```
The remapped jar is `mod/build/libs/ny-pogody-visuals-0.1.0.jar`.

## Build the Windows launcher
After building the mod:
```powershell
New-Item -ItemType Directory -Force launcher/resources
Copy-Item mod/build/libs/ny-pogody-visuals-0.1.0.jar launcher/resources/mod.jar
cd launcher
npm install
npm run dist
```
The launcher can install the bundled mod into `.minecraft/mods`, open that folder, and open the official Minecraft Launcher. Install Fabric Loader 1.21.1 and Fabric API separately, then select the Fabric profile.

## Automated Windows build
GitHub Actions workflow `.github/workflows/build.yml` builds the Fabric jar, packages it into the Electron launcher, and uploads the Windows installer and mod jar as workflow artifacts. Open the repository's **Actions** tab and download the artifact named `NY-POGODY-VISUALS-Windows` after the run completes.

## Honest scope
The listed modules above are implemented client-side features. This is not a cheat client: it does not include combat automation, server-side changes, or bypasses. The launcher does not perform Microsoft account authentication or install Fabric/API automatically.
