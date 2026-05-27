package com.languageapp.model;

import java.util.ArrayList;
import java.util.List;

public class Course {
    private String id;
    private String title;
    private Language language;
    private List<LearningModule> modules = new ArrayList<>();

    public Course() {} // Обов'язково для Firebase

    public Course(String id, String title, Language language) {
        this.id = id;
        this.title = title;
        this.language = language;
    }

    public void addModule(LearningModule module) {
        this.modules.add(module);
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public Language getLanguage() { return language; }
    public void setLanguage(Language language) { this.language = language; }
    public List<LearningModule> getModules() { return modules; }
    public void setModules(List<LearningModule> modules) { this.modules = modules; }
}
