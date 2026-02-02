package com.ahmadibrahim.spring_jwt.Controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/protected/route")
    public String protecttedRoute(){
        return "Protected Route";
    }
}
