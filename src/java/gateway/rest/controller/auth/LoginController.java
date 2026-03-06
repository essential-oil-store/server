package gateway.rest.controller.auth;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.dto.auth.login.LoginRequestDTO;
import gateway.rest.dto.auth.login.LoginResponseDTO;
import gateway.rest.controller.BaseController;
import service.auth.login.LoginCommand;
import service.auth.login.LoginResult;
import service.auth.login.LoginService;

@WebServlet("/api/auth/login")
public class LoginController extends BaseController {

    @Inject
    private LoginService loginService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            LoginRequestDTO loginRequest = input(req, LoginRequestDTO.class);
            LoginCommand command = new LoginCommand(loginRequest.email, loginRequest.password);

            // login
            LoginResult loginResult = loginService.execute(command);
            LoginResponseDTO responseDTO = new LoginResponseDTO(loginResult.getAccessToken(), loginResult.getRefreshToken());

            success(res, HttpServletResponse.SC_OK, "Login successful", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
