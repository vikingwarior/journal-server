package com.harshParadkar.myJournal.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthCheck {

    @GetMapping("/hello-world")
    public String healthCheck(){
        return "Hello World!";
    }
}