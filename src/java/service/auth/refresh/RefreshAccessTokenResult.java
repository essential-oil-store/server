package service.auth.refresh;

public class RefreshAccessTokenResult {
    private final String accessToken;

    public RefreshAccessTokenResult(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getAccessToken() {
        return accessToken;
    }
}
