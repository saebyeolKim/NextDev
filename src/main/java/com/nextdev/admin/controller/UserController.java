package com.nextdev.admin.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/users")
@RequiredArgsConstructor
public class UserController {

    UserSer

    @GetMapping("/login")
    public String login() {
        return "admin/users/login";
    }

    @PostMapping("/logout")
    public String logout() {
        return "admin/users/login";
    }

    @GetMapping("")
    public String users(Model model) {
        return "admin/users/list";
    }

    @GetMapping("/new")
    public String createUserForm() {
        return "admin/users/create";
    }
}
