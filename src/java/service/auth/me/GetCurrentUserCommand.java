package service.auth.me;

import exception.ValidationException;

public class GetCurrentUserCommand {
    private final String accessToken;

    public GetCurrentUserCommand(String accessToken) {
        if (accessToken == null || accessToken.trim().isEmpty()) {
            throw new ValidationException("Access token is required");
        }
        this.accessToken = accessToken.trim();
    }

    public String getAccessToken() {
        return accessToken;
    }
}
