package com.example.springdilab.controler;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AboutController {

    @GetMapping("/about")
    public String about(Model amazon){
        amazon.addAttribute("textHello", "Hello Chris Maruli From Model Attribute Hai Hai");
        amazon.addAttribute("textProdi", "Prodi: Teknik Informatika");
        return "about";
    }
}
