package com.pedro.fullstacktest.external;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class JsonPlaceholderService {

    private final RestTemplate restTemplate;

    public JsonPlaceholderService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<Map<String, Object>> getUsers() {
        String url = "https://jsonplaceholder.typicode.com/users";
        return restTemplate.getForObject(url, List.class);
    }

    public List<Map<String, Object>> getPosts() {
        String url = "https://jsonplaceholder.typicode.com/posts";
        return restTemplate.getForObject(url, List.class);
    }

    public List<Map<String, Object>> getAlbumsByUser(Integer userId) {

        String url = "https://jsonplaceholder.typicode.com/albums?userId=" + userId;

        return restTemplate.getForObject(url, List.class);
    }
}