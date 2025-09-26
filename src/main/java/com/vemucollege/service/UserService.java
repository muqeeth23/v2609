package com.vemucollege.service;

import com.vemucollege.model.User;
import com.vemucollege.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User registerStudent(String username, String rawPassword) {
        User user = new User(username, passwordEncoder.encode(rawPassword), "ROLE_STUDENT");
        return userRepository.save(user);
    }

    public User findByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }
}
