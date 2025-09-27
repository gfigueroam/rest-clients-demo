package org.spring.restclientsdemo.controller;

import lombok.AllArgsConstructor;
import org.spring.restclientsdemo.jsonplaceholder.JsonPlaceholderService;
import org.spring.restclientsdemo.model.Post;
import org.spring.restclientsdemo.rest.client.PostSyncService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController

@RequestMapping("/api/v1/posts")
public class PostController {

    private final PostSyncService postSyncService;


    private final JsonPlaceholderService jsonPlaceholderService;

    public PostController(PostSyncService postSyncService,
                          @Qualifier("web-client") JsonPlaceholderService jsonPlaceholderService) {
        this.postSyncService = postSyncService;
        this.jsonPlaceholderService = jsonPlaceholderService;
    }

    @GetMapping
    public ResponseEntity<List<Post>> getAllPosts() {
        return ResponseEntity.ok().body(jsonPlaceholderService.getAllPosts());
       // return ResponseEntity.ok().body(postSyncService.getPosts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Post> getPostById(@PathVariable Integer id) {
        /*
        Post post = postSyncService.getPost(id);
        return ResponseEntity.ok().body(post);*/
        return ResponseEntity.ok().body(jsonPlaceholderService.getPostById(id));
    }

    @PostMapping
    public ResponseEntity<Post> createPost(@RequestBody Post post) {
        postSyncService.createPost(post);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Post> updatePost(@PathVariable Integer id, @RequestBody Post post) {
        postSyncService.updatePost(id, post);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Post> deletePost(@PathVariable Integer id) {
        postSyncService.deletePost(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

}
