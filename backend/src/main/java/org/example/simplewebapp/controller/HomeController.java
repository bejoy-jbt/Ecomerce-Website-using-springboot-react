package org.example.simplewebapp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {



    public String HomeController() {
        return "Helloooo";
    }

    @RequestMapping("/about")

    public String AboutController() {
        return "Helloooo from about ";
    }
}
