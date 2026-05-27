package com.languageapp.model;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

public class ModelTest {

    @Test
    public void testCourseCreation() {
        Course course = new Course("en_a1", "English A1", Language.ENGLISH);
        assertEquals("en_a1", course.getId());
        assertEquals(Language.ENGLISH, course.getLanguage());
        assertNotNull(course.getModules());
    }

    @Test
    public void testLessonStructure() {
        Lesson lesson = new Lesson("l1", "Basics", Language.ENGLISH, DifficultyLevel.BEGINNER);
        lesson.setTheory("Sample Theory");
        lesson.setVocabulary(Arrays.asList("word1", "word2"));
        
        assertEquals("Sample Theory", lesson.getTheory());
        assertEquals(2, lesson.getVocabulary().size());
    }

    @Test
    public void testTestTaskAndQuestions() {
        Question q = new Question("Q?", Arrays.asList("A", "B"), "A");
        TestTask task = new TestTask("t1", "Title", Language.ENGLISH, DifficultyLevel.BEGINNER, 
                                     Arrays.asList(q), TaskType.MULTIPLE_CHOICE);
        
        assertEquals(1, task.getQuestions().size());
        assertEquals("A", task.getQuestions().get(0).getCorrectAnswer());
    }
}
