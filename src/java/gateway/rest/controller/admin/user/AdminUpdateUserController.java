package gateway.rest.controller.admin.user;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.admin.user.update.AdminUpdateUserRequestDTO;
import gateway.rest.dto.admin.user.update.AdminUpdateUserResponseDTO;
import service.admin.user.update.AdminUpdateUserCommand;
import service.admin.user.update.AdminUpdateUserResult;
import service.admin.user.update.AdminUpdateUserService;

@WebServlet("/api/admin/users/update")
public class AdminUpdateUserController extends BaseController {
    @Inject
    private AdminUpdateUserService adminUpdateUserService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            AdminUpdateUserRequestDTO requestDTO = input(req, AdminUpdateUserRequestDTO.class);

            AdminUpdateUserCommand command = new AdminUpdateUserCommand(
                requestDTO.userId,
                requestDTO.email,
                requestDTO.password,
                requestDTO.fullName,
                requestDTO.avatar,
                requestDTO.role,
                requestDTO.status
            );
            AdminUpdateUserResult result = adminUpdateUserService.execute(command);
            AdminUpdateUserResponseDTO responseDTO = new AdminUpdateUserResponseDTO(result.getUser());
            success(res, HttpServletResponse.SC_OK, "Admin user updated successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
