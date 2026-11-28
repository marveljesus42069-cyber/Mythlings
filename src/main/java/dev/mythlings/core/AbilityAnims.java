package dev.mythlings.core;

import java.util.*;

/** Which AnimStyle each ability uses. Every registered ability must be listed here (AnimTest enforces it). */
public final class AbilityAnims {
    private AbilityAnims() {}
    private static final Map<String, AnimStyle> M = new LinkedHashMap<>();
    private static void m(AnimStyle s, String... ids) { for (String id : ids) M.put(id, s); }

    static {
        m(AnimStyle.LUNGE, "tackle");
        m(AnimStyle.BONK, "pillow_bonk", "noggin_bonk", "pincer_pinch");
        m(AnimStyle.WHIP, "vine_lash", "sting_tendril", "slither_shock", "branch_swat", "nightcap_whip");
        m(AnimStyle.CHARGE, "spring_snap", "puddle_lunge");
        m(AnimStyle.SPIN, "overwind", "maelstrom", "eclipse");
        m(AnimStyle.SLAM, "root_slam", "cap_slam", "canopy_crash", "tidal_crash", "slumber_slam", "avalanche", "elder_slam");
        m(AnimStyle.SPIT, "splash", "toxic_spit", "gloom_slick", "wax_drip", "feather_dart", "snowball_toss",
                "moss_slosh", "candelabra_volley", "feather_barrage", "gush_barrel", "sap_barrage");
        m(AnimStyle.BURST, "zap", "lullaby_puff", "spore_burst", "boiler_burst", "spine_volley", "spore_storm");
        m(AnimStyle.BEAM, "steam_cannon", "basilisk_stare", "boulder_barrage", "snorkel_geyser", "glacier_hurl",
                "boulder_toss", "chain_zap", "tidal_surge", "slag_lob");
        m(AnimStyle.FLARE, "wick_flare", "gust_flap", "inferno_wick", "tempest_flap");
        m(AnimStyle.CURL, "clank_guard", "shell_up", "bastion");
        m(AnimStyle.MEND, "bubble_mend", "fern_mend");
        // Legendary exclusives
        m(AnimStyle.DECREE, "dawnbeam", "umbral_lance", "crescendo", "aurora_lance");
        m(AnimStyle.CATACLYSM, "radiant_nova", "landslide", "whiteout", "eruption");
        m(AnimStyle.BASTION, "mountain_guard", "static_veil", "shell_ward", "rime_veil", "kiln_heart");
        m(AnimStyle.REVERIE, "dawn_mend", "veil_mend", "overture_mend", "deep_mend", "frost_mend", "ember_mend");
    }

    public static boolean has(String abilityId) { return M.containsKey(abilityId); }

    public static AnimStyle of(Ability a) {
        AnimStyle s = M.get(a.id());
        if (s != null) return s;
        return switch (a.kind()) {   // safety net for abilities added later
            case MELEE -> AnimStyle.LUNGE; case RANGED -> AnimStyle.SPIT; case AREA -> AnimStyle.BURST;
            case SELF_GUARD -> AnimStyle.CURL; case HEAL -> AnimStyle.MEND;
        };
    }
}
