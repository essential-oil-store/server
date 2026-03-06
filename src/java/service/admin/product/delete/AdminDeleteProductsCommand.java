package service.admin.product.delete;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import exception.ValidationException;

public class AdminDeleteProductsCommand {
    private final List<Integer> productIds;

    public AdminDeleteProductsCommand(List<Integer> productIds) {
        if (productIds == null || productIds.isEmpty()) {
            throw new ValidationException("productIds is required");
        }

        Set<Integer> uniqueIds = new LinkedHashSet<>();
        for (Integer productId : productIds) {
            if (productId == null || productId <= 0) {
                throw new ValidationException("Each productId must be greater than 0");
            }
            uniqueIds.add(productId);
        }
        this.productIds = new ArrayList<>(uniqueIds);
    }

    public List<Integer> getProductIds() {
        return productIds;
    }
}
