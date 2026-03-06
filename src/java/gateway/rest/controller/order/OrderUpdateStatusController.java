package gateway.rest.controller.order;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.order.update.UpdateOrderStatusRequestDTO;
import gateway.rest.dto.order.update.UpdateOrderStatusResponseDTO;
import gateway.rest.filter.JwtAuthenticationFilter;
import model.User;
import service.order.update.UpdateOrderStatusService;
import service.order.update.UpdateOrderStatusCommand;
import service.order.update.UpdateOrderStatusResult;

@WebServlet("/api/orders/update-status")
public class OrderUpdateStatusController extends BaseController {

    @Inject
    private UpdateOrderStatusService updateOrderStatusService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            User user = (User) req.getAttribute(JwtAuthenticationFilter.USER_ATTRIBUTE);

            UpdateOrderStatusRequestDTO requestDTO = input(req, UpdateOrderStatusRequestDTO.class);
            UpdateOrderStatusCommand command = new UpdateOrderStatusCommand(
                requestDTO.orderId,
                requestDTO.action
            );
            UpdateOrderStatusResult result = updateOrderStatusService.execute(command, user);
            UpdateOrderStatusResponseDTO responseDTO = new UpdateOrderStatusResponseDTO(result.getOrder());
            success(res, HttpServletResponse.SC_OK, "Order status updated successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
