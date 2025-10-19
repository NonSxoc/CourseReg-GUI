package com.example.reg.repository;

import com.example.reg.model.User;
import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.nio.file.*;
import java.util.*;

public class FileUserRepository implements UserRepository {
    private final Path file = Paths.get(System.getProperty("user.home"), ".coursereg", "users.json");
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private final Map<String, User> store = new LinkedHashMap<>();
    private User current;

    public FileUserRepository() {
        load();
    }

    private void load() {
        try {
            if (Files.notExists(file)) {
                Files.createDirectories(file.getParent());
                persist();
                return;
            }
            try (Reader r = Files.newBufferedReader(file)) {
                Type t = new TypeToken<LinkedHashMap<String, User>>(){}.getType();
                Map<String, User> data = gson.fromJson(r, t);
                if (data != null) store.putAll(data);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void persist() {
        try (Writer w = Files.newBufferedWriter(file)) {
            gson.toJson(store, w);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override public Optional<User> findByUsername(String username) {
        return Optional.ofNullable(store.get(username.toLowerCase()));
    }

    @Override public void save(User user) {
        store.put(user.getUsername().toLowerCase(), user);
        persist();
    }

    @Override public boolean exists(String username) {
        return store.containsKey(username.toLowerCase());
    }

    @Override public void updatePasswordHash(String username, String newHash) {
        var key = username.toLowerCase();
        var u = store.get(key);
        if (u == null) throw new IllegalArgumentException("User not found");
        store.put(key, new User(u.getUsername(), newHash, u.getStudentId(), u.getFullName()));
        
        store.get(key).setEnrolledCodes(u.getEnrolledCodes());
        persist();
    }

    @Override public Optional<User> getCurrent() { return Optional.ofNullable(current); }
    @Override public void setCurrent(User user) { this.current = user; }

    @Override public void updateEnrolled(String username, Collection<String> codes) {
        var u = store.get(username.toLowerCase());
        if (u == null) throw new IllegalArgumentException("User not found");
        u.setEnrolledCodes(codes);
        persist();
    }
}
