# Dev docs

The main armor hud is built from the [armorHudMixin](../src/client/java/com/armorhud/mixin/client/armorHudMixin.java). It calls the different functions in the [hud](../src/client/java/com/armorhud/hud/) section. The main y-axis adjustments are in the [armorPlacement](../src/client/java/com/armorhud/hud/armorPlacement.java), while the x-axis is in [armorRenderer](../src/client/java/com/armorhud/hud/armorRenderer.java).

## Armor accessors

The armor accessors are available in the [armor](../src/client/java/com/armorhud/armor/) package. You can add a custom `ArmorAccessor`, which chould be named `<type>ArmorAccessor`. Add it to the combined ArmorAccessor, add it to the `armorList`. You can load it in the [armorHud.java](../src/client/java/com/armorhud/armorHud.java) file with the `armorAccessor.addAccessor()` function.

## Stonecutter

This mod is built for multiple versions using [stonecutter](https://stonecutter.kikugie.dev/), when implementing a new version or feature, check if it is compatible with other versions and use the version scope wherever necessary. Releases are built for every minecraft version at once.

## Dev environment

I personally use [IntelliJ IDEA](https://www.jetbrains.com/idea/) as an IDE. Add the minecraft and stonecutter plugins and everything should work as expected. When committing to the repo, try to use the `scope: message` commit style wherever possible, falling back to [conventional commits](https://www.conventionalcommits.org/) when there isn't an option. I personally use the following scopes:

- `hud` for hud-related changes (the armor hud itself or adjacent hud-related changes)
- `config` for configuration-related changes (config file, screen)
- `sc` for stonecutter or backport-related changes.
- `ci` for integration/deployment changes
- `chore` for miscellaneous chores (bumping versions, fixing typos or imports)
- `deps` for dependency-related changes
