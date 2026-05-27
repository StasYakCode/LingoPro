package com.languageapp.controller;

import com.languageapp.model.*;
import com.languageapp.service.*;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class DashboardController {

    @FXML private Label welcomeLabel, statsLessonsLabel, statsTestsLabel, settingsStatusLabel;
    @FXML private StackPane contentStack;
    @FXML private VBox dashboardView, coursesView, settingsView;
    @FXML private Button navDashboard, navCourses, navSettings;
    @FXML private ListView<LearningItem> recentItemsListView;
    @FXML private TilePane coursesTilePane;
    @FXML private ComboBox<Language> languageComboBox;
    @FXML private TextField settingsNameField, settingsEmailField;
    @FXML private PasswordField settingsPasswordField;

    private AuthService authService;
    private CourseService courseService = new CourseService();
    private UserProgressService progressService;
    private Course selectedCourse;

    public void setAuthService(AuthService authService) {
        this.authService = authService;
        if (authService != null && authService.getCurrentUser() != null) {
            User user = authService.getCurrentUser();
            this.progressService = new UserProgressService(user.getId());
            settingsNameField.setText(user.getName());
            settingsEmailField.setText(user.getEmail());
            welcomeLabel.setText("Привіт, " + user.getName() + "!");
        }
    }

    public void initData() {
        languageComboBox.setItems(FXCollections.observableArrayList(Language.values()));
        languageComboBox.setValue(Language.ENGLISH);
        languageComboBox.setOnAction(e -> renderCourseCatalog());
        
        courseService.loadCourses(loadedCourses -> {
            renderCourseCatalog();
            updateStats();
            
            // ЛОГІКА ОСТАННЬОГО КУРСУ
            if (progressService != null && progressService.getLastCourseId() != null) {
                String lastId = progressService.getLastCourseId();
                this.selectedCourse = loadedCourses.stream()
                        .filter(c -> c.getId().equals(lastId))
                        .findFirst().orElse(loadedCourses.isEmpty() ? null : loadedCourses.get(0));
            } else if (!loadedCourses.isEmpty()) {
                this.selectedCourse = loadedCourses.get(0);
            }

            if (selectedCourse != null) {
                updateRecentItemsList(courseService.getAllItemsFromCourse(selectedCourse));
            }
        });
    }

    @FXML public void showDashboardView() { switchView(dashboardView, navDashboard); initData(); }
    @FXML public void showCoursesView() { switchView(coursesView, navCourses); }
    @FXML public void showSettingsView() { switchView(settingsView, navSettings); updateStats(); }

    private void switchView(VBox view, Button navBtn) {
        dashboardView.setVisible(false); coursesView.setVisible(false); settingsView.setVisible(false);
        view.setVisible(true);
        navDashboard.getStyleClass().remove("nav-button-active");
        navCourses.getStyleClass().remove("nav-button-active");
        navSettings.getStyleClass().remove("nav-button-active");
        navBtn.getStyleClass().add("nav-button-active");
    }

    private void renderCourseCatalog() {
        coursesTilePane.getChildren().clear();
        Language selectedLang = languageComboBox.getValue();
        courseService.getObservableCourses().stream()
                .filter(c -> c.getLanguage() == selectedLang)
                .forEach(course -> coursesTilePane.getChildren().add(createCourseCard(course)));
    }

    private VBox createCourseCard(Course course) {
        VBox card = new VBox(15); card.getStyleClass().addAll("card", "catalog-card");
        Label title = new Label(course.getTitle()); title.getStyleClass().add("card-title");
        List<LearningItem> items = courseService.getAllItemsFromCourse(course);
        long completed = items.stream().filter(i -> progressService != null && progressService.isItemCompleted(i.getId())).count();
        double progress = items.isEmpty() ? 0 : (double) completed / items.size();
        ProgressBar pb = new ProgressBar(progress); pb.setMaxWidth(Double.MAX_VALUE);
        Button openBtn = new Button("Обрати курс"); openBtn.getStyleClass().add("action-button");
        openBtn.setOnAction(e -> { 
            this.selectedCourse = course; 
            if (progressService != null) progressService.saveLastCourse(course.getId()); // ЗБЕРІГАЄМО ВИБІР
            updateRecentItemsList(items); 
            showDashboardView(); 
        });
        card.getChildren().addAll(title, pb, openBtn);
        return card;
    }

    private void updateRecentItemsList(List<LearningItem> allItems) {
        List<LearningItem> visibleItems = new ArrayList<>();
        boolean allFinished = true;
        for (LearningItem item : allItems) {
            boolean done = progressService != null && progressService.isItemCompleted(item.getId());
            visibleItems.add(item);
            if (!done) { allFinished = false; break; }
        }
        if (allFinished && !allItems.isEmpty()) welcomeLabel.setText("Курс завершено! 🎉");
        recentItemsListView.setItems(FXCollections.observableArrayList(visibleItems));
        recentItemsListView.setCellFactory(lv -> new ListCell<>() {
            @Override protected void updateItem(LearningItem item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) setText(null);
                else setText((progressService.isItemCompleted(item.getId()) ? "✅ " : "⚡ ") + item.getTitle());
            }
        });
    }

    private void updateStats() {
        if (progressService == null) return;
        statsLessonsLabel.setText(String.valueOf(progressService.getCompletedItems().size()));
        statsTestsLabel.setText("Level " + progressService.getLevel() + " (" + progressService.getTotalXP() + " XP)");
    }

    @FXML public void handleStartItem(ActionEvent event) {
        LearningItem sel = recentItemsListView.getSelectionModel().getSelectedItem();
        if (sel instanceof Lesson) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/lesson_view.fxml"));
                Parent root = loader.load();
                LessonController ctrl = loader.getController();
                ctrl.initData((Lesson) sel, authService);
                ((Stage)((Node)event.getSource()).getScene().getWindow()).setScene(new Scene(root, 1300, 900));
            } catch (Exception e) { e.printStackTrace(); }
        }
    }

    @FXML public void handleLogout(ActionEvent event) {
        if (authService != null) authService.logout();
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/fxml/login.fxml"));
            ((Stage)((Node)event.getSource()).getScene().getWindow()).setScene(new Scene(root, 600, 400));
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML public void handleSaveSettings(ActionEvent event) {
        if (authService.updateUserProfile(settingsNameField.getText(), settingsPasswordField.getText())) {
            settingsStatusLabel.setText("Дані оновлено!");
        }
    }
}
