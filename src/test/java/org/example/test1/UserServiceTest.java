package org.example.test1;

import org.example.test1.entity.User;
import org.example.test1.exception.MyException;
import org.example.test1.repository.UserRepository;
import org.example.test1.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
    @Mock
    private UserRepository userRepository;
    @InjectMocks
    private UserService userService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void findUserByEmailUserExistsReturnUser() {
        User user = new User();
        user.setEmail("test@example.com");
        when(userRepository.findUserByEmail("test@example.com")).thenReturn(Optional.of(user));
        User found = userService.findUserByEmail("test@example.com");
        assertEquals("test@example.com", found.getEmail());
    }

    @Test
    void findUserByEmailUserNotFoundThrowsException() {
        when(userRepository.findUserByEmail("noone@example.com")).thenReturn(Optional.empty());
        MyException exception = assertThrows(MyException.class, () ->
                userService.findUserByEmail("noone@example.com")
        );
        assertEquals("User not found.", exception.getMessage());
    }
}
