package gateway.rest.dto.auth.refresh;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class RefreshTokenResponseDTO {
    public String accessToken;

    public RefreshTokenResponseDTO() {
        //
    }
}
