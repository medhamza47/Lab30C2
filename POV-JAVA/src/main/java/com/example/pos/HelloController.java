package com.example.pos;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/")
    public String home() {
        return "Application Point of Sale";
    }

    @GetMapping("/user")
    public String users() {
        return "Users";
    }

    @GetMapping("/presentation")
    public String presentation() {
        return "Déploiement Spring Boot avec Jenkins et Docker";
    }
}
