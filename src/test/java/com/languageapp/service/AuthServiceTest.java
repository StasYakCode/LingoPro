package com.languageapp.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AuthServiceTest {

    @Test
    public void testAuthServiceInitialization() {
        AuthService authService = new AuthService();
        assertNull(authService.getCurrentUser(), "На початку користувач має бути null");
    }

    @Test
    public void testLogout() {
        AuthService authService = new AuthService();
        authService.logout();
        assertNull(authService.getCurrentUser(), "Після виходу користувач має бути null");
    }
}
