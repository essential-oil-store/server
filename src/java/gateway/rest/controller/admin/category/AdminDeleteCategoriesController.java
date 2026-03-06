package gateway.rest.controller.admin.category;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exception.ValidationException;
import gateway.rest.controller.BaseController;
import gateway.rest.dto.admin.category.delete.AdminDeleteCategoriesRequestDTO;
import gateway.rest.dto.admin.category.delete.AdminDeleteCategoriesResponseDTO;
import service.admin.category.delete.AdminDeleteCategoriesCommand;
import service.admin.category.delete.AdminDeleteCategoriesResult;
import service.admin.category.delete.AdminDeleteCategoriesService;

@WebServlet("/api/admin/categories/delete")
public class AdminDeleteCategoriesController extends BaseController {
    @Inject
    private AdminDeleteCategoriesService adminDeleteCategoriesService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            AdminDeleteCategoriesRequestDTO requestDTO = input(req, AdminDeleteCategoriesRequestDTO.class);
            AdminDeleteCategoriesCommand command = new AdminDeleteCategoriesCommand(requestDTO.categoryIds);
            AdminDeleteCategoriesResult result = adminDeleteCategoriesService.execute(command);
            AdminDeleteCategoriesResponseDTO responseDTO = new AdminDeleteCategoriesResponseDTO(
                result.getRequestedCount(),
                result.getDeletedCount()
            );
            success(res, HttpServletResponse.SC_OK, "Admin categories deleted successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
