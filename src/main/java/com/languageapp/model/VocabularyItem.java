package com.languageapp.model;

public class VocabularyItem extends LearningItem {
    private String word;
    private String translation;
    private String exampleSentence;

    public VocabularyItem(String id, String title, Language language, DifficultyLevel difficulty,
                          String word, String translation, String exampleSentence) {
        super(id, title, language, difficulty);
        this.word = word;
        this.translation = translation;
        this.exampleSentence = exampleSentence;
    }

    public String getWord() { return word; }
    public void setWord(String word) { this.word = word; }
    public String getTranslation() { return translation; }
    public void setTranslation(String translation) { this.translation = translation; }
    public String getExampleSentence() { return exampleSentence; }
    public void setExampleSentence(String exampleSentence) { this.exampleSentence = exampleSentence; }
}
