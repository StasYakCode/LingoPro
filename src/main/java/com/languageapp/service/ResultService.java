package com.languageapp.service;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.languageapp.model.TestTask;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.HashMap;
import java.util.Map;

public class ResultService {
    private static final Logger logger = LogManager.getLogger(ResultService.class);

    public void saveTestResult(String userId, String courseId, int score, int totalTasks) {
        try {
            DatabaseReference ref = FirebaseDatabase.getInstance().getReference("results").child(userId).push();
            Map<String, Object> resultData = new HashMap<>();
            resultData.put("courseId", courseId);
            resultData.put("score", score);
            resultData.put("totalTasks", totalTasks);
            resultData.put("timestamp", System.currentTimeMillis());

            ref.setValueAsync(resultData);
            logger.info("Saved test result for user {}: {}/{}", userId, score, totalTasks);
        } catch (Exception e) {
            logger.warn("Could not save test result to Firebase (perhaps not initialized). Simulated save.", e);
        }
    }
}
