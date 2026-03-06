package gateway.rest.controller.category;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.category.root.CategoryRootResponseDTO;
import service.category.root.CategoryRootService;
import service.category.root.CategoryRootCommand;
import service.category.root.CategoryRootResult;

@WebServlet("/api/categories/root")
public class CategoryRootController extends BaseController {

    @Inject
    private CategoryRootService categoryRootService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            // Convert request to command (no parameters needed)
            CategoryRootCommand command = new CategoryRootCommand();

            // Get root categories
            CategoryRootResult result = categoryRootService.execute(command);

            // Convert result to response DTO
            CategoryRootResponseDTO responseDTO = new CategoryRootResponseDTO(result.getCategories());
            success(res, HttpServletResponse.SC_OK, "Root categories retrieved successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
