package com.dailycodebuffer.Springboot.tutorial.controller;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    //Fetching the key/value from application.properties file.
    @Value("${welcome.message}")
    private String welcomemessage;

//  @RequestMapping(value="/welcome", method = RequestMethod.GET)
    @GetMapping("/welcome")
    public String helloworld() {
        return welcomemessage;
    }
}
