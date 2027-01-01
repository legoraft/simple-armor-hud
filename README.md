<p align="center">
    <img src="https://user-images.githubusercontent.com/50689727/130094678-7640882a-e9dc-4c09-837c-e9eb1c99b0cd.png" alt="Simple armor hud logo" width="72px" height="72px"/>
</p>
    
<h1 align="center">Simple armor hud</h1>

<p align="center">
    <a href="https://github.com/legoraft/simple-armor-hud/releases/latest"><img src="https://img.shields.io/github/v/release/legoraft/simple-armor-hud?color=yellow" alt="Release"/></a>
    <a href="https://modrinth.com/project/tJflAtvJ"><img src="https://img.shields.io/modrinth/dt/tJflAtvJ" alt="Modrinth downloads"/></a>
    <a href="https://github.com/legoraft/simple-armor-hud/releases/"><img src="https://img.shields.io/github/downloads/legoraft/simple-armor-hud/total" alt="Github downloads"/></a>
    <a href="https://discord.gg/rbczmnbwKR"><img src="https://img.shields.io/discord/1501892493715701820?style=flat&label=discord&color=5865F2&link=https%3A%2F%2Fdiscord.gg%2FrbczmnbwKR" alt="Discord invite"/></a>
</p>

## Information
A simple armor hud that adds your armor to the hud where you'd like it to be. It moves armor depending on your situation (underwater, in creative, on a mount) and has compatibility options for other mods. Everything is configurable through modmenu or a config file and a keybind toggle is available in the controls menu.

### Features
<img src="https://cdn.modrinth.com/data/tJflAtvJ/images/e9e59b541926f4ef4ab4081a2d5fb39ed7926711.png"  alt="armor hud in third person" width="640"/> <br>
_Shows armor you're currently wearing_

<img src="https://cdn.modrinth.com/data/tJflAtvJ/images/98b174ef60420883b8b20b54b196f2a232a20bef.png" alt="armor hud positions" width="640"/> <br>
_Different armor positions_

<img src="https://cdn.modrinth.com/data/tJflAtvJ/images/dcc817d1be3765a8af5ef581bff1abe909c77e47.png" alt="armor hud underwater" width="640"/> <br>
<img src="https://cdn.modrinth.com/data/tJflAtvJ/images/f2924134da77a7eab4454c79fc21acfb4340703c.png" alt="armor hud on horse" width="640"/> <br>
_Dynamic armor movement_

### Contribute
If you have any bug reports or a suggestion for the mod leave them [here](https://github.com/LegoRaft/simple-armor-hud/issues). If you have any coding experience and want to help out with development, fork the repository and open a [pull request](https://github.com/legoraft/simple-armor-hud/pulls). If you have any questions about the code or just want to talk, you can also join the [discord](https://discord.gg/rbczmnbwKR).

### Translations
This mod currently supports the following languages:
- English
- Dutch
- German
- Vietnamese
- Traditional Chinese
- Turkish

If you see any missing languages or ar familiar translating, feel free to open a [pull request](https://github.com/legoraft/simple-armor-hud/pulls) and add your translation in a new [lang file](./src/main/resources/assets/simple-armor-hud/lang). The [`en_us.json`](./src/main/resources/assets/simple-armor-hud/lang/en_us.json) file is the source of truth for translation keys, so reference that one.

### Dependencies
Simple armor hud requires the [Fabric API](https://modrinth.com/mod/fabric-api)

### Installation
Releases for the mod are found on [Modrinth](https://modrinth.com/mod/simple-armor-hud), [Curseforge](https://www.curseforge.com/minecraft/mc-mods/simple-armor-hud) and [Releases](https://github.com/LegoRaft/simple-armor-hud/releases). After downloading, you can put the `.jar` file in your `mods` folder. If you don't have fabric installed, take a look at this [installation tutorial](https://fabricmc.net/wiki/install) _Note: Simple armor hud **requires** the Fabric API_

### Build
To build from source, follow these steps:
1. Open a terminal and clone the repository using `git clone https://github.com/legoraft/simple-armor-hud`.
2. Go into this directory using `cd <location of cloned repo>`.
3. Run `./gradlew build` on linux or macos or `gradlew build` on windows.
4. Get the mod file from the `/build/libs` folder.
