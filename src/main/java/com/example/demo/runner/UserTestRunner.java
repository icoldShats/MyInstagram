package com.example.demo.runner;

import com.example.demo.entity.User;
//import com.example.demo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class UserTestRunner implements CommandLineRunner {

//    private final UserRepository userRepository;
//
//    public UserTestRunner(UserRepository userRepository) {
//        this.userRepository = userRepository;
//    }

    @Override
    public void run(String... args) throws Exception {
        User user = new User();
        user.setName("Alice");
        user.setAge(25);
        user.setActive(true);

//        userRepository.save(user);

        System.out.println("User saved with id: " + user.getId());

        // Читаем пользователя
//        User found = userRepository.findById(user.getId()).orElseThrow();
//        System.out.println("Found user: " + found.getName() + ", age: " + found.getAge() + ", active: " + found.isActive());
  }
}
