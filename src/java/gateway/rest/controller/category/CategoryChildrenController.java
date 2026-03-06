package gateway.rest.controller.category;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.category.children.CategoryChildrenRequestDTO;
import gateway.rest.dto.category.children.CategoryChildrenResponseDTO;
import service.category.children.CategoryChildrenService;
import service.category.children.CategoryChildrenCommand;
import service.category.children.CategoryChildrenResult;

@WebServlet("/api/categories/children")
public class CategoryChildrenController extends BaseController {

    @Inject
    private CategoryChildrenService categoryChildrenService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            CategoryChildrenRequestDTO requestDTO = query(req, CategoryChildrenRequestDTO.class);
            CategoryChildrenCommand command = new CategoryChildrenCommand(requestDTO.parentId);

            // Get children categories
            CategoryChildrenResult result = categoryChildrenService.execute(command);

            // Convert result to response DTO
            CategoryChildrenResponseDTO responseDTO = new CategoryChildrenResponseDTO(result.getCategories());
            success(res, HttpServletResponse.SC_OK, "Children categories retrieved successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
