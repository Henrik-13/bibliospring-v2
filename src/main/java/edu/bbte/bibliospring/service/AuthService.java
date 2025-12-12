package edu.bbte.bibliospring.service;


import edu.bbte.bibliospring.model.User;

public interface AuthService {
    boolean login(User user);

    User register(User user);
}
