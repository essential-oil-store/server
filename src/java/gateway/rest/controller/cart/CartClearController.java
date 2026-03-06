package gateway.rest.controller.cart;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.filter.JwtAuthenticationFilter;
import model.User;
import service.cart.clear.ClearCartService;
import service.cart.clear.ClearCartCommand;

@WebServlet("/api/cart/clear")
public class CartClearController extends BaseController {

    @Inject
    private ClearCartService clearCartService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            User user = (User) req.getAttribute(JwtAuthenticationFilter.USER_ATTRIBUTE);

            ClearCartCommand command = new ClearCartCommand();
            clearCartService.execute(command, user);
            success(res, HttpServletResponse.SC_OK, "Cart cleared successfully", null);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
