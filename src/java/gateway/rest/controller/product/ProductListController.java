package gateway.rest.controller.product;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.product.list.ProductListRequestDTO;
import gateway.rest.dto.product.list.ProductListResponseDTO;
import service.product.list.ProductListService;
import service.product.list.ProductListCommand;
import service.product.list.ProductListResult;

@WebServlet("/api/products")
public class ProductListController extends BaseController {

    @Inject
    private ProductListService productListService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            ProductListRequestDTO requestDTO = query(req, ProductListRequestDTO.class);
            ProductListCommand command = new ProductListCommand(
                requestDTO.search,
                requestDTO.categoryId,
                requestDTO.recursive,
                requestDTO.status,
                requestDTO.minPrice,
                requestDTO.maxPrice,
                requestDTO.orderBy,
                requestDTO.sortDirection,
                requestDTO.limit,
                requestDTO.offset
            );

            // Get product list
            ProductListResult result = productListService.execute(command);

            // Convert result to response DTO
            ProductListResponseDTO responseDTO = new ProductListResponseDTO(result.getProducts(), result.getTotal(), result.getLimit(), result.getOffset());
            success(res, HttpServletResponse.SC_OK, "Products retrieved successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
