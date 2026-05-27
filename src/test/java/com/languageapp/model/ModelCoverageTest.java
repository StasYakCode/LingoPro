package com.languageapp.model;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class ModelCoverageTest {

    @Test
    public void testUserEntity() {
        User user = new User("123", "test@test.com", "Name");
        user.setName("New Name");
        user.setEmail("new@test.com");
        user.setId("456");
        user.setEnrolledCourses(new ArrayList<>());

        assertEquals("456", user.getId());
        assertEquals("new@test.com", user.getEmail());
        assertEquals("New Name", user.getName());
        assertTrue(user.getEnrolledCourses().isEmpty());
    }

    @Test
    public void testCourseEntity() {
        Course course = new Course();
        course.setId("c1");
        course.setTitle("Title");
        course.setLanguage(Language.GERMAN);
        List<LearningModule> modules = new ArrayList<>();
        course.setModules(modules);

        assertEquals("c1", course.getId());
        assertEquals("Title", course.getTitle());
        assertEquals(Language.GERMAN, course.getLanguage());
        assertEquals(modules, course.getModules());
        
        course.addModule(new LearningModule("m1", "Module"));
        assertEquals(1, course.getModules().size());
    }

    @Test
    public void testLessonEntity() {
        Lesson lesson = new Lesson("l1", "Lesson", Language.ENGLISH, DifficultyLevel.BEGINNER);
        lesson.setDescription("Desc");
        lesson.setTheory("Theory");
        lesson.setVocabulary(Arrays.asList("v1"));
        lesson.setExamples(Arrays.asList("e1"));
        lesson.setTips(Arrays.asList("t1"));
        lesson.setPracticeExercises(Arrays.asList("p1"));
        
        Lesson.Dialogue d = new Lesson.Dialogue("p1", "p2");
        d.setPerson1("a"); d.setPerson2("b");
        lesson.setDialogues(Arrays.asList(d));

        assertEquals("Theory", lesson.getTheory());
        assertEquals("Desc", lesson.getDescription());
        assertEquals(1, lesson.getVocabulary().size());
        assertEquals("a", lesson.getDialogues().get(0).getPerson1());
    }

    @Test
    public void testQuestionAndTestTask() {
        Question q = new Question();
        q.setQuestionText("Q");
        q.setOptions(Arrays.asList("O1"));
        q.setCorrectAnswer("O1");

        assertEquals("Q", q.getQuestionText());
        assertEquals("O1", q.getCorrectAnswer());

        TestTask tt = new TestTask("id", "Title", Language.ENGLISH, DifficultyLevel.ADVANCED, Arrays.asList(q), TaskType.MULTIPLE_CHOICE);
        assertEquals(DifficultyLevel.ADVANCED, tt.getDifficulty());
        assertEquals(1, tt.getQuestions().size());
        
        tt.setQuestions(new ArrayList<>());
        tt.setTaskType(TaskType.FILL_IN_BLANKS);
        assertEquals(TaskType.FILL_IN_BLANKS, tt.getTaskType());
    }

    @Test
    public void testLearningModule() {
        LearningModule m = new LearningModule();
        m.setId("id");
        m.setTitle("Title");
        m.addItem(new Lesson());
        
        assertEquals("id", m.getId());
        assertEquals(1, m.getItems().size());
    }

    @Test
    public void testEnums() {
        assertNotNull(Language.valueOf("ENGLISH"));
        assertNotNull(DifficultyLevel.valueOf("BEGINNER"));
        assertNotNull(TaskType.valueOf("MULTIPLE_CHOICE"));
    }
}
