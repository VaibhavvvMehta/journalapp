package com.example.firstproject.service;


import com.example.firstproject.entity.User;
import com.example.firstproject.repository.UserRepository;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class UserServiceTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService;
    @Disabled
    @ParameterizedTest
    @ArgumentsSource(UserArgumentProvider.class)
  public void testFindByUserName(User user) {
      assertTrue(userService.saveNewEntry(user));
  }

  @Disabled
  @Test
  public void test(int a, int b, int expected){
        assertEquals(expected,a + b);
  }
}
