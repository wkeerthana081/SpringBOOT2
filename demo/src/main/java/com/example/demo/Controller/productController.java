package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
public class productController {
    @GetMapping("/product/search")
    public String search(@RequestParam String name){
        return "Name:" + name;
    }
}
