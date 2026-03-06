package util;

import javax.servlet.http.HttpServletRequest;

import exception.AuthenticationException;

public class JwtTokenUtil {
    private static final String AUTHORIZATION_HEADER = "Authorization";
    private static final String BEARER_PREFIX = "Bearer ";

    /**
     * Extract JWT token from Authorization header
     * @param request HTTP request
     * @return JWT token string, or null if not present
     * @throws AuthenticationException if token format is invalid
     */
    public static String extractToken(HttpServletRequest request) throws AuthenticationException {
        String authHeader = request.getHeader(AUTHORIZATION_HEADER);
        
        if (authHeader == null || authHeader.trim().isEmpty()) {
            return null;
        }

        if (!authHeader.startsWith(BEARER_PREFIX)) {
            throw new AuthenticationException("Invalid authorization header format. Expected: Bearer <token>");
        }

        String token = authHeader.substring(BEARER_PREFIX.length()).trim();
        
        if (token.isEmpty()) {
            return null;
        }

        return token;
    }
}
