package util;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

public class JwtUtil {
    private static final String PROPERTIES_FILE = "jwt/jwt";

    // secrets
    private static final String ACCESS_TOKEN_SECRET = PropertiesUtil.getProperty(PROPERTIES_FILE, "jwt.access.token.secret");
    private static final String REFRESH_TOKEN_SECRET = PropertiesUtil.getProperty(PROPERTIES_FILE, "jwt.refresh.token.secret");
    
    // expiration times
    private static final long ACCESS_TOKEN_EXPIRATION = Long.parseLong(
        PropertiesUtil.getProperty(PROPERTIES_FILE, "jwt.access.token.expiration", "86400000")
    );
    private static final long REFRESH_TOKEN_EXPIRATION = Long.parseLong(
        PropertiesUtil.getProperty(PROPERTIES_FILE, "jwt.refresh.token.expiration", "2592000000")
    );

    public static String generateAccessToken(String userId) {
        return generateToken(userId, ACCESS_TOKEN_EXPIRATION, ACCESS_TOKEN_SECRET);
    }

    public static String generateRefreshToken(String userId) {
        return generateToken(userId, REFRESH_TOKEN_EXPIRATION, REFRESH_TOKEN_SECRET);
    }

    public static Claims verifyAccessToken(String token) {
        return verifyAndGetClaims(token, ACCESS_TOKEN_SECRET);
    }

    public static Claims verifyRefreshToken(String token) {
        return verifyAndGetClaims(token, REFRESH_TOKEN_SECRET);
    }

    private static String generateToken(String userId, long ttlMillis, String secret) {
        SecretKey KEY = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));

        long now = System.currentTimeMillis();
        return Jwts.builder()
                .setSubject(userId)                 // sub
                .setIssuedAt(new Date(now))         // iat
                .setExpiration(new Date(now + ttlMillis)) // exp
                .signWith(KEY, SignatureAlgorithm.HS256)
                .compact();
    }

    private static Claims verifyAndGetClaims(String token, String secret) {
        SecretKey KEY = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));

        return Jwts.parserBuilder()
                .setSigningKey(KEY)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
