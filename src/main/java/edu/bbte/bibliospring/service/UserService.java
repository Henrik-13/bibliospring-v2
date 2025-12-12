package edu.bbte.bibliospring.service;


import edu.bbte.bibliospring.model.User;

import java.util.Collection;

public interface UserService {
    User findById(Long id);

    void update(User entity);

    void delete(User entity);

    Collection<User> findAll();
}
