package gateway.rest.controller.cart;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.cart.list.GetCartResponseDTO;
import gateway.rest.filter.JwtAuthenticationFilter;
import model.User;
import service.cart.list.GetCartService;
import service.cart.list.GetCartCommand;
import service.cart.list.GetCartResult;

@WebServlet("/api/cart")
public class CartListController extends BaseController {

    @Inject
    private GetCartService getCartService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            User user = (User) req.getAttribute(JwtAuthenticationFilter.USER_ATTRIBUTE);

            GetCartCommand command = new GetCartCommand();
            GetCartResult result = getCartService.execute(command, user);
            GetCartResponseDTO responseDTO = new GetCartResponseDTO(result.getItems(), result.getCount(), result.getTotal());
            success(res, HttpServletResponse.SC_OK, "Cart retrieved successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
