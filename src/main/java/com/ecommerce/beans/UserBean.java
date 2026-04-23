package com.ecommerce.beans;

import javax.persistence.*;
import java.io.Serializable;

/**
 * UserBean - JavaBean representing the Users table in the database.
 * @Entity tells Hibernate this class maps to a database table.
 * Implements Serializable for RMI and session storage.
 */
@Entity
@Table(name = "Users")
public class UserBean implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "UserID")
    private int userId;

    @Column(name = "Name", nullable = false)
    private String name;

    @Column(name = "Email", unique = true, nullable = false)
    private String email;

    @Column(name = "Password", nullable = false)
    private String password;

    @Column(name = "Role")
    private String role = "user";

    // ===== Default Constructor (Required by Hibernate) =====
    public UserBean() {}

    // ===== Parameterized Constructor =====
    public UserBean(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = "user";
    }

    // ===== Getters and Setters =====
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    @Override
    public String toString() {
        return "UserBean{userId=" + userId + ", name='" + name + "', email='" + email + "', role='" + role + "'}";
    }
}
