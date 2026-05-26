package com.example.myapplication.data;

import com.example.myapplication.models.Product;
import java.util.ArrayList;
import java.util.List;

public class CartManager {
    private static CartManager instance;
    private List<Product> cartItems;

    private CartManager() {
        cartItems = new ArrayList<>();
    }

    public static synchronized CartManager getInstance() {
        if (instance == null) {
            instance = new CartManager();
        }
        return instance;
    }

    public void addToCart(Product product) {
        product.setInCart(true);
        cartItems.add(product);
    }

    public void removeFromCart(Product product) {
        product.setInCart(false);
        cartItems.remove(product);
    }

    public void updateQuantity(Product product, int quantity) {
        if (quantity <= 0) {
            removeFromCart(product);
        } else {
            product.setQuantity(quantity);
            if (!cartItems.contains(product)) {
                cartItems.add(product);
            }
        }
    }

    public List<Product> getCartItems() {
        return new ArrayList<>(cartItems);
    }

    public double getTotalPrice() {
        double total = 0;
        for (Product product : cartItems) {
            total += product.getFinalPrice() * product.getQuantity();
        }
        return total;
    }

    public void clearCart() {
        for (Product product : cartItems) {
            product.setInCart(false);
            product.setQuantity(1);
        }
        cartItems.clear();
    }
}