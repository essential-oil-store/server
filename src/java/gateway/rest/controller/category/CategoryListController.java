package gateway.rest.controller.category;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.category.CategoryListResponseDTO;
import gateway.rest.dto.category.list.CategoryListRequestDTO;
import service.category.list.CategoryListService;
import service.category.list.CategoryListCommand;
import service.category.list.CategoryListResult;

@WebServlet("/api/categories")
public class CategoryListController extends BaseController {

    @Inject
    private CategoryListService categoryListService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            CategoryListRequestDTO requestDTO = query(req, CategoryListRequestDTO.class);
            CategoryListCommand command = new CategoryListCommand(requestDTO.parentId, requestDTO.root, requestDTO.active);

            // Get category list
            CategoryListResult result = categoryListService.execute(command);

            // Convert result to response DTO
            CategoryListResponseDTO responseDTO = new CategoryListResponseDTO(result.getCategories());
            success(res, HttpServletResponse.SC_OK, "Categories retrieved successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
