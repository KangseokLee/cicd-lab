package com.example.cicddemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String hello() {
        return "Hello CI/CD - v2";
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}
// webhook trigger Fri Jun 12 07:23:19 UTC 2026
// webhook trigger 11111111111111111111 Fri Jun 12 07:30:51 UTC 2026
