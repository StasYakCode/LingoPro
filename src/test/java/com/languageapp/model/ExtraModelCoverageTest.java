package com.languageapp.model;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

public class ExtraModelCoverageTest {

    @Test
    public void testExerciseModel() {
        Exercise ex = new Exercise("e1", "Ex", Language.ENGLISH, DifficultyLevel.BEGINNER, "Instruct", "Res");
        ex.setInstructions("New Inst");
        ex.setExpectedResult("New Res");
        assertEquals("New Inst", ex.getInstructions());
        assertEquals("New Res", ex.getExpectedResult());
    }

    @Test
    public void testVocabularyItemModel() {
        VocabularyItem vi = new VocabularyItem("v1", "Voc", Language.GERMAN, DifficultyLevel.ADVANCED, "Word", "Transl", "Ex");
        vi.setWord("W2");
        vi.setTranslation("T2");
        vi.setExampleSentence("E2");
        assertEquals("W2", vi.getWord());
        assertEquals("T2", vi.getTranslation());
        assertEquals("E2", vi.getExampleSentence());
    }

    @Test
    public void testLessonDialogueCoverage() {
        Lesson.Dialogue d = new Lesson.Dialogue("p1", "p2");
        d.setPerson1("A");
        d.setPerson2("B");
        assertEquals("A", d.getPerson1());
        assertEquals("B", d.getPerson2());
    }

    @Test
    public void testLearningItemAbstract() {
        // Тестуємо через анонімний клас, щоб покрити LearningItem
        LearningItem item = new LearningItem("id", "Title", Language.ENGLISH, DifficultyLevel.BEGINNER) {};
        item.setId("newId");
        item.setTitle("newTitle");
        item.setLanguage(Language.GERMAN);
        item.setDifficulty(DifficultyLevel.ADVANCED);
        
        assertEquals("newId", item.getId());
        assertEquals("newTitle", item.getTitle());
        assertEquals(Language.GERMAN, item.getLanguage());
        assertEquals(DifficultyLevel.ADVANCED, item.getDifficulty());
    }

    @Test
    public void testAllEnums() {
        for (Language l : Language.values()) assertNotNull(l);
        for (DifficultyLevel d : DifficultyLevel.values()) assertNotNull(d);
        for (TaskType t : TaskType.values()) assertNotNull(t);
    }
}
