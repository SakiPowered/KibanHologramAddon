<div align="center">

# KibanHologramAddon

**An in-game hologram editor for [Kiban](https://docs.saki.gg).**

Create, edit, move and delete holograms on your Paper server through commands and an easy-to-use GUI.<br>
You'll never have to edit a config file again.

<br>

![Paper](https://img.shields.io/badge/Paper-1.21.11+-blue?style=flat-square)
![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square&logo=openjdk&logoColor=white)
![Requires Kiban](https://img.shields.io/badge/Requires-Kiban-purple?style=flat-square)
![License](https://img.shields.io/badge/License-MIT-green?style=flat-square)

</div>

---

## 🌟 Features

| | Feature | Description |
| :---: | --- | --- |
| 🖥️ | **In-game editor GUI** | Browse every hologram on the server and edit it from a menu |
| 📝 | **Text and item lines** | Add, remove, reorder and edit text lines, or show the item you're holding as a line |
| 🎨 | **Per-line styling** | Scale, rotation, offset, opacity, alignment, line width, shadow, see-through and item transforms |
| ⚙️ | **Hologram settings** | Billboard mode, background, line gap, view range and interact range |
| 🖱️ | **Clickable lines** | Run commands on click, with optional grow-on-hover and a custom hover scale |
| 📦 | **Move tool** | Grab a hologram and place it somewhere new |

## 📋 Requirements

- [Paper](https://papermc.io) **1.21.11+**
- **Java 21**
- [Kiban](https://docs.saki.gg/getting-started/installation), which must be installed on the server

## 📥 Installation

1. Download **Kiban** and **KibanHologramAddon** from one of the links below.
2. Put both `.jar` files in your server's `plugins/` folder.
3. Restart the server.
4. Run `/hologram editor` in-game to get started.

<div align="center">

<a href="#"><img src="https://img.shields.io/badge/Download-SpigotMC-ED8106?style=for-the-badge" alt="Download on SpigotMC"></a>
&nbsp;
<a href="#"><img src="https://img.shields.io/badge/Download-Modrinth-1BD96A?style=for-the-badge&logo=modrinth&logoColor=white" alt="Download on Modrinth"></a>

</div>

## 💬 Commands

> [!NOTE]
> Every command can also be run with `/holo` in place of `/hologram`.

| Command | Description | Permission |
| --- | --- | --- |
| `/hologram editor` | Opens the hologram editor GUI | `kiban.command.hologram.editor` |
| `/hologram create <id> <text>` | Creates a hologram at your location and opens its menu | `kiban.command.hologram.create` |
| `/hologram edit <id>` | Opens the edit menu for a hologram | `kiban.command.hologram.edit` |
| `/hologram list` | Lists all holograms | `kiban.command.hologram.list` |
| `/hologram addline <id> <text>` | Adds a text line to a hologram | `kiban.command.hologram.addline` |
| `/hologram additem <id>` | Adds the item in your main hand as a line | `kiban.command.hologram.additem` |
| `/hologram setline <id> <line> <text>` | Replaces the text of a line | `kiban.command.hologram.setline` |
| `/hologram removeline <id> <line>` | Removes a line from a hologram | `kiban.command.hologram.removeline` |
| `/hologram move <id>` | Gives you a move tool to move the hologram (alias: `movehere`) | `kiban.command.hologram.move` |
| `/hologram delete <id>` | Deletes a hologram (alias: `remove`) | `kiban.command.hologram.delete` |

## 📖 Documentation

> [!TIP]
> The full guide to Kiban holograms covers text formatting, line options and the API.

<div align="center">

<a href="https://docs.saki.gg/modules/entities/holograms"><img src="https://img.shields.io/badge/Read%20the%20Docs-docs.saki.gg-blue?style=for-the-badge&logo=gitbook&logoColor=white" alt="Read the Docs"></a>

</div>

## 🔨 Building from source

```bash
./gradlew build
```

The plugin jar will be in `build/libs/`.

---

<div align="center">

Licensed under the [MIT License](LICENSE) · Made by [SakiPowered](https://saki.gg)

</div>
