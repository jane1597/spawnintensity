# Spawn Intensity (Forge 1.20.1)

Port of the Bedrock "Spawn Intensity" add-on.

## Build the jar without a PC (GitHub)
1. Create a new GitHub repository and upload everything in this folder (keep the `.github` folder).
2. Open the repo's **Actions** tab -> "Build mod" runs automatically (or press **Run workflow**).
3. When it finishes, open the run and download the **spawnintensity-jar** artifact. Unzip it; put the `.jar` in your `mods` folder (Forge 1.20.1, 47.x).

## Build locally
Install JDK 17 and Gradle 8.1.x, then run `gradle build`. The jar is in `build/libs/`.

## Use
Easiest: edit **`config/spawnintensity-common.toml`** (created the first time you launch with the mod). Changes apply while the game is running, no restart needed. You can also use commands as an operator (cheats on); they write to the same file:

- `/spawnintensity mobs <1-100>` natural spawn multiplier
- `/spawnintensity filter <all|hostile|animals>`
- `/spawnintensity growth <1-100>` growth speed (sets randomTickSpeed)
- `/spawnintensity loot <1-100>` mob loot
- `/spawnintensity blocks <1-100>` block drops
- `/spawnintensity chests <1-100>` loot chest contents
- `/spawnintensity despawn <5-300>` seconds before dropped items vanish
- `/spawnintensity mobcap <100-1000>` safety cap
- `/spawnintensity apocalypse <true|false>`
- `/spawnintensity status`

You also get a clock named **Spawn Sit**; right-click it to see the current settings.
The config file applies to every world.

## Modded mobs (v1.1.0)
Hostile means anything that is a vanilla monster, implements `Enemy`, or uses the MONSTER category, so modded enemies are included. Mobs that a mod puts into the world without the normal spawn event are caught when they join the world (`multiplyUntracked = true`). If a modded enemy is still missed, add its id to `extraHostile` in the config (e.g. `"somemod:thing"` or `"somemod:*"`). `spawnBlacklist` and `extraHostile` are comma-separated text now.

## Lag control (v1.2.0)
If the game lagged when the mod was installed, these settings (in `config/spawnintensity-common.toml`) keep it smooth:

- `maxExtraSpawnsPerTick` (default 3): extra mobs are created a few at a time instead of all at once.
- `scanIntervalSeconds` (default 5): how often the mod counts mobs and cleans up items (used to be every second).
- `pauseAboveMspt` (default 40): when the server tick takes longer than this many milliseconds, no extra mobs are made and the waiting ones are dropped.
- `mobCap`: lower it (e.g. 150) on weaker PCs. High spawn multipliers (x20 and above) will still be heavy with many modded mobs.
- The mod no longer re-reads its text lists (`spawnTypes`, `extraHostile`, `spawnBlacklist`) for every mob.

## Torch-safe bases (v1.2.1)
`respectLight` (default true) and `maxBlockLight` (default 7): extra clones and apocalypse zombies are not created where block light (torches, lanterns) is above the limit, so a lit base stays safe.

## Apocalypse and modded enemies (v1.2.2)
Apocalypse mode now only removes and blocks VANILLA hostile mobs. Modded enemies (for example TACZ enemies) are left alone. Set `apocalypseAffectsModded = true` in the config to get the old behavior.

## Apocalypse zombie spawner off by default (v1.2.3)
Apocalypse mode no longer spawns its own zombie waves (`apocalypseZombieSpawner = false`), so another zombie mod can do that. Set it to true to get the old waves back.

## Zombie variants (v1.2.4)
In apocalypse mode every zombie kind is left alone: husks, drowned, zombie villagers, zombified piglins, and any mob whose id contains zombie, husk, drowned, ghoul, infected or walker. Add more in `apocalypseExtraZombies` (e.g. `mymod:runner,mymod:*`).

## Only plain zombies (v1.2.5)
In apocalypse mode (`apocalypseOnlyPlainZombies = true`, default) vanilla zombie variants (husk, drowned, zombie villager, zombified piglin) do not spawn and zombies cannot turn into drowned. Modded zombies are left alone. Set it to false to allow variants.
