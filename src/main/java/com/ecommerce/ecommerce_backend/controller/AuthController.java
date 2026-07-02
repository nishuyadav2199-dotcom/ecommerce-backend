package com.ecommerce.ecommerce_backend.controller;
import com.ecommerce.ecommerce_backend.entity.TokenRequest;
import com.ecommerce.ecommerce_backend.entity.TokenResponse;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private static final String SECRET =
            "myVeryStrongSecretKeyForJwtGeneration123456789";

    private final SecretKey secretKey =
            Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));

    @PostMapping("/token")
    public ResponseEntity<TokenResponse> generateToken(
            @RequestBody TokenRequest request) {

        String token = Jwts.builder()
                .setSubject(request.getUserId())
                .claim("email", request.getEmail())
                .claim("role", request.getRole())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 3600000))
                .signWith(secretKey, SignatureAlgorithm.HS256)
                .compact();
        return ResponseEntity.ok(new TokenResponse(token));

    }

}