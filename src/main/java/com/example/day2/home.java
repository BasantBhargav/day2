package com.example.day2;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class home {
    @GetMapping("/")
    public String hello(){
        return "landing";
    }
    @GetMapping("/home.html")
    public String xyz(){
        return "home";
    }
    @GetMapping("/about.html")
    public String xya(){
        return "about";
    }
    @GetMapping("/contact.html")
    public String xyu(){
        return "contact";
    }
}
