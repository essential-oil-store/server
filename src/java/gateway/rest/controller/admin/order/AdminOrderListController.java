package gateway.rest.controller.admin.order;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exception.ValidationException;
import gateway.rest.controller.BaseController;
import gateway.rest.dto.admin.order.list.AdminOrderListRequestDTO;
import gateway.rest.dto.admin.order.list.AdminOrderListResponseDTO;
import service.admin.order.list.AdminOrderListCommand;
import service.admin.order.list.AdminOrderListResult;
import service.admin.order.list.AdminOrderListService;

@WebServlet("/api/admin/orders")
public class AdminOrderListController extends BaseController {
    @Inject
    private AdminOrderListService adminOrderListService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            AdminOrderListRequestDTO requestDTO = query(req, AdminOrderListRequestDTO.class);
            AdminOrderListCommand command = new AdminOrderListCommand(
                requestDTO.userId,
                requestDTO.status,
                requestDTO.createdFrom,
                requestDTO.createdTo,
                requestDTO.minTotal,
                requestDTO.maxTotal,
                requestDTO.keyword,
                requestDTO.orderBy,
                requestDTO.sortDirection,
                requestDTO.page,
                requestDTO.limit
            );
            AdminOrderListResult result = adminOrderListService.execute(command);
            AdminOrderListResponseDTO responseDTO = new AdminOrderListResponseDTO(
                result.getOrders(),
                result.getTotal(),
                result.getLimit(),
                result.getOffset()
            );
            success(res, HttpServletResponse.SC_OK, "Admin orders retrieved successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
