package com.yoot.day1.controllers;



import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequiredArgsConstructor
public class HomeController {
    
    @GetMapping
    public ResponseEntity<String> home() {
        return ResponseEntity.ok("\"data\": \"Hello World\"");
    }
}
