package com.languageapp.service;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.UserRecord;
import com.languageapp.model.User;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Properties;

public class AuthService {
    private static final Logger logger = LogManager.getLogger(AuthService.class);
    private String signInUrl;
    private User currentUser;

    public AuthService() {
        try {
            Properties prop = new Properties();
            prop.load(getClass().getResourceAsStream("/config.properties"));
            this.signInUrl = "https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key=" + prop.getProperty("firebase.web.api.key");
        } catch (Exception e) { logger.error("Config load error", e); }
    }

    public boolean registerUser(String email, String password, String name) {
        try {
            UserRecord.CreateRequest request = new UserRecord.CreateRequest().setEmail(email).setPassword(password).setDisplayName(name);
            FirebaseAuth.getInstance().createUser(request);
            return true;
        } catch (Exception e) { return false; }
    }

    public boolean loginWithEmail(String email, String password) {
        try {
            HttpClient client = HttpClient.newHttpClient();
            JsonObject json = new JsonObject();
            json.addProperty("email", email);
            json.addProperty("password", password);
            json.addProperty("returnSecureToken", true);

            HttpRequest request = HttpRequest.newBuilder().uri(URI.create(signInUrl)).header("Content-Type", "application/json").POST(HttpRequest.BodyPublishers.ofString(json.toString())).build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                JsonObject res = JsonParser.parseString(response.body()).getAsJsonObject();
                this.currentUser = new User(res.get("localId").getAsString(), email, res.has("displayName") ? res.get("displayName").getAsString() : "User");
                return true;
            }
            return false;
        } catch (Exception e) { return false; }
    }

    public boolean updateUserProfile(String newName, String newPassword) {
        if (currentUser == null) return false;
        try {
            UserRecord.UpdateRequest request = new UserRecord.UpdateRequest(currentUser.getId());
            if (newName != null && !newName.isEmpty()) { request.setDisplayName(newName); currentUser.setName(newName); }
            if (newPassword != null && !newPassword.isEmpty()) request.setPassword(newPassword);
            FirebaseAuth.getInstance().updateUser(request);
            return true;
        } catch (Exception e) { return false; }
    }

    public void logout() { currentUser = null; }
    public User getCurrentUser() { return currentUser; }
}
