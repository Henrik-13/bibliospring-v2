package edu.bbte.bibliospring.services;

import edu.bbte.bibliospring.model.User;
import edu.bbte.bibliospring.repository.UserRepository;
import edu.bbte.bibliospring.service.AuthService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.given;

@SpringBootTest
public class AuthServiceTest {

    private User user1;
    private User user2;
    private User user3;
    private User dbUser;
    @Autowired
    private AuthService authService;
    @MockitoBean
    private UserRepository userRepository;
    @MockitoBean
    private PasswordEncoder passwordEncoder;

    @BeforeEach
    public void setup() {
        user1 = new User();
        user1.setUsername("user1");
        user1.setPassword("pw1");
        user2 = new User();
        user2.setUsername("user1");
        user2.setPassword("pw2");
        user3 = new User();
        user3.setUsername("user3");
        user3.setPassword("pw3");
        dbUser = new User();
        dbUser.setUsername("user1");
        dbUser.setPassword("pw1");
    }

    @Test
    public void testLogin() {
        // Given
        given(userRepository.findByUsername(user1.getUsername())).willReturn(dbUser);
//        given(passwordEncoder.encode(anyString())).willReturn("pw1");
//        given(passwordEncoder.encode(user1.getPassword())).willReturn("pw1");
        given(passwordEncoder.matches(user1.getPassword(), dbUser.getPassword())).willReturn(true);

        // When
        boolean correctLogin = authService.login(user1);
        boolean wrongPasswordLogin = authService.login(user2);
        boolean nonExistentUserLogin = authService.login(user3);

        // Then
        assertTrue(correctLogin);
        assertFalse(wrongPasswordLogin);
        assertFalse(nonExistentUserLogin);
    }
}
