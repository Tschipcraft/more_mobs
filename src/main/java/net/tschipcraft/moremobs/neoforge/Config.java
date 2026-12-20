package net.tschipcraft.moremobs.neoforge;

import eu.midnightdust.lib.config.MidnightConfig;

import java.util.ArrayList;
import java.util.List;

public class Config extends MidnightConfig {

    public enum bool {
        WORLD, YES, NO
    }

    @Comment(centered = true)
    public static Comment configure_ingame;
    @Comment(centered = true)
    public static Comment configure_ingame2;
    @Comment(centered = true)
    public static Comment empty;

    @Comment(centered = true)
    public static Comment global_settings;
    @Comment(centered = true)
    public static Comment info;
    @Comment(centered = true)
    public static Comment info2;

    @Entry
    public static bool enable_heads = bool.WORLD;
    @Entry
    public static bool enable_head_drops = bool.WORLD;

    @Comment
    public static Comment empty2;

    @Entry
    public static bool enable_additional_loot = bool.WORLD;
    @Entry
    public static bool enable_additional_valuable_loot = bool.WORLD;
    @Entry
    public static bool enable_variant_effects = bool.WORLD;

    @Comment
    public static Comment empty3;
    @Entry
    public static bool enable_upside_down_spiders = bool.WORLD;
    @Entry
    public static bool enable_let_undead_mobs_burn_in_daylight = bool.WORLD;

    @Comment
    public static Comment empty4;
    @Entry
    public static bool enable_illusioners = bool.WORLD;
    @Entry
    public static bool enable_brown_mooshrooms = bool.WORLD;

    public static List<String> getSettingCommands() {
        List<String> commands = new ArrayList<String>();
        commands.add("scoreboard objectives add ts.mm.settings dummy");
        addSetting(commands, "$enable_heads", enable_heads);
        addSetting(commands, "$head_drops", enable_head_drops);
        addSetting(commands, "$loot", enable_additional_loot);
        addSetting(commands, "$val_loot", enable_additional_valuable_loot);
        addSetting(commands, "$effects", enable_variant_effects);
        addSetting(commands, "$upsided_s", enable_upside_down_spiders);
        addSetting(commands, "$mobs_burn", enable_let_undead_mobs_burn_in_daylight);
        addSetting(commands, "$illusioners", enable_illusioners);
        addSetting(commands, "$mooshrooms", enable_brown_mooshrooms);
        return commands;
    }

    // YES and NO force this setting on (2) or off (-1) and lock it in the in-game menu
    // WORLD releases a previously forced setting, letting the world decide whether it is on (1) or off (0)
    private static void addSetting(List<String> commands, String score, bool value) {
        if (value == bool.YES) {
            commands.add("scoreboard players set " + score + " ts.mm.settings 2");
        } else if (value == bool.NO) {
            commands.add("scoreboard players set " + score + " ts.mm.settings -1");
        } else {
            commands.add("execute if score " + score + " ts.mm.settings matches -1 run scoreboard players set " + score + " ts.mm.settings 0");
            commands.add("execute if score " + score + " ts.mm.settings matches 2 run scoreboard players set " + score + " ts.mm.settings 1");
        }
    }

}
