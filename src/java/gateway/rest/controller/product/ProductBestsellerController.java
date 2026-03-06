package gateway.rest.controller.product;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.product.list.ProductBestsellerRequestDTO;
import gateway.rest.dto.product.list.ProductListResponseDTO;
import model.Product;
import service.product.list.ProductListService;
import service.product.list.ProductListCommand;
import service.product.list.ProductListResult;

@WebServlet("/api/products/bestsellers")
public class ProductBestsellerController extends BaseController {

    @Inject
    private ProductListService productListService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            ProductBestsellerRequestDTO requestDTO = query(req, ProductBestsellerRequestDTO.class);

            Integer limit = requestDTO != null ? requestDTO.limit : null;
            String status = (requestDTO != null && requestDTO.status != null)
                ? requestDTO.status
                : Product.STATUS_ACTIVE;

            // Use existing ProductListCommand / service with orderBy = sold_count, DESC
            ProductListCommand command = new ProductListCommand(
                null,                      // search
                null,                      // categoryId
                false,                     // recursive
                status,                    // status
                null,                      // minPrice
                null,                      // maxPrice
                "sold_count",              // orderBy
                "DESC",                    // sortDirection
                limit,                     // limit (defaults handled in command)
                0                          // offset
            );

            ProductListResult result = productListService.execute(command);

            ProductListResponseDTO responseDTO = new ProductListResponseDTO(
                result.getProducts(),
                result.getTotal(),
                result.getLimit(),
                result.getOffset()
            );
            success(res, HttpServletResponse.SC_OK, "Bestseller products retrieved successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
