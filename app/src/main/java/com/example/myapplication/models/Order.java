package com.example.myapplication.models;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

public class Order implements Serializable {
    private int id;
    private String orderNumber;
    private Date orderDate;
    private double totalPrice;
    private String status;
    private List<Product> products;
    private int quantity;

    public Order(int id, String orderNumber, Date orderDate, double totalPrice, List<Product> products) {
        this.id = id;
        this.orderNumber = orderNumber;
        this.orderDate = orderDate;
        this.totalPrice = totalPrice;
        this.products = products;
        this.status = "delivered";
        this.quantity = products.size();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getOrderNumber() { return orderNumber; }
    public void setOrderNumber(String orderNumber) { this.orderNumber = orderNumber; }

    public Date getOrderDate() { return orderDate; }
    public void setOrderDate(Date orderDate) { this.orderDate = orderDate; }

    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public List<Product> getProducts() { return products; }
    public void setProducts(List<Product> products) { this.products = products; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public long getMinutesSinceOrder() {
        long diff = new Date().getTime() - orderDate.getTime();
        return diff / (60 * 1000);
    }

    public boolean isToday() {
        Date now = new Date();
        return orderDate.getDate() == now.getDate() &&
                orderDate.getMonth() == now.getMonth() &&
                orderDate.getYear() == now.getYear();
    }

    public boolean isYesterday() {
        Date yesterday = new Date(System.currentTimeMillis() - 24 * 60 * 60 * 1000);
        return orderDate.getDate() == yesterday.getDate() &&
                orderDate.getMonth() == yesterday.getMonth() &&
                orderDate.getYear() == yesterday.getYear();
    }
}