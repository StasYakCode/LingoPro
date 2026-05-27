package com.languageapp.service;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.InputStream;
import java.util.Properties;

public class FirebaseService {
    private static final Logger logger = LogManager.getLogger(FirebaseService.class);
    private static boolean initialized = false;

    public static void initialize() {
        if (initialized) return;
        try {
            Properties prop = new Properties();
            prop.load(FirebaseService.class.getResourceAsStream("/config.properties"));
            
            InputStream serviceAccount = FirebaseService.class.getResourceAsStream("/firebase-service-account.json");
            
            if (serviceAccount == null) {
                logger.error("firebase-service-account.json not found!");
                return;
            }

            FirebaseOptions options = FirebaseOptions.builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .setDatabaseUrl(prop.getProperty("firebase.database.url"))
                    .build();

            FirebaseApp.initializeApp(options);
            initialized = true;
            logger.info("Firebase initialized successfully.");
        } catch (Exception e) {
            logger.error("Error initializing Firebase", e);
        }
    }
}
