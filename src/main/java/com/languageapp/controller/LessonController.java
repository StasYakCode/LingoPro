package com.languageapp.controller;

import com.languageapp.model.Lesson;
import com.languageapp.service.AuthService;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.util.Collections;

public class LessonController {
    @FXML private Label lessonTitleLabel, descriptionLabel, theoryLabel;
    @FXML private ListView<String> vocabularyListView, examplesListView, tipsListView;

    private Lesson lesson;
    private AuthService authService;

    public void initData(Lesson lesson, AuthService authService) {
        this.lesson = lesson;
        this.authService = authService;
        lessonTitleLabel.setText(lesson.getTitle());
        descriptionLabel.setText(lesson.getDescription());
        theoryLabel.setText(lesson.getTheory());
        if (lesson.getVocabulary() != null) vocabularyListView.setItems(FXCollections.observableArrayList(lesson.getVocabulary()));
        if (lesson.getExamples() != null) examplesListView.setItems(FXCollections.observableArrayList(lesson.getExamples()));
        if (lesson.getTips() != null) tipsListView.setItems(FXCollections.observableArrayList(lesson.getTips()));
    }

    @FXML
    public void handleStartTest(ActionEvent event) {
        if (lesson.getTest() != null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/test.fxml"));
                Parent root = loader.load();
                TestController controller = loader.getController();
                controller.setAuthService(authService);
                // Передаємо і тест, і сам урок (lesson) для відмітки прогресу
                controller.initData(null, Collections.singletonList(lesson.getTest()), lesson);
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.setScene(new Scene(root, 1200, 800));
            } catch (Exception e) { e.printStackTrace(); }
        }
    }

    @FXML
    public void handleBack(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/dashboard.fxml"));
            Parent root = loader.load();
            DashboardController controller = loader.getController();
            controller.setAuthService(authService);
            controller.initData();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root, 1300, 900));
        } catch (Exception e) { e.printStackTrace(); }
    }
}
