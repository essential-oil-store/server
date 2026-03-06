package gateway.rest.controller.admin.product;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.admin.product.update.AdminUpdateProductRequestDTO;
import gateway.rest.dto.admin.product.update.AdminUpdateProductResponseDTO;
import service.admin.product.update.AdminUpdateProductCommand;
import service.admin.product.update.AdminUpdateProductResult;
import service.admin.product.update.AdminUpdateProductService;

@WebServlet("/api/admin/products/update")
public class AdminUpdateProductController extends BaseController {
    @Inject
    private AdminUpdateProductService adminUpdateProductService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            AdminUpdateProductRequestDTO requestDTO = input(req, AdminUpdateProductRequestDTO.class);

            AdminUpdateProductCommand command = new AdminUpdateProductCommand(
                requestDTO.productId,
                requestDTO.name,
                requestDTO.shortDescription,
                requestDTO.description,
                requestDTO.price,
                requestDTO.originalPrice,
                requestDTO.image,
                requestDTO.categoryId,
                requestDTO.status,
                requestDTO.stock,
                requestDTO.soldCount
            );
            AdminUpdateProductResult result = adminUpdateProductService.execute(command);
            AdminUpdateProductResponseDTO responseDTO = new AdminUpdateProductResponseDTO(result.getProduct());
            success(res, HttpServletResponse.SC_OK, "Admin product updated successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
