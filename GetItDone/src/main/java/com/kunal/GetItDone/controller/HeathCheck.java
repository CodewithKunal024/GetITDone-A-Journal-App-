package com.kunal.GetItDone.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HeathCheck {

    @GetMapping("/health-Check")
    public String  HealthCheck(){
        return "ok";
    }
}
