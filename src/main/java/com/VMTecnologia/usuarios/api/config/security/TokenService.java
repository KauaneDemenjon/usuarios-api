package com.VMTecnologia.usuarios.api.config.security;

import com.VMTecnologia.usuarios.api.model.Usuario;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class TokenService {
    @Value("${api.security.token.secret}")
    private String secretKey;

    public String generateToken(Usuario usuario) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secretKey);
            return JWT.create()
                    .withIssuer("usuarios-api")
                    .withSubject(usuario.getEmail())
                    .withClaim("tenantId", usuario.getId())
                    .withExpiresAt(this.generateExpirationDate())
                    .sign(algorithm);
        }catch (JWTCreationException e){
            throw  new RuntimeException("Erro ao autenticar");
        }

    }

    private Instant generateExpirationDate(){
        return LocalDateTime.now().plusHours(2).toInstant(ZoneOffset.of("-03:00"));
    }

    public String validateToken (String token){
        try {
            Algorithm algorithm = Algorithm.HMAC256(secretKey);
            return  JWT.require(algorithm)
                    .withIssuer("usuarios-api")
                    .build()
                    .verify(token)
                    .getSubject();

        } catch (JWTVerificationException e) {
            System.out.println(e);
            return null;
        }
    }
}