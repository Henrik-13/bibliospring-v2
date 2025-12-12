package edu.bbte.bibliospring;

import edu.bbte.bibliospring.model.User;
import edu.bbte.bibliospring.repository.UserRepository;
import edu.bbte.bibliospring.service.AuthService;
import edu.bbte.bibliospring.service.UserService;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@Slf4j
@SpringBootApplication
public class BibliospringApplication {
    @Autowired
    private AuthService authService;

    @Autowired
    private UserRepository repo;

    @Autowired
    private UserService userService;

    @PostConstruct
    private void postConstruct() {
        User user1 = new User();
        user1.setUsername("abcd1111");
        user1.setPassword("admin");
        user1.setUid("uid1111");

        User user2 = new User();
        user2.setUsername("abcd2222");
        user2.setPassword("admin2");
        user2.setUid("uid2222");

        authService.register(user1);
        authService.register(user2);

        log.info(userService.findAll().toString());
        log.info(String.valueOf(repo.findByUsername("admin55")));

        user1.setPassword("admin");
        log.info(String.valueOf(authService.login(user1)));
        user2.setPassword("admin2");
        log.info(String.valueOf(authService.login(user2)));
        userService.delete(user1);
        userService.delete(user2);

//        repo.create(user1);
//        repo.create(user2);


//        log.info(repo.findById(1));
//
//        log.info(repo.findAll());
//
//        user1.setPassword("12345");
//        log.info(repo.update(user1));
//        repo.delete(user2);
//        log.info(repo.findAll());
//
//        log.info(repo.findByUsername("admin"));
    }


    public static void main(String[] args) {
        SpringApplication.run(BibliospringApplication.class, args);
    }

}
