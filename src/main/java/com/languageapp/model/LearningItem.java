package com.languageapp.model;

public abstract class LearningItem {
    private String id;
    private String title;
    private Language language;
    private DifficultyLevel difficulty;

    public LearningItem() {
        // Default constructor for Firebase
    }

    public LearningItem(String id, String title, Language language, DifficultyLevel difficulty) {
        this.id = id;
        this.title = title;
        this.language = language;
        this.difficulty = difficulty;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public Language getLanguage() { return language; }
    public void setLanguage(Language language) { this.language = language; }
    public DifficultyLevel getDifficulty() { return difficulty; }
    public void setDifficulty(DifficultyLevel difficulty) { this.difficulty = difficulty; }
}
