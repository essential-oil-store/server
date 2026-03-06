package gateway.rest.controller.admin.order;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exception.ValidationException;
import gateway.rest.controller.BaseController;
import gateway.rest.dto.admin.order.detail.AdminOrderDetailRequestDTO;
import gateway.rest.dto.admin.order.detail.AdminOrderDetailResponseDTO;
import service.admin.order.detail.AdminOrderDetailCommand;
import service.admin.order.detail.AdminOrderDetailResult;
import service.admin.order.detail.AdminOrderDetailService;

@WebServlet("/api/admin/orders/detail")
public class AdminOrderDetailController extends BaseController {
    @Inject
    private AdminOrderDetailService adminOrderDetailService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            AdminOrderDetailRequestDTO requestDTO = query(req, AdminOrderDetailRequestDTO.class);
            AdminOrderDetailCommand command = new AdminOrderDetailCommand(requestDTO.id);
            AdminOrderDetailResult result = adminOrderDetailService.execute(command);
            AdminOrderDetailResponseDTO responseDTO = new AdminOrderDetailResponseDTO(result.getOrder());
            success(res, HttpServletResponse.SC_OK, "Admin order retrieved successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
