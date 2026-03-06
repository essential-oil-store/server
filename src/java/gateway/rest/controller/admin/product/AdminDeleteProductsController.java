package gateway.rest.controller.admin.product;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exception.ValidationException;
import gateway.rest.controller.BaseController;
import gateway.rest.dto.admin.product.delete.AdminDeleteProductsRequestDTO;
import gateway.rest.dto.admin.product.delete.AdminDeleteProductsResponseDTO;
import service.admin.product.delete.AdminDeleteProductsCommand;
import service.admin.product.delete.AdminDeleteProductsResult;
import service.admin.product.delete.AdminDeleteProductsService;

@WebServlet("/api/admin/products/delete")
public class AdminDeleteProductsController extends BaseController {
    @Inject
    private AdminDeleteProductsService adminDeleteProductsService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            AdminDeleteProductsRequestDTO requestDTO = input(req, AdminDeleteProductsRequestDTO.class);
            AdminDeleteProductsCommand command = new AdminDeleteProductsCommand(requestDTO.productIds);
            AdminDeleteProductsResult result = adminDeleteProductsService.execute(command);
            AdminDeleteProductsResponseDTO responseDTO = new AdminDeleteProductsResponseDTO(
                result.getRequestedCount(),
                result.getDeletedCount()
            );
            success(res, HttpServletResponse.SC_OK, "Admin products deleted successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
