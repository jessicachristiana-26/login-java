package com.example.loginapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginappApplicationController {

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String processRegister(
            @RequestParam String username,
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam String confirmPassword,
            Model model
    ) {

        if (!password.equals(confirmPassword)) {
            model.addAttribute("error", "Password dan Confirm Password tidak sama!");
            return "register";
        }

        model.addAttribute("username", username);
        model.addAttribute("email", email);

        return "data-register";
    }

    @GetMapping("/yahoo")
    public String yahooPage() {
        return "yahoo";
    }
}
