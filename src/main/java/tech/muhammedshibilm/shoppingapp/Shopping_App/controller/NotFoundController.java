package tech.muhammedshibilm.shoppingapp.Shopping_App.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NotFoundController {
    @RequestMapping("*")
    public  String Message(){
        return  "Page Not Founded";
    }
}
