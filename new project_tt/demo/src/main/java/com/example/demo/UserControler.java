package com.example.demo;
import java.util.List;

import org.apache.catalina.connector.Response;
import org.springframework.stereotype.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.ui.Model;
@Controller
public class UserController
{
    @Autowired
    UserRepository ur;
    @GetMapping("/h")
    String m1()
    {
        return "home";
    }
    @GetMapping("/users")
    public List<User> getAllUsers() {
        
    }
    String m2()
    {
        return "register";
    }
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody users user) {
        
    user u= this .userRepo.findByEmail(user.getEmail());
    if(u!=null)    {
        return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already exists");
    }
    {
      
        this.userRepo.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).body("User registered successfully");
    }

}