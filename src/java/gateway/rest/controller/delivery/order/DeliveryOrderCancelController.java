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
import service.delivery.order.cancel.DeliveryCancelOrderCommand;
import service.delivery.order.cancel.DeliveryCancelOrderResult;
import service.delivery.order.cancel.DeliveryCancelOrderService;

@WebServlet("/api/delivery/orders/cancel")
public class DeliveryOrderCancelController extends BaseController {
    @Inject
    private DeliveryCancelOrderService deliverCancelOrderService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            User deliveryUser = (User) req.getAttribute(JwtAuthenticationFilter.USER_ATTRIBUTE);
            DeliveryOrderActionRequestDTO requestDTO = input(req, DeliveryOrderActionRequestDTO.class);

            DeliveryCancelOrderCommand command = new DeliveryCancelOrderCommand(requestDTO.orderId, requestDTO.note);
            DeliveryCancelOrderResult result = deliverCancelOrderService.execute(command, deliveryUser);
            DeliveryOrderActionResponseDTO responseDTO = new DeliveryOrderActionResponseDTO(result.getOrder());

            success(res, HttpServletResponse.SC_OK, "Order cancelled to pending successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
