package com.languageapp.service;

import com.google.firebase.database.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class UserProgressService {
    private static final Logger logger = LogManager.getLogger(UserProgressService.class);
    private String userId;
    private Set<String> completedItemsCache = new HashSet<>();
    private long totalXPCache = 0;
    private String lastCourseIdCache = null;

    public UserProgressService(String userId) {
        this.userId = userId;
        if (userId != null) {
            loadProgress();
        }
    }

    private void loadProgress() {
        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("user_progress").child(userId);
        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                completedItemsCache.clear();
                if (snapshot.hasChild("completed_items")) {
                    for (DataSnapshot item : snapshot.child("completed_items").getChildren()) {
                        completedItemsCache.add(item.getValue(String.class));
                    }
                }
                totalXPCache = snapshot.hasChild("xp") ? snapshot.child("xp").getValue(Long.class) : 0;
                lastCourseIdCache = snapshot.hasChild("last_course_id") ? snapshot.child("last_course_id").getValue(String.class) : null;
            }
            @Override public void onCancelled(DatabaseError error) {}
        });
    }

    public void markItemAsCompleted(String itemId, int xpReward) {
        completedItemsCache.add(itemId);
        totalXPCache += xpReward;

        if (userId != null) {
            DatabaseReference ref = FirebaseDatabase.getInstance().getReference("user_progress").child(userId);
            ref.child("completed_items").setValueAsync(new ArrayList<>(completedItemsCache));
            ref.child("xp").setValueAsync(totalXPCache);
        }
    }

    public void saveLastCourse(String courseId) {
        lastCourseIdCache = courseId;
        if (userId != null) {
            DatabaseReference ref = FirebaseDatabase.getInstance().getReference("user_progress").child(userId);
            ref.child("last_course_id").setValueAsync(courseId);
        }
    }

    public boolean isItemCompleted(String itemId) { return completedItemsCache.contains(itemId); }
    public Set<String> getCompletedItems() { return completedItemsCache; }
    public long getTotalXP() { return totalXPCache; }
    public int getLevel() { return (int) (totalXPCache / 500) + 1; }
    public String getLastCourseId() { return lastCourseIdCache; }
}
