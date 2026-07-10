package com.fooddelivery.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class HomeController {


    @GetMapping("/")
    public String home() {
        // Returns "home" → Spring resolves to /WEB-INF/views/home.jsp
        return "home";
    }
}