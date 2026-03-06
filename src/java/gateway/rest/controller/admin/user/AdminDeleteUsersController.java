package gateway.rest.controller.admin.user;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exception.ValidationException;
import gateway.rest.controller.BaseController;
import gateway.rest.dto.admin.user.delete.AdminDeleteUsersRequestDTO;
import gateway.rest.dto.admin.user.delete.AdminDeleteUsersResponseDTO;
import service.admin.user.delete.AdminDeleteUsersCommand;
import service.admin.user.delete.AdminDeleteUsersResult;
import service.admin.user.delete.AdminDeleteUsersService;

@WebServlet("/api/admin/users/delete")
public class AdminDeleteUsersController extends BaseController {
    @Inject
    private AdminDeleteUsersService adminDeleteUsersService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            AdminDeleteUsersRequestDTO requestDTO = input(req, AdminDeleteUsersRequestDTO.class);
            AdminDeleteUsersCommand command = new AdminDeleteUsersCommand(requestDTO.userIds);
            AdminDeleteUsersResult result = adminDeleteUsersService.execute(command);
            AdminDeleteUsersResponseDTO responseDTO = new AdminDeleteUsersResponseDTO(
                result.getRequestedCount(),
                result.getDeletedCount()
            );
            success(res, HttpServletResponse.SC_OK, "Admin users deleted successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
