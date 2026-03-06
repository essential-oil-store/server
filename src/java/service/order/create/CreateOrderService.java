package service.order.create;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.Instant;
import java.util.List;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.cart.CartDAO;
import dao.order.OrderDAO;
import dao.orderitem.OrderItemDAO;
import dao.product.ProductDAO;
import database.manager.DbManager;
import exception.BusinessException;
import exception.ValidationException;
import model.CartItem;
import model.Order;
import model.OrderItem;
import model.Product;
import model.User;
import util.AppTimeUtil;

@RequestScoped
public class CreateOrderService {
    @Inject
    private DbManager dbManager;

    @Inject
    private OrderDAO orderDAO;

    @Inject
    private OrderItemDAO orderItemDAO;

    @Inject
    private CartDAO cartDAO;

    @Inject
    private ProductDAO productDAO;

    public CreateOrderResult execute(CreateOrderCommand command, User user)
        throws ValidationException, BusinessException, SQLException {
        try {
            dbManager.beginTransaction();

            List<CartItem> cartItems = cartDAO.findByUserId(user.getId());
            if (cartItems == null || cartItems.isEmpty()) {
                throw new BusinessException("Cart is empty");
            }

            BigDecimal total = BigDecimal.ZERO;
            for (CartItem cartItem : cartItems) {
                if (cartItem.getQuantity() <= 0) {
                    throw new ValidationException("Invalid cart item quantity");
                }
                if (cartItem.getQuantity() > 100) {
                    throw new ValidationException("Cart item quantity cannot exceed 100");
                }
                if (cartItem.getProduct() == null) {
                    throw new BusinessException("Invalid product in cart");
                }
                Product product = cartItem.getProduct();
                if (product.getPrice() == null || product.getPrice().compareTo(BigDecimal.ZERO) < 0) {
                    throw new BusinessException("Invalid product price for " + product.getName());
                }

                if (!Product.STATUS_ACTIVE.equals(product.getStatus())) {
                    throw new BusinessException("Product " + product.getName() + " is not available");
                }

                if (cartItem.getQuantity() > product.getStock()) {
                    throw new BusinessException("Insufficient stock for product " + product.getName());
                }

                BigDecimal itemTotal = product.getPrice().multiply(new BigDecimal(cartItem.getQuantity()));
                total = total.add(itemTotal);
            }

            Order order = new Order();
            order.setUser(user);
            order.setStatus(Order.STATUS_PENDING);
            order.setTotal(total);
            order.setShippingAddress(command.getShippingAddress());
            order.setShippingPhone(command.getShippingPhone());
            order.setShippingName(command.getShippingName());
            order.setNotes(command.getNotes());
            Instant now = AppTimeUtil.now();
            order.setCreatedAt(now);
            order.setUpdatedAt(now);

            Order savedOrder = orderDAO.create(order);

            for (CartItem cartItem : cartItems) {
                Product product = cartItem.getProduct();

                OrderItem orderItem = new OrderItem();
                orderItem.setOrder(savedOrder);
                orderItem.setProduct(product);
                orderItem.setQuantity(cartItem.getQuantity());
                orderItem.setPrice(product.getPrice());
                orderItem.setCreatedAt(now);
                orderItem.setUpdatedAt(now);

                orderItemDAO.create(orderItem);

                int newStock = product.getStock() - cartItem.getQuantity();
                product.setStock(newStock);
                int newSoldCount = product.getSoldCount() + cartItem.getQuantity();
                product.setSoldCount(newSoldCount);
                productDAO.update(product);
            }

            cartDAO.deleteByUserId(user.getId());

            dbManager.commitTransaction();
            return new CreateOrderResult(savedOrder);
        } catch (ValidationException | BusinessException e) {
            dbManager.rollbackTransaction();
            throw e;
        } catch (Exception e) {
            dbManager.rollbackTransaction();
            throw e;
        } finally {
            dbManager.endTransaction();
        }
    }
}
