package gateway.rest.controller.category;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.category.CategoryResponseDTO;
import gateway.rest.dto.category.detail.CategoryDetailRequestDTO;
import service.category.detail.CategoryDetailService;
import service.category.detail.CategoryDetailCommand;
import service.category.detail.CategoryDetailResult;

@WebServlet("/api/categories/detail")
public class CategoryDetailController extends BaseController {

    @Inject
    private CategoryDetailService categoryDetailService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            CategoryDetailRequestDTO requestDTO = query(req, CategoryDetailRequestDTO.class);
            CategoryDetailCommand command = new CategoryDetailCommand(requestDTO.id);

            // Get category detail
            CategoryDetailResult result = categoryDetailService.execute(command);

            // Convert result to response DTO
            CategoryResponseDTO responseDTO = new CategoryResponseDTO(result.getCategory());
            success(res, HttpServletResponse.SC_OK, "Category retrieved successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
