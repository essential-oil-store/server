package model;

import java.math.BigDecimal;
import java.time.Instant;

public class Product {
    private int id;
    private String name;
    private String shortDescription;
    /**
     * Full product description in Markdown format.
     */
    private String description;
    private BigDecimal price;
    private BigDecimal originalPrice;
    private String image;
    private Category category;
    private String status;
    private int stock;
    private int soldCount;
    private Instant createdAt;
    private Instant updatedAt;

    // statuses
    public static final String STATUS_ACTIVE = "active";
    public static final String STATUS_INACTIVE = "inactive";
    public static final String STATUS_OUT_OF_STOCK = "out_of_stock";

    public Product() {
        this.id = 0;
        this.name = "";
        this.shortDescription = "";
        this.description = "";
        this.price = BigDecimal.ZERO;
        this.originalPrice = BigDecimal.ZERO;
        this.image = "";
        this.category = null;
        this.status = "";
        this.stock = 0;
        this.soldCount = 0;
    }

    public Product(
        int id,
        String name,
        String shortDescription,
        String description,
        BigDecimal price,
        BigDecimal originalPrice,
        String image,
        Category category,
        String status,
        int stock,
        int soldCount,
        Instant createdAt,
        Instant updatedAt
    ) {
        this.id = id;
        this.name = name;
        this.shortDescription = shortDescription;
        this.description = description;
        this.price = price;
        this.originalPrice = originalPrice;
        this.image = image;
        this.category = category;
        this.status = status;
        this.stock = stock;
        this.soldCount = soldCount;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getShortDescription() {
        return shortDescription;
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

    public Category getCategory() {
        return category;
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

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setShortDescription(String shortDescription) {
        this.shortDescription = shortDescription;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setOriginalPrice(BigDecimal originalPrice) {
        this.originalPrice = originalPrice;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setSoldCount(int soldCount) {
        this.soldCount = soldCount;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }
}
