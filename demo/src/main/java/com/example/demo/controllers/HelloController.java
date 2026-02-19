package com.example.demo.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.services.MessageService;

@RestController
public class HelloController {

    private final MessageService service;

    public HelloController(MessageService service) {
        this.service = service;
    } 

    @GetMapping("/hello")
    public String hello() {
        return service.getMessage();
    }

}