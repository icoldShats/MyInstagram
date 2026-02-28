package com.example.demo.runner;

import com.example.demo.entity.Post;
import com.example.demo.entity.User;
import com.example.demo.repository.PostRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class PostTestRunner implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public PostTestRunner(UserRepository userRepository, PostRepository postRepository) {
        this.userRepository = userRepository;
        this.postRepository = postRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        User user = new User();
        user.setName("Alice");
        user.setAge(25);
        user.setActive(true);
        userRepository.save(user);

        Post post = new Post();
        post.setCaption("Мой первый пост!");
        post.setOwner(user);
        postRepository.save(post);

        System.out.println("Post saved with id: " + post.getId() + ", owner: " + post.getOwner().getName());
    }
}