package gateway.rest.controller.admin.order;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exception.ValidationException;
import gateway.rest.controller.BaseController;
import gateway.rest.dto.admin.order.item.AdminOrderItemRequestDTO;
import gateway.rest.dto.admin.order.update.AdminUpdateOrderRequestDTO;
import gateway.rest.dto.admin.order.update.AdminUpdateOrderResponseDTO;
import service.admin.order.item.AdminOrderItemInput;
import service.admin.order.update.AdminUpdateOrderCommand;
import service.admin.order.update.AdminUpdateOrderResult;
import service.admin.order.update.AdminUpdateOrderService;

@WebServlet("/api/admin/orders/update")
public class AdminUpdateOrderController extends BaseController {
    @Inject
    private AdminUpdateOrderService adminUpdateOrderService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            AdminUpdateOrderRequestDTO requestDTO = input(req, AdminUpdateOrderRequestDTO.class);
            AdminUpdateOrderCommand command = new AdminUpdateOrderCommand(
                requestDTO.orderId,
                requestDTO.status,
                requestDTO.shippingAddress,
                requestDTO.shippingPhone,
                requestDTO.shippingName,
                requestDTO.notes,
                mapItems(requestDTO.items)
            );
            AdminUpdateOrderResult result = adminUpdateOrderService.execute(command);
            AdminUpdateOrderResponseDTO responseDTO = new AdminUpdateOrderResponseDTO(result.getOrder());
            success(res, HttpServletResponse.SC_OK, "Admin order updated successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }

    private List<AdminOrderItemInput> mapItems(List<AdminOrderItemRequestDTO> items) {
        List<AdminOrderItemInput> mappedItems = new ArrayList<>();
        if (items == null) {
            return mappedItems;
        }
        for (AdminOrderItemRequestDTO item : items) {
            if (item == null) {
                continue;
            }
            mappedItems.add(new AdminOrderItemInput(item.productId, item.quantity));
        }
        return mappedItems;
    }
}
