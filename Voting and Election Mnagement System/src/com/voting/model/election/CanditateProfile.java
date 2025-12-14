package com.voting.model.election;

public class CanditateProfile {
    //Attributes
    private String description;
    private String achievements;
    private String accessibilitySymbol;

    //Setters and getters

    public String getAchievements() {
        return achievements;
    }

    public void setAchievements(String achievements) {
        this.achievements = achievements;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAccessibilitySymbol() {
        return accessibilitySymbol;
    }

    public void setAccessibilitySymbol(String accessibilitySymbol) {
        this.accessibilitySymbol = accessibilitySymbol;
    }

    //contructor

    public CanditateProfile(String description, String achievements, String accessibilitySymbol) {
        this.description = description;
        this.achievements = achievements;
        this.accessibilitySymbol = accessibilitySymbol;
    }
}
