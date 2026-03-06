package gateway.rest.controller.auth;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.dto.auth.me.MeResponseDTO;
import gateway.rest.filter.JwtAuthenticationFilter;
import gateway.rest.controller.BaseController;
import model.User;

@WebServlet("/api/auth/me")
public class MeController extends BaseController {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            // Get current user from request (set by JwtAuthenticationFilter)
            User user = (User) req.getAttribute(JwtAuthenticationFilter.USER_ATTRIBUTE);

            // Convert to response DTO
            MeResponseDTO responseDTO = new MeResponseDTO(user);

            success(res, HttpServletResponse.SC_OK, "User information retrieved successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
