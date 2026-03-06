package gateway.rest.controller.delivery.order;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.delivery.order.action.DeliveryOrderActionRequestDTO;
import gateway.rest.dto.delivery.order.action.DeliveryOrderActionResponseDTO;
import gateway.rest.filter.JwtAuthenticationFilter;
import model.User;
import service.delivery.order.complete.DeliveryCompleteOrderCommand;
import service.delivery.order.complete.DeliveryCompleteOrderResult;
import service.delivery.order.complete.DeliveryCompleteOrderService;

@WebServlet("/api/delivery/orders/complete")
public class DeliveryOrderCompleteController extends BaseController {
    @Inject
    private DeliveryCompleteOrderService deliverCompleteOrderService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            User deliveryUser = (User) req.getAttribute(JwtAuthenticationFilter.USER_ATTRIBUTE);
            DeliveryOrderActionRequestDTO requestDTO = input(req, DeliveryOrderActionRequestDTO.class);

            DeliveryCompleteOrderCommand command = new DeliveryCompleteOrderCommand(requestDTO.orderId);
            DeliveryCompleteOrderResult result = deliverCompleteOrderService.execute(command, deliveryUser);
            DeliveryOrderActionResponseDTO responseDTO = new DeliveryOrderActionResponseDTO(result.getOrder());

            success(res, HttpServletResponse.SC_OK, "Order completed successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
