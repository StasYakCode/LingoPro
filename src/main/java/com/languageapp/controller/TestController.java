package com.languageapp.controller;

import com.languageapp.model.*;
import com.languageapp.service.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;

public class TestController {
    @FXML private Label titleLabel, questionLabel, resultLabel;
    @FXML private VBox optionsContainer;

    private AuthService authService;
    private List<TestTask> tasks;
    private LearningItem originalLesson;
    private int currentTaskIdx = 0, currentQuestionIdx = 0, correctAnswers = 0, totalQuestions = 0;

    public void setAuthService(AuthService authService) { this.authService = authService; }

    public void initData(Course course, List<TestTask> testTasks, LearningItem original) {
        this.tasks = testTasks;
        this.originalLesson = original;
        this.totalQuestions = 0;
        if (tasks != null) {
            tasks.forEach(t -> totalQuestions += t.getQuestions().size());
            displayQuestion();
        }
    }

    private void displayQuestion() {
        optionsContainer.getChildren().clear();
        Question q = tasks.get(currentTaskIdx).getQuestions().get(currentQuestionIdx);
        questionLabel.setText(q.getQuestionText());
        titleLabel.setText("Питання " + (answeredCount() + 1) + " з " + totalQuestions);

        for (String opt : q.getOptions()) {
            Button btn = new Button(opt);
            btn.getStyleClass().add("action-button");
            btn.setStyle("-fx-background-color: #F5F5F7; -fx-text-fill: #1D1D1F; -fx-min-width: 400;");
            btn.setOnAction(e -> handleAnswer(opt, q.getCorrectAnswer()));
            optionsContainer.getChildren().add(btn);
        }
    }

    private int answeredCount() {
        int count = 0;
        for (int i = 0; i < currentTaskIdx; i++) count += tasks.get(i).getQuestions().size();
        return count + currentQuestionIdx;
    }

    private void handleAnswer(String sel, String cor) {
        if (sel.equalsIgnoreCase(cor)) correctAnswers++;
        currentQuestionIdx++;
        if (currentQuestionIdx >= tasks.get(currentTaskIdx).getQuestions().size()) {
            currentQuestionIdx = 0;
            currentTaskIdx++;
        }
        if (currentTaskIdx < tasks.size()) displayQuestion();
        else showResult();
    }

    private void showResult() {
        optionsContainer.getChildren().clear();
        boolean ok = correctAnswers == totalQuestions;
        questionLabel.setText(ok ? "Результат відмінний!" : "Спробуйте ще раз.");
        
        int xpReward = originalLesson.getId().contains("final") ? 200 : 50;
        resultLabel.setText(ok ? "Ви заробили " + xpReward + " XP!" : "Потрібно 100% правильних відповідей.");

        if (ok && authService != null && originalLesson != null) {
            new UserProgressService(authService.getCurrentUser().getId()).markItemAsCompleted(originalLesson.getId(), xpReward);
        }

        Button btn = new Button("Завершити");
        btn.getStyleClass().add("back-button");
        btn.setOnAction(this::handleBack);
        optionsContainer.getChildren().add(btn);
    }

    @FXML public void handleBack(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/dashboard.fxml"));
            Parent root = loader.load();
            DashboardController ctrl = loader.getController();
            ctrl.setAuthService(authService);
            ctrl.initData();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root, 1300, 900));
        } catch (Exception e) { e.printStackTrace(); }
    }
}
