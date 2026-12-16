# VenusFree — Minecraft 1.21.11

A clean Fabric client-mod starter based on the uploaded VenusFree JAR. The uploaded JAR is a bundled Minecraft 1.16.5 client, not a portable source project, so this repository is a new 1.21.11 base rather than a one-click conversion of the old binary.

## Included
- Fabric client entrypoint for Minecraft 1.21.11
- Right Shift opens the VenusFree menu
- Minimal dark/purple menu
- Example module toggles and categories
- GitHub Actions workflow that builds the mod and publishes the JAR as an artifact

The example toggles are UI placeholders; they do not yet implement the original client's features.

## Build on GitHub
1. Create a new empty GitHub repository.
2. Upload all files and folders from this project (keep `.github/workflows/build.yml`).
3. Open the **Actions** tab and run or wait for **Build VenusFree**.
4. Open the successful workflow run and download the **VenusFree-1.21.11** artifact.
5. The usable mod JAR is inside the downloaded artifact.

## Build locally
Use JDK 21 and Gradle 9.2.1, then run:

```bash
gradle build
```

The output is in `build/libs/`.

## Next porting steps
Original module logic, rendering, configuration, and dependencies must be ported individually from readable source or carefully reconstructed. Do not copy the old bundled Minecraft classes into this Fabric project.
