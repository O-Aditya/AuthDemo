package com.adityacode.authDemo.controller;


import com.adityacode.authDemo.dto.EventResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class EventController {

    @GetMapping("/public")
    public ResponseEntity<String> publicEndpoint(){
        return ResponseEntity.ok("This is a public endpoint accessible to everyone.");
    }

    @GetMapping("/secure")
    public ResponseEntity<String> secureEndpoint(){
        return ResponseEntity.ok("This is a secure endpoint accessible only to authenticated users.");
    }

    @GetMapping("/event")
    public ResponseEntity<EventResponseDto> GetAllEvent(){

        return ResponseEntity.ok(new EventResponseDto(1L,"title","description","date","location"));
    }
}
