package com.languageapp.service;

import com.languageapp.model.Question;
import com.languageapp.model.TestTask;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TestService {

    /**
     * Evaluates a single task. A task is considered correct only if all its questions are answered correctly.
     * Note: This is a simplified version. For a more granular result, we could return Map<Question, Boolean>.
     */
    public Map<TestTask, Boolean> evaluateTest(List<TestTask> tasks, Map<TestTask, List<String>> userAnswers) {
        Map<TestTask, Boolean> results = new HashMap<>();
        for (TestTask task : tasks) {
            List<String> answers = userAnswers.get(task);
            List<Question> questions = task.getQuestions();
            
            boolean allCorrect = true;
            if (answers == null || questions == null || answers.size() < questions.size()) {
                allCorrect = false;
            } else {
                for (int i = 0; i < questions.size(); i++) {
                    Question q = questions.get(i);
                    String userAnswer = answers.get(i);
                    if (userAnswer == null || !userAnswer.trim().equalsIgnoreCase(q.getCorrectAnswer().trim())) {
                        allCorrect = false;
                        break;
                    }
                }
            }
            results.put(task, allCorrect);
        }
        return results;
    }

    public int calculateScore(Map<TestTask, Boolean> results) {
        int score = 0;
        for (Boolean isCorrect : results.values()) {
            if (Boolean.TRUE.equals(isCorrect)) {
                score++;
            }
        }
        return score;
    }
}
