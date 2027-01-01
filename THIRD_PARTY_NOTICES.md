# Third-party notices

Cofine is a modified fork of NightX-Client and includes code from CrossSine.
Both upstream projects are licensed under the GNU General Public License v3.0.

## NightX-Client

- Source: https://github.com/Aspw-w/NightX-Client
- Revision used: `1c771444a9120d8c06fe7d88a3f5849402849bb4` (2026-07-13)
- License: GNU GPL v3.0
- Used in: the whole project base — client bootstrap, module system,
  Smooth / DropDown / Tab ClickGUI, fonts, render utilities, commands,
  configuration and the `Sprint` and `ESP` modules used by Cofine.
- Changes made for Cofine: client name, folder, chat prefix, version and
  mod metadata renamed to Cofine; all NightX modules except `Sprint`, `ESP`
  and the menu module `Gui` removed, along with their commands, mixins and
  helper code; `BedESP` and its `RenderUtils` helper added. The Java package
  `net.aspw.client` is intentionally unchanged.

## CrossSine

- Source: https://github.com/shxp3/CrossSine
- Revision used: `fe498129e7221b39c812dda95ee98218da2c23ee` (2026-10-24)
- License: GNU GPL v3.0
- Used in:
  - `src/main/java/net/aspw/client/features/module/impl/visual/BedESP.kt`
    — port of `net.ccbluex.liquidbounce.features.module.modules.visual.BedESP`.
  - `src/main/java/net/aspw/client/utils/render/RenderUtils.java`
    — overload `drawBlockBox(BlockPos, BlockPos, Color, boolean)` ported from
    CrossSine's `RenderUtils`.

## License

The full text of the GNU General Public License v3.0 is in `LICENSE`.
