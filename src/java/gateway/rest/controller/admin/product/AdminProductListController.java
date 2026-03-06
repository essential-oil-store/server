package gateway.rest.controller.admin.product;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exception.ValidationException;
import gateway.rest.controller.BaseController;
import gateway.rest.dto.admin.product.list.AdminProductListRequestDTO;
import gateway.rest.dto.admin.product.list.AdminProductListResponseDTO;
import service.admin.product.list.AdminProductListCommand;
import service.admin.product.list.AdminProductListResult;
import service.admin.product.list.AdminProductListService;

@WebServlet("/api/admin/products")
public class AdminProductListController extends BaseController {
    @Inject
    private AdminProductListService adminProductListService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            AdminProductListRequestDTO requestDTO = query(req, AdminProductListRequestDTO.class);
            AdminProductListCommand command = new AdminProductListCommand(
                    requestDTO.categoryId,
                    requestDTO.status,
                    requestDTO.createdFrom,
                    requestDTO.createdTo,
                    requestDTO.minPrice,
                    requestDTO.maxPrice,
                    requestDTO.keyword,
                    requestDTO.orderBy,
                    requestDTO.sortDirection,
                    requestDTO.page,
                    requestDTO.limit);
            AdminProductListResult result = adminProductListService.execute(command);
            AdminProductListResponseDTO responseDTO = new AdminProductListResponseDTO(
                    result.getProducts(),
                    result.getTotal(),
                    result.getLimit(),
                    result.getOffset());
            success(res, HttpServletResponse.SC_OK, "Admin products retrieved successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
