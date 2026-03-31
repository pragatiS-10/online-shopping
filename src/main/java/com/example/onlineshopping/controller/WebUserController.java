package com.example.onlineshopping.controller;

import com.example.onlineshopping.entity.WebUserEntity;
import com.example.onlineshopping.repository.WebUserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class WebUserController {

    private final WebUserRepository webUserRepository;

    public WebUserController(WebUserRepository webUserRepository) {
        this.webUserRepository = webUserRepository;
    }

    @GetMapping("/webuser")
    public String showForm(Model model) {
        model.addAttribute("webUser", new WebUserEntity());
        return "webuser-form";
    }

    @PostMapping("/saveWebUser")
    public String saveWebUser(WebUserEntity webUser, Model model) {
        webUserRepository.save(webUser);
        model.addAttribute("message", "Web User saved successfully!");
        return "success";
    }
}