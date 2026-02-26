package com.pedro.fullstacktest.controller;

import com.pedro.fullstacktest.external.JsonPlaceholderService;
import com.pedro.fullstacktest.service.RequestLogService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class ExternalController {

    private final JsonPlaceholderService jsonService;
    private final RequestLogService logService;

    public ExternalController(JsonPlaceholderService jsonService,
                              RequestLogService logService) {
        this.jsonService = jsonService;
        this.logService = logService;
    }

    @GetMapping("/users")
    public List<Map<String, Object>> getUsers(
            @RequestParam(required = false) Boolean error) {

        // 🔴 Simulación controlada
        if (Boolean.TRUE.equals(error)) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Error simulado en usuarios"
            );
        }

        List<Map<String, Object>> users = jsonService.getUsers();

        logService.saveLog(
                "/users",
                "GET",
                users
        );

        return users;
    }

    @GetMapping("/posts")
    public List<?> getPosts() {

        List<?> posts = jsonService.getPosts();

        logService.saveLog(
                "/posts",
                "GET",
                posts
        );

        return posts;
    }

    @GetMapping("/albums/{userId}")
    public List<?> getAlbumsByUser(@PathVariable Integer userId) {

        List<?> albums = jsonService.getAlbumsByUser(userId);

        logService.saveLog(
                "/albums/" + userId,
                "GET",
                albums
        );

        return albums;
    }
}
