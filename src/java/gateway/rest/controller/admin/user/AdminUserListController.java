package gateway.rest.controller.admin.user;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exception.ValidationException;
import gateway.rest.controller.BaseController;
import gateway.rest.dto.admin.user.list.AdminUserListRequestDTO;
import gateway.rest.dto.admin.user.list.AdminUserListResponseDTO;
import service.admin.user.list.AdminUserListCommand;
import service.admin.user.list.AdminUserListResult;
import service.admin.user.list.AdminUserListService;

@WebServlet("/api/admin/users")
public class AdminUserListController extends BaseController {
    @Inject
    private AdminUserListService adminUserListService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            AdminUserListRequestDTO requestDTO = query(req, AdminUserListRequestDTO.class);
            AdminUserListCommand command = new AdminUserListCommand(
                requestDTO.role,
                requestDTO.status,
                requestDTO.createdFrom,
                requestDTO.createdTo,
                requestDTO.keyword,
                requestDTO.orderBy,
                requestDTO.sortDirection,
                requestDTO.page,
                requestDTO.limit
            );
            AdminUserListResult result = adminUserListService.execute(command);
            AdminUserListResponseDTO responseDTO = new AdminUserListResponseDTO(
                result.getUsers(),
                result.getTotal(),
                result.getLimit(),
                result.getOffset()
            );
            success(res, HttpServletResponse.SC_OK, "Admin users retrieved successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
