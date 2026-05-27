package com.languageapp.service;

import com.google.firebase.database.*;
import com.languageapp.model.*;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;

public class CourseService {
    private final ObservableList<Course> courses = FXCollections.observableArrayList();

    public void loadCourses(Consumer<List<Course>> onLoaded) {
        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("courses");
        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                List<Course> loaded = new ArrayList<>();
                for (DataSnapshot courseSnap : dataSnapshot.getChildren()) {
                    try {
                        Course course = new Course(
                            courseSnap.child("id").getValue(String.class),
                            courseSnap.child("title").getValue(String.class),
                            Language.valueOf(courseSnap.child("language").getValue(String.class))
                        );

                        // Зчитуємо модулі та сортуємо їх за полем "order"
                        List<DataSnapshot> moduleSnaps = new ArrayList<>();
                        courseSnap.child("modules").getChildren().forEach(moduleSnaps::add);
                        moduleSnaps.sort(Comparator.comparingInt(s -> s.child("order").getValue(Integer.class) != null ? s.child("order").getValue(Integer.class) : 0));

                        for (DataSnapshot mSnap : moduleSnaps) {
                            LearningModule module = new LearningModule(mSnap.child("id").getValue(String.class), mSnap.child("title").getValue(String.class));
                            
                            // Зчитуємо уроки всередині модуля та сортуємо їх за "order"
                            List<DataSnapshot> itemSnaps = new ArrayList<>();
                            mSnap.child("items").getChildren().forEach(itemSnaps::add);
                            itemSnaps.sort(Comparator.comparingInt(s -> s.child("order").getValue(Integer.class) != null ? s.child("order").getValue(Integer.class) : 0));

                            for (DataSnapshot iSnap : itemSnaps) {
                                Lesson lesson = new Lesson(iSnap.child("id").getValue(String.class), iSnap.child("title").getValue(String.class), course.getLanguage(), DifficultyLevel.BEGINNER);
                                lesson.setTheory(iSnap.child("theory").getValue(String.class) != null ? iSnap.child("theory").getValue(String.class) : iSnap.child("content").getValue(String.class));
                                lesson.setDescription(iSnap.child("description").getValue(String.class));
                                
                                if (iSnap.hasChild("vocabulary")) {
                                    for (DataSnapshot v : iSnap.child("vocabulary").getChildren()) lesson.getVocabulary().add(v.getValue(String.class));
                                }
                                if (iSnap.hasChild("examples")) {
                                    for (DataSnapshot e : iSnap.child("examples").getChildren()) lesson.getExamples().add(e.getValue(String.class));
                                }

                                if (iSnap.hasChild("test")) {
                                    DataSnapshot tSnap = iSnap.child("test");
                                    List<Question> qs = new ArrayList<>();
                                    for (DataSnapshot q : tSnap.child("questions").getChildren()) {
                                        List<String> opts = new ArrayList<>();
                                        for (DataSnapshot o : q.child("options").getChildren()) opts.add(o.getValue(String.class));
                                        qs.add(new Question(q.child("question").getValue(String.class), opts, q.child("correctAnswer").getValue(String.class)));
                                    }
                                    lesson.setTest(new TestTask("t_" + lesson.getId(), "Тест", course.getLanguage(), DifficultyLevel.BEGINNER, qs, TaskType.MULTIPLE_CHOICE));
                                }
                                module.addItem(lesson);
                            }
                            course.addModule(module);
                        }
                        loaded.add(course);
                    } catch (Exception e) { e.printStackTrace(); }
                }
                Platform.runLater(() -> {
                    courses.setAll(loaded);
                    if (onLoaded != null) onLoaded.accept(loaded);
                });
            }
            @Override public void onCancelled(DatabaseError databaseError) {}
        });
    }

    public ObservableList<Course> getObservableCourses() { return courses; }

    public List<LearningItem> getAllItemsFromCourse(Course course) {
        List<LearningItem> items = new ArrayList<>();
        if (course != null && course.getModules() != null) {
            // Модулі вже відсортовані при завантаженні, просто збираємо елементи
            for (LearningModule m : course.getModules()) {
                if (m.getItems() != null) items.addAll(m.getItems());
            }
        }
        return items;
    }
}
