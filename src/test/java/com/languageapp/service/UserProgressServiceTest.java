package com.languageapp.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserProgressServiceTest {

    private UserProgressService service;

    @BeforeEach
    void setUp() {
        // Геніальний трюк: передаємо null, щоб відключити реальні запити до Firebase
        // Це дозволяє ізольовано протестувати математику (XP, рівні) в пам'яті
        service = new UserProgressService(null);
    }

    @Test
    void testInitialState() {
        // Перевіряємо, що новий користувач починає з нуля
        assertEquals(0, service.getTotalXP(), "Стартовий XP має бути 0");
        assertEquals(1, service.getLevel(), "Стартовий рівень має бути 1");
        assertNull(service.getLastCourseId(), "Останній курс має бути null");
        assertTrue(service.getCompletedItems().isEmpty(), "Список пройденого має бути порожнім");
        assertFalse(service.isItemCompleted("lesson_1"), "Урок не має бути пройденим");
    }

    @Test
    void testMarkItemAsCompleted() {
        // Виконуємо дію
        service.markItemAsCompleted("lesson_1", 50);

        // Перевіряємо, що дані успішно додалися в кеш
        assertTrue(service.isItemCompleted("lesson_1"), "Урок має фіксуватися як пройдений");
        assertEquals(50, service.getTotalXP(), "XP має збільшитися на 50");
        assertEquals(1, service.getCompletedItems().size(), "У списку має бути 1 елемент");
    }

    @Test
    void testLevelCalculation() {
        // Перевіряємо логіку: (totalXP / 500) + 1

        // Початковий рівень (0 XP)
        assertEquals(1, service.getLevel(), "0 XP = 1 рівень");

        // 499 XP (все ще 1 рівень)
        service.markItemAsCompleted("l1", 499);
        assertEquals(1, service.getLevel(), "499 XP = 1 рівень");

        // 500 XP (рівно на перехід)
        service.markItemAsCompleted("l2", 1); // 499 + 1 = 500
        assertEquals(2, service.getLevel(), "500 XP = 2 рівень");

        // Великий стрибок: +1000 XP (разом 1500 XP)
        service.markItemAsCompleted("l3", 1000);
        assertEquals(4, service.getLevel(), "1500 XP = 4 рівень");
    }

    @Test
    void testSaveLastCourse() {
        // Перевіряємо кешування останнього відкритого курсу
        service.saveLastCourse("de_a2");
        assertEquals("de_a2", service.getLastCourseId(), "ID останнього курсу має зберігатися");
    }
}