package com.ecommerce.beans;

import javax.persistence.*;
import java.io.Serializable;

/**
 * ProductBean - JavaBean representing the Products table.
 */
@Entity
@Table(name = "Products")
public class ProductBean implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ProductID")
    private int productId;

    @Column(name = "Name", nullable = false)
    private String name;

    @Column(name = "Price", nullable = false)
    private double price;

    @Column(name = "Stock", nullable = false)
    private int stock;

    @Column(name = "Category")
    private String category;

    @Column(name = "Description", columnDefinition = "TEXT")
    private String description;

    // ===== Default Constructor =====
    public ProductBean() {}

    // ===== Parameterized Constructor =====
    public ProductBean(String name, double price, int stock, String category, String description) {
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.category = category;
        this.description = description;
    }

    // ===== Getters and Setters =====
    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
