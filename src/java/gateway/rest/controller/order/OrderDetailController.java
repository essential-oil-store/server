package gateway.rest.controller.order;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.order.detail.OrderDetailRequestDTO;
import gateway.rest.dto.order.detail.OrderDetailResponseDTO;
import gateway.rest.filter.JwtAuthenticationFilter;
import model.User;
import service.order.detail.OrderDetailService;
import service.order.detail.OrderDetailCommand;
import service.order.detail.OrderDetailResult;

@WebServlet("/api/orders/detail")
public class OrderDetailController extends BaseController {

    @Inject
    private OrderDetailService orderDetailService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            User user = (User) req.getAttribute(JwtAuthenticationFilter.USER_ATTRIBUTE);

            OrderDetailRequestDTO requestDTO = query(req, OrderDetailRequestDTO.class);
            OrderDetailCommand command = new OrderDetailCommand(requestDTO.id);
            OrderDetailResult result = orderDetailService.execute(command, user);
            OrderDetailResponseDTO responseDTO = new OrderDetailResponseDTO(result.getOrder(), result.getItems());
            success(res, HttpServletResponse.SC_OK, "Order retrieved successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
