package gateway.rest.controller.cart;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.cart.remove.RemoveCartItemRequestDTO;
import gateway.rest.filter.JwtAuthenticationFilter;
import model.User;
import service.cart.remove.RemoveCartItemService;
import service.cart.remove.RemoveCartItemCommand;

@WebServlet("/api/cart/remove")
public class CartRemoveController extends BaseController {

    @Inject
    private RemoveCartItemService removeCartItemService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            User user = (User) req.getAttribute(JwtAuthenticationFilter.USER_ATTRIBUTE);

            RemoveCartItemRequestDTO requestDTO = input(req, RemoveCartItemRequestDTO.class);
            RemoveCartItemCommand command = new RemoveCartItemCommand(requestDTO.cartItemId);
            removeCartItemService.execute(command, user);
            success(res, HttpServletResponse.SC_OK, "Item removed from cart successfully", null);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
