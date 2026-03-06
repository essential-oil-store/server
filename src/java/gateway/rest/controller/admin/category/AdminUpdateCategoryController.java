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
import gateway.rest.dto.admin.category.update.AdminUpdateCategoryRequestDTO;
import gateway.rest.dto.admin.category.update.AdminUpdateCategoryResponseDTO;
import service.admin.category.update.AdminUpdateCategoryCommand;
import service.admin.category.update.AdminUpdateCategoryResult;
import service.admin.category.update.AdminUpdateCategoryService;

@WebServlet("/api/admin/categories/update")
public class AdminUpdateCategoryController extends BaseController {
    @Inject
    private AdminUpdateCategoryService adminUpdateCategoryService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            AdminUpdateCategoryRequestDTO requestDTO = input(req, AdminUpdateCategoryRequestDTO.class);
            AdminUpdateCategoryCommand command = new AdminUpdateCategoryCommand(
                requestDTO.categoryId,
                requestDTO.name,
                requestDTO.description,
                requestDTO.parentId,
                requestDTO.setRoot,
                requestDTO.status
            );
            AdminUpdateCategoryResult result = adminUpdateCategoryService.execute(command);
            AdminUpdateCategoryResponseDTO responseDTO = new AdminUpdateCategoryResponseDTO(result.getCategory());
            success(res, HttpServletResponse.SC_OK, "Admin category updated successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
