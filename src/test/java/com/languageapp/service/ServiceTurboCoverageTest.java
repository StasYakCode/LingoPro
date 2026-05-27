package com.languageapp.service;

import com.languageapp.model.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

public class ServiceTurboCoverageTest {

    @Test
    public void testTestServiceFullLogic() {
        TestService ts = new TestService();
        
        Question q1 = new Question("Q1", Arrays.asList("A", "B"), "A");
        Question q2 = new Question("Q2", Arrays.asList("X", "Y"), "B"); // Correct is B
        
        TestTask task1 = new TestTask("t1", "Title", Language.ENGLISH, DifficultyLevel.BEGINNER, Arrays.asList(q1, q2), TaskType.MULTIPLE_CHOICE);
        
        // Scenario 1: One correct, one wrong -> Task is false
        Map<TestTask, List<String>> answers = new HashMap<>();
        answers.put(task1, Arrays.asList("A", "X")); 
        Map<TestTask, Boolean> results = ts.evaluateTest(Arrays.asList(task1), answers);
        assertFalse(results.get(task1));
        
        // Scenario 2: Both correct -> Task is true
        answers.put(task1, Arrays.asList("A", "B"));
        results = ts.evaluateTest(Arrays.asList(task1), answers);
        assertTrue(results.get(task1));
        
        // Scenario 3: Null answers list
        answers.put(task1, null);
        results = ts.evaluateTest(Arrays.asList(task1), answers);
        assertFalse(results.get(task1));

        // Scenario 4: Answers list too short
        answers.put(task1, Arrays.asList("A"));
        results = ts.evaluateTest(Arrays.asList(task1), answers);
        assertFalse(results.get(task1));
    }

    @Test
    public void testCourseServiceDeepNavigation() {
        CourseService cs = new CourseService();
        
        Course c = new Course("c", "T", Language.ENGLISH);
        LearningModule m1 = new LearningModule("m1", "M1");
        LearningModule m2 = new LearningModule("m2", "M2");
        
        m1.setItems(Arrays.asList(new Lesson("l1", "L1", null, null)));
        m2.setItems(null); // Edge case
        
        c.setModules(Arrays.asList(m1, m2));
        
        List<LearningItem> items = cs.getAllItemsFromCourse(c);
        assertEquals(1, items.size());
        
        // Null course
        assertTrue(cs.getAllItemsFromCourse(null).isEmpty());
    }

    @Test
    public void testUserProgressServiceAccumulation() {
        UserProgressService ups = new UserProgressService(null);
        
        // Level 1: 0-499
        assertEquals(1, ups.getLevel());
        
        // Add 500 -> Level 2
        ups.markItemAsCompleted("item1", 500);
        assertEquals(2, ups.getLevel());
        assertEquals(500, ups.getTotalXP());
        
        // Add another 500 -> Level 3
        ups.markItemAsCompleted("item2", 500);
        assertEquals(3, ups.getLevel());
        assertEquals(1000, ups.getTotalXP());
        
        assertTrue(ups.isItemCompleted("item1"));
        assertTrue(ups.isItemCompleted("item2"));
        assertEquals(2, ups.getCompletedItems().size());
    }

    @Test
    public void testAuthServiceProfileUpdateNoUser() {
        AuthService auth = new AuthService();
        // Should return false because currentUser is null
        assertFalse(auth.updateUserProfile("New Name", "newPass"));
    }

    @Test
    public void testResultServiceResilience() {
        ResultService rs = new ResultService();
        // Testing that it doesn't crash when inputs are varied
        assertDoesNotThrow(() -> rs.saveTestResult(null, null, 0, 0));
        assertDoesNotThrow(() -> rs.saveTestResult("user", "course", -1, 100));
    }
}
