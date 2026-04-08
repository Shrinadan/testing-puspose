package com.shrinan.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UserController {
    
    @GetMapping("/iden/{id}")
    public String get(@PathVariable Integer id, Model model) {
        String msg = "hello " + id;
        model.addAttribute("msgs", msg);
        return "index";
    }

    @GetMapping("/get")
    public String getAll(@RequestParam("name") String name, Model model) {
        String msg1 = "hello " + name;
        model.addAttribute("msgs", msg1);
        return "index";
    }
}
