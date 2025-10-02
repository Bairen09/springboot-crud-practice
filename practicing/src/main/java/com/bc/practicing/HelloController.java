package com.bc.practicing;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @Autowired
    GreetingService greetingService;
    @GetMapping("/hello")
    public String Greeting(){
        return "Hello there";
    }
    @GetMapping("/hello/{name}")
    public String greet(@PathVariable String name){
        return greetingService.generateGreeting(name);
    }
}
