package com.example.todospringapi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class helloworldcontroller {
    @GetMapping("/hello")
    String sayHello(){
        return "hello world";
    }
}
