package com.example.eventbooking.util;

import com.example.eventbooking.entity.User;
import io.smallrye.jwt.build.Jwt;
import jakarta.ws.rs.core.SecurityContext;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.time.Instant;
import java.util.Base64;
import java.util.Set;

public class JwtUtil {

    private static final String ISSUER = "event-booking-api";
    private static final long EXPIRATION = 3600L;
    private static final Key PRIVATE_KEY = readPrivateKey();

    public static String generateToken(User user) {
        return Jwt.claims()
                .issuer(ISSUER)
                .subject(String.valueOf(user.getId()))
                .upn(user.getUsername())
                .groups(Set.of("user"))
                .expiresAt(Instant.now().plusSeconds(EXPIRATION))
                .sign((PrivateKey) PRIVATE_KEY);
    }

    public static Integer extractUserId(SecurityContext context) {
        String name = context.getUserPrincipal().getName();
        return Integer.parseInt(name);
    }

    private static Key readPrivateKey() {
        try (InputStream is = JwtUtil.class.getResourceAsStream("/private.pem")) {
            String key = new String(is.readAllBytes(), StandardCharsets.UTF_8)
                    .replace("-----BEGIN PRIVATE KEY-----", "")
                    .replace("-----END PRIVATE KEY-----", "")
                    .replaceAll("\\s", "");
            byte[] decoded = Base64.getDecoder().decode(key);
            PKCS8EncodedKeySpec spec = new PKCS8EncodedKeySpec(decoded);
            return KeyFactory.getInstance("RSA").generatePrivate(spec);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load private key", e);
        }
    }
}

