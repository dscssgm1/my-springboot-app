package com.dong.app.base.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HtmlController {
    @GetMapping("/")
    public ModelAndView index(){
        return new ModelAndView("index.html");
    }

    @GetMapping("/login")
    public ModelAndView login(){
        return new ModelAndView("login.html");
    }

    @GetMapping("/signup")
    public ModelAndView signup(){
        return new ModelAndView("signup.html");
    }
}
