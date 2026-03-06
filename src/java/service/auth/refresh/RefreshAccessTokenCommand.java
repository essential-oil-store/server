package service.auth.refresh;

import exception.ValidationException;

public class RefreshAccessTokenCommand {
    private final String refreshToken;

    public RefreshAccessTokenCommand(String refreshToken) {
        if (refreshToken == null || refreshToken.trim().isEmpty()) {
            throw new ValidationException("Refresh token is required");
        }
        this.refreshToken = refreshToken.trim();
    }

    public String getRefreshToken() {
        return refreshToken;
    }
}
