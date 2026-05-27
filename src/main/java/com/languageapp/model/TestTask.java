package com.languageapp.model;

import java.util.List;

public class TestTask extends LearningItem {
    private List<Question> questions;
    private TaskType taskType;

    public TestTask(String id, String title, Language language, DifficultyLevel difficulty,
                    List<Question> questions, TaskType taskType) {
        super(id, title, language, difficulty);
        this.questions = questions;
        this.taskType = taskType;
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public void setQuestions(List<Question> questions) {
        this.questions = questions;
    }

    public TaskType getTaskType() {
        return taskType;
    }

    public void setTaskType(TaskType taskType) {
        this.taskType = taskType;
    }
}
