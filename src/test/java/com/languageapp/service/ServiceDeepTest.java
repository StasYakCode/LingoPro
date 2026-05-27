package com.languageapp.service;

import com.languageapp.model.*;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

public class ServiceDeepTest {

    @Test
    public void testCourseServiceEdgeCases() {
        CourseService cs = new CourseService();
        // Використовуємо існуючий метод getObservableCourses()
        assertNotNull(cs.getObservableCourses());
        
        // Test with empty/null course
        assertTrue(cs.getAllItemsFromCourse(null).isEmpty());
        
        Course emptyCourse = new Course("id", "Title", Language.ENGLISH);
        assertTrue(cs.getAllItemsFromCourse(emptyCourse).isEmpty());
    }

    @Test
    public void testTestServiceLogicComplex() {
        TestService ts = new TestService();
        
        // Empty inputs
        assertTrue(ts.evaluateTest(new ArrayList<>(), new HashMap<>()).isEmpty());
        assertEquals(0, ts.calculateScore(new HashMap<>()));
        
        // Single correct question in task
        Question q = new Question("Q", Arrays.asList("A"), "A");
        TestTask task = new TestTask("t", "T", null, null, Arrays.asList(q), null);
        Map<TestTask, java.util.List<String>> answers = new HashMap<>();
        answers.put(task, Arrays.asList("A"));
        
        Map<TestTask, Boolean> results = ts.evaluateTest(Arrays.asList(task), answers);
        assertTrue(results.get(task));
    }

    @Test
    public void testUserProgressServiceLevelBoundaries() {
        UserProgressService ups = new UserProgressService(null);
        
        // Exactly on the boundary
        ups.markItemAsCompleted("l1", 499);
        assertEquals(1, ups.getLevel());
        
        ups.markItemAsCompleted("l2", 1);
        assertEquals(2, ups.getLevel()); // 500 XP = Level 2
    }

    @Test
    public void testAuthServiceFailures() {
        AuthService auth = new AuthService();
        assertFalse(auth.loginWithEmail("fail@test.com", "wrong"));
    }
}
