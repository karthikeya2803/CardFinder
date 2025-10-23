package com.card.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.card.entity.Card;
import com.card.entity.User;
import com.card.repository.CardRepository;
import com.card.repository.LoginRepo;

@Controller
public class Signup {
	 @Autowired
     private LoginRepo repo;
	 @GetMapping("/page/signup")
	 	 public String signupForm() {
		 return "signup";
	 }
     @PostMapping("/signup")
     public String signup(@ModelAttribute User user) {
	 	
		if(user!=null) {
			 repo.save(user);
			 return "main";
		}
		else
		 return "User is null";
          	 
     }
     @PostMapping("/login")
     public String login(@RequestParam("email") String email, @RequestParam("password") String password, Model model) {
		 User user = repo.findById(email).orElse(null);
		 if(user!=null) {
			 if(user.getPassword().equals(password)) {
				 // On successful login, redirect to home page
				 System.out.println("Login successful for user: " + email);
				 return "main";
			 }
			 else {
				 System.out.println("Invalid password for user: " + email);
				 model.addAttribute("loginError", "Invalid password");
				 return "login";
			 }
		 }
		 else {
			 System.out.println("User not found: " + email);
			 model.addAttribute("loginError", "User not found");
			 return "login";
		 }
	 }
    
     @GetMapping("/page/login")
     public String loginForm() {
 		return "login";
 	}
     @GetMapping("/home")
     public String home() {
	 	 return "home";
     }

     @GetMapping("/logout")
     public String logout() {
         // simple logout mapping: redirect to login view
         return "login";
     }
    
     
}