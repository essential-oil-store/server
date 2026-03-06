package gateway.rest.controller.user;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.user.UserResponseDTO;
import gateway.rest.dto.user.changepassword.ChangePasswordRequestDTO;
import gateway.rest.filter.JwtAuthenticationFilter;
import model.User;
import service.user.changepassword.ChangeUserPasswordCommand;
import service.user.changepassword.ChangeUserPasswordResult;
import service.user.changepassword.ChangeUserPasswordService;

@WebServlet("/api/user/change-password")
public class UserChangePasswordController extends BaseController {

    @Inject
    private ChangeUserPasswordService changeUserPasswordService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            User user = (User) req.getAttribute(JwtAuthenticationFilter.USER_ATTRIBUTE);
            ChangePasswordRequestDTO requestDTO = input(req, ChangePasswordRequestDTO.class);

            ChangeUserPasswordCommand command = new ChangeUserPasswordCommand(
                user,
                requestDTO.currentPassword,
                requestDTO.newPassword
            );
            ChangeUserPasswordResult result = changeUserPasswordService.execute(command);
            UserResponseDTO responseDTO = new UserResponseDTO(result.getUser());
            success(res, HttpServletResponse.SC_OK, "Password changed successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
