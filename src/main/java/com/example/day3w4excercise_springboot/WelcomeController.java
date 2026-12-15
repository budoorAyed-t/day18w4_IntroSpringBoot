package com.example.day3w4excercise_springboot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {

    @GetMapping("/name")
    public String getName(){
        return "My name is Budoor Alghamdi.";
    }

    @GetMapping("/age")
    public String getAge(){
        return "My age is 25.";
    }

    @GetMapping("/check/status")
    public String getStatus(){
        return "Everything Ok";
    }

    @GetMapping("/health")
    public String getHealth(){
        return "Server health is up and running.";
    }

    @GetMapping("/names")
    public String[] getNames(){
        String[] names = {"Huda", "Asmaa", "Budoor"};
        return names;
    }


}
