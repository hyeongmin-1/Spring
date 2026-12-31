package com.example.springboot_portfolio.user;

import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;


import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;




@RequiredArgsConstructor
@Controller
@RequestMapping("/user")
public class UserController {
    private final UserService userService;

    @GetMapping("/signup")
    public String signup(UserCreateForm userCreateForm) {
        return "signup_form";
    }
    @PostMapping("/signup")
    public String signup(@Valid UserCreateForm userCreateForm,BindingResult bindingResult) {
        if(bindingResult.hasErrors()){
            return "signup_form";
        }
        if(!userCreateForm.getPassword1().equals(userCreateForm.getPassword2())){
            bindingResult.rejectValue("password2", "패스워드가 일치하지 않습니다");
        }
        userService.create(userCreateForm.getUsername(), userCreateForm.getEmail(),userCreateForm.getPassword1());
        return "redirect:/";
    }
    @GetMapping("/login")
    public String login() {
        return "login_form";
    }
    
}
