package com.example.demo.ctrl;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/")
    public String test(){
        return "testing API";
    }
    @GetMapping("/hello")
    public String hello() {
        return "Hello from Spring Boot!";
    }
}
