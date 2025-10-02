package com.bc.practicing;

import org.springframework.stereotype.Service;

@Service
public class GreetingService {
    public String generateGreeting(String name) {
        if(name==null|| name.isEmpty()){
            return "Hello, Guest";
        }
        return "Hello "+name;
    }
}
