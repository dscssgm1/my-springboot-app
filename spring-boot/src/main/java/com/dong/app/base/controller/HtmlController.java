package com.dong.app.base.controller;

import com.dong.app.base.datatemplate.UserDTO;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.servlet.ModelAndView;

@RequestMapping("/")
@Controller
public class HtmlController {
    @GetMapping({"/", "/index"})
    public ModelAndView Index(@SessionAttribute(value = "user", required = false) UserDTO userDTO){
        return new ModelAndView("index.html", "user", userDTO);
    }

    @GetMapping("/login")
    public ModelAndView Login(){
        return new ModelAndView("login.html");
    }

    @GetMapping("/signup")
    public ModelAndView Signup(){
        return new ModelAndView("signup.html");
    }

    @GetMapping("/deregister")
    public ModelAndView Deregister(@SessionAttribute(value = "user", required = false)UserDTO userDTO){
        return new ModelAndView("deregister.html", "user", userDTO);
    }

    @GetMapping("/addfriend")
    public ModelAndView addFriend(){
        return new ModelAndView("addfriend.html");
    }

    @GetMapping("/chat")
    public ModelAndView Chat(@SessionAttribute(value = "user", required = false) UserDTO userDTO){
        if (userDTO == null) {
            return new ModelAndView("redirect:/login");
        }
        return new ModelAndView("chat.html", "user", userDTO);
    }
}
