package com.spawnintensity;

import net.minecraftforge.common.ForgeConfigSpec;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Settings, saved in config/spawnintensity-common.toml. */
public final class Config {
    public enum SpawnFilter { ALL, HOSTILE, ANIMALS }

    private static final ForgeConfigSpec.Builder B = new ForgeConfigSpec.Builder();

    public static final ForgeConfigSpec.IntValue SPAWN_MULT =
            B.comment("Natural mob spawn multiplier (1 = normal)").defineInRange("spawnMultiplier", 1, 1, 100);
    public static final ForgeConfigSpec.EnumValue<SpawnFilter> FILTER =
            B.comment("Which mobs the spawn multiplier affects").defineEnum("spawnFilter", SpawnFilter.ALL);
    public static final ForgeConfigSpec.IntValue MOB_CAP =
            B.comment("Safety cap: no extra spawns once this many mobs exist").defineInRange("mobCap", 400, 100, 1000);
    public static final ForgeConfigSpec.IntValue GROWTH =
            B.comment("Growth speed (sets randomTickSpeed). 1 = vanilla").defineInRange("growthSpeed", 1, 1, 100);
    public static final ForgeConfigSpec.IntValue LOOT_MULT =
            B.comment("Mob loot drop multiplier").defineInRange("lootMultiplier", 1, 1, 100);
    public static final ForgeConfigSpec.IntValue BLOCK_MULT =
            B.comment("Block drop multiplier").defineInRange("blockMultiplier", 1, 1, 100);
    public static final ForgeConfigSpec.IntValue CHEST_MULT =
            B.comment("Chest loot multiplier (new loot chests)").defineInRange("chestMultiplier", 1, 1, 100);
    public static final ForgeConfigSpec.IntValue DESPAWN_SECONDS =
            B.comment("Dropped items despawn after this many seconds (300 = vanilla)").defineInRange("itemDespawnSeconds", 300, 5, 300);
    public static final ForgeConfigSpec.IntValue BREED_COOLDOWN =
            B.comment("Seconds before animals can breed again after breeding (300 = vanilla, 0 = no cooldown)")
                    .defineInRange("breedingCooldownSeconds", 300, 0, 300);
    public static final ForgeConfigSpec.IntValue BABY_GROWTH =
            B.comment("Seconds for a baby animal to grow up (1200 = vanilla, 10 = very fast)")
                    .defineInRange("babyGrowthSeconds", 1200, 10, 1200);
    public static final ForgeConfigSpec.BooleanValue APOCALYPSE =
            B.comment("Apocalypse mode: only zombies, they spawn by day, new zombie loot").define("apocalypse", false);

    public static final ForgeConfigSpec.ConfigValue<String> SPAWN_TYPES =
            B.comment("Spawn types that get multiplied (comma separated): NATURAL, CHUNK_GENERATION, STRUCTURE, SPAWNER, EVENT, PATROL, ...")
                    .define("spawnTypes", "NATURAL,CHUNK_GENERATION,STRUCTURE");
    public static final ForgeConfigSpec.BooleanValue MULTIPLY_UNTRACKED =
            B.comment("Some modded mobs are put into the world WITHOUT the normal spawn event.",
                            "true = multiply those too (this makes modded enemies work). Babies and riders are skipped.")
                    .define("multiplyUntracked", true);
    public static final ForgeConfigSpec.ConfigValue<String> EXTRA_HOSTILE =
            B.comment("Extra mobs to treat as HOSTILE (comma separated), e.g. \"somemod:thing\" or \"somemod:*\"")
                    .define("extraHostile", "");
    public static final ForgeConfigSpec.ConfigValue<String> SPAWN_BLACKLIST =
            B.comment("Mobs that are never duplicated or removed (comma separated), e.g. \"somemod:big_boss\" or \"somemod:*\"")
                    .define("spawnBlacklist", "");

    public static final ForgeConfigSpec.IntValue SPAWNS_PER_TICK =
            B.comment("Lag control: at most this many extra mobs are created per server tick (the rest wait in a queue)")
                    .defineInRange("maxExtraSpawnsPerTick", 3, 1, 30);
    public static final ForgeConfigSpec.IntValue SCAN_SECONDS =
            B.comment("Lag control: how often (seconds) the mod counts mobs and cleans up items. Higher = less lag")
                    .defineInRange("scanIntervalSeconds", 5, 1, 30);
    public static final ForgeConfigSpec.IntValue PAUSE_MSPT =
            B.comment("Lag control: when the server tick takes longer than this many milliseconds (50 = the game is already at its",
                            "limit) the mod stops making extra mobs and throws away the waiting ones. 0 = never pause")
                    .defineInRange("pauseAboveMspt", 40, 0, 200);

    public static final ForgeConfigSpec.BooleanValue RESPECT_LIGHT =
            B.comment("Extra and apocalypse zombies/monsters do NOT appear where torches or other light sources light the ground",
                            "(so your lit base stays safe). false = they can appear anywhere, like before")
                    .define("respectLight", true);
    public static final ForgeConfigSpec.IntValue MAX_BLOCK_LIGHT =
            B.comment("Block light level (0-15) above which extra monsters may not appear. A torch gives 14 at the torch and",
                            "drops by 1 per block. 7 = same as vanilla monsters").defineInRange("maxBlockLight", 7, 0, 15);

    public static final ForgeConfigSpec.BooleanValue APOC_MODDED =
            B.comment("Apocalypse mode also removes MODDED hostile mobs (like TACZ enemies).",
                            "false (default) = only vanilla monsters are removed, modded enemies are left alone")
                    .define("apocalypseAffectsModded", false);

    public static final ForgeConfigSpec.BooleanValue APOC_SPAWNER =
            B.comment("Apocalypse mode adds its own zombie waves around the player.",
                            "false (default) = off: another mod can handle zombie spawning. The rest of apocalypse mode still works",
                            "(vanilla monsters other than zombies are blocked, zombies do not burn, zombie loot)")
                    .define("apocalypseZombieSpawner", false);

    public static final ForgeConfigSpec.ConfigValue<String> EXTRA_ZOMBIES =
            B.comment("Apocalypse mode: extra mobs that count as zombies (never blocked). Comma separated, e.g. mymod:runner,mymod:*",
                            "All vanilla zombie kinds (husk, drowned, zombie villager, zombified piglin) and any mob whose name contains",
                            "zombie, husk, drowned, ghoul, infected or walker are already treated as zombies")
                    .define("apocalypseExtraZombies", "");

    public static final ForgeConfigSpec.BooleanValue APOC_ONLY_PLAIN =
            B.comment("Apocalypse mode: ONLY the plain zombie. Vanilla zombie variants (husk, drowned, zombie villager, zombified piglin)",
                            "do not spawn and zombies cannot turn into drowned. Modded zombies are not touched")
                    .define("apocalypseOnlyPlainZombies", true);

    public static final ForgeConfigSpec SPEC = B.build();

    private Config() {}

    private static int get(ForgeConfigSpec.IntValue v, int def) {
        try {
            return v.get();
        } catch (IllegalStateException e) {
            return def;
        }
    }

    public static int spawnMult() { return get(SPAWN_MULT, 1); }
    public static int mobCap() { return get(MOB_CAP, 400); }
    public static int growth() { return get(GROWTH, 1); }
    public static int lootMult() { return get(LOOT_MULT, 1); }
    public static int blockMult() { return get(BLOCK_MULT, 1); }
    public static int chestMult() { return get(CHEST_MULT, 1); }
    public static int breedCooldown() { return get(BREED_COOLDOWN, 300); }
    public static int babyGrowth() { return get(BABY_GROWTH, 1200); }
    public static int despawnSeconds() { return get(DESPAWN_SECONDS, 300); }

    private static String str(ForgeConfigSpec.ConfigValue<String> v, String def) {
        try {
            return v.get();
        } catch (IllegalStateException e) {
            return def;
        }
    }

    public static List<String> split(String s) {
        List<String> out = new ArrayList<>();
        for (String p : s.split(",")) {
            String t = p.trim();
            if (!t.isEmpty()) out.add(t);
        }
        return out;
    }

    // The lists are parsed only when the text in the config changes, not on every mob.
    private static String blRaw = null, ehRaw = null, stRaw = null;
    private static List<String> blList = new ArrayList<>(), ehList = new ArrayList<>(), stList = new ArrayList<>();

    public static synchronized List<String> blacklist() {
        String s = str(SPAWN_BLACKLIST, "");
        if (!s.equals(blRaw)) { blRaw = s; blList = split(s); }
        return blList;
    }

    public static synchronized List<String> extraHostile() {
        String s = str(EXTRA_HOSTILE, "");
        if (!s.equals(ehRaw)) { ehRaw = s; ehList = split(s); }
        return ehList;
    }

    public static synchronized List<String> spawnTypes() {
        String s = str(SPAWN_TYPES, "NATURAL,CHUNK_GENERATION,STRUCTURE");
        if (!s.equals(stRaw)) {
            stRaw = s;
            List<String> l = new ArrayList<>();
            for (String p : split(s)) l.add(p.toUpperCase(Locale.ROOT));
            stList = l;
        }
        return stList;
    }

    private static String ezRaw = null;
    private static List<String> ezList = new ArrayList<>();
    public static synchronized List<String> extraZombies() {
        String s = str(EXTRA_ZOMBIES, "");
        if (!s.equals(ezRaw)) { ezRaw = s; ezList = split(s); }
        return ezList;
    }

    public static boolean onlyPlainZombies() {
        try { return APOC_ONLY_PLAIN.get(); } catch (IllegalStateException e) { return true; }
    }

    public static boolean apocalypseModded() {
        try { return APOC_MODDED.get(); } catch (IllegalStateException e) { return false; }
    }

    public static boolean apocalypseSpawner() {
        try { return APOC_SPAWNER.get(); } catch (IllegalStateException e) { return false; }
    }

    public static boolean respectLight() {
        try { return RESPECT_LIGHT.get(); } catch (IllegalStateException e) { return true; }
    }
    public static int maxBlockLight() { return get(MAX_BLOCK_LIGHT, 7); }

    public static int spawnsPerTick() { return get(SPAWNS_PER_TICK, 3); }
    public static int scanSeconds() { return get(SCAN_SECONDS, 5); }
    public static int pauseMspt() { return get(PAUSE_MSPT, 40); }

    public static boolean multiplyUntracked() {
        try {
            return MULTIPLY_UNTRACKED.get();
        } catch (IllegalStateException e) {
            return true;
        }
    }

    public static SpawnFilter filter() {
        try {
            return FILTER.get();
        } catch (IllegalStateException e) {
            return SpawnFilter.ALL;
        }
    }

    public static boolean apocalypse() {
        try {
            return APOCALYPSE.get();
        } catch (IllegalStateException e) {
            return false;
        }
    }

    public static void set(ForgeConfigSpec.IntValue v, int value) {
        v.set(value);
        v.save();
    }

    public static void setFilter(SpawnFilter f) {
        FILTER.set(f);
        FILTER.save();
    }

    public static void setApocalypse(boolean on) {
        APOCALYPSE.set(on);
        APOCALYPSE.save();
    }
}
