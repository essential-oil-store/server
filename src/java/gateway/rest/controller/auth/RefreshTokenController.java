package gateway.rest.controller.auth;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.dto.auth.refresh.RefreshTokenRequestDTO;
import gateway.rest.dto.auth.refresh.RefreshTokenResponseDTO;
import gateway.rest.controller.BaseController;
import service.auth.refresh.RefreshAccessTokenCommand;
import service.auth.refresh.RefreshAccessTokenResult;
import service.auth.refresh.RefreshAccessTokenService;

@WebServlet("/api/auth/refresh")
public class RefreshTokenController extends BaseController {

    @Inject
    private RefreshAccessTokenService refreshAccessTokenService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            // Parse request body
            RefreshTokenRequestDTO requestDTO = input(req, RefreshTokenRequestDTO.class);

            RefreshAccessTokenCommand command = new RefreshAccessTokenCommand(requestDTO.refreshToken);
            RefreshAccessTokenResult result = refreshAccessTokenService.execute(command);

            // Create response DTO
            RefreshTokenResponseDTO responseDTO = new RefreshTokenResponseDTO();
            responseDTO.accessToken = result.getAccessToken();

            success(res, HttpServletResponse.SC_OK, "Access token refreshed successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
