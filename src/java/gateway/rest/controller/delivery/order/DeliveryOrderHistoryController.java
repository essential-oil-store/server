package gateway.rest.controller.delivery.order;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.delivery.order.history.DeliveryOrderHistoryRequestDTO;
import gateway.rest.dto.delivery.order.history.DeliveryOrderHistoryResponseDTO;
import gateway.rest.filter.JwtAuthenticationFilter;
import model.User;
import service.delivery.order.history.DeliveryOrderHistoryCommand;
import service.delivery.order.history.DeliveryOrderHistoryResult;
import service.delivery.order.history.DeliveryOrderHistoryService;

@WebServlet("/api/delivery/orders/history")
public class DeliveryOrderHistoryController extends BaseController {
    @Inject
    private DeliveryOrderHistoryService deliveryOrderHistoryService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            User deliveryUser = (User) req.getAttribute(JwtAuthenticationFilter.USER_ATTRIBUTE);
            DeliveryOrderHistoryRequestDTO requestDTO = query(req, DeliveryOrderHistoryRequestDTO.class);

            DeliveryOrderHistoryCommand command = new DeliveryOrderHistoryCommand(
                deliveryUser.getId(),
                requestDTO.assignmentStatus,
                requestDTO.orderStatus,
                requestDTO.page,
                requestDTO.limit
            );
            DeliveryOrderHistoryResult result = deliveryOrderHistoryService.execute(command);
            DeliveryOrderHistoryResponseDTO responseDTO = new DeliveryOrderHistoryResponseDTO(
                result.getRecords(),
                result.getTotal(),
                result.getLimit(),
                result.getOffset()
            );

            success(res, HttpServletResponse.SC_OK, "Delivery order history retrieved successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
