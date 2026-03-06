package gateway.rest.controller.wishlist;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.wishlist.add.AddToWishlistRequestDTO;
import gateway.rest.dto.wishlist.add.AddToWishlistResponseDTO;
import gateway.rest.filter.JwtAuthenticationFilter;
import model.User;
import service.wishlist.add.AddToWishlistService;
import service.wishlist.add.AddToWishlistCommand;
import service.wishlist.add.AddToWishlistResult;

@WebServlet("/api/wishlist/add")
public class WishlistAddController extends BaseController {

    @Inject
    private AddToWishlistService addToWishlistService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            User user = (User) req.getAttribute(JwtAuthenticationFilter.USER_ATTRIBUTE);

            AddToWishlistRequestDTO requestDTO = input(req, AddToWishlistRequestDTO.class);
            AddToWishlistCommand command = new AddToWishlistCommand(requestDTO.productId);
            AddToWishlistResult result = addToWishlistService.execute(command, user);
            AddToWishlistResponseDTO responseDTO = new AddToWishlistResponseDTO(result.getWishlistItem());
            success(res, HttpServletResponse.SC_OK, "Item added to wishlist successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
