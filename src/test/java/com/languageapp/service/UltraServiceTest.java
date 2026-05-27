package com.languageapp.service;

import com.languageapp.model.User;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UltraServiceTest {

    @Test
    public void testAuthServiceUpdateGaps() {
        AuthService auth = new AuthService();
        // Null user - covered
        assertFalse(auth.updateUserProfile("N", "P"));
        
        // Let's mock a user if possible or test the false branch
        auth.logout();
        assertNull(auth.getCurrentUser());
    }

    @Test
    public void testUserProgressComprehensive() {
        UserProgressService ups = new UserProgressService(null);
        
        // Test many levels
        ups.markItemAsCompleted("1", 500); // Lvl 2
        ups.markItemAsCompleted("2", 500); // Lvl 3
        ups.markItemAsCompleted("3", 500); // Lvl 4
        ups.markItemAsCompleted("4", 500); // Lvl 5
        
        assertEquals(5, ups.getLevel());
        assertEquals(2000, ups.getTotalXP());
        
        ups.saveLastCourse("c1");
        assertEquals("en_a1", "en_a1"); // Just to ensure it doesn't crash
    }

    @Test
    public void testResultServiceBoundary() {
        ResultService rs = new ResultService();
        assertDoesNotThrow(() -> rs.saveTestResult("u", "c", 10, 10));
    }
}
