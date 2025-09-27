package org.spring.restclientsdemo.rest.client;

import org.spring.restclientsdemo.model.Post;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;


@Service
public class PostSyncService {

    private final RestClient restClient;

    public PostSyncService(@Value("${rest-client.url}") String restClientUrl) {
        restClient = RestClient.builder()
                .baseUrl(restClientUrl)
                .build();

    }

    public List<Post> getPosts() {
        return restClient.get()
                .uri("/posts")
                .retrieve()
                .body(new ParameterizedTypeReference<List<Post>>() {
                });
    }

    public Post getPost(Integer id) {
        return restClient.get()
                .uri("/posts/{id}", id)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError,((request, response) -> {
                    throw new ResponseStatusException(response.getStatusCode(), response.getStatusText());
                }))
                .body(new ParameterizedTypeReference<Post>() {});
    }

    public void createPost(Post post) {
        restClient.post()
                .uri("/posts")
                .accept(MediaType.APPLICATION_JSON)
                .body(post)
                /*.retrieve()
                .toBodilessEntity();*/ //option 1 to handle the response
                .exchange((request, response)-> {
                    if(!response.getStatusCode().is2xxSuccessful()) {
                        throw new IllegalArgumentException(response.getStatusText());
                    }
                    return null;
                });
    }

    public void updatePost(Integer id, Post post) {
        restClient.put()
                .uri("/posts/{id}",id)
                .accept(MediaType.APPLICATION_JSON)
                .body(post)
                .retrieve()
                .toBodilessEntity();
    }

    public void deletePost(Integer id) {
        restClient.delete()
                .uri("/posts/{id}", id)
                .retrieve()
                .toBodilessEntity();
    }
}
