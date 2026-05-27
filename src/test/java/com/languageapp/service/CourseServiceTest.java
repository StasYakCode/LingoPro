package com.languageapp.service;

import com.languageapp.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CourseServiceTest {

    private CourseService courseService;

    @BeforeEach
    void setUp() {
        // Ініціалізуємо сервіс перед кожним тестом
        courseService = new CourseService();
    }

    @Test
    void testGetObservableCourses_InitiallyEmpty() {
        // Перевіряємо, що список ініціалізується і спочатку порожній
        assertNotNull(courseService.getObservableCourses(), "Список курсів не повинен бути null");
        assertTrue(courseService.getObservableCourses().isEmpty(), "Спочатку список курсів має бути порожнім");
    }

    @Test
    void testGetAllItemsFromCourse_WithValidData() {
        // 1. Підготовка даних (Arrange)
        Course course = new Course("en_a1", "English Basics", Language.ENGLISH);
        LearningModule module1 = new LearningModule("m1", "Module 1");

        Lesson lesson1 = new Lesson("l1", "Lesson 1", Language.ENGLISH, DifficultyLevel.BEGINNER);
        Lesson lesson2 = new Lesson("l2", "Lesson 2", Language.ENGLISH, DifficultyLevel.BEGINNER);

        // Зв'язуємо об'єкти
        module1.addItem(lesson1);
        module1.addItem(lesson2);
        course.addModule(module1);

        // 2. Виконання дії (Act)
        List<LearningItem> items = courseService.getAllItemsFromCourse(course);

        // 3. Перевірка результату (Assert)
        assertNotNull(items, "Список елементів не повинен бути null");
        assertEquals(2, items.size(), "Список повинен містити 2 елементи");
        assertTrue(items.contains(lesson1), "Список повинен містити lesson1");
        assertTrue(items.contains(lesson2), "Список повинен містити lesson2");
    }

    @Test
    void testGetAllItemsFromCourse_NullCourse() {
        // Перевіряємо, як метод реагує на null (щоб уникнути NullPointerException)
        List<LearningItem> items = courseService.getAllItemsFromCourse(null);

        assertNotNull(items, "Навіть для null-курсу має повертатися порожній список, а не null");
        assertTrue(items.isEmpty(), "Список має бути порожнім");
    }

    @Test
    void testGetAllItemsFromCourse_CourseWithNoModules() {
        // Перевіряємо курс, у якому ще немає створених модулів
        Course emptyCourse = new Course("de_a1", "German", Language.GERMAN);

        List<LearningItem> items = courseService.getAllItemsFromCourse(emptyCourse);

        assertNotNull(items);
        assertTrue(items.isEmpty(), "Для курсу без модулів список елементів має бути порожнім");
    }

    @Test
    void testGetAllItemsFromCourse_ModuleWithNoItems() {
        // Перевіряємо курс, де модуль є, але уроків у ньому ще немає
        Course course = new Course("en_a2", "English Pro", Language.ENGLISH);
        LearningModule emptyModule = new LearningModule("m1", "Empty Module");
        course.addModule(emptyModule);

        List<LearningItem> items = courseService.getAllItemsFromCourse(course);

        assertNotNull(items);
        assertTrue(items.isEmpty(), "Якщо в модулі немає уроків, загальний список має бути порожнім");
    }
}