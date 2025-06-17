package com.bookapp.UseCaseTests;
import com.bookapp.backend.application.service.JwtUseCases;
import com.bookapp.backend.domain.model.user.User;
import io.jsonwebtoken.Claims;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JwtUseCasesTest {

    private JwtUseCases jwtUseCases;

    @BeforeEach
    void setUp() {
        jwtUseCases = new JwtUseCases();
        jwtUseCases.setSecretKey("123456789012345678901234567890121231231412412412412312312313124");
    }

    @Test
    void testGenerateAndParseToken() {
        User user = new User();
        user.setId(42L);
        user.setUsername("testuser");

        String token = jwtUseCases.generateToken(user);
        assertNotNull(token);

        Claims claims = jwtUseCases.parseToken(token);
        assertEquals("42", claims.getSubject());
        assertEquals("testuser", claims.get("username"));
        assertNotNull(claims.getIssuedAt());
        assertNotNull(claims.getExpiration());
    }
}
