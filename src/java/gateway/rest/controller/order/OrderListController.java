package gateway.rest.controller.order;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.order.list.OrderListResponseDTO;
import gateway.rest.filter.JwtAuthenticationFilter;
import model.User;
import service.order.list.OrderListService;
import service.order.list.OrderListCommand;
import service.order.list.OrderListResult;

@WebServlet("/api/orders")
public class OrderListController extends BaseController {

    @Inject
    private OrderListService orderListService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            User user = (User) req.getAttribute(JwtAuthenticationFilter.USER_ATTRIBUTE);

            OrderListCommand command = new OrderListCommand();
            OrderListResult result = orderListService.execute(command, user);
            OrderListResponseDTO responseDTO = new OrderListResponseDTO(result.getOrders());
            success(res, HttpServletResponse.SC_OK, "Orders retrieved successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
