package com.medichat.healthcarebot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chat")
public class ChatController {

    @Autowired
    private ChatService service;

    @GetMapping
    public String chat(@RequestParam String message,
                       @RequestParam int age) {

        return service.getResponse(message, age);
    }
}