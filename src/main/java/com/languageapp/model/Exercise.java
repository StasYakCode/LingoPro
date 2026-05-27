package com.languageapp.model;

public class Exercise extends LearningItem {
    private String instructions;
    private String expectedResult;

    public Exercise(String id, String title, Language language, DifficultyLevel difficulty,
                    String instructions, String expectedResult) {
        super(id, title, language, difficulty);
        this.instructions = instructions;
        this.expectedResult = expectedResult;
    }

    public String getInstructions() { return instructions; }
    public void setInstructions(String instructions) { this.instructions = instructions; }
    public String getExpectedResult() { return expectedResult; }
    public void setExpectedResult(String expectedResult) { this.expectedResult = expectedResult; }
}
