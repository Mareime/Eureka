package com.example.service1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/service1")
public class Service1Controller {
    // cette service utilise service1

    @GetMapping("/")
    public String home() {
        return "Welcome to Service 1!";
    }

}
