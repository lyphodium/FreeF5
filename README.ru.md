<div align="center">

<img src="docs/title.png" width="520" alt="FreeF5" />

**Свободная камера от 3-го лица для Minecraft Fabric**

[English](README.md) | [Русский](README.ru.md)

![Fabric](https://img.shields.io/badge/loader-Fabric-dbd0b4?style=flat-square)
![Minecraft](https://img.shields.io/badge/minecraft-1.20.1%20|%201.21.x%20|%2026.x-5b8731?style=flat-square)
![Client](https://img.shields.io/badge/side-client-4f9ec4?style=flat-square)
![License](https://img.shields.io/badge/license-All%20Rights%20Reserved-b06c1e?style=flat-square)

</div>

Свободно вращайте камеру вокруг персонажа от третьего лица, не поворачивая тело. Работает на клиенте в одиночной игре и на серверах.

## Демонстрация

| Обзор на 360° | Движение в 8 сторон |
| :---: | :---: |
| ![Обзор на 360°](docs/orbit.gif) | ![Движение в 8 сторон](docs/movement.gif) |

| Бег + обзор | Маунты |
| :---: | :---: |
| ![Бег + обзор](docs/running.gif) | ![Маунты](docs/mount.gif) |

### Настройки

<p align="center">
  <img src="docs/settings.ru.png" width="640" alt="Настройки FreeF5" />
</p>

## Возможности

- Обзор на 360° от третьего лица (`F5`)
- Ходьба в 8 направлений относительно камеры
- Пропуск вида спереди по умолчанию (можно вернуть в настройках)
- Наведение на прицел при копании, стройке, ударах и использовании предметов
- Транспорт и маунты (лошади, верблюды, счастливые гасты на `1.21.11`/`26.x`, свиньи, страйдеры, лодки, вагонетки)
- Плавание и элитры отдельными переключателями (выключены по умолчанию)
- Настройки через опциональные **Mod Menu** + **YetAnotherConfigLib (YACL)** с анимированным превью каждой опции
- Русский и английский языки

## Скачать

| Minecraft | Файл | Java |
| --- | --- | :---: |
| `26.4`, `26.4.1` | `freef5-1.1.1+mc26.4.jar` | 25 |
| `26.3` | `freef5-1.1.1+mc26.3.jar` | 25 |
| `26.2` | `freef5-1.1.1+mc26.2.jar` | 25 |
| `26.1` .. `26.1.2` | `freef5-1.1.1+mc26.1.jar` | 25 |
| `1.21.11` | `freef5-1.1.1+mc1.21.11.jar` | 21 |
| `1.21.4` | `freef5-1.1.1+mc1.21.4.jar` | 21 |
| `1.21.1` | `freef5-1.1.1+mc1.21.1.jar` | 21 |
| `1.20.1` | `freef5-1.1.1+mc1.20.1.jar` | 17 |

Нужный JAR лежит во вкладке **Releases**. Обязательных зависимостей кроме Fabric Loader нет.

## Настройки

Открываются в **Mod Menu -> FreeF5 -> Configure** либо в файле `config/freef5.json`:

| Параметр | По умолчанию | Описание |
| --- | :---: | --- |
| `enabled` | `true` | Свободная камера |
| `skipFrontView` | `true` | Пропуск вида спереди при `F5` |
| `freeFrontView` | `false` | Свободная камера в виде спереди |
| `aimOnInteract` | `true` | Поворот к прицелу при клике |
| `supportVehicles` | `true` | Транспорт и маунты |
| `supportSwimming` | `false` | Вода и плавание |
| `supportElytra` | `false` | Полёт на элитрах |

Дополнительные клавиши (по умолчанию не назначены): **Вкл/выкл свободную камеру**, **Выровнять камеру по игроку**.

## Лицензия

All Rights Reserved (Source-Available), см. [LICENSE](LICENSE). (c) 2026 Ambar-Bochka Team.
