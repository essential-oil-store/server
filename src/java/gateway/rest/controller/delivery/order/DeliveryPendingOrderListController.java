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
import service.delivery.order.listpending.DeliveryPendingOrderListCommand;
import service.delivery.order.listpending.DeliveryPendingOrderListResult;
import service.delivery.order.listpending.DeliveryPendingOrderListService;

@WebServlet("/api/delivery/orders/pending")
public class DeliveryPendingOrderListController extends BaseController {
    @Inject
    private DeliveryPendingOrderListService deliverPendingOrderListService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            DeliveryOrderListRequestDTO requestDTO = query(req, DeliveryOrderListRequestDTO.class);
            DeliveryPendingOrderListCommand command = new DeliveryPendingOrderListCommand(
                requestDTO.orderBy,
                requestDTO.sortDirection,
                requestDTO.page,
                requestDTO.limit
            );

            DeliveryPendingOrderListResult result = deliverPendingOrderListService.execute(command);
            DeliveryOrderListResponseDTO responseDTO = new DeliveryOrderListResponseDTO(
                result.getOrders(),
                result.getTotal(),
                result.getLimit(),
                result.getOffset()
            );
            success(res, HttpServletResponse.SC_OK, "Pending orders retrieved successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
