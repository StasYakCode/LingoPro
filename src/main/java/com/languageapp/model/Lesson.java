package com.languageapp.model;

import java.util.List;
import java.util.ArrayList;

public class Lesson extends LearningItem {
    private String description;
    private String theory;
    private List<String> vocabulary = new ArrayList<>();
    private List<String> examples = new ArrayList<>();
    private List<String> tips = new ArrayList<>();
    private List<String> practiceExercises = new ArrayList<>();
    private List<Dialogue> dialogues = new ArrayList<>();
    private TestTask test;

    public Lesson() {
        super();
    }

    public Lesson(String id, String title, Language language, DifficultyLevel difficulty) {
        super(id, title, language, difficulty);
    }

    // Getters and Setters
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getTheory() { return theory; }
    public void setTheory(String theory) { this.theory = theory; }
    public List<String> getVocabulary() { return vocabulary; }
    public void setVocabulary(List<String> vocabulary) { this.vocabulary = vocabulary; }
    public List<String> getExamples() { return examples; }
    public void setExamples(List<String> examples) { this.examples = examples; }
    public List<String> getTips() { return tips; }
    public void setTips(List<String> tips) { this.tips = tips; }
    public List<String> getPracticeExercises() { return practiceExercises; }
    public void setPracticeExercises(List<String> practiceExercises) { this.practiceExercises = practiceExercises; }
    public List<Dialogue> getDialogues() { return dialogues; }
    public void setDialogues(List<Dialogue> dialogues) { this.dialogues = dialogues; }
    public TestTask getTest() { return test; }
    public void setTest(TestTask test) { this.test = test; }

    public static class Dialogue {
        private String person1;
        private String person2;
        public Dialogue() {}
        public Dialogue(String p1, String p2) { this.person1 = p1; this.person2 = p2; }
        public String getPerson1() { return person1; }
        public void setPerson1(String person1) { this.person1 = person1; }
        public String getPerson2() { return person2; }
        public void setPerson2(String person2) { this.person2 = person2; }
    }
}
