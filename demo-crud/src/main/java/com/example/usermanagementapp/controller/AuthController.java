package com.example.usermanagementapp.controller;

import com.example.usermanagementapp.dto.UserDto;
import com.example.usermanagementapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    // రిజిస్ట్రేషన్ ఫారమ్‌ను చూపించడానికి
    @GetMapping("/register")
    public String showRegistrationForm(Model model){
        model.addAttribute("user", new UserDto());
        return "register";
    }

    // రిజిస్ట్రేషన్ ఫారమ్‌ను ప్రాసెస్ చేయడానికి
    @PostMapping("/register")
    public String registration(@ModelAttribute("user") UserDto userDto) {
        userService.saveUser(userDto);
        return "redirect:/register?success";
    }
    
    // లాగిన్ ఫారమ్‌ను చూపించడానికి
    @GetMapping("/login")
    public String login() {
        return "login";
    }
}