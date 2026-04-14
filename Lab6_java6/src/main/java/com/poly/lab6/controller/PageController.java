package com.poly.lab6.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    // Trang demo Bài 5 - Axios client
    @GetMapping("/demo")
    public String demo() {
        return "demo";
    }
}
