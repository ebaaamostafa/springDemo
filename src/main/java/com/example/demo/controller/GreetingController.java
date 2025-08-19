package com.example.demo.controller;

import com.example.demo.model.Greeting;
import com.example.demo.service.GreetingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/greet")
public class GreetingController {

    private final GreetingService greetingService;

    public GreetingController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    // get /api/greet?name=Ebaa
    @GetMapping
    public Greeting greet(@RequestParam(required = false) String name) {
        return greetingService.greet(name);
    }

    // post /api/greet { "name": "Ebaa" }
    @PostMapping
    public Greeting greetPost(@RequestBody(required = false) GreetingRequest request) {
        String name = request != null ? request.getName() : null;
        return greetingService.greet(name);
    }

    // inner DTO for POST request
    static class GreetingRequest {
        private String name;
        public String getName() { return name; }
    }
}
