package com.example.springdilab.controler;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProductControler {
    @GetMapping("/products")
    public String products(){
        return "products";
    }
}
