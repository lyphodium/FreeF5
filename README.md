<div align="center">

<img src="docs/title.png" width="520" alt="FreeF5" />

**Free 360° third-person camera for Minecraft**

[English](README.md) | [Русский](README.ru.md)

![Loaders](https://img.shields.io/badge/loaders-Fabric%20|%20Quilt%20|%20NeoForge%20|%20Forge-dbd0b4?style=flat-square)
![Minecraft](https://img.shields.io/badge/minecraft-1.20.1%20|%201.21.x%20|%2026.x-5b8731?style=flat-square)
![Client](https://img.shields.io/badge/side-client-4f9ec4?style=flat-square)
![License](https://img.shields.io/badge/license-All%20Rights%20Reserved-b06c1e?style=flat-square)

</div>

Rotate your camera freely around your character in third person without turning your body. Works on the client in singleplayer and multiplayer.

## Showcase

| Free Orbit | 8-Way Movement |
| :---: | :---: |
| ![Free Orbit](docs/orbit.gif) | ![8-Way Movement](docs/movement.gif) |

| Running + Orbit | Mounts |
| :---: | :---: |
| ![Running + Orbit](docs/running.gif) | ![Mounts](docs/mount.gif) |

### Settings

<p align="center">
  <img src="docs/settings.png" width="640" alt="FreeF5 settings" />
</p>

## Features

- 360° orbit camera in third-person view (`F5`)
- 8-directional movement relative to the camera
- Skip front third-person view by default (can be re-enabled in settings)
- Aim at the crosshair when breaking, placing, attacking, or using items
- Mount and vehicle support (horses, camels, happy ghasts on `1.21.11`/`26.x`, pigs, striders, boats, minecarts)
- Optional swimming and elytra support (off by default)
- In-game settings via optional **YetAnotherConfigLib (YACL)** with live previews (plus **Mod Menu** on Fabric/Quilt)
- English and Russian translations

## Downloads

| Minecraft | Fabric / Quilt | NeoForge | Forge | Java |
| --- | --- | --- | --- | :---: |
| `26.4`, `26.4.1` | `freef5-1.2.0+fabric-26.4.jar` *(Fabric)* | `freef5-1.2.0+neoforge-26.4.jar` | - | 25 |
| `26.3` | `freef5-1.2.0+fabric-26.3.jar` | `freef5-1.2.0+neoforge-26.3.jar` | - | 25 |
| `26.2` | `freef5-1.2.0+fabric-26.2.jar` | `freef5-1.2.0+neoforge-26.2.jar` | - | 25 |
| `26.1` to `26.1.2` | `freef5-1.2.0+fabric-26.1.jar` | `freef5-1.2.0+neoforge-26.1.jar` | - | 25 |
| `1.21.11` | `freef5-1.2.0+fabric-1.21.11.jar` | `freef5-1.2.0+neoforge-1.21.11.jar` | - | 21 |
| `1.21.4` | `freef5-1.2.0+fabric-1.21.4.jar` | `freef5-1.2.0+neoforge-1.21.4.jar` | - | 21 |
| `1.21.1` | `freef5-1.2.0+fabric-1.21.1.jar` | `freef5-1.2.0+neoforge-1.21.1.jar` | - | 21 |
| `1.20.1` | `freef5-1.2.0+fabric-1.20.1.jar` | `freef5-1.2.0+forge-1.20.1.jar` *(legacy)* | `freef5-1.2.0+forge-1.20.1.jar` | 17 |

Get the matching JAR from **Releases**. No required dependencies.

- Quilt Loader `0.30.2+` loads the Fabric builds directly (`1.20.1` to `26.3`).
- `1.20.1` Forge JAR also supports legacy NeoForge `1.20.1`.

## Settings

Open **Mod Menu -> FreeF5** (Fabric/Quilt) or **Mods -> FreeF5 -> Config** (NeoForge/Forge) with YACL installed, or edit `config/freef5.json`:

| Option | Default | Description |
| --- | :---: | --- |
| `enabled` | `true` | Free third-person camera |
| `skipFrontView` | `true` | Skip front view on `F5` |
| `freeFrontView` | `false` | Free camera in front view |
| `aimOnInteract` | `true` | Turn toward crosshair on click |
| `supportVehicles` | `true` | Free camera on mounts and vehicles |
| `supportSwimming` | `false` | Free camera in water and while swimming |
| `supportElytra` | `false` | Free camera while gliding with elytra |

Optional keybinds (unbound by default): **Toggle Free Camera**, **Snap Camera to Player**.

## License

All Rights Reserved (Source-Available), see [LICENSE](LICENSE). Copyright (c) 2026 Ambar-Bochka Team.
