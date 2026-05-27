package com.languageapp.model;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class UltraModelTest {

    @Test
    public void testUserSettersGetters() {
        User u = new User("1", "e", "n");
        u.setId("2"); u.setEmail("e2"); u.setName("n2");
        List<Course> lc = new ArrayList<>(); u.setEnrolledCourses(lc);
        assertEquals("2", u.getId()); assertEquals("e2", u.getEmail());
        assertEquals("n2", u.getName()); assertEquals(lc, u.getEnrolledCourses());
    }

    @Test
    public void testCourseFullCoverage() {
        Course c = new Course();
        c.setId("id"); c.setTitle("T"); c.setLanguage(Language.ENGLISH);
        List<LearningModule> lm = new ArrayList<>(); c.setModules(lm);
        assertEquals("id", c.getId()); assertEquals("T", c.getTitle());
        assertEquals(Language.ENGLISH, c.getLanguage()); assertEquals(lm, c.getModules());
        c.addModule(new LearningModule("m", "M"));
    }

    @Test
    public void testLessonFullCoverage() {
        Lesson l = new Lesson();
        l.setId("i"); l.setTitle("T"); l.setLanguage(Language.GERMAN);
        l.setDifficulty(DifficultyLevel.ADVANCED);
        l.setDescription("D"); l.setTheory("Th");
        l.setVocabulary(new ArrayList<>()); l.setExamples(new ArrayList<>());
        l.setTips(new ArrayList<>()); l.setPracticeExercises(new ArrayList<>());
        l.setDialogues(new ArrayList<>()); l.setTest(new TestTask("t", "T", null, null, null, null));
        
        assertEquals("i", l.getId()); assertEquals("D", l.getDescription());
        assertNotNull(l.getVocabulary()); assertNotNull(l.getTest());
    }

    @Test
    public void testLearningModuleFullCoverage() {
        LearningModule m = new LearningModule();
        m.setId("id"); m.setTitle("title");
        List<LearningItem> items = new ArrayList<>(); m.setItems(items);
        assertEquals("id", m.getId()); assertEquals("title", m.getTitle());
        assertEquals(items, m.getItems());
        m.addItem(new Lesson());
    }

    @Test
    public void testTestTaskAndQuestion() {
        Question q = new Question("Q", Arrays.asList("O"), "C");
        q.setQuestionText("Q2"); q.setOptions(Arrays.asList("O2")); q.setCorrectAnswer("C2");
        assertEquals("Q2", q.getQuestionText());
        
        TestTask tt = new TestTask("id", "T", null, null, Arrays.asList(q), TaskType.MULTIPLE_CHOICE);
        tt.setQuestions(new ArrayList<>()); tt.setTaskType(TaskType.FILL_IN_BLANKS);
        assertEquals(TaskType.FILL_IN_BLANKS, tt.getTaskType());
    }
}
