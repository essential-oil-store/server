package service.admin.order.create;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.order.OrderDAO;
import dao.orderitem.OrderItemDAO;
import dao.product.ProductDAO;
import dao.user.UserDAO;
import database.manager.DbManager;
import exception.BusinessException;
import model.Order;
import model.OrderItem;
import model.Product;
import model.User;
import service.admin.order.item.AdminOrderItemInput;
import service.admin.order.view.AdminOrderView;
import util.AppTimeUtil;

@RequestScoped
public class AdminCreateOrderService {
    @Inject
    private DbManager dbManager;

    @Inject
    private OrderDAO orderDAO;

    @Inject
    private UserDAO userDAO;

    @Inject
    private ProductDAO productDAO;

    @Inject
    private OrderItemDAO orderItemDAO;

    public AdminCreateOrderResult execute(AdminCreateOrderCommand command) throws SQLException {
        try {
            dbManager.beginTransaction();

            User user = userDAO.findById(command.getUserId());
            if (user == null) {
                throw new BusinessException("User not found");
            }

            BigDecimal total = BigDecimal.ZERO;
            List<OrderItem> createdItems = new ArrayList<>();
            for (AdminOrderItemInput item : command.getItems()) {
                Product product = productDAO.findById(item.getProductId());
                if (product == null) {
                    throw new BusinessException("Product not found: " + item.getProductId());
                }
                BigDecimal lineTotal = product.getPrice().multiply(new BigDecimal(item.getQuantity()));
                total = total.add(lineTotal);
            }

            Order order = new Order();
            order.setUser(user);
            order.setStatus(command.getStatus());
            order.setTotal(total);
            order.setShippingAddress(command.getShippingAddress());
            order.setShippingPhone(command.getShippingPhone());
            order.setShippingName(command.getShippingName());
            order.setNotes(command.getNotes());
            Instant now = AppTimeUtil.now();
            order.setCreatedAt(now);
            order.setUpdatedAt(now);

            Order savedOrder = orderDAO.create(order);

            for (AdminOrderItemInput item : command.getItems()) {
                Product product = productDAO.findById(item.getProductId());

                OrderItem orderItem = new OrderItem();
                orderItem.setOrder(savedOrder);
                orderItem.setProduct(product);
                orderItem.setQuantity(item.getQuantity());
                orderItem.setPrice(product.getPrice());
                orderItem.setCreatedAt(now);
                orderItem.setUpdatedAt(now);
                OrderItem createdItem = orderItemDAO.create(orderItem);
                createdItems.add(createdItem);
            }

            dbManager.commitTransaction();
            return new AdminCreateOrderResult(new AdminOrderView(savedOrder, createdItems));
        } catch (BusinessException e) {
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
