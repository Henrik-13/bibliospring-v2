package edu.bbte.bibliospring.service.impl;

import edu.bbte.bibliospring.model.User;
import edu.bbte.bibliospring.repository.UserRepository;
import edu.bbte.bibliospring.service.AuthService;
import edu.bbte.bibliospring.service.exception.ServiceException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class AuthServiceImpl implements AuthService {
    //    @Autowired
    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public AuthServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public boolean login(User user) {
        User dbUser = userRepository.findByUsername(user.getUsername());
        return dbUser != null && passwordEncoder.matches(user.getPassword(), dbUser.getPassword());
    }

    @Override
    public User register(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        try {
            return userRepository.saveAndFlush(user);
        } catch (DataAccessException e) {
            log.error("Error registering user", e);
            throw new ServiceException("Error registering user", e);
        }
    }
}
