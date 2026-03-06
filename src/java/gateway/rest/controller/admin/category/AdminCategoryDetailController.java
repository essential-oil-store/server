package gateway.rest.controller.admin.category;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exception.BusinessException;
import exception.ValidationException;
import gateway.rest.controller.BaseController;
import gateway.rest.dto.admin.category.detail.AdminCategoryDetailRequestDTO;
import gateway.rest.dto.admin.category.detail.AdminCategoryDetailResponseDTO;
import service.admin.category.detail.AdminCategoryDetailCommand;
import service.admin.category.detail.AdminCategoryDetailResult;
import service.admin.category.detail.AdminCategoryDetailService;

@WebServlet("/api/admin/categories/detail")
public class AdminCategoryDetailController extends BaseController {
    @Inject
    private AdminCategoryDetailService adminCategoryDetailService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            AdminCategoryDetailRequestDTO requestDTO = query(req, AdminCategoryDetailRequestDTO.class);
            AdminCategoryDetailCommand command = new AdminCategoryDetailCommand(requestDTO.id);
            AdminCategoryDetailResult result = adminCategoryDetailService.execute(command);
            AdminCategoryDetailResponseDTO responseDTO = new AdminCategoryDetailResponseDTO(result.getCategory());
            success(res, HttpServletResponse.SC_OK, "Admin category retrieved successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
