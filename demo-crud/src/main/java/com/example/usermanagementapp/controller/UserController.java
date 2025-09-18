package com.example.usermanagementapp.controller;

import com.example.usermanagementapp.entity.User;
import com.example.usermanagementapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import java.security.Principal; // దీన్ని ఇంపోర్ట్ చెయ్యి

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    // Method to display the list of all users
    @GetMapping("/users")
    public String listUsers(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "users"; // Returns the view name (users.html)
    }
    
 // పాత listUsers మెథడ్ తర్వాత దీన్ని యాడ్ చెయ్యి
 // Method to show the "add new user" form
    @GetMapping("/users/new")    
	 public String showCreateUserForm(Model model) {
	     // ఫారమ్‌కు బైండ్ చేయడానికి ఒక కొత్త, ఖాళీ యూజర్ ఆబ్జెక్టును క్రియేట్ చేస్తున్నాం
	     User user = new User();
	     model.addAttribute("user", user);
	     return "create_user"; // create_user.html అనే వ్యూను చూపిస్తుంది
	 }
   
	 // Method to handle the form submission and save the new user
	 @PostMapping("/users")
	 public String saveUser(@ModelAttribute("user") User user) {
	     userService.saveUser(user);
	     return "redirect:/users"; // సేవ్ చేశాక, యూజర్ల లిస్ట్ పేజీకి తిరిగి వెళ్ళు
	 }
	 //1. ఎడిట్ ఫారమ్‌ను చూపించడానికి మెథడ్
	 @GetMapping("/users/edit/{id}")
	 public String showUpdateForm(@PathVariable Long id, Model model) {
	     model.addAttribute("user", userService.getUserById(id));
	     return "update_user";
	 }

	 // 2. ఫారమ్ సబ్మిషన్‌ను ప్రాసెస్ చేయడానికి మెథడ్
	 @PostMapping("/users/{id}")
	 public String updateUser(@PathVariable Long id, @ModelAttribute("user") User user) {
	     // ఫారమ్ నుండి వచ్చిన యూజర్ ఆబ్జెక్టుకు id సెట్ చేసి సేవ్ చేస్తున్నాం
	     user.setId(id);
	     userService.saveUser(user);
	     return "redirect:/users";
	 }

	 // --- DELETE ---
	 // యూజర్‌ను డిలీట్ చేయడానికి మెథడ్
	 @GetMapping("/users/delete/{id}")
	 public String deleteUser(@PathVariable Long id) {
	     userService.deleteUserById(id);
	     return "redirect:/users";
	 }
	 

	// UserController.java లోపల
	 @ModelAttribute("loggedInUserName")
	 public String getLoggedInUserName(Principal principal) {
	     if (principal != null) {
	         String email = principal.getName();
	         User user = userService.findByEmail(email);
	         if (user != null) {
	             return user.getName(); // ఇక్కడ యూజర్ యొక్క అసలు పేరును రిటర్న్ చేస్తున్నాం
	         }
	     }
	     return null;
	 }
}