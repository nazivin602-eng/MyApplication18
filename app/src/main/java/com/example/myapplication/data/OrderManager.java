package com.example.myapplication.data;

import com.example.myapplication.models.Order;
import com.example.myapplication.models.Product;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class OrderManager {
    private static OrderManager instance;
    private List<Order> orders;

    private OrderManager() {
        loadOrders();
    }

    public static synchronized OrderManager getInstance() {
        if (instance == null) {
            instance = new OrderManager();
        }
        return instance;
    }

    private void loadOrders() {
        orders = new ArrayList<>();

        List<Product> products1 = new ArrayList<>();
        products1.add(ProductRepository.getInstance().getAllProducts().get(0));

        Order order1 = new Order(1, "ORD-001", new Date(System.currentTimeMillis() - 30 * 60 * 1000), 8990, products1);

        Order order2 = new Order(2, "ORD-002", new Date(System.currentTimeMillis() - 2 * 24 * 60 * 60 * 1000), 12990,
                ProductRepository.getInstance().getAllProducts());

        Order order3 = new Order(3, "ORD-003", new Date(System.currentTimeMillis() - 5 * 24 * 60 * 60 * 1000), 5990,
                ProductRepository.getInstance().getAllProducts());

        orders.add(order1);
        orders.add(order2);
        orders.add(order3);
    }

    public List<Order> getAllOrders() {
        return new ArrayList<>(orders);
    }

    public Order getOrderById(int id) {
        for (Order order : orders) {
            if (order.getId() == id) {
                return order;
            }
        }
        return null;
    }

    public void cancelOrder(Order order) {
        order.setStatus("cancelled");
    }

    public void repeatOrder(Order order) {
        for (Product product : order.getProducts()) {
            CartManager.getInstance().addToCart(product);
        }
    }

    public List<Order> getTodayOrders() {
        List<Order> todayOrders = new ArrayList<>();
        for (Order order : orders) {
            if (order.isToday() && !order.getStatus().equals("cancelled")) {
                todayOrders.add(order);
            }
        }
        return todayOrders;
    }

    public List<Order> getYesterdayOrders() {
        List<Order> yesterdayOrders = new ArrayList<>();
        for (Order order : orders) {
            if (order.isYesterday() && !order.getStatus().equals("cancelled")) {
                yesterdayOrders.add(order);
            }
        }
        return yesterdayOrders;
    }

    public List<Order> getOlderOrders() {
        List<Order> olderOrders = new ArrayList<>();
        for (Order order : orders) {
            if (!order.isToday() && !order.isYesterday() && !order.getStatus().equals("cancelled")) {
                olderOrders.add(order);
            }
        }
        return olderOrders;
    }
}