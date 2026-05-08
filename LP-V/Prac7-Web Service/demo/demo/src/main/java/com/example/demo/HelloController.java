package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello Web Service";
    }
}

//VS Code me:

// Run Java
// Step 6: Open Browser

// Open:

// http://localhost:8080/hello

// Output:

// Hello Web Service