package com.example.reg.repository;

import com.example.reg.model.User;
import java.util.*;

public class InMemoryUserRepository implements UserRepository {
    private final Map<String, User> store = new HashMap<>();
    private User current;
    public InMemoryUserRepository() {
        store.put("demo", new User(
            "demo",
            "03ac674216f3e15c761ee1a5e255f067953623c8b388b4459e13f978d7c846f4",
            "650001",
            "Demo Student"
        ));
    }

    @Override public Optional<User> findByUsername(String u) {
        return Optional.ofNullable(store.get(u.toLowerCase()));
    }
    @Override public void save(User u) { store.put(u.getUsername().toLowerCase(), u); }
    @Override public boolean exists(String u) { return store.containsKey(u.toLowerCase()); }

     @Override public void updatePasswordHash(String username, String hash) {
        String key = username.toLowerCase();
        User old = store.get(key);
        if (old == null) throw new IllegalArgumentException("User not found");
        store.put(key, new User(old.getUsername(), hash, old.getStudentId(), old.getFullName()));
    }
    @Override public Optional<User> getCurrent() { return Optional.ofNullable(current); }
    @Override public void setCurrent(User user) { this.current = user; }

    @Override public void updateEnrolled(String username, Collection<String> codes) {
        var u = store.get(username.toLowerCase());
        if (u == null) throw new IllegalArgumentException("User not found");
        u.setEnrolledCodes(codes);
    }
}


