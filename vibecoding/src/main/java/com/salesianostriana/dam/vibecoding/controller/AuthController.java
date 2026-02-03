package com.salesianostriana.dam.vibecoding.controller;

import com.salesianostriana.dam.vibecoding.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class AuthController {

    private final JwtService jwtService;

    @GetMapping("/public/login")
    public Map<String,String> login(@RequestParam String user){
        String token = jwtService.generateToken(user);
        return Collections.singletonMap("token",token);
    }

    @GetMapping("/public/hello")
    public String helloPublic(){
        return "👋 Estás en la zona pública. No necesitas token.";
    }

    @GetMapping("/private/secret")
    public String helloPrivate() {
        return "🔐 ¡BOOM! Has entrado en la zona segura con tu JWT.";
    }
}
