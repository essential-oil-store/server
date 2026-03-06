package gateway.rest.controller.cart;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.cart.update.UpdateCartItemRequestDTO;
import gateway.rest.dto.cart.update.UpdateCartItemResponseDTO;
import gateway.rest.filter.JwtAuthenticationFilter;
import model.User;
import service.cart.update.UpdateCartItemService;
import service.cart.update.UpdateCartItemCommand;
import service.cart.update.UpdateCartItemResult;

@WebServlet("/api/cart/update")
public class CartUpdateController extends BaseController {

    @Inject
    private UpdateCartItemService updateCartItemService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            User user = (User) req.getAttribute(JwtAuthenticationFilter.USER_ATTRIBUTE);

            UpdateCartItemRequestDTO requestDTO = input(req, UpdateCartItemRequestDTO.class);
            UpdateCartItemCommand command = new UpdateCartItemCommand(
                requestDTO.cartItemId,
                requestDTO.quantity
            );
            UpdateCartItemResult result = updateCartItemService.execute(command, user);
            UpdateCartItemResponseDTO responseDTO = new UpdateCartItemResponseDTO(result.getCartItem());
            success(res, HttpServletResponse.SC_OK, "Cart item updated successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
