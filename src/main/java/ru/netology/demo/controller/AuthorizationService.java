package ru.netology.demo.controller;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorizationService {
    private final UserRepository userRepository;

    public AuthorizationService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<Authorities> getAuthorities(String user, String password) {
        if (user == null || user.isEmpty() || password == null || password.isEmpty()) {
            throw new InvalidCredentials("User name or password cannot be empty");
        }

        List<Authorities> userAuthorities = userRepository.getUserAuthorities(user, password);

        if (userAuthorities == null || userAuthorities.isEmpty()) {
            throw new UnauthorizedUser("Unknown user: " + user);
        }

        return userAuthorities;
    }
}