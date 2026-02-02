package com.ahmadibrahim.spring_jwt.Services;

import com.ahmadibrahim.spring_jwt.Model.User;
import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;

@Service
@RequiredArgsConstructor
public class TokenServices {
    private final Algorithm algorithm = Algorithm.HMAC256("ini_adalah_kunci_rahasia_minimal_32_karakter_biar_aman");
    private final JWTVerifier verifier = JWT.require(algorithm).build();

    public String create(User user){
        String token = JWT.create()
                .withClaim("username", user.getUsername())
                .withClaim("email", user.getEmail())
                .withExpiresAt(Instant.now().plus(Duration.ofDays(3)))
                .sign(algorithm);

        return token;
    }

    public DecodedJWT verifiy(String token) throws JWTVerificationException{
        return verifier.verify(token);
    }
}
