package com.dhruvi.Trading.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dhruvi.Trading.service.UserService;

@RestController
@RequestMapping("/api/user")
public class UserController {
        @Autowired private UserService userService;

    @GetMapping("/{id}/portfolio")
    public ResponseEntity<?> getPortfolio(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getPortfolio(id));
    }

}
