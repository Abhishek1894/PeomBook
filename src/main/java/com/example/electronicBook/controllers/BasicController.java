package com.example.electronicBook.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BasicController
{
    @GetMapping
    public String greet()
    {
        return "Welcome to Electronic Book";
    }
}
