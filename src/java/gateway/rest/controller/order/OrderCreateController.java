package gateway.rest.controller.order;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.order.create.CreateOrderRequestDTO;
import gateway.rest.dto.order.create.CreateOrderResponseDTO;
import gateway.rest.filter.JwtAuthenticationFilter;
import model.User;
import service.order.create.CreateOrderService;
import service.order.create.CreateOrderCommand;
import service.order.create.CreateOrderResult;

@WebServlet("/api/orders/create")
public class OrderCreateController extends BaseController {

    @Inject
    private CreateOrderService createOrderService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            User user = (User) req.getAttribute(JwtAuthenticationFilter.USER_ATTRIBUTE);

            CreateOrderRequestDTO requestDTO = input(req, CreateOrderRequestDTO.class);
            CreateOrderCommand command = new CreateOrderCommand(
                requestDTO.shippingAddress,
                requestDTO.shippingPhone,
                requestDTO.shippingName,
                requestDTO.notes
            );
            CreateOrderResult result = createOrderService.execute(command, user);
            CreateOrderResponseDTO responseDTO = new CreateOrderResponseDTO(result.getOrder());
            success(res, HttpServletResponse.SC_CREATED, "Order created successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
