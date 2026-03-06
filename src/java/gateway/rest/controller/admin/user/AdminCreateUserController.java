package gateway.rest.controller.admin.user;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exception.BusinessException;
import exception.ValidationException;
import gateway.rest.controller.BaseController;
import gateway.rest.dto.admin.user.create.AdminCreateUserRequestDTO;
import gateway.rest.dto.admin.user.create.AdminCreateUserResponseDTO;
import service.admin.user.create.AdminCreateUserCommand;
import service.admin.user.create.AdminCreateUserResult;
import service.admin.user.create.AdminCreateUserService;

@WebServlet("/api/admin/users/create")
public class AdminCreateUserController extends BaseController {
    @Inject
    private AdminCreateUserService adminCreateUserService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            AdminCreateUserRequestDTO requestDTO = input(req, AdminCreateUserRequestDTO.class);

            AdminCreateUserCommand command = new AdminCreateUserCommand(
                requestDTO.email,
                requestDTO.password,
                requestDTO.fullName,
                requestDTO.avatar,
                requestDTO.role,
                requestDTO.status
            );
            AdminCreateUserResult result = adminCreateUserService.execute(command);
            AdminCreateUserResponseDTO responseDTO = new AdminCreateUserResponseDTO(result.getUser());
            success(res, HttpServletResponse.SC_CREATED, "Admin user created successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
