package dev.mythlings.core;

import java.util.*;

/** Data for one species. Each species gets its OWN registered EntityType and its own model/texture. */
public record Species(String id, String displayName, MythType type, Rarity rarity,
                      int hp, int attack, int defense, int speed, float width, float height,
                      Temperament temperament, MoveStyle moveStyle, List<String> abilityIds, String blurb) {

    private static final Map<String, Species> BY_ID = new LinkedHashMap<>();
    private static void add(String id, String name, MythType t, Rarity r, int hp, int atk, int def, int spd,
                            float w, float h, Temperament tm, MoveStyle ms, String blurb, String... abilities) {
        BY_ID.put(id, new Species(id, name, t, r, hp, atk, def, spd, w, h, tm, ms, List.of(abilities), blurb));
    }

    static {
        // ---- Starter set (steps 1-3) ----
        add("pipkin", "Pipkin", MythType.GROVE, Rarity.COMMON, 14, 40, 35, 50, 0.5f, 0.6f, Temperament.PEACEFUL, MoveStyle.HOP,
            "A sprout with legs. Panics at everything, forgives everyone.", "tackle", "vine_lash");
        add("snorbo", "Snorbo", MythType.TIDE, Rarity.COMMON, 18, 35, 45, 30, 0.8f, 0.7f, Temperament.CURIOUS, MoveStyle.WADDLE,
            "Hums through its snorkel. Will follow you for no reason.", "tackle", "splash", "bubble_mend");
        add("fizzwhat", "Fizzwhat", MythType.SPARK, Rarity.UNCOMMON, 12, 55, 30, 80, 0.5f, 0.5f, Temperament.SHY, MoveStyle.SCUTTLE,
            "Static with opinions. Gone before you see it.", "zap", "tackle");
        add("kettlebum", "Kettlebum", MythType.GEAR, Rarity.COMMON, 20, 45, 55, 25, 0.8f, 0.9f, Temperament.TERRITORIAL, MoveStyle.WADDLE,
            "Whistles when angry. Always angry.", "tackle", "clank_guard");
        add("murgle", "Murgle", MythType.VENOM, Rarity.UNCOMMON, 16, 50, 35, 55, 0.7f, 0.6f, Temperament.AGGRESSIVE, MoveStyle.WALK,
            "Slimy, spiny and entirely too confident.", "toxic_spit", "tackle");
        add("auralith", "Auralith", MythType.RADIANT, Rarity.LEGENDARY, 120, 110, 95, 90, 1.8f, 3.2f, Temperament.TERRITORIAL, MoveStyle.WALK,
            "The dawn guardian. Its halo has never stopped turning.", "dawnbeam", "radiant_nova", "dawn_mend", "tackle");

        // ---- Stage 4 batch: ordinary species ----
        add("dozzle", "Dozzle", MythType.NORMAL, Rarity.COMMON, 20, 30, 40, 20, 0.7f, 0.5f, Temperament.PEACEFUL, MoveStyle.WADDLE,
            "A walking pillow in a nightcap. Falls asleep mid-step.", "pillow_bonk", "lullaby_puff");
        add("sprocklet", "Sprocklet", MythType.GEAR, Rarity.UNCOMMON, 12, 45, 35, 70, 0.4f, 0.5f, Temperament.CURIOUS, MoveStyle.SCUTTLE,
            "Wind-up critter. Runs down at the worst moments.", "spring_snap", "overwind");
        add("gloomp", "Gloomp", MythType.SHADE, Rarity.UNCOMMON, 15, 50, 25, 45, 0.9f, 0.4f, Temperament.SHY, MoveStyle.FLOAT,
            "A puddle of dusk that watches you through periscope eyes.", "gloom_slick", "puddle_lunge");
        add("cragnash", "Cragnash", MythType.STONE, Rarity.UNCOMMON, 26, 60, 70, 25, 1.1f, 0.8f, Temperament.TERRITORIAL, MoveStyle.SCUTTLE,
            "Boulder crab. Mistakes your boots for rivals.", "pincer_pinch", "shell_up");
        add("flickerwick", "Flickerwick", MythType.FLAME, Rarity.UNCOMMON, 14, 55, 25, 60, 0.5f, 1.0f, Temperament.CURIOUS, MoveStyle.FLOAT,
            "A candle that never burns down, drifting toward warm hands.", "wax_drip", "wick_flare");
        add("pudgeon", "Pudgeon", MythType.GALE, Rarity.COMMON, 16, 35, 30, 75, 0.6f, 0.7f, Temperament.PEACEFUL, MoveStyle.HOP,
            "Round bird with wings far too small. Flaps anyway.", "tackle", "feather_dart", "gust_flap");
        add("frostnoggin", "Frostnoggin", MythType.FROST, Rarity.UNCOMMON, 18, 50, 40, 45, 0.6f, 0.8f, Temperament.SHY, MoveStyle.HOP,
            "Just a very cold head, hopping about on two small feet.", "snowball_toss", "noggin_bonk");
        add("tidlepod", "Tidlepod", MythType.TIDE, Rarity.COMMON, 17, 40, 35, 35, 0.6f, 1.0f, Temperament.PEACEFUL, MoveStyle.FLOAT,
            "A drifting seed pod trailing slow, glowing tendrils.", "sting_tendril", "splash", "bubble_mend");
        add("mossbucket", "Mossbucket", MythType.GROVE, Rarity.COMMON, 22, 40, 50, 30, 0.7f, 0.8f, Temperament.CURIOUS, MoveStyle.WADDLE,
            "An old bucket that grew a garden and a personality.", "moss_slosh", "vine_lash", "fern_mend");
        add("zingaree", "Zingaree", MythType.SPARK, Rarity.RARE, 13, 58, 28, 85, 0.6f, 0.4f, Temperament.TERRITORIAL, MoveStyle.SCUTTLE,
            "Three-segment noodle full of lightning. Never holds still.", "slither_shock", "zap");
        add("hexapuff", "Hexapuff", MythType.VENOM, Rarity.UNCOMMON, 20, 48, 45, 40, 0.8f, 0.7f, Temperament.TERRITORIAL, MoveStyle.SCUTTLE,
            "Six legs, one fluffy spore-cloud of a body. Do not squeeze.", "toxic_spit", "spore_burst");
        add("lumbershrug", "Lumbershrug", MythType.GROVE, Rarity.RARE, 40, 75, 60, 30, 1.2f, 1.7f, Temperament.PEACEFUL, MoveStyle.WALK,
            "Gentle giant of the deep woods. Shrugs off almost everything.", "branch_swat", "root_slam", "fern_mend");

        // ---- Stage 4 batch: legendaries ----
        add("hush", "Hush", MythType.SHADE, Rarity.LEGENDARY, 130, 115, 90, 100, 1.6f, 2.6f, Temperament.TERRITORIAL, MoveStyle.FLOAT,
            "The silent moth-cloak. Birdsong stops when it is near.", "umbral_lance", "eclipse", "veil_mend", "tackle");
        add("tumbledown", "Tumbledown", MythType.STONE, Rarity.LEGENDARY, 160, 120, 125, 35, 2.4f, 3.2f, Temperament.TERRITORIAL, MoveStyle.WALK,
            "A walking mountain carrying one small lantern. Nobody knows why.", "boulder_toss", "landslide", "mountain_guard", "tackle");
        add("ostinato", "Ostinato", MythType.SPARK, Rarity.LEGENDARY, 110, 125, 80, 110, 1.4f, 2.2f, Temperament.TERRITORIAL, MoveStyle.FLOAT,
            "Storm conductor. Its rings hum one note, endlessly rising.", "chain_zap", "crescendo", "static_veil", "overture_mend");
        add("oomphalo", "Oomphalo", MythType.TIDE, Rarity.LEGENDARY, 170, 105, 100, 45, 2.6f, 3.0f, Temperament.TERRITORIAL, MoveStyle.FLOAT,
            "A drifting whale-snail the size of a house. Its shell hums like the sea.", "tidal_surge", "maelstrom", "shell_ward", "deep_mend");
        add("nivalune", "Nivalune", MythType.FROST, Rarity.LEGENDARY, 115, 115, 85, 105, 1.7f, 3.2f, Temperament.TERRITORIAL, MoveStyle.WALK,
            "Aurora stag. Wherever it walks, the night sky follows a little behind.", "aurora_lance", "whiteout", "rime_veil", "frost_mend");
        add("kilnagog", "Kilnagog", MythType.FLAME, Rarity.LEGENDARY, 150, 125, 110, 40, 2.2f, 3.2f, Temperament.TERRITORIAL, MoveStyle.WALK,
            "A furnace that learned to walk. Still thinks it is baking something.", "slag_lob", "eruption", "kiln_heart", "ember_mend");
    }
    public static Species byId(String id) { return BY_ID.get(id); }
    public static Collection<Species> all() { return Collections.unmodifiableCollection(BY_ID.values()); }
    public boolean legendary() { return rarity == Rarity.LEGENDARY; }
    public List<Ability> abilities() { return abilityIds.stream().map(Ability::byId).toList(); }
}
