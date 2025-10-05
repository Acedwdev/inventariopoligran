package com.inventario.poligran.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import com.inventario.poligran.dto.LoginRequest;
import com.inventario.poligran.security.JwtService;


@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    /**
     * Endpoint para iniciar sesión y generar el token JWT
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        System.out.println(">>> Intentando autenticar usuario: " + request.getUsername());

        // 1️⃣ Autenticación con Spring Security
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        // 2️⃣ Si llega aquí, el usuario fue autenticado correctamente
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        // 3️⃣ Generar token JWT
        String token = jwtService.generateToken(userDetails);

        System.out.println(">>> Login exitoso. Token generado para: " + userDetails.getUsername());

        // 4️⃣ Retornar token en la respuesta
        return ResponseEntity.ok().body(new AuthResponse(token));
    }

    /**
     * Clase auxiliar para la respuesta
     */
    public static class AuthResponse {
        private String token;

        public AuthResponse(String token) {
            this.token = token;
        }

        public String getToken() {
            return token;
        }
    }
}




