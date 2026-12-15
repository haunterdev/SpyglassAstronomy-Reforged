# Spyglass Astronomy Reforged

Draw your own constellations on a new night sky. Each world gets a generated sky of stars and a solar system
of planets and comets on real orbits, the same for every player on that world. Through a spyglass you draw
and name constellations, name stars and planets, and share them in chat.

Spyglass Astronomy Reforged is a 1.20.1 port of [Spyglass Astronomy](https://modrinth.com/mod/spyglass-astronomy)
by Nettakrim.

This is a client side mod.

## How to use it

- Look through a spyglass at night. The Cycle Spyglass Mode key (middle click by default) cycles three modes
  while zoomed in: plain, constellation (amethyst) and star (emerald). The scroll wheel zooms.
- Constellation mode: hold attack (left click) and drag between stars to draw lines, or click a constellation
  to select it.
- Star mode: click a star, planet or comet to select it.
- `/sga:name <name>` names what is selected. `/sga:info` prints facts about it, and `/sga:info <x>` about any
  named object.
- `/sga:share` gives a chat code for the selected object. Another player with the mod clicks it to add the
  constellation or name on their side.
- `/sga:hide` hides everything, or one kind with `/sga:hide constellations`, `stars`, `planets`,
  `vanillastars` or `daytime`.
- `/sga:admin` holds the world settings: star count, star and planet seeds, year length, and saving or
  discarding changes.

All commands show as suggestions after typing `/sga:`.

## Compatibility

- Sky data, commands and share codes are the same as Spyglass Astronomy's, so a Forge player and a Fabric
  player on the same world see the same sky and can share with each other.
- Works with Spyglass Improvements.

## Requirements

- Minecraft 1.20.1
- Forge 47.4.10 or newer

## Building

```
./gradlew build
```

The jar lands in `build/libs/` (`spyglass_astronomy_reforged-<version>.jar`; the `-slim` jar beside it is
not the release).

## License

LGPL-3.0, the license of Spyglass Astronomy by Nettakrim
([source](https://github.com/Nettakrim/Spyglass-Astronomy)). See [LICENSE](LICENSE).

## Changes from the original

Compared with Spyglass Astronomy 1.0.15 for Minecraft 1.20.1:

- Runs on Forge, with no Fabric API needed.
- The spyglass mode switch is its own key binding, Cycle Spyglass Mode under Spyglass Astronomy Reforged in
  Controls; the original reads the pick block key.
