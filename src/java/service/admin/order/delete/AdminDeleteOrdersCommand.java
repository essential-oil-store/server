package service.admin.order.delete;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import exception.ValidationException;

public class AdminDeleteOrdersCommand {
    private final List<Integer> orderIds;

    public AdminDeleteOrdersCommand(List<Integer> orderIds) {
        if (orderIds == null || orderIds.isEmpty()) {
            throw new ValidationException("orderIds is required");
        }

        Set<Integer> uniqueIds = new LinkedHashSet<>();
        for (Integer orderId : orderIds) {
            if (orderId == null || orderId <= 0) {
                throw new ValidationException("Each orderId must be greater than 0");
            }
            uniqueIds.add(orderId);
        }
        this.orderIds = new ArrayList<>(uniqueIds);
    }

    public List<Integer> getOrderIds() {
        return orderIds;
    }
}
