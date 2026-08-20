package com.statusbadges;

/**
 * The three status badges the plugin can put next to a player's name
 * (both in the tab list and above their head).
 *
 * icon      - the private-use unicode character mapped to the badge image
 *             in the resource pack's custom font (assets/badges/font/icons.json)
 * teamName  - the scoreboard team used to apply the prefix (max 16 chars)
 */
public enum BadgeType {

    REC("badge_rec", '\uE000'),
    REPLAY("badge_replay", '\uE001'),
    LIVE("badge_live", '\uE002');

    private final String teamName;
    private final char icon;

    BadgeType(String teamName, char icon) {
        this.teamName = teamName;
        this.icon = icon;
    }

    public String getTeamName() {
        return teamName;
    }

    public char getIcon() {
        return icon;
    }
}
