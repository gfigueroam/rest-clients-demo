package org.spring.restclientsdemo.jsonplaceholder;

import org.spring.restclientsdemo.model.Post;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.PostExchange;
import org.springframework.web.service.annotation.PutExchange;

import java.util.List;

public interface JsonPlaceholderService {
    @GetExchange("/posts")
    public List<Post> getAllPosts();

    @GetExchange("/posts/{id}")
    public Post getPostById(@PathVariable Integer id);

    @PostExchange("/posts")
    public Post createPost(@RequestBody Post post);

    @PutExchange("/posts/{id}")
    public Post updatePost(@PathVariable Integer id, @RequestBody Post post);

    @DeleteMapping("/posts/{id}")
    public Post deletePost(@PathVariable Integer id);
}
