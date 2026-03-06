package gateway.rest.controller.admin.order;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import exception.ValidationException;
import gateway.rest.controller.BaseController;
import gateway.rest.dto.admin.order.delete.AdminDeleteOrdersRequestDTO;
import gateway.rest.dto.admin.order.delete.AdminDeleteOrdersResponseDTO;
import service.admin.order.delete.AdminDeleteOrdersCommand;
import service.admin.order.delete.AdminDeleteOrdersResult;
import service.admin.order.delete.AdminDeleteOrdersService;

@WebServlet("/api/admin/orders/delete")
public class AdminDeleteOrdersController extends BaseController {
    @Inject
    private AdminDeleteOrdersService adminDeleteOrdersService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            AdminDeleteOrdersRequestDTO requestDTO = input(req, AdminDeleteOrdersRequestDTO.class);
            AdminDeleteOrdersCommand command = new AdminDeleteOrdersCommand(requestDTO.orderIds);
            AdminDeleteOrdersResult result = adminDeleteOrdersService.execute(command);
            AdminDeleteOrdersResponseDTO responseDTO = new AdminDeleteOrdersResponseDTO(
                result.getRequestedCount(),
                result.getDeletedCount()
            );
            success(res, HttpServletResponse.SC_OK, "Admin orders deleted successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
