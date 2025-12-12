package edu.bbte.bibliospring.service.impl;

import edu.bbte.bibliospring.model.User;
import edu.bbte.bibliospring.repository.UserRepository;
import edu.bbte.bibliospring.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;

    @Override
    public User findById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    @Override
    public void update(User entity) {
        userRepository.saveAndFlush(entity);
    }

    @Override
    public void delete(User entity) {
        userRepository.delete(entity);
    }

    @Override
    public Collection<User> findAll() {
        return userRepository.findAll();
    }
}
