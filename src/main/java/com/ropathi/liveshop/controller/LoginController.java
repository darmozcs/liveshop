package com.ropathi.liveshop.controller;

import com.ropathi.liveshop.model.ResponseLogin;
import com.ropathi.liveshop.model.dto.RequestLogin;
import com.ropathi.liveshop.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;


@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class LoginController {

    private final UserService service;

    @PostMapping("/login")
    public ResponseEntity<ResponseLogin> login(@RequestBody RequestLogin login) {
        try {
            Optional<ResponseLogin> result = service.validAuht(login);
            return result.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.badRequest().build());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }

    }

}
