package com.statusbadges;

import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;

public final class StatusBadges extends JavaPlugin {

    // The font namespace/id defined in the resource pack at
    // assets/badges/font/icons.json  ->  "badges:icons"
    public static final Key ICON_FONT = Key.key("badges", "icons");

    @Override
    public void onEnable() {
        Scoreboard board = Bukkit.getScoreboardManager().getMainScoreboard();

        for (BadgeType type : BadgeType.values()) {
            Team team = board.getTeam(type.getTeamName());
            if (team == null) {
                team = board.registerNewTeam(type.getTeamName());
            }
            // icon glyph (from the resource pack font) + a space, shown before the player's name
            Component prefix = Component.text(String.valueOf(type.getIcon()))
                    .font(ICON_FONT)
                    .append(Component.text(" "));
            team.prefix(prefix);
            team.setOption(Team.Option.NAME_TAG_VISIBILITY, Team.OptionStatus.ALWAYS);
        }

        BadgeCommand recCommand = new BadgeCommand(BadgeType.REC, "%s התחיל להקליט!");
        BadgeCommand replayCommand = new BadgeCommand(BadgeType.REPLAY, null);
        BadgeCommand streamCommand = new BadgeCommand(BadgeType.LIVE, "%s התחיל להסטרים!");

        getCommand("rec").setExecutor(recCommand);
        getCommand("replay").setExecutor(replayCommand);
        getCommand("stream").setExecutor(streamCommand);

        getLogger().info("StatusBadges enabled - rec/replay/stream commands ready.");
    }
}
