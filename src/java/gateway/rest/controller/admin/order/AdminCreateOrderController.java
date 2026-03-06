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
import gateway.rest.dto.admin.order.create.AdminCreateOrderRequestDTO;
import gateway.rest.dto.admin.order.item.AdminOrderItemRequestDTO;
import gateway.rest.dto.admin.order.create.AdminCreateOrderResponseDTO;
import service.admin.order.create.AdminCreateOrderCommand;
import service.admin.order.create.AdminCreateOrderResult;
import service.admin.order.create.AdminCreateOrderService;
import service.admin.order.item.AdminOrderItemInput;

@WebServlet("/api/admin/orders/create")
public class AdminCreateOrderController extends BaseController {
    @Inject
    private AdminCreateOrderService adminCreateOrderService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            AdminCreateOrderRequestDTO requestDTO = input(req, AdminCreateOrderRequestDTO.class);
            AdminCreateOrderCommand command = new AdminCreateOrderCommand(
                requestDTO.userId,
                requestDTO.status,
                requestDTO.shippingAddress,
                requestDTO.shippingPhone,
                requestDTO.shippingName,
                requestDTO.notes,
                mapItems(requestDTO.items)
            );
            AdminCreateOrderResult result = adminCreateOrderService.execute(command);
            AdminCreateOrderResponseDTO responseDTO = new AdminCreateOrderResponseDTO(result.getOrder());
            success(res, HttpServletResponse.SC_CREATED, "Admin order created successfully", responseDTO);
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
