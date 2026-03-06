package gateway.rest.controller.user;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.user.UserResponseDTO;
import gateway.rest.dto.user.updateinfo.UpdateUserInfoRequestDTO;
import gateway.rest.filter.JwtAuthenticationFilter;
import model.User;
import service.user.updateinfo.UpdateUserInfoCommand;
import service.user.updateinfo.UpdateUserInfoResult;
import service.user.updateinfo.UpdateUserInfoService;

@WebServlet("/api/user/update-info")
public class UserUpdateInfoController extends BaseController {

    @Inject
    private UpdateUserInfoService updateUserInfoService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            User user = (User) req.getAttribute(JwtAuthenticationFilter.USER_ATTRIBUTE);
            UpdateUserInfoRequestDTO requestDTO = input(req, UpdateUserInfoRequestDTO.class);

            UpdateUserInfoCommand command = new UpdateUserInfoCommand(user, requestDTO.fullName);
            UpdateUserInfoResult result = updateUserInfoService.execute(command);
            UserResponseDTO responseDTO = new UserResponseDTO(result.getUser());
            success(res, HttpServletResponse.SC_OK, "User information updated successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
