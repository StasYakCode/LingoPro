package com.languageapp.service;

import com.languageapp.model.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

public class FinalTurboCoverageTest {

    @Test
    public void testTestServiceEvaluation() {
        TestService ts = new TestService();
        Question q = new Question("Q", Arrays.asList("A"), "A");
        TestTask task = new TestTask("t", "T", Language.ENGLISH, DifficultyLevel.BEGINNER, Arrays.asList(q), TaskType.MULTIPLE_CHOICE);
        
        // Correct answer
        Map<TestTask, List<String>> userAns = new HashMap<>();
        userAns.put(task, Arrays.asList("A"));
        assertTrue(ts.evaluateTest(Arrays.asList(task), userAns).get(task));

        // Incorrect answer
        userAns.put(task, Arrays.asList("B"));
        assertFalse(ts.evaluateTest(Arrays.asList(task), userAns).get(task));

        // Missing answer
        userAns.clear();
        assertFalse(ts.evaluateTest(Arrays.asList(task), userAns).get(task));
    }

    @Test
    public void testAuthServiceAdvanced() {
        AuthService auth = new AuthService();
        // Triggering config loading and fail cases
        assertFalse(auth.loginWithEmail("invalid", "invalid"));
        assertFalse(auth.registerUser("inv", "inv", "inv"));
        assertNull(auth.getCurrentUser());
        
        auth.logout();
        assertNull(auth.getCurrentUser());
    }

    @Test
    public void testCourseServiceDataIntegrity() {
        CourseService cs = new CourseService();
        Course c = new Course("c", "T", Language.GERMAN);
        c.setModules(new ArrayList<>());
        
        List<LearningItem> items = cs.getAllItemsFromCourse(c);
        assertNotNull(items);
        assertEquals(0, items.size());
    }
}
