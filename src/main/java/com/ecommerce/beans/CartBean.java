package com.ecommerce.beans;

import javax.persistence.*;
import java.io.Serializable;

/**
 * CartBean - JavaBean representing the Cart table.
 */
@Entity
@Table(name = "Cart")
public class CartBean implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CartID")
    private int cartId;

    @Column(name = "UserID", nullable = false)
    private int userId;

    @Column(name = "ProductID", nullable = false)
    private int productId;

    @Column(name = "Quantity", nullable = false)
    private int quantity;

    // ===== Default Constructor =====
    public CartBean() {}

    // ===== Parameterized Constructor =====
    public CartBean(int userId, int productId, int quantity) {
        this.userId = userId;
        this.productId = productId;
        this.quantity = quantity;
    }

    // ===== Getters and Setters =====
    public int getCartId() { return cartId; }
    public void setCartId(int cartId) { this.cartId = cartId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}
