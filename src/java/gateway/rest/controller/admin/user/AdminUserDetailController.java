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
import gateway.rest.dto.admin.user.detail.AdminUserDetailRequestDTO;
import gateway.rest.dto.admin.user.detail.AdminUserDetailResponseDTO;
import service.admin.user.detail.AdminUserDetailCommand;
import service.admin.user.detail.AdminUserDetailResult;
import service.admin.user.detail.AdminUserDetailService;

@WebServlet("/api/admin/users/detail")
public class AdminUserDetailController extends BaseController {
    @Inject
    private AdminUserDetailService adminUserDetailService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            AdminUserDetailRequestDTO requestDTO = query(req, AdminUserDetailRequestDTO.class);
            AdminUserDetailCommand command = new AdminUserDetailCommand(requestDTO.id);
            AdminUserDetailResult result = adminUserDetailService.execute(command);
            AdminUserDetailResponseDTO responseDTO = new AdminUserDetailResponseDTO(result.getUser());
            success(res, HttpServletResponse.SC_OK, "Admin user retrieved successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
