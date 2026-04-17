package tech.muhammedshibilm.shoppingapp.Shopping_App.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {
    @RequestMapping("/login")
    public String Greeting(){
        return "Welcome to login page";
    }
}
