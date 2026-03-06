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
import service.delivery.order.receive.DeliveryReceiveOrderCommand;
import service.delivery.order.receive.DeliveryReceiveOrderResult;
import service.delivery.order.receive.DeliveryReceiveOrderService;

@WebServlet("/api/delivery/orders/receive")
public class DeliveryOrderReceiveController extends BaseController {
    @Inject
    private DeliveryReceiveOrderService deliverReceiveOrderService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            User deliveryUser = (User) req.getAttribute(JwtAuthenticationFilter.USER_ATTRIBUTE);
            DeliveryOrderActionRequestDTO requestDTO = input(req, DeliveryOrderActionRequestDTO.class);

            DeliveryReceiveOrderCommand command = new DeliveryReceiveOrderCommand(requestDTO.orderId);
            DeliveryReceiveOrderResult result = deliverReceiveOrderService.execute(command, deliveryUser);
            DeliveryOrderActionResponseDTO responseDTO = new DeliveryOrderActionResponseDTO(result.getOrder());

            success(res, HttpServletResponse.SC_OK, "Order received successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
