package gateway.rest.controller.admin.category;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exception.ValidationException;
import gateway.rest.controller.BaseController;
import gateway.rest.dto.admin.category.list.AdminCategoryListRequestDTO;
import gateway.rest.dto.admin.category.list.AdminCategoryListResponseDTO;
import service.admin.category.list.AdminCategoryListCommand;
import service.admin.category.list.AdminCategoryListResult;
import service.admin.category.list.AdminCategoryListService;

@WebServlet("/api/admin/categories")
public class AdminCategoryListController extends BaseController {
    @Inject
    private AdminCategoryListService adminCategoryListService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            AdminCategoryListRequestDTO requestDTO = query(req, AdminCategoryListRequestDTO.class);
            AdminCategoryListCommand command = new AdminCategoryListCommand(
                requestDTO.parentId,
                requestDTO.root,
                requestDTO.status,
                requestDTO.createdFrom,
                requestDTO.createdTo,
                requestDTO.keyword,
                requestDTO.orderBy,
                requestDTO.sortDirection,
                requestDTO.page,
                requestDTO.limit
            );
            AdminCategoryListResult result = adminCategoryListService.execute(command);
            AdminCategoryListResponseDTO responseDTO = new AdminCategoryListResponseDTO(
                result.getCategories(),
                result.getTotal(),
                result.getLimit(),
                result.getOffset()
            );
            success(res, HttpServletResponse.SC_OK, "Admin categories retrieved successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
