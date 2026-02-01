package com.divyajyoti.security_app.utilities;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.*;

public class JwtTokenProvider {

    private final SecretKey key;
    private final long accessTokenTtlSeconds;

    public JwtTokenProvider(String secret, long accessTokenTtlSeconds) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.accessTokenTtlSeconds = accessTokenTtlSeconds;
    }

    public String createAccessToken(
            Long userId,
            String username,
            Set<String> roles,
            Set<String> permissions,
            int tokenVersion
    ) {
        Instant now = Instant.now();

        return Jwts.builder()
                .subject(String.valueOf(userId))
                .claim("username", username)
                .claim("roles", roles)
                .claim("permissions", permissions)
                .claim("ver", tokenVersion)
                .issuedAt(Date.from(now))
                .expiration(Date.from(now.plusSeconds(accessTokenTtlSeconds)))
                .signWith(key)
                .compact();
    }

    public JwtUserPrincipal parseToken(String token) {
        Claims claims = Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();

        Long userId = Long.valueOf(claims.getSubject());
        String username = claims.get("username", String.class);

        Set<GrantedAuthority> authorities = new HashSet<>();

        List<String> roles = claims.get("roles", List.class);
        if (roles != null) {
            roles.forEach(r ->
                    authorities.add(new SimpleGrantedAuthority("ROLE_" + r))
            );
        }

        List<String> permissions = claims.get("permissions", List.class);
        if (permissions != null) {
            permissions.forEach(p ->
                    authorities.add(new SimpleGrantedAuthority(p))
            );
        }

        return new JwtUserPrincipal(userId, username, authorities);
    }

}
