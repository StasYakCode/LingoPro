package com.languageapp.model;

import java.util.ArrayList;
import java.util.List;

public class LearningModule {
    private String id;
    private String title;
    private List<LearningItem> items = new ArrayList<>();

    public LearningModule() {} // Для Firebase

    public LearningModule(String id, String title) {
        this.id = id;
        this.title = title;
    }

    public void addItem(LearningItem item) {
        if (this.items == null) this.items = new ArrayList<>();
        this.items.add(item);
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public List<LearningItem> getItems() { return items; }
    public void setItems(List<LearningItem> items) { this.items = items; }
}
