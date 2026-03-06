package gateway.rest.controller.delivery.order;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.delivery.order.list.DeliveryOrderListRequestDTO;
import gateway.rest.dto.delivery.order.list.DeliveryOrderListResponseDTO;
import gateway.rest.filter.JwtAuthenticationFilter;
import model.User;
import service.delivery.order.listshipping.DeliveryShippingOrderListCommand;
import service.delivery.order.listshipping.DeliveryShippingOrderListResult;
import service.delivery.order.listshipping.DeliveryShippingOrderListService;

@WebServlet("/api/delivery/orders/shipping")
public class DeliveryShippingOrderListController extends BaseController {
    @Inject
    private DeliveryShippingOrderListService deliverShippingOrderListService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            User deliveryUser = (User) req.getAttribute(JwtAuthenticationFilter.USER_ATTRIBUTE);
            DeliveryOrderListRequestDTO requestDTO = query(req, DeliveryOrderListRequestDTO.class);
            DeliveryShippingOrderListCommand command = new DeliveryShippingOrderListCommand(
                deliveryUser.getId(),
                requestDTO.page,
                requestDTO.limit
            );

            DeliveryShippingOrderListResult result = deliverShippingOrderListService.execute(command);
            DeliveryOrderListResponseDTO responseDTO = new DeliveryOrderListResponseDTO(
                result.getOrders(),
                result.getTotal(),
                result.getLimit(),
                result.getOffset()
            );
            success(res, HttpServletResponse.SC_OK, "Shipping orders retrieved successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
