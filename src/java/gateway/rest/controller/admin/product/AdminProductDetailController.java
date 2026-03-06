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
import gateway.rest.dto.admin.product.detail.AdminProductDetailRequestDTO;
import gateway.rest.dto.admin.product.detail.AdminProductDetailResponseDTO;
import service.admin.product.detail.AdminProductDetailCommand;
import service.admin.product.detail.AdminProductDetailResult;
import service.admin.product.detail.AdminProductDetailService;

@WebServlet("/api/admin/products/detail")
public class AdminProductDetailController extends BaseController {
    @Inject
    private AdminProductDetailService adminProductDetailService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            AdminProductDetailRequestDTO requestDTO = query(req, AdminProductDetailRequestDTO.class);
            AdminProductDetailCommand command = new AdminProductDetailCommand(requestDTO.id);
            AdminProductDetailResult result = adminProductDetailService.execute(command);
            AdminProductDetailResponseDTO responseDTO = new AdminProductDetailResponseDTO(result.getProduct());
            success(res, HttpServletResponse.SC_OK, "Admin product retrieved successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
