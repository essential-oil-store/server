package gateway.rest.controller.auth;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.dto.auth.register.RegisterRequestDTO;
import gateway.rest.dto.auth.register.RegisterResponseDTO;
import gateway.rest.controller.BaseController;
import service.auth.register.RegisterCommand;
import service.auth.register.RegisterService;

@WebServlet("/api/auth/register")
public class RegisterController extends BaseController {

    @Inject
    private RegisterService registerService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            RegisterRequestDTO registerRequest = input(req, RegisterRequestDTO.class);
            RegisterCommand command = new RegisterCommand(registerRequest.email, registerRequest.password, registerRequest.fullName);

            // register user
            registerService.execute(command);
            RegisterResponseDTO responseDTO = new RegisterResponseDTO();

            success(res, HttpServletResponse.SC_CREATED, "Registration successful", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
