package com.example.onlineshopping.controller;

import com.example.onlineshopping.entity.WebUserEntity;
import com.example.onlineshopping.repository.WebUserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/shoppinginfo")
public class ShoppingInfoController {

    private final WebUserRepository webUserRepository;

    public ShoppingInfoController(WebUserRepository webUserRepository) {
        this.webUserRepository = webUserRepository;
    }

    @GetMapping("/{loginId}")
    public ResponseEntity<?> getShoppingInfo(@PathVariable String loginId) {
        return webUserRepository.findById(loginId)
                .map(user -> {
                    Map<String, Object> response = new HashMap<>();
                    response.put("loginId", user.getLoginId());
                    response.put("password", user.getPassword());
                    response.put("stateOfUser", user.getStateOfUser());
                    return ResponseEntity.ok(response);
                })
                .orElse(ResponseEntity.notFound().build());
    }
}