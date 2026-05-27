package com.languageapp.service;

import com.languageapp.model.Course;
import com.languageapp.model.Language;
import com.languageapp.model.LearningModule;
import com.languageapp.model.Lesson;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class ServiceCoverageTest {

    @Test
    public void testCourseServiceUtilityMethods() {
        CourseService cs = new CourseService();
        Course c = new Course("c1", "T", Language.ENGLISH);
        LearningModule m = new LearningModule("m1", "M");
        m.addItem(new Lesson("l1", "L", Language.ENGLISH, null));
        c.addModule(m);

        List<com.languageapp.model.LearningItem> items = cs.getAllItemsFromCourse(c);
        assertEquals(1, items.size());
        assertEquals("l1", items.get(0).getId());
        
        assertNotNull(cs.getObservableCourses());
    }

    @Test
    public void testAuthServiceBasic() {
        AuthService auth = new AuthService();
        assertNull(auth.getCurrentUser());
        
        // Test failing cases (because real HTTP will fail in unit test)
        assertFalse(auth.loginWithEmail("", ""));
        assertFalse(auth.registerUser(null, null, null));
        assertFalse(auth.updateUserProfile("Name", "pass"));
    }

    @Test
    public void testUserProgressXPLogic() {
        UserProgressService ups = new UserProgressService(null);
        ups.saveLastCourse("course_123");
        assertEquals("course_123", ups.getLastCourseId());
        
        // Initial state
        assertEquals(0, ups.getTotalXP());
        assertEquals(1, ups.getLevel());
        
        // Massive XP boost
        ups.markItemAsCompleted("item1", 1000);
        assertEquals(1000, ups.getTotalXP());
        assertEquals(3, ups.getLevel()); // (1000/500) + 1 = 3
    }
}
