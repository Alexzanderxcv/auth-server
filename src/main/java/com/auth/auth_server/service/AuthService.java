package com.auth.auth_server.service;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.auth.auth_server.model.AuthRequest;
import com.auth.auth_server.model.AuthResponse;
import com.auth.auth_server.model.Usuario;
import com.auth.auth_server.model.Usuario.Rol;
import com.auth.auth_server.repository.UsuarioRepository;
import com.auth.auth_server.security.JwtUtils;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor    
public class AuthService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    public AuthResponse login(AuthRequest request) {
        Optional<Usuario> userOpt = usuarioRepository.findByEmail(request.getEmail());
        System.out.println("Usuario encontrado: " + userOpt.isPresent());
        if (userOpt.isPresent()) {
            Usuario user = userOpt.get();
            if (passwordEncoder.matches(request.getPassword(), user.getPassword())) {
                String token = jwtUtils.generateToken(user);
                return new AuthResponse(token, user.getRol().name(), user.getId());
            }
        }
        throw new RuntimeException("Credenciales inválidas");
    }

    public void register(AuthRequest request) {
        if (usuarioRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("El email ya está registrado");
        }
        Usuario nuevo = new Usuario();
        nuevo.setEmail(request.getEmail());
        nuevo.setPassword(passwordEncoder.encode(request.getPassword()));
        nuevo.setRol(Rol.CLIENTE);
        usuarioRepository.save(nuevo);
    }

}
