package com.salesianostriana.dam.vibecoding.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {

    private static final String SECRET_KEY = "mi_clave_super_secreta_y_muy_larga_para_dam_2";

    //Métodos auxiliares

    private SecretKey getSigningKey(){
        byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    private Claims extractAllClaims(String token){
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    private boolean isTokenExpired(String token){
        return extractAllClaims(token).getExpiration().before(new Date());
    }

    //Generamos el token
    public String generateToken(String username){
        //El token contiene el nombre del usuario, momento de su creación, expiración y una clave
        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date((System.currentTimeMillis())))
                .expiration(new Date(System.currentTimeMillis()+1000*60*60)) // 1 hora de vida
                .signWith(getSigningKey())
                .compact();
    }

    //Extraer el usuario
    public String extractUsername(String token){
        //De un token podemos extraer el nombre del usuario usando la clase extractAllClaims definida arriba
        return  extractAllClaims(token).getSubject();
    }

    //Validar el token
    public boolean isTokenValid(String token, String username){
        final String extractedUser = extractUsername(token);
        return (extractedUser.equals(username) && !isTokenExpired(token));
    }
}
