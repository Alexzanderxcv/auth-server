package com.auth.auth_server.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.auth.auth_server.model.AuthRequest;
import com.auth.auth_server.model.AuthResponse;
import com.auth.auth_server.service.AuthService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

   @PostMapping("/login")
public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
    System.out.println("Intentando login con: " + request.getEmail());
    return ResponseEntity.ok(authService.login(request));
}

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody AuthRequest request) {
        try {
        System.out.println("Intentando registrar: " + request.getEmail());
        authService.register(request);
        return ResponseEntity.ok("Usuario registrado correctamente");
    } catch (Exception e) {
        e.printStackTrace();
        return ResponseEntity.status(500).body("Error interno al registrar usuario: " + e.getMessage());
    }
    }

}
