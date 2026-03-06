package service.admin.product.update;

import java.math.BigDecimal;

import exception.ValidationException;
import model.Product;

public class AdminUpdateProductCommand {
    private final int productId;
    private final String name;
    private final String shortDescription;
    private final String description;
    private final BigDecimal price;
    private final BigDecimal originalPrice;
    private final String image;
    private final Integer categoryId;
    private final String status;
    private final Integer stock;
    private final Integer soldCount;

    public AdminUpdateProductCommand(
        Integer productId,
        String name,
        String shortDescription,
        String description,
        BigDecimal price,
        BigDecimal originalPrice,
        String image,
        Integer categoryId,
        String status,
        Integer stock,
        Integer soldCount
    ) {
        if (productId == null || productId <= 0) {
            throw new ValidationException("productId is required and must be greater than 0");
        }
        this.productId = productId;

        this.name = normalize(name);
        this.shortDescription = normalize(shortDescription);
        this.description = normalize(description);

        if (price != null && price.signum() < 0) {
            throw new ValidationException("price must be greater than or equal to 0");
        }
        this.price = price;

        if (originalPrice != null && originalPrice.signum() < 0) {
            throw new ValidationException("originalPrice must be greater than or equal to 0");
        }
        this.originalPrice = originalPrice;

        this.image = normalize(image);

        if (categoryId != null && categoryId <= 0) {
            throw new ValidationException("categoryId must be greater than 0");
        }
        this.categoryId = categoryId;

        String normalizedStatus = normalize(status);
        if (normalizedStatus != null) {
            normalizedStatus = normalizedStatus.toLowerCase();
            if (!Product.STATUS_ACTIVE.equals(normalizedStatus)
                && !Product.STATUS_INACTIVE.equals(normalizedStatus)
                && !Product.STATUS_OUT_OF_STOCK.equals(normalizedStatus)) {
                throw new ValidationException("Invalid status. Must be active, inactive, or out_of_stock");
            }
        }
        this.status = normalizedStatus;

        if (stock != null && stock < 0) {
            throw new ValidationException("stock must be greater than or equal to 0");
        }
        this.stock = stock;

        if (soldCount != null && soldCount < 0) {
            throw new ValidationException("soldCount must be greater than or equal to 0");
        }
        this.soldCount = soldCount;

        if (this.name == null
            && this.shortDescription == null
            && this.description == null
            && this.price == null
            && this.originalPrice == null
            && this.image == null
            && this.categoryId == null
            && this.status == null
            && this.stock == null
            && this.soldCount == null) {
            throw new ValidationException("At least one field must be provided to update");
        }
    }

    public int getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public String getShortDescription() {
        return shortDescription;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public BigDecimal getOriginalPrice() {
        return originalPrice;
    }

    public String getImage() {
        return image;
    }

    public Integer getCategoryId() {
        return categoryId;
    }

    public String getStatus() {
        return status;
    }

    public Integer getStock() {
        return stock;
    }

    public Integer getSoldCount() {
        return soldCount;
    }

    private String normalize(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        return value.trim();
    }
}
