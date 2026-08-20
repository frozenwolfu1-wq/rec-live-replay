package com.statusbadges;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;

/**
 * Handles /rec, /replay and /stream.
 * Each command toggles ONE badge on/off for the player who ran it.
 * A player can only wear one badge at a time (running a different
 * badge command switches to that badge instead of stacking).
 *
 * announceFormat: a String.format pattern with %s for the player's name,
 * sent in bold to the whole server when the badge is turned ON.
 * Pass null for no chat announcement (used for /replay).
 */
public class BadgeCommand implements CommandExecutor {

    private final BadgeType type;
    private final String announceFormat;

    public BadgeCommand(BadgeType type, String announceFormat) {
        this.type = type;
        this.announceFormat = announceFormat;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("הפקודה הזו זמינה רק לשחקנים.", NamedTextColor.RED));
            return true;
        }

        Scoreboard board = Bukkit.getScoreboardManager().getMainScoreboard();
        Team myTeam = board.getTeam(type.getTeamName());
        if (myTeam == null) {
            // should not happen, teams are created on plugin enable
            sender.sendMessage(Component.text("שגיאה פנימית: הצוות של התג לא נמצא.", NamedTextColor.RED));
            return true;
        }

        Team currentTeam = board.getEntryTeam(player.getName());
        boolean alreadyWearingThisBadge = currentTeam != null
                && currentTeam.getName().equals(type.getTeamName());

        if (alreadyWearingThisBadge) {
            // toggle OFF
            myTeam.removeEntry(player.getName());
            player.sendMessage(Component.text("התג הוסר.", NamedTextColor.GRAY));
            return true;
        }

        // if wearing a different badge, remove it first (only one badge at a time)
        if (currentTeam != null) {
            currentTeam.removeEntry(player.getName());
        }

        myTeam.addEntry(player.getName());
        player.sendMessage(Component.text("התג נוסף.", NamedTextColor.GRAY));

        if (announceFormat != null) {
            String text = String.format(announceFormat, player.getName());
            Bukkit.broadcast(Component.text(text).decorate(TextDecoration.BOLD));
        }

        return true;
    }
}
