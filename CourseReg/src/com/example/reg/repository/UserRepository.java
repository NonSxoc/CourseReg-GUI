package com.example.reg.repository;

import com.example.reg.model.User;
import java.util.Collection;
import java.util.Optional;

public interface UserRepository {
    Optional<User> findByUsername(String username);
    void save(User user);
    boolean exists(String username);
    void updatePasswordHash(String username, String newPasswordHash);
    Optional<User> getCurrent();
    void setCurrent(User user);
    void updateEnrolled(String username, Collection<String> courseCodes);

}

