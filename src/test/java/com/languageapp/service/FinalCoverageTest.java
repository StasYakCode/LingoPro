package com.languageapp.service;

import com.languageapp.model.Question;
import com.languageapp.model.TestTask;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

public class FinalCoverageTest {

    @Test
    public void testTestServiceLogic() {
        TestService ts = new TestService();
        Question q1 = new Question("Q1", Arrays.asList("A", "B"), "A");
        TestTask task1 = new TestTask("t1", "Title", null, null, Arrays.asList(q1), null);
        
        Map<TestTask, List<String>> userAnswers = new HashMap<>();
        userAnswers.put(task1, Arrays.asList("A"));
        
        Map<TestTask, Boolean> results = ts.evaluateTest(Arrays.asList(task1), userAnswers);
        assertTrue(results.get(task1));
        assertEquals(1, ts.calculateScore(results));
        
        // Wrong answer
        userAnswers.put(task1, Arrays.asList("B"));
        results = ts.evaluateTest(Arrays.asList(task1), userAnswers);
        assertFalse(results.get(task1));
        assertEquals(0, ts.calculateScore(results));
    }

    @Test
    public void testResultServiceSafeExecution() {
        ResultService rs = new ResultService();
        // Should not throw exceptions even if Firebase is null
        assertDoesNotThrow(() -> rs.saveTestResult("u1", "c1", 10, 10));
    }
    
    @Test
    public void testFirebaseServiceSafeInit() {
        // Should handle cases where file is missing without crashing
        assertDoesNotThrow(() -> FirebaseService.initialize());
    }
}
