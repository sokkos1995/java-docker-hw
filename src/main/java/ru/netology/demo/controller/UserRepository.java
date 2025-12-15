package ru.netology.demo.controller;

import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepository {
    public List<Authorities> getUserAuthorities(String user, String password) {

        if ("admin".equals(user) && "admin".equals(password)) {
            return List.of(Authorities.READ, Authorities.WRITE, Authorities.DELETE);
        } else if ("user".equals(user) && "password".equals(password)) {
            return List.of(Authorities.READ);
        }
        return List.of();
    }
}
