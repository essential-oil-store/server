package gateway.rest.controller.cart;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.cart.add.AddToCartRequestDTO;
import gateway.rest.dto.cart.add.AddToCartResponseDTO;
import gateway.rest.filter.JwtAuthenticationFilter;
import model.User;
import service.cart.add.AddToCartService;
import service.cart.add.AddToCartCommand;
import service.cart.add.AddToCartResult;

@WebServlet("/api/cart/add")
public class CartAddController extends BaseController {

    @Inject
    private AddToCartService addToCartService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            User user = (User) req.getAttribute(JwtAuthenticationFilter.USER_ATTRIBUTE);

            AddToCartRequestDTO requestDTO = input(req, AddToCartRequestDTO.class);
            AddToCartCommand command = new AddToCartCommand(
                requestDTO.productId,
                requestDTO.quantity != null ? requestDTO.quantity : 1
            );
            AddToCartResult result = addToCartService.execute(command, user);
            AddToCartResponseDTO responseDTO = new AddToCartResponseDTO(result.getCartItem());
            success(res, HttpServletResponse.SC_OK, "Item added to cart successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
