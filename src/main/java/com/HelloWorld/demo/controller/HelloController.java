package com.HelloWorld.demo.controller;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HelloController {

    @Value("${app.message}")
    private String messsage;

    @GetMapping("/hello")
    public String helloworld() {
        return messsage;
    }

//    @Profile("Prod")
//    @GetMapping("/hello")
//    public String helloworld(){
//        return "hello from prod";
//    }
}
