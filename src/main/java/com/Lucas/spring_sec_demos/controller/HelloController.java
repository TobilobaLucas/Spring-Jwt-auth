package com.Lucas.spring_sec_demos.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("hello")
    public String greet(HttpServletRequest request) {
        return "Hello World";
    }

    @GetMapping("/about")
    public String loginPage(HttpServletRequest request) {
        return "Lucas";
    }
}
