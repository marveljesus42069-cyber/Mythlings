package dev.mythlings.core;

import java.util.*;

/** effect is a vanilla mob effect id applied to the target (or self for SELF_GUARD), or null. */
public record Ability(String id, String name, MythType type, AbilityKind kind, int power,
                      int cooldownTicks, double range, double radius, String effect, int effectTicks) {

    private static final Map<String, Ability> BY_ID = new LinkedHashMap<>();
    private static Ability add(Ability a) { BY_ID.put(a.id, a); return a; }
    public static Ability byId(String id) { return BY_ID.get(id); }
    public static Collection<Ability> all() { return Collections.unmodifiableCollection(BY_ID.values()); }

    private static Ability melee(String id, String n, MythType t, int p, int cd, double r, String fx, int fxT) {
        return add(new Ability(id, n, t, AbilityKind.MELEE, p, cd, r, 0, fx, fxT)); }
    private static Ability ranged(String id, String n, MythType t, int p, int cd, double r, String fx, int fxT) {
        return add(new Ability(id, n, t, AbilityKind.RANGED, p, cd, r, 0, fx, fxT)); }

    static {
        melee("tackle", "Tackle", MythType.NORMAL, 40, 20, 2.2, null, 0);
        melee("vine_lash", "Vine Lash", MythType.GROVE, 55, 30, 3.5, "minecraft:slowness", 60);
        ranged("splash", "Splash", MythType.TIDE, 45, 28, 8, null, 0);
        ranged("zap", "Zap", MythType.SPARK, 50, 25, 9, "minecraft:slowness", 30);
        ranged("toxic_spit", "Toxic Spit", MythType.VENOM, 35, 35, 9, "minecraft:poison", 80);
        ranged("dawnbeam", "Dawnbeam", MythType.RADIANT, 100, 100, 16, "minecraft:glowing", 100);
        add(new Ability("clank_guard", "Clank Guard", MythType.GEAR, AbilityKind.SELF_GUARD, 0, 220, 0, 0, "minecraft:resistance", 100));
        add(new Ability("bubble_mend", "Bubble Mend", MythType.TIDE, AbilityKind.HEAL, 25, 300, 0, 0, null, 0));
        add(new Ability("dawn_mend", "Dawn Mend", MythType.RADIANT, AbilityKind.HEAL, 30, 400, 0, 0, null, 0));
        add(new Ability("radiant_nova", "Radiant Nova", MythType.RADIANT, AbilityKind.AREA, 90, 160, 0, 6.0, "minecraft:blindness", 60));

        // ---- Stage 4 abilities ----
        melee("pillow_bonk", "Pillow Bonk", MythType.NORMAL, 35, 25, 2.2, "minecraft:weakness", 60);
        ranged("lullaby_puff", "Lullaby Puff", MythType.NORMAL, 30, 60, 7, "minecraft:slowness", 100);
        melee("spring_snap", "Spring Snap", MythType.GEAR, 50, 24, 2.4, null, 0);
        add(new Ability("overwind", "Overwind", MythType.GEAR, AbilityKind.SELF_GUARD, 0, 260, 0, 0, "minecraft:speed", 120));
        ranged("gloom_slick", "Gloom Slick", MythType.SHADE, 40, 30, 8, "minecraft:blindness", 40);
        melee("puddle_lunge", "Puddle Lunge", MythType.SHADE, 45, 26, 2.6, null, 0);
        melee("pincer_pinch", "Pincer Pinch", MythType.STONE, 60, 32, 2.8, null, 0);
        add(new Ability("shell_up", "Shell Up", MythType.STONE, AbilityKind.SELF_GUARD, 0, 240, 0, 0, "minecraft:resistance", 140));
        ranged("wax_drip", "Wax Drip", MythType.FLAME, 42, 30, 7, "minecraft:slowness", 40);
        add(new Ability("wick_flare", "Wick Flare", MythType.FLAME, AbilityKind.AREA, 60, 140, 0, 3.5, null, 0));
        ranged("feather_dart", "Feather Dart", MythType.GALE, 40, 30, 8, null, 0);
        add(new Ability("gust_flap", "Gust Flap", MythType.GALE, AbilityKind.AREA, 45, 120, 0, 3.0, "minecraft:slowness", 40));
        ranged("snowball_toss", "Snowball Toss", MythType.FROST, 38, 26, 9, "minecraft:slowness", 40);
        melee("noggin_bonk", "Noggin Bonk", MythType.FROST, 55, 34, 2.2, null, 0);
        melee("sting_tendril", "Sting Tendril", MythType.TIDE, 40, 24, 3.0, "minecraft:poison", 40);
        ranged("moss_slosh", "Moss Slosh", MythType.GROVE, 40, 30, 6, "minecraft:slowness", 60);
        add(new Ability("fern_mend", "Fern Mend", MythType.GROVE, AbilityKind.HEAL, 20, 300, 0, 0, null, 0));
        melee("slither_shock", "Slither Shock", MythType.SPARK, 48, 22, 2.5, null, 0);
        add(new Ability("spore_burst", "Spore Burst", MythType.VENOM, AbilityKind.AREA, 50, 150, 0, 4.0, "minecraft:poison", 80));
        melee("branch_swat", "Branch Swat", MythType.GROVE, 80, 40, 3.6, null, 0);
        add(new Ability("root_slam", "Root Slam", MythType.GROVE, AbilityKind.AREA, 70, 170, 0, 4.5, "minecraft:slowness", 80));
        // Legendary kit
        ranged("umbral_lance", "Umbral Lance", MythType.SHADE, 95, 90, 18, "minecraft:darkness", 100);
        add(new Ability("eclipse", "Eclipse", MythType.SHADE, AbilityKind.AREA, 90, 170, 0, 7.0, "minecraft:blindness", 100));
        add(new Ability("veil_mend", "Veil Mend", MythType.SHADE, AbilityKind.HEAL, 25, 420, 0, 0, null, 0));
        ranged("boulder_toss", "Boulder Toss", MythType.STONE, 90, 80, 14, null, 0);
        add(new Ability("landslide", "Landslide", MythType.STONE, AbilityKind.AREA, 100, 180, 0, 7.0, "minecraft:slowness", 100));
        add(new Ability("mountain_guard", "Mountain Guard", MythType.STONE, AbilityKind.SELF_GUARD, 0, 300, 0, 0, "minecraft:resistance", 160));
        ranged("chain_zap", "Chain Zap", MythType.SPARK, 75, 40, 16, "minecraft:slowness", 30);
        add(new Ability("crescendo", "Crescendo", MythType.SPARK, AbilityKind.AREA, 110, 200, 0, 8.0, null, 0));
        add(new Ability("static_veil", "Static Veil", MythType.SPARK, AbilityKind.SELF_GUARD, 0, 260, 0, 0, "minecraft:speed", 140));
        add(new Ability("overture_mend", "Overture Mend", MythType.SPARK, AbilityKind.HEAL, 25, 400, 0, 0, null, 0));
        ranged("tidal_surge", "Tidal Surge", MythType.TIDE, 90, 80, 16, "minecraft:slowness", 60);
        add(new Ability("maelstrom", "Maelstrom", MythType.TIDE, AbilityKind.AREA, 100, 190, 0, 8.0, "minecraft:nausea", 100));
        add(new Ability("shell_ward", "Shell Ward", MythType.TIDE, AbilityKind.SELF_GUARD, 0, 300, 0, 0, "minecraft:resistance", 160));
        add(new Ability("deep_mend", "Deep Mend", MythType.TIDE, AbilityKind.HEAL, 30, 400, 0, 0, null, 0));
        ranged("aurora_lance", "Aurora Lance", MythType.FROST, 90, 70, 17, "minecraft:slowness", 80);
        add(new Ability("whiteout", "Whiteout", MythType.FROST, AbilityKind.AREA, 95, 180, 0, 7.0, "minecraft:slowness", 120));
        add(new Ability("rime_veil", "Rime Veil", MythType.FROST, AbilityKind.SELF_GUARD, 0, 280, 0, 0, "minecraft:resistance", 140));
        add(new Ability("frost_mend", "Frost Mend", MythType.FROST, AbilityKind.HEAL, 25, 400, 0, 0, null, 0));
        ranged("slag_lob", "Slag Lob", MythType.FLAME, 95, 85, 14, "minecraft:slowness", 40);
        add(new Ability("eruption", "Eruption", MythType.FLAME, AbilityKind.AREA, 110, 200, 0, 7.5, null, 0));
        add(new Ability("kiln_heart", "Kiln Heart", MythType.FLAME, AbilityKind.SELF_GUARD, 0, 300, 0, 0, "minecraft:resistance", 160));
        add(new Ability("ember_mend", "Ember Mend", MythType.FLAME, AbilityKind.HEAL, 25, 400, 0, 0, null, 0));

        // ---- Stage 5 form abilities ----
        ranged("steam_cannon", "Steam Cannon", MythType.GEAR, 85, 60, 12, "minecraft:slowness", 60);
        add(new Ability("boiler_burst", "Boiler Burst", MythType.GEAR, AbilityKind.AREA, 80, 150, 0, 4.5, "minecraft:weakness", 80));
        ranged("basilisk_stare", "Basilisk Stare", MythType.VENOM, 80, 70, 10, "minecraft:weakness", 100);
        add(new Ability("spine_volley", "Spine Volley", MythType.VENOM, AbilityKind.AREA, 75, 140, 0, 4.0, "minecraft:poison", 100));
        ranged("boulder_barrage", "Boulder Barrage", MythType.STONE, 80, 60, 11, null, 0);
        add(new Ability("bastion", "Bastion", MythType.STONE, AbilityKind.SELF_GUARD, 0, 240, 0, 0, "minecraft:resistance", 160));
        ranged("candelabra_volley", "Candelabra Volley", MythType.FLAME, 80, 55, 10, "minecraft:slowness", 40);
        add(new Ability("inferno_wick", "Inferno Wick", MythType.FLAME, AbilityKind.AREA, 85, 150, 0, 5.0, null, 0));
        add(new Ability("spore_storm", "Spore Storm", MythType.VENOM, AbilityKind.AREA, 85, 150, 0, 6.0, "minecraft:poison", 120));
        melee("cap_slam", "Cap Slam", MythType.VENOM, 80, 40, 3.5, null, 0);
        add(new Ability("tempest_flap", "Tempest Flap", MythType.GALE, AbilityKind.AREA, 85, 140, 0, 6.0, "minecraft:slowness", 80));
        ranged("feather_barrage", "Feather Barrage", MythType.GALE, 80, 50, 12, null, 0);
        add(new Ability("canopy_crash", "Canopy Crash", MythType.GROVE, AbilityKind.AREA, 95, 170, 0, 7.0, "minecraft:slowness", 100));
        ranged("gush_barrel", "Gush Barrel", MythType.GROVE, 90, 70, 12, "minecraft:slowness", 60);
        add(new Ability("tidal_crash", "Tidal Crash", MythType.TIDE, AbilityKind.AREA, 95, 170, 0, 7.0, null, 0));
        ranged("snorkel_geyser", "Snorkel Geyser", MythType.TIDE, 90, 70, 13, null, 0);
        add(new Ability("slumber_slam", "Slumber Slam", MythType.NORMAL, AbilityKind.AREA, 90, 170, 0, 7.0, "minecraft:slowness", 100));
        melee("nightcap_whip", "Nightcap Whip", MythType.NORMAL, 85, 40, 4.0, null, 0);
        add(new Ability("avalanche", "Avalanche", MythType.FROST, AbilityKind.AREA, 95, 180, 0, 7.0, "minecraft:slowness", 120));
        ranged("glacier_hurl", "Glacier Hurl", MythType.FROST, 90, 70, 13, "minecraft:slowness", 60);
        add(new Ability("elder_slam", "Elder Slam", MythType.GROVE, AbilityKind.AREA, 100, 190, 0, 8.0, "minecraft:slowness", 100));
        ranged("sap_barrage", "Sap Barrage", MythType.GROVE, 90, 70, 13, "minecraft:slowness", 80);
    }
}
