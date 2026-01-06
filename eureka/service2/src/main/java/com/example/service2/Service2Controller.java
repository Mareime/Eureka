package com.example.service2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/service2")
public class Service2Controller {
    // cette service utilise service1

    @GetMapping("/")
    public String home() {
        return "Welcome to Service 2!";
    }

}
