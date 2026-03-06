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
import gateway.rest.dto.admin.category.create.AdminCreateCategoryRequestDTO;
import gateway.rest.dto.admin.category.create.AdminCreateCategoryResponseDTO;
import service.admin.category.create.AdminCreateCategoryCommand;
import service.admin.category.create.AdminCreateCategoryResult;
import service.admin.category.create.AdminCreateCategoryService;

@WebServlet("/api/admin/categories/create")
public class AdminCreateCategoryController extends BaseController {
    @Inject
    private AdminCreateCategoryService adminCreateCategoryService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            AdminCreateCategoryRequestDTO requestDTO = input(req, AdminCreateCategoryRequestDTO.class);
            AdminCreateCategoryCommand command = new AdminCreateCategoryCommand(
                requestDTO.name,
                requestDTO.description,
                requestDTO.image,
                requestDTO.parentId,
                requestDTO.status
            );
            AdminCreateCategoryResult result = adminCreateCategoryService.execute(command);
            AdminCreateCategoryResponseDTO responseDTO = new AdminCreateCategoryResponseDTO(result.getCategory());
            success(res, HttpServletResponse.SC_CREATED, "Admin category created successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
