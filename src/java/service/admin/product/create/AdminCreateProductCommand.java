package service.admin.product.create;

import java.math.BigDecimal;

import exception.ValidationException;
import model.Product;

public class AdminCreateProductCommand {
    private final String name;
    private final String shortDescription;
    private final String description;
    private final BigDecimal price;
    private final BigDecimal originalPrice;
    private final String image;
    private final int categoryId;
    private final String status;
    private final int stock;
    private final int soldCount;

    public AdminCreateProductCommand(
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
        if (name == null || name.trim().isEmpty()) {
            throw new ValidationException("name is required");
        }
        this.name = name.trim();

        this.shortDescription = (shortDescription == null) ? "" : shortDescription.trim();
        this.description = (description == null) ? "" : description.trim();

        if (price == null || price.signum() < 0) {
            throw new ValidationException("price is required and must be greater than or equal to 0");
        }
        this.price = price;

        if (originalPrice != null && originalPrice.signum() < 0) {
            throw new ValidationException("originalPrice must be greater than or equal to 0");
        }
        this.originalPrice = (originalPrice == null) ? price : originalPrice;

        if (image == null || image.trim().isEmpty()) {
            throw new ValidationException("image is required");
        }
        this.image = image.trim();

        if (categoryId == null || categoryId <= 0) {
            throw new ValidationException("categoryId is required and must be greater than 0");
        }
        this.categoryId = categoryId;

        String normalizedStatus = (status == null || status.trim().isEmpty()) ? Product.STATUS_ACTIVE : status.trim().toLowerCase();
        if (!Product.STATUS_ACTIVE.equals(normalizedStatus)
            && !Product.STATUS_INACTIVE.equals(normalizedStatus)
            && !Product.STATUS_OUT_OF_STOCK.equals(normalizedStatus)) {
            throw new ValidationException("Invalid status. Must be active, inactive, or out_of_stock");
        }
        this.status = normalizedStatus;

        int normalizedStock = (stock == null) ? 0 : stock;
        if (normalizedStock < 0) {
            throw new ValidationException("stock must be greater than or equal to 0");
        }
        this.stock = normalizedStock;

        int normalizedSoldCount = (soldCount == null) ? 0 : soldCount;
        if (normalizedSoldCount < 0) {
            throw new ValidationException("soldCount must be greater than or equal to 0");
        }
        this.soldCount = normalizedSoldCount;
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

    public int getCategoryId() {
        return categoryId;
    }

    public String getStatus() {
        return status;
    }

    public int getStock() {
        return stock;
    }

    public int getSoldCount() {
        return soldCount;
    }
}
