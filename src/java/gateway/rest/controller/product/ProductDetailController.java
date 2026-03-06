package gateway.rest.controller.product;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.product.detail.ProductDetailRequestDTO;
import gateway.rest.dto.product.detail.ProductDetailResponseDTO;
import service.product.detail.ProductDetailService;
import service.product.detail.ProductDetailCommand;
import service.product.detail.ProductDetailResult;

@WebServlet("/api/products/detail")
public class ProductDetailController extends BaseController {

    @Inject
    private ProductDetailService productDetailService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            ProductDetailRequestDTO requestDTO = query(req, ProductDetailRequestDTO.class);
            ProductDetailCommand command = new ProductDetailCommand(requestDTO.id);

            // Get product detail
            ProductDetailResult result = productDetailService.execute(command);

            // Convert result to response DTO
            ProductDetailResponseDTO responseDTO = new ProductDetailResponseDTO(result.getProduct());
            success(res, HttpServletResponse.SC_OK, "Product retrieved successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
