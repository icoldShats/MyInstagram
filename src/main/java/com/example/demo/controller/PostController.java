package com.example.demo.controller;

import com.example.demo.entity.Post;
import com.example.demo.repository.PostRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public class PostController {
    public final PostRepository postRepository;
    public PostController(PostRepository postRepository){
        this.postRepository=postRepository;
    }
    @PostMapping
    public Post createPost(@RequestBody Post post){
        return postRepository.save(post);
    }
    @GetMapping
    public List<Post> getAllPost(){
        return postRepository.findAll();
    }
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id){
        postRepository.deleteById(id);
    }
}
