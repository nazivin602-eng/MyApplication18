package com.example.myapplication.data;

import com.example.myapplication.models.Product;
import java.util.ArrayList;
import java.util.List;

public class ProductRepository {
    private static ProductRepository instance;
    private List<Product> allProducts;

    private ProductRepository() {
        loadProducts();
    }

    public static synchronized ProductRepository getInstance() {
        if (instance == null) {
            instance = new ProductRepository();
        }
        return instance;
    }

    private void loadProducts() {
        allProducts = new ArrayList<>();

        Product product1 = new Product(1, "Кроссовки Nike Air Max", "Отличные кроссовки для бега с амортизацией", 8990, R.drawable.product1);
        product1.setColor("Белый");
        product1.setType("спортивная");

        Product product2 = new Product(2, "Ботинки Timberland", "Классические ботинки для повседневной носки", 12990, R.drawable.product2);
        product2.setColor("Коричневый");
        product2.setType("повседневная");
        product2.setDiscountPrice(9990);

        Product product3 = new Product(3, "Кеды Converse", "Легкие и удобные кеды", 5990, R.drawable.product3);
        product3.setColor("Черный");
        product3.setType("повседневная");

        Product product4 = new Product(4, "Сандалии Crocs", "Удобные сандалии для лета", 3990, R.drawable.product4);
        product4.setColor("Синий");
        product4.setType("повседневная");

        allProducts.add(product1);
        allProducts.add(product2);
        allProducts.add(product3);
        allProducts.add(product4);
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(allProducts);
    }

    public List<Product> getPopularProducts() {
        List<Product> popular = new ArrayList<>();
        popular.add(allProducts.get(0));
        popular.add(allProducts.get(1));
        return popular;
    }

    public Product getProductById(int id) {
        for (Product product : allProducts) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }

    public List<Product> filterProducts(String color, String type, boolean onlyOnSale, double minPrice, double maxPrice) {
        List<Product> filtered = new ArrayList<>();
        for (Product product : allProducts) {
            boolean matches = true;

            if (onlyOnSale && product.getDiscountPrice() <= 0) {
                matches = false;
            }

            if (color != null && !color.isEmpty() && !product.getColor().equals(color)) {
                matches = false;
            }

            if (type != null && !type.isEmpty() && !product.getType().equals(type)) {
                matches = false;
            }

            double price = product.getFinalPrice();
            if (price < minPrice || price > maxPrice) {
                matches = false;
            }

            if (matches) {
                filtered.add(product);
            }
        }
        return filtered;
    }
}