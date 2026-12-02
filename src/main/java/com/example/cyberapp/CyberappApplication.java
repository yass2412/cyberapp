
package com.example.cyberapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class CyberappApplication {
    //private static final String GITHUB_TOKEN = "ghp_1234567890abcdef1234567890abcdef1234";

    public static void main(String[] args) {
        SpringApplication.run(CyberappApplication.class, args);
    }

    @GetMapping("/")
    public String home() {
        return "Welcome to CyberApp 2026!";
    }
}
