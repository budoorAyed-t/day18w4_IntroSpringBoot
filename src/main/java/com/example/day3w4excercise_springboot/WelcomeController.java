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

    //return university name
    @GetMapping("/uni")
    public String getUni(){
        return "Imam Mohammad Ibn Saud Islamic University";
    }

    // return bachelor's major
    @GetMapping("/major")
    public String getMajor(){
        return "Computer Science";
    }

    //return bachelor's GPA
    @GetMapping("/gpa")
    public String getGPA(){
        return "4.39";
    }

    //return study start year
    @GetMapping("/year/start")
    public String getStartYear(){
        return "2021";
    }

    //return study end year
    @GetMapping("/year/end")
    public String getEndYear(){
        return "2026";
    }

    //return study years
    @GetMapping("/year/count")
    public String getYearCount(){
        return "5 years";
    }

    //return all degree info as array
    @GetMapping("/degree")
    public String[] getDegree(){
        String[] degreeInfo =
                {"Budoor Alghamdi", "Imam Mohammad Ibn Saud Islamic University", "Computer Science", "4.39", "2021", "2026"};
        return degreeInfo;
    }


}
