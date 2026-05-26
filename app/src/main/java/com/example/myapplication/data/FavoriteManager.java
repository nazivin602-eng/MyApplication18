package com.example.myapplication.data;

import com.example.myapplication.models.Product;
import java.util.ArrayList;
import java.util.List;

public class FavoriteManager {
    private static FavoriteManager instance;
    private List<Product> favoriteItems;

    private FavoriteManager() {
        favoriteItems = new ArrayList<>();
    }

    public static synchronized FavoriteManager getInstance() {
        if (instance == null) {
            instance = new FavoriteManager();
        }
        return instance;
    }

    public void addToFavorites(Product product) {
        product.setFavorite(true);
        if (!favoriteItems.contains(product)) {
            favoriteItems.add(product);
        }
    }

    public void removeFromFavorites(Product product) {
        product.setFavorite(false);
        favoriteItems.remove(product);
    }

    public void toggleFavorite(Product product) {
        if (product.isFavorite()) {
            removeFromFavorites(product);
        } else {
            addToFavorites(product);
        }
    }

    public List<Product> getFavoriteItems() {
        return new ArrayList<>(favoriteItems);
    }

    public boolean isFavorite(Product product) {
        return favoriteItems.contains(product);
    }
}