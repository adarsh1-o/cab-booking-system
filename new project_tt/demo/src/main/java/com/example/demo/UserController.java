package com.example.demo;
import  org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestParam;
@Controller
public class UserController
{
    @GetMapping("/h")
    String m1()
    {
        return "home";
    }
    @GetMapping("/reg")
    String m2()
    {
        return "register";
    }
    @PostMapping("/register")
    String m3(@RequestParam String uname, @RequestParam String psw, @RequestParam String submit, Model x)
    {
       System.out.println("unmae");
       System.out.println("psw");
       System.out.println("email");
       x.addAttribute("create username",uname);
       x.addAttribute("email","email");
       x.addAttribute("create password",psw);

        return "admin";
    }

}