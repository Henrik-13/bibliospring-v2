package edu.bbte.bibliospring.repository;

import edu.bbte.bibliospring.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}
