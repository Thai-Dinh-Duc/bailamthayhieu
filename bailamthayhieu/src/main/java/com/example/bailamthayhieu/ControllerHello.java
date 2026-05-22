package com.example.bailamthayhieu;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ControllerHello {

    @GetMapping("/")
    public String index() {
        return "index";
    }
}