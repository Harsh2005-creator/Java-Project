package com.ecommerce.beans;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

/**
 * OrderBean - JavaBean representing the Orders table.
 */
@Entity
@Table(name = "Orders")
public class OrderBean implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "OrderID")
    private int orderId;

    @Column(name = "UserID", nullable = false)
    private int userId;

    @Column(name = "OrderDate")
    @Temporal(TemporalType.DATE)
    private Date orderDate;

    @Column(name = "Status")
    private String status = "Pending";

    @Column(name = "TotalAmount")
    private double totalAmount;

    // ===== Default Constructor =====
    public OrderBean() {}

    // ===== Parameterized Constructor =====
    public OrderBean(int userId, double totalAmount) {
        this.userId = userId;
        this.orderDate = new Date();
        this.status = "Pending";
        this.totalAmount = totalAmount;
    }

    // ===== Getters and Setters =====
    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public Date getOrderDate() { return orderDate; }
    public void setOrderDate(Date orderDate) { this.orderDate = orderDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
}
