package gateway.rest.controller.admin.product;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exception.BusinessException;
import exception.ValidationException;
import gateway.rest.controller.BaseController;
import gateway.rest.dto.admin.product.create.AdminCreateProductRequestDTO;
import gateway.rest.dto.admin.product.create.AdminCreateProductResponseDTO;
import service.admin.product.create.AdminCreateProductCommand;
import service.admin.product.create.AdminCreateProductResult;
import service.admin.product.create.AdminCreateProductService;

@WebServlet("/api/admin/products/create")
public class AdminCreateProductController extends BaseController {
    @Inject
    private AdminCreateProductService adminCreateProductService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            AdminCreateProductRequestDTO requestDTO = input(req, AdminCreateProductRequestDTO.class);

            AdminCreateProductCommand command = new AdminCreateProductCommand(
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
            AdminCreateProductResult result = adminCreateProductService.execute(command);
            AdminCreateProductResponseDTO responseDTO = new AdminCreateProductResponseDTO(result.getProduct());
            success(res, HttpServletResponse.SC_CREATED, "Admin product created successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
