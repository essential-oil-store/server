package gateway.rest.controller.delivery.order;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.delivery.order.detail.DeliveryOrderDetailRequestDTO;
import gateway.rest.dto.delivery.order.detail.DeliveryOrderDetailResponseDTO;
import gateway.rest.filter.JwtAuthenticationFilter;
import model.User;
import service.delivery.order.detail.DeliveryOrderDetailCommand;
import service.delivery.order.detail.DeliveryOrderDetailResult;
import service.delivery.order.detail.DeliveryOrderDetailService;

@WebServlet("/api/delivery/orders/detail")
public class DeliveryOrderDetailController extends BaseController {
    @Inject
    private DeliveryOrderDetailService deliverOrderDetailService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            User deliveryUser = (User) req.getAttribute(JwtAuthenticationFilter.USER_ATTRIBUTE);
            DeliveryOrderDetailRequestDTO requestDTO = query(req, DeliveryOrderDetailRequestDTO.class);

            DeliveryOrderDetailCommand command = new DeliveryOrderDetailCommand(requestDTO.id);
            DeliveryOrderDetailResult result = deliverOrderDetailService.execute(command, deliveryUser);
            DeliveryOrderDetailResponseDTO responseDTO = new DeliveryOrderDetailResponseDTO(result);

            success(res, HttpServletResponse.SC_OK, "Deliver order detail retrieved successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
