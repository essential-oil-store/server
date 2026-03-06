package service.admin.order.update;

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
import database.manager.DbManager;
import exception.BusinessException;
import model.Order;
import model.OrderItem;
import model.Product;
import service.admin.order.item.AdminOrderItemInput;
import service.admin.order.view.AdminOrderView;
import util.AppTimeUtil;

@RequestScoped
public class AdminUpdateOrderService {
    @Inject
    private DbManager dbManager;

    @Inject
    private OrderDAO orderDAO;

    @Inject
    private ProductDAO productDAO;

    @Inject
    private OrderItemDAO orderItemDAO;

    public AdminUpdateOrderResult execute(AdminUpdateOrderCommand command) throws SQLException {
        try {
            dbManager.beginTransaction();

            Order order = orderDAO.findById(command.getOrderId());
            if (order == null) {
                throw new BusinessException("Order not found");
            }

            if (command.getStatus() != null) {
                order.setStatus(command.getStatus());
            }
            if (command.getShippingAddress() != null) {
                order.setShippingAddress(command.getShippingAddress());
            }
            if (command.getShippingPhone() != null) {
                order.setShippingPhone(command.getShippingPhone());
            }
            if (command.getShippingName() != null) {
                order.setShippingName(command.getShippingName());
            }
            if (command.getNotes() != null) {
                order.setNotes(command.getNotes());
            }

            BigDecimal total = BigDecimal.ZERO;
            for (AdminOrderItemInput item : command.getItems()) {
                Product product = productDAO.findById(item.getProductId());
                if (product == null) {
                    throw new BusinessException("Product not found: " + item.getProductId());
                }
                BigDecimal lineTotal = product.getPrice().multiply(new BigDecimal(item.getQuantity()));
                total = total.add(lineTotal);
            }
            order.setTotal(total);
            Instant now = AppTimeUtil.now();
            order.setUpdatedAt(now);

            Order updatedOrder = orderDAO.update(order);

            orderItemDAO.deleteByOrderId(updatedOrder.getId());
            List<OrderItem> updatedItems = new ArrayList<>();
            for (AdminOrderItemInput item : command.getItems()) {
                Product product = productDAO.findById(item.getProductId());

                OrderItem orderItem = new OrderItem();
                orderItem.setOrder(updatedOrder);
                orderItem.setProduct(product);
                orderItem.setQuantity(item.getQuantity());
                orderItem.setPrice(product.getPrice());
                orderItem.setCreatedAt(now);
                orderItem.setUpdatedAt(now);
                OrderItem createdItem = orderItemDAO.create(orderItem);
                updatedItems.add(createdItem);
            }

            dbManager.commitTransaction();
            return new AdminUpdateOrderResult(new AdminOrderView(updatedOrder, updatedItems));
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
