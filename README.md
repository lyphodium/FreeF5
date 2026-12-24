<div align="center">

<img src="docs/title.png" width="560" alt="FreeF5" />

<br />

<img src="src/main/resources/assets/freef5/icon.png" width="96" height="96" alt="FreeF5 icon" />

# FreeF5

**Free 360° third-person camera for Minecraft Fabric**

[English](README.md) | [Русский](README.ru.md)

![Loader](https://img.shields.io/badge/loader-Fabric-dbd0b4?style=flat-square)
![Minecraft](https://img.shields.io/badge/minecraft-1.20.1%20|%201.21.x%20|%2026.x-5b8731?style=flat-square)
![Side](https://img.shields.io/badge/side-client-4f9ec4?style=flat-square)
![Dependencies](https://img.shields.io/badge/dependencies-none-e8a236?style=flat-square)
![License](https://img.shields.io/badge/license-All%20Rights%20Reserved-b06c1e?style=flat-square)

</div>

FreeF5 lets you spin your third-person camera around your character without turning your body. It runs strictly on the client, adds no bloat, and behaves cleanly in both singleplayer and multiplayer.

By **Ambar-Bochka Team** ([`lyphodium`](https://github.com/lyphodium)).

## Showcase

| 360° Free Orbit | 8-Way Movement (Fixed Camera) |
| :---: | :---: |
| ![360° Orbit](docs/orbit.gif) | ![8-Way Movement](docs/movement.gif) |

| Running + Free Orbit | Riding Mounts |
| :---: | :---: |
| ![Running with Free Orbit](docs/running.gif) | ![Riding Mounts](docs/mount.gif) |

### Settings (Mod Menu + YACL)

<p align="center">
  <img src="docs/settings.png" width="640" alt="FreeF5 settings screen" />
</p>

## Features

- **360° free orbit** in rear third-person view (`F5`)
- **8-directional walking** relative to the camera with smooth body rotation
- **Front view skipped by default** (`F5` goes straight between first person and rear third person; turn it back on in settings if you want)
- **Clean F5 transitions** with no single-frame reverse flash or snap
- **Direct crosshair aiming** for mining, placing blocks, attacking, eating, bows, shields, and item use, with live target preview
- **Mounts and vehicles** supported out of the box (horses, camels, happy ghasts on `1.21.11`/`26.x`, pigs, striders, boats, minecarts)
- **Swimming and elytra** have separate toggles and stay **off by default**, keeping water and flight completely vanilla with zero jitter unless enabled
- **Multiplayer safe**: client-side only, zero custom packets, zero telemetry, respects boat yaw limits
- **No required dependencies** beyond Fabric Loader; install optional **Mod Menu** + **YetAnotherConfigLib (YACL)** for the in-game settings screen (with clickable author link to GitHub right in Mod Menu)
- **English and Russian** included

## Supported Versions

| Minecraft | File | Java |
| --- | --- | :---: |
| `26.4`, `26.4.1` | `freef5-1.1.0+mc26.4.jar` | 25 |
| `26.3` | `freef5-1.1.0+mc26.3.jar` | 25 |
| `26.2` | `freef5-1.1.0+mc26.2.jar` | 25 |
| `26.1` to `26.1.2` | `freef5-1.1.0+mc26.1.jar` | 25 |
| `1.21.11` | `freef5-1.1.0+mc1.21.11.jar` | 21 |
| `1.21.4` | `freef5-1.1.0+mc1.21.4.jar` | 21 |
| `1.21.1` | `freef5-1.1.0+mc1.21.1.jar` | 21 |
| `1.20.1` | `freef5-1.1.0+mc1.20.1.jar` | 17 |

Download the matching jar from **Releases**.

## Configuration

Open **Mod Menu -> FreeF5 -> Configure** (requires YACL), or edit `config/freef5.json`:

| Option | Default | What it does |
| --- | :---: | --- |
| `enabled` | `true` | Turns the free third-person camera on or off |
| `skipFrontView` | `true` | Skips front third-person view when pressing `F5` |
| `freeFrontView` | `false` | Enables free rotation in front view (available when `skipFrontView` is off) |
| `aimOnInteract` | `true` | Turns toward the crosshair when mining, placing, attacking, or using items |
| `supportVehicles` | `true` | Enables free camera on mounts, boats, and minecarts |
| `supportSwimming` | `false` | Enables free camera in water and while swimming |
| `supportElytra` | `false` | Enables free camera while gliding with elytra |

Optional keybinds under **Controls -> Key Binds -> FreeF5** (unbound by default):
- **Toggle Free Camera**
- **Snap Camera to Player**

## Build from Source

Requires Java 25 (and Java 21 toolchain for `1.20.1` to `1.21.11`).

```powershell
.\gradlew.bat build
```

## License

**All Rights Reserved (Source-Available)**, see [LICENSE](LICENSE).

Copyright (c) 2026 **Ambar-Bochka Team** (`lyphodium`).
You may read the code, build locally for personal use, and include the unmodified official release jar in free non-monetized modpacks with credit and a link back. Forks, reuploads, ports, and commercial use require written permission.
